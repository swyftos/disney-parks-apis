package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DropDownListView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class H extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f15995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f16001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p159m0.a0 f16005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.widget.f f16006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f16007m;

    /* JADX INFO: compiled from: DropDownListView.java */
    static class a {
        static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f16008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f16009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f16010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f16011d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f16008a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f16009b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f16010c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f16011d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        static boolean a() {
            return f16011d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(H h10, int i10, View view) {
            try {
                f16008a.invoke(h10, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f16009b.invoke(h10, Integer.valueOf(i10));
                f16010c.invoke(h10, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private static class d extends p066f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16012b;

        d(Drawable drawable) {
            super(drawable);
            this.f16012b = true;
        }

        void b(boolean z10) {
            this.f16012b = z10;
        }

        @Override // p066f.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f16012b) {
                super.draw(canvas);
            }
        }

        @Override // p066f.a, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f16012b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p066f.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f16012b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // p066f.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f16012b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p066f.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f16012b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f16013a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f16013a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f16013a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z10) {
            Field field = f16013a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private class f implements Runnable {
        f() {
        }

        public void a() {
            H h10 = H.this;
            h10.f16007m = null;
            h10.removeCallbacks(this);
        }

        public void b() {
            H.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            H h10 = H.this;
            h10.f16007m = null;
            h10.drawableStateChanged();
        }
    }

    H(Context context, boolean z10) {
        super(context, null, R$attr.dropDownListViewStyle);
        this.f15995a = new Rect();
        this.f15996b = 0;
        this.f15997c = 0;
        this.f15998d = 0;
        this.f15999e = 0;
        this.f16003i = z10;
        setCacheColorHint(0);
    }

    private void a() {
        this.f16004j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f16000f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        p159m0.a0 a0Var = this.f16005k;
        if (a0Var != null) {
            a0Var.c();
            this.f16005k = null;
        }
    }

    private void b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f15995a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f15995a);
        selector.draw(canvas);
    }

    private void f(int i10, View view) {
        Rect rect = this.f15995a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f15996b;
        rect.top -= this.f15997c;
        rect.right += this.f15998d;
        rect.bottom += this.f15999e;
        boolean zJ = j();
        if (view.isEnabled() != zJ) {
            k(!zJ);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        f(i10, view);
        if (z10) {
            Rect rect = this.f15995a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            p028c0.a.e(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i10, View view, float f10, float f11) {
        g(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        p028c0.a.e(selector, f10, f11);
    }

    private void i(View view, int i10, float f10, float f11) {
        View childAt;
        this.f16004j = true;
        a.a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f16000f;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f16000f = i10;
        a.a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i10, view, f10, f11);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return p106i0.a.c() ? c.a(this) : e.a(this);
    }

    private void k(boolean z10) {
        if (p106i0.a.c()) {
            c.b(this, z10);
        } else {
            e.b(this, z10);
        }
    }

    private boolean l() {
        return this.f16004j;
    }

    private void m() {
        Drawable selector = getSelector();
        if (selector != null && l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f16001g;
        if (dVar != null) {
            dVar.b(z10);
        }
    }

    public int d(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f16007m != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public boolean e(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        androidx.core.widget.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    a();
                }
                if (z10) {
                    fVar = this.f16006l;
                    if (fVar != null) {
                        fVar.m(false);
                    }
                    return z10;
                }
                if (this.f16006l == null) {
                    this.f16006l = new androidx.core.widget.f(this);
                }
                this.f16006l.m(true);
                this.f16006l.onTouch(this, motionEvent);
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                i(childAt, iPointToPosition, x10, y10);
                if (actionMasked == 1) {
                    b(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            a();
        } else {
            a();
        }
        if (z10) {
            fVar = this.f16006l;
            if (fVar != null) {
                fVar.m(false);
            }
            return z10;
        }
        if (this.f16006l == null) {
            this.f16006l = new androidx.core.widget.f(this);
        }
        this.f16006l.m(true);
        this.f16006l.onTouch(this, motionEvent);
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f16003i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f16003i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f16003i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f16003i && this.f16002h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f16007m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f16007m == null) {
            f fVar = new f();
            this.f16007m = fVar;
            fVar.b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (b.a()) {
                    b.b(this, iPointToPosition, childAt);
                } else {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
            }
            m();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f16000f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f16007m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z10) {
        this.f16002h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f16001g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f15996b = rect.left;
        this.f15997c = rect.top;
        this.f15998d = rect.right;
        this.f15999e = rect.bottom;
    }
}
