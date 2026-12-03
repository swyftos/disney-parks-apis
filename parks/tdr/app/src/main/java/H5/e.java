package H5;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class e implements C5.a.b {
    private J5.b a;
    private J5.b b;

    e() {
    }

    private static void b(J5.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.z(str, bundle);
    }

    private void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.a : this.b, str, bundle);
    }

    @Override // C5.a.b
    public void a(int i, Bundle bundle) {
        String string;
        I5.f.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(J5.b bVar) {
        this.b = bVar;
    }

    public void e(J5.b bVar) {
        this.a = bVar;
    }
}
