package J1;

import B1.r;
import N0.C0574a;
import N0.G;
import N0.InterfaceC0580g;
import N0.v;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: Mp4WebvttParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f1366a = new v();

    private static M0.a a(v vVar, int i5) {
        CharSequence charSequenceQ = null;
        M0.a.b bVarO = null;
        while (i5 > 0) {
            C0574a.b(i5 >= 8, "Incomplete vtt cue box header found.");
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            int i6 = iQ - 8;
            String strH = G.H(vVar.e(), vVar.f(), i6);
            vVar.V(i6);
            i5 = (i5 - 8) - i6;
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

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<B1.e> interfaceC0580g) {
        this.f1366a.S(bArr, i6 + i5);
        this.f1366a.U(i5);
        ArrayList arrayList = new ArrayList();
        while (this.f1366a.a() > 0) {
            C0574a.b(this.f1366a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iQ = this.f1366a.q();
            if (this.f1366a.q() == 1987343459) {
                arrayList.add(a(this.f1366a, iQ - 8));
            } else {
                this.f1366a.V(iQ - 8);
            }
        }
        interfaceC0580g.accept(new B1.e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // B1.r
    public int g() {
        return 2;
    }
}
