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
import androidx.core.view.r0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import i90.e;
import i90.g;
import i90.i;
import i90.l;
import i90.m;
import java.util.Arrays;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
            ClockFaceView.this.g(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.d.i()) - ClockFaceView.this.l);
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
                jVar.c1((View) ClockFaceView.this.h.get(iIntValue - 1));
            }
            jVar.t0(j.h.a(0, 1, iIntValue, 1, false, view.isSelected()));
            jVar.r0(true);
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
        this(context, attributeSet, i90.c.C);
    }

    private void p() {
        RectF rectFE = this.d.e();
        TextView textViewR = r(rectFE);
        for (int i = 0; i < this.h.size(); i++) {
            TextView textView = this.h.get(i);
            if (textView != null) {
                textView.setSelected(textView == textViewR);
                textView.getPaint().setShader(q(rectFE, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient q(RectF rectF, TextView textView) {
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

    private TextView r(RectF rectF) {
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

    private static float s(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(int i) {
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
                r0.n0(textView, this.i);
                textView.setTextColor(this.r);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.p[i2]));
                }
            }
        }
        this.d.q(z);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void b(float f, boolean z) {
        if (Math.abs(this.q - f) > 0.001f) {
            this.q = f;
            p();
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void g(int i) {
        if (i != f()) {
            super.g(i);
            this.d.m(f());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    protected void i() {
        super.i();
        for (int i = 0; i < this.h.size(); i++) {
            this.h.get(i).setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super/*android.view.View*/.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        j.j1(accessibilityNodeInfo).s0(j.g.e(1, this.p.length, false, 1));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iS = (int) (this.o / s(this.m / displayMetrics.heightPixels, this.n / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iS, 1073741824);
        setMeasuredDimension(iS, iS);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public void t(String[] strArr, int i) {
        this.p = strArr;
        u(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new Rect();
        this.f = new RectF();
        this.g = new Rect();
        this.h = new SparseArray<>();
        this.k = new float[]{BitmapDescriptorFactory.HUE_RED, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.H1, i, l.K);
        Resources resources = getResources();
        ColorStateList colorStateListA = v90.c.a(context, typedArrayObtainStyledAttributes, m.J1);
        this.r = colorStateListA;
        LayoutInflater.from(context).inflate(i.j, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(g.l);
        this.d = clockHandView;
        this.l = resources.getDimensionPixelSize(e.E);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.j = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = j.a.a(context, i90.d.k).getDefaultColor();
        ColorStateList colorStateListA2 = v90.c.a(context, typedArrayObtainStyledAttributes, m.I1);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(false);
        typedArrayObtainStyledAttributes.recycle();
        this.i = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
        t(strArr, 0);
        this.m = resources.getDimensionPixelSize(e.S);
        this.n = resources.getDimensionPixelSize(e.T);
        this.o = resources.getDimensionPixelSize(e.G);
    }
}
