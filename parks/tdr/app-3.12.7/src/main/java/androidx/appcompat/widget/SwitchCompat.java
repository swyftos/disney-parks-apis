package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Property<SwitchCompat, Float> f16214o0 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int[] f16215p0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f16216A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f16217B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f16218C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f16219D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f16220E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f16221F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f16222G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f16223H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final TextPaint f16224I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ColorStateList f16225J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Layout f16226V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Layout f16227W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f16228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f16229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f16230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f16233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f16234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f16235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16236i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TransformationMethod f16237i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16238j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    ObjectAnimator f16239j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16240k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final B f16241k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16242l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private C2260n f16243l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16244m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private c f16245m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16246n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Rect f16247n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f16248o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f16249p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f16250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f16251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16252s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f16253t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16254u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f16255v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f16256w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private VelocityTracker f16257x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f16258y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f16259z;

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f16259z);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    static class b {
        static void a(ObjectAnimator objectAnimator, boolean z10) {
            objectAnimator.setAutoCancel(z10);
        }
    }

    static class c extends androidx.emoji2.text.e.AbstractC0214e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<SwitchCompat> f16260a;

        c(SwitchCompat switchCompat) {
            this.f16260a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.e.AbstractC0214e
        public void a(Throwable th) {
            SwitchCompat switchCompat = this.f16260a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.e.AbstractC0214e
        public void b() {
            SwitchCompat switchCompat = this.f16260a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchStyle);
    }

    private void a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f16214o0, z10 ? 1.0f : 0.0f);
        this.f16239j0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        b.a(this.f16239j0, true);
        this.f16239j0.start();
    }

    private void b() {
        Drawable drawable = this.f16228a;
        if (drawable != null) {
            if (this.f16231d || this.f16232e) {
                Drawable drawableMutate = p028c0.a.l(drawable).mutate();
                this.f16228a = drawableMutate;
                if (this.f16231d) {
                    p028c0.a.i(drawableMutate, this.f16229b);
                }
                if (this.f16232e) {
                    p028c0.a.j(this.f16228a, this.f16230c);
                }
                if (this.f16228a.isStateful()) {
                    this.f16228a.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f16233f;
        if (drawable != null) {
            if (this.f16236i || this.f16238j) {
                Drawable drawableMutate = p028c0.a.l(drawable).mutate();
                this.f16233f = drawableMutate;
                if (this.f16236i) {
                    p028c0.a.i(drawableMutate, this.f16234g);
                }
                if (this.f16238j) {
                    p028c0.a.j(this.f16233f, this.f16235h);
                }
                if (this.f16233f.isStateful()) {
                    this.f16233f.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.f16239j0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private static float f(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod transformationMethodF = getEmojiTextViewHelper().f(this.f16237i0);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    private C2260n getEmojiTextViewHelper() {
        if (this.f16243l0 == null) {
            this.f16243l0 = new C2260n(this);
        }
        return this.f16243l0;
    }

    private boolean getTargetCheckedState() {
        return this.f16259z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((f0.b(this) ? 1.0f - this.f16259z : this.f16259z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f16233f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f16247n0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f16228a;
        Rect rectD = drawable2 != null ? G.d(drawable2) : G.f15994c;
        return ((((this.f16216A - this.f16218C) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    private boolean h(float f10, float f11) {
        if (this.f16228a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f16228a.getPadding(this.f16247n0);
        int i10 = this.f16220E;
        int i11 = this.f16254u;
        int i12 = i10 - i11;
        int i13 = (this.f16219D + thumbOffset) - i11;
        int i14 = this.f16218C + i13;
        Rect rect = this.f16247n0;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.f16222G + i11));
    }

    private Layout i(CharSequence charSequence) {
        TextPaint textPaint = this.f16224I;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        CharSequence string = this.f16250q;
        if (string == null) {
            string = getResources().getString(R$string.abc_capital_off);
        }
        p159m0.Q.C0(this, string);
    }

    private void l() {
        CharSequence string = this.f16248o;
        if (string == null) {
            string = getResources().getString(R$string.abc_capital_on);
        }
        p159m0.Q.C0(this, string);
    }

    private void o(int i10, int i11) {
        Typeface typeface;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 != 2) {
            typeface = i10 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        n(typeface, i11);
    }

    private void p() {
        if (this.f16245m0 == null && this.f16243l0.b() && androidx.emoji2.text.e.h()) {
            androidx.emoji2.text.e eVarB = androidx.emoji2.text.e.b();
            int iD = eVarB.d();
            if (iD == 3 || iD == 0) {
                c cVar = new c(this);
                this.f16245m0 = cVar;
                eVarB.s(cVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f16253t = 0;
        boolean targetCheckedState = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.f16257x.computeCurrentVelocity(1000);
            float xVelocity = this.f16257x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f16258y) {
                targetCheckedState = getTargetCheckedState();
            } else if (!f0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f16250q = charSequence;
        this.f16251r = g(charSequence);
        this.f16227W = null;
        if (this.f16252s) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f16248o = charSequence;
        this.f16249p = g(charSequence);
        this.f16226V = null;
        if (this.f16252s) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f16247n0;
        int i12 = this.f16219D;
        int i13 = this.f16220E;
        int i14 = this.f16221F;
        int i15 = this.f16222G;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f16228a;
        Rect rectD = drawable != null ? G.d(drawable) : G.f15994c;
        Drawable drawable2 = this.f16233f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectD != null) {
                int i17 = rectD.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectD.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectD.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectD.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f16233f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f16233f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f16228a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f16218C + rect.right;
            this.f16228a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                p028c0.a.f(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f16228a;
        if (drawable != null) {
            p028c0.a.e(drawable, f10, f11);
        }
        Drawable drawable2 = this.f16233f;
        if (drawable2 != null) {
            p028c0.a.e(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f16228a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f16233f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!f0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f16216A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f16244m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (f0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f16216A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f16244m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f16252s;
    }

    public boolean getSplitTrack() {
        return this.f16246n;
    }

    public int getSwitchMinWidth() {
        return this.f16242l;
    }

    public int getSwitchPadding() {
        return this.f16244m;
    }

    public CharSequence getTextOff() {
        return this.f16250q;
    }

    public CharSequence getTextOn() {
        return this.f16248o;
    }

    public Drawable getThumbDrawable() {
        return this.f16228a;
    }

    protected final float getThumbPosition() {
        return this.f16259z;
    }

    public int getThumbTextPadding() {
        return this.f16240k;
    }

    public ColorStateList getThumbTintList() {
        return this.f16229b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f16230c;
    }

    public Drawable getTrackDrawable() {
        return this.f16233f;
    }

    public ColorStateList getTrackTintList() {
        return this.f16234g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f16235h;
    }

    void j() {
        setTextOnInternal(this.f16248o);
        setTextOffInternal(this.f16250q);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f16228a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f16233f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f16239j0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f16239j0.end();
        this.f16239j0 = null;
    }

    public void m(Context context, int i10) {
        Y yT = Y.t(context, i10, R$styleable.TextAppearance);
        ColorStateList colorStateListC = yT.c(R$styleable.TextAppearance_android_textColor);
        if (colorStateListC != null) {
            this.f16225J = colorStateListC;
        } else {
            this.f16225J = getTextColors();
        }
        int iF = yT.f(R$styleable.TextAppearance_android_textSize, 0);
        if (iF != 0) {
            float f10 = iF;
            if (f10 != this.f16224I.getTextSize()) {
                this.f16224I.setTextSize(f10);
                requestLayout();
            }
        }
        o(yT.k(R$styleable.TextAppearance_android_typeface, -1), yT.k(R$styleable.TextAppearance_android_textStyle, -1));
        if (yT.a(R$styleable.TextAppearance_textAllCaps, false)) {
            this.f16237i0 = new p092h.a(getContext());
        } else {
            this.f16237i0 = null;
        }
        setTextOnInternal(this.f16248o);
        setTextOffInternal(this.f16250q);
        yT.w();
    }

    public void n(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.f16224I.setFakeBoldText(false);
            this.f16224I.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.f16224I.setFakeBoldText((i11 & 1) != 0);
            this.f16224I.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f16215p0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f16247n0;
        Drawable drawable = this.f16233f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f16220E;
        int i11 = this.f16222G;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f16228a;
        if (drawable != null) {
            if (!this.f16246n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectD = G.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectD.left;
                rect.right -= rectD.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f16226V : this.f16227W;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f16225J;
            if (colorStateList != null) {
                this.f16224I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f16224I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int i14;
        int paddingTop;
        int height;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f16228a != null) {
            Rect rect = this.f16247n0;
            Drawable drawable = this.f16233f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = G.d(this.f16228a);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (f0.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f16216A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f16216A) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i14 = this.f16217B;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f16217B;
            }
            this.f16219D = paddingLeft;
            this.f16220E = paddingTop;
            this.f16222G = height;
            this.f16221F = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i14 = this.f16217B;
        paddingTop = paddingTop2 - (i14 / 2);
        height = i14 + paddingTop;
        this.f16219D = paddingLeft;
        this.f16220E = paddingTop;
        this.f16222G = height;
        this.f16221F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f16252s) {
            if (this.f16226V == null) {
                this.f16226V = i(this.f16249p);
            }
            if (this.f16227W == null) {
                this.f16227W = i(this.f16251r);
            }
        }
        Rect rect = this.f16247n0;
        Drawable drawable = this.f16228a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f16228a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f16228a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f16218C = Math.max(this.f16252s ? Math.max(this.f16226V.getWidth(), this.f16227W.getWidth()) + (this.f16240k * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f16233f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f16233f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f16228a;
        if (drawable3 != null) {
            Rect rectD = G.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.f16223H ? Math.max(this.f16242l, (this.f16218C * 2) + iMax + iMax2) : this.f16242l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f16216A = iMax3;
        this.f16217B = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f16248o : this.f16250q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        this.f16257x.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && h(x10, y10)) {
                this.f16253t = 1;
                this.f16255v = x10;
                this.f16256w = y10;
            }
        } else if (actionMasked == 1) {
            if (this.f16253t == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f16253t = 0;
            this.f16257x.clear();
        } else if (actionMasked == 2) {
            int i10 = this.f16253t;
            if (i10 == 1) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.f16255v) > this.f16254u || Math.abs(y11 - this.f16256w) > this.f16254u) {
                    this.f16253t = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f16255v = x11;
                    this.f16256w = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x12 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f11 = x12 - this.f16255v;
                if (thumbScrollRange != 0) {
                    f10 = f11 / thumbScrollRange;
                } else {
                    f10 = f11 > 0.0f ? 1.0f : -1.0f;
                }
                if (f0.b(this)) {
                    f10 = -f10;
                }
                float f12 = f(this.f16259z + f10, 0.0f, 1.0f);
                if (f12 != this.f16259z) {
                    this.f16255v = x12;
                    setThumbPosition(f12);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f16253t == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f16253t = 0;
            this.f16257x.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && p159m0.Q.P(this)) {
            a(zIsChecked);
        } else {
            d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
        setTextOnInternal(this.f16248o);
        setTextOffInternal(this.f16250q);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z10) {
        this.f16223H = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f16252s != z10) {
            this.f16252s = z10;
            requestLayout();
            if (z10) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f16246n = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f16242l = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f16244m = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f16224I.getTypeface() == null || this.f16224I.getTypeface().equals(typeface)) && (this.f16224I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f16224I.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f16228a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f16228a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f10) {
        this.f16259z = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(p053e.a.b(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f16240k = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f16229b = colorStateList;
        this.f16231d = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f16230c = mode;
        this.f16232e = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f16233f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f16233f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(p053e.a.b(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f16234g = colorStateList;
        this.f16236i = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f16235h = mode;
        this.f16238j = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f16228a || drawable == this.f16233f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16229b = null;
        this.f16230c = null;
        this.f16231d = false;
        this.f16232e = false;
        this.f16234g = null;
        this.f16235h = null;
        this.f16236i = false;
        this.f16238j = false;
        this.f16257x = VelocityTracker.obtain();
        this.f16223H = true;
        this.f16247n0 = new Rect();
        T.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f16224I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        Y yV = Y.v(context, attributeSet, R$styleable.SwitchCompat, i10, 0);
        p159m0.Q.i0(this, context, R$styleable.SwitchCompat, attributeSet, yV.r(), i10, 0);
        Drawable drawableG = yV.g(R$styleable.SwitchCompat_android_thumb);
        this.f16228a = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = yV.g(R$styleable.SwitchCompat_track);
        this.f16233f = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        setTextOnInternal(yV.p(R$styleable.SwitchCompat_android_textOn));
        setTextOffInternal(yV.p(R$styleable.SwitchCompat_android_textOff));
        this.f16252s = yV.a(R$styleable.SwitchCompat_showText, true);
        this.f16240k = yV.f(R$styleable.SwitchCompat_thumbTextPadding, 0);
        this.f16242l = yV.f(R$styleable.SwitchCompat_switchMinWidth, 0);
        this.f16244m = yV.f(R$styleable.SwitchCompat_switchPadding, 0);
        this.f16246n = yV.a(R$styleable.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListC = yV.c(R$styleable.SwitchCompat_thumbTint);
        if (colorStateListC != null) {
            this.f16229b = colorStateListC;
            this.f16231d = true;
        }
        PorterDuff.Mode modeE = G.e(yV.k(R$styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f16230c != modeE) {
            this.f16230c = modeE;
            this.f16232e = true;
        }
        if (this.f16231d || this.f16232e) {
            b();
        }
        ColorStateList colorStateListC2 = yV.c(R$styleable.SwitchCompat_trackTint);
        if (colorStateListC2 != null) {
            this.f16234g = colorStateListC2;
            this.f16236i = true;
        }
        PorterDuff.Mode modeE2 = G.e(yV.k(R$styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f16235h != modeE2) {
            this.f16235h = modeE2;
            this.f16238j = true;
        }
        if (this.f16236i || this.f16238j) {
            c();
        }
        int iN = yV.n(R$styleable.SwitchCompat_switchTextAppearance, 0);
        if (iN != 0) {
            m(context, iN);
        }
        B b10 = new B(this);
        this.f16241k0 = b10;
        b10.m(attributeSet, i10);
        yV.w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f16254u = viewConfiguration.getScaledTouchSlop();
        this.f16258y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
