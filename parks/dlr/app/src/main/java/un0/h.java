package un0;

import android.os.SystemClock;
import java.io.Serializable;
import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class h implements Serializable {
    public static long h = 5000;
    Beacon c;
    private boolean a = true;
    protected long b = 0;
    protected transient k d = null;
    private int e = 0;
    private long f = 0;
    private long g = 0;

    public h(Beacon beacon) {
        j(beacon);
    }

    private k d() {
        if (this.d == null) {
            try {
                this.d = (k) pn0.c.M().getConstructors()[0].newInstance(null);
            } catch (Exception unused) {
                sn0.e.b("RangedBeacon", "Could not construct RssiFilterImplClass %s", pn0.c.M().getName());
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
        if (d().c()) {
            sn0.e.a("RangedBeacon", "No measurements available to calculate running average", new Object[0]);
        } else {
            double dA = d().a();
            this.c.F(dA);
            this.c.E(d().d());
            sn0.e.a("RangedBeacon", "calculated new runningAverageRssi: %s", Double.valueOf(dA));
        }
        this.c.B(this.e);
        this.c.y(this.f);
        this.c.A(this.g);
        this.e = 0;
        this.f = 0L;
        this.g = 0L;
    }

    public Beacon c() {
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
        return d().c();
    }

    public void i(boolean z) {
        this.a = z;
    }

    public void j(Beacon beacon) {
        this.e++;
        this.c = beacon;
        if (this.f == 0) {
            this.f = beacon.g();
        }
        this.g = beacon.n();
        a(Integer.valueOf(this.c.p()));
    }
}
