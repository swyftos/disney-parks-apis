package L5;

import X4.AbstractC0766j;
import X4.C0767k;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class r {
    private final SharedPreferences a;
    private final com.google.firebase.e b;
    private final Object c;
    C0767k<Void> d;
    boolean e;
    private boolean f;
    private Boolean g;
    private final C0767k<Void> h;

    public r(com.google.firebase.e eVar) {
        Object obj = new Object();
        this.c = obj;
        this.d = new C0767k<>();
        this.e = false;
        this.f = false;
        this.h = new C0767k<>();
        Context contextJ = eVar.j();
        this.b = eVar;
        this.a = C0223g.r(contextJ);
        Boolean boolB = b();
        this.g = boolB == null ? a(contextJ) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.d.e(null);
                    this.e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolF = f(context);
        if (boolF == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolF));
    }

    private Boolean b() {
        if (!this.a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f = false;
        return Boolean.valueOf(this.a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private void e(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        I5.f.f().b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    private static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            I5.f.f().e("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    public void c(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.h.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.g;
            zBooleanValue = bool != null ? bool.booleanValue() : this.b.s();
            e(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public AbstractC0766j<Void> g() {
        AbstractC0766j<Void> abstractC0766jA;
        synchronized (this.c) {
            abstractC0766jA = this.d.a();
        }
        return abstractC0766jA;
    }

    public AbstractC0766j<Void> h(Executor executor) {
        return I.g(executor, this.h.a(), g());
    }
}
