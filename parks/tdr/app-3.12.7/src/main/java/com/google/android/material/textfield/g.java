package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import java.util.ArrayList;
import java.util.List;
import p159m0.Q;

/* JADX INFO: compiled from: IndicatorViewController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f31580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f31581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FrameLayout f31583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animator f31584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f31585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f31586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f31587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f31588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f31589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f31590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CharSequence f31591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f31592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f31593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f31594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f31595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f31596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f31597s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f31598t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Typeface f31599u;

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f31600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f31601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f31602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f31603d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f31600a = i10;
            this.f31601b = textView;
            this.f31602c = i11;
            this.f31603d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f31586h = this.f31600a;
            g.this.f31584f = null;
            TextView textView = this.f31601b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f31602c == 1 && g.this.f31590l != null) {
                    g.this.f31590l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f31603d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f31603d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f31603d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: IndicatorViewController.java */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = g.this.f31580b.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public g(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f31579a = context;
        this.f31580b = textInputLayout;
        this.f31585g = context.getResources().getDimensionPixelSize(R$dimen.design_textinput_caption_translate_y);
    }

    private void C(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f31586h = i11;
    }

    private void K(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void M(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean N(TextView textView, CharSequence charSequence) {
        if (Q.P(this.f31580b) && this.f31580b.isEnabled()) {
            return (this.f31587i == this.f31586h && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void Q(int i10, int i11, boolean z10) {
        g gVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f31584f = animatorSet;
            ArrayList arrayList = new ArrayList();
            gVar = this;
            gVar.i(arrayList, this.f31595q, this.f31596r, 2, i10, i11);
            gVar.i(arrayList, gVar.f31589k, gVar.f31590l, 1, i10, i11);
            X4.b.a(animatorSet, arrayList);
            animatorSet.addListener(gVar.new a(i11, gVar.m(i10), i10, gVar.m(i11)));
            animatorSet.start();
        } else {
            gVar = this;
            gVar.C(i10, i11);
        }
        gVar.f31580b.r0();
        gVar.f31580b.w0(z10);
        gVar.f31580b.E0();
    }

    private boolean g() {
        return (this.f31581c == null || this.f31580b.getEditText() == null) ? false : true;
    }

    private void i(List<Animator> list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            list.add(j(textView, i12 == i10));
            if (i12 == i10) {
                list.add(k(textView));
            }
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(X4.a.f13141a);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f31585g, 0.0f);
        objectAnimatorOfFloat.setDuration(217L);
        objectAnimatorOfFloat.setInterpolator(X4.a.f13144d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f31590l;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f31596r;
    }

    private int u(boolean z10, int i10, int i11) {
        return z10 ? this.f31579a.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean x(int i10) {
        return (i10 != 1 || this.f31590l == null || TextUtils.isEmpty(this.f31588j)) ? false : true;
    }

    boolean A() {
        return this.f31595q;
    }

    void B(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f31581c == null) {
            return;
        }
        if (!y(i10) || (frameLayout = this.f31583e) == null) {
            this.f31581c.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f31582d - 1;
        this.f31582d = i11;
        M(this.f31581c, i11);
    }

    void D(CharSequence charSequence) {
        this.f31591m = charSequence;
        TextView textView = this.f31590l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void E(boolean z10) {
        if (this.f31589k == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f31579a);
            this.f31590l = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            this.f31590l.setTextAlignment(5);
            Typeface typeface = this.f31599u;
            if (typeface != null) {
                this.f31590l.setTypeface(typeface);
            }
            F(this.f31592n);
            G(this.f31593o);
            D(this.f31591m);
            this.f31590l.setVisibility(4);
            Q.m0(this.f31590l, 1);
            e(this.f31590l, 0);
        } else {
            v();
            B(this.f31590l, 0);
            this.f31590l = null;
            this.f31580b.r0();
            this.f31580b.E0();
        }
        this.f31589k = z10;
    }

    void F(int i10) {
        this.f31592n = i10;
        TextView textView = this.f31590l;
        if (textView != null) {
            this.f31580b.d0(textView, i10);
        }
    }

    void G(ColorStateList colorStateList) {
        this.f31593o = colorStateList;
        TextView textView = this.f31590l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void H(int i10) {
        this.f31597s = i10;
        TextView textView = this.f31596r;
        if (textView != null) {
            androidx.core.widget.i.n(textView, i10);
        }
    }

    void I(boolean z10) {
        if (this.f31595q == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f31579a);
            this.f31596r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            this.f31596r.setTextAlignment(5);
            Typeface typeface = this.f31599u;
            if (typeface != null) {
                this.f31596r.setTypeface(typeface);
            }
            this.f31596r.setVisibility(4);
            Q.m0(this.f31596r, 1);
            H(this.f31597s);
            J(this.f31598t);
            e(this.f31596r, 1);
            this.f31596r.setAccessibilityDelegate(new b());
        } else {
            w();
            B(this.f31596r, 1);
            this.f31596r = null;
            this.f31580b.r0();
            this.f31580b.E0();
        }
        this.f31595q = z10;
    }

    void J(ColorStateList colorStateList) {
        this.f31598t = colorStateList;
        TextView textView = this.f31596r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void L(Typeface typeface) {
        if (typeface != this.f31599u) {
            this.f31599u = typeface;
            K(this.f31590l, typeface);
            K(this.f31596r, typeface);
        }
    }

    void O(CharSequence charSequence) {
        h();
        this.f31588j = charSequence;
        this.f31590l.setText(charSequence);
        int i10 = this.f31586h;
        if (i10 != 1) {
            this.f31587i = 1;
        }
        Q(i10, this.f31587i, N(this.f31590l, charSequence));
    }

    void P(CharSequence charSequence) {
        h();
        this.f31594p = charSequence;
        this.f31596r.setText(charSequence);
        int i10 = this.f31586h;
        if (i10 != 2) {
            this.f31587i = 2;
        }
        Q(i10, this.f31587i, N(this.f31596r, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f31581c == null && this.f31583e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f31579a);
            this.f31581c = linearLayout;
            linearLayout.setOrientation(0);
            this.f31580b.addView(this.f31581c, -1, -2);
            this.f31583e = new FrameLayout(this.f31579a);
            this.f31581c.addView(this.f31583e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f31580b.getEditText() != null) {
                f();
            }
        }
        if (y(i10)) {
            this.f31583e.setVisibility(0);
            this.f31583e.addView(textView);
        } else {
            this.f31581c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f31581c.setVisibility(0);
        this.f31582d++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f31580b.getEditText();
            boolean zG = p151l5.c.g(this.f31579a);
            Q.z0(this.f31581c, u(zG, R$dimen.material_helper_text_font_1_3_padding_horizontal, Q.D(editText)), u(zG, R$dimen.material_helper_text_font_1_3_padding_top, this.f31579a.getResources().getDimensionPixelSize(R$dimen.material_helper_text_default_padding_top)), u(zG, R$dimen.material_helper_text_font_1_3_padding_horizontal, Q.C(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f31584f;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return x(this.f31587i);
    }

    CharSequence n() {
        return this.f31591m;
    }

    CharSequence o() {
        return this.f31588j;
    }

    int p() {
        TextView textView = this.f31590l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList q() {
        TextView textView = this.f31590l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence r() {
        return this.f31594p;
    }

    View s() {
        return this.f31596r;
    }

    int t() {
        TextView textView = this.f31596r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void v() {
        this.f31588j = null;
        h();
        if (this.f31586h == 1) {
            if (!this.f31595q || TextUtils.isEmpty(this.f31594p)) {
                this.f31587i = 0;
            } else {
                this.f31587i = 2;
            }
        }
        Q(this.f31586h, this.f31587i, N(this.f31590l, ""));
    }

    void w() {
        h();
        int i10 = this.f31586h;
        if (i10 == 2) {
            this.f31587i = 0;
        }
        Q(i10, this.f31587i, N(this.f31596r, ""));
    }

    boolean y(int i10) {
        return i10 == 0 || i10 == 1;
    }

    boolean z() {
        return this.f31589k;
    }
}
