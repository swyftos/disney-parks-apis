package p120y2;

import B2.d;
import java.io.IOException;
import p125z2.c;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C implements J<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f21679a = new C();

    private C() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(c cVar, float f5) throws IOException {
        boolean z4 = cVar.U() == c.b.BEGIN_ARRAY;
        if (z4) {
            cVar.c();
        }
        float fO = (float) cVar.O();
        float fO2 = (float) cVar.O();
        while (cVar.E()) {
            cVar.j0();
        }
        if (z4) {
            cVar.i();
        }
        return new d((fO / 100.0f) * f5, (fO2 / 100.0f) * f5);
    }
}
