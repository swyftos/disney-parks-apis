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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class K implements androidx.appcompat.view.menu.p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Runnable f6674A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final Handler f6675B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Rect f6676C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Rect f6677D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f6678E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    PopupWindow f6679F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f6681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    H f6682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f6694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f6695p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6696q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f6697r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f6698s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f6699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f6700u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f6701v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final i f6702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final h f6703x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final g f6704y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f6705z;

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
        static int a(PopupWindow popupWindow, View view, int i5, boolean z4) {
            return popupWindow.getMaxAvailableHeight(view, i5, z4);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z4) {
            popupWindow.setIsClippedToScreen(z4);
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
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = K.this.f6679F) != null && popupWindow.isShowing() && x4 >= 0 && x4 < K.this.f6679F.getWidth() && y4 >= 0 && y4 < K.this.f6679F.getHeight()) {
                K k5 = K.this;
                k5.f6675B.postDelayed(k5.f6702w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            K k6 = K.this;
            k6.f6675B.removeCallbacks(k6.f6702w);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            H h5 = K.this.f6682c;
            if (h5 == null || !Ta.Q.O(h5) || K.this.f6682c.getCount() <= K.this.f6682c.getChildCount()) {
                return;
            }
            int childCount = K.this.f6682c.getChildCount();
            K k5 = K.this;
            if (childCount <= k5.f6694o) {
                k5.f6679F.setInputMethodMode(2);
                K.this.c();
            }
        }
    }

    public K(Context context) {
        this(context, null, R$attr.listPopupWindowStyle);
    }

    private void C() {
        View view = this.f6695p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f6695p);
            }
        }
    }

    private void N(boolean z4) {
        d.b(this.f6679F, z4);
    }

    private int q() {
        int measuredHeight;
        int i5;
        int iMakeMeasureSpec;
        View view;
        int i6;
        if (this.f6682c == null) {
            Context context = this.f6680a;
            this.f6674A = new a();
            H hS = s(context, !this.f6678E);
            this.f6682c = hS;
            Drawable drawable = this.f6699t;
            if (drawable != null) {
                hS.setSelector(drawable);
            }
            this.f6682c.setAdapter(this.f6681b);
            this.f6682c.setOnItemClickListener(this.f6700u);
            this.f6682c.setFocusable(true);
            this.f6682c.setFocusableInTouchMode(true);
            this.f6682c.setOnItemSelectedListener(new b());
            this.f6682c.setOnScrollListener(this.f6704y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f6701v;
            if (onItemSelectedListener != null) {
                this.f6682c.setOnItemSelectedListener(onItemSelectedListener);
            }
            H h5 = this.f6682c;
            View view2 = this.f6695p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i7 = this.f6696q;
                if (i7 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(h5, layoutParams);
                } else if (i7 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f6696q);
                } else {
                    linearLayout.addView(h5, layoutParams);
                    linearLayout.addView(view2);
                }
                int i8 = this.f6684e;
                if (i8 >= 0) {
                    i6 = Integer.MIN_VALUE;
                } else {
                    i8 = 0;
                    i6 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i8, i6), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = h5;
            }
            this.f6679F.setContentView(view);
        } else {
            View view3 = this.f6695p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f6679F.getBackground();
        if (background != null) {
            background.getPadding(this.f6676C);
            Rect rect = this.f6676C;
            int i9 = rect.top;
            i5 = rect.bottom + i9;
            if (!this.f6688i) {
                this.f6686g = -i9;
            }
        } else {
            this.f6676C.setEmpty();
            i5 = 0;
        }
        int iU = u(t(), this.f6686g, this.f6679F.getInputMethodMode() == 2);
        if (this.f6692m || this.f6683d == -1) {
            return iU + i5;
        }
        int i10 = this.f6684e;
        if (i10 == -2) {
            int i11 = this.f6680a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f6676C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i10 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        } else {
            int i12 = this.f6680a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f6676C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f6682c.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i5 + this.f6682c.getPaddingTop() + this.f6682c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i5, boolean z4) {
        return c.a(this.f6679F, view, i5, z4);
    }

    public boolean A() {
        return this.f6679F.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.f6678E;
    }

    public void D(View view) {
        this.f6698s = view;
    }

    public void E(int i5) {
        this.f6679F.setAnimationStyle(i5);
    }

    public void F(int i5) {
        Drawable background = this.f6679F.getBackground();
        if (background == null) {
            Q(i5);
            return;
        }
        background.getPadding(this.f6676C);
        Rect rect = this.f6676C;
        this.f6684e = rect.left + rect.right + i5;
    }

    public void G(int i5) {
        this.f6691l = i5;
    }

    public void H(Rect rect) {
        this.f6677D = rect != null ? new Rect(rect) : null;
    }

    public void I(int i5) {
        this.f6679F.setInputMethodMode(i5);
    }

    public void J(boolean z4) {
        this.f6678E = z4;
        this.f6679F.setFocusable(z4);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.f6679F.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f6700u = onItemClickListener;
    }

    public void M(boolean z4) {
        this.f6690k = true;
        this.f6689j = z4;
    }

    public void O(int i5) {
        this.f6696q = i5;
    }

    public void P(int i5) {
        H h5 = this.f6682c;
        if (!a() || h5 == null) {
            return;
        }
        h5.setListSelectionHidden(false);
        h5.setSelection(i5);
        if (h5.getChoiceMode() != 0) {
            h5.setItemChecked(i5, true);
        }
    }

    public void Q(int i5) {
        this.f6684e = i5;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.f6679F.isShowing();
    }

    public void b(Drawable drawable) {
        this.f6679F.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.p
    public void c() {
        int iQ = q();
        boolean zA = A();
        androidx.core.widget.h.b(this.f6679F, this.f6687h);
        if (this.f6679F.isShowing()) {
            if (Ta.Q.O(t())) {
                int width = this.f6684e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i5 = this.f6683d;
                if (i5 == -1) {
                    if (!zA) {
                        iQ = -1;
                    }
                    if (zA) {
                        this.f6679F.setWidth(this.f6684e == -1 ? -1 : 0);
                        this.f6679F.setHeight(0);
                    } else {
                        this.f6679F.setWidth(this.f6684e == -1 ? -1 : 0);
                        this.f6679F.setHeight(-1);
                    }
                } else if (i5 != -2) {
                    iQ = i5;
                }
                this.f6679F.setOutsideTouchable((this.f6693n || this.f6692m) ? false : true);
                this.f6679F.update(t(), this.f6685f, this.f6686g, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f6684e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i6 = this.f6683d;
        if (i6 == -1) {
            iQ = -1;
        } else if (i6 != -2) {
            iQ = i6;
        }
        this.f6679F.setWidth(width2);
        this.f6679F.setHeight(iQ);
        N(true);
        this.f6679F.setOutsideTouchable((this.f6693n || this.f6692m) ? false : true);
        this.f6679F.setTouchInterceptor(this.f6703x);
        if (this.f6690k) {
            androidx.core.widget.h.a(this.f6679F, this.f6689j);
        }
        d.a(this.f6679F, this.f6677D);
        androidx.core.widget.h.c(this.f6679F, t(), this.f6685f, this.f6686g, this.f6691l);
        this.f6682c.setSelection(-1);
        if (!this.f6678E || this.f6682c.isInTouchMode()) {
            r();
        }
        if (this.f6678E) {
            return;
        }
        this.f6675B.post(this.f6705z);
    }

    public int d() {
        return this.f6685f;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.f6679F.dismiss();
        C();
        this.f6679F.setContentView(null);
        this.f6682c = null;
        this.f6675B.removeCallbacks(this.f6702w);
    }

    public void f(int i5) {
        this.f6685f = i5;
    }

    public Drawable h() {
        return this.f6679F.getBackground();
    }

    public void j(int i5) {
        this.f6686g = i5;
        this.f6688i = true;
    }

    public int m() {
        if (this.f6688i) {
            return this.f6686g;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f6697r;
        if (dataSetObserver == null) {
            this.f6697r = new f();
        } else {
            ListAdapter listAdapter2 = this.f6681b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f6681b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f6697r);
        }
        H h5 = this.f6682c;
        if (h5 != null) {
            h5.setAdapter(this.f6681b);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        return this.f6682c;
    }

    public void r() {
        H h5 = this.f6682c;
        if (h5 != null) {
            h5.setListSelectionHidden(true);
            h5.requestLayout();
        }
    }

    H s(Context context, boolean z4) {
        return new H(context, z4);
    }

    public View t() {
        return this.f6698s;
    }

    public Object v() {
        if (a()) {
            return this.f6682c.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (a()) {
            return this.f6682c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (a()) {
            return this.f6682c.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (a()) {
            return this.f6682c.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f6684e;
    }

    public K(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public K(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f6683d = -2;
        this.f6684e = -2;
        this.f6687h = 1002;
        this.f6691l = 0;
        this.f6692m = false;
        this.f6693n = false;
        this.f6694o = Integer.MAX_VALUE;
        this.f6696q = 0;
        this.f6702w = new i();
        this.f6703x = new h();
        this.f6704y = new g();
        this.f6705z = new e();
        this.f6676C = new Rect();
        this.f6680a = context;
        this.f6675B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i5, i6);
        this.f6685f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f6686g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f6688i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0791s c0791s = new C0791s(context, attributeSet, i5, i6);
        this.f6679F = c0791s;
        c0791s.setInputMethodMode(1);
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
            H h5;
            if (i5 == -1 || (h5 = K.this.f6682c) == null) {
                return;
            }
            h5.setListSelectionHidden(false);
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
        public void onScrollStateChanged(AbsListView absListView, int i5) {
            if (i5 != 1 || K.this.A() || K.this.f6679F.getContentView() == null) {
                return;
            }
            K k5 = K.this;
            k5.f6675B.removeCallbacks(k5.f6702w);
            K.this.f6702w.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i5, int i6, int i7) {
        }
    }
}
