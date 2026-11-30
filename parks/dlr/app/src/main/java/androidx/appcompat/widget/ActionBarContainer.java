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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f1371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f1374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f1375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f1376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f1378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1379j;

    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new androidx.appcompat.widget.a(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.f12286a);
        this.f1374e = typedArrayObtainStyledAttributes.getDrawable(i.j.f12291b);
        this.f1375f = typedArrayObtainStyledAttributes.getDrawable(i.j.f12301d);
        this.f1379j = typedArrayObtainStyledAttributes.getDimensionPixelSize(i.j.f12331j, -1);
        boolean z5 = true;
        if (getId() == i.f.G) {
            this.f1377h = true;
            this.f1376g = typedArrayObtainStyledAttributes.getDrawable(i.j.f12296c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1377h ? this.f1374e != null || this.f1375f != null : this.f1376g != null) {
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
        Drawable drawable = this.f1374e;
        if (drawable != null && drawable.isStateful()) {
            this.f1374e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1375f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1375f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1376g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1376g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1371b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1374e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1375f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1376g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1372c = findViewById(i.f.f12219a);
        this.f1373d = findViewById(i.f.f12224f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1370a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
  0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        Drawable drawable;
        super.onLayout(z5, i6, i7, i8, i9);
        View view = this.f1371b;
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
        if (this.f1377h) {
            Drawable drawable2 = this.f1376g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = z7;
            }
        } else {
            if (this.f1374e != null) {
                if (this.f1372c.getVisibility() == 0) {
                    this.f1374e.setBounds(this.f1372c.getLeft(), this.f1372c.getTop(), this.f1372c.getRight(), this.f1372c.getBottom());
                } else {
                    View view2 = this.f1373d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1374e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1374e.setBounds(this.f1373d.getLeft(), this.f1373d.getTop(), this.f1373d.getRight(), this.f1373d.getBottom());
                    }
                }
                z7 = true;
            }
            this.f1378i = z8;
            if (!z8 || (drawable = this.f1375f) == null) {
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
        if (this.f1372c == null && View.MeasureSpec.getMode(i7) == Integer.MIN_VALUE && (i8 = this.f1379j) >= 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i8, View.MeasureSpec.getSize(i7)), androidx.customview.widget.a.INVALID_ID);
        }
        super.onMeasure(i6, i7);
        if (this.f1372c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i7);
        View view = this.f1371b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f1372c)) {
            iA = !b(this.f1373d) ? a(this.f1373d) : 0;
        } else {
            iA = a(this.f1372c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f1371b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i7) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1374e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1374e);
        }
        this.f1374e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1372c;
            if (view != null) {
                this.f1374e.setBounds(view.getLeft(), this.f1372c.getTop(), this.f1372c.getRight(), this.f1372c.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f1377h ? !(this.f1374e != null || this.f1375f != null) : this.f1376g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1376g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1376g);
        }
        this.f1376g = drawable;
        boolean z5 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1377h && (drawable2 = this.f1376g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1377h ? !(this.f1374e != null || this.f1375f != null) : this.f1376g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1375f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1375f);
        }
        this.f1375f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1378i && (drawable2 = this.f1375f) != null) {
                drawable2.setBounds(this.f1371b.getLeft(), this.f1371b.getTop(), this.f1371b.getRight(), this.f1371b.getBottom());
            }
        }
        boolean z5 = false;
        if (!this.f1377h ? !(this.f1374e != null || this.f1375f != null) : this.f1376g == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1371b;
        if (view != null) {
            removeView(view);
        }
        this.f1371b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z5) {
        this.f1370a = z5;
        setDescendantFocusability(z5 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z5 = i6 == 0;
        Drawable drawable = this.f1374e;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f1375f;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f1376g;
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
        if (drawable == this.f1374e && !this.f1377h) {
            return true;
        }
        if (drawable == this.f1375f && this.f1378i) {
            return true;
        }
        return (drawable == this.f1376g && this.f1377h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }
}
