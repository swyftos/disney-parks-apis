package com.microblink.blinkcard.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class FileLog implements Log.LogWriter {
    private static String IlIllIlIIl;
    private PrintWriter llIIlIlIIl;

    public static synchronized void disableFileLogging() {
        FileLog fileLog = (FileLog) Log.getLogWriter();
        if (fileLog != null) {
            fileLog.llIIlIlIIl();
            Log.setLogWriter(null);
        }
    }

    public static synchronized void enableFileLogging(Context context) {
        Log.setLogWriter(new FileLog(context));
    }

    public static synchronized String getLogFolder(Context context) {
        String absolutePath;
        try {
            if (IlIllIlIIl == null) {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    absolutePath = Environment.getExternalStorageDirectory().toString();
                } else {
                    absolutePath = context != null ? context.getCacheDir().getAbsolutePath() : Environment.getDataDirectory().getAbsolutePath();
                }
                IlIllIlIIl = absolutePath + "/Documents/microblink";
                if (Log.getCurrentLogLevel().ordinal() >= Log.LogLevel.LOG_INFORMATION.ordinal()) {
                    LogInstrumentation.i("LOG", "Log folder will be " + IlIllIlIIl);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return IlIllIlIIl;
    }

    private void llIIlIlIIl() {
        synchronized (this) {
            try {
                PrintWriter printWriter = this.llIIlIlIIl;
                if (printWriter != null) {
                    printWriter.close();
                    this.llIIlIlIIl = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.microblink.blinkcard.util.Log.LogWriter
    public void writeLog(String str, String str2, String str3, Throwable th) {
        synchronized (this) {
            try {
                PrintWriter printWriter = this.llIIlIlIIl;
                if (printWriter != null) {
                    printWriter.write(str);
                    Timestamp timestamp = new Timestamp(new Date().getTime());
                    this.llIIlIlIIl.write(" (");
                    this.llIIlIlIIl.write(timestamp.toString());
                    this.llIIlIlIIl.write(") [");
                    this.llIIlIlIIl.write(str2);
                    this.llIIlIlIIl.write("] ");
                    this.llIIlIlIIl.write(str3);
                    this.llIIlIlIIl.write("\n");
                    if (th != null) {
                        th.printStackTrace(this.llIIlIlIIl);
                    }
                    this.llIIlIlIIl.flush();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private FileLog(Context context) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", "javaLog.txt");
        contentValues.put("mime_type", "text/plain");
        contentValues.put("relative_path", "Documents/microblink");
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = context.getContentResolver();
        Uri contentUri = MediaStore.Files.getContentUri("external_primary");
        Uri uriInsert = contentResolver.insert(contentUri, contentValues);
        if (uriInsert == null) {
            Bundle bundle = new Bundle();
            bundle.putString("android:query-arg-sql-selection", "_display_name = ? AND relative_path = ?");
            bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"javaLog.txt", "Documents/microblink/"});
            bundle.putInt("android:query-arg-match-pending", 1);
            Cursor cursorQuery = contentResolver.query(contentUri, new String[]{"_id"}, bundle, null);
            if (cursorQuery.getCount() == 1) {
                cursorQuery.moveToFirst();
                uriInsert = Uri.withAppendedPath(contentUri, cursorQuery.getString(0));
            }
            cursorQuery.close();
        }
        try {
            this.llIIlIlIIl = new PrintWriter(new BufferedWriter(new OutputStreamWriter(contentResolver.openOutputStream(uriInsert))));
        } catch (FileNotFoundException e) {
            LogInstrumentation.e("LOG", "Failed to create file writer!", e);
            this.llIIlIlIIl = null;
        } finally {
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues, null, null);
        }
    }
}
