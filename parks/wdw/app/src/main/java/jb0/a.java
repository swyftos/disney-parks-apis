package jb0;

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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.j;
import db0.d;
import gb0.g;
import gb0.h;
import gb0.i;
import gb0.k;
import qa0.c;
import qa0.e;
import qa0.l;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
public class a extends i implements j.b {
    private static final int o0 = l.Widget_MaterialComponents_Tooltip;
    private static final int p0 = c.tooltipStyle;
    private CharSequence J;
    private final Context K;
    private final Paint.FontMetrics L;
    private final j M;
    private final View.OnLayoutChangeListener N;
    private final Rect O;
    private int Q;
    private int R;
    private int S;
    private int T;
    private boolean V;
    private int W;
    private int X;
    private float Y;
    private float Z;
    private float h0;
    private float m0;
    private float n0;

    /* JADX INFO: renamed from: jb0.a$a, reason: collision with other inner class name */
    class ViewOnLayoutChangeListenerC0038a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0038a() {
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
        this.N = new ViewOnLayoutChangeListenerC0038a();
        this.O = new Rect();
        this.Y = 1.0f;
        this.Z = 1.0f;
        this.h0 = 0.5f;
        this.m0 = 0.5f;
        this.n0 = 1.0f;
        this.K = context;
        jVar.g().density = context.getResources().getDisplayMetrics().density;
        jVar.g().setTextAlign(Paint.Align.CENTER);
    }

    private float D0() {
        int i;
        if (((this.O.right - getBounds().right) - this.X) - this.T < 0) {
            i = ((this.O.right - getBounds().right) - this.X) - this.T;
        } else {
            if (((this.O.left - getBounds().left) - this.X) + this.T <= 0) {
                return BitmapDescriptorFactory.HUE_RED;
            }
            i = ((this.O.left - getBounds().left) - this.X) + this.T;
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
        float fWidth = (float) ((((double) getBounds().width()) - (((double) this.W) * Math.sqrt(2.0d))) / 2.0d);
        return new k(new h(this.W), Math.min(Math.max(f, -fWidth), fWidth));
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
            this.M.g().setAlpha((int) (this.n0 * 255.0f));
        }
        CharSequence charSequence = this.J;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iF0, this.M.g());
    }

    private float K0() {
        CharSequence charSequence = this.J;
        return charSequence == null ? BitmapDescriptorFactory.HUE_RED : this.M.h(charSequence.toString());
    }

    private void L0(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayI = com.google.android.material.internal.l.i(this.K, attributeSet, m.Tooltip, i, i2, new int[0]);
        this.W = this.K.getResources().getDimensionPixelSize(e.mtrl_tooltip_arrowSize);
        boolean z = typedArrayI.getBoolean(m.Tooltip_showMarker, true);
        this.V = z;
        if (z) {
            setShapeAppearanceModel(K().w().s(H0()).m());
        } else {
            this.W = 0;
        }
        P0(typedArrayI.getText(m.Tooltip_android_text));
        d dVarG = db0.c.g(this.K, typedArrayI, m.Tooltip_android_textAppearance);
        if (dVarG != null && typedArrayI.hasValue(m.Tooltip_android_textColor)) {
            dVarG.n(db0.c.a(this.K, typedArrayI, m.Tooltip_android_textColor));
        }
        Q0(dVarG);
        i0(ColorStateList.valueOf(typedArrayI.getColor(m.Tooltip_backgroundTint, wa0.a.i(m4.d.l(wa0.a.c(this.K, R.attr.colorBackground, a.class.getCanonicalName()), 229), m4.d.l(wa0.a.c(this.K, c.colorOnBackground, a.class.getCanonicalName()), 153)))));
        u0(ColorStateList.valueOf(wa0.a.c(this.K, c.colorSurface, a.class.getCanonicalName())));
        this.Q = typedArrayI.getDimensionPixelSize(m.Tooltip_android_padding, 0);
        this.R = typedArrayI.getDimensionPixelSize(m.Tooltip_android_minWidth, 0);
        this.S = typedArrayI.getDimensionPixelSize(m.Tooltip_android_minHeight, 0);
        this.T = typedArrayI.getDimensionPixelSize(m.Tooltip_android_layout_margin, 0);
        typedArrayI.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.X = iArr[0];
        view.getWindowVisibleDisplayFrame(this.O);
    }

    public void I0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.N);
    }

    public void M0(float f, float f2) {
        this.h0 = f;
        this.m0 = f2;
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
        this.Y = f;
        this.Z = f;
        this.n0 = ra0.a.b(BitmapDescriptorFactory.HUE_RED, 1.0f, 0.19f, 1.0f, f);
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

    @Override // com.google.android.material.internal.j.b
    public void a() {
        invalidateSelf();
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fD0 = D0();
        float f = (float) (-((((double) this.W) * Math.sqrt(2.0d)) - ((double) this.W)));
        canvas.scale(this.Y, this.Z, getBounds().left + (getBounds().width() * this.h0), getBounds().top + (getBounds().height() * this.m0));
        canvas.translate(fD0, f);
        super.draw(canvas);
        J0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.M.g().getTextSize(), this.S);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.Q * 2) + K0(), this.R);
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.V) {
            setShapeAppearanceModel(K().w().s(H0()).m());
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
