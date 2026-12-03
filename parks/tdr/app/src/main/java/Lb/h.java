package Lb;

import android.os.SystemClock;
import java.io.Serializable;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: RangedBeacon.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class h implements Serializable {
    public static long h = 5000;
    org.altbeacon.beacon.c c;
    private boolean a = true;
    protected long b = 0;
    protected transient k d = null;
    private int e = 0;
    private long f = 0;
    private long g = 0;

    public h(org.altbeacon.beacon.c cVar) {
        j(cVar);
    }

    private k d() {
        if (this.d == null) {
            try {
                this.d = (k) BeaconManager.N().getConstructors()[0].newInstance(new Object[0]);
            } catch (Exception unused) {
                Jb.d.b("RangedBeacon", "Could not construct RssiFilterImplClass %s", BeaconManager.N().getName());
            }
        }
        return this.d;
    }

    public void a(Integer num) {
        if (num.intValue() != 127) {
            this.a = true;
            this.b = SystemClock.elapsedRealtime();
            d().b(num);
        }
    }

    public void b() {
        if (d().d()) {
            Jb.d.a("RangedBeacon", "No measurements available to calculate running average", new Object[0]);
        } else {
            double dA = d().a();
            this.c.c0(dA);
            this.c.b0(d().c());
            Jb.d.a("RangedBeacon", "calculated new runningAverageRssi: %s", Double.valueOf(dA));
        }
        this.c.Z(this.e);
        this.c.U(this.f);
        this.c.Y(this.g);
        this.e = 0;
        this.f = 0L;
        this.g = 0L;
    }

    public org.altbeacon.beacon.c c() {
        return this.c;
    }

    public long e() {
        return SystemClock.elapsedRealtime() - this.b;
    }

    public boolean f() {
        return e() > h;
    }

    public boolean g() {
        return this.a;
    }

    public boolean h() {
        return d().d();
    }

    public void i(boolean z) {
        this.a = z;
    }

    public void j(org.altbeacon.beacon.c cVar) {
        this.e++;
        this.c = cVar;
        if (this.f == 0) {
            this.f = cVar.h();
        }
        this.g = cVar.A();
        a(Integer.valueOf(this.c.B()));
    }
}
