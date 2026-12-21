package I5;

import W4.AbstractC2002j;
import W4.C2003k;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f2936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.e f2937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f2938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C2003k<Void> f2939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f2940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f2942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2003k<Void> f2943h;

    public r(com.google.firebase.e eVar) {
        Object obj = new Object();
        this.f2938c = obj;
        this.f2939d = new C2003k<>();
        this.f2940e = false;
        this.f2941f = false;
        this.f2943h = new C2003k<>();
        Context contextJ = eVar.j();
        this.f2937b = eVar;
        this.f2936a = C0879g.r(contextJ);
        Boolean boolB = b();
        this.f2942g = boolB == null ? a(contextJ) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.f2939d.e(null);
                    this.f2940e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolF = f(context);
        if (boolF == null) {
            this.f2941f = false;
            return null;
        }
        this.f2941f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolF));
    }

    private Boolean b() {
        if (!this.f2936a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f2941f = false;
        return Boolean.valueOf(this.f2936a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private void e(boolean z10) {
        String str;
        String str2 = z10 ? "ENABLED" : "DISABLED";
        if (this.f2942g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f2941f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        F5.f.f().b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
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
        } catch (PackageManager.NameNotFoundException e10) {
            F5.f.f().e("Could not read data collection permission from manifest", e10);
            return null;
        }
    }

    public void c(boolean z10) {
        if (!z10) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f2943h.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f2942g;
            zBooleanValue = bool != null ? bool.booleanValue() : this.f2937b.s();
            e(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public AbstractC2002j<Void> g() {
        AbstractC2002j<Void> abstractC2002jA;
        synchronized (this.f2938c) {
            abstractC2002jA = this.f2939d.a();
        }
        return abstractC2002jA;
    }

    public AbstractC2002j<Void> h(Executor executor) {
        return I.g(executor, this.f2943h.a(), g());
    }
}
