package p8;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import g8.s;
import h6.c0;
import h6.k;
import h6.q0;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes13.dex */
public final class a implements s {
    private final c0 a = new c0();

    private static g6.a d(c0 c0Var, int i) {
        CharSequence charSequenceR = null;
        g6.a.b bVarP = null;
        while (i > 0) {
            com.google.common.base.s.e(i >= 8, "Incomplete vtt cue box header found.");
            int iZ = c0Var.z();
            int iZ2 = c0Var.z();
            int i2 = iZ - 8;
            String strI = q0.I(c0Var.f(), c0Var.g(), i2);
            c0Var.g0(i2);
            i = (i - 8) - i2;
            if (iZ2 == 1937011815) {
                bVarP = e.p(strI);
            } else if (iZ2 == 1885436268) {
                charSequenceR = e.r(null, strI.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceR == null) {
            charSequenceR = ResidentOffersDataFactory.EMPTY_STRING;
        }
        return bVarP != null ? bVarP.o(charSequenceR).a() : e.m(charSequenceR);
    }

    @Override // g8.s
    public int a() {
        return 2;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i, int i2, s.b bVar, k<g8.e> kVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        ArrayList arrayList = new ArrayList();
        while (this.a.a() > 0) {
            com.google.common.base.s.e(this.a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iZ = this.a.z();
            if (this.a.z() == 1987343459) {
                arrayList.add(d(this.a, iZ - 8));
            } else {
                this.a.g0(iZ - 8);
            }
        }
        kVar.accept(new g8.e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
