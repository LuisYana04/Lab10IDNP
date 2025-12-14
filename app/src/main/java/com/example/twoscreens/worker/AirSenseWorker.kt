package com.example.twoscreens.worker

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class AirSenseWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        Log.d("LAB10", "AirSense: tarea en segundo plano ejecutándose")
        return Result.success()
    }
}
