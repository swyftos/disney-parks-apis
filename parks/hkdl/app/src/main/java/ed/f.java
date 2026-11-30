package ed;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class f implements g {
    private final Map<String, e> a = new HashMap();

    f() {
    }

    private File b(String str) {
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            t.a("Services", "DataQueueService", "Failed to create DataQueue for database (%s), the ApplicationContext is null", str);
            return null;
        }
        String strI = com.adobe.marketing.mobile.internal.util.g.i(str);
        File databasePath = applicationContext.getDatabasePath(strI);
        if (!databasePath.exists()) {
            try {
                File fileS = k0.f().e().s();
                if (fileS != null) {
                    File file = new File(fileS, strI);
                    if (file.exists()) {
                        com.adobe.marketing.mobile.internal.util.g.f(file, databasePath);
                        t.a("Services", "DataQueueService", "Successfully moved DataQueue for database (%s) from cache directory to database directory", str);
                    }
                }
            } catch (Exception unused) {
                t.a("Services", "DataQueueService", "Failed to move DataQueue for database (%s) from cache directory to database directory", str);
                return databasePath;
            }
        }
        return databasePath;
    }

    @Override // ed.g
    public e a(String str) {
        if (td.m.a(str)) {
            t.f("Services", "DataQueueService", "Failed to create DataQueue, database name is null", new Object[0]);
            return null;
        }
        e eVar = this.a.get(str);
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            try {
                e eVar2 = this.a.get(str);
                if (eVar2 == null) {
                    File fileB = b(str);
                    if (fileB == null) {
                        t.f("Services", "DataQueueService", "Failed to create DataQueue for database (%s).", str);
                        return null;
                    }
                    j0 j0Var = new j0(str, fileB.getPath());
                    this.a.put(str, j0Var);
                    eVar2 = j0Var;
                }
                return eVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
