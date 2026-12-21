package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class K implements androidx.appcompat.view.menu.p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Runnable f16026A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final Handler f16027B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Rect f16028C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Rect f16029D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f16030E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    PopupWindow f16031F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f16033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    H f16034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f16046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f16047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f16049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f16050s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f16051t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f16052u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f16053v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final i f16054w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final h f16055x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final g f16056y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f16057z;

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewT = K.this.t();
            if (viewT == null || viewT.getWindowToken() == null) {
                return;
            }
            K.this.c();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            K.this.r();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (K.this.a()) {
                K.this.c();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            K.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = K.this.f16031F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < K.this.f16031F.getWidth() && y10 >= 0 && y10 < K.this.f16031F.getHeight()) {
                K k10 = K.this;
                k10.f16027B.postDelayed(k10.f16054w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            K k11 = K.this;
            k11.f16027B.removeCallbacks(k11.f16054w);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            H h10 = K.this.f16034c;
            if (h10 == null || !p159m0.Q.O(h10) || K.this.f16034c.getCount() <= K.this.f16034c.getChildCount()) {
                return;
            }
            int childCount = K.this.f16034c.getChildCount();
            K k10 = K.this;
            if (childCount <= k10.f16046o) {
                k10.f16031F.setInputMethodMode(2);
                K.this.c();
            }
        }
    }

    public K(Context context) {
        this(context, null, R$attr.listPopupWindowStyle);
    }

    private void C() {
        View view = this.f16047p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f16047p);
            }
        }
    }

    private void N(boolean z10) {
        d.b(this.f16031F, z10);
    }

    private int q() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f16034c == null) {
            Context context = this.f16032a;
            this.f16026A = new a();
            H hS = s(context, !this.f16030E);
            this.f16034c = hS;
            Drawable drawable = this.f16051t;
            if (drawable != null) {
                hS.setSelector(drawable);
            }
            this.f16034c.setAdapter(this.f16033b);
            this.f16034c.setOnItemClickListener(this.f16052u);
            this.f16034c.setFocusable(true);
            this.f16034c.setFocusableInTouchMode(true);
            this.f16034c.setOnItemSelectedListener(new b());
            this.f16034c.setOnScrollListener(this.f16056y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f16053v;
            if (onItemSelectedListener != null) {
                this.f16034c.setOnItemSelectedListener(onItemSelectedListener);
            }
            H h10 = this.f16034c;
            View view2 = this.f16047p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f16048q;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(h10, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f16048q);
                } else {
                    linearLayout.addView(h10, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f16036e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = h10;
            }
            this.f16031F.setContentView(view);
        } else {
            View view3 = this.f16047p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f16031F.getBackground();
        if (background != null) {
            background.getPadding(this.f16028C);
            Rect rect = this.f16028C;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f16040i) {
                this.f16038g = -i14;
            }
        } else {
            this.f16028C.setEmpty();
            i10 = 0;
        }
        int iU = u(t(), this.f16038g, this.f16031F.getInputMethodMode() == 2);
        if (this.f16044m || this.f16035d == -1) {
            return iU + i10;
        }
        int i15 = this.f16036e;
        if (i15 == -2) {
            int i16 = this.f16032a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f16028C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f16032a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f16028C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f16034c.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i10 + this.f16034c.getPaddingTop() + this.f16034c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i10, boolean z10) {
        return c.a(this.f16031F, view, i10, z10);
    }

    public boolean A() {
        return this.f16031F.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.f16030E;
    }

    public void D(View view) {
        this.f16050s = view;
    }

    public void E(int i10) {
        this.f16031F.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.f16031F.getBackground();
        if (background == null) {
            Q(i10);
            return;
        }
        background.getPadding(this.f16028C);
        Rect rect = this.f16028C;
        this.f16036e = rect.left + rect.right + i10;
    }

    public void G(int i10) {
        this.f16043l = i10;
    }

    public void H(Rect rect) {
        this.f16029D = rect != null ? new Rect(rect) : null;
    }

    public void I(int i10) {
        this.f16031F.setInputMethodMode(i10);
    }

    public void J(boolean z10) {
        this.f16030E = z10;
        this.f16031F.setFocusable(z10);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.f16031F.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f16052u = onItemClickListener;
    }

    public void M(boolean z10) {
        this.f16042k = true;
        this.f16041j = z10;
    }

    public void O(int i10) {
        this.f16048q = i10;
    }

    public void P(int i10) {
        H h10 = this.f16034c;
        if (!a() || h10 == null) {
            return;
        }
        h10.setListSelectionHidden(false);
        h10.setSelection(i10);
        if (h10.getChoiceMode() != 0) {
            h10.setItemChecked(i10, true);
        }
    }

    public void Q(int i10) {
        this.f16036e = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.f16031F.isShowing();
    }

    public void b(Drawable drawable) {
        this.f16031F.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.p
    public void c() {
        int iQ = q();
        boolean zA = A();
        androidx.core.widget.h.b(this.f16031F, this.f16039h);
        if (this.f16031F.isShowing()) {
            if (p159m0.Q.O(t())) {
                int width = this.f16036e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i10 = this.f16035d;
                if (i10 == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    if (zA) {
                        this.f16031F.setWidth(this.f16036e == -1 ? -1 : 0);
                        this.f16031F.setHeight(0);
                    } else {
                        this.f16031F.setWidth(this.f16036e == -1 ? -1 : 0);
                        this.f16031F.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iQ = i10;
                }
                this.f16031F.setOutsideTouchable((this.f16045n || this.f16044m) ? false : true);
                this.f16031F.update(t(), this.f16037f, this.f16038g, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f16036e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i11 = this.f16035d;
        if (i11 == -1) {
            iQ = -1;
        } else if (i11 != -2) {
            iQ = i11;
        }
        this.f16031F.setWidth(width2);
        this.f16031F.setHeight(iQ);
        N(true);
        this.f16031F.setOutsideTouchable((this.f16045n || this.f16044m) ? false : true);
        this.f16031F.setTouchInterceptor(this.f16055x);
        if (this.f16042k) {
            androidx.core.widget.h.a(this.f16031F, this.f16041j);
        }
        d.a(this.f16031F, this.f16029D);
        androidx.core.widget.h.c(this.f16031F, t(), this.f16037f, this.f16038g, this.f16043l);
        this.f16034c.setSelection(-1);
        if (!this.f16030E || this.f16034c.isInTouchMode()) {
            r();
        }
        if (this.f16030E) {
            return;
        }
        this.f16027B.post(this.f16057z);
    }

    public int d() {
        return this.f16037f;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.f16031F.dismiss();
        C();
        this.f16031F.setContentView(null);
        this.f16034c = null;
        this.f16027B.removeCallbacks(this.f16054w);
    }

    public void f(int i10) {
        this.f16037f = i10;
    }

    public Drawable h() {
        return this.f16031F.getBackground();
    }

    public void j(int i10) {
        this.f16038g = i10;
        this.f16040i = true;
    }

    public int m() {
        if (this.f16040i) {
            return this.f16038g;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f16049r;
        if (dataSetObserver == null) {
            this.f16049r = new f();
        } else {
            ListAdapter listAdapter2 = this.f16033b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f16033b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f16049r);
        }
        H h10 = this.f16034c;
        if (h10 != null) {
            h10.setAdapter(this.f16033b);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        return this.f16034c;
    }

    public void r() {
        H h10 = this.f16034c;
        if (h10 != null) {
            h10.setListSelectionHidden(true);
            h10.requestLayout();
        }
    }

    H s(Context context, boolean z10) {
        return new H(context, z10);
    }

    public View t() {
        return this.f16050s;
    }

    public Object v() {
        if (a()) {
            return this.f16034c.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f16034c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f16034c.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f16034c.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f16036e;
    }

    public K(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public K(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f16035d = -2;
        this.f16036e = -2;
        this.f16039h = 1002;
        this.f16043l = 0;
        this.f16044m = false;
        this.f16045n = false;
        this.f16046o = Integer.MAX_VALUE;
        this.f16048q = 0;
        this.f16054w = new i();
        this.f16055x = new h();
        this.f16056y = new g();
        this.f16057z = new e();
        this.f16028C = new Rect();
        this.f16032a = context;
        this.f16027B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i10, i11);
        this.f16037f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f16038g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f16040i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C2264s c2264s = new C2264s(context, attributeSet, i10, i11);
        this.f16031F = c2264s;
        c2264s.setInputMethodMode(1);
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            H h10;
            if (i10 == -1 || (h10 = K.this.f16034c) == null) {
                return;
            }
            h10.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || K.this.A() || K.this.f16031F.getContentView() == null) {
                return;
            }
            K k10 = K.this;
            k10.f16027B.removeCallbacks(k10.f16054w);
            K.this.f16054w.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
