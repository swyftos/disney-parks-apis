package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.b1;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class DropDownListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f1523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f1529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b1 f1533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.widget.f f1534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f1535m;

    static class a {
        static void a(View view, float f6, float f7) {
            view.drawableHotspotChanged(f6, f7);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f1536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f1537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f1538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f1539d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f1536a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f1537b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f1538c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f1539d = true;
            } catch (NoSuchMethodException e6) {
                e6.printStackTrace();
            }
        }

        static boolean a() {
            return f1539d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(DropDownListView dropDownListView, int i6, View view) {
            try {
                f1536a.invoke(dropDownListView, Integer.valueOf(i6), view, Boolean.FALSE, -1, -1);
                f1537b.invoke(dropDownListView, Integer.valueOf(i6));
                f1538c.invoke(dropDownListView, Integer.valueOf(i6));
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
            } catch (InvocationTargetException e7) {
                e7.printStackTrace();
            }
        }
    }

    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z5) {
            absListView.setSelectedChildViewEnabled(z5);
        }
    }

    private static class d extends k.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1540b;

        d(Drawable drawable) {
            super(drawable);
            this.f1540b = true;
        }

        void b(boolean z5) {
            this.f1540b = z5;
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1540b) {
                super.draw(canvas);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public void setHotspot(float f6, float f7) {
            if (this.f1540b) {
                super.setHotspot(f6, f7);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i6, int i7, int i8, int i9) {
            if (this.f1540b) {
                super.setHotspotBounds(i6, i7, i8, i9);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1540b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z5, boolean z6) {
            if (this.f1540b) {
                return super.setVisible(z5, z6);
            }
            return false;
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f1541a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                e6.printStackTrace();
            }
            f1541a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f1541a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z5) {
            Field field = f1541a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z5));
                } catch (IllegalAccessException e6) {
                    e6.printStackTrace();
                }
            }
        }
    }

    private class f implements Runnable {
        f() {
        }

        public void a() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f1535m = null;
            dropDownListView.removeCallbacks(this);
        }

        public void b() {
            DropDownListView.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f1535m = null;
            dropDownListView.drawableStateChanged();
        }
    }

    DropDownListView(Context context, boolean z5) {
        super(context, null, i.a.dropDownListViewStyle);
        this.f1523a = new Rect();
        this.f1524b = 0;
        this.f1525c = 0;
        this.f1526d = 0;
        this.f1527e = 0;
        this.f1531i = z5;
        setCacheColorHint(0);
    }

    private void b() {
        this.f1532j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1528f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        b1 b1Var = this.f1533k;
        if (b1Var != null) {
            b1Var.c();
            this.f1533k = null;
        }
    }

    private void c(View view, int i6) {
        performItemClick(view, i6, getItemIdAtPosition(i6));
    }

    private void e(Canvas canvas) {
        Drawable selector;
        if (this.f1523a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f1523a);
        selector.draw(canvas);
    }

    private void h(int i6, View view) {
        Rect rect = this.f1523a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1524b;
        rect.top -= this.f1525c;
        rect.right += this.f1526d;
        rect.bottom += this.f1527e;
        boolean zL = l();
        if (view.isEnabled() != zL) {
            m(!zL);
            if (i6 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void i(int i6, View view) {
        Drawable selector = getSelector();
        boolean z5 = (selector == null || i6 == -1) ? false : true;
        if (z5) {
            selector.setVisible(false, false);
        }
        h(i6, view);
        if (z5) {
            Rect rect = this.f1523a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            n4.a.k(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void j(int i6, View view, float f6, float f7) {
        i(i6, view);
        Drawable selector = getSelector();
        if (selector == null || i6 == -1) {
            return;
        }
        n4.a.k(selector, f6, f7);
    }

    private void k(View view, int i6, float f6, float f7) {
        View childAt;
        this.f1532j = true;
        a.a(this, f6, f7);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i7 = this.f1528f;
        if (i7 != -1 && (childAt = getChildAt(i7 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f1528f = i6;
        a.a(view, f6 - view.getLeft(), f7 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        j(i6, view, f6, f7);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean l() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this) : e.a(this);
    }

    private void m(boolean z5) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z5);
        } else {
            e.b(this, z5);
        }
    }

    private boolean n() {
        return this.f1532j;
    }

    private void o() {
        Drawable selector = getSelector();
        if (selector != null && n() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z5) {
        d dVar = this.f1529g;
        if (dVar != null) {
            dVar.b(z5);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        e(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1535m != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        o();
    }

    public int f(int i6, int i7, int i8, int i9, int i10) {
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
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        View view = null;
        while (i11 < count) {
            int itemViewType = adapter.getItemViewType(i11);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i11, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i14 = layoutParams.height;
            view.measure(i6, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i11 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i9) {
                return (i10 < 0 || i11 <= i10 || i13 <= 0 || measuredHeight == i9) ? i9 : i13;
            }
            if (i10 >= 0 && i11 >= i10) {
                i13 = measuredHeight;
            }
            i11++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public boolean g(MotionEvent motionEvent, int i6) {
        boolean z5;
        boolean z6;
        androidx.core.widget.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z5 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z5 = true;
                    z6 = false;
                } else {
                    z6 = false;
                    z5 = false;
                }
                if (z5 || z6) {
                    b();
                }
                if (z5) {
                    fVar = this.f1534l;
                    if (fVar != null) {
                        fVar.m(false);
                    }
                    return z5;
                }
                if (this.f1534l == null) {
                    this.f1534l = new androidx.core.widget.f(this);
                }
                this.f1534l.m(true);
                this.f1534l.onTouch(this, motionEvent);
                return z5;
            }
            z5 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i6);
        if (iFindPointerIndex < 0) {
            z6 = false;
            z5 = false;
        } else {
            int x5 = (int) motionEvent.getX(iFindPointerIndex);
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x5, y5);
            if (iPointToPosition == -1) {
                z6 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                k(childAt, iPointToPosition, x5, y5);
                if (actionMasked == 1) {
                    c(childAt, iPointToPosition);
                }
                z5 = true;
                z6 = false;
            }
        }
        if (z5) {
            b();
        } else {
            b();
        }
        if (z5) {
            fVar = this.f1534l;
            if (fVar != null) {
                fVar.m(false);
            }
            return z5;
        }
        if (this.f1534l == null) {
            this.f1534l = new androidx.core.widget.f(this);
        }
        this.f1534l.m(true);
        this.f1534l.onTouch(this, motionEvent);
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f1531i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f1531i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f1531i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f1531i && this.f1530h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1535m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i6 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1535m == null) {
            f fVar = new f();
            this.f1535m = fVar;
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
                if (i6 < 30 || !b.a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.b(this, iPointToPosition, childAt);
                }
            }
            o();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1528f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f1535m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z5) {
        this.f1530h = z5;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f1529g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1524b = rect.left;
        this.f1525c = rect.top;
        this.f1526d = rect.right;
        this.f1527e = rect.bottom;
    }
}
