package sa0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.j;
import ma0.d;
import pa0.g;
import pa0.h;
import pa0.i;
import pa0.k;
import z90.c;
import z90.e;
import z90.l;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public class a extends i implements j.b {
    private static final int b0 = l.L;
    private static final int c0 = c.p0;
    private CharSequence J;
    private final Context K;
    private final Paint.FontMetrics L;
    private final j M;
    private final View.OnLayoutChangeListener N;
    private final Rect O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private boolean T;
    private int U;
    private int V;
    private float W;
    private float X;
    private float Y;
    private float Z;
    private float a0;

    /* JADX INFO: renamed from: sa0.a$a, reason: collision with other inner class name */
    class ViewOnLayoutChangeListenerC0002a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0002a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            a.this.R0(view);
        }
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.L = new Paint.FontMetrics();
        j jVar = new j(this);
        this.M = jVar;
        this.N = new ViewOnLayoutChangeListenerC0002a();
        this.O = new Rect();
        this.W = 1.0f;
        this.X = 1.0f;
        this.Y = 0.5f;
        this.Z = 0.5f;
        this.a0 = 1.0f;
        this.K = context;
        jVar.g().density = context.getResources().getDisplayMetrics().density;
        jVar.g().setTextAlign(Paint.Align.CENTER);
    }

    private float D0() {
        int i;
        if (((this.O.right - getBounds().right) - this.V) - this.S < 0) {
            i = ((this.O.right - getBounds().right) - this.V) - this.S;
        } else {
            if (((this.O.left - getBounds().left) - this.V) + this.S <= 0) {
                return 0.0f;
            }
            i = ((this.O.left - getBounds().left) - this.V) + this.S;
        }
        return i;
    }

    private float E0() {
        this.M.g().getFontMetrics(this.L);
        Paint.FontMetrics fontMetrics = this.L;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float F0(Rect rect) {
        return rect.centerY() - E0();
    }

    public static a G0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.L0(attributeSet, i, i2);
        return aVar;
    }

    private g H0() {
        float f = -D0();
        float fWidth = (float) ((((double) getBounds().width()) - (((double) this.U) * Math.sqrt(2.0d))) / 2.0d);
        return new k(new h(this.U), Math.min(Math.max(f, -fWidth), fWidth));
    }

    private void J0(Canvas canvas) {
        if (this.J == null) {
            return;
        }
        Rect bounds = getBounds();
        int iF0 = (int) F0(bounds);
        if (this.M.e() != null) {
            this.M.g().drawableState = getState();
            this.M.n(this.K);
            this.M.g().setAlpha((int) (this.a0 * 255.0f));
        }
        CharSequence charSequence = this.J;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iF0, this.M.g());
    }

    private float K0() {
        CharSequence charSequence = this.J;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.M.h(charSequence.toString());
    }

    private void L0(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayI = com.google.android.material.internal.l.i(this.K, attributeSet, m.B9, i, i2, new int[0]);
        this.U = this.K.getResources().getDimensionPixelSize(e.I0);
        boolean z = typedArrayI.getBoolean(m.K9, true);
        this.T = z;
        if (z) {
            setShapeAppearanceModel(K().w().s(H0()).m());
        } else {
            this.U = 0;
        }
        P0(typedArrayI.getText(m.I9));
        d dVarG = ma0.c.g(this.K, typedArrayI, m.C9);
        if (dVarG != null && typedArrayI.hasValue(m.D9)) {
            dVarG.n(ma0.c.a(this.K, typedArrayI, m.D9));
        }
        Q0(dVarG);
        i0(ColorStateList.valueOf(typedArrayI.getColor(m.J9, fa0.a.i(i4.d.l(fa0.a.c(this.K, R.attr.colorBackground, a.class.getCanonicalName()), 229), i4.d.l(fa0.a.c(this.K, c.h, a.class.getCanonicalName()), 153)))));
        u0(ColorStateList.valueOf(fa0.a.c(this.K, c.l, a.class.getCanonicalName())));
        this.P = typedArrayI.getDimensionPixelSize(m.E9, 0);
        this.Q = typedArrayI.getDimensionPixelSize(m.G9, 0);
        this.R = typedArrayI.getDimensionPixelSize(m.H9, 0);
        this.S = typedArrayI.getDimensionPixelSize(m.F9, 0);
        typedArrayI.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.V = iArr[0];
        view.getWindowVisibleDisplayFrame(this.O);
    }

    public void I0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.N);
    }

    public void M0(float f, float f2) {
        this.Y = f;
        this.Z = f2;
        invalidateSelf();
    }

    public void N0(View view) {
        if (view == null) {
            return;
        }
        R0(view);
        view.addOnLayoutChangeListener(this.N);
    }

    public void O0(float f) {
        this.W = f;
        this.X = f;
        this.a0 = aa0.a.b(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void P0(CharSequence charSequence) {
        if (TextUtils.equals(this.J, charSequence)) {
            return;
        }
        this.J = charSequence;
        this.M.m(true);
        invalidateSelf();
    }

    public void Q0(d dVar) {
        this.M.k(dVar, this.K);
    }

    public void a() {
        invalidateSelf();
    }

    @Override // pa0.i, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fD0 = D0();
        float f = (float) (-((((double) this.U) * Math.sqrt(2.0d)) - ((double) this.U)));
        canvas.scale(this.W, this.X, getBounds().left + (getBounds().width() * this.Y), getBounds().top + (getBounds().height() * this.Z));
        canvas.translate(fD0, f);
        super.draw(canvas);
        J0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.M.g().getTextSize(), this.R);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.P * 2) + K0(), this.Q);
    }

    @Override // pa0.i, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.T) {
            setShapeAppearanceModel(K().w().s(H0()).m());
        }
    }

    @Override // pa0.i, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
