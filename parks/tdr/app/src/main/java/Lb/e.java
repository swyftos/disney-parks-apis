package Lb;

import android.os.Bundle;

/* JADX INFO: compiled from: MonitoringData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class e {
    private final boolean a;
    private final org.altbeacon.beacon.e b;

    public e(boolean z, org.altbeacon.beacon.e eVar) {
        this.a = z;
        this.b = eVar;
    }

    public static e a(Bundle bundle) {
        bundle.setClassLoader(org.altbeacon.beacon.e.class.getClassLoader());
        return new e(bundle.getBoolean("inside"), bundle.get("region") != null ? (org.altbeacon.beacon.e) bundle.getSerializable("region") : null);
    }

    public org.altbeacon.beacon.e b() {
        return this.b;
    }

    public boolean c() {
        return this.a;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("region", this.b);
        bundle.putBoolean("inside", this.a);
        return bundle;
    }
}
