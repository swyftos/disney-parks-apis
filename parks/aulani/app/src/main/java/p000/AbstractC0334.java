package p000;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.BluetoothStateChangeReceiver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκϐκϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0334 implements BluetoothStateChangeReceiver.BluetoothStateChangedListener, InterfaceC0167 {

    /* JADX INFO: renamed from: ѹ047904790479ѹ04790479, reason: contains not printable characters */
    private static final Logger f107504790479047904790479 = LoggerFactory.getLogger((Class<?>) AbstractC0334.class);

    /* JADX INFO: renamed from: ѹѹ04790479ѹ04790479, reason: contains not printable characters */
    public static final long f10760479047904790479 = 1000;

    /* JADX INFO: renamed from: ш0448шшшшш, reason: contains not printable characters */
    private boolean f10770448 = false;

    /* JADX INFO: renamed from: шш0448шшшш, reason: contains not printable characters */
    private boolean f10780448 = false;

    /* JADX INFO: renamed from: ѹ04790479ѹ047904790479, reason: contains not printable characters */
    public final Runnable f107904790479047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹ0479047904790479, reason: contains not printable characters */
    private final BluetoothStateChangeReceiver f108004790479047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹѹ047904790479, reason: contains not printable characters */
    public final InterfaceC0349 f10810479047904790479;

    /* JADX INFO: renamed from: ѹѹ04790479047904790479, reason: contains not printable characters */
    private final InterfaceC0341 f108204790479047904790479;

    /* JADX INFO: renamed from: ѹѹ0479ѹ047904790479, reason: contains not printable characters */
    public final Runnable f10830479047904790479;

    /* JADX INFO: renamed from: ѹѹѹ0479047904790479, reason: contains not printable characters */
    public final Context f10840479047904790479;

    /* JADX INFO: renamed from: ѹѹѹѹ047904790479, reason: contains not printable characters */
    public final InterfaceC0599 f1085047904790479;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκϐκϐϐ$κκκκϐϐϐ, reason: contains not printable characters */
    public private final class RunnableC0335 implements Runnable {
        private RunnableC0335() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC0334.this.mo734045B045B045B();
            } catch (Exception unused) {
                Logger unused2 = AbstractC0334.f107504790479047904790479;
            }
            AbstractC0334.this.f10770448 = false;
            AbstractC0334.this.f108204790479047904790479.mo236047E047E047E047E047E();
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκϐκϐϐ$κϐϐϐκϐϐ, reason: contains not printable characters */
    public private final class RunnableC0336 implements Runnable {
        private RunnableC0336() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC0334.this.mo1188045B045B045B045B()) {
                Logger unused = AbstractC0334.f107504790479047904790479;
                AbstractC0334 abstractC0334 = AbstractC0334.this;
                abstractC0334.f10770448 = abstractC0334.mo736045B045B();
            }
            if (AbstractC0334.this.f10770448) {
                AbstractC0334.this.f108204790479047904790479.mo234047E047E047E047E047E();
                return;
            }
            AbstractC0334 abstractC0335 = AbstractC0334.this;
            boolean zHasBlePermission = BleSupportHelper.hasBlePermission(abstractC0335.f10840479047904790479, abstractC0335.f10810479047904790479.bluetoothMode());
            Logger unused2 = AbstractC0334.f107504790479047904790479;
            AbstractC0334 abstractC0336 = AbstractC0334.this;
            if (zHasBlePermission) {
                abstractC0336.m1273045B045B045B045B045B(1000L);
            } else {
                abstractC0336.m1273045B045B045B045B045B(10000L);
            }
        }
    }

    public AbstractC0334(Context context, InterfaceC0599 interfaceC0599, InterfaceC0341 interfaceC0341, InterfaceC0349 interfaceC0349) {
        this.f10840479047904790479 = context;
        this.f1085047904790479 = interfaceC0599;
        this.f10810479047904790479 = interfaceC0349;
        this.f108204790479047904790479 = interfaceC0341;
        this.f10830479047904790479 = new RunnableC0336();
        this.f107904790479047904790479 = new RunnableC0335();
        this.f108004790479047904790479 = new BluetoothStateChangeReceiver(this, context);
    }

    public void onBluetoothDisabled() {
        m1286045B();
    }

    public void onBluetoothEnabled() {
        m1273045B045B045B045B045B(1000L);
    }

    /* JADX INFO: renamed from: є045404540454є0454є */
    public abstract void mo2120454045404540454();

    /* JADX INFO: renamed from: єє045404540454єє */
    public abstract void mo223045404540454();

    /* JADX INFO: renamed from: ћ045B045B045B045B045Bћ, reason: contains not printable characters */
    public final void m1273045B045B045B045B045B(long j) {
        this.f1085047904790479.mo217204450445(this.f10830479047904790479, j);
    }

    /* JADX INFO: renamed from: ћ045B045B045B045Bћћ */
    public abstract boolean mo1188045B045B045B045B();

    /* JADX INFO: renamed from: ћ045B045B045Bћ045Bћ, reason: contains not printable characters */
    public boolean m1274045B045B045B045B() {
        return BleSupportHelper.isBleEnabled(this.f10840479047904790479);
    }

    /* JADX INFO: renamed from: ћ045B045Bћ045B045Bћ, reason: contains not printable characters */
    public void m1275045B045B045B045B() {
        m1286045B();
        if (this.f10780448) {
            return;
        }
        m1273045B045B045B045B045B(0L);
    }

    /* JADX INFO: renamed from: ћ045B045Bћћ045Bћ */
    public abstract boolean mo734045B045B045B();

    /* JADX INFO: renamed from: ћ045Bћ045B045B045Bћ, reason: contains not printable characters */
    public void m1276045B045B045B045B() {
        m1273045B045B045B045B045B(0L);
    }

    /* JADX INFO: renamed from: ћ045Bћ045Bћ045Bћ, reason: contains not printable characters */
    public BluetoothAdapter m1277045B045B045B() {
        return ((BluetoothManager) this.f10840479047904790479.getSystemService(C0441.m1559040F040F040F("\u001e'/\u001e,&%)\u001c", (char) (C0419.m1520046D046D046D() ^ 402053400), (char) (C0418.m1516046D046D046D() ^ 1672317491)))).getAdapter();
    }

    /* JADX INFO: renamed from: ћ045Bћћ045B045Bћ, reason: contains not printable characters */
    public boolean m1278045B045B045B() {
        return this.f10780448;
    }

    /* JADX INFO: renamed from: ћ045Bћћћ045Bћ */
    public abstract void mo1190045B045B();

    /* JADX INFO: renamed from: ћ045Bћћћћ045B, reason: contains not printable characters */
    public final void m1279045B045B() {
        mo737045B045B();
        this.f108004790479047904790479.unRegister();
        mo734045B045B045B();
    }

    /* JADX INFO: renamed from: ћћ045B045B045B045Bћ, reason: contains not printable characters */
    public void m1280045B045B045B045B() {
        m1273045B045B045B045B045B(1000L);
    }

    /* JADX INFO: renamed from: ћћ045B045Bћ045Bћ, reason: contains not printable characters */
    public void m1281045B045B045B(C0254 c0254) {
        this.f108204790479047904790479.mo22904540454(c0254);
    }

    /* JADX INFO: renamed from: ћћ045Bћ045B045Bћ, reason: contains not printable characters */
    public final void m1282045B045B045B() {
        mo1190045B045B();
        this.f108004790479047904790479.unRegister();
        mo734045B045B045B();
    }

    /* JADX INFO: renamed from: ћћ045Bћћ045Bћ */
    public abstract boolean mo736045B045B();

    /* JADX INFO: renamed from: ћћћ045B045B045Bћ, reason: contains not printable characters */
    public void m1283045B045B045B(boolean z) {
        this.f10780448 = z;
    }

    /* JADX INFO: renamed from: ћћћ045Bћ045Bћ */
    public abstract void mo737045B045B();

    /* JADX INFO: renamed from: ћћћћ045B045Bћ, reason: contains not printable characters */
    public boolean m1284045B045B() {
        return this.f10770448;
    }

    /* JADX INFO: renamed from: ћћћћћ045Bћ, reason: contains not printable characters */
    public void m1285045B() {
        this.f108004790479047904790479.register();
    }

    /* JADX INFO: renamed from: ћћћћћћ045B, reason: contains not printable characters */
    public void m1286045B() {
        this.f1085047904790479.mo21740445(this.f10830479047904790479);
        this.f1085047904790479.mo21760445(this.f107904790479047904790479);
    }
}
