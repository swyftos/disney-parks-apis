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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f1451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f1454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f1455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f1456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f1458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1459j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new androidx.appcompat.widget.a(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.f16901a);
        this.f1454e = typedArrayObtainStyledAttributes.getDrawable(i.j.f16906b);
        this.f1455f = typedArrayObtainStyledAttributes.getDrawable(i.j.f16916d);
        this.f1459j = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.f16946j, -1);
        boolean z6 = true;
        if (getId() == i.f.G) {
            this.f1457h = true;
            this.f1456g = typedArrayObtainStyledAttributes.getDrawable(i.j.f16911c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1457h ? this.f1454e != null || this.f1455f != null : this.f1456g != null) {
            z6 = false;
        }
        setWillNotDraw(z6);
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
        Drawable drawable = this.f1454e;
        if (drawable != null && drawable.isStateful()) {
            this.f1454e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1455f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1455f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1456g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1456g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1451b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1454e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1455f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1456g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1452c = findViewById(i.f.f16834a);
        this.f1453d = findViewById(i.f.f16839f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1450a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        Drawable drawable;
        super.onLayout(z6, i6, i7, i8, i9);
        View view = this.f1451b;
        boolean z7 = true;
        boolean z8 = false;
        boolean z9 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i10 = layoutParams.bottomMargin;
            view.layout(i6, measuredHeight2 - i10, i8, measuredHeight - i10);
        }
        if (this.f1457h) {
            Drawable drawable2 = this.f1456g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z7 = z8;
            }
        } else {
            if (this.f1454e != null) {
                if (this.f1452c.getVisibility() == 0) {
                    this.f1454e.setBounds(this.f1452c.getLeft(), this.f1452c.getTop(), this.f1452c.getRight(), this.f1452c.getBottom());
                } else {
                    View view2 = this.f1453d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1454e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1454e.setBounds(this.f1453d.getLeft(), this.f1453d.getTop(), this.f1453d.getRight(), this.f1453d.getBottom());
                    }
                }
                z8 = true;
            }
            this.f1458i = z9;
            if (!z9 || (drawable = this.f1455f) == null) {
                z7 = z8;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z7) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        int iA;
        int i8;
        if (this.f1452c == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f1459j) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), Integer.MIN_VALUE);
        }
        super.onMeasure(i6, i7);
        if (this.f1452c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        View view = this.f1451b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f1452c)) {
            iA = !b(this.f1453d) ? a(this.f1453d) : 0;
        } else {
            iA = a(this.f1452c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f1451b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i7) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1454e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1454e);
        }
        this.f1454e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1452c;
            if (view != null) {
                this.f1454e.setBounds(view.getLeft(), this.f1452c.getTop(), this.f1452c.getRight(), this.f1452c.getBottom());
            }
        }
        boolean z6 = false;
        if (!this.f1457h ? !(this.f1454e != null || this.f1455f != null) : this.f1456g == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1456g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1456g);
        }
        this.f1456g = drawable;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1457h && (drawable2 = this.f1456g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1457h ? !(this.f1454e != null || this.f1455f != null) : this.f1456g == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1455f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1455f);
        }
        this.f1455f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1458i && (drawable2 = this.f1455f) != null) {
                drawable2.setBounds(this.f1451b.getLeft(), this.f1451b.getTop(), this.f1451b.getRight(), this.f1451b.getBottom());
            }
        }
        boolean z6 = false;
        if (!this.f1457h ? !(this.f1454e != null || this.f1455f != null) : this.f1456g == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1451b;
        if (view != null) {
            removeView(view);
        }
        this.f1451b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z6) {
        this.f1450a = z6;
        setDescendantFocusability(z6 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z6 = i6 == 0;
        Drawable drawable = this.f1454e;
        if (drawable != null) {
            drawable.setVisible(z6, false);
        }
        Drawable drawable2 = this.f1455f;
        if (drawable2 != null) {
            drawable2.setVisible(z6, false);
        }
        Drawable drawable3 = this.f1456g;
        if (drawable3 != null) {
            drawable3.setVisible(z6, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f1454e && !this.f1457h) {
            return true;
        }
        if (drawable == this.f1455f && this.f1458i) {
            return true;
        }
        return (drawable == this.f1456g && this.f1457h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }
}
