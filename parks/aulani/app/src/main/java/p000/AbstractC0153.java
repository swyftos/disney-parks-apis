package p000;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰΰαΰα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0153 {

    /* JADX INFO: renamed from: ййййй0439й, reason: contains not printable characters */
    private static final Logger f5560439 = LoggerFactory.getLogger((Class<?>) AbstractC0153.class);

    /* JADX INFO: renamed from: й043904390439й0439й, reason: contains not printable characters */
    private final InterfaceC0157 f5570439043904390439;

    /* JADX INFO: renamed from: й04390439йй0439й, reason: contains not printable characters */
    private final Runnable f558043904390439;

    /* JADX INFO: renamed from: й0439й0439й0439й, reason: contains not printable characters */
    private final InterfaceC0164 f559043904390439;

    /* JADX INFO: renamed from: й0439ййй0439й, reason: contains not printable characters */
    private final InterfaceC0599 f56004390439;

    /* JADX INFO: renamed from: йй04390439й0439й, reason: contains not printable characters */
    private boolean f561043904390439 = false;

    /* JADX INFO: renamed from: йй0439йй0439й, reason: contains not printable characters */
    private final Runnable f56204390439;

    /* JADX INFO: renamed from: ййй0439й0439й, reason: contains not printable characters */
    private final Context f56304390439;

    /* JADX INFO: renamed from: йййй04390439й, reason: contains not printable characters */
    private final InterfaceC0349 f56404390439;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰΰαΰα$αΰααΰΰα, reason: contains not printable characters */
    public private final class RunnableC0154 implements Runnable {
        private RunnableC0154() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC0153.this.mo774041A041A041A041A041A();
            } catch (Exception unused) {
                Logger unused2 = AbstractC0153.f5560439;
            }
            AbstractC0153.this.f561043904390439 = false;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααΰΰαΰα$ααααΰΰα, reason: contains not printable characters */
    public private final class RunnableC0155 implements Runnable {
        private RunnableC0155() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC0153.this.mo775041A041A041A041A()) {
                Logger unused = AbstractC0153.f5560439;
                AbstractC0153 abstractC0153 = AbstractC0153.this;
                abstractC0153.f561043904390439 = abstractC0153.mo776041A041A041A041A();
                return;
            }
            boolean zHasBlePermission = BleSupportHelper.hasBlePermission(AbstractC0153.this.f56304390439, AbstractC0153.this.f56404390439.bluetoothMode());
            Logger unused2 = AbstractC0153.f5560439;
            AbstractC0153 abstractC0154 = AbstractC0153.this;
            if (zHasBlePermission) {
                abstractC0154.m831041A041A041A041A(abstractC0154.m838041A041A041A().mo51804140414041404140414());
            } else {
                abstractC0154.m831041A041A041A041A(abstractC0154.m838041A041A041A().mo51804140414041404140414() * 10);
            }
        }
    }

    public AbstractC0153(InterfaceC0599 interfaceC0599, Context context, InterfaceC0164 interfaceC0164, InterfaceC0349 interfaceC0349, InterfaceC0157 interfaceC0157) {
        this.f56004390439 = interfaceC0599;
        this.f56304390439 = context;
        this.f559043904390439 = interfaceC0164;
        this.f5570439043904390439 = interfaceC0157;
        this.f56404390439 = interfaceC0349;
        this.f56204390439 = new RunnableC0155();
        this.f558043904390439 = new RunnableC0154();
    }

    /* JADX INFO: renamed from: К041A041A041A041AК041A */
    public abstract boolean mo774041A041A041A041A041A();

    /* JADX INFO: renamed from: К041A041A041AК041A041A, reason: contains not printable characters */
    public void m826041A041A041A041A041A() {
        m831041A041A041A041A(0L);
    }

    /* JADX INFO: renamed from: К041A041AК041A041A041A, reason: contains not printable characters */
    public void m827041A041A041A041A041A() {
        this.f5570439043904390439.mo860464046404640464();
    }

    /* JADX INFO: renamed from: К041A041AКК041A041A, reason: contains not printable characters */
    public Context m828041A041A041A041A() {
        return this.f56304390439;
    }

    /* JADX INFO: renamed from: К041AК041A041A041A041A, reason: contains not printable characters */
    public void m829041A041A041A041A041A() {
        this.f5570439043904390439.mo7804640464046404640464();
    }

    /* JADX INFO: renamed from: К041AК041A041AК041A */
    public abstract boolean mo775041A041A041A041A();

    /* JADX INFO: renamed from: К041AК041AК041A041A, reason: contains not printable characters */
    public synchronized boolean m830041A041A041A041A() {
        return this.f561043904390439;
    }

    /* JADX INFO: renamed from: К041AКК041A041A041A, reason: contains not printable characters */
    public void m831041A041A041A041A(long j) {
        this.f56004390439.mo217204450445(this.f56204390439, j);
    }

    /* JADX INFO: renamed from: К041AККК041A041A, reason: contains not printable characters */
    public void m832041A041A041A() {
        this.f5570439043904390439.mo7404640464046404640464();
    }

    /* JADX INFO: renamed from: КК041A041A041A041A041A, reason: contains not printable characters */
    public void m833041A041A041A041A041A() {
        this.f5570439043904390439.mo8204640464046404640464();
    }

    /* JADX INFO: renamed from: КК041A041A041AК041A */
    public abstract boolean mo776041A041A041A041A();

    /* JADX INFO: renamed from: КК041A041AК041A041A, reason: contains not printable characters */
    public void m834041A041A041A041A() {
        m8410434();
        m826041A041A041A041A041A();
    }

    /* JADX INFO: renamed from: КК041AК041A041A041A, reason: contains not printable characters */
    public void m835041A041A041A041A() {
        this.f5570439043904390439.mo7504640464046404640464();
    }

    /* JADX INFO: renamed from: КК041AКК041A041A, reason: contains not printable characters */
    public BluetoothManager m836041A041A041A() {
        return (BluetoothManager) this.f56304390439.getSystemService(C0441.m1559040F040F040F("\u0002\u000b\u0013\u0002\u0010\n\t\r\u007f", (char) (C0418.m1516046D046D046D() ^ 1672317524), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
    }

    /* JADX INFO: renamed from: ККК041A041A041A041A, reason: contains not printable characters */
    public void m837041A041A041A041A() {
        this.f56004390439.mo21740445(this.f56204390439);
        this.f56004390439.mo21760445(this.f558043904390439);
    }

    /* JADX INFO: renamed from: ККК041AК041A041A, reason: contains not printable characters */
    public InterfaceC0164 m838041A041A041A() {
        return this.f559043904390439;
    }

    /* JADX INFO: renamed from: КККК041A041A041A, reason: contains not printable characters */
    public void m839041A041A041A() {
        m831041A041A041A041A(0L);
    }

    /* JADX INFO: renamed from: ККККК041A041A, reason: contains not printable characters */
    public void m840041A041A() {
        this.f5570439043904390439.mo830464046404640464();
    }

    /* JADX INFO: renamed from: д0434ддддд, reason: contains not printable characters */
    public void m8410434() {
        m837041A041A041A041A();
    }
}
