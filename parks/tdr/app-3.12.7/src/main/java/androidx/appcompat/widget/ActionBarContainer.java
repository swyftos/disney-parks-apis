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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f15851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f15852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f15853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f15854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f15855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f15856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f15857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f15858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15859j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        p159m0.Q.o0(this, new C2248b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBar);
        this.f15854e = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_background);
        this.f15855f = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundStacked);
        this.f15859j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_height, -1);
        boolean z10 = true;
        if (getId() == R$id.split_action_bar) {
            this.f15857h = true;
            this.f15856g = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f15857h ? this.f15854e != null || this.f15855f != null : this.f15856g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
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
        Drawable drawable = this.f15854e;
        if (drawable != null && drawable.isStateful()) {
            this.f15854e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f15855f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f15855f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f15856g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f15856g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f15851b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f15854e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f15855f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f15856g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f15852c = findViewById(R$id.action_bar);
        this.f15853d = findViewById(R$id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f15850a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f15851b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f15857h) {
            Drawable drawable2 = this.f15856g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f15854e != null) {
                if (this.f15852c.getVisibility() == 0) {
                    this.f15854e.setBounds(this.f15852c.getLeft(), this.f15852c.getTop(), this.f15852c.getRight(), this.f15852c.getBottom());
                } else {
                    View view2 = this.f15853d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f15854e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f15854e.setBounds(this.f15853d.getLeft(), this.f15853d.getTop(), this.f15853d.getRight(), this.f15853d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f15858i = z13;
            if (!z13 || (drawable = this.f15855f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f15852c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f15859j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f15852c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f15851b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f15852c)) {
            iA = !b(this.f15853d) ? a(this.f15853d) : 0;
        } else {
            iA = a(this.f15852c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f15851b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f15854e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f15854e);
        }
        this.f15854e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f15852c;
            if (view != null) {
                this.f15854e.setBounds(view.getLeft(), this.f15852c.getTop(), this.f15852c.getRight(), this.f15852c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f15857h ? !(this.f15854e != null || this.f15855f != null) : this.f15856g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f15856g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f15856g);
        }
        this.f15856g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f15857h && (drawable2 = this.f15856g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f15857h ? !(this.f15854e != null || this.f15855f != null) : this.f15856g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f15855f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f15855f);
        }
        this.f15855f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f15858i && (drawable2 = this.f15855f) != null) {
                drawable2.setBounds(this.f15851b.getLeft(), this.f15851b.getTop(), this.f15851b.getRight(), this.f15851b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f15857h ? !(this.f15854e != null || this.f15855f != null) : this.f15856g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(Q q10) {
        View view = this.f15851b;
        if (view != null) {
            removeView(view);
        }
        this.f15851b = q10;
        if (q10 != null) {
            addView(q10);
            ViewGroup.LayoutParams layoutParams = q10.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            q10.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f15850a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f15854e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f15855f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f15856g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f15854e && !this.f15857h) {
            return true;
        }
        if (drawable == this.f15855f && this.f15858i) {
            return true;
        }
        return (drawable == this.f15856g && this.f15857h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
