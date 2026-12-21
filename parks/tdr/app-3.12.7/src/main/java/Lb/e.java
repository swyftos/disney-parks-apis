package Lb;

import android.os.Bundle;

/* JADX INFO: compiled from: MonitoringData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.altbeacon.beacon.e f7322b;

    public e(boolean z10, org.altbeacon.beacon.e eVar) {
        this.f7321a = z10;
        this.f7322b = eVar;
    }

    public static e a(Bundle bundle) {
        bundle.setClassLoader(org.altbeacon.beacon.e.class.getClassLoader());
        return new e(bundle.getBoolean("inside"), bundle.get("region") != null ? (org.altbeacon.beacon.e) bundle.getSerializable("region") : null);
    }

    public org.altbeacon.beacon.e b() {
        return this.f7322b;
    }

    public boolean c() {
        return this.f7321a;
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putSerializable("region", this.f7322b);
        bundle.putBoolean("inside", this.f7321a);
        return bundle;
    }
}
