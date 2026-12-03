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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class H extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f6643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f6649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Ta.a0 f6653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.widget.f f6654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f6655m;

    /* JADX INFO: compiled from: DropDownListView.java */
    static class a {
        static void a(View view, float f5, float f6) {
            view.drawableHotspotChanged(f5, f6);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f6656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f6657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f6658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f6659d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f6656a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f6657b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f6658c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f6659d = true;
            } catch (NoSuchMethodException e5) {
                e5.printStackTrace();
            }
        }

        static boolean a() {
            return f6659d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(H h5, int i5, View view) {
            try {
                f6656a.invoke(h5, Integer.valueOf(i5), view, Boolean.FALSE, -1, -1);
                f6657b.invoke(h5, Integer.valueOf(i5));
                f6658c.invoke(h5, Integer.valueOf(i5));
            } catch (IllegalAccessException e5) {
                e5.printStackTrace();
            } catch (InvocationTargetException e6) {
                e6.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z4) {
            absListView.setSelectedChildViewEnabled(z4);
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private static class d extends p026f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6660b;

        d(Drawable drawable) {
            super(drawable);
            this.f6660b = true;
        }

        void b(boolean z4) {
            this.f6660b = z4;
        }

        @Override // p026f.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f6660b) {
                super.draw(canvas);
            }
        }

        @Override // p026f.a, android.graphics.drawable.Drawable
        public void setHotspot(float f5, float f6) {
            if (this.f6660b) {
                super.setHotspot(f5, f6);
            }
        }

        @Override // p026f.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i5, int i6, int i7, int i8) {
            if (this.f6660b) {
                super.setHotspotBounds(i5, i6, i7, i8);
            }
        }

        @Override // p026f.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f6660b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p026f.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z4, boolean z5) {
            if (this.f6660b) {
                return super.setVisible(z4, z5);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f6661a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e5) {
                e5.printStackTrace();
            }
            f6661a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f6661a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e5) {
                e5.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z4) {
            Field field = f6661a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z4));
                } catch (IllegalAccessException e5) {
                    e5.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DropDownListView.java */
    private class f implements Runnable {
        f() {
        }

        public void a() {
            H h5 = H.this;
            h5.f6655m = null;
            h5.removeCallbacks(this);
        }

        public void b() {
            H.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            H h5 = H.this;
            h5.f6655m = null;
            h5.drawableStateChanged();
        }
    }

    H(Context context, boolean z4) {
        super(context, null, R$attr.dropDownListViewStyle);
        this.f6643a = new Rect();
        this.f6644b = 0;
        this.f6645c = 0;
        this.f6646d = 0;
        this.f6647e = 0;
        this.f6651i = z4;
        setCacheColorHint(0);
    }

    private void a() {
        this.f6652j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f6648f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        Ta.a0 a0Var = this.f6653k;
        if (a0Var != null) {
            a0Var.c();
            this.f6653k = null;
        }
    }

    private void b(View view, int i5) {
        performItemClick(view, i5, getItemIdAtPosition(i5));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f6643a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f6643a);
        selector.draw(canvas);
    }

    private void f(int i5, View view) {
        Rect rect = this.f6643a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f6644b;
        rect.top -= this.f6645c;
        rect.right += this.f6646d;
        rect.bottom += this.f6647e;
        boolean zJ = j();
        if (view.isEnabled() != zJ) {
            k(!zJ);
            if (i5 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i5, View view) {
        Drawable selector = getSelector();
        boolean z4 = (selector == null || i5 == -1) ? false : true;
        if (z4) {
            selector.setVisible(false, false);
        }
        f(i5, view);
        if (z4) {
            Rect rect = this.f6643a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            p017d0.a.e(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void h(int i5, View view, float f5, float f6) {
        g(i5, view);
        Drawable selector = getSelector();
        if (selector == null || i5 == -1) {
            return;
        }
        p017d0.a.e(selector, f5, f6);
    }

    private void i(View view, int i5, float f5, float f6) {
        View childAt;
        this.f6652j = true;
        a.a(this, f5, f6);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i6 = this.f6648f;
        if (i6 != -1 && (childAt = getChildAt(i6 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f6648f = i5;
        a.a(view, f5 - view.getLeft(), f6 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i5, view, f5, f6);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return p047j0.a.c() ? c.a(this) : e.a(this);
    }

    private void k(boolean z4) {
        if (p047j0.a.c()) {
            c.b(this, z4);
        } else {
            e.b(this, z4);
        }
    }

    private boolean l() {
        return this.f6652j;
    }

    private void m() {
        Drawable selector = getSelector();
        if (selector != null && l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z4) {
        d dVar = this.f6649g;
        if (dVar != null) {
            dVar.b(z4);
        }
    }

    public int d(int i5, int i6, int i7, int i8, int i9) {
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
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        View view = null;
        while (i10 < count) {
            int itemViewType = adapter.getItemViewType(i10);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(i10, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i13 = layoutParams.height;
            view.measure(i5, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i10 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i8) {
                return (i9 < 0 || i10 <= i9 || i12 <= 0 || measuredHeight == i8) ? i8 : i12;
            }
            if (i9 >= 0 && i10 >= i9) {
                i12 = measuredHeight;
            }
            i10++;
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
        if (this.f6655m != null) {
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
    public boolean e(MotionEvent motionEvent, int i5) {
        boolean z4;
        boolean z5;
        androidx.core.widget.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z4 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z4 = true;
                    z5 = false;
                } else {
                    z5 = false;
                    z4 = false;
                }
                if (z4 || z5) {
                    a();
                }
                if (z4) {
                    fVar = this.f6654l;
                    if (fVar != null) {
                        fVar.m(false);
                    }
                    return z4;
                }
                if (this.f6654l == null) {
                    this.f6654l = new androidx.core.widget.f(this);
                }
                this.f6654l.m(true);
                this.f6654l.onTouch(this, motionEvent);
                return z4;
            }
            z4 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i5);
        if (iFindPointerIndex < 0) {
            z5 = false;
            z4 = false;
        } else {
            int x4 = (int) motionEvent.getX(iFindPointerIndex);
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x4, y4);
            if (iPointToPosition == -1) {
                z5 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                i(childAt, iPointToPosition, x4, y4);
                if (actionMasked == 1) {
                    b(childAt, iPointToPosition);
                }
                z4 = true;
                z5 = false;
            }
        }
        if (z4) {
            a();
        } else {
            a();
        }
        if (z4) {
            fVar = this.f6654l;
            if (fVar != null) {
                fVar.m(false);
            }
            return z4;
        }
        if (this.f6654l == null) {
            this.f6654l = new androidx.core.widget.f(this);
        }
        this.f6654l.m(true);
        this.f6654l.onTouch(this, motionEvent);
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f6651i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f6651i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f6651i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f6651i && this.f6650h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f6655m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f6655m == null) {
            f fVar = new f();
            this.f6655m = fVar;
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
            this.f6648f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f6655m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z4) {
        this.f6650h = z4;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f6649g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f6644b = rect.left;
        this.f6645c = rect.top;
        this.f6646d = rect.right;
        this.f6647e = rect.bottom;
    }
}
