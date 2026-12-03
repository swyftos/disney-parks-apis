package J1;

import B1.r;
import N0.InterfaceC0580g;
import N0.v;
import android.text.TextUtils;
import androidx.media3.common.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: WebvttParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f1415a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f1416b = new b();

    private static int a(v vVar) {
        int i5 = -1;
        int iF = 0;
        while (i5 == -1) {
            iF = vVar.f();
            String strS = vVar.s();
            if (strS == null) {
                i5 = 0;
            } else if ("STYLE".equals(strS)) {
                i5 = 2;
            } else {
                i5 = strS.startsWith("NOTE") ? 1 : 3;
            }
        }
        vVar.U(iF);
        return i5;
    }

    private static void b(v vVar) {
        while (!TextUtils.isEmpty(vVar.s())) {
        }
    }

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<B1.e> interfaceC0580g) {
        d dVarM;
        this.f1415a.S(bArr, i6 + i5);
        this.f1415a.U(i5);
        ArrayList arrayList = new ArrayList();
        try {
            h.d(this.f1415a);
            while (!TextUtils.isEmpty(this.f1415a.s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iA = a(this.f1415a);
                if (iA == 0) {
                    B1.i.c(new j(arrayList2), bVar, interfaceC0580g);
                    return;
                }
                if (iA == 1) {
                    b(this.f1415a);
                } else if (iA == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f1415a.s();
                    arrayList.addAll(this.f1416b.d(this.f1415a));
                } else if (iA == 3 && (dVarM = e.m(this.f1415a, arrayList)) != null) {
                    arrayList2.add(dVarM);
                }
            }
        } catch (ParserException e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    @Override // B1.r
    public int g() {
        return 1;
    }
}
