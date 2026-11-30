package u90;

import android.content.Context;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class f {
    @Named("SQLITE_DB_NAME")
    static String a() {
        return "com.google.android.datatransport.events";
    }

    @Singleton
    @Named("PACKAGE_NAME")
    static String b(Context context) {
        return context.getPackageName();
    }

    @Named("SCHEMA_VERSION")
    static int c() {
        return t0.d;
    }

    static e d() {
        return e.a;
    }
}
