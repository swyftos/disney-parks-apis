package p112x;

import java.util.ArrayList;
import java.util.List;
import p062m0.h;
import p098u.InterfaceC1392m;
import p098u.InterfaceC1393n;

/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class U implements InterfaceC1392m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21153b;

    public U(int i5) {
        this.f21153b = i5;
    }

    @Override // p098u.InterfaceC1392m
    public List<InterfaceC1393n> b(List<InterfaceC1393n> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1393n interfaceC1393n : list) {
            h.b(interfaceC1393n instanceof InterfaceC1463y, "The camera info doesn't contain internal implementation.");
            if (interfaceC1393n.d() == this.f21153b) {
                arrayList.add(interfaceC1393n);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f21153b;
    }
}
