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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class v implements n.b {
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f1865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    DropDownListView f1866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f1878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f1879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f1881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f1882s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f1883t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1884u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1885v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final i f1886w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final h f1887x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final g f1888y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f1889z;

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
            if (i6 == -1 || (dropDownListView = v.this.f1866c) == null) {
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
            vVar.B.removeCallbacks(vVar.f1886w);
            v.this.f1886w.run();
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
                vVar.B.postDelayed(vVar.f1886w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            v vVar2 = v.this;
            vVar2.B.removeCallbacks(vVar2.f1886w);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = v.this.f1866c;
            if (dropDownListView == null || !dropDownListView.isAttachedToWindow() || v.this.f1866c.getCount() <= v.this.f1866c.getChildCount()) {
                return;
            }
            int childCount = v.this.f1866c.getChildCount();
            v vVar = v.this;
            if (childCount <= vVar.f1878o) {
                vVar.F.setInputMethodMode(2);
                v.this.show();
            }
        }
    }

    public v(Context context) {
        this(context, null, i.a.G);
    }

    private void B() {
        View view = this.f1879p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1879p);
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
        if (this.f1866c == null) {
            Context context = this.f1864a;
            this.A = new a();
            DropDownListView dropDownListViewR = r(context, !this.E);
            this.f1866c = dropDownListViewR;
            Drawable drawable = this.f1883t;
            if (drawable != null) {
                dropDownListViewR.setSelector(drawable);
            }
            this.f1866c.setAdapter(this.f1865b);
            this.f1866c.setOnItemClickListener(this.f1884u);
            this.f1866c.setFocusable(true);
            this.f1866c.setFocusableInTouchMode(true);
            this.f1866c.setOnItemSelectedListener(new b());
            this.f1866c.setOnScrollListener(this.f1888y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1885v;
            if (onItemSelectedListener != null) {
                this.f1866c.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.f1866c;
            View view2 = this.f1879p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i8 = this.f1880q;
                if (i8 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i8 == 1) {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view2);
                }
                int i9 = this.f1868e;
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
            View view3 = this.f1879p;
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
            if (!this.f1872i) {
                this.f1870g = -i10;
            }
        } else {
            this.C.setEmpty();
            i6 = 0;
        }
        int iT = t(s(), this.f1870g, this.F.getInputMethodMode() == 2);
        if (this.f1876m || this.f1867d == -1) {
            return iT + i6;
        }
        int i11 = this.f1868e;
        if (i11 == -2) {
            int i12 = this.f1864a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12 - (rect2.left + rect2.right), androidx.customview.widget.a.INVALID_ID);
        } else if (i11 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            int i13 = this.f1864a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - (rect3.left + rect3.right), 1073741824);
        }
        int iF = this.f1866c.f(iMakeMeasureSpec, 0, -1, iT - measuredHeight, -1);
        if (iF > 0) {
            measuredHeight += i6 + this.f1866c.getPaddingTop() + this.f1866c.getPaddingBottom();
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
        this.f1882s = view;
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
        this.f1868e = rect.left + rect.right + i6;
    }

    public void F(int i6) {
        this.f1875l = i6;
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
        this.f1884u = onItemClickListener;
    }

    public void L(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1885v = onItemSelectedListener;
    }

    public void M(boolean z5) {
        this.f1874k = true;
        this.f1873j = z5;
    }

    public void O(int i6) {
        this.f1880q = i6;
    }

    public void P(int i6) {
        DropDownListView dropDownListView = this.f1866c;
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
        this.f1868e = i6;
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
        this.f1866c = null;
        this.B.removeCallbacks(this.f1886w);
    }

    public void e(int i6) {
        this.f1870g = i6;
        this.f1872i = true;
    }

    public int h() {
        if (this.f1872i) {
            return this.f1870g;
        }
        return 0;
    }

    @Override // n.b
    public ListView j() {
        return this.f1866c;
    }

    public int k() {
        return this.f1869f;
    }

    public void l(int i6) {
        this.f1869f = i6;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1881r;
        if (dataSetObserver == null) {
            this.f1881r = new f();
        } else {
            ListAdapter listAdapter2 = this.f1865b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1865b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1881r);
        }
        DropDownListView dropDownListView = this.f1866c;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f1865b);
        }
    }

    public void q() {
        DropDownListView dropDownListView = this.f1866c;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    DropDownListView r(Context context, boolean z5) {
        return new DropDownListView(context, z5);
    }

    public View s() {
        return this.f1882s;
    }

    @Override // n.b
    public void show() {
        int iP = p();
        boolean z5 = z();
        androidx.core.widget.h.b(this.F, this.f1871h);
        if (this.F.isShowing()) {
            if (s().isAttachedToWindow()) {
                int width = this.f1868e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = s().getWidth();
                }
                int i6 = this.f1867d;
                if (i6 == -1) {
                    if (!z5) {
                        iP = -1;
                    }
                    if (z5) {
                        this.F.setWidth(this.f1868e == -1 ? -1 : 0);
                        this.F.setHeight(0);
                    } else {
                        this.F.setWidth(this.f1868e == -1 ? -1 : 0);
                        this.F.setHeight(-1);
                    }
                } else if (i6 != -2) {
                    iP = i6;
                }
                this.F.setOutsideTouchable((this.f1877n || this.f1876m) ? false : true);
                this.F.update(s(), this.f1869f, this.f1870g, width < 0 ? -1 : width, iP < 0 ? -1 : iP);
                return;
            }
            return;
        }
        int width2 = this.f1868e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = s().getWidth();
        }
        int i7 = this.f1867d;
        if (i7 == -1) {
            iP = -1;
        } else if (i7 != -2) {
            iP = i7;
        }
        this.F.setWidth(width2);
        this.F.setHeight(iP);
        N(true);
        this.F.setOutsideTouchable((this.f1877n || this.f1876m) ? false : true);
        this.F.setTouchInterceptor(this.f1887x);
        if (this.f1874k) {
            androidx.core.widget.h.a(this.F, this.f1873j);
        }
        d.a(this.F, this.D);
        androidx.core.widget.h.c(this.F, s(), this.f1869f, this.f1870g, this.f1875l);
        this.f1866c.setSelection(-1);
        if (!this.E || this.f1866c.isInTouchMode()) {
            q();
        }
        if (this.E) {
            return;
        }
        this.B.post(this.f1889z);
    }

    public Object u() {
        if (a()) {
            return this.f1866c.getSelectedItem();
        }
        return null;
    }

    public long v() {
        if (a()) {
            return this.f1866c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int w() {
        if (a()) {
            return this.f1866c.getSelectedItemPosition();
        }
        return -1;
    }

    public View x() {
        if (a()) {
            return this.f1866c.getSelectedView();
        }
        return null;
    }

    public int y() {
        return this.f1868e;
    }

    public boolean z() {
        return this.F.getInputMethodMode() == 2;
    }

    public v(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    public v(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f1867d = -2;
        this.f1868e = -2;
        this.f1871h = 1002;
        this.f1875l = 0;
        this.f1876m = false;
        this.f1877n = false;
        this.f1878o = Integer.MAX_VALUE;
        this.f1880q = 0;
        this.f1886w = new i();
        this.f1887x = new h();
        this.f1888y = new g();
        this.f1889z = new e();
        this.C = new Rect();
        this.f1864a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.j.f12343l1, i6, i7);
        this.f1869f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i.j.f12348m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i.j.f12353n1, 0);
        this.f1870g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1872i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        j jVar = new j(context, attributeSet, i6, i7);
        this.F = jVar;
        jVar.setInputMethodMode(1);
    }
}
