package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.core.view.r0;
import bb0.h;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.o;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.a;
import com.google.android.material.slider.b;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import gb0.i;
import gb0.n;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import qa0.k;
import qa0.l;
import qa0.m;
import y4.j;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends com.google.android.material.slider.a<S>, T extends com.google.android.material.slider.b<S>> extends View {
    private static final String i1 = "BaseSlider";
    static final int j1 = l.Widget_MaterialComponents_Slider;
    private static final int k1 = qa0.c.motionDurationMedium4;
    private static final int l1 = qa0.c.motionDurationShort3;
    private static final int m1 = qa0.c.motionEasingEmphasizedInterpolator;
    private static final int n1 = qa0.c.motionEasingEmphasizedAccelerateInterpolator;
    private int A;
    private int A0;
    private int B;
    private float B0;
    private int C;
    private float[] C0;
    private int D;
    private int D0;
    private int E;
    private int E0;
    private int F;
    private int F0;
    private int G;
    private int G0;
    private int H;
    private boolean H0;
    private int I;
    private boolean I0;
    private int J;
    private boolean J0;
    private int K;
    private ColorStateList K0;
    private int L;
    private ColorStateList L0;
    private int M;
    private ColorStateList M0;
    private int N;
    private ColorStateList N0;
    private boolean O;
    private ColorStateList O0;
    private final Path P0;
    private Drawable Q;
    private final RectF Q0;
    private boolean R;
    private final RectF R0;
    private Drawable S;
    private final RectF S0;
    private boolean T;
    private final RectF T0;
    private final Rect U0;
    private ColorStateList V;
    private final RectF V0;
    private Drawable W;
    private final Rect W0;
    private final Matrix X0;
    private final i Y0;
    private Drawable Z0;
    private final Paint a;
    private List<Drawable> a1;
    private final Paint b;
    private float b1;
    private final Paint c;
    private int c1;
    private final Paint d;
    private final int d1;
    private final Paint e;
    private final ViewTreeObserver.OnScrollChangedListener e1;
    private final Paint f;
    private final ViewTreeObserver.OnGlobalLayoutListener f1;
    private final Paint g;
    private final Runnable g1;
    private final c h;
    private boolean h0;
    private boolean h1;
    private final AccessibilityManager i;
    private BaseSlider<S, L, T>.b j;
    private int k;
    private final List<jb0.a> l;
    private final List<L> m;
    private Drawable m0;
    private final List<T> n;
    private boolean n0;
    private boolean o;
    private ColorStateList o0;
    private ValueAnimator p;
    private int p0;
    private ValueAnimator q;
    private int q0;
    private final int r;
    private int r0;
    private int s;
    private float s0;
    private int t;
    private float t0;
    private int u;
    private MotionEvent u0;
    private int v;
    private boolean v0;
    private int w;
    private float w0;
    private int x;
    private float x0;
    private int y;
    private ArrayList<Float> y0;
    private int z;
    private int z0;

    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();
        float a;
        float b;
        ArrayList<Float> c;
        float d;
        boolean e;

        class a implements Parcelable.Creator<SliderState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeList(this.c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.e});
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private SliderState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.d = parcel.readFloat();
            this.e = parcel.createBooleanArray()[0];
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewOverlay contentViewOverlay = BaseSlider.this.getContentViewOverlay();
            if (contentViewOverlay == null) {
                return;
            }
            Iterator it = BaseSlider.this.l.iterator();
            while (it.hasNext()) {
                contentViewOverlay.remove((jb0.a) it.next());
            }
        }
    }

    @Instrumented
    public static class c extends androidx.customview.widget.a {
        private final BaseSlider<?, ?, ?> a;
        final Rect b;

        c(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.b = new Rect();
            this.a = baseSlider;
        }

        private String a(int i) {
            if (i == this.a.getValues().size() - 1) {
                return this.a.getContext().getString(k.material_slider_range_end);
            }
            return i == 0 ? this.a.getContext().getString(k.material_slider_range_start) : "";
        }

        protected int getVirtualViewAt(float f, float f2) {
            for (int i = 0; i < this.a.getValues().size(); i++) {
                this.a.M0(i, this.b);
                if (this.b.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        protected void getVisibleVirtualViews(List<Integer> list) {
            for (int i = 0; i < this.a.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        protected boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (!this.a.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.a.K0(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.a.N0();
                        this.a.postInvalidate();
                        invalidateVirtualView(i);
                        return true;
                    }
                }
                return false;
            }
            float fV = this.a.v(20);
            if (i2 == 8192) {
                fV = -fV;
            }
            if (this.a.k0()) {
                fV = -fV;
            }
            if (!this.a.K0(i, r4.a.b(this.a.getValues().get(i).floatValue() + fV, this.a.getValueFrom(), this.a.getValueTo()))) {
                return false;
            }
            this.a.setActiveThumbIndex(i);
            this.a.E0();
            this.a.N0();
            this.a.postInvalidate();
            invalidateVirtualView(i);
            return true;
        }

        protected void onPopulateNodeForVirtualView(int i, j jVar) {
            jVar.b(j.a.L);
            List<Float> values = this.a.getValues();
            Float f = values.get(i);
            float fFloatValue = f.floatValue();
            float valueFrom = this.a.getValueFrom();
            float valueTo = this.a.getValueTo();
            if (this.a.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    jVar.a(8192);
                }
                if (fFloatValue < valueTo) {
                    jVar.a(4096);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                valueFrom = numberInstance.parse(numberInstance.format(valueFrom)).floatValue();
                valueTo = numberInstance.parse(numberInstance.format(valueTo)).floatValue();
                fFloatValue = numberInstance.parse(numberInstance.format(fFloatValue)).floatValue();
            } catch (ParseException unused) {
                LogInstrumentation.w(BaseSlider.i1, String.format("Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.", f, Float.valueOf(valueFrom), Float.valueOf(valueTo)));
            }
            jVar.R0(j.i.a(1, valueFrom, valueTo, fFloatValue));
            jVar.q0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.a.getContentDescription() != null) {
                sb.append(this.a.getContentDescription());
                sb.append(VirtualQueueConstants.COMMA);
            }
            String strR = this.a.R(fFloatValue);
            String string = this.a.getContext().getString(k.material_slider_value);
            if (values.size() > 1) {
                string = a(i);
            }
            CharSequence charSequenceH = r0.H(this.a);
            if (TextUtils.isEmpty(charSequenceH)) {
                sb.append(String.format(Locale.getDefault(), "%s, %s", string, strR));
            } else {
                jVar.Z0(charSequenceH);
            }
            jVar.u0(sb.toString());
            this.a.M0(i, this.b);
            jVar.m0(this.b);
        }
    }

    private enum d {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.sliderStyle);
    }

    private void A() {
        if (this.l.size() > this.y0.size()) {
            List<jb0.a> listSubList = this.l.subList(this.y0.size(), this.l.size());
            for (jb0.a aVar : listSubList) {
                if (isAttachedToWindow()) {
                    B(aVar);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.l.size() >= this.y0.size()) {
                break;
            }
            jb0.a aVarG0 = jb0.a.G0(getContext(), null, 0, this.k);
            this.l.add(aVarG0);
            if (isAttachedToWindow()) {
                o(aVarG0);
            }
        }
        int i = this.l.size() != 1 ? 1 : 0;
        Iterator<jb0.a> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().v0(i);
        }
    }

    private void B(jb0.a aVar) {
        ViewGroup viewGroupF = o.f(this);
        if (viewGroupF == null) {
            return;
        }
        viewGroupF.getOverlay().remove(aVar);
        aVar.I0(viewGroupF);
    }

    private void B0(jb0.a aVar, float f) {
        s(aVar, f);
        if (n0()) {
            RectF rectF = new RectF(this.U0);
            this.X0.mapRect(rectF);
            rectF.round(this.U0);
        }
        com.google.android.material.internal.c.c(o.f(this), this, this.U0);
        aVar.setBounds(this.U0);
    }

    private float C(float f) {
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f2 = (f - this.E) / this.G0;
        float f3 = this.w0;
        return (f2 * (f3 - this.x0)) + f3;
    }

    private void C0(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayI = com.google.android.material.internal.l.i(context, attributeSet, m.Slider, i, j1, new int[0]);
        setOrientation(typedArrayI.getInt(m.Slider_android_orientation, 0));
        this.k = typedArrayI.getResourceId(m.Slider_labelStyle, l.Widget_MaterialComponents_Tooltip);
        this.w0 = typedArrayI.getFloat(m.Slider_android_valueFrom, BitmapDescriptorFactory.HUE_RED);
        this.x0 = typedArrayI.getFloat(m.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.w0));
        setCentered(typedArrayI.getBoolean(m.Slider_centered, false));
        this.B0 = typedArrayI.getFloat(m.Slider_android_stepSize, BitmapDescriptorFactory.HUE_RED);
        this.y = (int) Math.ceil(typedArrayI.getDimension(m.Slider_minTouchTargetSize, db0.b.e(context)));
        boolean zHasValue = typedArrayI.hasValue(m.Slider_trackColor);
        int i2 = zHasValue ? m.Slider_trackColor : m.Slider_trackColorInactive;
        int i3 = zHasValue ? m.Slider_trackColor : m.Slider_trackColorActive;
        ColorStateList colorStateListA = db0.c.a(context, typedArrayI, i2);
        if (colorStateListA == null) {
            colorStateListA = j.a.a(context, qa0.d.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateListA);
        ColorStateList colorStateListA2 = db0.c.a(context, typedArrayI, i3);
        if (colorStateListA2 == null) {
            colorStateListA2 = j.a.a(context, qa0.d.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateListA2);
        this.Y0.i0(db0.c.a(context, typedArrayI, m.Slider_thumbColor));
        if (typedArrayI.hasValue(m.Slider_thumbStrokeColor)) {
            setThumbStrokeColor(db0.c.a(context, typedArrayI, m.Slider_thumbStrokeColor));
        }
        setThumbStrokeWidth(typedArrayI.getDimension(m.Slider_thumbStrokeWidth, BitmapDescriptorFactory.HUE_RED));
        ColorStateList colorStateListA3 = db0.c.a(context, typedArrayI, m.Slider_haloColor);
        if (colorStateListA3 == null) {
            colorStateListA3 = j.a.a(context, qa0.d.material_slider_halo_color);
        }
        setHaloTintList(colorStateListA3);
        this.D0 = typedArrayI.hasValue(m.Slider_tickVisibilityMode) ? typedArrayI.getInt(m.Slider_tickVisibilityMode, -1) : y(typedArrayI.getBoolean(m.Slider_tickVisible, true));
        boolean zHasValue2 = typedArrayI.hasValue(m.Slider_tickColor);
        int i4 = zHasValue2 ? m.Slider_tickColor : m.Slider_tickColorInactive;
        int i5 = zHasValue2 ? m.Slider_tickColor : m.Slider_tickColorActive;
        ColorStateList colorStateListA4 = db0.c.a(context, typedArrayI, i4);
        if (colorStateListA4 == null) {
            colorStateListA4 = j.a.a(context, qa0.d.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateListA4);
        ColorStateList colorStateListA5 = db0.c.a(context, typedArrayI, i5);
        if (colorStateListA5 == null) {
            colorStateListA5 = j.a.a(context, qa0.d.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateListA5);
        setThumbTrackGapSize(typedArrayI.getDimensionPixelSize(m.Slider_thumbTrackGapSize, 0));
        setTrackStopIndicatorSize(typedArrayI.getDimensionPixelSize(m.Slider_trackStopIndicatorSize, 0));
        setTrackCornerSize(typedArrayI.getDimensionPixelSize(m.Slider_trackCornerSize, -1));
        setTrackInsideCornerSize(typedArrayI.getDimensionPixelSize(m.Slider_trackInsideCornerSize, 0));
        setTrackIconActiveStart(db0.c.d(context, typedArrayI, m.Slider_trackIconActiveStart));
        setTrackIconActiveEnd(db0.c.d(context, typedArrayI, m.Slider_trackIconActiveEnd));
        setTrackIconActiveColor(db0.c.a(context, typedArrayI, m.Slider_trackIconActiveColor));
        setTrackIconInactiveStart(db0.c.d(context, typedArrayI, m.Slider_trackIconInactiveStart));
        setTrackIconInactiveEnd(db0.c.d(context, typedArrayI, m.Slider_trackIconInactiveEnd));
        setTrackIconInactiveColor(db0.c.a(context, typedArrayI, m.Slider_trackIconInactiveColor));
        setTrackIconSize(typedArrayI.getDimensionPixelSize(m.Slider_trackIconSize, 0));
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.Slider_thumbRadius, 0) * 2;
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.Slider_thumbWidth, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.Slider_thumbHeight, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayI.getDimensionPixelSize(m.Slider_haloRadius, 0));
        setThumbElevation(typedArrayI.getDimension(m.Slider_thumbElevation, BitmapDescriptorFactory.HUE_RED));
        setTrackHeight(typedArrayI.getDimensionPixelSize(m.Slider_trackHeight, 0));
        setTickActiveRadius(typedArrayI.getDimensionPixelSize(m.Slider_tickRadiusActive, this.L / 2));
        setTickInactiveRadius(typedArrayI.getDimensionPixelSize(m.Slider_tickRadiusInactive, this.L / 2));
        setLabelBehavior(typedArrayI.getInt(m.Slider_labelBehavior, 0));
        if (!typedArrayI.getBoolean(m.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayI.recycle();
    }

    private void D(int i) {
        Iterator<L> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.y0.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.i;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        D0(i);
    }

    private void D0(int i) {
        BaseSlider<S, L, T>.b bVar = this.j;
        if (bVar == null) {
            this.j = new b(this, null);
        } else {
            removeCallbacks(bVar);
        }
        this.j.a(i);
        postDelayed(this.j, 200L);
    }

    private void E() {
        for (L l : this.m) {
            Iterator<Float> it = this.y0.iterator();
            while (it.hasNext()) {
                l.a(this, it.next().floatValue(), false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    private void F(Canvas canvas, int i, int i2) {
        int i3;
        float f;
        float f2;
        BaseSlider<S, L, T> baseSlider = this;
        float[] activeRange = baseSlider.getActiveRange();
        int i4 = baseSlider.E;
        float f3 = i;
        float fG1 = i4 + (activeRange[1] * f3);
        float fG2 = i4 + (activeRange[0] * f3);
        if (fG2 >= fG1) {
            baseSlider.Q0.setEmpty();
            return;
        }
        d dVar = d.NONE;
        if (baseSlider.y0.size() == 1 && !baseSlider.b0()) {
            dVar = (baseSlider.k0() || baseSlider.n0()) ? d.RIGHT : d.LEFT;
        }
        d dVar2 = dVar;
        int i5 = 0;
        while (i5 < baseSlider.y0.size()) {
            if (baseSlider.y0.size() > 1) {
                if (i5 > 0) {
                    fG2 = baseSlider.g1(baseSlider.y0.get(i5 - 1).floatValue());
                }
                fG1 = baseSlider.g1(baseSlider.y0.get(i5).floatValue());
                if (baseSlider.k0() || baseSlider.n0()) {
                    fG1 = fG2;
                    fG2 = fG1;
                }
            }
            int trackCornerSize = baseSlider.getTrackCornerSize();
            int iOrdinal = dVar2.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    fG2 += baseSlider.I;
                    fG1 += trackCornerSize;
                } else if (iOrdinal == 3) {
                    if (!baseSlider.b0()) {
                        i3 = baseSlider.I;
                        fG2 += i3;
                    } else if (activeRange[1] == 0.5f) {
                        fG2 += baseSlider.I;
                    } else if (activeRange[0] == 0.5f) {
                        i3 = baseSlider.I;
                    }
                }
                f = fG2;
                f2 = fG1;
                if (f >= f2) {
                    baseSlider.Q0.setEmpty();
                } else {
                    RectF rectF = baseSlider.Q0;
                    float f4 = i2;
                    int i6 = baseSlider.D;
                    rectF.set(f, f4 - (i6 / 2.0f), f2, f4 + (i6 / 2.0f));
                    baseSlider.U0(canvas, baseSlider.b, baseSlider.Q0, trackCornerSize, dVar2);
                }
                i5++;
                baseSlider = this;
                fG2 = f;
                fG1 = f2;
            } else {
                fG2 -= trackCornerSize;
                i3 = baseSlider.I;
            }
            fG1 -= i3;
            f = fG2;
            f2 = fG1;
            if (f >= f2) {
                baseSlider.Q0.setEmpty();
            } else {
                RectF rectF2 = baseSlider.Q0;
                float f5 = i2;
                int i7 = baseSlider.D;
                rectF2.set(f, f5 - (i7 / 2.0f), f2, f5 + (i7 / 2.0f));
                baseSlider.U0(canvas, baseSlider.b, baseSlider.Q0, trackCornerSize, dVar2);
            }
            i5++;
            baseSlider = this;
            fG2 = f;
            fG1 = f2;
        }
    }

    private void F0(jb0.a aVar, float f) {
        aVar.P0(R(f));
        B0(aVar, f);
        ViewOverlay contentViewOverlay = getContentViewOverlay();
        if (contentViewOverlay == null) {
            return;
        }
        contentViewOverlay.add(aVar);
    }

    private void G(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF, d dVar) {
        if (f2 - f > getTrackCornerSize() - this.I) {
            rectF.set(f, f3, f2, f4);
        } else {
            rectF.setEmpty();
        }
        U0(canvas, this.a, rectF, getTrackCornerSize(), dVar);
    }

    private boolean G0() {
        return this.C == 3;
    }

    private void H(Canvas canvas, int i, int i2) {
        float[] activeRange = getActiveRange();
        float f = i2;
        int i3 = this.D;
        float f2 = f - (i3 / 2.0f);
        float f3 = f + (i3 / 2.0f);
        float f4 = i;
        G(this.E - getTrackCornerSize(), (this.E + (activeRange[0] * f4)) - this.I, f2, f3, canvas, this.R0, d.LEFT);
        int i4 = this.E;
        G(i4 + (activeRange[1] * f4) + this.I, i4 + i + getTrackCornerSize(), f2, f3, canvas, this.S0, d.RIGHT);
    }

    private boolean H0() {
        return this.H0 || !(getBackground() instanceof RippleDrawable);
    }

    private void I(Canvas canvas, float f, float f2) {
        Iterator<Float> it = this.y0.iterator();
        while (it.hasNext()) {
            float fG1 = g1(it.next().floatValue());
            float f3 = this.I + (this.F / 2.0f);
            if (f >= fG1 - f3 && f <= fG1 + f3) {
                return;
            }
        }
        if (n0()) {
            canvas.drawPoint(f2, f, this.g);
        } else {
            canvas.drawPoint(f, f2, this.g);
        }
    }

    private boolean I0(float f) {
        return K0(this.z0, f);
    }

    private void J(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        if (n0()) {
            canvas.concat(this.X0);
        }
        canvas.translate((this.E + ((int) (w0(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private double J0(float f) {
        float f2 = this.B0;
        if (f2 <= BitmapDescriptorFactory.HUE_RED) {
            return f;
        }
        int i = (int) ((this.x0 - this.w0) / f2);
        return ((double) Math.round(f * i)) / ((double) i);
    }

    private void K(Canvas canvas, int i, int i2) {
        BaseSlider<S, L, T> baseSlider;
        Canvas canvas2;
        int i3;
        int i4;
        int i5 = 0;
        while (i5 < this.y0.size()) {
            float fFloatValue = this.y0.get(i5).floatValue();
            Drawable drawable = this.Z0;
            if (drawable != null) {
                baseSlider = this;
                canvas2 = canvas;
                i3 = i;
                i4 = i2;
                baseSlider.J(canvas2, i3, i4, fFloatValue, drawable);
            } else {
                baseSlider = this;
                canvas2 = canvas;
                i3 = i;
                i4 = i2;
                if (i5 < baseSlider.a1.size()) {
                    baseSlider.J(canvas2, i3, i4, fFloatValue, baseSlider.a1.get(i5));
                } else {
                    if (!baseSlider.isEnabled()) {
                        canvas2.drawCircle(baseSlider.E + (baseSlider.w0(fFloatValue) * i3), i4, baseSlider.getThumbRadius(), baseSlider.c);
                    }
                    baseSlider.J(canvas2, i3, i4, fFloatValue, baseSlider.Y0);
                }
            }
            i5++;
            this = baseSlider;
            canvas = canvas2;
            i = i3;
            i2 = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K0(int i, float f) {
        this.A0 = i;
        if (Math.abs(f - this.y0.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.y0.set(i, Float.valueOf(T(i, f)));
        D(i);
        return true;
    }

    private void L(int i, int i2, Canvas canvas, Paint paint) {
        while (i < i2) {
            float f = n0() ? this.C0[i + 1] : this.C0[i];
            if (!h0(f) && (!b0() || !g0(f))) {
                float[] fArr = this.C0;
                canvas.drawPoint(fArr[i], fArr[i + 1], paint);
            }
            i += 2;
        }
    }

    private boolean L0() {
        return I0(getValueOfTouchPosition());
    }

    private void M(Canvas canvas, RectF rectF, Drawable drawable) {
        if (n0()) {
            this.X0.mapRect(rectF);
        }
        rectF.round(this.W0);
        drawable.setBounds(this.W0);
        drawable.draw(canvas);
    }

    private void N(Canvas canvas, RectF rectF, RectF rectF2) {
        if (Y()) {
            if (this.y0.size() > 1) {
                LogInstrumentation.w(i1, "Track icons can only be used when only 1 thumb is present.");
            }
            p(canvas, rectF, this.Q, true);
            p(canvas, rectF2, this.W, true);
            p(canvas, rectF, this.S, false);
            p(canvas, rectF2, this.m0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0() {
        if (H0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            float fW0 = (w0(this.y0.get(this.A0).floatValue()) * this.G0) + this.E;
            int iW = w();
            int i = this.H;
            float[] fArr = {fW0 - i, iW - i, fW0 + i, iW + i};
            if (n0()) {
                this.X0.mapPoints(fArr);
            }
            background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
    }

    private void O() {
        if (!this.o) {
            this.o = true;
            ValueAnimator valueAnimatorZ = z(true);
            this.p = valueAnimatorZ;
            this.q = null;
            valueAnimatorZ.start();
        }
        Iterator<jb0.a> it = this.l.iterator();
        for (int i = 0; i < this.y0.size() && it.hasNext(); i++) {
            if (i != this.A0) {
                F0(it.next(), this.y0.get(i).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.l.size()), Integer.valueOf(this.y0.size())));
        }
        F0(it.next(), this.y0.get(this.A0).floatValue());
    }

    private void O0() {
        float f;
        boolean zN0 = n0();
        boolean zK0 = k0();
        float f2 = 0.5f;
        if (zN0 && zK0) {
            f = 0.5f;
            f2 = -0.2f;
        } else {
            f = 1.2f;
            if (zN0) {
                f2 = 1.2f;
                f = 0.5f;
            }
        }
        Iterator<jb0.a> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().M0(f2, f);
        }
    }

    private void P() {
        if (this.o) {
            this.o = false;
            ValueAnimator valueAnimatorZ = z(false);
            this.q = valueAnimatorZ;
            this.p = null;
            valueAnimatorZ.addListener(new a());
            this.q.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0() {
        O0();
        int i = this.C;
        if (i == 0 || i == 1) {
            if (this.z0 == -1 || !isEnabled()) {
                P();
                return;
            } else {
                O();
                return;
            }
        }
        if (i == 2) {
            P();
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.C);
        }
        if (isEnabled() && l0()) {
            O();
        } else {
            P();
        }
    }

    private void Q(int i) {
        if (i == 1) {
            u0(Integer.MAX_VALUE);
            return;
        }
        if (i == 2) {
            u0(Integer.MIN_VALUE);
        } else if (i == 17) {
            v0(Integer.MAX_VALUE);
        } else {
            if (i != 66) {
                return;
            }
            v0(Integer.MIN_VALUE);
        }
    }

    private void Q0() {
        float fW = w();
        this.X0.reset();
        this.X0.setRotate(90.0f, fW, fW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String R(float f) {
        if (X()) {
            throw null;
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    private void R0() {
        if (W()) {
            int i = this.F;
            this.J = i;
            this.K = this.I;
            int iRound = Math.round(i * 0.5f);
            int i2 = this.F - iRound;
            setThumbWidth(iRound);
            setThumbTrackGapSize(this.I - (i2 / 2));
        }
    }

    private static float S(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    private void S0() {
        b1();
        int iMin = 0;
        if (this.B0 <= BitmapDescriptorFactory.HUE_RED) {
            T0(0);
            return;
        }
        int i = this.D0;
        if (i == 0) {
            iMin = Math.min(getDesiredTickCount(), getMaxTickCount());
        } else if (i == 1) {
            int desiredTickCount = getDesiredTickCount();
            if (desiredTickCount <= getMaxTickCount()) {
                iMin = desiredTickCount;
            }
        } else if (i != 2) {
            throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.D0);
        }
        T0(iMin);
    }

    private float T(int i, float f) {
        float minSeparation = getMinSeparation();
        if (this.c1 == 0) {
            minSeparation = C(minSeparation);
        }
        if (k0() || n0()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return r4.a.b(f, i3 < 0 ? this.w0 : this.y0.get(i3).floatValue() + minSeparation, i2 >= this.y0.size() ? this.x0 : this.y0.get(i2).floatValue() - minSeparation);
    }

    private void T0(int i) {
        if (i == 0) {
            this.C0 = null;
            return;
        }
        float[] fArr = this.C0;
        if (fArr == null || fArr.length != i * 2) {
            this.C0 = new float[i * 2];
        }
        float f = this.G0 / (i - 1);
        float fW = w();
        for (int i2 = 0; i2 < i * 2; i2 += 2) {
            float[] fArr2 = this.C0;
            fArr2[i2] = this.E + ((i2 / 2.0f) * f);
            fArr2[i2 + 1] = fW;
        }
        if (n0()) {
            this.X0.mapPoints(this.C0);
        }
    }

    private int U(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    private void U0(Canvas canvas, Paint paint, RectF rectF, float f, d dVar) {
        int i;
        RectF rectF2;
        float fMax;
        int iOrdinal;
        if (rectF.isEmpty()) {
            return;
        }
        float fT = t(f);
        float fQ = q(f);
        int iOrdinal2 = dVar.ordinal();
        if (iOrdinal2 != 1) {
            if (iOrdinal2 == 2) {
                fT = this.N;
            } else if (iOrdinal2 == 3) {
                i = this.N;
                fT = i;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            if (W()) {
                paint.setAntiAlias(true);
            }
            rectF2 = new RectF(rectF);
            if (n0()) {
                this.X0.mapRect(rectF2);
            }
            this.P0.reset();
            if (rectF.width() >= fT + fQ) {
                this.P0.addRoundRect(rectF2, V(fT, fQ), Path.Direction.CW);
                canvas.drawPath(this.P0, paint);
                return;
            }
            float fMin = Math.min(fT, fQ);
            fMax = Math.max(fT, fQ);
            canvas.save();
            this.P0.addRoundRect(rectF2, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(this.P0);
            iOrdinal = dVar.ordinal();
            if (iOrdinal != 1) {
                RectF rectF3 = this.T0;
                float f2 = rectF.left;
                rectF3.set(f2, rectF.top, (2.0f * fMax) + f2, rectF.bottom);
            } else if (iOrdinal != 2) {
                this.T0.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                RectF rectF4 = this.T0;
                float f3 = rectF.right;
                rectF4.set(f3 - (2.0f * fMax), rectF.top, f3, rectF.bottom);
            }
            if (n0()) {
                this.X0.mapRect(this.T0);
            }
            canvas.drawRoundRect(this.T0, fMax, fMax, paint);
            canvas.restore();
        }
        i = this.N;
        fQ = i;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (W()) {
            paint.setAntiAlias(true);
        }
        rectF2 = new RectF(rectF);
        if (n0()) {
            this.X0.mapRect(rectF2);
        }
        this.P0.reset();
        if (rectF.width() >= fT + fQ) {
            this.P0.addRoundRect(rectF2, V(fT, fQ), Path.Direction.CW);
            canvas.drawPath(this.P0, paint);
            return;
        }
        float fMin2 = Math.min(fT, fQ);
        fMax = Math.max(fT, fQ);
        canvas.save();
        this.P0.addRoundRect(rectF2, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(this.P0);
        iOrdinal = dVar.ordinal();
        if (iOrdinal != 1) {
            RectF rectF5 = this.T0;
            float f4 = rectF.left;
            rectF5.set(f4, rectF.top, (2.0f * fMax) + f4, rectF.bottom);
        } else if (iOrdinal != 2) {
            this.T0.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF6 = this.T0;
            float f5 = rectF.right;
            rectF6.set(f5 - (2.0f * fMax), rectF.top, f5, rectF.bottom);
        }
        if (n0()) {
            this.X0.mapRect(this.T0);
        }
        canvas.drawRoundRect(this.T0, fMax, fMax, paint);
        canvas.restore();
    }

    private float[] V(float f, float f2) {
        return n0() ? new float[]{f, f, f, f, f2, f2, f2, f2} : new float[]{f, f, f2, f2, f2, f2, f, f};
    }

    private void V0() {
        Drawable drawable = this.S;
        if (drawable != null) {
            if (!this.T && this.V != null) {
                this.S = n4.a.r(drawable).mutate();
                this.T = true;
            }
            if (this.T) {
                this.S.setTintList(this.V);
            }
        }
    }

    private boolean W() {
        return this.I > 0;
    }

    private void W0() {
        Drawable drawable = this.Q;
        if (drawable != null) {
            if (!this.R && this.V != null) {
                this.Q = n4.a.r(drawable).mutate();
                this.R = true;
            }
            if (this.R) {
                this.Q.setTintList(this.V);
            }
        }
    }

    private void X0() {
        Drawable drawable = this.m0;
        if (drawable != null) {
            if (!this.n0 && this.o0 != null) {
                this.m0 = n4.a.r(drawable).mutate();
                this.n0 = true;
            }
            if (this.n0) {
                this.m0.setTintList(this.o0);
            }
        }
    }

    private boolean Y() {
        return (this.Q == null && this.S == null && this.W == null && this.m0 == null) ? false : true;
    }

    private void Y0() {
        Drawable drawable = this.W;
        if (drawable != null) {
            if (!this.h0 && this.o0 != null) {
                this.W = n4.a.r(drawable).mutate();
                this.h0 = true;
            }
            if (this.h0) {
                this.W.setTintList(this.o0);
            }
        }
    }

    private Drawable Z(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        n(drawableNewDrawable);
        return drawableNewDrawable;
    }

    private void Z0(int i) {
        this.G0 = Math.max(i - (this.E * 2), 0);
        S0();
    }

    public static /* synthetic */ void a(BaseSlider baseSlider) {
        baseSlider.setActiveThumbIndex(-1);
        baseSlider.invalidate();
    }

    private void a0() {
        this.a.setStrokeWidth(this.D);
        this.b.setStrokeWidth(this.D);
    }

    private void a1(boolean z) {
        boolean zT0 = t0();
        boolean zS0 = s0();
        if (n0()) {
            Q0();
        }
        if (zT0 || z) {
            requestLayout();
        } else if (zS0) {
            postInvalidate();
        }
    }

    public static /* synthetic */ void b(BaseSlider baseSlider, ValueAnimator valueAnimator) {
        baseSlider.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator<jb0.a> it = baseSlider.l.iterator();
        while (it.hasNext()) {
            it.next().O0(fFloatValue);
        }
        baseSlider.postInvalidateOnAnimation();
    }

    private void b1() {
        if (this.J0) {
            e1();
            d1();
            c1();
            h1();
            this.J0 = false;
        }
    }

    private boolean c0() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void c1() {
        float minSeparation = getMinSeparation();
        if (minSeparation < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f = this.B0;
        if (f <= BitmapDescriptorFactory.HUE_RED || minSeparation <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        if (this.c1 != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.B0)));
        }
        if (minSeparation < f || !f0(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.B0), Float.valueOf(this.B0)));
        }
    }

    private boolean d0() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void d1() {
        if (this.B0 > BitmapDescriptorFactory.HUE_RED && !f1(this.x0)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.B0), Float.valueOf(this.w0), Float.valueOf(this.x0)));
        }
    }

    private static boolean e0(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    private void e1() {
        if (this.w0 >= this.x0) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.w0), Float.valueOf(this.x0)));
        }
        for (Float f : this.y0) {
            if (f.floatValue() < this.w0 || f.floatValue() > this.x0) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f, Float.valueOf(this.w0), Float.valueOf(this.x0)));
            }
            if (this.B0 > BitmapDescriptorFactory.HUE_RED && !f1(f.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f, Float.valueOf(this.w0), Float.valueOf(this.B0), Float.valueOf(this.B0)));
            }
        }
    }

    private boolean f0(double d2) {
        double dDoubleValue = new BigDecimal(Double.toString(d2)).divide(new BigDecimal(Float.toString(this.B0)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    private boolean f1(float f) {
        return f0(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.w0)), MathContext.DECIMAL64).doubleValue());
    }

    private boolean g0(float f) {
        float f2 = this.I + (this.F / 2.0f);
        float f3 = (this.G0 + (this.E * 2)) / 2.0f;
        return f >= f3 - f2 && f <= f3 + f2;
    }

    private float g1(float f) {
        return (w0(f) * this.G0) + this.E;
    }

    private float[] getActiveRange() {
        float fFloatValue = this.y0.get(0).floatValue();
        ArrayList<Float> arrayList = this.y0;
        float fFloatValue2 = arrayList.get(arrayList.size() - 1).floatValue();
        if (this.y0.size() == 1) {
            fFloatValue = this.w0;
        }
        float fW0 = w0(fFloatValue);
        float fW1 = w0(fFloatValue2);
        if (b0()) {
            float fMin = Math.min(0.5f, fW1);
            fW1 = Math.max(0.5f, fW1);
            fW0 = fMin;
        }
        return (b0() || !(k0() || n0())) ? new float[]{fW0, fW1} : new float[]{fW1, fW0};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewOverlay getContentViewOverlay() {
        ViewGroup viewGroupF = o.f(this);
        if (viewGroupF == null) {
            return null;
        }
        return viewGroupF.getOverlay();
    }

    private int getDesiredTickCount() {
        return (int) (((this.x0 - this.w0) / this.B0) + 1.0f);
    }

    private int getMaxTickCount() {
        return (this.G0 / this.x) + 1;
    }

    private float getValueOfTouchPosition() {
        double dJ0 = J0(this.b1);
        if (k0() || n0()) {
            dJ0 = 1.0d - dJ0;
        }
        float f = this.x0;
        float f2 = this.w0;
        return (float) ((dJ0 * ((double) (f - f2))) + ((double) f2));
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.b1;
        if (k0() || n0()) {
            f = 1.0f - f;
        }
        float f2 = this.x0;
        float f3 = this.w0;
        return (f * (f2 - f3)) + f3;
    }

    private boolean h0(float f) {
        float f2 = this.I + (this.F / 2.0f);
        Iterator<Float> it = this.y0.iterator();
        if (it.hasNext()) {
            float fG1 = g1(it.next().floatValue());
            if (f >= fG1 - f2 && f <= fG1 + f2) {
                return true;
            }
        }
        return false;
    }

    private void h1() {
        float f = this.B0;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        if (((int) f) != f) {
            LogInstrumentation.w(i1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f)));
        }
        float f2 = this.w0;
        if (((int) f2) != f2) {
            LogInstrumentation.w(i1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f2)));
        }
        float f3 = this.x0;
        if (((int) f3) != f3) {
            LogInstrumentation.w(i1, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f3)));
        }
    }

    private boolean i0(MotionEvent motionEvent) {
        return !e0(motionEvent) && c0();
    }

    private boolean j0(MotionEvent motionEvent) {
        return !e0(motionEvent) && d0();
    }

    private boolean l0() {
        Rect rect = new Rect();
        o.f(this).getHitRect(rect);
        return getLocalVisibleRect(rect) && m0();
    }

    private boolean m0() {
        return this.h1;
    }

    private void n(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.F, this.G);
        } else {
            float fMax = Math.max(this.F, this.G) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    private void o(jb0.a aVar) {
        aVar.N0(o.f(this));
    }

    private void o0(Resources resources) {
        this.A = resources.getDimensionPixelSize(qa0.e.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(qa0.e.mtrl_slider_track_side_padding);
        this.s = dimensionPixelOffset;
        this.E = dimensionPixelOffset;
        this.t = resources.getDimensionPixelSize(qa0.e.mtrl_slider_thumb_radius);
        this.u = resources.getDimensionPixelSize(qa0.e.mtrl_slider_track_height);
        this.v = resources.getDimensionPixelSize(qa0.e.mtrl_slider_tick_radius);
        this.w = resources.getDimensionPixelSize(qa0.e.mtrl_slider_tick_radius);
        this.x = resources.getDimensionPixelSize(qa0.e.mtrl_slider_tick_min_spacing);
        this.r0 = resources.getDimensionPixelSize(qa0.e.mtrl_slider_label_padding);
        this.q0 = resources.getDimensionPixelOffset(qa0.e.m3_slider_track_icon_padding);
    }

    private void p(Canvas canvas, RectF rectF, Drawable drawable, boolean z) {
        if (drawable != null) {
            x(rectF, this.V0, this.p0, this.q0, z);
            if (this.V0.isEmpty()) {
                return;
            }
            M(canvas, this.V0, drawable);
        }
    }

    private void p0(Canvas canvas, int i, int i2) {
        if (H0()) {
            float[] fArr = {this.E + (w0(this.y0.get(this.A0).floatValue()) * i), i2};
            if (n0()) {
                this.X0.mapPoints(fArr);
            }
            canvas.drawCircle(fArr[0], fArr[1], this.H, this.d);
        }
    }

    private float q(float f) {
        if (!this.y0.isEmpty() && W()) {
            float fG1 = g1(this.y0.get((k0() || n0()) ? 0 : this.y0.size() - 1).floatValue()) - this.E;
            int i = this.G0;
            if (fG1 > i - f) {
                return Math.max(i - fG1, this.N);
            }
        }
        return f;
    }

    private void q0(Canvas canvas, int i) {
        if (this.L <= 0 || this.y0.isEmpty()) {
            return;
        }
        ArrayList<Float> arrayList = this.y0;
        float fFloatValue = arrayList.get(arrayList.size() - 1).floatValue();
        float f = this.x0;
        if (fFloatValue < f) {
            I(canvas, g1(f), i);
        }
        if (b0() || (this.y0.size() > 1 && this.y0.get(0).floatValue() > this.w0)) {
            I(canvas, g1(this.w0), i);
        }
    }

    private Float r(int i) {
        float fV = this.I0 ? v(20) : u();
        if (i == 69) {
            return Float.valueOf(-fV);
        }
        if (i == 70 || i == 81) {
            return Float.valueOf(fV);
        }
        switch (i) {
            case 19:
                if (n0()) {
                    return Float.valueOf(fV);
                }
                return null;
            case 20:
                if (n0()) {
                    return Float.valueOf(-fV);
                }
                return null;
            case 21:
                if (!k0()) {
                    fV = -fV;
                }
                return Float.valueOf(fV);
            case 22:
                if (k0()) {
                    fV = -fV;
                }
                return Float.valueOf(fV);
            default:
                return null;
        }
    }

    private void r0(Canvas canvas) {
        float[] fArr = this.C0;
        if (fArr == null || fArr.length == 0) {
            return;
        }
        float[] activeRange = getActiveRange();
        int iCeil = (int) Math.ceil(activeRange[0] * ((this.C0.length / 2.0f) - 1.0f));
        int iFloor = (int) Math.floor(activeRange[1] * ((this.C0.length / 2.0f) - 1.0f));
        if (iCeil > 0) {
            L(0, iCeil * 2, canvas, this.e);
        }
        if (iCeil <= iFloor) {
            L(iCeil * 2, (iFloor + 1) * 2, canvas, this.f);
        }
        int i = (iFloor + 1) * 2;
        float[] fArr2 = this.C0;
        if (i < fArr2.length) {
            L(i, fArr2.length, canvas, this.e);
        }
    }

    private void s(jb0.a aVar, float f) {
        int iW0;
        int intrinsicWidth;
        int iW;
        int intrinsicHeight;
        int i;
        if (n0()) {
            iW0 = (this.E + ((int) (w0(f) * this.G0))) - (aVar.getIntrinsicHeight() / 2);
            intrinsicWidth = aVar.getIntrinsicHeight() + iW0;
            if (k0()) {
                iW = w() - (this.r0 + (this.G / 2));
                intrinsicHeight = aVar.getIntrinsicWidth();
            } else {
                int iW2 = w() + this.r0 + (this.G / 2);
                iW = aVar.getIntrinsicWidth() + iW2;
                i = iW2;
            }
            this.U0.set(iW0, i, intrinsicWidth, iW);
        }
        iW0 = (this.E + ((int) (w0(f) * this.G0))) - (aVar.getIntrinsicWidth() / 2);
        intrinsicWidth = aVar.getIntrinsicWidth() + iW0;
        iW = w() - (this.r0 + (this.G / 2));
        intrinsicHeight = aVar.getIntrinsicHeight();
        i = iW - intrinsicHeight;
        this.U0.set(iW0, i, intrinsicWidth, iW);
    }

    private boolean s0() {
        int iMax = this.s + Math.max(Math.max(Math.max((this.F / 2) - this.t, 0), Math.max((this.D - this.u) / 2, 0)), Math.max(Math.max(this.E0 - this.v, 0), Math.max(this.F0 - this.w, 0)));
        if (this.E == iMax) {
            return false;
        }
        this.E = iMax;
        if (!isLaidOut()) {
            return true;
        }
        Z0(n0() ? getHeight() : getWidth());
        return true;
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.y0.size() == arrayList.size() && this.y0.equals(arrayList)) {
            return;
        }
        this.y0 = arrayList;
        this.J0 = true;
        this.A0 = 0;
        N0();
        A();
        E();
        postInvalidate();
    }

    private float t(float f) {
        if (!this.y0.isEmpty() && W()) {
            float fG1 = g1(this.y0.get((k0() || n0()) ? this.y0.size() - 1 : 0).floatValue()) - this.E;
            if (fG1 < f) {
                return Math.max(fG1, this.N);
            }
        }
        return f;
    }

    private boolean t0() {
        int paddingTop;
        int paddingBottom;
        if (n0()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i = paddingTop + paddingBottom;
        int iMax = Math.max(this.A, Math.max(this.D + i, this.G + i));
        if (iMax == this.B) {
            return false;
        }
        this.B = iMax;
        return true;
    }

    private float u() {
        float f = this.B0;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return 1.0f;
        }
        return f;
    }

    private boolean u0(int i) {
        int i2 = this.A0;
        int iD = (int) r4.a.d(((long) i2) + ((long) i), 0L, this.y0.size() - 1);
        this.A0 = iD;
        if (iD == i2) {
            return false;
        }
        if (this.z0 != -1) {
            this.z0 = iD;
        }
        N0();
        postInvalidate();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float v(int i) {
        float fU = u();
        float f = (this.x0 - this.w0) / fU;
        float f2 = i;
        return f <= f2 ? fU : Math.round(f / f2) * fU;
    }

    private boolean v0(int i) {
        if (k0() || n0()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return u0(i);
    }

    private int w() {
        return (this.B / 2) + ((this.C == 1 || G0()) ? this.l.get(0).getIntrinsicHeight() : 0);
    }

    private float w0(float f) {
        float f2 = this.w0;
        float f3 = (f - f2) / (this.x0 - f2);
        return (k0() || n0()) ? 1.0f - f3 : f3;
    }

    private void x(RectF rectF, RectF rectF2, int i, int i2, boolean z) {
        if (rectF.right - rectF.left < (i2 * 2) + i) {
            rectF2.setEmpty();
            return;
        }
        float f = z ^ (k0() || n0()) ? rectF.left + i2 : (rectF.right - i2) - i;
        float f2 = i;
        float fW = w() - (f2 / 2.0f);
        rectF2.set(f, fW, f + f2, f2 + fW);
    }

    private Boolean x0(int i, KeyEvent keyEvent) {
        if (i == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(u0(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(u0(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    u0(-1);
                    return Boolean.TRUE;
                }
                if (i != 70) {
                    switch (i) {
                        case 21:
                            v0(-1);
                            return Boolean.TRUE;
                        case 22:
                            v0(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            u0(1);
            return Boolean.TRUE;
        }
        this.z0 = this.A0;
        postInvalidate();
        return Boolean.TRUE;
    }

    private int y(boolean z) {
        return z ? 0 : 2;
    }

    private void y0() {
        Iterator<T> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private ValueAnimator z(boolean z) {
        int iF;
        TimeInterpolator timeInterpolatorG;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(S(z ? this.q : this.p, z ? 0.0f : 1.0f), z ? 1.0f : 0.0f);
        if (z) {
            iF = h.f(getContext(), k1, 83);
            timeInterpolatorG = h.g(getContext(), m1, ra0.a.e);
        } else {
            iF = h.f(getContext(), l1, 117);
            timeInterpolatorG = h.g(getContext(), n1, ra0.a.c);
        }
        valueAnimatorOfFloat.setDuration(iF);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorG);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseSlider.b(this.a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void z0() {
        Iterator<T> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    protected boolean A0() {
        if (this.z0 != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float fG1 = g1(valueOfTouchPositionAbsolute);
        this.z0 = 0;
        float fAbs = Math.abs(this.y0.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i = 1; i < this.y0.size(); i++) {
            float fAbs2 = Math.abs(this.y0.get(i).floatValue() - valueOfTouchPositionAbsolute);
            float fG2 = g1(this.y0.get(i).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z = k0() || n0() ? fG2 - fG1 > BitmapDescriptorFactory.HUE_RED : fG2 - fG1 < BitmapDescriptorFactory.HUE_RED;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.z0 = i;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fG2 - fG1) < this.r) {
                        this.z0 = -1;
                        return false;
                    }
                    if (z) {
                        this.z0 = i;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.z0 != -1;
    }

    public void E0() {
        removeCallbacks(this.g1);
        postDelayed(this.g1, this.d1);
    }

    void M0(int i, Rect rect) {
        int iW0 = this.E + ((int) (w0(getValues().get(i).floatValue()) * this.G0));
        int iW = w();
        int iMax = Math.max(this.F / 2, this.y / 2);
        int iMax2 = Math.max(this.G / 2, this.y / 2);
        RectF rectF = new RectF(iW0 - iMax, iW - iMax2, iW0 + iMax, iW + iMax2);
        if (n0()) {
            this.X0.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public boolean X() {
        return false;
    }

    public boolean b0() {
        return this.O;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.h.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(U(this.O0));
        this.b.setColor(U(this.N0));
        this.e.setColor(U(this.M0));
        this.f.setColor(U(this.L0));
        this.g.setColor(U(this.M0));
        for (jb0.a aVar : this.l) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        if (this.Y0.isStateful()) {
            this.Y0.setState(getDrawableState());
        }
        this.d.setColor(U(this.K0));
        this.d.setAlpha(63);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    final int getAccessibilityFocusedVirtualViewId() {
        return this.h.getAccessibilityFocusedVirtualViewId();
    }

    public int getActiveThumbIndex() {
        return this.z0;
    }

    public int getFocusedThumbIndex() {
        return this.A0;
    }

    public int getHaloRadius() {
        return this.H;
    }

    public ColorStateList getHaloTintList() {
        return this.K0;
    }

    public int getLabelBehavior() {
        return this.C;
    }

    protected float getMinSeparation() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    public float getStepSize() {
        return this.B0;
    }

    public float getThumbElevation() {
        return this.Y0.C();
    }

    public int getThumbHeight() {
        return this.G;
    }

    public int getThumbRadius() {
        return this.F / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.Y0.L();
    }

    public float getThumbStrokeWidth() {
        return this.Y0.N();
    }

    public ColorStateList getThumbTintList() {
        return this.Y0.D();
    }

    public int getThumbTrackGapSize() {
        return this.I;
    }

    public int getThumbWidth() {
        return this.F;
    }

    public int getTickActiveRadius() {
        return this.E0;
    }

    public ColorStateList getTickActiveTintList() {
        return this.L0;
    }

    public int getTickInactiveRadius() {
        return this.F0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.M0;
    }

    public ColorStateList getTickTintList() {
        if (this.M0.equals(this.L0)) {
            return this.L0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public int getTickVisibilityMode() {
        return this.D0;
    }

    public ColorStateList getTrackActiveTintList() {
        return this.N0;
    }

    public int getTrackCornerSize() {
        int i = this.M;
        return i == -1 ? this.D / 2 : i;
    }

    public int getTrackHeight() {
        return this.D;
    }

    public ColorStateList getTrackIconActiveColor() {
        return this.V;
    }

    public Drawable getTrackIconActiveEnd() {
        return this.S;
    }

    public Drawable getTrackIconActiveStart() {
        return this.Q;
    }

    public ColorStateList getTrackIconInactiveColor() {
        return this.o0;
    }

    public Drawable getTrackIconInactiveEnd() {
        return this.m0;
    }

    public Drawable getTrackIconInactiveStart() {
        return this.W;
    }

    public int getTrackIconSize() {
        return this.p0;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.O0;
    }

    public int getTrackInsideCornerSize() {
        return this.N;
    }

    public int getTrackSidePadding() {
        return this.E;
    }

    public int getTrackStopIndicatorSize() {
        return this.L;
    }

    public ColorStateList getTrackTintList() {
        if (this.O0.equals(this.N0)) {
            return this.N0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.G0;
    }

    public float getValueFrom() {
        return this.w0;
    }

    public float getValueTo() {
        return this.x0;
    }

    List<Float> getValues() {
        return new ArrayList(this.y0);
    }

    final boolean k0() {
        return getLayoutDirection() == 1;
    }

    public void m(L l) {
        this.m.add(l);
    }

    public boolean n0() {
        return this.z == 1;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h1 = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.e1);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f1);
        Iterator<jb0.a> it = this.l.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        BaseSlider<S, L, T>.b bVar = this.j;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        this.o = false;
        Iterator<jb0.a> it = this.l.iterator();
        while (it.hasNext()) {
            B(it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.e1);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f1);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.J0) {
            b1();
            S0();
        }
        super.onDraw(canvas);
        int iW = w();
        H(canvas, this.G0, iW);
        F(canvas, this.G0, iW);
        if (k0() || n0()) {
            N(canvas, this.Q0, this.R0);
        } else {
            N(canvas, this.Q0, this.S0);
        }
        r0(canvas);
        q0(canvas, iW);
        if ((this.v0 || isFocused()) && isEnabled()) {
            p0(canvas, this.G0, iW);
        }
        P0();
        K(canvas, this.G0, iW);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            Q(i);
            this.h.requestKeyboardFocusForVirtualView(this.A0);
        } else {
            this.z0 = -1;
            this.h.clearKeyboardFocusForVirtualView(this.A0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.y0.size() == 1) {
            this.z0 = 0;
        }
        if (this.z0 == -1) {
            Boolean boolX0 = x0(i, keyEvent);
            return boolX0 != null ? boolX0.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.I0 |= keyEvent.isLongPress();
        Float fR = r(i);
        if (fR != null) {
            if (I0(this.y0.get(this.z0).floatValue() + fR.floatValue())) {
                N0();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return u0(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return u0(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.z0 = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.I0 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.B + ((this.C == 1 || G0()) ? this.l.get(0).getIntrinsicHeight() : 0), 1073741824);
        if (n0()) {
            super.onMeasure(iMakeMeasureSpec, i2);
        } else {
            super.onMeasure(i, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.w0 = sliderState.a;
        this.x0 = sliderState.b;
        setValuesInternal(sliderState.c);
        this.B0 = sliderState.d;
        if (sliderState.e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.a = this.w0;
        sliderState.b = this.x0;
        sliderState.c = new ArrayList<>(this.y0);
        sliderState.d = this.B0;
        sliderState.e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (n0()) {
            i = i2;
        }
        Z0(i);
        N0();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i;
        if (!isEnabled()) {
            return false;
        }
        float y = n0() ? motionEvent.getY() : motionEvent.getX();
        float x = n0() ? motionEvent.getX() : motionEvent.getY();
        float f = (y - this.E) / this.G0;
        this.b1 = f;
        float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, f);
        this.b1 = fMax;
        this.b1 = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.s0 = y;
            this.t0 = x;
            if ((n0() || !j0(motionEvent)) && (!n0() || !i0(motionEvent))) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (A0()) {
                    requestFocus();
                    this.v0 = true;
                    R0();
                    y0();
                    L0();
                    N0();
                    invalidate();
                }
            }
        } else if (actionMasked == 1) {
            this.v0 = false;
            motionEvent2 = this.u0;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.u0.getX() - motionEvent.getX()) <= this.r && Math.abs(this.u0.getY() - motionEvent.getY()) <= this.r && A0()) {
                y0();
            }
            if (this.z0 != -1) {
                L0();
                N0();
                if (W() && (i = this.J) != -1 && this.K != -1) {
                    setThumbWidth(i);
                    setThumbTrackGapSize(this.K);
                }
                this.z0 = -1;
                z0();
            }
            invalidate();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.v0 = false;
                motionEvent2 = this.u0;
                if (motionEvent2 != null) {
                    y0();
                }
                if (this.z0 != -1) {
                    L0();
                    N0();
                    if (W()) {
                        setThumbWidth(i);
                        setThumbTrackGapSize(this.K);
                    }
                    this.z0 = -1;
                    z0();
                }
                invalidate();
            }
        } else if (this.v0) {
            L0();
            N0();
            invalidate();
        } else {
            if (!n0() && j0(motionEvent) && Math.abs(y - this.s0) < this.r) {
                return false;
            }
            if (n0() && i0(motionEvent) && Math.abs(x - this.t0) < this.r * 0.8f) {
                return false;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            if (A0()) {
                this.v0 = true;
                R0();
                y0();
                L0();
                N0();
                invalidate();
            }
        }
        setPressed(this.v0);
        this.u0 = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.h1 = z;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        ViewOverlay contentViewOverlay;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (contentViewOverlay = getContentViewOverlay()) == null) {
            return;
        }
        Iterator<jb0.a> it = this.l.iterator();
        while (it.hasNext()) {
            contentViewOverlay.remove(it.next());
        }
    }

    protected void setActiveThumbIndex(int i) {
        this.z0 = i;
    }

    public void setCentered(boolean z) {
        if (this.O == z) {
            return;
        }
        this.O = z;
        if (z) {
            setValues(Float.valueOf((this.w0 + this.x0) / 2.0f));
        } else {
            setValues(Float.valueOf(this.w0));
        }
        a1(true);
    }

    void setCustomThumbDrawable(int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.y0.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.A0 = i;
        this.h.requestKeyboardFocusForVirtualView(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i == this.H) {
            return;
        }
        this.H = i;
        Drawable background = getBackground();
        if (H0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            com.google.android.material.drawable.a.k((RippleDrawable) background, this.H);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.K0)) {
            return;
        }
        this.K0 = colorStateList;
        Drawable background = getBackground();
        if (!H0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.d.setColor(U(colorStateList));
        this.d.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.C != i) {
            this.C = i;
            a1(true);
        }
    }

    public void setLabelFormatter(g gVar) {
    }

    public void setOrientation(int i) {
        if (this.z == i) {
            return;
        }
        this.z = i;
        a1(true);
    }

    protected void setSeparationUnit(int i) {
        this.c1 = i;
        this.J0 = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f), Float.valueOf(this.w0), Float.valueOf(this.x0)));
        }
        if (this.B0 != f) {
            this.B0 = f;
            this.J0 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.Y0.h0(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbHeight(int i) {
        if (i == this.G) {
            return;
        }
        this.G = i;
        this.Y0.setBounds(0, 0, this.F, i);
        Drawable drawable = this.Z0;
        if (drawable != null) {
            n(drawable);
        }
        Iterator<Drawable> it = this.a1.iterator();
        while (it.hasNext()) {
            n(it.next());
        }
        a1(false);
    }

    public void setThumbHeightResource(int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.Y0.u0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(j.a.a(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.Y0.v0(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.Y0.D())) {
            return;
        }
        this.Y0.i0(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(int i) {
        if (this.I == i) {
            return;
        }
        this.I = i;
        invalidate();
    }

    public void setThumbWidth(int i) {
        if (i == this.F) {
            return;
        }
        this.F = i;
        this.Y0.setShapeAppearanceModel(n.a().q(0, this.F / 2.0f).m());
        this.Y0.setBounds(0, 0, this.F, this.G);
        Drawable drawable = this.Z0;
        if (drawable != null) {
            n(drawable);
        }
        Iterator<Drawable> it = this.a1.iterator();
        while (it.hasNext()) {
            n(it.next());
        }
        a1(false);
    }

    public void setThumbWidthResource(int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    public void setTickActiveRadius(int i) {
        if (this.E0 != i) {
            this.E0 = i;
            this.f.setStrokeWidth(i * 2);
            a1(false);
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.L0)) {
            return;
        }
        this.L0 = colorStateList;
        this.f.setColor(U(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i) {
        if (this.F0 != i) {
            this.F0 = i;
            this.e.setStrokeWidth(i * 2);
            a1(false);
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.M0)) {
            return;
        }
        this.M0 = colorStateList;
        this.e.setColor(U(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisibilityMode(int i) {
        if (this.D0 != i) {
            this.D0 = i;
            postInvalidate();
        }
    }

    @Deprecated
    public void setTickVisible(boolean z) {
        setTickVisibilityMode(y(z));
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.N0)) {
            return;
        }
        this.N0 = colorStateList;
        this.b.setColor(U(colorStateList));
        invalidate();
    }

    public void setTrackCornerSize(int i) {
        if (this.M == i) {
            return;
        }
        this.M = i;
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.D != i) {
            this.D = i;
            a0();
            a1(false);
        }
    }

    public void setTrackIconActiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.V) {
            return;
        }
        this.V = colorStateList;
        W0();
        V0();
        invalidate();
    }

    public void setTrackIconActiveEnd(Drawable drawable) {
        if (drawable == this.S) {
            return;
        }
        this.S = drawable;
        this.T = false;
        V0();
        invalidate();
    }

    public void setTrackIconActiveStart(Drawable drawable) {
        if (drawable == this.Q) {
            return;
        }
        this.Q = drawable;
        this.R = false;
        W0();
        invalidate();
    }

    public void setTrackIconInactiveColor(ColorStateList colorStateList) {
        if (colorStateList == this.o0) {
            return;
        }
        this.o0 = colorStateList;
        Y0();
        X0();
        invalidate();
    }

    public void setTrackIconInactiveEnd(Drawable drawable) {
        if (drawable == this.m0) {
            return;
        }
        this.m0 = drawable;
        this.n0 = false;
        X0();
        invalidate();
    }

    public void setTrackIconInactiveStart(Drawable drawable) {
        if (drawable == this.W) {
            return;
        }
        this.W = drawable;
        this.h0 = false;
        Y0();
        invalidate();
    }

    public void setTrackIconSize(int i) {
        if (this.p0 == i) {
            return;
        }
        this.p0 = i;
        invalidate();
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.O0)) {
            return;
        }
        this.O0 = colorStateList;
        this.a.setColor(U(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i) {
        if (this.N == i) {
            return;
        }
        this.N = i;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        if (this.L == i) {
            return;
        }
        this.L = i;
        this.g.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.w0 = f;
        this.J0 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.x0 = f;
        this.J0 = true;
        postInvalidate();
    }

    void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    private class b implements Runnable {
        int a;

        private b() {
            this.a = -1;
        }

        void a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.h.sendEventForVirtualView(this.a, 4);
        }

        /* synthetic */ b(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i) {
        super(ib0.a.d(context, attributeSet, i, j1), attributeSet, i);
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = false;
        this.J = -1;
        this.K = -1;
        this.O = false;
        this.R = false;
        this.T = false;
        this.h0 = false;
        this.n0 = false;
        this.v0 = false;
        this.y0 = new ArrayList<>();
        this.z0 = -1;
        this.A0 = -1;
        this.B0 = BitmapDescriptorFactory.HUE_RED;
        this.I0 = false;
        this.P0 = new Path();
        this.Q0 = new RectF();
        this.R0 = new RectF();
        this.S0 = new RectF();
        this.T0 = new RectF();
        this.U0 = new Rect();
        this.V0 = new RectF();
        this.W0 = new Rect();
        this.X0 = new Matrix();
        i iVar = new i();
        this.Y0 = iVar;
        this.a1 = Collections.EMPTY_LIST;
        this.c1 = 0;
        this.e1 = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.d
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.P0();
            }
        };
        this.f1 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.slider.e
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.P0();
            }
        };
        this.g1 = new Runnable() { // from class: com.google.android.material.slider.f
            @Override // java.lang.Runnable
            public final void run() {
                BaseSlider.a(this.a);
            }
        };
        Context context2 = getContext();
        this.h1 = isShown();
        this.a = new Paint();
        this.b = new Paint();
        Paint paint = new Paint(1);
        this.c = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.e = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.f = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.g = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        o0(context2.getResources());
        C0(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        iVar.p0(2);
        this.r = ViewConfiguration.get(context2).getScaledTouchSlop();
        c cVar = new c(this);
        this.h = cVar;
        r0.n0(this, cVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.i = accessibilityManager;
        this.d1 = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
    }

    void setCustomThumbDrawable(Drawable drawable) {
        this.Z0 = Z(drawable);
        this.a1.clear();
        postInvalidate();
    }

    void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.Z0 = null;
        this.a1 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.a1.add(Z(drawable));
        }
        postInvalidate();
    }

    public void setTrackIconActiveEnd(int i) {
        setTrackIconActiveEnd(i != 0 ? j.a.b(getContext(), i) : null);
    }

    public void setTrackIconActiveStart(int i) {
        setTrackIconActiveStart(i != 0 ? j.a.b(getContext(), i) : null);
    }

    public void setTrackIconInactiveEnd(int i) {
        setTrackIconInactiveEnd(i != 0 ? j.a.b(getContext(), i) : null);
    }

    public void setTrackIconInactiveStart(int i) {
        setTrackIconInactiveStart(i != 0 ? j.a.b(getContext(), i) : null);
    }
}
