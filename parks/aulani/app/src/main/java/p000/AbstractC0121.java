package p000;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰΰαΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0121 {

    /* JADX INFO: renamed from: м043Cм043Cм043Cм, reason: contains not printable characters */
    private static final Logger f480043C043C043C = LoggerFactory.getLogger((Class<?>) AbstractC0121.class);

    /* JADX INFO: renamed from: м043C043Cм043C043Cм, reason: contains not printable characters */
    private final Context f482043C043C043C043C;

    /* JADX INFO: renamed from: м043Cмм043C043Cм, reason: contains not printable characters */
    private final InterfaceC0166 f483043C043C043C;

    /* JADX INFO: renamed from: мм043Cм043C043Cм, reason: contains not printable characters */
    private final InterfaceC0164 f485043C043C043C;

    /* JADX INFO: renamed from: мммм043C043Cм, reason: contains not printable characters */
    private final InterfaceC0599 f486043C043C;

    /* JADX INFO: renamed from: мм043C043Cм043Cм, reason: contains not printable characters */
    private final Runnable f484043C043C043C = new Runnable() { // from class: νεββρλνλοϕγώγθθ.αΰΰΰαΰΰ$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.mo7510434043404340434();
        }
    };

    /* JADX INFO: renamed from: м043C043C043Cм043Cм, reason: contains not printable characters */
    private final Runnable f481043C043C043C043C = new Runnable() { // from class: νεββρλνλοϕγώγθθ.αΰΰΰαΰΰ$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.mo74904340434043404340434();
        }
    };

    public AbstractC0121(InterfaceC0599 interfaceC0599, Context context, InterfaceC0166 interfaceC0166, InterfaceC0164 interfaceC0164) {
        this.f486043C043C = interfaceC0599;
        this.f482043C043C043C043C = context;
        this.f483043C043C043C = interfaceC0166;
        this.f485043C043C043C = interfaceC0164;
    }

    /* JADX INFO: renamed from: Ц042604260426ЦЦЦ, reason: contains not printable characters */
    public void m738042604260426() {
        if (BleSupportHelper.isBleEnabled(this.f482043C043C043C043C)) {
            this.f486043C043C.mo217204450445(this.f484043C043C043C, 0L);
        }
    }

    /* JADX INFO: renamed from: Ц04260426ЦЦЦЦ, reason: contains not printable characters */
    public InterfaceC0164 m73904260426() {
        return this.f485043C043C043C;
    }

    /* JADX INFO: renamed from: Ц0426Ц0426ЦЦЦ, reason: contains not printable characters */
    public void m74004260426() {
        m7470426();
        m738042604260426();
    }

    /* JADX INFO: renamed from: Ц0426ЦЦ0426ЦЦ, reason: contains not printable characters */
    public void m74104260426() {
        m7470426();
    }

    /* JADX INFO: renamed from: Ц0426ЦЦЦЦЦ, reason: contains not printable characters */
    public InterfaceC0166 m7420426() {
        return this.f483043C043C043C;
    }

    /* JADX INFO: renamed from: ЦЦ04260426ЦЦЦ, reason: contains not printable characters */
    public void m74304260426() {
        m738042604260426();
    }

    /* JADX INFO: renamed from: ЦЦ0426Ц0426ЦЦ, reason: contains not printable characters */
    public abstract boolean mo74404260426(String str, byte[] bArr);

    /* JADX INFO: renamed from: ЦЦ0426ЦЦЦЦ, reason: contains not printable characters */
    public Context m7450426() {
        return this.f482043C043C043C043C;
    }

    /* JADX INFO: renamed from: ЦЦЦ0426ЦЦЦ, reason: contains not printable characters */
    public InterfaceC0599 m7460426() {
        return this.f486043C043C;
    }

    /* JADX INFO: renamed from: ЦЦЦЦ0426ЦЦ, reason: contains not printable characters */
    public void m7470426() {
        this.f486043C043C.mo21740445(this.f484043C043C043C);
        this.f486043C043C.mo21760445(this.f481043C043C043C043C);
    }

    /* JADX INFO: renamed from: д04340434д043404340434, reason: contains not printable characters */
    public abstract void mo74804340434043404340434(boolean z);

    /* JADX INFO: renamed from: д0434д0434043404340434, reason: contains not printable characters */
    public abstract boolean mo74904340434043404340434();

    /* JADX INFO: renamed from: дд04340434043404340434, reason: contains not printable characters */
    public BluetoothManager m75004340434043404340434() {
        return (BluetoothManager) this.f482043C043C043C043C.getSystemService(C0441.m1557040F040F040F040F("doyjzvw}r", (char) (C0418.m1516046D046D046D() ^ 1672317551), (char) (C0421.m1523046D046D046D046D() ^ (-2116079619)), (char) (C0420.m1522046D046D() ^ 831682820)));
    }

    /* JADX INFO: renamed from: ддд0434043404340434, reason: contains not printable characters */
    public abstract boolean mo7510434043404340434();
}
