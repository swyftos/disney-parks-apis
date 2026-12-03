package K;

import java.util.UUID;
import p112x.InterfaceC1463y;
import p112x.P;
import p117y.q;

/* JADX INFO: compiled from: VirtualCameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1533c;

    o(InterfaceC1463y interfaceC1463y) {
        super(interfaceC1463y);
        this.f1532b = "virtual-" + interfaceC1463y.b() + "-" + UUID.randomUUID().toString();
    }

    @Override // p112x.P, p098u.InterfaceC1393n
    public int a() {
        return k(0);
    }

    @Override // p112x.P, p112x.InterfaceC1463y
    public String b() {
        return this.f1532b;
    }

    @Override // p112x.P, p098u.InterfaceC1393n
    public int k(int i5) {
        return q.u(super.k(i5) - this.f1533c);
    }

    void m(int i5) {
        this.f1533c = i5;
    }
}
