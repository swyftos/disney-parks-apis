package p000;

import com.assaabloy.mobilekeys.api.ble.Movement;
import com.assaabloy.mobilekeys.api.ble.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐκκκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0278 extends Reader {

    /* JADX INFO: renamed from: Х0425042504250425Х0425, reason: contains not printable characters */
    private final int f91904250425042504250425;

    /* JADX INFO: renamed from: Х0425ХХХ04250425, reason: contains not printable characters */
    private final Movement f920042504250425;

    /* JADX INFO: renamed from: ХХ042504250425Х0425, reason: contains not printable characters */
    private final int f9210425042504250425;

    /* JADX INFO: renamed from: ХХ0425ХХ04250425, reason: contains not printable characters */
    private final Collection<Long> f922042504250425;

    /* JADX INFO: renamed from: ХХХХХ04250425, reason: contains not printable characters */
    private final long f92304250425;

    public C0278(int i, int i2, long j, String str, String str2, C0148 c0148, Movement movement, Collection<Long> collection) {
        super(str, str2, c0148);
        this.f9210425042504250425 = i;
        this.f91904250425042504250425 = i2;
        this.f92304250425 = j;
        this.f920042504250425 = movement;
        this.f922042504250425 = Collections.unmodifiableCollection(new ArrayList(collection));
    }

    public Movement getMovement() {
        return this.f920042504250425;
    }

    public long lastScanTimeStamp() {
        return this.f92304250425;
    }

    public int rawRssi() {
        return this.f91904250425042504250425;
    }

    public int rssi() {
        return this.f9210425042504250425;
    }

    public Collection<Long> scanHistory() {
        return this.f922042504250425;
    }
}
