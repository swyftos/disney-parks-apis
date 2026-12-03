package androidx.media3.ui;

import N0.C0574a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.ui.C0907b;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: androidx.media3.ui.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultTimeBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0907b extends View implements G {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f11656A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f11657B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f11658C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Rect f11659D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ValueAnimator f11660E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f11661F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f11662G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f11663H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f11664I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f11665J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f11666V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private long f11667W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f11668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f11669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f11670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f11671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f11672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f11673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f11674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f11675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f11676i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f11677i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f11678j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private long[] f11679j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Drawable f11680k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean[] f11681k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f11683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f11684n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f11685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f11686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f11688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f11689s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f11690t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final StringBuilder f11691u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Formatter f11692v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f11693w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArraySet<G.a> f11694x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Point f11695y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f11696z;

    public C0907b(Context context, AttributeSet attributeSet, int i5, AttributeSet attributeSet2, int i6) {
        super(context, attributeSet, i5);
        this.f11668a = new Rect();
        this.f11669b = new Rect();
        this.f11670c = new Rect();
        this.f11671d = new Rect();
        Paint paint = new Paint();
        this.f11672e = paint;
        Paint paint2 = new Paint();
        this.f11673f = paint2;
        Paint paint3 = new Paint();
        this.f11674g = paint3;
        Paint paint4 = new Paint();
        this.f11675h = paint4;
        Paint paint5 = new Paint();
        this.f11676i = paint5;
        Paint paint6 = new Paint();
        this.f11678j = paint6;
        paint6.setAntiAlias(true);
        this.f11694x = new CopyOnWriteArraySet<>();
        this.f11695y = new Point();
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f11696z = f5;
        this.f11690t = e(f5, -50);
        int iE = e(f5, 4);
        int iE2 = e(f5, 26);
        int iE3 = e(f5, 4);
        int iE4 = e(f5, 12);
        int iE5 = e(f5, 0);
        int iE6 = e(f5, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.DefaultTimeBar, i5, i6);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                this.f11680k = drawable;
                if (drawable != null) {
                    o(drawable);
                    iE2 = Math.max(drawable.getMinimumHeight(), iE2);
                }
                this.f11682l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, iE);
                this.f11683m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, iE2);
                this.f11684n = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_bar_gravity, 0);
                this.f11685o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, iE3);
                this.f11686p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, iE4);
                this.f11687q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, iE5);
                this.f11688r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, iE6);
                int i7 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i8 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, -1);
                int i9 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, -855638017);
                int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i7);
                paint6.setColor(i8);
                paint2.setColor(i9);
                paint3.setColor(i10);
                paint4.setColor(i11);
                paint5.setColor(i12);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f11682l = iE;
            this.f11683m = iE2;
            this.f11684n = 0;
            this.f11685o = iE3;
            this.f11686p = iE4;
            this.f11687q = iE5;
            this.f11688r = iE6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f11680k = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f11691u = sb;
        this.f11692v = new Formatter(sb, Locale.getDefault());
        this.f11693w = new Runnable() { // from class: N1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f3145a.u(false);
            }
        };
        Drawable drawable2 = this.f11680k;
        if (drawable2 != null) {
            this.f11689s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f11689s = (Math.max(this.f11687q, Math.max(this.f11686p, this.f11688r)) + 1) / 2;
        }
        this.f11661F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f11660E = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: N1.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C0907b.c(this.f3146a, valueAnimator2);
            }
        });
        this.f11665J = -9223372036854775807L;
        this.f11657B = -9223372036854775807L;
        this.f11656A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static /* synthetic */ void c(C0907b c0907b, ValueAnimator valueAnimator) {
        c0907b.getClass();
        c0907b.f11661F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c0907b.invalidate(c0907b.f11668a);
    }

    private static int e(float f5, int i5) {
        return (int) ((i5 * f5) + 0.5f);
    }

    private void f(Canvas canvas) {
        int i5;
        if (this.f11665J <= 0) {
            return;
        }
        Rect rect = this.f11671d;
        int iO = N0.G.o(rect.right, rect.left, this.f11669b.right);
        int iCenterY = this.f11671d.centerY();
        Drawable drawable = this.f11680k;
        if (drawable == null) {
            if (this.f11663H || isFocused()) {
                i5 = this.f11688r;
            } else {
                i5 = isEnabled() ? this.f11686p : this.f11687q;
            }
            canvas.drawCircle(iO, iCenterY, (int) ((i5 * this.f11661F) / 2.0f), this.f11678j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f11661F)) / 2;
        int intrinsicHeight = ((int) (this.f11680k.getIntrinsicHeight() * this.f11661F)) / 2;
        this.f11680k.setBounds(iO - intrinsicWidth, iCenterY - intrinsicHeight, iO + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f11680k.draw(canvas);
    }

    private void g(Canvas canvas) {
        int iHeight = this.f11669b.height();
        int iCenterY = this.f11669b.centerY() - (iHeight / 2);
        int i5 = iHeight + iCenterY;
        if (this.f11665J <= 0) {
            Rect rect = this.f11669b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i5, this.f11674g);
            return;
        }
        Rect rect2 = this.f11670c;
        int i6 = rect2.left;
        int i7 = rect2.right;
        int iMax = Math.max(Math.max(this.f11669b.left, i7), this.f11671d.right);
        int i8 = this.f11669b.right;
        if (iMax < i8) {
            canvas.drawRect(iMax, iCenterY, i8, i5, this.f11674g);
        }
        int iMax2 = Math.max(i6, this.f11671d.right);
        if (i7 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i7, i5, this.f11673f);
        }
        if (this.f11671d.width() > 0) {
            Rect rect3 = this.f11671d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i5, this.f11672e);
        }
        if (this.f11677i0 == 0) {
            return;
        }
        long[] jArr = (long[]) C0574a.e(this.f11679j0);
        boolean[] zArr = (boolean[]) C0574a.e(this.f11681k0);
        int i9 = this.f11685o / 2;
        for (int i10 = 0; i10 < this.f11677i0; i10++) {
            int iWidth = ((int) ((((long) this.f11669b.width()) * N0.G.p(jArr[i10], 0L, this.f11665J)) / this.f11665J)) - i9;
            Rect rect4 = this.f11669b;
            int iMin = rect4.left + Math.min(rect4.width() - this.f11685o, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f11685o, i5, zArr[i10] ? this.f11676i : this.f11675h);
        }
    }

    private long getPositionIncrement() {
        long j5 = this.f11657B;
        if (j5 != -9223372036854775807L) {
            return j5;
        }
        long j6 = this.f11665J;
        if (j6 == -9223372036854775807L) {
            return 0L;
        }
        return j6 / ((long) this.f11656A);
    }

    private String getProgressText() {
        return N0.G.k0(this.f11691u, this.f11692v, this.f11666V);
    }

    private long getScrubberPosition() {
        if (this.f11669b.width() <= 0 || this.f11665J == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f11671d.width()) * this.f11665J) / ((long) this.f11669b.width());
    }

    private boolean j(float f5, float f6) {
        return this.f11668a.contains((int) f5, (int) f6);
    }

    private void k(float f5) {
        Rect rect = this.f11671d;
        Rect rect2 = this.f11669b;
        rect.right = N0.G.o((int) f5, rect2.left, rect2.right);
    }

    private static int l(float f5, int i5) {
        return (int) (i5 / f5);
    }

    private Point m(MotionEvent motionEvent) {
        this.f11695y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f11695y;
    }

    private boolean n(long j5) {
        long j6 = this.f11665J;
        if (j6 <= 0) {
            return false;
        }
        long j7 = this.f11663H ? this.f11664I : this.f11666V;
        long jP = N0.G.p(j7 + j5, 0L, j6);
        if (jP == j7) {
            return false;
        }
        if (this.f11663H) {
            x(jP);
        } else {
            t(jP);
        }
        v();
        return true;
    }

    private boolean o(Drawable drawable) {
        return N0.G.f3052a >= 23 && p(drawable, getLayoutDirection());
    }

    private static boolean p(Drawable drawable, int i5) {
        return N0.G.f3052a >= 23 && drawable.setLayoutDirection(i5);
    }

    private void q(int i5, int i6) {
        Rect rect = this.f11659D;
        if (rect != null && rect.width() == i5 && this.f11659D.height() == i6) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i5, i6);
        this.f11659D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void t(long j5) {
        this.f11664I = j5;
        this.f11663H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<G.a> it = this.f11694x.iterator();
        while (it.hasNext()) {
            it.next().B(this, j5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(boolean z4) {
        removeCallbacks(this.f11693w);
        this.f11663H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<G.a> it = this.f11694x.iterator();
        while (it.hasNext()) {
            it.next().G(this, this.f11664I, z4);
        }
    }

    private void v() {
        this.f11670c.set(this.f11669b);
        this.f11671d.set(this.f11669b);
        long j5 = this.f11663H ? this.f11664I : this.f11666V;
        if (this.f11665J > 0) {
            int iWidth = (int) ((((long) this.f11669b.width()) * this.f11667W) / this.f11665J);
            Rect rect = this.f11670c;
            Rect rect2 = this.f11669b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f11669b.width()) * j5) / this.f11665J);
            Rect rect3 = this.f11671d;
            Rect rect4 = this.f11669b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f11670c;
            int i5 = this.f11669b.left;
            rect5.right = i5;
            this.f11671d.right = i5;
        }
        invalidate(this.f11668a);
    }

    private void w() {
        Drawable drawable = this.f11680k;
        if (drawable != null && drawable.isStateful() && this.f11680k.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void x(long j5) {
        if (this.f11664I == j5) {
            return;
        }
        this.f11664I = j5;
        Iterator<G.a> it = this.f11694x.iterator();
        while (it.hasNext()) {
            it.next().E(this, j5);
        }
    }

    @Override // androidx.media3.ui.G
    public void a(G.a aVar) {
        C0574a.e(aVar);
        this.f11694x.add(aVar);
    }

    @Override // androidx.media3.ui.G
    public void b(long[] jArr, boolean[] zArr, int i5) {
        C0574a.a(i5 == 0 || !(jArr == null || zArr == null));
        this.f11677i0 = i5;
        this.f11679j0 = jArr;
        this.f11681k0 = zArr;
        v();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        w();
    }

    @Override // androidx.media3.ui.G
    public long getPreferredUpdateDelay() {
        int iL = l(this.f11696z, this.f11669b.width());
        if (iL == 0) {
            return Long.MAX_VALUE;
        }
        long j5 = this.f11665J;
        if (j5 == 0 || j5 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j5 / ((long) iL);
    }

    public void h(long j5) {
        if (this.f11660E.isStarted()) {
            this.f11660E.cancel();
        }
        this.f11660E.setFloatValues(this.f11661F, 0.0f);
        this.f11660E.setDuration(j5);
        this.f11660E.start();
    }

    public void i(boolean z4) {
        if (this.f11660E.isStarted()) {
            this.f11660E.cancel();
        }
        this.f11662G = z4;
        this.f11661F = 0.0f;
        invalidate(this.f11668a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f11680k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        g(canvas);
        f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z4, int i5, Rect rect) {
        super.onFocusChanged(z4, i5, rect);
        if (!this.f11663H || z4) {
            return;
        }
        u(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f11665J <= 0) {
            return;
        }
        if (N0.G.f3052a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i5 != 66) {
                switch (i5) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f11693w);
                            postDelayed(this.f11693w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f11693w);
                            postDelayed(this.f11693w, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f11663H) {
                            u(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f11663H) {
                u(false);
                return true;
            }
        }
        return super.onKeyDown(i5, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        int paddingBottom;
        int iMax;
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i9 - getPaddingRight();
        int i11 = this.f11662G ? 0 : this.f11689s;
        if (this.f11684n == 1) {
            paddingBottom = (i10 - getPaddingBottom()) - this.f11683m;
            int paddingBottom2 = i10 - getPaddingBottom();
            int i12 = this.f11682l;
            iMax = (paddingBottom2 - i12) - Math.max(i11 - (i12 / 2), 0);
        } else {
            paddingBottom = (i10 - this.f11683m) / 2;
            iMax = (i10 - this.f11682l) / 2;
        }
        this.f11668a.set(paddingLeft, paddingBottom, paddingRight, this.f11683m + paddingBottom);
        Rect rect = this.f11669b;
        Rect rect2 = this.f11668a;
        rect.set(rect2.left + i11, iMax, rect2.right - i11, this.f11682l + iMax);
        if (N0.G.f3052a >= 29) {
            q(i9, i10);
        }
        v();
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode == 0) {
            size = this.f11683m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f11683m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i5), size);
        w();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i5) {
        Drawable drawable = this.f11680k;
        if (drawable == null || !p(drawable, i5)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f11665J > 0) {
            Point pointM = m(motionEvent);
            int i5 = pointM.x;
            int i6 = pointM.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f5 = i5;
                if (j(f5, i6)) {
                    k(f5);
                    t(getScrubberPosition());
                    v();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f11663H) {
                    u(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f11663H) {
                        u(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f11663H) {
                if (i6 < this.f11690t) {
                    int i7 = this.f11658C;
                    k(i7 + ((i5 - i7) / 3));
                } else {
                    this.f11658C = i5;
                    k(i5);
                }
                x(getScrubberPosition());
                v();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i5, Bundle bundle) {
        if (super.performAccessibilityAction(i5, bundle)) {
            return true;
        }
        if (this.f11665J <= 0) {
            return false;
        }
        if (i5 == 8192) {
            if (n(-getPositionIncrement())) {
                u(false);
            }
        } else {
            if (i5 != 4096) {
                return false;
            }
            if (n(getPositionIncrement())) {
                u(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void r() {
        if (this.f11660E.isStarted()) {
            this.f11660E.cancel();
        }
        this.f11662G = false;
        this.f11661F = 1.0f;
        invalidate(this.f11668a);
    }

    public void s(long j5) {
        if (this.f11660E.isStarted()) {
            this.f11660E.cancel();
        }
        this.f11662G = false;
        this.f11660E.setFloatValues(this.f11661F, 1.0f);
        this.f11660E.setDuration(j5);
        this.f11660E.start();
    }

    public void setAdMarkerColor(int i5) {
        this.f11675h.setColor(i5);
        invalidate(this.f11668a);
    }

    public void setBufferedColor(int i5) {
        this.f11673f.setColor(i5);
        invalidate(this.f11668a);
    }

    @Override // androidx.media3.ui.G
    public void setBufferedPosition(long j5) {
        if (this.f11667W == j5) {
            return;
        }
        this.f11667W = j5;
        v();
    }

    @Override // androidx.media3.ui.G
    public void setDuration(long j5) {
        if (this.f11665J == j5) {
            return;
        }
        this.f11665J = j5;
        if (this.f11663H && j5 == -9223372036854775807L) {
            u(true);
        }
        v();
    }

    @Override // android.view.View, androidx.media3.ui.G
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        if (!this.f11663H || z4) {
            return;
        }
        u(true);
    }

    public void setKeyCountIncrement(int i5) {
        C0574a.a(i5 > 0);
        this.f11656A = i5;
        this.f11657B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j5) {
        C0574a.a(j5 > 0);
        this.f11656A = -1;
        this.f11657B = j5;
    }

    public void setPlayedAdMarkerColor(int i5) {
        this.f11676i.setColor(i5);
        invalidate(this.f11668a);
    }

    public void setPlayedColor(int i5) {
        this.f11672e.setColor(i5);
        invalidate(this.f11668a);
    }

    @Override // androidx.media3.ui.G
    public void setPosition(long j5) {
        if (this.f11666V == j5) {
            return;
        }
        this.f11666V = j5;
        setContentDescription(getProgressText());
        v();
    }

    public void setScrubberColor(int i5) {
        this.f11678j.setColor(i5);
        invalidate(this.f11668a);
    }

    public void setUnplayedColor(int i5) {
        this.f11674g.setColor(i5);
        invalidate(this.f11668a);
    }
}
