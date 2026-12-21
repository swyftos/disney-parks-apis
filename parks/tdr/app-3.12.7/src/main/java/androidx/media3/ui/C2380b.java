package androidx.media3.ui;

import M0.C1466a;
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
import androidx.media3.ui.C2380b;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: androidx.media3.ui.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultTimeBar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2380b extends View implements G {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f21008A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f21009B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f21010C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Rect f21011D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ValueAnimator f21012E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21013F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f21014G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f21015H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f21016I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f21017J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f21018V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private long f21019W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f21020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f21021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f21022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f21023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f21024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f21025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f21026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f21027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f21028i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f21029i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f21030j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private long[] f21031j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Drawable f21032k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean[] f21033k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f21034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f21035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f21036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f21037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f21038p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f21039q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f21040r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f21041s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f21042t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final StringBuilder f21043u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Formatter f21044v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f21045w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArraySet<G.a> f21046x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Point f21047y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f21048z;

    public C2380b(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f21020a = new Rect();
        this.f21021b = new Rect();
        this.f21022c = new Rect();
        this.f21023d = new Rect();
        Paint paint = new Paint();
        this.f21024e = paint;
        Paint paint2 = new Paint();
        this.f21025f = paint2;
        Paint paint3 = new Paint();
        this.f21026g = paint3;
        Paint paint4 = new Paint();
        this.f21027h = paint4;
        Paint paint5 = new Paint();
        this.f21028i = paint5;
        Paint paint6 = new Paint();
        this.f21030j = paint6;
        paint6.setAntiAlias(true);
        this.f21046x = new CopyOnWriteArraySet<>();
        this.f21047y = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f21048z = f10;
        this.f21042t = e(f10, -50);
        int iE = e(f10, 4);
        int iE2 = e(f10, 26);
        int iE3 = e(f10, 4);
        int iE4 = e(f10, 12);
        int iE5 = e(f10, 0);
        int iE6 = e(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.DefaultTimeBar, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                this.f21032k = drawable;
                if (drawable != null) {
                    o(drawable);
                    iE2 = Math.max(drawable.getMinimumHeight(), iE2);
                }
                this.f21034l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, iE);
                this.f21035m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, iE2);
                this.f21036n = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_bar_gravity, 0);
                this.f21037o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, iE3);
                this.f21038p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, iE4);
                this.f21039q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, iE5);
                this.f21040r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, iE6);
                int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, -855638017);
                int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i17 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f21034l = iE;
            this.f21035m = iE2;
            this.f21036n = 0;
            this.f21037o = iE3;
            this.f21038p = iE4;
            this.f21039q = iE5;
            this.f21040r = iE6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f21032k = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f21043u = sb2;
        this.f21044v = new Formatter(sb2, Locale.getDefault());
        this.f21045w = new Runnable() { // from class: M1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f7492a.u(false);
            }
        };
        Drawable drawable2 = this.f21032k;
        if (drawable2 != null) {
            this.f21041s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f21041s = (Math.max(this.f21039q, Math.max(this.f21038p, this.f21040r)) + 1) / 2;
        }
        this.f21013F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f21012E = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: M1.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C2380b.c(this.f7493a, valueAnimator2);
            }
        });
        this.f21017J = -9223372036854775807L;
        this.f21009B = -9223372036854775807L;
        this.f21008A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static /* synthetic */ void c(C2380b c2380b, ValueAnimator valueAnimator) {
        c2380b.getClass();
        c2380b.f21013F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c2380b.invalidate(c2380b.f21020a);
    }

    private static int e(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private void f(Canvas canvas) {
        int i10;
        if (this.f21017J <= 0) {
            return;
        }
        Rect rect = this.f21023d;
        int iO = M0.G.o(rect.right, rect.left, this.f21021b.right);
        int iCenterY = this.f21023d.centerY();
        Drawable drawable = this.f21032k;
        if (drawable == null) {
            if (this.f21015H || isFocused()) {
                i10 = this.f21040r;
            } else {
                i10 = isEnabled() ? this.f21038p : this.f21039q;
            }
            canvas.drawCircle(iO, iCenterY, (int) ((i10 * this.f21013F) / 2.0f), this.f21030j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f21013F)) / 2;
        int intrinsicHeight = ((int) (this.f21032k.getIntrinsicHeight() * this.f21013F)) / 2;
        this.f21032k.setBounds(iO - intrinsicWidth, iCenterY - intrinsicHeight, iO + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f21032k.draw(canvas);
    }

    private void g(Canvas canvas) {
        int iHeight = this.f21021b.height();
        int iCenterY = this.f21021b.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.f21017J <= 0) {
            Rect rect = this.f21021b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f21026g);
            return;
        }
        Rect rect2 = this.f21022c;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f21021b.left, i12), this.f21023d.right);
        int i13 = this.f21021b.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f21026g);
        }
        int iMax2 = Math.max(i11, this.f21023d.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f21025f);
        }
        if (this.f21023d.width() > 0) {
            Rect rect3 = this.f21023d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f21024e);
        }
        if (this.f21029i0 == 0) {
            return;
        }
        long[] jArr = (long[]) C1466a.e(this.f21031j0);
        boolean[] zArr = (boolean[]) C1466a.e(this.f21033k0);
        int i14 = this.f21037o / 2;
        for (int i15 = 0; i15 < this.f21029i0; i15++) {
            int iWidth = ((int) ((((long) this.f21021b.width()) * M0.G.p(jArr[i15], 0L, this.f21017J)) / this.f21017J)) - i14;
            Rect rect4 = this.f21021b;
            int iMin = rect4.left + Math.min(rect4.width() - this.f21037o, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f21037o, i10, zArr[i15] ? this.f21028i : this.f21027h);
        }
    }

    private long getPositionIncrement() {
        long j10 = this.f21009B;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.f21017J;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.f21008A);
    }

    private String getProgressText() {
        return M0.G.k0(this.f21043u, this.f21044v, this.f21018V);
    }

    private long getScrubberPosition() {
        if (this.f21021b.width() <= 0 || this.f21017J == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f21023d.width()) * this.f21017J) / ((long) this.f21021b.width());
    }

    private boolean j(float f10, float f11) {
        return this.f21020a.contains((int) f10, (int) f11);
    }

    private void k(float f10) {
        Rect rect = this.f21023d;
        Rect rect2 = this.f21021b;
        rect.right = M0.G.o((int) f10, rect2.left, rect2.right);
    }

    private static int l(float f10, int i10) {
        return (int) (i10 / f10);
    }

    private Point m(MotionEvent motionEvent) {
        this.f21047y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f21047y;
    }

    private boolean n(long j10) {
        long j11 = this.f21017J;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.f21015H ? this.f21016I : this.f21018V;
        long jP = M0.G.p(j12 + j10, 0L, j11);
        if (jP == j12) {
            return false;
        }
        if (this.f21015H) {
            x(jP);
        } else {
            t(jP);
        }
        v();
        return true;
    }

    private boolean o(Drawable drawable) {
        return M0.G.f7399a >= 23 && p(drawable, getLayoutDirection());
    }

    private static boolean p(Drawable drawable, int i10) {
        return M0.G.f7399a >= 23 && drawable.setLayoutDirection(i10);
    }

    private void q(int i10, int i11) {
        Rect rect = this.f21011D;
        if (rect != null && rect.width() == i10 && this.f21011D.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.f21011D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void t(long j10) {
        this.f21016I = j10;
        this.f21015H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<G.a> it = this.f21046x.iterator();
        while (it.hasNext()) {
            it.next().A(this, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(boolean z10) {
        removeCallbacks(this.f21045w);
        this.f21015H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<G.a> it = this.f21046x.iterator();
        while (it.hasNext()) {
            it.next().D(this, this.f21016I, z10);
        }
    }

    private void v() {
        this.f21022c.set(this.f21021b);
        this.f21023d.set(this.f21021b);
        long j10 = this.f21015H ? this.f21016I : this.f21018V;
        if (this.f21017J > 0) {
            int iWidth = (int) ((((long) this.f21021b.width()) * this.f21019W) / this.f21017J);
            Rect rect = this.f21022c;
            Rect rect2 = this.f21021b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f21021b.width()) * j10) / this.f21017J);
            Rect rect3 = this.f21023d;
            Rect rect4 = this.f21021b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f21022c;
            int i10 = this.f21021b.left;
            rect5.right = i10;
            this.f21023d.right = i10;
        }
        invalidate(this.f21020a);
    }

    private void w() {
        Drawable drawable = this.f21032k;
        if (drawable != null && drawable.isStateful() && this.f21032k.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void x(long j10) {
        if (this.f21016I == j10) {
            return;
        }
        this.f21016I = j10;
        Iterator<G.a> it = this.f21046x.iterator();
        while (it.hasNext()) {
            it.next().C(this, j10);
        }
    }

    @Override // androidx.media3.ui.G
    public void a(G.a aVar) {
        C1466a.e(aVar);
        this.f21046x.add(aVar);
    }

    @Override // androidx.media3.ui.G
    public void b(long[] jArr, boolean[] zArr, int i10) {
        C1466a.a(i10 == 0 || !(jArr == null || zArr == null));
        this.f21029i0 = i10;
        this.f21031j0 = jArr;
        this.f21033k0 = zArr;
        v();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        w();
    }

    @Override // androidx.media3.ui.G
    public long getPreferredUpdateDelay() {
        int iL = l(this.f21048z, this.f21021b.width());
        if (iL == 0) {
            return Long.MAX_VALUE;
        }
        long j10 = this.f21017J;
        if (j10 == 0 || j10 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j10 / ((long) iL);
    }

    public void h(long j10) {
        if (this.f21012E.isStarted()) {
            this.f21012E.cancel();
        }
        this.f21012E.setFloatValues(this.f21013F, 0.0f);
        this.f21012E.setDuration(j10);
        this.f21012E.start();
    }

    public void i(boolean z10) {
        if (this.f21012E.isStarted()) {
            this.f21012E.cancel();
        }
        this.f21014G = z10;
        this.f21013F = 0.0f;
        invalidate(this.f21020a);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f21032k;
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
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.f21015H || z10) {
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
        if (this.f21017J <= 0) {
            return;
        }
        if (M0.G.f7399a >= 21) {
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
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f21045w);
                            postDelayed(this.f21045w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (n(positionIncrement)) {
                            removeCallbacks(this.f21045w);
                            postDelayed(this.f21045w, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f21015H) {
                            u(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f21015H) {
                u(false);
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.f21014G ? 0 : this.f21041s;
        if (this.f21036n == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f21035m;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f21034l;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f21035m) / 2;
            iMax = (i15 - this.f21034l) / 2;
        }
        this.f21020a.set(paddingLeft, paddingBottom, paddingRight, this.f21035m + paddingBottom);
        Rect rect = this.f21021b;
        Rect rect2 = this.f21020a;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f21034l + iMax);
        if (M0.G.f7399a >= 29) {
            q(i14, i15);
        }
        v();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f21035m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f21035m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        w();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f21032k;
        if (drawable == null || !p(drawable, i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f21017J > 0) {
            Point pointM = m(motionEvent);
            int i10 = pointM.x;
            int i11 = pointM.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f10 = i10;
                if (j(f10, i11)) {
                    k(f10);
                    t(getScrubberPosition());
                    v();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f21015H) {
                    u(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f21015H) {
                        u(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f21015H) {
                if (i11 < this.f21042t) {
                    int i12 = this.f21010C;
                    k(i12 + ((i10 - i12) / 3));
                } else {
                    this.f21010C = i10;
                    k(i10);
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
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.f21017J <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (n(-getPositionIncrement())) {
                u(false);
            }
        } else {
            if (i10 != 4096) {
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
        if (this.f21012E.isStarted()) {
            this.f21012E.cancel();
        }
        this.f21014G = false;
        this.f21013F = 1.0f;
        invalidate(this.f21020a);
    }

    public void s(long j10) {
        if (this.f21012E.isStarted()) {
            this.f21012E.cancel();
        }
        this.f21014G = false;
        this.f21012E.setFloatValues(this.f21013F, 1.0f);
        this.f21012E.setDuration(j10);
        this.f21012E.start();
    }

    public void setAdMarkerColor(int i10) {
        this.f21027h.setColor(i10);
        invalidate(this.f21020a);
    }

    public void setBufferedColor(int i10) {
        this.f21025f.setColor(i10);
        invalidate(this.f21020a);
    }

    @Override // androidx.media3.ui.G
    public void setBufferedPosition(long j10) {
        if (this.f21019W == j10) {
            return;
        }
        this.f21019W = j10;
        v();
    }

    @Override // androidx.media3.ui.G
    public void setDuration(long j10) {
        if (this.f21017J == j10) {
            return;
        }
        this.f21017J = j10;
        if (this.f21015H && j10 == -9223372036854775807L) {
            u(true);
        }
        v();
    }

    @Override // android.view.View, androidx.media3.ui.G
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.f21015H || z10) {
            return;
        }
        u(true);
    }

    public void setKeyCountIncrement(int i10) {
        C1466a.a(i10 > 0);
        this.f21008A = i10;
        this.f21009B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j10) {
        C1466a.a(j10 > 0);
        this.f21008A = -1;
        this.f21009B = j10;
    }

    public void setPlayedAdMarkerColor(int i10) {
        this.f21028i.setColor(i10);
        invalidate(this.f21020a);
    }

    public void setPlayedColor(int i10) {
        this.f21024e.setColor(i10);
        invalidate(this.f21020a);
    }

    @Override // androidx.media3.ui.G
    public void setPosition(long j10) {
        if (this.f21018V == j10) {
            return;
        }
        this.f21018V = j10;
        setContentDescription(getProgressText());
        v();
    }

    public void setScrubberColor(int i10) {
        this.f21030j.setColor(i10);
        invalidate(this.f21020a);
    }

    public void setUnplayedColor(int i10) {
        this.f21026g.setColor(i10);
        invalidate(this.f21020a);
    }
}
