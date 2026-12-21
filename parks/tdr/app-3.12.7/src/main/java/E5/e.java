package E5;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class e implements z5.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G5.b f1853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G5.b f1854b;

    e() {
    }

    private static void b(G5.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.z(str, bundle);
    }

    private void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f1853a : this.f1854b, str, bundle);
    }

    @Override // z5.a.b
    public void a(int i10, Bundle bundle) {
        String string;
        F5.f.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i10), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(G5.b bVar) {
        this.f1854b = bVar;
    }

    public void e(G5.b bVar) {
        this.f1853a = bVar;
    }
}
