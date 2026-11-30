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
import androidx.core.view.a1;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class DropDownListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f1612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f1618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a1 f1622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.widget.f f1623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    f f1624m;

    static class a {
        static void a(View view, float f6, float f7) {
            view.drawableHotspotChanged(f6, f7);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f1625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f1626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Method f1627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f1628d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f1625a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f1626b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f1627c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f1628d = true;
            } catch (NoSuchMethodException e7) {
                e7.printStackTrace();
            }
        }

        static boolean a() {
            return f1628d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(DropDownListView dropDownListView, int i6, View view) {
            try {
                f1625a.invoke(dropDownListView, Integer.valueOf(i6), view, Boolean.FALSE, -1, -1);
                f1626b.invoke(dropDownListView, Integer.valueOf(i6));
                f1627c.invoke(dropDownListView, Integer.valueOf(i6));
            } catch (IllegalAccessException e7) {
                e7.printStackTrace();
            } catch (InvocationTargetException e8) {
                e8.printStackTrace();
            }
        }
    }

    static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z6) {
            absListView.setSelectedChildViewEnabled(z6);
        }
    }

    private static class d extends k.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1629b;

        d(Drawable drawable) {
            super(drawable);
            this.f1629b = true;
        }

        void b(boolean z6) {
            this.f1629b = z6;
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1629b) {
                super.draw(canvas);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public void setHotspot(float f6, float f7) {
            if (this.f1629b) {
                super.setHotspot(f6, f7);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i6, int i7, int i8, int i9) {
            if (this.f1629b) {
                super.setHotspotBounds(i6, i7, i8, i9);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1629b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z6, boolean z7) {
            if (this.f1629b) {
                return super.setVisible(z6, z7);
            }
            return false;
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Field f1630a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e7) {
                e7.printStackTrace();
            }
            f1630a = declaredField;
        }

        static boolean a(AbsListView absListView) {
            Field field = f1630a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e7) {
                e7.printStackTrace();
                return false;
            }
        }

        static void b(AbsListView absListView, boolean z6) {
            Field field = f1630a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z6));
                } catch (IllegalAccessException e7) {
                    e7.printStackTrace();
                }
            }
        }
    }

    private class f implements Runnable {
        f() {
        }

        public void a() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f1624m = null;
            dropDownListView.removeCallbacks(this);
        }

        public void b() {
            DropDownListView.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = DropDownListView.this;
            dropDownListView.f1624m = null;
            dropDownListView.drawableStateChanged();
        }
    }

    DropDownListView(Context context, boolean z6) {
        super(context, null, i.a.C);
        this.f1612a = new Rect();
        this.f1613b = 0;
        this.f1614c = 0;
        this.f1615d = 0;
        this.f1616e = 0;
        this.f1620i = z6;
        setCacheColorHint(0);
    }

    private void b() {
        this.f1621j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1617f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        a1 a1Var = this.f1622k;
        if (a1Var != null) {
            a1Var.c();
            this.f1622k = null;
        }
    }

    private void d(View view, int i6) {
        performItemClick(view, i6, getItemIdAtPosition(i6));
    }

    private void e(Canvas canvas) {
        Drawable selector;
        if (this.f1612a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f1612a);
        selector.draw(canvas);
    }

    private void h(int i6, View view) {
        Rect rect = this.f1612a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1613b;
        rect.top -= this.f1614c;
        rect.right += this.f1615d;
        rect.bottom += this.f1616e;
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
        boolean z6 = (selector == null || i6 == -1) ? false : true;
        if (z6) {
            selector.setVisible(false, false);
        }
        h(i6, view);
        if (z6) {
            Rect rect = this.f1612a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            j4.a.k(selector, fExactCenterX, fExactCenterY);
        }
    }

    private void j(int i6, View view, float f6, float f7) {
        i(i6, view);
        Drawable selector = getSelector();
        if (selector == null || i6 == -1) {
            return;
        }
        j4.a.k(selector, f6, f7);
    }

    private void k(View view, int i6, float f6, float f7) {
        View childAt;
        this.f1621j = true;
        a.a(this, f6, f7);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i7 = this.f1617f;
        if (i7 != -1 && (childAt = getChildAt(i7 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f1617f = i6;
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

    private void m(boolean z6) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.b(this, z6);
        } else {
            e.b(this, z6);
        }
    }

    private boolean n() {
        return this.f1621j;
    }

    private void o() {
        Drawable selector = getSelector();
        if (selector != null && n() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z6) {
        d dVar = this.f1618g;
        if (dVar != null) {
            dVar.b(z6);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        e(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1624m != null) {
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
        boolean z6;
        boolean z7;
        androidx.core.widget.f fVar;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z6 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z6 = true;
                    z7 = false;
                } else {
                    z7 = false;
                    z6 = false;
                }
                if (z6 || z7) {
                    b();
                }
                if (z6) {
                    fVar = this.f1623l;
                    if (fVar != null) {
                        fVar.m(false);
                    }
                    return z6;
                }
                if (this.f1623l == null) {
                    this.f1623l = new androidx.core.widget.f(this);
                }
                this.f1623l.m(true);
                this.f1623l.onTouch(this, motionEvent);
                return z6;
            }
            z6 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i6);
        if (iFindPointerIndex < 0) {
            z7 = false;
            z6 = false;
        } else {
            int x6 = (int) motionEvent.getX(iFindPointerIndex);
            int y6 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x6, y6);
            if (iPointToPosition == -1) {
                z7 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                k(childAt, iPointToPosition, x6, y6);
                if (actionMasked == 1) {
                    d(childAt, iPointToPosition);
                }
                z6 = true;
                z7 = false;
            }
        }
        if (z6) {
            b();
        } else {
            b();
        }
        if (z6) {
            fVar = this.f1623l;
            if (fVar != null) {
                fVar.m(false);
            }
            return z6;
        }
        if (this.f1623l == null) {
            this.f1623l = new androidx.core.widget.f(this);
        }
        this.f1623l.m(true);
        this.f1623l.onTouch(this, motionEvent);
        return z6;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f1620i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f1620i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f1620i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f1620i && this.f1619h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1624m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i6 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1624m == null) {
            f fVar = new f();
            this.f1624m = fVar;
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
            this.f1617f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f1624m;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z6) {
        this.f1619h = z6;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f1618g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1613b = rect.left;
        this.f1614c = rect.top;
        this.f1615d = rect.right;
        this.f1616e = rect.bottom;
    }
}
