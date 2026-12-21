package p300x;

import java.util.ArrayList;
import java.util.List;
import p146l0.h;
import p261u.InterfaceC5141m;
import p261u.InterfaceC5142n;

/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class U implements InterfaceC5141m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59948b;

    public U(int i10) {
        this.f59948b = i10;
    }

    @Override // p261u.InterfaceC5141m
    public List<InterfaceC5142n> b(List<InterfaceC5142n> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC5142n interfaceC5142n : list) {
            h.b(interfaceC5142n instanceof InterfaceC5676y, "The camera info doesn't contain internal implementation.");
            if (interfaceC5142n.d() == this.f59948b) {
                arrayList.add(interfaceC5142n);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f59948b;
    }
}
