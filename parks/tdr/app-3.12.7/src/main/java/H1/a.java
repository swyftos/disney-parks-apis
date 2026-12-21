package H1;

import A1.e;
import A1.r;
import M0.C1466a;
import M0.G;
import M0.InterfaceC1472g;
import M0.m;
import M0.v;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.util.List;
import p254t5.d;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: Tx3gParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f2448a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f2453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f2454g;

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f2450c = 0;
            this.f2451d = -1;
            this.f2452e = "sans-serif";
            this.f2449b = false;
            this.f2453f = 0.85f;
            this.f2454g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f2450c = bArr[24];
        this.f2451d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f2452e = "Serif".equals(G.H(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f2454g = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f2449b = z10;
        if (z10) {
            this.f2453f = G.n(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f2453f = 0.85f;
        }
    }

    private void a(v vVar, SpannableStringBuilder spannableStringBuilder) {
        C1466a.a(vVar.a() >= 12);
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
        int i10 = iN2;
        if (iN < i10) {
            h(spannableStringBuilder, iH, this.f2450c, iN, i10, 0);
            g(spannableStringBuilder, iQ, this.f2451d, iN, i10, 0);
            return;
        }
        m.h("Tx3gParser", "Ignoring styl with start (" + iN + ") >= end (" + i10 + ").");
    }

    private static void g(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void h(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    private static void i(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String j(v vVar) {
        C1466a.a(vVar.a() >= 2);
        int iN = vVar.N();
        if (iN == 0) {
            return "";
        }
        int iF = vVar.f();
        Charset charsetP = vVar.P();
        int iF2 = iN - (vVar.f() - iF);
        if (charsetP == null) {
            charsetP = d.f51847c;
        }
        return vVar.F(iF2, charsetP);
    }

    @Override // A1.r
    public void d(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC1472g<e> interfaceC1472g) {
        this.f2448a.S(bArr, i11 + i10);
        this.f2448a.U(i10);
        String strJ = j(this.f2448a);
        if (strJ.isEmpty()) {
            interfaceC1472g.accept(new e(AbstractC5173t.B(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strJ);
        h(spannableStringBuilder, this.f2450c, 0, 0, spannableStringBuilder.length(), 16711680);
        g(spannableStringBuilder, this.f2451d, -1, 0, spannableStringBuilder.length(), 16711680);
        i(spannableStringBuilder, this.f2452e, 0, spannableStringBuilder.length());
        float fN = this.f2453f;
        while (this.f2448a.a() >= 8) {
            int iF = this.f2448a.f();
            int iQ = this.f2448a.q();
            int iQ2 = this.f2448a.q();
            if (iQ2 == 1937013100) {
                C1466a.a(this.f2448a.a() >= 2);
                int iN = this.f2448a.N();
                for (int i12 = 0; i12 < iN; i12++) {
                    a(this.f2448a, spannableStringBuilder);
                }
            } else if (iQ2 == 1952608120 && this.f2449b) {
                C1466a.a(this.f2448a.a() >= 2);
                fN = G.n(this.f2448a.N() / this.f2454g, 0.0f, 0.95f);
            }
            this.f2448a.U(iF + iQ);
        }
        interfaceC1472g.accept(new e(AbstractC5173t.C(new L0.a.b().o(spannableStringBuilder).h(fN, 0).i(0).a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // A1.r
    public int f() {
        return 2;
    }
}
