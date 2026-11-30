package n8;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.y0;
import g8.e;
import g8.s;
import h6.c0;
import h6.k;
import h6.q0;
import h6.t;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class a implements s {
    private final c0 a = new c0();
    private final boolean b;
    private final int c;
    private final int d;
    private final String e;
    private final float f;
    private final int g;

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.c = 0;
            this.d = -1;
            this.e = "sans-serif";
            this.b = false;
            this.f = 0.85f;
            this.g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.c = bArr[24];
        this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.e = "Serif".equals(q0.I(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.g = i;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = q0.n(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    private void d(c0 c0Var, SpannableStringBuilder spannableStringBuilder) {
        com.google.common.base.s.d(c0Var.a() >= 12);
        int iY = c0Var.Y();
        int iY2 = c0Var.Y();
        c0Var.g0(2);
        int iQ = c0Var.Q();
        c0Var.g0(1);
        int iZ = c0Var.z();
        if (iY2 > spannableStringBuilder.length()) {
            t.h("Tx3gParser", "Truncating styl end (" + iY2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iY2 = spannableStringBuilder.length();
        }
        int i = iY2;
        if (iY < i) {
            f(spannableStringBuilder, iQ, this.c, iY, i, 0);
            e(spannableStringBuilder, iZ, this.d, iY, i, 0);
            return;
        }
        t.h("Tx3gParser", "Ignoring styl with start (" + iY + ") >= end (" + i + ").");
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & ApduCommand.APDU_DATA_MAX_LENGTH) << 24)), i3, i4, i5 | 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i10 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i10);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i10);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i10);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i10);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i10);
        }
    }

    private static void g(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    private static String h(c0 c0Var) {
        com.google.common.base.s.d(c0Var.a() >= 2);
        int iY = c0Var.Y();
        if (iY == 0) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        int iG = c0Var.g();
        Charset charsetA0 = c0Var.a0();
        int iG2 = iY - (c0Var.g() - iG);
        if (charsetA0 == null) {
            charsetA0 = StandardCharsets.UTF_8;
        }
        return c0Var.O(iG2, charsetA0);
    }

    @Override // g8.s
    public int a() {
        return 2;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i, int i2, s.b bVar, k<e> kVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        String strH = h(this.a);
        if (strH.isEmpty()) {
            kVar.accept(new e(y0.x(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strH);
        f(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        e(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        g(spannableStringBuilder, this.e, 0, spannableStringBuilder.length());
        float fN = this.f;
        while (this.a.a() >= 8) {
            int iG = this.a.g();
            int iZ = this.a.z();
            int iZ2 = this.a.z();
            if (iZ2 == 1937013100) {
                com.google.common.base.s.d(this.a.a() >= 2);
                int iY = this.a.Y();
                for (int i3 = 0; i3 < iY; i3++) {
                    d(this.a, spannableStringBuilder);
                }
            } else if (iZ2 == 1952608120 && this.b) {
                com.google.common.base.s.d(this.a.a() >= 2);
                fN = q0.n(this.a.Y() / this.g, 0.0f, 0.95f);
            }
            this.a.f0(iG + iZ);
        }
        kVar.accept(new e(y0.y(new g6.a.b().o(spannableStringBuilder).h(fN, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }
}
