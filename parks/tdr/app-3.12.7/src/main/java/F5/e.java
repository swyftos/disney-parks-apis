package F5;

import I5.C0879g;
import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f2008b = null;

    /* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2010b;

        private b() {
            int iQ = C0879g.q(e.this.f2007a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iQ == 0) {
                if (!e.this.c("flutter_assets/NOTICES.Z")) {
                    this.f2009a = null;
                    this.f2010b = null;
                    return;
                } else {
                    this.f2009a = "Flutter";
                    this.f2010b = null;
                    f.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.f2009a = "Unity";
            String string = e.this.f2007a.getResources().getString(iQ);
            this.f2010b = string;
            f.f().i("Unity Editor version is: " + string);
        }
    }

    public e(Context context) {
        this.f2007a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.f2007a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f2007a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.f2008b == null) {
            this.f2008b = new b();
        }
        return this.f2008b;
    }

    public String d() {
        return f().f2009a;
    }

    public String e() {
        return f().f2010b;
    }
}
