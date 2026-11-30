package com.disney.wdpro.support.util;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LogcatHelper {
    private static LogcatHelper INSTANCE = null;
    private static final String LOG_DIR_NAME = "SHDRLog";
    private static final int LOG_SIZE = 1024;
    private static String PATH_LOGCAT;
    private int mPId;
    private Time time;
    private LogDumper mLogDumper = null;
    private final AtomicBoolean started = new AtomicBoolean(false);

    private class LogDumper extends Thread {
        String cmds;
        private Process logcatProc;
        private String mPID;
        private BufferedReader mReader = null;
        private boolean mRunning = true;
        private FileOutputStream out;

        public LogDumper(String str, String str2) {
            this.cmds = null;
            this.out = null;
            this.mPID = str;
            try {
                this.out = new FileOutputStream(new File(str2, "log-" + LogcatHelper.this.getFileName() + ".log"));
            } catch (FileNotFoundException unused) {
            }
            this.cmds = "logcat  | grep \"(" + this.mPID + ")\"";
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String line;
            try {
                try {
                    this.logcatProc = Runtime.getRuntime().exec(this.cmds);
                    this.mReader = new BufferedReader(new InputStreamReader(this.logcatProc.getInputStream()), 1024);
                    while (this.mRunning && (line = this.mReader.readLine()) != null && this.mRunning) {
                        if (line.length() != 0 && this.out != null && line.contains(this.mPID)) {
                            this.out.write((line + "\n").getBytes());
                        }
                    }
                    Process process = this.logcatProc;
                    if (process != null) {
                        process.destroy();
                        this.logcatProc = null;
                    }
                    BufferedReader bufferedReader = this.mReader;
                    if (bufferedReader != null) {
                        Utils.close(bufferedReader);
                    }
                    FileOutputStream fileOutputStream = this.out;
                    if (fileOutputStream != null) {
                        Utils.close(fileOutputStream);
                        this.out = null;
                    }
                } catch (IOException e) {
                    ExceptionHandler.io(e).handleException();
                    Process process2 = this.logcatProc;
                    if (process2 != null) {
                        process2.destroy();
                        this.logcatProc = null;
                    }
                    BufferedReader bufferedReader2 = this.mReader;
                    if (bufferedReader2 != null) {
                        Utils.close(bufferedReader2);
                    }
                    FileOutputStream fileOutputStream2 = this.out;
                    if (fileOutputStream2 != null) {
                        Utils.close(fileOutputStream2);
                        this.out = null;
                    }
                }
            } catch (Throwable th) {
                Process process3 = this.logcatProc;
                if (process3 != null) {
                    process3.destroy();
                    this.logcatProc = null;
                }
                BufferedReader bufferedReader3 = this.mReader;
                if (bufferedReader3 != null) {
                    Utils.close(bufferedReader3);
                }
                FileOutputStream fileOutputStream3 = this.out;
                if (fileOutputStream3 != null) {
                    Utils.close(fileOutputStream3);
                    this.out = null;
                }
                throw th;
            }
        }

        public void stopLogs() {
            this.mRunning = false;
        }
    }

    private LogcatHelper(Context context, Time time) {
        init(context);
        this.time = time;
        this.mPId = Process.myPid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFileName() {
        return this.time.getDiningReservationTimeFormatter().format(Time.getNow());
    }

    public static LogcatHelper getInstance(Context context, Time time) {
        if (INSTANCE == null) {
            INSTANCE = new LogcatHelper(context, time);
        }
        return INSTANCE;
    }

    private void init(Context context) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            StringBuilder sb = new StringBuilder();
            sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append(LOG_DIR_NAME);
            PATH_LOGCAT = sb.toString();
            PATH_LOGCAT = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath() + str + LOG_DIR_NAME;
        } else {
            PATH_LOGCAT = context.getFilesDir().getAbsolutePath() + File.separator + LOG_DIR_NAME;
        }
        File file = new File(PATH_LOGCAT);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void start() {
        if (this.mLogDumper == null) {
            this.mLogDumper = new LogDumper(String.valueOf(this.mPId), PATH_LOGCAT);
        }
        if (this.started.getAndSet(true)) {
            return;
        }
        this.mLogDumper.start();
    }

    public void stop() {
        LogDumper logDumper = this.mLogDumper;
        if (logDumper != null) {
            logDumper.stopLogs();
            this.mLogDumper = null;
        }
    }
}
