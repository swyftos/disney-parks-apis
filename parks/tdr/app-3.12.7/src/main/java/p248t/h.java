package p248t;

import p171n.G0;
import p171n.S;
import p261u.InterfaceC5142n;
import p300x.InterfaceC5676y;

/* JADX INFO: compiled from: Camera2CameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private S f51711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G0 f51712b;

    public h(S s10) {
        this.f51711a = s10;
    }

    public static h a(InterfaceC5142n interfaceC5142n) {
        if (interfaceC5142n instanceof G0) {
            return ((G0) interfaceC5142n).m();
        }
        InterfaceC5676y interfaceC5676yI = ((InterfaceC5676y) interfaceC5142n).i();
        p146l0.h.b(interfaceC5676yI instanceof S, "CameraInfo doesn't contain Camera2 implementation.");
        return ((S) interfaceC5676yI).m();
    }

    public String b() {
        G0 g10 = this.f51712b;
        return g10 != null ? g10.b() : this.f51711a.b();
    }
}
