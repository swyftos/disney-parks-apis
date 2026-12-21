package p086g6;

import X5.c;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: compiled from: DataCollectionConfigStorage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f33628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f33629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33630d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f33627a = contextA;
        this.f33628b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f33629c = cVar;
        this.f33630d = c();
    }

    private static Context a(Context context) {
        return androidx.core.content.a.b(context);
    }

    private boolean c() {
        return this.f33628b.contains("firebase_data_collection_default_enabled") ? this.f33628b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f33627a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f33627a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public synchronized boolean b() {
        return this.f33630d;
    }
}
