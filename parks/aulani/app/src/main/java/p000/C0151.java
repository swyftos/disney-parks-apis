package p000;

import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰΰΰαα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0151 {

    /* JADX INFO: renamed from: ш0448шшш04480448, reason: contains not printable characters */
    private static final int f547044804480448 = -127;

    /* JADX INFO: renamed from: шшшшш04480448, reason: contains not printable characters */
    public static final int f54804480448 = 50;

    /* JADX INFO: renamed from: ш04480448шш04480448, reason: contains not printable characters */
    private final Queue<Long> f5490448044804480448;

    /* JADX INFO: renamed from: ш0448ш0448ш04480448, reason: contains not printable characters */
    private int f5500448044804480448;

    /* JADX INFO: renamed from: шш04480448ш04480448, reason: contains not printable characters */
    private long f5510448044804480448;

    /* JADX INFO: renamed from: шш0448шш04480448, reason: contains not printable characters */
    private final SignalFilter f552044804480448;

    /* JADX INFO: renamed from: шшш0448ш04480448, reason: contains not printable characters */
    private int f553044804480448;

    public C0151() {
        this(new AmnesiacArmaSignalFilter(0.6d, 2000L));
    }

    public C0151(SignalFilter signalFilter) {
        this.f5490448044804480448 = new ArrayDeque(50);
        this.f552044804480448 = signalFilter;
        this.f553044804480448 = f547044804480448;
    }

    /* JADX INFO: renamed from: К041A041A041AК041AК, reason: contains not printable characters */
    public int m816041A041A041A041A() {
        return this.f5500448044804480448;
    }

    /* JADX INFO: renamed from: К041AК041AК041AК, reason: contains not printable characters */
    public long m817041A041A041A() {
        return this.f5510448044804480448;
    }

    /* JADX INFO: renamed from: КК041A041AК041AК, reason: contains not printable characters */
    public int m818041A041A041A() {
        return this.f553044804480448;
    }

    /* JADX INFO: renamed from: ККК041AК041AК, reason: contains not printable characters */
    public void m819041A041A(int i, long j, RssiSensitivity rssiSensitivity) {
        this.f5510448044804480448 = j;
        this.f553044804480448 = rssiSensitivity.value() + ((int) this.f552044804480448.filter(i));
        this.f5500448044804480448 = i;
        this.f5490448044804480448.add(Long.valueOf(j));
        if (this.f5490448044804480448.size() > 50) {
            this.f5490448044804480448.remove();
        }
    }

    /* JADX INFO: renamed from: КККК041A041AК, reason: contains not printable characters */
    public Collection<Long> m820041A041A() {
        return this.f5490448044804480448;
    }
}
