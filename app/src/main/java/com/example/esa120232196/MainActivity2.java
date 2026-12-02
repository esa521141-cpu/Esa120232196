package com.example.esa120232196;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.esa120232196.databinding.ActivityMain2Binding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity2 extends AppCompatActivity {

    private ActivityMain2Binding binding;
    private String savedImagePath = "";

    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null && result.getData().getExtras() != null) {
                    Bitmap photo = (Bitmap) result.getData().getExtras().get("data");
                    if (photo != null) {
                        binding.x4PicPreveiw.setImageBitmap(photo);
                        binding.q7AddPhootoTxt.setVisibility(View.GONE);
                        savedImagePath = saveBitmapToInternalStorage(photo);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.z9BackBtnn.setOnClickListener(v -> finish());

        View.OnClickListener openCameraListener = v -> {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(cameraIntent);
        };

        binding.qkImgBoxx.setOnClickListener(openCameraListener);
        binding.q7AddPhootoTxt.setOnClickListener(openCameraListener);

        binding.v8SavveBttn.setOnClickListener(v -> {
            String title = binding.p2EdittTitl.getText().toString().trim();
            if (title.isEmpty()) {
                Toast.makeText(this, "اكتب عنوان الملاحظة أولاً", Toast.LENGTH_SHORT).show();
                return;
            }

            NoteEntity newNote = new NoteEntity(title, savedImagePath);
            AppDatabase.getInstance(this).noteDao().insertNote(newNote);
            Toast.makeText(this, "تم الحفظ بنجاح", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private String saveBitmapToInternalStorage(Bitmap bitmap) {
        File directory = getFilesDir();
        File file = new File(directory, "note_" + System.currentTimeMillis() + ".jpg");
        try (FileOutputStream fos = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos);
            fos.flush();
            return file.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }
}