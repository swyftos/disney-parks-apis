package K;

import java.util.UUID;
import p300x.InterfaceC5676y;
import p300x.P;
import p313y.q;

/* JADX INFO: compiled from: VirtualCameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4415c;

    o(InterfaceC5676y interfaceC5676y) {
        super(interfaceC5676y);
        this.f4414b = "virtual-" + interfaceC5676y.b() + "-" + UUID.randomUUID().toString();
    }

    @Override // p300x.P, p261u.InterfaceC5142n
    public int a() {
        return k(0);
    }

    @Override // p300x.P, p300x.InterfaceC5676y
    public String b() {
        return this.f4414b;
    }

    @Override // p300x.P, p261u.InterfaceC5142n
    public int k(int i10) {
        return q.u(super.k(i10) - this.f4415c);
    }

    void m(int i10) {
        this.f4415c = i10;
    }
}
