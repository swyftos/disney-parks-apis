package p303x2;

import android.graphics.Color;
import java.io.IOException;
import p316y2.c;

/* JADX INFO: renamed from: x2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5683f implements J<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5683f f60338a = new C5683f();

    private C5683f() {
    }

    @Override // p303x2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(c cVar, float f10) throws IOException {
        boolean z10 = cVar.U() == c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.c();
        }
        double dI = cVar.I();
        double dI2 = cVar.I();
        double dI3 = cVar.I();
        double dI4 = cVar.U() == c.b.NUMBER ? cVar.I() : 1.0d;
        if (z10) {
            cVar.i();
        }
        if (dI <= 1.0d && dI2 <= 1.0d && dI3 <= 1.0d) {
            dI *= 255.0d;
            dI2 *= 255.0d;
            dI3 *= 255.0d;
            if (dI4 <= 1.0d) {
                dI4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dI4, (int) dI, (int) dI2, (int) dI3));
    }
}
