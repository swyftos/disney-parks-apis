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

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f1368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f1371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f1372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f1373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f1375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1376j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new androidx.appcompat.widget.a(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.ActionBar);
        this.f1371e = typedArrayObtainStyledAttributes.getDrawable(i.j.ActionBar_background);
        this.f1372f = typedArrayObtainStyledAttributes.getDrawable(i.j.ActionBar_backgroundStacked);
        this.f1376j = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.ActionBar_height, -1);
        boolean z5 = true;
        if (getId() == i.f.split_action_bar) {
            this.f1374h = true;
            this.f1373g = typedArrayObtainStyledAttributes.getDrawable(i.j.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1374h ? this.f1371e != null || this.f1372f != null : this.f1373g != null) {
            z5 = false;
        }
        setWillNotDraw(z5);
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
        Drawable drawable = this.f1371e;
        if (drawable != null && drawable.isStateful()) {
            this.f1371e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1372f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1372f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1373g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1373g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1368b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1371e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1372f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1373g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1369c = findViewById(i.f.action_bar);
        this.f1370d = findViewById(i.f.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1367a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        Drawable drawable;
        super.onLayout(z5, i6, i7, i8, i9);
        View view = this.f1368b;
        boolean z6 = true;
        boolean z7 = false;
        boolean z8 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i10 = layoutParams.bottomMargin;
            view.layout(i6, measuredHeight2 - i10, i8, measuredHeight - i10);
        }
        if (this.f1374h) {
            Drawable drawable2 = this.f1373g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = z7;
            }
        } else {
            if (this.f1371e != null) {
                if (this.f1369c.getVisibility() == 0) {
                    this.f1371e.setBounds(this.f1369c.getLeft(), this.f1369c.getTop(), this.f1369c.getRight(), this.f1369c.getBottom());
                } else {
                    View view2 = this.f1370d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1371e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1371e.setBounds(this.f1370d.getLeft(), this.f1370d.getTop(), this.f1370d.getRight(), this.f1370d.getBottom());
                    }
                }
                z7 = true;
            }
            this.f1375i = z8;
            if (!z8 || (drawable = this.f1372f) == null) {
                z6 = z7;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        int iA;
        int i8;
        if (this.f1369c == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f1376j) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), androidx.customview.widget.a.INVALID_ID);
        }
        super.onMeasure(i6, i7);
        if (this.f1369c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        View view = this.f1368b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f1369c)) {
            iA = !b(this.f1370d) ? a(this.f1370d) : 0;
        } else {
            iA = a(this.f1369c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f1368b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i7) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1371e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1371e);
        }
        this.f1371e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1369c;
            if (view != null) {
                this.f1371e.setBounds(view.getLeft(), this.f1369c.getTop(), this.f1369c.getRight(), this.f1369c.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f1374h ? !(this.f1371e != null || this.f1372f != null) : this.f1373g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1373g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1373g);
        }
        this.f1373g = drawable;
        boolean z5 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1374h && (drawable2 = this.f1373g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1374h ? !(this.f1371e != null || this.f1372f != null) : this.f1373g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1372f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1372f);
        }
        this.f1372f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1375i && (drawable2 = this.f1372f) != null) {
                drawable2.setBounds(this.f1368b.getLeft(), this.f1368b.getTop(), this.f1368b.getRight(), this.f1368b.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f1374h ? !(this.f1371e != null || this.f1372f != null) : this.f1373g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1368b;
        if (view != null) {
            removeView(view);
        }
        this.f1368b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z5) {
        this.f1367a = z5;
        setDescendantFocusability(z5 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z5 = i6 == 0;
        Drawable drawable = this.f1371e;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f1372f;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f1373g;
        if (drawable3 != null) {
            drawable3.setVisible(z5, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f1371e && !this.f1374h) {
            return true;
        }
        if (drawable == this.f1372f && this.f1375i) {
            return true;
        }
        return (drawable == this.f1373g && this.f1374h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }
}
