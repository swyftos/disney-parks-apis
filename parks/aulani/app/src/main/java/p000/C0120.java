package p000;

import android.bluetooth.le.ScanSettings;
import android.content.Context;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰΰΰαα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0120 extends C0289 implements InterfaceC0590<Object> {

    /* JADX INFO: renamed from: ш044804480448ш04480448, reason: contains not printable characters */
    private static final Logger f47704480448044804480448 = LoggerFactory.getLogger((Class<?>) C0120.class);

    /* JADX INFO: renamed from: шшшш044804480448, reason: contains not printable characters */
    private static final int f478044804480448 = 60000;

    /* JADX INFO: renamed from: ш0448шш044804480448, reason: contains not printable characters */
    private final RunnableC0574<Object> f4790448044804480448;

    public C0120(Context context, InterfaceC0599 interfaceC0599, InterfaceC0341 interfaceC0341, InterfaceC0349 interfaceC0349) {
        super(context, interfaceC0599, interfaceC0341, interfaceC0349);
        this.f4790448044804480448 = new RunnableC0574<>(interfaceC0599, this, 60000L);
    }

    @Override // p000.InterfaceC0590
    /* JADX INFO: renamed from: КК041AКККК, reason: contains not printable characters */
    public void mo733041A(Object obj) {
        if (getF9410448044804480448() || !m1284045B045B()) {
            return;
        }
        m1275045B045B045B045B();
    }

    @Override // p000.C0289, p000.AbstractC0334
    /* JADX INFO: renamed from: ћ045B045Bћћ045Bћ, reason: contains not printable characters */
    public boolean mo734045B045B045B() throws SecurityException {
        this.f4790448044804480448.m2239044504450445();
        return super.mo734045B045B045B();
    }

    @Override // p000.C0289
    /* JADX INFO: renamed from: ћ045Bћћ045B045B045B, reason: contains not printable characters */
    public ScanSettings.Builder mo735045B045B045B045B(int i) {
        return super.mo735045B045B045B045B(i).setMatchMode(1).setCallbackType(1);
    }

    @Override // p000.C0289, p000.AbstractC0334
    /* JADX INFO: renamed from: ћћ045Bћћ045Bћ, reason: contains not printable characters */
    public boolean mo736045B045B() {
        this.f4790448044804480448.m22430445();
        return super.mo736045B045B();
    }

    @Override // p000.C0289, p000.AbstractC0334
    /* JADX INFO: renamed from: ћћћ045Bћ045Bћ, reason: contains not printable characters */
    public void mo737045B045B() {
        this.f4790448044804480448.m2239044504450445();
        super.mo737045B045B();
    }
}
