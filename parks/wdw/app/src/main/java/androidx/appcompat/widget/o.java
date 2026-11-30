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
import androidx.core.view.r0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f1813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f1814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f1816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f1817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0 f1818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f0 f1819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f1820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1821j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1822k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1823l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1824m;

    class a extends l4.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1827c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f1825a = i6;
            this.f1826b = i7;
            this.f1827c = weakReference;
        }

        @Override // l4.h.c
        public void f(int i6) {
        }

        @Override // l4.h.c
        public void g(Typeface typeface) {
            int i6 = this.f1825a;
            if (i6 != -1) {
                typeface = e.a(typeface, i6, (this.f1826b & 2) != 0);
            }
            o.this.n(this.f1827c, typeface);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1831c;

        b(TextView textView, Typeface typeface, int i6) {
            this.f1829a = textView;
            this.f1830b = typeface;
            this.f1831c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1829a.setTypeface(this.f1830b, this.f1831c);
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
        static Typeface a(Typeface typeface, int i6, boolean z5) {
            return Typeface.create(typeface, i6, z5);
        }
    }

    o(TextView textView) {
        this.f1812a = textView;
        this.f1820i = new p(textView);
    }

    private void B(int i6, float f6) {
        this.f1820i.t(i6, f6);
    }

    private void C(Context context, h0 h0Var) {
        String strO;
        this.f1821j = h0Var.k(i.j.TextAppearance_android_textStyle, this.f1821j);
        int iK = h0Var.k(i.j.TextAppearance_android_textFontWeight, -1);
        this.f1822k = iK;
        if (iK != -1) {
            this.f1821j &= 2;
        }
        if (!h0Var.s(i.j.TextAppearance_android_fontFamily) && !h0Var.s(i.j.TextAppearance_fontFamily)) {
            if (h0Var.s(i.j.TextAppearance_android_typeface)) {
                this.f1824m = false;
                int iK2 = h0Var.k(i.j.TextAppearance_android_typeface, 1);
                if (iK2 == 1) {
                    this.f1823l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f1823l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f1823l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1823l = null;
        int i6 = h0Var.s(i.j.TextAppearance_fontFamily) ? i.j.TextAppearance_fontFamily : i.j.TextAppearance_android_fontFamily;
        int i7 = this.f1822k;
        int i8 = this.f1821j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = h0Var.j(i6, this.f1821j, new a(i7, i8, new WeakReference(this.f1812a)));
                if (typefaceJ != null) {
                    if (this.f1822k != -1) {
                        this.f1823l = e.a(Typeface.create(typefaceJ, 0), this.f1822k, (this.f1821j & 2) != 0);
                    } else {
                        this.f1823l = typefaceJ;
                    }
                }
                this.f1824m = this.f1823l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1823l != null || (strO = h0Var.o(i6)) == null) {
            return;
        }
        if (this.f1822k != -1) {
            this.f1823l = e.a(Typeface.create(strO, 0), this.f1822k, (this.f1821j & 2) != 0);
        } else {
            this.f1823l = Typeface.create(strO, this.f1821j);
        }
    }

    private void a(Drawable drawable, f0 f0Var) {
        if (drawable == null || f0Var == null) {
            return;
        }
        androidx.appcompat.widget.e.i(drawable, f0Var, this.f1812a.getDrawableState());
    }

    private static f0 d(Context context, androidx.appcompat.widget.e eVar, int i6) {
        ColorStateList colorStateListF = eVar.f(context, i6);
        if (colorStateListF == null) {
            return null;
        }
        f0 f0Var = new f0();
        f0Var.f1761d = true;
        f0Var.f1758a = colorStateListF;
        return f0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1812a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1812a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1812a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1812a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1812a.getCompoundDrawables();
        TextView textView2 = this.f1812a;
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
        f0 f0Var = this.f1819h;
        this.f1813b = f0Var;
        this.f1814c = f0Var;
        this.f1815d = f0Var;
        this.f1816e = f0Var;
        this.f1817f = f0Var;
        this.f1818g = f0Var;
    }

    void A(int i6, float f6) {
        if (o0.f1833a || l()) {
            return;
        }
        B(i6, f6);
    }

    void b() {
        if (this.f1813b != null || this.f1814c != null || this.f1815d != null || this.f1816e != null) {
            Drawable[] compoundDrawables = this.f1812a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1813b);
            a(compoundDrawables[1], this.f1814c);
            a(compoundDrawables[2], this.f1815d);
            a(compoundDrawables[3], this.f1816e);
        }
        if (this.f1817f == null && this.f1818g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1812a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1817f);
        a(compoundDrawablesRelative[2], this.f1818g);
    }

    void c() {
        this.f1820i.a();
    }

    int e() {
        return this.f1820i.f();
    }

    int f() {
        return this.f1820i.g();
    }

    int g() {
        return this.f1820i.h();
    }

    int[] h() {
        return this.f1820i.i();
    }

    int i() {
        return this.f1820i.j();
    }

    ColorStateList j() {
        f0 f0Var = this.f1819h;
        if (f0Var != null) {
            return f0Var.f1758a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        f0 f0Var = this.f1819h;
        if (f0Var != null) {
            return f0Var.f1759b;
        }
        return null;
    }

    boolean l() {
        return this.f1820i.n();
    }

    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i6) {
        boolean zA;
        boolean z5;
        String strO;
        String strO2;
        int iA;
        float f6;
        Context context = this.f1812a.getContext();
        androidx.appcompat.widget.e eVarB = androidx.appcompat.widget.e.b();
        h0 h0VarV = h0.v(context, attributeSet, i.j.AppCompatTextHelper, i6, 0);
        TextView textView = this.f1812a;
        r0.l0(textView, textView.getContext(), i.j.AppCompatTextHelper, attributeSet, h0VarV.r(), i6, 0);
        int iN = h0VarV.n(i.j.AppCompatTextHelper_android_textAppearance, -1);
        if (h0VarV.s(i.j.AppCompatTextHelper_android_drawableLeft)) {
            this.f1813b = d(context, eVarB, h0VarV.n(i.j.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (h0VarV.s(i.j.AppCompatTextHelper_android_drawableTop)) {
            this.f1814c = d(context, eVarB, h0VarV.n(i.j.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (h0VarV.s(i.j.AppCompatTextHelper_android_drawableRight)) {
            this.f1815d = d(context, eVarB, h0VarV.n(i.j.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (h0VarV.s(i.j.AppCompatTextHelper_android_drawableBottom)) {
            this.f1816e = d(context, eVarB, h0VarV.n(i.j.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (h0VarV.s(i.j.AppCompatTextHelper_android_drawableStart)) {
            this.f1817f = d(context, eVarB, h0VarV.n(i.j.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (h0VarV.s(i.j.AppCompatTextHelper_android_drawableEnd)) {
            this.f1818g = d(context, eVarB, h0VarV.n(i.j.AppCompatTextHelper_android_drawableEnd, 0));
        }
        h0VarV.x();
        boolean z6 = this.f1812a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z7 = true;
        if (iN != -1) {
            h0 h0VarT = h0.t(context, iN, i.j.TextAppearance);
            if (z6 || !h0VarT.s(i.j.TextAppearance_textAllCaps)) {
                zA = false;
                z5 = false;
            } else {
                zA = h0VarT.a(i.j.TextAppearance_textAllCaps, false);
                z5 = true;
            }
            C(context, h0VarT);
            strO = h0VarT.s(i.j.TextAppearance_textLocale) ? h0VarT.o(i.j.TextAppearance_textLocale) : null;
            strO2 = h0VarT.s(i.j.TextAppearance_fontVariationSettings) ? h0VarT.o(i.j.TextAppearance_fontVariationSettings) : null;
            h0VarT.x();
        } else {
            zA = false;
            z5 = false;
            strO = null;
            strO2 = null;
        }
        h0 h0VarV2 = h0.v(context, attributeSet, i.j.TextAppearance, i6, 0);
        if (z6 || !h0VarV2.s(i.j.TextAppearance_textAllCaps)) {
            z7 = z5;
        } else {
            zA = h0VarV2.a(i.j.TextAppearance_textAllCaps, false);
        }
        if (h0VarV2.s(i.j.TextAppearance_textLocale)) {
            strO = h0VarV2.o(i.j.TextAppearance_textLocale);
        }
        if (h0VarV2.s(i.j.TextAppearance_fontVariationSettings)) {
            strO2 = h0VarV2.o(i.j.TextAppearance_fontVariationSettings);
        }
        if (h0VarV2.s(i.j.TextAppearance_android_textSize) && h0VarV2.f(i.j.TextAppearance_android_textSize, -1) == 0) {
            this.f1812a.setTextSize(0, 0.0f);
        }
        C(context, h0VarV2);
        h0VarV2.x();
        if (!z6 && z7) {
            s(zA);
        }
        Typeface typeface = this.f1823l;
        if (typeface != null) {
            if (this.f1822k == -1) {
                this.f1812a.setTypeface(typeface, this.f1821j);
            } else {
                this.f1812a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            d.d(this.f1812a, strO2);
        }
        if (strO != null) {
            c.b(this.f1812a, c.a(strO));
        }
        this.f1820i.o(attributeSet, i6);
        if (o0.f1833a && this.f1820i.j() != 0) {
            int[] iArrI = this.f1820i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f1812a) != -1.0f) {
                    d.b(this.f1812a, this.f1820i.g(), this.f1820i.f(), this.f1820i.h(), 0);
                } else {
                    d.c(this.f1812a, iArrI, 0);
                }
            }
        }
        h0 h0VarU = h0.u(context, attributeSet, i.j.AppCompatTextView);
        int iN2 = h0VarU.n(i.j.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableC = iN2 != -1 ? eVarB.c(context, iN2) : null;
        int iN3 = h0VarU.n(i.j.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableC2 = iN3 != -1 ? eVarB.c(context, iN3) : null;
        int iN4 = h0VarU.n(i.j.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableC3 = iN4 != -1 ? eVarB.c(context, iN4) : null;
        int iN5 = h0VarU.n(i.j.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableC4 = iN5 != -1 ? eVarB.c(context, iN5) : null;
        int iN6 = h0VarU.n(i.j.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableC5 = iN6 != -1 ? eVarB.c(context, iN6) : null;
        int iN7 = h0VarU.n(i.j.AppCompatTextView_drawableEndCompat, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? eVarB.c(context, iN7) : null);
        if (h0VarU.s(i.j.AppCompatTextView_drawableTint)) {
            androidx.core.widget.i.g(this.f1812a, h0VarU.c(i.j.AppCompatTextView_drawableTint));
        }
        if (h0VarU.s(i.j.AppCompatTextView_drawableTintMode)) {
            androidx.core.widget.i.h(this.f1812a, s.e(h0VarU.k(i.j.AppCompatTextView_drawableTintMode, -1), null));
        }
        int iF = h0VarU.f(i.j.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iF2 = h0VarU.f(i.j.AppCompatTextView_lastBaselineToBottomHeight, -1);
        if (h0VarU.s(i.j.AppCompatTextView_lineHeight)) {
            TypedValue typedValueW = h0VarU.w(i.j.AppCompatTextView_lineHeight);
            if (typedValueW == null || typedValueW.type != 5) {
                f6 = h0VarU.f(i.j.AppCompatTextView_lineHeight, -1);
                iA = -1;
            } else {
                iA = x4.n.a(typedValueW.data);
                f6 = TypedValue.complexToFloat(typedValueW.data);
            }
        } else {
            iA = -1;
            f6 = -1.0f;
        }
        h0VarU.x();
        if (iF != -1) {
            androidx.core.widget.i.i(this.f1812a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.j(this.f1812a, iF2);
        }
        if (f6 != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.i.k(this.f1812a, (int) f6);
            } else {
                androidx.core.widget.i.l(this.f1812a, iA, f6);
            }
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1824m) {
            this.f1823l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f1821j));
                } else {
                    textView.setTypeface(typeface, this.f1821j);
                }
            }
        }
    }

    void o(boolean z5, int i6, int i7, int i8, int i9) {
        if (o0.f1833a) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i6) {
        String strO;
        h0 h0VarT = h0.t(context, i6, i.j.TextAppearance);
        if (h0VarT.s(i.j.TextAppearance_textAllCaps)) {
            s(h0VarT.a(i.j.TextAppearance_textAllCaps, false));
        }
        if (h0VarT.s(i.j.TextAppearance_android_textSize) && h0VarT.f(i.j.TextAppearance_android_textSize, -1) == 0) {
            this.f1812a.setTextSize(0, 0.0f);
        }
        C(context, h0VarT);
        if (h0VarT.s(i.j.TextAppearance_fontVariationSettings) && (strO = h0VarT.o(i.j.TextAppearance_fontVariationSettings)) != null) {
            d.d(this.f1812a, strO);
        }
        h0VarT.x();
        Typeface typeface = this.f1823l;
        if (typeface != null) {
            this.f1812a.setTypeface(typeface, this.f1821j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        a5.a.e(editorInfo, textView.getText());
    }

    void s(boolean z5) {
        this.f1812a.setAllCaps(z5);
    }

    void t(int i6, int i7, int i8, int i9) throws IllegalArgumentException {
        this.f1820i.p(i6, i7, i8, i9);
    }

    void u(int[] iArr, int i6) throws IllegalArgumentException {
        this.f1820i.q(iArr, i6);
    }

    void v(int i6) {
        this.f1820i.r(i6);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1819h == null) {
            this.f1819h = new f0();
        }
        f0 f0Var = this.f1819h;
        f0Var.f1758a = colorStateList;
        f0Var.f1761d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1819h == null) {
            this.f1819h = new f0();
        }
        f0 f0Var = this.f1819h;
        f0Var.f1759b = mode;
        f0Var.f1760c = mode != null;
        z();
    }
}
