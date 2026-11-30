package td;

import android.database.sqlite.SQLiteDatabase;
import ed.k0;
import ed.t;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class i {
    public static boolean a(String str) {
        try {
            File fileS = k0.f().e().s();
            if (fileS != null && !m.a(str)) {
                return SQLiteDatabase.deleteDatabase(new File(fileS, str));
            }
            return false;
        } catch (Exception unused) {
            t.a("MobileCore", "SQLiteUtils", "Failed to delete (%s) in cache folder.", str);
            return false;
        }
    }
}
