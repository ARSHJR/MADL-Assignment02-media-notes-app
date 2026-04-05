package com.example.medianotesapp;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.List;

public class NotesWorker extends Worker {

    public NotesWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        DBHelper dbHelper = new DBHelper(getApplicationContext());
        List<NoteModel> notes = dbHelper.getAllNotes();

        if (!notes.isEmpty()) {
            NotificationHelper.showNotification(getApplicationContext());
        }

        return Result.success();
    }
}
