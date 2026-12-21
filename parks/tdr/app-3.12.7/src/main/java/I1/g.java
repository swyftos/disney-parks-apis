package I1;

import A1.r;
import M0.InterfaceC1472g;
import M0.v;
import android.text.TextUtils;
import androidx.media3.common.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: WebvttParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f2718a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2719b = new b();

    private static int a(v vVar) {
        int i10 = -1;
        int iF = 0;
        while (i10 == -1) {
            iF = vVar.f();
            String strS = vVar.s();
            if (strS == null) {
                i10 = 0;
            } else if ("STYLE".equals(strS)) {
                i10 = 2;
            } else {
                i10 = strS.startsWith("NOTE") ? 1 : 3;
            }
        }
        vVar.U(iF);
        return i10;
    }

    private static void g(v vVar) {
        while (!TextUtils.isEmpty(vVar.s())) {
        }
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<A1.e> interfaceC1472g) {
        d dVarM;
        this.f2718a.S(bArr, i11 + i10);
        this.f2718a.U(i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.d(this.f2718a);
            while (!TextUtils.isEmpty(this.f2718a.s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iA = a(this.f2718a);
                if (iA == 0) {
                    A1.i.c(new j(arrayList2), bVar, interfaceC1472g);
                    return;
                }
                if (iA == 1) {
                    g(this.f2718a);
                } else if (iA == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f2718a.s();
                    arrayList.addAll(this.f2719b.d(this.f2718a));
                } else if (iA == 3 && (dVarM = e.m(this.f2718a, arrayList)) != null) {
                    arrayList2.add(dVarM);
                }
            }
        } catch (ParserException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // A1.r
    public int f() {
        return 1;
    }
}
