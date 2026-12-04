package I1;

import B1.e;
import B1.r;
import N0.C0574a;
import N0.G;
import N0.InterfaceC0580g;
import N0.m;
import N0.v;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.util.List;
import u5.d;
import v5.t;

/* JADX INFO: compiled from: Tx3gParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f1301a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f1306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f1307g;

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f1303c = 0;
            this.f1304d = -1;
            this.f1305e = "sans-serif";
            this.f1302b = false;
            this.f1306f = 0.85f;
            this.f1307g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f1303c = bArr[24];
        this.f1304d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f1305e = "Serif".equals(G.H(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i5 = bArr[25] * 20;
        this.f1307g = i5;
        boolean z4 = (bArr[0] & 32) != 0;
        this.f1302b = z4;
        if (z4) {
            this.f1306f = G.n(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i5, 0.0f, 0.95f);
        } else {
            this.f1306f = 0.85f;
        }
    }

    private void a(v vVar, SpannableStringBuilder spannableStringBuilder) {
        C0574a.a(vVar.a() >= 12);
        int iN = vVar.N();
        int iN2 = vVar.N();
        vVar.V(2);
        int iH = vVar.H();
        vVar.V(1);
        int iQ = vVar.q();
        if (iN2 > spannableStringBuilder.length()) {
            m.h("Tx3gParser", "Truncating styl end (" + iN2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iN2 = spannableStringBuilder.length();
        }
        int i5 = iN2;
        if (iN < i5) {
            h(spannableStringBuilder, iH, this.f1303c, iN, i5, 0);
            b(spannableStringBuilder, iQ, this.f1304d, iN, i5, 0);
            return;
        }
        m.h("Tx3gParser", "Ignoring styl with start (" + iN + ") >= end (" + i5 + ").");
    }

    private static void b(SpannableStringBuilder spannableStringBuilder, int i5, int i6, int i7, int i8, int i9) {
        if (i5 != i6) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i5 >>> 8) | ((i5 & 255) << 24)), i7, i8, i9 | 33);
        }
    }

    private static void h(SpannableStringBuilder spannableStringBuilder, int i5, int i6, int i7, int i8, int i9) {
        if (i5 != i6) {
            int i10 = i9 | 33;
            boolean z4 = (i5 & 1) != 0;
            boolean z5 = (i5 & 2) != 0;
            if (z4) {
                if (z5) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i7, i8, i10);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i7, i8, i10);
                }
            } else if (z5) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i7, i8, i10);
            }
            boolean z6 = (i5 & 4) != 0;
            if (z6) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i7, i8, i10);
            }
            if (z6 || z4 || z5) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i7, i8, i10);
        }
    }

    private static void i(SpannableStringBuilder spannableStringBuilder, String str, int i5, int i6) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i5, i6, 16711713);
        }
    }

    private static String j(v vVar) {
        C0574a.a(vVar.a() >= 2);
        int iN = vVar.N();
        if (iN == 0) {
            return "";
        }
        int iF = vVar.f();
        Charset charsetP = vVar.P();
        int iF2 = iN - (vVar.f() - iF);
        if (charsetP == null) {
            charsetP = d.c;
        }
        return vVar.F(iF2, charsetP);
    }

    @Override // B1.r
    public void f(byte[] bArr, int i5, int i6, r.b bVar, InterfaceC0580g<e> interfaceC0580g) {
        this.f1301a.S(bArr, i6 + i5);
        this.f1301a.U(i5);
        String strJ = j(this.f1301a);
        if (strJ.isEmpty()) {
            interfaceC0580g.accept(new e(t.z(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strJ);
        h(spannableStringBuilder, this.f1303c, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.f1304d, -1, 0, spannableStringBuilder.length(), 16711680);
        i(spannableStringBuilder, this.f1305e, 0, spannableStringBuilder.length());
        float fN = this.f1306f;
        while (this.f1301a.a() >= 8) {
            int iF = this.f1301a.f();
            int iQ = this.f1301a.q();
            int iQ2 = this.f1301a.q();
            if (iQ2 == 1937013100) {
                C0574a.a(this.f1301a.a() >= 2);
                int iN = this.f1301a.N();
                for (int i7 = 0; i7 < iN; i7++) {
                    a(this.f1301a, spannableStringBuilder);
                }
            } else if (iQ2 == 1952608120 && this.f1302b) {
                C0574a.a(this.f1301a.a() >= 2);
                fN = G.n(this.f1301a.N() / this.f1307g, 0.0f, 0.95f);
            }
            this.f1301a.U(iF + iQ);
        }
        interfaceC0580g.accept(new e(t.C(new M0.a.b().o(spannableStringBuilder).h(fN, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // B1.r
    public int g() {
        return 2;
    }
}
