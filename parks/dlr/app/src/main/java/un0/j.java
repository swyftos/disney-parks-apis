package un0;

import android.os.SystemClock;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class j implements Serializable {
    private static final String e = "j";
    private final a c;
    private boolean a = false;
    private long b = 0;
    private transient boolean d = false;

    public j(a aVar) {
        this.c = aVar;
    }

    public boolean a() {
        return this.d;
    }

    public a b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public boolean d() {
        this.b = SystemClock.elapsedRealtime();
        if (this.a) {
            return false;
        }
        this.a = true;
        return true;
    }

    public void e() {
        this.a = false;
        this.b = 0L;
    }

    public boolean f() {
        if (!this.a || this.b <= 0 || SystemClock.elapsedRealtime() - this.b <= pn0.c.K()) {
            return false;
        }
        sn0.e.a(e, "We are newly outside the region because the lastSeenTime of %s was %s seconds ago, and that is over the expiration duration of %s", Long.valueOf(this.b), Long.valueOf(SystemClock.elapsedRealtime() - this.b), Long.valueOf(pn0.c.K()));
        e();
        return true;
    }

    public void g(boolean z) {
        this.d = z;
    }
}
