package Lb;

import android.os.SystemClock;
import java.io.Serializable;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: RangedBeacon.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class h implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f7332h = 5000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    org.altbeacon.beacon.c f7335c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7333a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f7334b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient k f7336d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7337e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f7338f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f7339g = 0;

    public h(org.altbeacon.beacon.c cVar) {
        j(cVar);
    }

    private k d() {
        if (this.f7336d == null) {
            try {
                this.f7336d = (k) BeaconManager.N().getConstructors()[0].newInstance(new Object[0]);
            } catch (Exception unused) {
                Jb.d.b("RangedBeacon", "Could not construct RssiFilterImplClass %s", BeaconManager.N().getName());
            }
        }
        return this.f7336d;
    }

    public void a(Integer num) {
        if (num.intValue() != 127) {
            this.f7333a = true;
            this.f7334b = SystemClock.elapsedRealtime();
            d().b(num);
        }
    }

    public void b() {
        if (d().d()) {
            Jb.d.a("RangedBeacon", "No measurements available to calculate running average", new Object[0]);
        } else {
            double dA = d().a();
            this.f7335c.c0(dA);
            this.f7335c.b0(d().c());
            Jb.d.a("RangedBeacon", "calculated new runningAverageRssi: %s", Double.valueOf(dA));
        }
        this.f7335c.Z(this.f7337e);
        this.f7335c.U(this.f7338f);
        this.f7335c.Y(this.f7339g);
        this.f7337e = 0;
        this.f7338f = 0L;
        this.f7339g = 0L;
    }

    public org.altbeacon.beacon.c c() {
        return this.f7335c;
    }

    public long e() {
        return SystemClock.elapsedRealtime() - this.f7334b;
    }

    public boolean f() {
        return e() > f7332h;
    }

    public boolean g() {
        return this.f7333a;
    }

    public boolean h() {
        return d().d();
    }

    public void i(boolean z10) {
        this.f7333a = z10;
    }

    public void j(org.altbeacon.beacon.c cVar) {
        this.f7337e++;
        this.f7335c = cVar;
        if (this.f7338f == 0) {
            this.f7338f = cVar.h();
        }
        this.f7339g = cVar.z();
        a(Integer.valueOf(this.f7335c.A()));
    }
}
