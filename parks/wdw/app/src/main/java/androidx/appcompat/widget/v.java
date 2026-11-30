package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class v implements n.b {
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f1862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DropDownListView f1863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f1875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f1876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f1878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f1879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f1880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1881u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1882v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final i f1883w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final h f1884x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final g f1885y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f1886z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewS = v.this.s();
            if (viewS == null || viewS.getWindowToken() == null) {
                return;
            }
            v.this.show();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            DropDownListView dropDownListView;
            if (i6 == -1 || (dropDownListView = v.this.f1863c) == null) {
                return;
            }
            dropDownListView.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    static class c {
        static int a(PopupWindow popupWindow, View view, int i6, boolean z5) {
            return popupWindow.getMaxAvailableHeight(view, i6, z5);
        }
    }

    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z5) {
            popupWindow.setIsClippedToScreen(z5);
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.q();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (v.this.a()) {
                v.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            v.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i6, int i7, int i8) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i6) {
            if (i6 != 1 || v.this.z() || v.this.F.getContentView() == null) {
                return;
            }
            v vVar = v.this;
            vVar.B.removeCallbacks(vVar.f1883w);
            v.this.f1883w.run();
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = v.this.F) != null && popupWindow.isShowing() && x5 >= 0 && x5 < v.this.F.getWidth() && y5 >= 0 && y5 < v.this.F.getHeight()) {
                v vVar = v.this;
                vVar.B.postDelayed(vVar.f1883w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            v vVar2 = v.this;
            vVar2.B.removeCallbacks(vVar2.f1883w);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = v.this.f1863c;
            if (dropDownListView == null || !dropDownListView.isAttachedToWindow() || v.this.f1863c.getCount() <= v.this.f1863c.getChildCount()) {
                return;
            }
            int childCount = v.this.f1863c.getChildCount();
            v vVar = v.this;
            if (childCount <= vVar.f1875o) {
                vVar.F.setInputMethodMode(2);
                v.this.show();
            }
        }
    }

    public v(Context context) {
        this(context, null, i.a.listPopupWindowStyle);
    }

    private void B() {
        View view = this.f1876p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1876p);
            }
        }
    }

    private void N(boolean z5) {
        d.b(this.F, z5);
    }

    private int p() {
        int measuredHeight;
        int i6;
        int iMakeMeasureSpec;
        View view;
        int i7;
        if (this.f1863c == null) {
            Context context = this.f1861a;
            this.A = new a();
            DropDownListView dropDownListViewR = r(context, !this.E);
            this.f1863c = dropDownListViewR;
            Drawable drawable = this.f1880t;
            if (drawable != null) {
                dropDownListViewR.setSelector(drawable);
            }
            this.f1863c.setAdapter(this.f1862b);
            this.f1863c.setOnItemClickListener(this.f1881u);
            this.f1863c.setFocusable(true);
            this.f1863c.setFocusableInTouchMode(true);
            this.f1863c.setOnItemSelectedListener(new b());
            this.f1863c.setOnScrollListener(this.f1885y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1882v;
            if (onItemSelectedListener != null) {
                this.f1863c.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.f1863c;
            View view2 = this.f1876p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i8 = this.f1877q;
                if (i8 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i8 == 1) {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view2);
                }
                int i9 = this.f1865e;
                if (i9 >= 0) {
                    i7 = Integer.MIN_VALUE;
                } else {
                    i9 = 0;
                    i7 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i9, i7), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = dropDownListView;
            }
            this.F.setContentView(view);
        } else {
            View view3 = this.f1876p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i10 = rect.top;
            i6 = rect.bottom + i10;
            if (!this.f1869i) {
                this.f1867g = -i10;
            }
        } else {
            this.C.setEmpty();
            i6 = 0;
        }
        int iT = t(s(), this.f1867g, this.F.getInputMethodMode() == 2);
        if (this.f1873m || this.f1864d == -1) {
            return iT + i6;
        }
        int i11 = this.f1865e;
        if (i11 == -2) {
            int i12 = this.f1861a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12 - (rect2.left + rect2.right), androidx.customview.widget.a.INVALID_ID);
        } else if (i11 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            int i13 = this.f1861a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - (rect3.left + rect3.right), 1073741824);
        }
        int iF = this.f1863c.f(iMakeMeasureSpec, 0, -1, iT - measuredHeight, -1);
        if (iF > 0) {
            measuredHeight += i6 + this.f1863c.getPaddingTop() + this.f1863c.getPaddingBottom();
        }
        return iF + measuredHeight;
    }

    private int t(View view, int i6, boolean z5) {
        return c.a(this.F, view, i6, z5);
    }

    public boolean A() {
        return this.E;
    }

    public void C(View view) {
        this.f1879s = view;
    }

    public void D(int i6) {
        this.F.setAnimationStyle(i6);
    }

    public void E(int i6) {
        Drawable background = this.F.getBackground();
        if (background == null) {
            Q(i6);
            return;
        }
        background.getPadding(this.C);
        Rect rect = this.C;
        this.f1865e = rect.left + rect.right + i6;
    }

    public void F(int i6) {
        this.f1872l = i6;
    }

    public void G(Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    public void H(int i6) {
        this.F.setInputMethodMode(i6);
    }

    public void I(boolean z5) {
        this.E = z5;
        this.F.setFocusable(z5);
    }

    public void J(PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1881u = onItemClickListener;
    }

    public void L(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1882v = onItemSelectedListener;
    }

    public void M(boolean z5) {
        this.f1871k = true;
        this.f1870j = z5;
    }

    public void O(int i6) {
        this.f1877q = i6;
    }

    public void P(int i6) {
        DropDownListView dropDownListView = this.f1863c;
        if (!a() || dropDownListView == null) {
            return;
        }
        dropDownListView.setListSelectionHidden(false);
        dropDownListView.setSelection(i6);
        if (dropDownListView.getChoiceMode() != 0) {
            dropDownListView.setItemChecked(i6, true);
        }
    }

    public void Q(int i6) {
        this.f1865e = i6;
    }

    @Override // n.b
    public boolean a() {
        return this.F.isShowing();
    }

    public void b(Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    public Drawable d() {
        return this.F.getBackground();
    }

    @Override // n.b
    public void dismiss() {
        this.F.dismiss();
        B();
        this.F.setContentView(null);
        this.f1863c = null;
        this.B.removeCallbacks(this.f1883w);
    }

    public void e(int i6) {
        this.f1867g = i6;
        this.f1869i = true;
    }

    public int h() {
        if (this.f1869i) {
            return this.f1867g;
        }
        return 0;
    }

    @Override // n.b
    public ListView j() {
        return this.f1863c;
    }

    public int k() {
        return this.f1866f;
    }

    public void l(int i6) {
        this.f1866f = i6;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1878r;
        if (dataSetObserver == null) {
            this.f1878r = new f();
        } else {
            ListAdapter listAdapter2 = this.f1862b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1862b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1878r);
        }
        DropDownListView dropDownListView = this.f1863c;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f1862b);
        }
    }

    public void q() {
        DropDownListView dropDownListView = this.f1863c;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    DropDownListView r(Context context, boolean z5) {
        return new DropDownListView(context, z5);
    }

    public View s() {
        return this.f1879s;
    }

    @Override // n.b
    public void show() {
        int iP = p();
        boolean z5 = z();
        androidx.core.widget.h.b(this.F, this.f1868h);
        if (this.F.isShowing()) {
            if (s().isAttachedToWindow()) {
                int width = this.f1865e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = s().getWidth();
                }
                int i6 = this.f1864d;
                if (i6 == -1) {
                    if (!z5) {
                        iP = -1;
                    }
                    if (z5) {
                        this.F.setWidth(this.f1865e == -1 ? -1 : 0);
                        this.F.setHeight(0);
                    } else {
                        this.F.setWidth(this.f1865e == -1 ? -1 : 0);
                        this.F.setHeight(-1);
                    }
                } else if (i6 != -2) {
                    iP = i6;
                }
                this.F.setOutsideTouchable((this.f1874n || this.f1873m) ? false : true);
                this.F.update(s(), this.f1866f, this.f1867g, width < 0 ? -1 : width, iP < 0 ? -1 : iP);
                return;
            }
            return;
        }
        int width2 = this.f1865e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = s().getWidth();
        }
        int i7 = this.f1864d;
        if (i7 == -1) {
            iP = -1;
        } else if (i7 != -2) {
            iP = i7;
        }
        this.F.setWidth(width2);
        this.F.setHeight(iP);
        N(true);
        this.F.setOutsideTouchable((this.f1874n || this.f1873m) ? false : true);
        this.F.setTouchInterceptor(this.f1884x);
        if (this.f1871k) {
            androidx.core.widget.h.a(this.F, this.f1870j);
        }
        d.a(this.F, this.D);
        androidx.core.widget.h.c(this.F, s(), this.f1866f, this.f1867g, this.f1872l);
        this.f1863c.setSelection(-1);
        if (!this.E || this.f1863c.isInTouchMode()) {
            q();
        }
        if (this.E) {
            return;
        }
        this.B.post(this.f1886z);
    }

    public Object u() {
        if (a()) {
            return this.f1863c.getSelectedItem();
        }
        return null;
    }

    public long v() {
        if (a()) {
            return this.f1863c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int w() {
        if (a()) {
            return this.f1863c.getSelectedItemPosition();
        }
        return -1;
    }

    public View x() {
        if (a()) {
            return this.f1863c.getSelectedView();
        }
        return null;
    }

    public int y() {
        return this.f1865e;
    }

    public boolean z() {
        return this.F.getInputMethodMode() == 2;
    }

    public v(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    public v(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f1864d = -2;
        this.f1865e = -2;
        this.f1868h = 1002;
        this.f1872l = 0;
        this.f1873m = false;
        this.f1874n = false;
        this.f1875o = Integer.MAX_VALUE;
        this.f1877q = 0;
        this.f1883w = new i();
        this.f1884x = new h();
        this.f1885y = new g();
        this.f1886z = new e();
        this.C = new Rect();
        this.f1861a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.ListPopupWindow, i6, i7);
        this.f1866f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i.j.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i.j.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1867g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1869i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        j jVar = new j(context, attributeSet, i6, i7);
        this.F = jVar;
        jVar.setInputMethodMode(1);
    }
}
