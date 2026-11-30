package i8;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import b8.e;
import b8.s;
import com.google.common.base.p;
import com.google.common.collect.j0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import z5.e0;
import z5.m;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements s {
    private final e0 a = new e0();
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
        this.e = "Serif".equals(t0.I(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.g = i;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = t0.n(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    private void d(e0 e0Var, SpannableStringBuilder spannableStringBuilder) {
        p.d(e0Var.a() >= 12);
        int iY = e0Var.Y();
        int iY2 = e0Var.Y();
        e0Var.g0(2);
        int iQ = e0Var.Q();
        e0Var.g0(1);
        int iZ = e0Var.z();
        if (iY2 > spannableStringBuilder.length()) {
            v.h("Tx3gParser", "Truncating styl end (" + iY2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iY2 = spannableStringBuilder.length();
        }
        int i = iY2;
        if (iY < i) {
            f(spannableStringBuilder, iQ, this.c, iY, i, 0);
            e(spannableStringBuilder, iZ, this.d, iY, i, 0);
            return;
        }
        v.h("Tx3gParser", "Ignoring styl with start (" + iY + ") >= end (" + i + ").");
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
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

    private static String h(e0 e0Var) {
        p.d(e0Var.a() >= 2);
        int iY = e0Var.Y();
        if (iY == 0) {
            return "";
        }
        int iG = e0Var.g();
        Charset charsetA0 = e0Var.a0();
        int iG2 = iY - (e0Var.g() - iG);
        if (charsetA0 == null) {
            charsetA0 = StandardCharsets.UTF_8;
        }
        return e0Var.O(iG2, charsetA0);
    }

    @Override // b8.s
    public void a(byte[] bArr, int i, int i2, s.b bVar, m<e> mVar) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        String strH = h(this.a);
        if (strH.isEmpty()) {
            mVar.accept(new e(j0.w(), -9223372036854775807L, -9223372036854775807L));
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
                p.d(this.a.a() >= 2);
                int iY = this.a.Y();
                for (int i3 = 0; i3 < iY; i3++) {
                    d(this.a, spannableStringBuilder);
                }
            } else if (iZ2 == 1952608120 && this.b) {
                p.d(this.a.a() >= 2);
                fN = t0.n(this.a.Y() / this.g, 0.0f, 0.95f);
            }
            this.a.f0(iG + iZ);
        }
        mVar.accept(new e(j0.x(new y5.a.b().o(spannableStringBuilder).h(fN, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // b8.s
    public int b() {
        return 2;
    }
}
