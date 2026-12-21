package com.disney.wdpro.dash.couchbase.utils;

import android.content.Context;
import com.couchbase.lite.AbstractDatabase;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.Database;
import com.couchbase.lite.DatabaseConfiguration;
import com.couchbase.lite.internal.utils.FileUtils;
import com.disney.wdpro.dlog.DLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CopyUtils {
    private CopyUtils() {
    }

    public static boolean copyCouchbaseDatabase(Context context, String str, String str2, DatabaseConfiguration databaseConfiguration) {
        InputStream preloadedDbInputStream;
        try {
            if (!AbstractDatabase.exists(str, context.getFilesDir()) && (preloadedDbInputStream = getPreloadedDbInputStream(str2, context)) != null) {
                File file = new File(context.getFilesDir(), str);
                if (!file.mkdirs()) {
                    return false;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "db.sqlite3"));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = preloadedDbInputStream.read(bArr);
                        if (i > 0) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            preloadedDbInputStream.close();
                            fileOutputStream.close();
                            Database.copy(file, str, databaseConfiguration);
                            FileUtils.eraseFileOrDir(file);
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    preloadedDbInputStream.close();
                    fileOutputStream.close();
                    throw th;
                }
            }
            return false;
        } catch (CouchbaseLiteException e) {
            DLog.e("Exception while copying preloaded database", e);
            return false;
        } catch (FileNotFoundException e2) {
            DLog.e("File not found in directory", e2);
            return false;
        } catch (IOException e3) {
            DLog.e("IO exception while opening or closing", e3);
            return false;
        }
    }

    public static boolean removeCorruptedDB(String str, Context context) {
        try {
            AbstractDatabase.delete(str, context.getFilesDir());
            return true;
        } catch (Exception e) {
            DLog.e("Exception trying to deleted database.", e);
            return false;
        }
    }

    private static InputStream getPreloadedDbInputStream(String str, Context context) {
        return context.getClassLoader().getResourceAsStream(str + ".cblite2/db.sqlite3");
    }
}
