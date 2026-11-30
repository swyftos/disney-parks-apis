package k8;

import b8.s;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Collections;
import z5.e0;
import z5.m;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements s {
    private final e0 a = new e0();

    private static y5.a d(e0 e0Var, int i) {
        CharSequence charSequenceR = null;
        y5.a.b bVarP = null;
        while (i > 0) {
            p.e(i >= 8, "Incomplete vtt cue box header found.");
            int iZ = e0Var.z();
            int iZ2 = e0Var.z();
            int i2 = iZ - 8;
            String strI = t0.I(e0Var.f(), e0Var.g(), i2);
            e0Var.g0(i2);
            i = (i - 8) - i2;
            if (iZ2 == 1937011815) {
                bVarP = e.p(strI);
            } else if (iZ2 == 1885436268) {
                charSequenceR = e.r(null, strI.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceR == null) {
            charSequenceR = "";
        }
        return bVarP != null ? bVarP.o(charSequenceR).a() : e.m(charSequenceR);
    }

    @Override // b8.s
    public void a(byte[] bArr, int i, int i2, s.b bVar, m<b8.e> mVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        ArrayList arrayList = new ArrayList();
        while (this.a.a() > 0) {
            p.e(this.a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iZ = this.a.z();
            if (this.a.z() == 1987343459) {
                arrayList.add(d(this.a, iZ - 8));
            } else {
                this.a.g0(iZ - 8);
            }
        }
        mVar.accept(new b8.e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // b8.s
    public int b() {
        return 2;
    }
}
