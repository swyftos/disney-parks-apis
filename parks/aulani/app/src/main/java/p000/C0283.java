package p000;

import com.assaabloy.mobilekeys.api.ble.Device;
import com.assaabloy.mobilekeys.api.ble.Movement;
import com.assaabloy.mobilekeys.api.ble.RssiSensitivity;
import com.assaabloy.mobilekeys.api.ble.filter.AmnesiacArmaSignalFilter;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐκϐϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0283 extends Device {

    /* JADX INFO: renamed from: ш0448ш0448шшш, reason: contains not printable characters */
    private static final int f92604480448 = 15;

    /* JADX INFO: renamed from: ш044804480448шшш, reason: contains not printable characters */
    private final C0151 f927044804480448;

    /* JADX INFO: renamed from: ш0448шш0448шш, reason: contains not printable characters */
    private Movement f92804480448;

    /* JADX INFO: renamed from: шш04480448шшш, reason: contains not printable characters */
    public C0148 f92904480448;

    /* JADX INFO: renamed from: шш0448ш0448шш, reason: contains not printable characters */
    private int f93004480448;

    /* JADX INFO: renamed from: шшшш0448шш, reason: contains not printable characters */
    private boolean f9310448;

    public C0283(String str, String str2, C0148 c0148) {
        this(str, str2, c0148, new AmnesiacArmaSignalFilter(0.6d, 2000L));
    }

    public C0283(String str, String str2, C0148 c0148, SignalFilter signalFilter) {
        super(str, str2);
        this.f9310448 = false;
        this.f92804480448 = Movement.STATIC;
        this.f93004480448 = Integer.MIN_VALUE;
        this.f92904480448 = c0148;
        this.f927044804480448 = new C0151(signalFilter);
    }

    /* JADX INFO: renamed from: ћ045Bћћ045Bћ045B, reason: contains not printable characters */
    private void m1172045B045B045B(int i) {
        int i2 = i - this.f93004480448;
        if (i2 > f92604480448) {
            this.f92804480448 = Movement.TOWARDS;
            this.f93004480448 = i;
        } else if (i2 >= -15) {
            this.f92804480448 = Movement.STATIC;
        } else {
            this.f92804480448 = Movement.AWAY;
            this.f93004480448 = i;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0283) {
            return super.address().equals(((C0283) obj).address());
        }
        return false;
    }

    public int hashCode() {
        return address().hashCode();
    }

    /* JADX INFO: renamed from: ћ045B045B045Bћћ045B, reason: contains not printable characters */
    public void m1173045B045B045B045B() {
        this.f9310448 = true;
    }

    /* JADX INFO: renamed from: ћ045B045Bћћћ045B, reason: contains not printable characters */
    public C0148 m1174045B045B045B() {
        return this.f92904480448;
    }

    /* JADX INFO: renamed from: ћ045Bћ045Bћћ045B, reason: contains not printable characters */
    public C0151 m1175045B045B045B() {
        return this.f927044804480448;
    }

    /* JADX INFO: renamed from: ћћ045B045Bћћ045B, reason: contains not printable characters */
    public boolean m1176045B045B045B() {
        return this.f9310448;
    }

    /* JADX INFO: renamed from: ћћ045Bћ045Bћ045B, reason: contains not printable characters */
    public void m1177045B045B045B(int i, long j, RssiSensitivity rssiSensitivity) {
        if (i < 0) {
            this.f927044804480448.m819041A041A(i, j, rssiSensitivity);
            m1172045B045B045B(this.f927044804480448.m818041A041A041A());
        }
    }

    /* JADX INFO: renamed from: ћћћ045Bћћ045B, reason: contains not printable characters */
    public Movement m1178045B045B() {
        return this.f92804480448;
    }

    /* JADX INFO: renamed from: ћћћћ045Bћ045B, reason: contains not printable characters */
    public void m1179045B045B(C0254 c0254, C0148 c0148, RssiSensitivity rssiSensitivity) {
        int iM1123045B045B045B = c0254.m1123045B045B045B();
        long jM1124045B045B045B045B = c0254.m1124045B045B045B045B();
        this.f92904480448 = c0148;
        setName(c0148.m804041A041A041A041A());
        m1177045B045B045B(iM1123045B045B045B, jM1124045B045B045B045B, rssiSensitivity);
    }
}
