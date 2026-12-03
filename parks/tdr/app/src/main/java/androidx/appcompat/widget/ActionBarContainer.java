package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f6499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f6500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f6501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f6502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f6503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f6504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f6505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f6506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6507j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Ta.Q.o0(this, new C0775b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBar);
        this.f6502e = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_background);
        this.f6503f = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundStacked);
        this.f6507j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_height, -1);
        boolean z4 = true;
        if (getId() == R$id.split_action_bar) {
            this.f6505h = true;
            this.f6504g = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f6505h ? this.f6502e != null || this.f6503f != null : this.f6504g != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6502e;
        if (drawable != null && drawable.isStateful()) {
            this.f6502e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f6503f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f6503f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f6504g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f6504g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f6499b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f6502e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f6503f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f6504g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f6500c = findViewById(R$id.action_bar);
        this.f6501d = findViewById(R$id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f6498a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        Drawable drawable;
        super.onLayout(z4, i5, i6, i7, i8);
        View view = this.f6499b;
        boolean z5 = true;
        boolean z6 = false;
        boolean z7 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i9 = layoutParams.bottomMargin;
            view.layout(i5, measuredHeight2 - i9, i7, measuredHeight - i9);
        }
        if (this.f6505h) {
            Drawable drawable2 = this.f6504g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z5 = z6;
            }
        } else {
            if (this.f6502e != null) {
                if (this.f6500c.getVisibility() == 0) {
                    this.f6502e.setBounds(this.f6500c.getLeft(), this.f6500c.getTop(), this.f6500c.getRight(), this.f6500c.getBottom());
                } else {
                    View view2 = this.f6501d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f6502e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f6502e.setBounds(this.f6501d.getLeft(), this.f6501d.getTop(), this.f6501d.getRight(), this.f6501d.getBottom());
                    }
                }
                z6 = true;
            }
            this.f6506i = z7;
            if (!z7 || (drawable = this.f6503f) == null) {
                z5 = z6;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i5, int i6) {
        int iA;
        int i7;
        if (this.f6500c == null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE && (i7 = this.f6507j) >= 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i7, View.MeasureSpec.getSize(i6)), Integer.MIN_VALUE);
        }
        super.onMeasure(i5, i6);
        if (this.f6500c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        View view = this.f6499b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f6500c)) {
            iA = !b(this.f6501d) ? a(this.f6501d) : 0;
        } else {
            iA = a(this.f6500c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f6499b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i6) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f6502e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f6502e);
        }
        this.f6502e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f6500c;
            if (view != null) {
                this.f6502e.setBounds(view.getLeft(), this.f6500c.getTop(), this.f6500c.getRight(), this.f6500c.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f6505h ? !(this.f6502e != null || this.f6503f != null) : this.f6504g == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f6504g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f6504g);
        }
        this.f6504g = drawable;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f6505h && (drawable2 = this.f6504g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f6505h ? !(this.f6502e != null || this.f6503f != null) : this.f6504g == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f6503f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f6503f);
        }
        this.f6503f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f6506i && (drawable2 = this.f6503f) != null) {
                drawable2.setBounds(this.f6499b.getLeft(), this.f6499b.getTop(), this.f6499b.getRight(), this.f6499b.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f6505h ? !(this.f6502e != null || this.f6503f != null) : this.f6504g == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(Q q5) {
        View view = this.f6499b;
        if (view != null) {
            removeView(view);
        }
        this.f6499b = q5;
        if (q5 != null) {
            addView(q5);
            ViewGroup.LayoutParams layoutParams = q5.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            q5.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z4) {
        this.f6498a = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z4 = i5 == 0;
        Drawable drawable = this.f6502e;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f6503f;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f6504g;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f6502e && !this.f6505h) {
            return true;
        }
        if (drawable == this.f6503f && this.f6506i) {
            return true;
        }
        return (drawable == this.f6504g && this.f6505h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i5) {
        if (i5 != 0) {
            return super.startActionModeForChild(view, callback, i5);
        }
        return null;
    }
}
