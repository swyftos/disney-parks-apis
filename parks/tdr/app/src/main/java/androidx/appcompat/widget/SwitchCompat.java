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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Property<SwitchCompat, Float> f6862o0 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int[] f6863p0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f6864A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f6865B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f6866C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f6867D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f6868E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f6869F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f6870G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f6871H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final TextPaint f6872I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ColorStateList f6873J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Layout f6874V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Layout f6875W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f6876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f6877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f6878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f6881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f6882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f6883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6884i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TransformationMethod f6885i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6886j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    ObjectAnimator f6887j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6888k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final B f6889k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6890l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private C0787n f6891l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6892m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private c f6893m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6894n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Rect f6895n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f6896o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f6897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f6898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f6899r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6900s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6901t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6902u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6904w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private VelocityTracker f6905x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6906y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f6907z;

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f6907z);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f5) {
            switchCompat.setThumbPosition(f5.floatValue());
        }
    }

    static class b {
        static void a(ObjectAnimator objectAnimator, boolean z4) {
            objectAnimator.setAutoCancel(z4);
        }
    }

    static class c extends androidx.emoji2.text.e.AbstractC0098e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<SwitchCompat> f6908a;

        c(SwitchCompat switchCompat) {
            this.f6908a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.e.AbstractC0098e
        public void a(Throwable th) {
            SwitchCompat switchCompat = this.f6908a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.e.AbstractC0098e
        public void b() {
            SwitchCompat switchCompat = this.f6908a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.switchStyle);
    }

    private void a(boolean z4) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f6862o0, z4 ? 1.0f : 0.0f);
        this.f6887j0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        b.a(this.f6887j0, true);
        this.f6887j0.start();
    }

    private void b() {
        Drawable drawable = this.f6876a;
        if (drawable != null) {
            if (this.f6879d || this.f6880e) {
                Drawable drawableMutate = p017d0.a.l(drawable).mutate();
                this.f6876a = drawableMutate;
                if (this.f6879d) {
                    p017d0.a.i(drawableMutate, this.f6877b);
                }
                if (this.f6880e) {
                    p017d0.a.j(this.f6876a, this.f6878c);
                }
                if (this.f6876a.isStateful()) {
                    this.f6876a.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f6881f;
        if (drawable != null) {
            if (this.f6884i || this.f6886j) {
                Drawable drawableMutate = p017d0.a.l(drawable).mutate();
                this.f6881f = drawableMutate;
                if (this.f6884i) {
                    p017d0.a.i(drawableMutate, this.f6882g);
                }
                if (this.f6886j) {
                    p017d0.a.j(this.f6881f, this.f6883h);
                }
                if (this.f6881f.isStateful()) {
                    this.f6881f.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.f6887j0;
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

    private static float f(float f5, float f6, float f7) {
        if (f5 < f6) {
            return f6;
        }
        return f5 > f7 ? f7 : f5;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod transformationMethodF = getEmojiTextViewHelper().f(this.f6885i0);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    private C0787n getEmojiTextViewHelper() {
        if (this.f6891l0 == null) {
            this.f6891l0 = new C0787n(this);
        }
        return this.f6891l0;
    }

    private boolean getTargetCheckedState() {
        return this.f6907z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((f0.b(this) ? 1.0f - this.f6907z : this.f6907z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f6881f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f6895n0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f6876a;
        Rect rectD = drawable2 != null ? G.d(drawable2) : G.f6642c;
        return ((((this.f6864A - this.f6866C) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    private boolean h(float f5, float f6) {
        if (this.f6876a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f6876a.getPadding(this.f6895n0);
        int i5 = this.f6868E;
        int i6 = this.f6902u;
        int i7 = i5 - i6;
        int i8 = (this.f6867D + thumbOffset) - i6;
        int i9 = this.f6866C + i8;
        Rect rect = this.f6895n0;
        return f5 > ((float) i8) && f5 < ((float) (((i9 + rect.left) + rect.right) + i6)) && f6 > ((float) i7) && f6 < ((float) (this.f6870G + i6));
    }

    private Layout i(CharSequence charSequence) {
        TextPaint textPaint = this.f6872I;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        CharSequence string = this.f6898q;
        if (string == null) {
            string = getResources().getString(R$string.abc_capital_off);
        }
        Ta.Q.C0(this, string);
    }

    private void l() {
        CharSequence string = this.f6896o;
        if (string == null) {
            string = getResources().getString(R$string.abc_capital_on);
        }
        Ta.Q.C0(this, string);
    }

    private void o(int i5, int i6) {
        Typeface typeface;
        if (i5 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i5 != 2) {
            typeface = i5 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        n(typeface, i6);
    }

    private void p() {
        if (this.f6893m0 == null && this.f6891l0.b() && androidx.emoji2.text.e.h()) {
            androidx.emoji2.text.e eVarB = androidx.emoji2.text.e.b();
            int iD = eVarB.d();
            if (iD == 3 || iD == 0) {
                c cVar = new c(this);
                this.f6893m0 = cVar;
                eVarB.s(cVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f6901t = 0;
        boolean targetCheckedState = true;
        boolean z4 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z4) {
            this.f6905x.computeCurrentVelocity(1000);
            float xVelocity = this.f6905x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f6906y) {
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
        this.f6898q = charSequence;
        this.f6899r = g(charSequence);
        this.f6875W = null;
        if (this.f6900s) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f6896o = charSequence;
        this.f6897p = g(charSequence);
        this.f6874V = null;
        if (this.f6900s) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i5;
        int i6;
        Rect rect = this.f6895n0;
        int i7 = this.f6867D;
        int i8 = this.f6868E;
        int i9 = this.f6869F;
        int i10 = this.f6870G;
        int thumbOffset = getThumbOffset() + i7;
        Drawable drawable = this.f6876a;
        Rect rectD = drawable != null ? G.d(drawable) : G.f6642c;
        Drawable drawable2 = this.f6881f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i11 = rect.left;
            thumbOffset += i11;
            if (rectD != null) {
                int i12 = rectD.left;
                if (i12 > i11) {
                    i7 += i12 - i11;
                }
                int i13 = rectD.top;
                int i14 = rect.top;
                i5 = i13 > i14 ? (i13 - i14) + i8 : i8;
                int i15 = rectD.right;
                int i16 = rect.right;
                if (i15 > i16) {
                    i9 -= i15 - i16;
                }
                int i17 = rectD.bottom;
                int i18 = rect.bottom;
                if (i17 > i18) {
                    i6 = i10 - (i17 - i18);
                }
                this.f6881f.setBounds(i7, i5, i9, i6);
            } else {
                i5 = i8;
            }
            i6 = i10;
            this.f6881f.setBounds(i7, i5, i9, i6);
        }
        Drawable drawable3 = this.f6876a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i19 = thumbOffset - rect.left;
            int i20 = thumbOffset + this.f6866C + rect.right;
            this.f6876a.setBounds(i19, i8, i20, i10);
            Drawable background = getBackground();
            if (background != null) {
                p017d0.a.f(background, i19, i8, i20, i10);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f5, float f6) {
        super.drawableHotspotChanged(f5, f6);
        Drawable drawable = this.f6876a;
        if (drawable != null) {
            p017d0.a.e(drawable, f5, f6);
        }
        Drawable drawable2 = this.f6881f;
        if (drawable2 != null) {
            p017d0.a.e(drawable2, f5, f6);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6876a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f6881f;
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
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f6864A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f6892m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (f0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f6864A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f6892m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f6900s;
    }

    public boolean getSplitTrack() {
        return this.f6894n;
    }

    public int getSwitchMinWidth() {
        return this.f6890l;
    }

    public int getSwitchPadding() {
        return this.f6892m;
    }

    public CharSequence getTextOff() {
        return this.f6898q;
    }

    public CharSequence getTextOn() {
        return this.f6896o;
    }

    public Drawable getThumbDrawable() {
        return this.f6876a;
    }

    protected final float getThumbPosition() {
        return this.f6907z;
    }

    public int getThumbTextPadding() {
        return this.f6888k;
    }

    public ColorStateList getThumbTintList() {
        return this.f6877b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f6878c;
    }

    public Drawable getTrackDrawable() {
        return this.f6881f;
    }

    public ColorStateList getTrackTintList() {
        return this.f6882g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f6883h;
    }

    void j() {
        setTextOnInternal(this.f6896o);
        setTextOffInternal(this.f6898q);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f6876a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f6881f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f6887j0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f6887j0.end();
        this.f6887j0 = null;
    }

    public void m(Context context, int i5) {
        Y yT = Y.t(context, i5, R$styleable.TextAppearance);
        ColorStateList colorStateListC = yT.c(R$styleable.TextAppearance_android_textColor);
        if (colorStateListC != null) {
            this.f6873J = colorStateListC;
        } else {
            this.f6873J = getTextColors();
        }
        int iF = yT.f(R$styleable.TextAppearance_android_textSize, 0);
        if (iF != 0) {
            float f5 = iF;
            if (f5 != this.f6872I.getTextSize()) {
                this.f6872I.setTextSize(f5);
                requestLayout();
            }
        }
        o(yT.k(R$styleable.TextAppearance_android_typeface, -1), yT.k(R$styleable.TextAppearance_android_textStyle, -1));
        if (yT.a(R$styleable.TextAppearance_textAllCaps, false)) {
            this.f6885i0 = new p036h.a(getContext());
        } else {
            this.f6885i0 = null;
        }
        setTextOnInternal(this.f6896o);
        setTextOffInternal(this.f6898q);
        yT.w();
    }

    public void n(Typeface typeface, int i5) {
        if (i5 <= 0) {
            this.f6872I.setFakeBoldText(false);
            this.f6872I.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i6 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i5;
            this.f6872I.setFakeBoldText((i6 & 1) != 0);
            this.f6872I.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f6863p0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f6895n0;
        Drawable drawable = this.f6881f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i5 = this.f6868E;
        int i6 = this.f6870G;
        int i7 = i5 + rect.top;
        int i8 = i6 - rect.bottom;
        Drawable drawable2 = this.f6876a;
        if (drawable != null) {
            if (!this.f6894n || drawable2 == null) {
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
        Layout layout = getTargetCheckedState() ? this.f6874V : this.f6875W;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f6873J;
            if (colorStateList != null) {
                this.f6872I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f6872I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i7 + i8) / 2) - (layout.getHeight() / 2));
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
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        int iMax;
        int width;
        int paddingLeft;
        int i9;
        int paddingTop;
        int height;
        super.onLayout(z4, i5, i6, i7, i8);
        int iMax2 = 0;
        if (this.f6876a != null) {
            Rect rect = this.f6895n0;
            Drawable drawable = this.f6881f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = G.d(this.f6876a);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (f0.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f6864A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f6864A) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i9 = this.f6865B;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f6865B;
            }
            this.f6867D = paddingLeft;
            this.f6868E = paddingTop;
            this.f6870G = height;
            this.f6869F = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i9 = this.f6865B;
        paddingTop = paddingTop2 - (i9 / 2);
        height = i9 + paddingTop;
        this.f6867D = paddingLeft;
        this.f6868E = paddingTop;
        this.f6870G = height;
        this.f6869F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i5, int i6) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f6900s) {
            if (this.f6874V == null) {
                this.f6874V = i(this.f6897p);
            }
            if (this.f6875W == null) {
                this.f6875W = i(this.f6899r);
            }
        }
        Rect rect = this.f6895n0;
        Drawable drawable = this.f6876a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f6876a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f6876a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f6866C = Math.max(this.f6900s ? Math.max(this.f6874V.getWidth(), this.f6875W.getWidth()) + (this.f6888k * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f6881f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f6881f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f6876a;
        if (drawable3 != null) {
            Rect rectD = G.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.f6871H ? Math.max(this.f6890l, (this.f6866C * 2) + iMax + iMax2) : this.f6890l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f6864A = iMax3;
        this.f6865B = iMax4;
        super.onMeasure(i5, i6);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f6896o : this.f6898q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f5;
        this.f6905x.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            if (isEnabled() && h(x4, y4)) {
                this.f6901t = 1;
                this.f6903v = x4;
                this.f6904w = y4;
            }
        } else if (actionMasked == 1) {
            if (this.f6901t == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f6901t = 0;
            this.f6905x.clear();
        } else if (actionMasked == 2) {
            int i5 = this.f6901t;
            if (i5 == 1) {
                float x5 = motionEvent.getX();
                float y5 = motionEvent.getY();
                if (Math.abs(x5 - this.f6903v) > this.f6902u || Math.abs(y5 - this.f6904w) > this.f6902u) {
                    this.f6901t = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f6903v = x5;
                    this.f6904w = y5;
                    return true;
                }
            } else if (i5 == 2) {
                float x6 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f6 = x6 - this.f6903v;
                if (thumbScrollRange != 0) {
                    f5 = f6 / thumbScrollRange;
                } else {
                    f5 = f6 > 0.0f ? 1.0f : -1.0f;
                }
                if (f0.b(this)) {
                    f5 = -f5;
                }
                float f7 = f(this.f6907z + f5, 0.0f, 1.0f);
                if (f7 != this.f6907z) {
                    this.f6903v = x6;
                    setThumbPosition(f7);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f6901t == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f6901t = 0;
            this.f6905x.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        super.setChecked(z4);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && Ta.Q.P(this)) {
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

    public void setEmojiCompatEnabled(boolean z4) {
        getEmojiTextViewHelper().e(z4);
        setTextOnInternal(this.f6896o);
        setTextOffInternal(this.f6898q);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z4) {
        this.f6871H = z4;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z4) {
        if (this.f6900s != z4) {
            this.f6900s = z4;
            requestLayout();
            if (z4) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z4) {
        this.f6894n = z4;
        invalidate();
    }

    public void setSwitchMinWidth(int i5) {
        this.f6890l = i5;
        requestLayout();
    }

    public void setSwitchPadding(int i5) {
        this.f6892m = i5;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f6872I.getTypeface() == null || this.f6872I.getTypeface().equals(typeface)) && (this.f6872I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f6872I.setTypeface(typeface);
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
        Drawable drawable2 = this.f6876a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f6876a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f5) {
        this.f6907z = f5;
        invalidate();
    }

    public void setThumbResource(int i5) {
        setThumbDrawable(p021e.a.b(getContext(), i5));
    }

    public void setThumbTextPadding(int i5) {
        this.f6888k = i5;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f6877b = colorStateList;
        this.f6879d = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f6878c = mode;
        this.f6880e = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f6881f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f6881f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i5) {
        setTrackDrawable(p021e.a.b(getContext(), i5));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f6882g = colorStateList;
        this.f6884i = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f6883h = mode;
        this.f6886j = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6876a || drawable == this.f6881f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6877b = null;
        this.f6878c = null;
        this.f6879d = false;
        this.f6880e = false;
        this.f6882g = null;
        this.f6883h = null;
        this.f6884i = false;
        this.f6886j = false;
        this.f6905x = VelocityTracker.obtain();
        this.f6871H = true;
        this.f6895n0 = new Rect();
        T.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f6872I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        Y yV = Y.v(context, attributeSet, R$styleable.SwitchCompat, i5, 0);
        Ta.Q.i0(this, context, R$styleable.SwitchCompat, attributeSet, yV.r(), i5, 0);
        Drawable drawableG = yV.g(R$styleable.SwitchCompat_android_thumb);
        this.f6876a = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = yV.g(R$styleable.SwitchCompat_track);
        this.f6881f = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        setTextOnInternal(yV.p(R$styleable.SwitchCompat_android_textOn));
        setTextOffInternal(yV.p(R$styleable.SwitchCompat_android_textOff));
        this.f6900s = yV.a(R$styleable.SwitchCompat_showText, true);
        this.f6888k = yV.f(R$styleable.SwitchCompat_thumbTextPadding, 0);
        this.f6890l = yV.f(R$styleable.SwitchCompat_switchMinWidth, 0);
        this.f6892m = yV.f(R$styleable.SwitchCompat_switchPadding, 0);
        this.f6894n = yV.a(R$styleable.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListC = yV.c(R$styleable.SwitchCompat_thumbTint);
        if (colorStateListC != null) {
            this.f6877b = colorStateListC;
            this.f6879d = true;
        }
        PorterDuff.Mode modeE = G.e(yV.k(R$styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.f6878c != modeE) {
            this.f6878c = modeE;
            this.f6880e = true;
        }
        if (this.f6879d || this.f6880e) {
            b();
        }
        ColorStateList colorStateListC2 = yV.c(R$styleable.SwitchCompat_trackTint);
        if (colorStateListC2 != null) {
            this.f6882g = colorStateListC2;
            this.f6884i = true;
        }
        PorterDuff.Mode modeE2 = G.e(yV.k(R$styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.f6883h != modeE2) {
            this.f6883h = modeE2;
            this.f6886j = true;
        }
        if (this.f6884i || this.f6886j) {
            c();
        }
        int iN = yV.n(R$styleable.SwitchCompat_switchTextAppearance, 0);
        if (iN != 0) {
            m(context, iN);
        }
        B b5 = new B(this);
        this.f6889k0 = b5;
        b5.m(attributeSet, i5);
        yV.w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6902u = viewConfiguration.getScaledTouchSlop();
        this.f6906y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i5);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
