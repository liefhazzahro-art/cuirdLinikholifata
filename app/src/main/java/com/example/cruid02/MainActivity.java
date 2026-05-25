package com.example.cruid02;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.cruid02.R;
import com.example.cruid02.Task;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etTitle, etDescription;
    private Button btnSave, btnUpdate;
    private TextView tvDisplay;
    private com.example.cruid02.DatabaseHelper dbHelper;
    private int selectedTaskId = -1; // Menampung ID saat update/delete

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        tvDisplay = findViewById(R.id.tvDisplay);

        dbHelper = new com.example.cruid02.DatabaseHelper(this);
        refreshData(); // Memuat data awal dari SQLite ke layar

        // 1. AKSI SIMPAN (CREATE)
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String desc = etDescription.getText().toString();

            if (!title.isEmpty() && !desc.isEmpty()) {
                dbHelper.addTask(new Task(title, desc));
                clearInput();
                refreshData();
                Toast.makeText(this, "Tugas berhasil disimpan!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Field tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. AKSI UBAH (UPDATE)
        btnUpdate.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String desc = etDescription.getText().toString();

            // Skenario simulasi: ambil data pertama yang ada untuk diubah
            List<Task> currentTasks = dbHelper.getAllTasks();
            if (!currentTasks.isEmpty() && !title.isEmpty() && !desc.isEmpty()) {
                Task firstTask = currentTasks.get(0); // Contoh mengubah baris pertama
                firstTask.setTitle(title);
                firstTask.setDescription(desc);

                dbHelper.updateTask(firstTask);
                clearInput();
                refreshData();
                Toast.makeText(this, "Data baris pertama diubah!", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. AKSI HAPUS (DELETE) - Disimulasikan via Long Click pada text display
        tvDisplay.setOnLongClickListener(v -> {
            List<Task> currentTasks = dbHelper.getAllTasks();
            if (!currentTasks.isEmpty()) {
                // Menghapus item baris pertama dari database sebagai contoh
                dbHelper.deleteTask(currentTasks.get(0).getId());
                refreshData();
                Toast.makeText(this, "Data baris pertama dihapus!", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }

    // Fungsi READ & Tampilkan ke Layar
    private void refreshData() {
        List<Task> tasks = dbHelper.getAllTasks();
        if (tasks.isEmpty()) {
            tvDisplay.setText("Belum ada data tugas.");
            return;
        }
        StringBuilder builder = new StringBuilder();
        for (Task task : tasks) {
            builder.append("ID: ").append(task.getId()).append("\n")
                    .append("Judul: ").append(task.getTitle()).append("\n")
                    .append("Deskripsi: ").append(task.getDescription()).append("\n")
                    .append("[Tahan lama pada teks ini untuk hapus data pertama]\n\n");
        }
        tvDisplay.setText(builder.toString());
    }

    private void clearInput() {
        etTitle.setText("");
        etDescription.setText("");
    }
}
