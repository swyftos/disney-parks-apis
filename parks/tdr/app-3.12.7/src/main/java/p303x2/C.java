package p303x2;

import A2.d;
import java.io.IOException;
import p316y2.c;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C implements J<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f60323a = new C();

    private C() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(c cVar, float f10) throws IOException {
        boolean z10 = cVar.U() == c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.c();
        }
        float fI = (float) cVar.I();
        float fI2 = (float) cVar.I();
        while (cVar.D()) {
            cVar.c0();
        }
        if (z10) {
            cVar.i();
        }
        return new d((fI / 100.0f) * f10, (fI2 / 100.0f) * f10);
    }
}
