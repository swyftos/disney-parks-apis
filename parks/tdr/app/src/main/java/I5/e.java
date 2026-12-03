package I5;

import L5.C0223g;
import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class e {
    private final Context a;
    private b b = null;

    /* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
    private class b {
        private final String a;
        private final String b;

        private b() {
            int iQ = C0223g.q(e.this.a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iQ == 0) {
                if (!e.this.c("flutter_assets/NOTICES.Z")) {
                    this.a = null;
                    this.b = null;
                    return;
                } else {
                    this.a = "Flutter";
                    this.b = null;
                    f.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.a = "Unity";
            String string = e.this.a.getResources().getString(iQ);
            this.b = string;
            f.f().i("Unity Editor version is: " + string);
        }
    }

    public e(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.b == null) {
            this.b = new b();
        }
        return this.b;
    }

    public String d() {
        return f().a;
    }

    public String e() {
        return f().b;
    }
}
