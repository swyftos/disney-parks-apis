package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import p159m0.C4523s;
import p159m0.Q;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final boolean f31146t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Paint f31147u0 = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Typeface f31148A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f31149B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Typeface f31150C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Typeface f31151D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p151l5.a f31152E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p151l5.a f31153F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f31154G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f31155H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f31156I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f31158K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Bitmap f31159L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Paint f31160M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f31161N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f31162O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f31163P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f31164Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f31165R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f31166S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int[] f31167T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f31168U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final TextPaint f31169V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final TextPaint f31170W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private TimeInterpolator f31171X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private TimeInterpolator f31172Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f31173Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f31174a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f31175a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31176b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f31177b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f31178c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f31179c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f31180d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f31181d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f31182e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f31183e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f31184f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f31185f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f31186g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ColorStateList f31187g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f31188h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f31189h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f31190i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f31191i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f31192j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f31193j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private StaticLayout f31195k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f31197l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f31199m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f31201n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f31202o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f31203o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f31204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f31208r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f31210s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f31212t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f31213u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f31214v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f31215w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f31216x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f31217y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f31218z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f31194k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f31196l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f31198m = 15.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f31200n = 15.0f;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f31157J = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f31205p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f31207q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f31209r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f31211s0 = j.f31239n;

    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class a implements p151l5.a.InterfaceC0443a {
        a() {
        }

        @Override // p151l5.a.InterfaceC0443a
        public void a(Typeface typeface) {
            b.this.T(typeface);
        }
    }

    public b(View view) {
        this.f31174a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f31169V = textPaint;
        this.f31170W = new TextPaint(textPaint);
        this.f31190i = new Rect();
        this.f31188h = new Rect();
        this.f31192j = new RectF();
        this.f31184f = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f31198m);
        textPaint.setTypeface(this.f31148A);
        textPaint.setLetterSpacing(this.f31191i0);
    }

    private void B(float f10) {
        if (this.f31180d) {
            this.f31192j.set(f10 < this.f31184f ? this.f31188h : this.f31190i);
            return;
        }
        this.f31192j.left = G(this.f31188h.left, this.f31190i.left, f10, this.f31171X);
        this.f31192j.top = G(this.f31208r, this.f31210s, f10, this.f31171X);
        this.f31192j.right = G(this.f31188h.right, this.f31190i.right, f10, this.f31171X);
        this.f31192j.bottom = G(this.f31188h.bottom, this.f31190i.bottom, f10, this.f31171X);
    }

    private static boolean C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean D() {
        return Q.y(this.f31174a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z10) {
        return (z10 ? p132k0.e.f46993d : p132k0.e.f46992c).a(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return X4.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean M(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void Q(float f10) {
        this.f31199m0 = f10;
        Q.b0(this.f31174a);
    }

    private boolean U(Typeface typeface) {
        p151l5.a aVar = this.f31153F;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f31218z == typeface) {
            return false;
        }
        this.f31218z = typeface;
        Typeface typefaceB = p151l5.h.b(this.f31174a.getContext().getResources().getConfiguration(), typeface);
        this.f31217y = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f31218z;
        }
        this.f31216x = typefaceB;
        return true;
    }

    private void Y(float f10) {
        this.f31201n0 = f10;
        Q.b0(this.f31174a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        StaticLayout staticLayout;
        i(1.0f, z10);
        CharSequence charSequence = this.f31155H;
        if (charSequence != null && (staticLayout = this.f31195k0) != null) {
            this.f31203o0 = TextUtils.ellipsize(charSequence, this.f31169V, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f31203o0;
        float fI = 0.0f;
        if (charSequence2 != null) {
            this.f31197l0 = I(this.f31169V, charSequence2);
        } else {
            this.f31197l0 = 0.0f;
        }
        int iB = C4523s.b(this.f31196l, this.f31156I ? 1 : 0);
        int i10 = iB & 112;
        if (i10 == 48) {
            this.f31210s = this.f31190i.top;
        } else if (i10 != 80) {
            this.f31210s = this.f31190i.centerY() - ((this.f31169V.descent() - this.f31169V.ascent()) / 2.0f);
        } else {
            this.f31210s = this.f31190i.bottom + this.f31169V.ascent();
        }
        int i11 = iB & 8388615;
        if (i11 == 1) {
            this.f31213u = this.f31190i.centerX() - (this.f31197l0 / 2.0f);
        } else if (i11 != 5) {
            this.f31213u = this.f31190i.left;
        } else {
            this.f31213u = this.f31190i.right - this.f31197l0;
        }
        i(0.0f, z10);
        StaticLayout staticLayout2 = this.f31195k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f31195k0;
        if (staticLayout3 == null || this.f31205p0 <= 1) {
            CharSequence charSequence3 = this.f31155H;
            if (charSequence3 != null) {
                fI = I(this.f31169V, charSequence3);
            }
        } else {
            fI = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f31195k0;
        this.f31206q = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iB2 = C4523s.b(this.f31194k, this.f31156I ? 1 : 0);
        int i12 = iB2 & 112;
        if (i12 == 48) {
            this.f31208r = this.f31188h.top;
        } else if (i12 != 80) {
            this.f31208r = this.f31188h.centerY() - (height / 2.0f);
        } else {
            this.f31208r = (this.f31188h.bottom - height) + this.f31169V.descent();
        }
        int i13 = iB2 & 8388615;
        if (i13 == 1) {
            this.f31212t = this.f31188h.centerX() - (fI / 2.0f);
        } else if (i13 != 5) {
            this.f31212t = this.f31188h.left;
        } else {
            this.f31212t = this.f31188h.right - fI;
        }
        j();
        e0(this.f31178c);
    }

    private void c() {
        g(this.f31178c);
    }

    private boolean c0(Typeface typeface) {
        p151l5.a aVar = this.f31152E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f31150C == typeface) {
            return false;
        }
        this.f31150C = typeface;
        Typeface typefaceB = p151l5.h.b(this.f31174a.getContext().getResources().getConfiguration(), typeface);
        this.f31149B = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f31150C;
        }
        this.f31148A = typefaceB;
        return true;
    }

    private float d(float f10) {
        float f11 = this.f31184f;
        return f10 <= f11 ? X4.a.b(1.0f, 0.0f, this.f31182e, f11, f10) : X4.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private float e() {
        float f10 = this.f31182e;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private void e0(float f10) {
        h(f10);
        boolean z10 = f31146t0 && this.f31161N != 1.0f;
        this.f31158K = z10;
        if (z10) {
            n();
        }
        Q.b0(this.f31174a);
    }

    private boolean f(CharSequence charSequence) {
        boolean zD = D();
        return this.f31157J ? F(charSequence, zD) : zD;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (!this.f31180d) {
            this.f31214v = G(this.f31212t, this.f31213u, f10, this.f31171X);
            this.f31215w = G(this.f31208r, this.f31210s, f10, this.f31171X);
            e0(f10);
            f11 = f10;
        } else if (f10 < this.f31184f) {
            this.f31214v = this.f31212t;
            this.f31215w = this.f31208r;
            e0(0.0f);
            f11 = 0.0f;
        } else {
            this.f31214v = this.f31213u;
            this.f31215w = this.f31210s - Math.max(0, this.f31186g);
            e0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = X4.a.f13142b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f31204p != this.f31202o) {
            this.f31169V.setColor(a(v(), t(), f11));
        } else {
            this.f31169V.setColor(t());
        }
        float f12 = this.f31189h0;
        float f13 = this.f31191i0;
        if (f12 != f13) {
            this.f31169V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.f31169V.setLetterSpacing(f12);
        }
        this.f31163P = G(this.f31181d0, this.f31173Z, f10, null);
        this.f31164Q = G(this.f31183e0, this.f31175a0, f10, null);
        this.f31165R = G(this.f31185f0, this.f31177b0, f10, null);
        int iA = a(u(this.f31187g0), u(this.f31179c0), f10);
        this.f31166S = iA;
        this.f31169V.setShadowLayer(this.f31163P, this.f31164Q, this.f31165R, iA);
        if (this.f31180d) {
            this.f31169V.setAlpha((int) (d(f10) * this.f31169V.getAlpha()));
        }
        Q.b0(this.f31174a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        boolean z11;
        float f11;
        float f12;
        boolean z12;
        if (this.f31154G == null) {
            return;
        }
        float fWidth = this.f31190i.width();
        float fWidth2 = this.f31188h.width();
        if (C(f10, 1.0f)) {
            f11 = this.f31200n;
            f12 = this.f31189h0;
            this.f31161N = 1.0f;
            Typeface typeface = this.f31151D;
            Typeface typeface2 = this.f31216x;
            if (typeface != typeface2) {
                this.f31151D = typeface2;
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            float f13 = this.f31198m;
            float f14 = this.f31191i0;
            Typeface typeface3 = this.f31151D;
            Typeface typeface4 = this.f31148A;
            if (typeface3 != typeface4) {
                this.f31151D = typeface4;
                z11 = true;
            } else {
                z11 = false;
            }
            if (C(f10, 0.0f)) {
                this.f31161N = 1.0f;
            } else {
                this.f31161N = G(this.f31198m, this.f31200n, f10, this.f31172Y) / this.f31198m;
            }
            float f15 = this.f31200n / this.f31198m;
            fWidth = (!z10 && fWidth2 * f15 > fWidth) ? Math.min(fWidth / f15, fWidth2) : fWidth2;
            f11 = f13;
            f12 = f14;
            z12 = z11;
        }
        if (fWidth > 0.0f) {
            z12 = ((this.f31162O > f11 ? 1 : (this.f31162O == f11 ? 0 : -1)) != 0) || ((this.f31193j0 > f12 ? 1 : (this.f31193j0 == f12 ? 0 : -1)) != 0) || this.f31168U || z12;
            this.f31162O = f11;
            this.f31193j0 = f12;
            this.f31168U = false;
        }
        if (this.f31155H == null || z12) {
            this.f31169V.setTextSize(this.f31162O);
            this.f31169V.setTypeface(this.f31151D);
            this.f31169V.setLetterSpacing(this.f31193j0);
            this.f31169V.setLinearText(this.f31161N != 1.0f);
            this.f31156I = f(this.f31154G);
            StaticLayout staticLayoutK = k(k0() ? this.f31205p0 : 1, fWidth, this.f31156I);
            this.f31195k0 = staticLayoutK;
            this.f31155H = staticLayoutK.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.f31159L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f31159L = null;
        }
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        return (StaticLayout) p146l0.h.g(j.b(this.f31154G, this.f31169V, (int) f10).d(TextUtils.TruncateAt.END).g(z10).c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).f(false).i(i10).h(this.f31207q0, this.f31209r0).e(this.f31211s0).a());
    }

    private boolean k0() {
        if (this.f31205p0 > 1) {
            return (!this.f31156I || this.f31180d) && !this.f31158K;
        }
        return false;
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.f31169V.getAlpha();
        canvas.translate(f10, f11);
        float f12 = alpha;
        this.f31169V.setAlpha((int) (this.f31201n0 * f12));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint = this.f31169V;
            textPaint.setShadowLayer(this.f31163P, this.f31164Q, this.f31165R, p046d5.a.a(this.f31166S, textPaint.getAlpha()));
        }
        this.f31195k0.draw(canvas);
        this.f31169V.setAlpha((int) (this.f31199m0 * f12));
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f31169V;
            textPaint2.setShadowLayer(this.f31163P, this.f31164Q, this.f31165R, p046d5.a.a(this.f31166S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f31195k0.getLineBaseline(0);
        CharSequence charSequence = this.f31203o0;
        float f13 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, this.f31169V);
        if (i10 >= 31) {
            this.f31169V.setShadowLayer(this.f31163P, this.f31164Q, this.f31165R, this.f31166S);
        }
        if (this.f31180d) {
            return;
        }
        String strTrim = this.f31203o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f31169V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f31195k0.getLineEnd(0), str.length()), 0.0f, f13, (Paint) this.f31169V);
    }

    private void n() {
        if (this.f31159L != null || this.f31188h.isEmpty() || TextUtils.isEmpty(this.f31155H)) {
            return;
        }
        g(0.0f);
        int width = this.f31195k0.getWidth();
        int height = this.f31195k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f31159L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f31195k0.draw(new Canvas(this.f31159L));
        if (this.f31160M == null) {
            this.f31160M = new Paint(3);
        }
    }

    private float r(int i10, int i11) {
        float f10;
        float f11;
        int i12;
        if (i11 == 17 || (i11 & 7) == 1) {
            f10 = i10 / 2.0f;
            f11 = this.f31197l0 / 2.0f;
        } else if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            if (this.f31156I) {
                i12 = this.f31190i.left;
                return i12;
            }
            f10 = this.f31190i.right;
            f11 = this.f31197l0;
        } else {
            if (!this.f31156I) {
                i12 = this.f31190i.left;
                return i12;
            }
            f10 = this.f31190i.right;
            f11 = this.f31197l0;
        }
        return f10 - f11;
    }

    private float s(RectF rectF, int i10, int i11) {
        float f10;
        float f11;
        int i12;
        if (i11 == 17 || (i11 & 7) == 1) {
            f10 = i10 / 2.0f;
            f11 = this.f31197l0 / 2.0f;
        } else if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            if (!this.f31156I) {
                i12 = this.f31190i.right;
                return i12;
            }
            f10 = rectF.left;
            f11 = this.f31197l0;
        } else {
            if (this.f31156I) {
                i12 = this.f31190i.right;
                return i12;
            }
            f10 = rectF.left;
            f11 = this.f31197l0;
        }
        return f10 + f11;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f31167T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f31202o);
    }

    private Layout.Alignment y() {
        int iB = C4523s.b(this.f31194k, this.f31156I ? 1 : 0) & 7;
        if (iB == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iB != 5) {
            return this.f31156I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f31156I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f31200n);
        textPaint.setTypeface(this.f31216x);
        textPaint.setLetterSpacing(this.f31189h0);
    }

    public final boolean E() {
        ColorStateList colorStateList = this.f31204p;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f31202o;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f31218z;
            if (typeface != null) {
                this.f31217y = p151l5.h.b(configuration, typeface);
            }
            Typeface typeface2 = this.f31150C;
            if (typeface2 != null) {
                this.f31149B = p151l5.h.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f31217y;
            if (typeface3 == null) {
                typeface3 = this.f31218z;
            }
            this.f31216x = typeface3;
            Typeface typeface4 = this.f31149B;
            if (typeface4 == null) {
                typeface4 = this.f31150C;
            }
            this.f31148A = typeface4;
            L(true);
        }
    }

    void J() {
        this.f31176b = this.f31190i.width() > 0 && this.f31190i.height() > 0 && this.f31188h.width() > 0 && this.f31188h.height() > 0;
    }

    public void K() {
        L(false);
    }

    public void L(boolean z10) {
        if ((this.f31174a.getHeight() <= 0 || this.f31174a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (M(this.f31190i, i10, i11, i12, i13)) {
            return;
        }
        this.f31190i.set(i10, i11, i12, i13);
        this.f31168U = true;
        J();
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        p151l5.d dVar = new p151l5.d(this.f31174a.getContext(), i10);
        if (dVar.i() != null) {
            this.f31204p = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f31200n = dVar.j();
        }
        ColorStateList colorStateList = dVar.f47430c;
        if (colorStateList != null) {
            this.f31179c0 = colorStateList;
        }
        this.f31175a0 = dVar.f47435h;
        this.f31177b0 = dVar.f47436i;
        this.f31173Z = dVar.f47437j;
        this.f31189h0 = dVar.f47439l;
        p151l5.a aVar = this.f31153F;
        if (aVar != null) {
            aVar.c();
        }
        this.f31153F = new p151l5.a(new a(), dVar.e());
        dVar.h(this.f31174a.getContext(), this.f31153F);
        K();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f31204p != colorStateList) {
            this.f31204p = colorStateList;
            K();
        }
    }

    public void S(int i10) {
        if (this.f31196l != i10) {
            this.f31196l = i10;
            K();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            K();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (M(this.f31188h, i10, i11, i12, i13)) {
            return;
        }
        this.f31188h.set(i10, i11, i12, i13);
        this.f31168U = true;
        J();
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f31191i0 != f10) {
            this.f31191i0 = f10;
            K();
        }
    }

    public void Z(ColorStateList colorStateList) {
        if (this.f31202o != colorStateList) {
            this.f31202o = colorStateList;
            K();
        }
    }

    public void a0(int i10) {
        if (this.f31194k != i10) {
            this.f31194k = i10;
            K();
        }
    }

    public void b0(float f10) {
        if (this.f31198m != f10) {
            this.f31198m = f10;
            K();
        }
    }

    public void d0(float f10) {
        float fA = p080g0.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f31178c) {
            this.f31178c = fA;
            c();
        }
    }

    public void f0(TimeInterpolator timeInterpolator) {
        this.f31171X = timeInterpolator;
        K();
    }

    public final boolean g0(int[] iArr) {
        this.f31167T = iArr;
        if (!E()) {
            return false;
        }
        K();
        return true;
    }

    public void h0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f31154G, charSequence)) {
            this.f31154G = charSequence;
            this.f31155H = null;
            j();
            K();
        }
    }

    public void i0(TimeInterpolator timeInterpolator) {
        this.f31172Y = timeInterpolator;
        K();
    }

    public void j0(Typeface typeface) {
        boolean zU = U(typeface);
        boolean zC0 = c0(typeface);
        if (zU || zC0) {
            K();
        }
    }

    public void l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f31155H == null || !this.f31176b) {
            return;
        }
        this.f31169V.setTextSize(this.f31162O);
        float f10 = this.f31214v;
        float f11 = this.f31215w;
        boolean z10 = this.f31158K && this.f31159L != null;
        float f12 = this.f31161N;
        if (f12 != 1.0f && !this.f31180d) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.f31159L, f10, f11, this.f31160M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!k0() || (this.f31180d && this.f31178c <= this.f31184f)) {
            canvas.translate(f10, f11);
            this.f31195k0.draw(canvas);
        } else {
            m(canvas, this.f31214v - this.f31195k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    public void o(RectF rectF, int i10, int i11) {
        this.f31156I = f(this.f31154G);
        rectF.left = r(i10, i11);
        rectF.top = this.f31190i.top;
        rectF.right = s(rectF, i10, i11);
        rectF.bottom = this.f31190i.top + q();
    }

    public ColorStateList p() {
        return this.f31204p;
    }

    public float q() {
        z(this.f31170W);
        return -this.f31170W.ascent();
    }

    public int t() {
        return u(this.f31204p);
    }

    public float w() {
        A(this.f31170W);
        return -this.f31170W.ascent();
    }

    public float x() {
        return this.f31178c;
    }
}
