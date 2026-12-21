package Lb;

import android.os.SystemClock;
import java.io.Serializable;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: RegionMonitoringState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class j implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7342d = "j";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7343a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7344b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f7345c;

    public j(a aVar) {
        this.f7345c = aVar;
    }

    public a a() {
        return this.f7345c;
    }

    public boolean b() {
        return this.f7343a;
    }

    public boolean c() {
        this.f7344b = SystemClock.elapsedRealtime();
        if (this.f7343a) {
            return false;
        }
        this.f7343a = true;
        return true;
    }

    public void d() {
        this.f7343a = false;
        this.f7344b = 0L;
    }

    public boolean e() {
        if (!this.f7343a || this.f7344b <= 0 || SystemClock.elapsedRealtime() - this.f7344b <= BeaconManager.L()) {
            return false;
        }
        Jb.d.a(f7342d, "We are newly outside the region because the lastSeenTime of %s was %s seconds ago, and that is over the expiration duration of %s", Long.valueOf(this.f7344b), Long.valueOf(SystemClock.elapsedRealtime() - this.f7344b), Long.valueOf(BeaconManager.L()));
        d();
        return true;
    }
}
