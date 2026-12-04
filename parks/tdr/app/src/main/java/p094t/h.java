package p094t;

import p066n.G0;
import p066n.S;
import p098u.InterfaceC1393n;
import p112x.InterfaceC1463y;

/* JADX INFO: compiled from: Camera2CameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private S f19834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G0 f19835b;

    public h(S s5) {
        this.f19834a = s5;
    }

    public static h a(InterfaceC1393n interfaceC1393n) {
        if (interfaceC1393n instanceof G0) {
            return ((G0) interfaceC1393n).m();
        }
        InterfaceC1463y interfaceC1463yI = ((InterfaceC1463y) interfaceC1393n).i();
        p062m0.h.b(interfaceC1463yI instanceof S, "CameraInfo doesn't contain Camera2 implementation.");
        return ((S) interfaceC1463yI).m();
    }

    public String b() {
        G0 g5 = this.f19835b;
        return g5 != null ? g5.b() : this.f19834a.b();
    }
}
