package nm;

import android.content.Context;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.Database;
import com.couchbase.lite.DatabaseConfiguration;
import com.couchbase.lite.internal.utils.FileUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class a {
    private static final int BUFFER_SIZE = 1024;
    private static final String DB_NAME = "db.sqlite3";

    public static boolean a(Context context, String str, String str2, DatabaseConfiguration databaseConfiguration) {
        InputStream inputStreamB;
        try {
            if (!Database.exists(str, context.getFilesDir()) && (inputStreamB = b(str2, context)) != null) {
                File file = new File(context.getFilesDir(), str);
                if (!file.mkdirs()) {
                    return false;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, DB_NAME));
                try {
                    byte[] bArr = new byte[BUFFER_SIZE];
                    while (true) {
                        int i = inputStreamB.read(bArr);
                        if (i <= 0) {
                            inputStreamB.close();
                            fileOutputStream.close();
                            Database.copy(file, str, databaseConfiguration);
                            FileUtils.eraseFileOrDir(file);
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    inputStreamB.close();
                    fileOutputStream.close();
                    throw th;
                }
            }
        } catch (FileNotFoundException | IOException | CouchbaseLiteException unused) {
        }
        return false;
    }

    private static InputStream b(String str, Context context) {
        return context.getClassLoader().getResourceAsStream(str + ".cblite2/" + DB_NAME);
    }

    public static boolean c(String str, Context context) {
        try {
            Database.delete(str, context.getFilesDir());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
