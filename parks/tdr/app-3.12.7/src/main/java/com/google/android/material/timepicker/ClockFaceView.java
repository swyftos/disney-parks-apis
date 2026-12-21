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
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.Arrays;
import p159m0.C4506a;
import p159m0.Q;
import p172n0.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class ClockFaceView extends com.google.android.material.timepicker.b implements ClockHandView.c {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ClockHandView f31634B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Rect f31635C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final RectF f31636D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final SparseArray<TextView> f31637E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C4506a f31638F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final int[] f31639G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final float[] f31640H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final int f31641I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final int f31642J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final int f31643V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final int f31644W;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String[] f31645i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f31646j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final ColorStateList f31647k0;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.J(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f31634B.g()) - ClockFaceView.this.f31641I);
            return true;
        }
    }

    class b extends C4506a {
        b() {
        }

        @Override // p159m0.C4506a
        public void g(View view, h hVar) {
            super.g(view, hVar);
            int iIntValue = ((Integer) view.getTag(R$id.material_value_index)).intValue();
            if (iIntValue > 0) {
                hVar.C0((View) ClockFaceView.this.f31637E.get(iIntValue - 1));
            }
            hVar.g0(h.f.a(0, 1, iIntValue, 1, false, view.isSelected()));
            hVar.e0(true);
            hVar.b(h.a.f48703i);
        }

        @Override // p159m0.C4506a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            float x10 = view.getX() + (view.getWidth() / 2.0f);
            float y10 = view.getY() + (view.getHeight() / 2.0f);
            ClockFaceView.this.f31634B.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, x10, y10, 0));
            ClockFaceView.this.f31634B.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, x10, y10, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }

    private void Q() {
        RectF rectFD = this.f31634B.d();
        for (int i10 = 0; i10 < this.f31637E.size(); i10++) {
            TextView textView = this.f31637E.get(i10);
            if (textView != null) {
                textView.getDrawingRect(this.f31635C);
                offsetDescendantRectToMyCoords(textView, this.f31635C);
                textView.setSelected(rectFD.contains(this.f31635C.centerX(), this.f31635C.centerY()));
                textView.getPaint().setShader(R(rectFD, this.f31635C, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient R(RectF rectF, Rect rect, TextView textView) {
        this.f31636D.set(rect);
        this.f31636D.offset(textView.getPaddingLeft(), textView.getPaddingTop());
        if (RectF.intersects(rectF, this.f31636D)) {
            return new RadialGradient(rectF.centerX() - this.f31636D.left, rectF.centerY() - this.f31636D.top, rectF.width() * 0.5f, this.f31639G, this.f31640H, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private static float S(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void V(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f31637E.size();
        for (int i11 = 0; i11 < Math.max(this.f31645i0.length, size); i11++) {
            TextView textView = this.f31637E.get(i11);
            if (i11 >= this.f31645i0.length) {
                removeView(textView);
                this.f31637E.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R$layout.material_clockface_textview, (ViewGroup) this, false);
                    this.f31637E.put(i11, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f31645i0[i11]);
                textView.setTag(R$id.material_value_index, Integer.valueOf(i11));
                Q.k0(textView, this.f31638F);
                textView.setTextColor(this.f31647k0);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f31645i0[i11]));
                }
            }
        }
    }

    @Override // com.google.android.material.timepicker.b
    public void J(int i10) {
        if (i10 != I()) {
            super.J(i10);
            this.f31634B.j(I());
        }
    }

    public void T(String[] strArr, int i10) {
        this.f31645i0 = strArr;
        V(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void b(float f10, boolean z10) {
        if (Math.abs(this.f31646j0 - f10) > 0.001f) {
            this.f31646j0 = f10;
            Q();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        h.F0(accessibilityNodeInfo).f0(h.e.a(1, this.f31645i0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        Q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iS = (int) (this.f31644W / S(this.f31642J / displayMetrics.heightPixels, this.f31643V / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iS, 1073741824);
        setMeasuredDimension(iS, iS);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f31635C = new Rect();
        this.f31636D = new RectF();
        this.f31637E = new SparseArray<>();
        this.f31640H = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockFaceView, i10, R$style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListA = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockNumberTextColor);
        this.f31647k0 = colorStateListA;
        LayoutInflater.from(context).inflate(R$layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R$id.material_clock_hand);
        this.f31634B = clockHandView;
        this.f31641I = resources.getDimensionPixelSize(R$dimen.material_clock_hand_padding);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f31639G = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = p053e.a.a(context, R$color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListA2 = p151l5.c.a(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f31638F = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        T(strArr, 0);
        this.f31642J = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_height);
        this.f31643V = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_width);
        this.f31644W = resources.getDimensionPixelSize(R$dimen.material_clock_size);
    }
}
