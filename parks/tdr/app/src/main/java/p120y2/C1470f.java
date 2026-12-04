package p120y2;

import android.graphics.Color;
import java.io.IOException;
import p125z2.c;

/* JADX INFO: renamed from: y2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1470f implements J<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1470f f21694a = new C1470f();

    private C1470f() {
    }

    @Override // p120y2.J
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(c cVar, float f5) throws IOException {
        boolean z4 = cVar.U() == c.b.BEGIN_ARRAY;
        if (z4) {
            cVar.c();
        }
        double dO = cVar.O();
        double dO2 = cVar.O();
        double dO3 = cVar.O();
        double dO4 = cVar.U() == c.b.NUMBER ? cVar.O() : 1.0d;
        if (z4) {
            cVar.i();
        }
        if (dO <= 1.0d && dO2 <= 1.0d && dO3 <= 1.0d) {
            dO *= 255.0d;
            dO2 *= 255.0d;
            dO3 *= 255.0d;
            if (dO4 <= 1.0d) {
                dO4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dO4, (int) dO, (int) dO2, (int) dO3));
    }
}
