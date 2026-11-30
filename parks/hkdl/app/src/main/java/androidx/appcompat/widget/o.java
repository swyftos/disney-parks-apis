package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.q0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f1874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f1875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f1877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f1878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0 f1879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f0 f1880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f1881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1882j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1883k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1884l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1885m;

    class a extends h4.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1888c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f1886a = i6;
            this.f1887b = i7;
            this.f1888c = weakReference;
        }

        @Override // h4.h.c
        public void f(int i6) {
        }

        @Override // h4.h.c
        public void g(Typeface typeface) {
            int i6 = this.f1886a;
            if (i6 != -1) {
                typeface = e.a(typeface, i6, (this.f1887b & 2) != 0);
            }
            o.this.n(this.f1888c, typeface);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1892c;

        b(TextView textView, Typeface typeface, int i6) {
            this.f1890a = textView;
            this.f1891b = typeface;
            this.f1892c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1890a.setTypeface(this.f1891b, this.f1892c);
        }
    }

    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        static void c(TextView textView, int[] iArr, int i6) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class e {
        static Typeface a(Typeface typeface, int i6, boolean z6) {
            return Typeface.create(typeface, i6, z6);
        }
    }

    o(TextView textView) {
        this.f1873a = textView;
        this.f1881i = new p(textView);
    }

    private void B(int i6, float f6) {
        this.f1881i.t(i6, f6);
    }

    private void C(Context context, h0 h0Var) {
        String strO;
        this.f1882j = h0Var.k(i.j.V2, this.f1882j);
        int iK = h0Var.k(i.j.f16925e3, -1);
        this.f1883k = iK;
        if (iK != -1) {
            this.f1882j &= 2;
        }
        if (!h0Var.s(i.j.f16920d3) && !h0Var.s(i.j.f16930f3)) {
            if (h0Var.s(i.j.U2)) {
                this.f1885m = false;
                int iK2 = h0Var.k(i.j.U2, 1);
                if (iK2 == 1) {
                    this.f1884l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f1884l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f1884l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1884l = null;
        int i6 = h0Var.s(i.j.f16930f3) ? i.j.f16930f3 : i.j.f16920d3;
        int i7 = this.f1883k;
        int i8 = this.f1882j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = h0Var.j(i6, this.f1882j, new a(i7, i8, new WeakReference(this.f1873a)));
                if (typefaceJ != null) {
                    if (this.f1883k != -1) {
                        this.f1884l = e.a(Typeface.create(typefaceJ, 0), this.f1883k, (this.f1882j & 2) != 0);
                    } else {
                        this.f1884l = typefaceJ;
                    }
                }
                this.f1885m = this.f1884l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1884l != null || (strO = h0Var.o(i6)) == null) {
            return;
        }
        if (this.f1883k != -1) {
            this.f1884l = e.a(Typeface.create(strO, 0), this.f1883k, (this.f1882j & 2) != 0);
        } else {
            this.f1884l = Typeface.create(strO, this.f1882j);
        }
    }

    private void a(Drawable drawable, f0 f0Var) {
        if (drawable == null || f0Var == null) {
            return;
        }
        androidx.appcompat.widget.e.i(drawable, f0Var, this.f1873a.getDrawableState());
    }

    private static f0 d(Context context, androidx.appcompat.widget.e eVar, int i6) {
        ColorStateList colorStateListF = eVar.f(context, i6);
        if (colorStateListF == null) {
            return null;
        }
        f0 f0Var = new f0();
        f0Var.f1822d = true;
        f0Var.f1819a = colorStateListF;
        return f0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1873a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1873a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1873a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1873a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1873a.getCompoundDrawables();
        TextView textView2 = this.f1873a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        f0 f0Var = this.f1880h;
        this.f1874b = f0Var;
        this.f1875c = f0Var;
        this.f1876d = f0Var;
        this.f1877e = f0Var;
        this.f1878f = f0Var;
        this.f1879g = f0Var;
    }

    void A(int i6, float f6) {
        if (o0.f1894a || l()) {
            return;
        }
        B(i6, f6);
    }

    void b() {
        if (this.f1874b != null || this.f1875c != null || this.f1876d != null || this.f1877e != null) {
            Drawable[] compoundDrawables = this.f1873a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1874b);
            a(compoundDrawables[1], this.f1875c);
            a(compoundDrawables[2], this.f1876d);
            a(compoundDrawables[3], this.f1877e);
        }
        if (this.f1878f == null && this.f1879g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1873a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1878f);
        a(compoundDrawablesRelative[2], this.f1879g);
    }

    void c() {
        this.f1881i.a();
    }

    int e() {
        return this.f1881i.f();
    }

    int f() {
        return this.f1881i.g();
    }

    int g() {
        return this.f1881i.h();
    }

    int[] h() {
        return this.f1881i.i();
    }

    int i() {
        return this.f1881i.j();
    }

    ColorStateList j() {
        f0 f0Var = this.f1880h;
        if (f0Var != null) {
            return f0Var.f1819a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        f0 f0Var = this.f1880h;
        if (f0Var != null) {
            return f0Var.f1820b;
        }
        return null;
    }

    boolean l() {
        return this.f1881i.n();
    }

    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i6) {
        boolean zA;
        boolean z6;
        String strO;
        String strO2;
        int iA;
        float f6;
        Context context = this.f1873a.getContext();
        androidx.appcompat.widget.e eVarB = androidx.appcompat.widget.e.b();
        h0 h0VarV = h0.v(context, attributeSet, i.j.Y, i6, 0);
        TextView textView = this.f1873a;
        q0.j0(textView, textView.getContext(), i.j.Y, attributeSet, h0VarV.r(), i6, 0);
        int iN = h0VarV.n(i.j.Z, -1);
        if (h0VarV.s(i.j.f16912c0)) {
            this.f1874b = d(context, eVarB, h0VarV.n(i.j.f16912c0, 0));
        }
        if (h0VarV.s(i.j.f16902a0)) {
            this.f1875c = d(context, eVarB, h0VarV.n(i.j.f16902a0, 0));
        }
        if (h0VarV.s(i.j.f16917d0)) {
            this.f1876d = d(context, eVarB, h0VarV.n(i.j.f16917d0, 0));
        }
        if (h0VarV.s(i.j.f16907b0)) {
            this.f1877e = d(context, eVarB, h0VarV.n(i.j.f16907b0, 0));
        }
        if (h0VarV.s(i.j.f16922e0)) {
            this.f1878f = d(context, eVarB, h0VarV.n(i.j.f16922e0, 0));
        }
        if (h0VarV.s(i.j.f16927f0)) {
            this.f1879g = d(context, eVarB, h0VarV.n(i.j.f16927f0, 0));
        }
        h0VarV.x();
        boolean z7 = this.f1873a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z8 = true;
        if (iN != -1) {
            h0 h0VarT = h0.t(context, iN, i.j.S2);
            if (z7 || !h0VarT.s(i.j.f16940h3)) {
                zA = false;
                z6 = false;
            } else {
                zA = h0VarT.a(i.j.f16940h3, false);
                z6 = true;
            }
            C(context, h0VarT);
            strO = h0VarT.s(i.j.f16945i3) ? h0VarT.o(i.j.f16945i3) : null;
            strO2 = h0VarT.s(i.j.f16935g3) ? h0VarT.o(i.j.f16935g3) : null;
            h0VarT.x();
        } else {
            zA = false;
            z6 = false;
            strO = null;
            strO2 = null;
        }
        h0 h0VarV2 = h0.v(context, attributeSet, i.j.S2, i6, 0);
        if (z7 || !h0VarV2.s(i.j.f16940h3)) {
            z8 = z6;
        } else {
            zA = h0VarV2.a(i.j.f16940h3, false);
        }
        if (h0VarV2.s(i.j.f16945i3)) {
            strO = h0VarV2.o(i.j.f16945i3);
        }
        if (h0VarV2.s(i.j.f16935g3)) {
            strO2 = h0VarV2.o(i.j.f16935g3);
        }
        if (h0VarV2.s(i.j.T2) && h0VarV2.f(i.j.T2, -1) == 0) {
            this.f1873a.setTextSize(0, 0.0f);
        }
        C(context, h0VarV2);
        h0VarV2.x();
        if (!z7 && z8) {
            s(zA);
        }
        Typeface typeface = this.f1884l;
        if (typeface != null) {
            if (this.f1883k == -1) {
                this.f1873a.setTypeface(typeface, this.f1882j);
            } else {
                this.f1873a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            d.d(this.f1873a, strO2);
        }
        if (strO != null) {
            c.b(this.f1873a, c.a(strO));
        }
        this.f1881i.o(attributeSet, i6);
        if (o0.f1894a && this.f1881i.j() != 0) {
            int[] iArrI = this.f1881i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f1873a) != -1.0f) {
                    d.b(this.f1873a, this.f1881i.g(), this.f1881i.f(), this.f1881i.h(), 0);
                } else {
                    d.c(this.f1873a, iArrI, 0);
                }
            }
        }
        h0 h0VarU = h0.u(context, attributeSet, i.j.f16932g0);
        int iN2 = h0VarU.n(i.j.f16972o0, -1);
        Drawable drawableC = iN2 != -1 ? eVarB.c(context, iN2) : null;
        int iN3 = h0VarU.n(i.j.f16997t0, -1);
        Drawable drawableC2 = iN3 != -1 ? eVarB.c(context, iN3) : null;
        int iN4 = h0VarU.n(i.j.f16977p0, -1);
        Drawable drawableC3 = iN4 != -1 ? eVarB.c(context, iN4) : null;
        int iN5 = h0VarU.n(i.j.f16962m0, -1);
        Drawable drawableC4 = iN5 != -1 ? eVarB.c(context, iN5) : null;
        int iN6 = h0VarU.n(i.j.f16982q0, -1);
        Drawable drawableC5 = iN6 != -1 ? eVarB.c(context, iN6) : null;
        int iN7 = h0VarU.n(i.j.f16967n0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? eVarB.c(context, iN7) : null);
        if (h0VarU.s(i.j.f16987r0)) {
            androidx.core.widget.i.e(this.f1873a, h0VarU.c(i.j.f16987r0));
        }
        if (h0VarU.s(i.j.f16992s0)) {
            androidx.core.widget.i.f(this.f1873a, s.e(h0VarU.k(i.j.f16992s0, -1), null));
        }
        int iF = h0VarU.f(i.j.f17007v0, -1);
        int iF2 = h0VarU.f(i.j.f17012w0, -1);
        if (h0VarU.s(i.j.f17017x0)) {
            TypedValue typedValueW = h0VarU.w(i.j.f17017x0);
            if (typedValueW == null || typedValueW.type != 5) {
                f6 = h0VarU.f(i.j.f17017x0, -1);
                iA = -1;
            } else {
                iA = t4.n.a(typedValueW.data);
                f6 = TypedValue.complexToFloat(typedValueW.data);
            }
        } else {
            iA = -1;
            f6 = -1.0f;
        }
        h0VarU.x();
        if (iF != -1) {
            androidx.core.widget.i.g(this.f1873a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.h(this.f1873a, iF2);
        }
        if (f6 != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.i.i(this.f1873a, (int) f6);
            } else {
                androidx.core.widget.i.j(this.f1873a, iA, f6);
            }
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1885m) {
            this.f1884l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f1882j));
                } else {
                    textView.setTypeface(typeface, this.f1882j);
                }
            }
        }
    }

    void o(boolean z6, int i6, int i7, int i8, int i9) {
        if (o0.f1894a) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i6) {
        String strO;
        h0 h0VarT = h0.t(context, i6, i.j.S2);
        if (h0VarT.s(i.j.f16940h3)) {
            s(h0VarT.a(i.j.f16940h3, false));
        }
        if (h0VarT.s(i.j.T2) && h0VarT.f(i.j.T2, -1) == 0) {
            this.f1873a.setTextSize(0, 0.0f);
        }
        C(context, h0VarT);
        if (h0VarT.s(i.j.f16935g3) && (strO = h0VarT.o(i.j.f16935g3)) != null) {
            d.d(this.f1873a, strO);
        }
        h0VarT.x();
        Typeface typeface = this.f1884l;
        if (typeface != null) {
            this.f1873a.setTypeface(typeface, this.f1882j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        w4.a.e(editorInfo, textView.getText());
    }

    void s(boolean z6) {
        this.f1873a.setAllCaps(z6);
    }

    void t(int i6, int i7, int i8, int i9) throws IllegalArgumentException {
        this.f1881i.p(i6, i7, i8, i9);
    }

    void u(int[] iArr, int i6) throws IllegalArgumentException {
        this.f1881i.q(iArr, i6);
    }

    void v(int i6) {
        this.f1881i.r(i6);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1880h == null) {
            this.f1880h = new f0();
        }
        f0 f0Var = this.f1880h;
        f0Var.f1819a = colorStateList;
        f0Var.f1822d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1880h == null) {
            this.f1880h = new f0();
        }
        f0 f0Var = this.f1880h;
        f0Var.f1820b = mode;
        f0Var.f1821c = mode != null;
        z();
    }
}
