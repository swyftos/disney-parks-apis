package I1;

import A1.r;
import M0.C1466a;
import M0.G;
import M0.InterfaceC1472g;
import M0.v;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: Mp4WebvttParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f2669a = new v();

    private static L0.a a(v vVar, int i10) {
        CharSequence charSequenceQ = null;
        L0.a.b bVarO = null;
        while (i10 > 0) {
            C1466a.b(i10 >= 8, "Incomplete vtt cue box header found.");
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            int i11 = iQ - 8;
            String strH = G.H(vVar.e(), vVar.f(), i11);
            vVar.V(i11);
            i10 = (i10 - 8) - i11;
            if (iQ2 == 1937011815) {
                bVarO = e.o(strH);
            } else if (iQ2 == 1885436268) {
                charSequenceQ = e.q(null, strH.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        return bVarO != null ? bVarO.o(charSequenceQ).a() : e.l(charSequenceQ);
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<A1.e> interfaceC1472g) {
        this.f2669a.S(bArr, i11 + i10);
        this.f2669a.U(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f2669a.a() > 0) {
            C1466a.b(this.f2669a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iQ = this.f2669a.q();
            if (this.f2669a.q() == 1987343459) {
                arrayList.add(a(this.f2669a, iQ - 8));
            } else {
                this.f2669a.V(iQ - 8);
            }
        }
        interfaceC1472g.accept(new A1.e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // A1.r
    public int f() {
        return 2;
    }
}
