package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.q0;
import java.util.Arrays;
import u4.j;
import z90.e;
import z90.g;
import z90.i;
import z90.l;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.b {
    private final ClockHandView d;
    private final Rect e;
    private final RectF f;
    private final Rect g;
    private final SparseArray<TextView> h;
    private final androidx.core.view.a i;
    private final int[] j;
    private final float[] k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private String[] p;
    private float q;
    private final ColorStateList r;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.m(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.d.i()) - ClockFaceView.this.l);
            return true;
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            int iIntValue = ((Integer) view.getTag(g.r)).intValue();
            if (iIntValue > 0) {
                jVar.Z0((View) ClockFaceView.this.h.get(iIntValue - 1));
            }
            jVar.r0(j.h.a(0, 1, iIntValue, 1, false, view.isSelected()));
            jVar.p0(true);
            jVar.b(j.a.i);
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.e);
            float fCenterX = ClockFaceView.this.e.centerX();
            float fCenterY = ClockFaceView.this.e.centerY();
            ClockFaceView.this.d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z90.c.D);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void B(int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.h.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.p.length, size); i2++) {
            TextView textView = this.h.get(i2);
            if (i2 >= this.p.length) {
                removeView(textView);
                this.h.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(i.i, (ViewGroup) this, false);
                    this.h.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.p[i2]);
                textView.setTag(g.r, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(g.m, Integer.valueOf(i3));
                if (i3 > 1) {
                    z = true;
                }
                q0.l0(textView, this.i);
                textView.setTextColor(this.r);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.p[i2]));
                }
            }
        }
        this.d.q(z);
    }

    private void w() {
        RectF rectFE = this.d.e();
        TextView textViewY = y(rectFE);
        for (int i = 0; i < this.h.size(); i++) {
            TextView textView = this.h.get(i);
            if (textView != null) {
                textView.setSelected(textView == textViewY);
                textView.getPaint().setShader(x(rectFE, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient x(RectF rectF, TextView textView) {
        textView.getHitRect(this.e);
        this.f.set(this.e);
        textView.getLineBounds(0, this.g);
        RectF rectF2 = this.f;
        Rect rect = this.g;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f)) {
            return new RadialGradient(rectF.centerX() - this.f.left, rectF.centerY() - this.f.top, rectF.width() * 0.5f, this.j, this.k, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView y(RectF rectF) {
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.h.size(); i++) {
            TextView textView2 = this.h.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.e);
                this.f.set(this.e);
                this.f.union(rectF);
                float fWidth = this.f.width() * this.f.height();
                if (fWidth < f) {
                    textView = textView2;
                    f = fWidth;
                }
            }
        }
        return textView;
    }

    private static float z(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    public void A(String[] strArr, int i) {
        this.p = strArr;
        B(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void c(float f, boolean z) {
        if (Math.abs(this.q - f) > 0.001f) {
            this.q = f;
            w();
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void m(int i) {
        if (i != k()) {
            super.m(i);
            this.d.m(k());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        j.g1(accessibilityNodeInfo).q0(j.g.a(1, this.p.length, false, 1));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iZ = (int) (this.o / z(this.m / displayMetrics.heightPixels, this.n / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iZ, 1073741824);
        setMeasuredDimension(iZ, iZ);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    protected void q() {
        super.q();
        for (int i = 0; i < this.h.size(); i++) {
            this.h.get(i).setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new Rect();
        this.f = new RectF();
        this.g = new Rect();
        this.h = new SparseArray<>();
        this.k = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.H1, i, l.J);
        Resources resources = getResources();
        ColorStateList colorStateListA = ma0.c.a(context, typedArrayObtainStyledAttributes, m.J1);
        this.r = colorStateListA;
        LayoutInflater.from(context).inflate(i.j, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(g.l);
        this.d = clockHandView;
        this.l = resources.getDimensionPixelSize(e.E);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.j = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = j.a.a(context, z90.d.k).getDefaultColor();
        ColorStateList colorStateListA2 = ma0.c.a(context, typedArrayObtainStyledAttributes, m.I1);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(false);
        typedArrayObtainStyledAttributes.recycle();
        this.i = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        A(strArr, 0);
        this.m = resources.getDimensionPixelSize(e.S);
        this.n = resources.getDimensionPixelSize(e.T);
        this.o = resources.getDimensionPixelSize(e.G);
    }
}
