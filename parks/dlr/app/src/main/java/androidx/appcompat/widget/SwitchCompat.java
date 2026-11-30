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
import android.os.Build;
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
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.core.view.r0;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class SwitchCompat extends CompoundButton {
    private static final Property<SwitchCompat, Float> T = new a(Float.class, "thumbPos");
    private static final int[] V = {R.attr.state_checked};
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private final TextPaint I;
    private ColorStateList J;
    private Layout K;
    private Layout L;
    private TransformationMethod M;
    ObjectAnimator N;
    private final o O;
    private g Q;
    private b R;
    private final Rect S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f1623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f1629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f1630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f1637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f1638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f1639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f1640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f1644v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f1645w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private VelocityTracker f1646x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1647y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f1648z;

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1648z);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f6) {
            switchCompat.setThumbPosition(f6.floatValue());
        }
    }

    static class b extends androidx.emoji2.text.e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<SwitchCompat> f1649a;

        b(SwitchCompat switchCompat) {
            this.f1649a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.e.f
        public void a(Throwable th) {
            SwitchCompat switchCompat = this.f1649a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            SwitchCompat switchCompat = this.f1649a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.O);
    }

    private void a(boolean z5) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, T, z5 ? 1.0f : 0.0f);
        this.N = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.N.setAutoCancel(true);
        this.N.start();
    }

    private void b() {
        Drawable drawable = this.f1623a;
        if (drawable != null) {
            if (this.f1626d || this.f1627e) {
                Drawable drawableMutate = n4.a.r(drawable).mutate();
                this.f1623a = drawableMutate;
                if (this.f1626d) {
                    n4.a.o(drawableMutate, this.f1624b);
                }
                if (this.f1627e) {
                    n4.a.p(this.f1623a, this.f1625c);
                }
                if (this.f1623a.isStateful()) {
                    this.f1623a.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f1628f;
        if (drawable != null) {
            if (this.f1631i || this.f1632j) {
                Drawable drawableMutate = n4.a.r(drawable).mutate();
                this.f1628f = drawableMutate;
                if (this.f1631i) {
                    n4.a.o(drawableMutate, this.f1629g);
                }
                if (this.f1632j) {
                    n4.a.p(this.f1628f, this.f1630h);
                }
                if (this.f1628f.isStateful()) {
                    this.f1628f.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.N;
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

    private static float f(float f6, float f7, float f8) {
        if (f6 < f7) {
            return f7;
        }
        return f6 > f8 ? f8 : f6;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod transformationMethodF = getEmojiTextViewHelper().f(this.M);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    private g getEmojiTextViewHelper() {
        if (this.Q == null) {
            this.Q = new g(this);
        }
        return this.Q;
    }

    private boolean getTargetCheckedState() {
        return this.f1648z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((o0.b(this) ? 1.0f - this.f1648z : this.f1648z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f1628f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.S;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f1623a;
        Rect rectD = drawable2 != null ? s.d(drawable2) : s.f1852c;
        return ((((this.A - this.C) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    private boolean h(float f6, float f7) {
        if (this.f1623a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1623a.getPadding(this.S);
        int i6 = this.E;
        int i7 = this.f1643u;
        int i8 = i6 - i7;
        int i9 = (this.D + thumbOffset) - i7;
        int i10 = this.C + i9;
        Rect rect = this.S;
        return f6 > ((float) i9) && f6 < ((float) (((i10 + rect.left) + rect.right) + i7)) && f7 > ((float) i8) && f7 < ((float) (this.G + i7));
    }

    private Layout i(CharSequence charSequence) {
        TextPaint textPaint = this.I;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f1639q;
            if (string == null) {
                string = getResources().getString(i.h.f12265b);
            }
            r0.E0(this, string);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f1637o;
            if (string == null) {
                string = getResources().getString(i.h.f12266c);
            }
            r0.E0(this, string);
        }
    }

    private void o(int i6, int i7) {
        Typeface typeface;
        if (i6 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i6 != 2) {
            typeface = i6 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        n(typeface, i7);
    }

    private void p() {
        if (this.R == null && this.Q.b() && androidx.emoji2.text.e.k()) {
            androidx.emoji2.text.e eVarC = androidx.emoji2.text.e.c();
            int iG = eVarC.g();
            if (iG == 3 || iG == 0) {
                b bVar = new b(this);
                this.R = bVar;
                eVarC.v(bVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f1642t = 0;
        boolean targetCheckedState = true;
        boolean z5 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z5) {
            this.f1646x.computeCurrentVelocity(CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
            float xVelocity = this.f1646x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f1647y) {
                targetCheckedState = getTargetCheckedState();
            } else if (!o0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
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
        this.f1639q = charSequence;
        this.f1640r = g(charSequence);
        this.L = null;
        if (this.f1641s) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f1637o = charSequence;
        this.f1638p = g(charSequence);
        this.K = null;
        if (this.f1641s) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i6;
        int i7;
        Rect rect = this.S;
        int i8 = this.D;
        int i9 = this.E;
        int i10 = this.F;
        int i11 = this.G;
        int thumbOffset = getThumbOffset() + i8;
        Drawable drawable = this.f1623a;
        Rect rectD = drawable != null ? s.d(drawable) : s.f1852c;
        Drawable drawable2 = this.f1628f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i12 = rect.left;
            thumbOffset += i12;
            if (rectD != null) {
                int i13 = rectD.left;
                if (i13 > i12) {
                    i8 += i13 - i12;
                }
                int i14 = rectD.top;
                int i15 = rect.top;
                i6 = i14 > i15 ? (i14 - i15) + i9 : i9;
                int i16 = rectD.right;
                int i17 = rect.right;
                if (i16 > i17) {
                    i10 -= i16 - i17;
                }
                int i18 = rectD.bottom;
                int i19 = rect.bottom;
                if (i18 > i19) {
                    i7 = i11 - (i18 - i19);
                }
                this.f1628f.setBounds(i8, i6, i10, i7);
            } else {
                i6 = i9;
            }
            i7 = i11;
            this.f1628f.setBounds(i8, i6, i10, i7);
        }
        Drawable drawable3 = this.f1623a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i20 = thumbOffset - rect.left;
            int i21 = thumbOffset + this.C + rect.right;
            this.f1623a.setBounds(i20, i9, i21, i11);
            Drawable background = getBackground();
            if (background != null) {
                n4.a.l(background, i20, i9, i21, i11);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f6, float f7) {
        super.drawableHotspotChanged(f6, f7);
        Drawable drawable = this.f1623a;
        if (drawable != null) {
            n4.a.k(drawable, f6, f7);
        }
        Drawable drawable2 = this.f1628f;
        if (drawable2 != null) {
            n4.a.k(drawable2, f6, f7);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1623a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f1628f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!o0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1635m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (o0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1635m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f1641s;
    }

    public boolean getSplitTrack() {
        return this.f1636n;
    }

    public int getSwitchMinWidth() {
        return this.f1634l;
    }

    public int getSwitchPadding() {
        return this.f1635m;
    }

    public CharSequence getTextOff() {
        return this.f1639q;
    }

    public CharSequence getTextOn() {
        return this.f1637o;
    }

    public Drawable getThumbDrawable() {
        return this.f1623a;
    }

    protected final float getThumbPosition() {
        return this.f1648z;
    }

    public int getThumbTextPadding() {
        return this.f1633k;
    }

    public ColorStateList getThumbTintList() {
        return this.f1624b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f1625c;
    }

    public Drawable getTrackDrawable() {
        return this.f1628f;
    }

    public ColorStateList getTrackTintList() {
        return this.f1629g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f1630h;
    }

    void j() {
        setTextOnInternal(this.f1637o);
        setTextOffInternal(this.f1639q);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1623a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1628f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.N.end();
        this.N = null;
    }

    public void m(Context context, int i6) {
        h0 h0VarT = h0.t(context, i6, i.j.S2);
        ColorStateList colorStateListC = h0VarT.c(i.j.W2);
        if (colorStateListC != null) {
            this.J = colorStateListC;
        } else {
            this.J = getTextColors();
        }
        int iF = h0VarT.f(i.j.T2, 0);
        if (iF != 0) {
            float f6 = iF;
            if (f6 != this.I.getTextSize()) {
                this.I.setTextSize(f6);
                requestLayout();
            }
        }
        o(h0VarT.k(i.j.U2, -1), h0VarT.k(i.j.V2, -1));
        if (h0VarT.a(i.j.f12325h3, false)) {
            this.M = new m.a(getContext());
        } else {
            this.M = null;
        }
        setTextOnInternal(this.f1637o);
        setTextOffInternal(this.f1639q);
        h0VarT.x();
    }

    public void n(Typeface typeface, int i6) {
        if (i6 <= 0) {
            this.I.setFakeBoldText(false);
            this.I.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i6) : Typeface.create(typeface, i6);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i7 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i6;
            this.I.setFakeBoldText((i7 & 1) != 0);
            this.I.setTextSkewX((i7 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, V);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.S;
        Drawable drawable = this.f1628f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i6 = this.E;
        int i7 = this.G;
        int i8 = i6 + rect.top;
        int i9 = i7 - rect.bottom;
        Drawable drawable2 = this.f1623a;
        if (drawable != null) {
            if (!this.f1636n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectD = s.d(drawable2);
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
        Layout layout = getTargetCheckedState() ? this.K : this.L;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.J;
            if (colorStateList != null) {
                this.I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i8 + i9) / 2) - (layout.getHeight() / 2));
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
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f1637o : this.f1639q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int iMax;
        int width;
        int paddingLeft;
        int i10;
        int paddingTop;
        int height;
        super.onLayout(z5, i6, i7, i8, i9);
        int iMax2 = 0;
        if (this.f1623a != null) {
            Rect rect = this.S;
            Drawable drawable = this.f1628f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = s.d(this.f1623a);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (o0.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.A) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i10 = this.B;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.B;
            }
            this.D = paddingLeft;
            this.E = paddingTop;
            this.G = height;
            this.F = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i10 = this.B;
        paddingTop = paddingTop2 - (i10 / 2);
        height = i10 + paddingTop;
        this.D = paddingLeft;
        this.E = paddingTop;
        this.G = height;
        this.F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i6, int i7) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f1641s) {
            if (this.K == null) {
                this.K = i(this.f1638p);
            }
            if (this.L == null) {
                this.L = i(this.f1640r);
            }
        }
        Rect rect = this.S;
        Drawable drawable = this.f1623a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f1623a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f1623a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.C = Math.max(this.f1641s ? Math.max(this.K.getWidth(), this.L.getWidth()) + (this.f1633k * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f1628f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f1628f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f1623a;
        if (drawable3 != null) {
            Rect rectD = s.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.H ? Math.max(this.f1634l, (this.C * 2) + iMax + iMax2) : this.f1634l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A = iMax3;
        this.B = iMax4;
        super.onMeasure(i6, i7);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1637o : this.f1639q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f6;
        this.f1646x.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            if (isEnabled() && h(x5, y5)) {
                this.f1642t = 1;
                this.f1644v = x5;
                this.f1645w = y5;
            }
        } else if (actionMasked == 1) {
            if (this.f1642t == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f1642t = 0;
            this.f1646x.clear();
        } else if (actionMasked == 2) {
            int i6 = this.f1642t;
            if (i6 == 1) {
                float x6 = motionEvent.getX();
                float y6 = motionEvent.getY();
                if (Math.abs(x6 - this.f1644v) > this.f1643u || Math.abs(y6 - this.f1645w) > this.f1643u) {
                    this.f1642t = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f1644v = x6;
                    this.f1645w = y6;
                    return true;
                }
            } else if (i6 == 2) {
                float x7 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f7 = x7 - this.f1644v;
                if (thumbScrollRange != 0) {
                    f6 = f7 / thumbScrollRange;
                } else {
                    f6 = f7 > 0.0f ? 1.0f : -1.0f;
                }
                if (o0.b(this)) {
                    f6 = -f6;
                }
                float f8 = f(this.f1648z + f6, 0.0f, 1.0f);
                if (f8 != this.f1648z) {
                    this.f1644v = x7;
                    setThumbPosition(f8);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f1642t == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f1642t = 0;
            this.f1646x.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        super.setChecked(z5);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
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

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().e(z5);
        setTextOnInternal(this.f1637o);
        setTextOffInternal(this.f1639q);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z5) {
        this.H = z5;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z5) {
        if (this.f1641s != z5) {
            this.f1641s = z5;
            requestLayout();
            if (z5) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z5) {
        this.f1636n = z5;
        invalidate();
    }

    public void setSwitchMinWidth(int i6) {
        this.f1634l = i6;
        requestLayout();
    }

    public void setSwitchPadding(int i6) {
        this.f1635m = i6;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.I.getTypeface() == null || this.I.getTypeface().equals(typeface)) && (this.I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.I.setTypeface(typeface);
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
        Drawable drawable2 = this.f1623a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1623a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f6) {
        this.f1648z = f6;
        invalidate();
    }

    public void setThumbResource(int i6) {
        setThumbDrawable(j.a.b(getContext(), i6));
    }

    public void setThumbTextPadding(int i6) {
        this.f1633k = i6;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f1624b = colorStateList;
        this.f1626d = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f1625c = mode;
        this.f1627e = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1628f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1628f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i6) {
        setTrackDrawable(j.a.b(getContext(), i6));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f1629g = colorStateList;
        this.f1631i = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f1630h = mode;
        this.f1632j = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1623a || drawable == this.f1628f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1624b = null;
        this.f1625c = null;
        this.f1626d = false;
        this.f1627e = false;
        this.f1629g = null;
        this.f1630h = null;
        this.f1631i = false;
        this.f1632j = false;
        this.f1646x = VelocityTracker.obtain();
        this.H = true;
        this.S = new Rect();
        c0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        h0 h0VarV = h0.v(context, attributeSet, i.j.D2, i6, 0);
        r0.l0(this, context, i.j.D2, attributeSet, h0VarV.r(), i6, 0);
        Drawable drawableG = h0VarV.g(i.j.G2);
        this.f1623a = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = h0VarV.g(i.j.P2);
        this.f1628f = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        setTextOnInternal(h0VarV.p(i.j.E2));
        setTextOffInternal(h0VarV.p(i.j.F2));
        this.f1641s = h0VarV.a(i.j.H2, true);
        this.f1633k = h0VarV.f(i.j.M2, 0);
        this.f1634l = h0VarV.f(i.j.J2, 0);
        this.f1635m = h0VarV.f(i.j.K2, 0);
        this.f1636n = h0VarV.a(i.j.I2, false);
        ColorStateList colorStateListC = h0VarV.c(i.j.N2);
        if (colorStateListC != null) {
            this.f1624b = colorStateListC;
            this.f1626d = true;
        }
        PorterDuff.Mode modeE = s.e(h0VarV.k(i.j.O2, -1), null);
        if (this.f1625c != modeE) {
            this.f1625c = modeE;
            this.f1627e = true;
        }
        if (this.f1626d || this.f1627e) {
            b();
        }
        ColorStateList colorStateListC2 = h0VarV.c(i.j.Q2);
        if (colorStateListC2 != null) {
            this.f1629g = colorStateListC2;
            this.f1631i = true;
        }
        PorterDuff.Mode modeE2 = s.e(h0VarV.k(i.j.R2, -1), null);
        if (this.f1630h != modeE2) {
            this.f1630h = modeE2;
            this.f1632j = true;
        }
        if (this.f1631i || this.f1632j) {
            c();
        }
        int iN = h0VarV.n(i.j.L2, 0);
        if (iN != 0) {
            m(context, iN);
        }
        o oVar = new o(this);
        this.O = oVar;
        oVar.m(attributeSet, i6);
        h0VarV.x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1643u = viewConfiguration.getScaledTouchSlop();
        this.f1647y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i6);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
