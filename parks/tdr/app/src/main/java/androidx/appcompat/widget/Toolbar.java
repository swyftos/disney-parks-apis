package androidx.appcompat.widget;

import Ta.C1309s;
import Ta.C1312v;
import Ta.C1314x;
import Ta.InterfaceC1313w;
import Ta.InterfaceC1316z;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1313w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f6919A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f6920B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f6921C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ArrayList<View> f6922D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ArrayList<View> f6923E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int[] f6924F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final C1314x f6925G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ArrayList<MenuItem> f6926H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    h f6927I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final ActionMenuView.e f6928J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private c0 f6929V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private C0776c f6930W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ActionMenuView f6931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f6932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f6933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f6934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f6935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f6936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f6937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f6938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f6939i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private f f6940i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f6941j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private androidx.appcompat.view.menu.m.a f6942j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6943k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    androidx.appcompat.view.menu.g.a f6944k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6945l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f6946l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6947m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private OnBackInvokedCallback f6948m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f6949n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private OnBackInvokedDispatcher f6950n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6951o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f6952o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6953p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Runnable f6954p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6955q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6956r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6957s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private P f6958t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6959u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6960v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6961w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f6962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f6963y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f6964z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f6925G.d(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f6927I;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    class c implements androidx.appcompat.view.menu.g.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f6944k0;
            return aVar != null && aVar.a(gVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (!Toolbar.this.f6931a.J()) {
                Toolbar.this.f6925G.e(gVar);
            }
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f6944k0;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.b0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    private int C(View view, int i5, int[] iArr, int i6) {
        g gVar = (g) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i5 + Math.max(0, i7);
        iArr[0] = Math.max(0, -i7);
        int iQ = q(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i5, int[] iArr, int i6) {
        g gVar = (g) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i5 - Math.max(0, i7);
        iArr[1] = Math.max(0, -i7);
        int iQ = q(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i5, int i6, int i7, int i8, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i9 = marginLayoutParams.leftMargin - iArr[0];
        int i10 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i9) + Math.max(0, i10);
        iArr[0] = Math.max(0, -i9);
        iArr[1] = Math.max(0, -i10);
        view.measure(ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + iMax + i6, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i5, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i9 >= 0) {
            if (mode != 0) {
                i9 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i9);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f6925G.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f6926H = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f6954p0);
        post(this.f6954p0);
    }

    private boolean O() {
        if (!this.f6946l0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i5) {
        boolean z4 = Ta.Q.y(this) == 1;
        int childCount = getChildCount();
        int iB = C1309s.b(i5, Ta.Q.y(this));
        list.clear();
        if (!z4) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f6972b == 0 && P(childAt) && p(gVar.f5984a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt2 = getChildAt(i7);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f6972b == 0 && P(childAt2) && p(gVar2.f5984a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z4) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f6972b = 1;
        if (!z4 || this.f6939i == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.f6923E.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i5 = 0; i5 < menu.size(); i5++) {
            arrayList.add(menu.getItem(i5));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f6958t == null) {
            this.f6958t = new P();
        }
    }

    private void i() {
        if (this.f6935e == null) {
            this.f6935e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f6931a.N() == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f6931a.getMenu();
            if (this.f6940i0 == null) {
                this.f6940i0 = new f();
            }
            this.f6931a.setExpandedActionViewsExclusive(true);
            gVar.c(this.f6940i0, this.f6941j);
            R();
        }
    }

    private void k() {
        if (this.f6931a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f6931a = actionMenuView;
            actionMenuView.setPopupTheme(this.f6943k);
            this.f6931a.setOnMenuItemClickListener(this.f6928J);
            this.f6931a.O(this.f6942j0, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f5984a = (this.f6949n & 112) | 8388613;
            this.f6931a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f6931a, false);
        }
    }

    private void l() {
        if (this.f6934d == null) {
            this.f6934d = new C0789p(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f5984a = (this.f6949n & 112) | 8388611;
            this.f6934d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i5) {
        int iY = Ta.Q.y(this);
        int iB = C1309s.b(i5, iY) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return iY == 1 ? 5 : 3;
    }

    private int q(View view, int i5) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = i5 > 0 ? (measuredHeight - i5) / 2 : 0;
        int iR = r(gVar.f5984a);
        if (iR == 48) {
            return getPaddingTop() - i6;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i6;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i7 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i7) {
            iMax = i7;
        } else {
            int i8 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i9 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i8 < i9) {
                iMax = Math.max(0, iMax - (i9 - i8));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i5) {
        int i6 = i5 & 112;
        return (i6 == 16 || i6 == 48 || i6 == 80) ? i6 : this.f6961w & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return C1312v.b(marginLayoutParams) + C1312v.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i5 = iArr[0];
        int i6 = iArr[1];
        int size = list.size();
        int i7 = 0;
        int measuredWidth = 0;
        while (i7 < size) {
            View view = list.get(i7);
            g gVar = (g) view.getLayoutParams();
            int i8 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i5;
            int i9 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i6;
            int iMax = Math.max(0, i8);
            int iMax2 = Math.max(0, i9);
            int iMax3 = Math.max(0, -i8);
            int iMax4 = Math.max(0, -i9);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i7++;
            i6 = iMax4;
            i5 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.f6923E.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f6931a;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f6931a;
        return actionMenuView != null && actionMenuView.J();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f6972b != 2 && childAt != this.f6931a) {
                removeViewAt(childCount);
                this.f6923E.add(childAt);
            }
        }
    }

    public void J(int i5, int i6) {
        h();
        this.f6958t.g(i5, i6);
    }

    public void K(androidx.appcompat.view.menu.g gVar, C0776c c0776c) {
        if (gVar == null && this.f6931a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.g gVarN = this.f6931a.N();
        if (gVarN == gVar) {
            return;
        }
        if (gVarN != null) {
            gVarN.O(this.f6930W);
            gVarN.O(this.f6940i0);
        }
        if (this.f6940i0 == null) {
            this.f6940i0 = new f();
        }
        c0776c.G(true);
        if (gVar != null) {
            gVar.c(c0776c, this.f6941j);
            gVar.c(this.f6940i0, this.f6941j);
        } else {
            c0776c.j(this.f6941j, null);
            this.f6940i0.j(this.f6941j, null);
            c0776c.g(true);
            this.f6940i0.g(true);
        }
        this.f6931a.setPopupTheme(this.f6943k);
        this.f6931a.setPresenter(c0776c);
        this.f6930W = c0776c;
        R();
    }

    public void L(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f6942j0 = aVar;
        this.f6944k0 = aVar2;
        ActionMenuView actionMenuView = this.f6931a;
        if (actionMenuView != null) {
            actionMenuView.O(aVar, aVar2);
        }
    }

    public void M(Context context, int i5) {
        this.f6947m = i5;
        TextView textView = this.f6933c;
        if (textView != null) {
            textView.setTextAppearance(context, i5);
        }
    }

    public void N(Context context, int i5) {
        this.f6945l = i5;
        TextView textView = this.f6932b;
        if (textView != null) {
            textView.setTextAppearance(context, i5);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f6931a;
        return actionMenuView != null && actionMenuView.P();
    }

    void R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z4 = v() && onBackInvokedDispatcherA != null && Ta.Q.O(this) && this.f6952o0;
            if (z4 && this.f6950n0 == null) {
                if (this.f6948m0 == null) {
                    this.f6948m0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.Z
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6991a.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f6948m0);
                this.f6950n0 = onBackInvokedDispatcherA;
                return;
            }
            if (z4 || (onBackInvokedDispatcher = this.f6950n0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f6948m0);
            this.f6950n0 = null;
        }
    }

    void a() {
        for (int size = this.f6923E.size() - 1; size >= 0; size--) {
            addView(this.f6923E.get(size));
        }
        this.f6923E.clear();
    }

    @Override // Ta.InterfaceC1313w
    public void addMenuProvider(InterfaceC1316z interfaceC1316z) {
        this.f6925G.a(interfaceC1316z);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f6931a) != null && actionMenuView.K();
    }

    public void e() {
        f fVar = this.f6940i0;
        androidx.appcompat.view.menu.i iVar = fVar == null ? null : fVar.f6970b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f6931a;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f6938h == null) {
            C0789p c0789p = new C0789p(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            this.f6938h = c0789p;
            c0789p.setImageDrawable(this.f6936f);
            this.f6938h.setContentDescription(this.f6937g);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f5984a = (this.f6949n & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f6972b = 2;
            this.f6938h.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f6938h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f6938h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f6938h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        P p5 = this.f6958t;
        if (p5 != null) {
            return p5.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i5 = this.f6960v;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        P p5 = this.f6958t;
        if (p5 != null) {
            return p5.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        P p5 = this.f6958t;
        if (p5 != null) {
            return p5.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        P p5 = this.f6958t;
        if (p5 != null) {
            return p5.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i5 = this.f6959u;
        return i5 != Integer.MIN_VALUE ? i5 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.g gVarN;
        ActionMenuView actionMenuView = this.f6931a;
        return (actionMenuView == null || (gVarN = actionMenuView.N()) == null || !gVarN.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f6960v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return Ta.Q.y(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return Ta.Q.y(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f6959u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f6935e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f6935e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f6931a.getMenu();
    }

    View getNavButtonView() {
        return this.f6934d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f6934d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f6934d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C0776c getOuterActionMenuPresenter() {
        return this.f6930W;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f6931a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f6941j;
    }

    public int getPopupTheme() {
        return this.f6943k;
    }

    public CharSequence getSubtitle() {
        return this.f6963y;
    }

    final TextView getSubtitleTextView() {
        return this.f6933c;
    }

    public CharSequence getTitle() {
        return this.f6962x;
    }

    public int getTitleMarginBottom() {
        return this.f6957s;
    }

    public int getTitleMarginEnd() {
        return this.f6955q;
    }

    public int getTitleMarginStart() {
        return this.f6953p;
    }

    public int getTitleMarginTop() {
        return this.f6956r;
    }

    final TextView getTitleTextView() {
        return this.f6932b;
    }

    public F getWrapper() {
        if (this.f6929V == null) {
            this.f6929V = new c0(this, true);
        }
        return this.f6929V;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof androidx.appcompat.app.a.C0070a) {
            return new g((androidx.appcompat.app.a.C0070a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f6954p0);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f6921C = false;
        }
        if (!this.f6921C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f6921C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f6921C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0281  */
    /* JADX WARN: Code duplicated, block: B:102:0x0284  */
    /* JADX WARN: Code duplicated, block: B:105:0x0298 A[LOOP:0: B:104:0x0296->B:105:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b6 A[LOOP:1: B:107:0x02b4->B:108:0x02b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ed A[LOOP:2: B:116:0x02eb->B:117:0x02ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0225  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:97:0x025c  */
    /* JADX WARN: Code duplicated, block: B:99:0x025f  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        int iC;
        int iD;
        int iMax;
        int iMin;
        boolean zP;
        boolean zP2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        g gVar;
        g gVar2;
        int i9;
        boolean z5;
        int i10;
        int i11;
        int paddingTop;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iMax2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int size;
        int iC2;
        int i24;
        int size2;
        int i25;
        int i26;
        int i27;
        int size3;
        boolean z6 = Ta.Q.y(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i28 = width - paddingRight;
        int[] iArr = this.f6924F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iZ = Ta.Q.z(this);
        int iMin2 = iZ >= 0 ? Math.min(iZ, i8 - i6) : 0;
        if (P(this.f6934d)) {
            if (z6) {
                iD = D(this.f6934d, i28, iArr, iMin2);
                iC = paddingLeft;
            } else {
                iC = C(this.f6934d, paddingLeft, iArr, iMin2);
            }
            if (P(this.f6938h)) {
                if (z6) {
                    iD = D(this.f6938h, iD, iArr, iMin2);
                } else {
                    iC = C(this.f6938h, iC, iArr, iMin2);
                }
            }
            if (P(this.f6931a)) {
                if (z6) {
                    iC = C(this.f6931a, iC, iArr, iMin2);
                } else {
                    iD = D(this.f6931a, iD, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iC);
            iArr[1] = Math.max(0, currentContentInsetRight - (i28 - iD));
            iMax = Math.max(iC, currentContentInsetLeft);
            iMin = Math.min(iD, i28 - currentContentInsetRight);
            if (P(this.f6939i)) {
                if (z6) {
                    iMin = D(this.f6939i, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f6939i, iMax, iArr, iMin2);
                }
            }
            if (P(this.f6935e)) {
                if (z6) {
                    iMin = D(this.f6935e, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f6935e, iMax, iArr, iMin2);
                }
            }
            zP = P(this.f6932b);
            zP2 = P(this.f6933c);
            if (zP) {
                g gVar3 = (g) this.f6932b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f6932b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zP2) {
                g gVar4 = (g) this.f6933c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.f6933c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zP || zP2) {
                if (zP) {
                    textView = this.f6932b;
                } else {
                    textView = this.f6933c;
                }
                if (zP2) {
                    textView2 = this.f6933c;
                } else {
                    textView2 = this.f6932b;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                i9 = measuredHeight;
                z5 = (!zP && this.f6932b.getMeasuredWidth() > 0) || (zP2 && this.f6933c.getMeasuredWidth() > 0);
                i10 = this.f6961w & 112;
                i11 = iMax;
                if (i10 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f6956r;
                } else if (i10 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                    i19 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i20 = this.f6956r;
                    if (iMax2 < i19 + i20) {
                        iMax2 = i19 + i20;
                    } else {
                        i21 = (((height - paddingBottom) - i9) - iMax2) - paddingTop2;
                        i22 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i23 = this.f6957s;
                        if (i21 < i22 + i23) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i23) - i21));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f6957s) - i9;
                }
                if (z6) {
                    if (z5) {
                        i16 = this.f6953p;
                    } else {
                        i16 = 0;
                    }
                    int i29 = i16 - iArr[1];
                    iMin -= Math.max(0, i29);
                    iArr[1] = Math.max(0, -i29);
                    if (zP) {
                        g gVar5 = (g) this.f6932b.getLayoutParams();
                        int measuredWidth = iMin - this.f6932b.getMeasuredWidth();
                        int measuredHeight2 = this.f6932b.getMeasuredHeight() + paddingTop;
                        this.f6932b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i17 = measuredWidth - this.f6955q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i17 = iMin;
                    }
                    if (zP2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f6933c.getLayoutParams())).topMargin;
                        this.f6933c.layout(iMin - this.f6933c.getMeasuredWidth(), i30, iMin, this.f6933c.getMeasuredHeight() + i30);
                        i18 = iMin - this.f6955q;
                    } else {
                        i18 = iMin;
                    }
                    if (z5) {
                        iMin = Math.min(i17, i18);
                    }
                    iMax = i11;
                    i13 = 0;
                } else {
                    if (z5) {
                        i12 = this.f6953p;
                    } else {
                        i12 = 0;
                    }
                    i13 = 0;
                    int i31 = i12 - iArr[0];
                    iMax = i11 + Math.max(0, i31);
                    iArr[0] = Math.max(0, -i31);
                    if (zP) {
                        g gVar6 = (g) this.f6932b.getLayoutParams();
                        int measuredWidth2 = this.f6932b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f6932b.getMeasuredHeight() + paddingTop;
                        this.f6932b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i14 = measuredWidth2 + this.f6955q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i14 = iMax;
                    }
                    if (zP2) {
                        int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f6933c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f6933c.getMeasuredWidth() + iMax;
                        this.f6933c.layout(iMax, i32, measuredWidth3, this.f6933c.getMeasuredHeight() + i32);
                        i15 = measuredWidth3 + this.f6955q;
                    } else {
                        i15 = iMax;
                    }
                    if (z5) {
                        iMax = Math.max(i14, i15);
                    }
                }
            } else {
                i13 = 0;
            }
            b(this.f6922D, 3);
            size = this.f6922D.size();
            iC2 = iMax;
            for (i24 = i13; i24 < size; i24++) {
                iC2 = C(this.f6922D.get(i24), iC2, iArr, iMin2);
            }
            b(this.f6922D, 5);
            size2 = this.f6922D.size();
            for (i25 = i13; i25 < size2; i25++) {
                iMin = D(this.f6922D.get(i25), iMin, iArr, iMin2);
            }
            b(this.f6922D, 1);
            int iU = u(this.f6922D, iArr);
            i26 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU / 2);
            i27 = iU + i26;
            if (i26 >= iC2) {
                if (i27 > iMin) {
                    iC2 = i26 - (i27 - iMin);
                } else {
                    iC2 = i26;
                }
            }
            size3 = this.f6922D.size();
            while (i13 < size3) {
                iC2 = C(this.f6922D.get(i13), iC2, iArr, iMin2);
                i13++;
            }
            this.f6922D.clear();
        }
        iC = paddingLeft;
        iD = i28;
        if (P(this.f6938h)) {
            if (z6) {
                iD = D(this.f6938h, iD, iArr, iMin2);
            } else {
                iC = C(this.f6938h, iC, iArr, iMin2);
            }
        }
        if (P(this.f6931a)) {
            if (z6) {
                iC = C(this.f6931a, iC, iArr, iMin2);
            } else {
                iD = D(this.f6931a, iD, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iC);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i28 - iD));
        iMax = Math.max(iC, currentContentInsetLeft2);
        iMin = Math.min(iD, i28 - currentContentInsetRight2);
        if (P(this.f6939i)) {
            if (z6) {
                iMin = D(this.f6939i, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f6939i, iMax, iArr, iMin2);
            }
        }
        if (P(this.f6935e)) {
            if (z6) {
                iMin = D(this.f6935e, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f6935e, iMax, iArr, iMin2);
            }
        }
        zP = P(this.f6932b);
        zP2 = P(this.f6933c);
        if (zP) {
            g gVar7 = (g) this.f6932b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.f6932b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zP2) {
            g gVar8 = (g) this.f6933c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.f6933c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zP) {
            if (zP) {
                textView = this.f6932b;
            } else {
                textView = this.f6933c;
            }
            if (zP2) {
                textView2 = this.f6933c;
            } else {
                textView2 = this.f6932b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i9 = measuredHeight;
            if (zP) {
            }
            i10 = this.f6961w & 112;
            i11 = iMax;
            if (i10 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f6956r;
            } else if (i10 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                i19 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i20 = this.f6956r;
                if (iMax2 < i19 + i20) {
                    iMax2 = i19 + i20;
                } else {
                    i21 = (((height - paddingBottom) - i9) - iMax2) - paddingTop2;
                    i22 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i23 = this.f6957s;
                    if (i21 < i22 + i23) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i23) - i21));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f6957s) - i9;
            }
            if (z6) {
                if (z5) {
                    i16 = this.f6953p;
                } else {
                    i16 = 0;
                }
                int i210 = i16 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zP) {
                    g gVar9 = (g) this.f6932b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f6932b.getMeasuredWidth();
                    int measuredHeight4 = this.f6932b.getMeasuredHeight() + paddingTop;
                    this.f6932b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i17 = measuredWidth4 - this.f6955q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i17 = iMin;
                }
                if (zP2) {
                    int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f6933c.getLayoutParams())).topMargin;
                    this.f6933c.layout(iMin - this.f6933c.getMeasuredWidth(), i33, iMin, this.f6933c.getMeasuredHeight() + i33);
                    i18 = iMin - this.f6955q;
                } else {
                    i18 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i17, i18);
                }
                iMax = i11;
                i13 = 0;
            } else {
                if (z5) {
                    i12 = this.f6953p;
                } else {
                    i12 = 0;
                }
                i13 = 0;
                int i34 = i12 - iArr[0];
                iMax = i11 + Math.max(0, i34);
                iArr[0] = Math.max(0, -i34);
                if (zP) {
                    g gVar10 = (g) this.f6932b.getLayoutParams();
                    int measuredWidth5 = this.f6932b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f6932b.getMeasuredHeight() + paddingTop;
                    this.f6932b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i14 = measuredWidth5 + this.f6955q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i14 = iMax;
                }
                if (zP2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f6933c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f6933c.getMeasuredWidth() + iMax;
                    this.f6933c.layout(iMax, i35, measuredWidth6, this.f6933c.getMeasuredHeight() + i35);
                    i15 = measuredWidth6 + this.f6955q;
                } else {
                    i15 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i14, i15);
                }
            }
        } else {
            if (zP) {
                textView = this.f6932b;
            } else {
                textView = this.f6933c;
            }
            if (zP2) {
                textView2 = this.f6933c;
            } else {
                textView2 = this.f6932b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i9 = measuredHeight;
            if (zP) {
            }
            i10 = this.f6961w & 112;
            i11 = iMax;
            if (i10 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f6956r;
            } else if (i10 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                i19 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i20 = this.f6956r;
                if (iMax2 < i19 + i20) {
                    iMax2 = i19 + i20;
                } else {
                    i21 = (((height - paddingBottom) - i9) - iMax2) - paddingTop2;
                    i22 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i23 = this.f6957s;
                    if (i21 < i22 + i23) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i23) - i21));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f6957s) - i9;
            }
            if (z6) {
                if (z5) {
                    i16 = this.f6953p;
                } else {
                    i16 = 0;
                }
                int i211 = i16 - iArr[1];
                iMin -= Math.max(0, i211);
                iArr[1] = Math.max(0, -i211);
                if (zP) {
                    g gVar11 = (g) this.f6932b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f6932b.getMeasuredWidth();
                    int measuredHeight6 = this.f6932b.getMeasuredHeight() + paddingTop;
                    this.f6932b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i17 = measuredWidth7 - this.f6955q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i17 = iMin;
                }
                if (zP2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f6933c.getLayoutParams())).topMargin;
                    this.f6933c.layout(iMin - this.f6933c.getMeasuredWidth(), i36, iMin, this.f6933c.getMeasuredHeight() + i36);
                    i18 = iMin - this.f6955q;
                } else {
                    i18 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i17, i18);
                }
                iMax = i11;
                i13 = 0;
            } else {
                if (z5) {
                    i12 = this.f6953p;
                } else {
                    i12 = 0;
                }
                i13 = 0;
                int i37 = i12 - iArr[0];
                iMax = i11 + Math.max(0, i37);
                iArr[0] = Math.max(0, -i37);
                if (zP) {
                    g gVar12 = (g) this.f6932b.getLayoutParams();
                    int measuredWidth8 = this.f6932b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f6932b.getMeasuredHeight() + paddingTop;
                    this.f6932b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i14 = measuredWidth8 + this.f6955q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i14 = iMax;
                }
                if (zP2) {
                    int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f6933c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f6933c.getMeasuredWidth() + iMax;
                    this.f6933c.layout(iMax, i38, measuredWidth9, this.f6933c.getMeasuredHeight() + i38);
                    i15 = measuredWidth9 + this.f6955q;
                } else {
                    i15 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i14, i15);
                }
            }
        }
        b(this.f6922D, 3);
        size = this.f6922D.size();
        iC2 = iMax;
        while (i24 < size) {
            iC2 = C(this.f6922D.get(i24), iC2, iArr, iMin2);
        }
        b(this.f6922D, 5);
        size2 = this.f6922D.size();
        while (i25 < size2) {
            iMin = D(this.f6922D.get(i25), iMin, iArr, iMin2);
        }
        b(this.f6922D, 1);
        int iU2 = u(this.f6922D, iArr);
        i26 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU2 / 2);
        i27 = iU2 + i26;
        if (i26 >= iC2) {
            if (i27 > iMin) {
                iC2 = i26 - (i27 - iMin);
            } else {
                iC2 = i26;
            }
        }
        size3 = this.f6922D.size();
        while (i13 < size3) {
            iC2 = C(this.f6922D.get(i13), iC2, iArr, iMin2);
            i13++;
        }
        this.f6922D.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f6924F;
        boolean zB = f0.b(this);
        int i7 = !zB ? 1 : 0;
        if (P(this.f6934d)) {
            F(this.f6934d, i5, 0, i6, 0, this.f6951o);
            measuredWidth = this.f6934d.getMeasuredWidth() + s(this.f6934d);
            iMax = Math.max(0, this.f6934d.getMeasuredHeight() + t(this.f6934d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f6934d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (P(this.f6938h)) {
            F(this.f6938h, i5, 0, i6, 0, this.f6951o);
            measuredWidth = this.f6938h.getMeasuredWidth() + s(this.f6938h);
            iMax = Math.max(iMax, this.f6938h.getMeasuredHeight() + t(this.f6938h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f6938h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (P(this.f6931a)) {
            F(this.f6931a, i5, iMax3, i6, 0, this.f6951o);
            measuredWidth2 = this.f6931a.getMeasuredWidth() + s(this.f6931a);
            iMax = Math.max(iMax, this.f6931a.getMeasuredHeight() + t(this.f6931a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f6931a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i7] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (P(this.f6939i)) {
            iArr = iArr2;
            iMax4 += E(this.f6939i, i5, iMax4, i6, 0, iArr);
            iMax = Math.max(iMax, this.f6939i.getMeasuredHeight() + t(this.f6939i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f6939i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (P(this.f6935e)) {
            iMax4 += E(this.f6935e, i5, iMax4, i6, 0, iArr);
            iMax = Math.max(iMax, this.f6935e.getMeasuredHeight() + t(this.f6935e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f6935e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (((g) childAt.getLayoutParams()).f6972b == 0 && P(childAt)) {
                iMax4 += E(childAt, i5, iMax4, i6, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i9 = iMax4;
        int i10 = this.f6956r + this.f6957s;
        int i11 = this.f6953p + this.f6955q;
        if (P(this.f6932b)) {
            E(this.f6932b, i5, i9 + i11, i6, i10, iArr);
            int measuredWidth3 = this.f6932b.getMeasuredWidth() + s(this.f6932b);
            int measuredHeight2 = this.f6932b.getMeasuredHeight() + t(this.f6932b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f6932b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (P(this.f6933c)) {
            iMax2 = Math.max(iMax2, E(this.f6933c, i5, i9 + i11, i6, i10 + measuredHeight, iArr));
            measuredHeight += this.f6933c.getMeasuredHeight() + t(this.f6933c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f6933c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i9 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i5, (-16777216) & iCombineMeasuredStates2), O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i6, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f6931a;
        androidx.appcompat.view.menu.g gVarN = actionMenuView != null ? actionMenuView.N() : null;
        int i5 = iVar.f6973c;
        if (i5 != 0 && this.f6940i0 != null && gVarN != null && (menuItemFindItem = gVarN.findItem(i5)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f6974d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i5) {
        super.onRtlPropertiesChanged(i5);
        h();
        this.f6958t.f(i5 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        i iVar2 = new i(super.onSaveInstanceState());
        f fVar = this.f6940i0;
        if (fVar != null && (iVar = fVar.f6970b) != null) {
            iVar2.f6973c = iVar.getItemId();
        }
        iVar2.f6974d = B();
        return iVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6920B = false;
        }
        if (!this.f6920B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f6920B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f6920B = false;
        }
        return true;
    }

    @Override // Ta.InterfaceC1313w
    public void removeMenuProvider(InterfaceC1316z interfaceC1316z) {
        this.f6925G.f(interfaceC1316z);
    }

    public void setBackInvokedCallbackEnabled(boolean z4) {
        if (this.f6952o0 != z4) {
            this.f6952o0 = z4;
            R();
        }
    }

    public void setCollapseContentDescription(int i5) {
        setCollapseContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setCollapseIcon(int i5) {
        setCollapseIcon(p021e.a.b(getContext(), i5));
    }

    public void setCollapsible(boolean z4) {
        this.f6946l0 = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.f6960v) {
            this.f6960v = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i5) {
        if (i5 < 0) {
            i5 = Integer.MIN_VALUE;
        }
        if (i5 != this.f6959u) {
            this.f6959u = i5;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i5) {
        setLogo(p021e.a.b(getContext(), i5));
    }

    public void setLogoDescription(int i5) {
        setLogoDescription(getContext().getText(i5));
    }

    public void setNavigationContentDescription(int i5) {
        setNavigationContentDescription(i5 != 0 ? getContext().getText(i5) : null);
    }

    public void setNavigationIcon(int i5) {
        setNavigationIcon(p021e.a.b(getContext(), i5));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f6934d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f6927I = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f6931a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i5) {
        if (this.f6943k != i5) {
            this.f6943k = i5;
            if (i5 == 0) {
                this.f6941j = getContext();
            } else {
                this.f6941j = new ContextThemeWrapper(getContext(), i5);
            }
        }
    }

    public void setSubtitle(int i5) {
        setSubtitle(getContext().getText(i5));
    }

    public void setSubtitleTextColor(int i5) {
        setSubtitleTextColor(ColorStateList.valueOf(i5));
    }

    public void setTitle(int i5) {
        setTitle(getContext().getText(i5));
    }

    public void setTitleMarginBottom(int i5) {
        this.f6957s = i5;
        requestLayout();
    }

    public void setTitleMarginEnd(int i5) {
        this.f6955q = i5;
        requestLayout();
    }

    public void setTitleMarginStart(int i5) {
        this.f6953p = i5;
        requestLayout();
    }

    public void setTitleMarginTop(int i5) {
        this.f6956r = i5;
        requestLayout();
    }

    public void setTitleTextColor(int i5) {
        setTitleTextColor(ColorStateList.valueOf(i5));
    }

    public boolean v() {
        f fVar = this.f6940i0;
        return (fVar == null || fVar.f6970b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f6931a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void x(int i5) {
        getMenuInflater().inflate(i5, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it = this.f6926H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        G();
    }

    public static class g extends androidx.appcompat.app.a.C0070a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6972b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6972b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i5, int i6) {
            super(i5, i6);
            this.f6972b = 0;
            this.f5984a = 8388627;
        }

        public g(g gVar) {
            super((androidx.appcompat.app.a.C0070a) gVar);
            this.f6972b = 0;
            this.f6972b = gVar.f6972b;
        }

        public g(androidx.appcompat.app.a.C0070a c0070a) {
            super(c0070a);
            this.f6972b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6972b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6972b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6961w = 8388627;
        this.f6922D = new ArrayList<>();
        this.f6923E = new ArrayList<>();
        this.f6924F = new int[2];
        this.f6925G = new C1314x(new Runnable() { // from class: androidx.appcompat.widget.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f7003a.y();
            }
        });
        this.f6926H = new ArrayList<>();
        this.f6928J = new a();
        this.f6954p0 = new b();
        Y yV = Y.v(getContext(), attributeSet, R$styleable.Toolbar, i5, 0);
        Ta.Q.i0(this, context, R$styleable.Toolbar, attributeSet, yV.r(), i5, 0);
        this.f6945l = yV.n(R$styleable.Toolbar_titleTextAppearance, 0);
        this.f6947m = yV.n(R$styleable.Toolbar_subtitleTextAppearance, 0);
        this.f6961w = yV.l(R$styleable.Toolbar_android_gravity, this.f6961w);
        this.f6949n = yV.l(R$styleable.Toolbar_buttonGravity, 48);
        int iE = yV.e(R$styleable.Toolbar_titleMargin, 0);
        iE = yV.s(R$styleable.Toolbar_titleMargins) ? yV.e(R$styleable.Toolbar_titleMargins, iE) : iE;
        this.f6957s = iE;
        this.f6956r = iE;
        this.f6955q = iE;
        this.f6953p = iE;
        int iE2 = yV.e(R$styleable.Toolbar_titleMarginStart, -1);
        if (iE2 >= 0) {
            this.f6953p = iE2;
        }
        int iE3 = yV.e(R$styleable.Toolbar_titleMarginEnd, -1);
        if (iE3 >= 0) {
            this.f6955q = iE3;
        }
        int iE4 = yV.e(R$styleable.Toolbar_titleMarginTop, -1);
        if (iE4 >= 0) {
            this.f6956r = iE4;
        }
        int iE5 = yV.e(R$styleable.Toolbar_titleMarginBottom, -1);
        if (iE5 >= 0) {
            this.f6957s = iE5;
        }
        this.f6951o = yV.f(R$styleable.Toolbar_maxButtonHeight, -1);
        int iE6 = yV.e(R$styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int iE7 = yV.e(R$styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int iF = yV.f(R$styleable.Toolbar_contentInsetLeft, 0);
        int iF2 = yV.f(R$styleable.Toolbar_contentInsetRight, 0);
        h();
        this.f6958t.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f6958t.g(iE6, iE7);
        }
        this.f6959u = yV.e(R$styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f6960v = yV.e(R$styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f6936f = yV.g(R$styleable.Toolbar_collapseIcon);
        this.f6937g = yV.p(R$styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceP = yV.p(R$styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = yV.p(R$styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f6941j = getContext();
        setPopupTheme(yV.n(R$styleable.Toolbar_popupTheme, 0));
        Drawable drawableG = yV.g(R$styleable.Toolbar_navigationIcon);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = yV.p(R$styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = yV.g(R$styleable.Toolbar_logo);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = yV.p(R$styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        if (yV.s(R$styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(yV.c(R$styleable.Toolbar_titleTextColor));
        }
        if (yV.s(R$styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(yV.c(R$styleable.Toolbar_subtitleTextColor));
        }
        if (yV.s(R$styleable.Toolbar_menu)) {
            x(yV.n(R$styleable.Toolbar_menu, 0));
        }
        yV.w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f6938h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f6938h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f6938h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f6936f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f6935e)) {
                c(this.f6935e, true);
            }
        } else {
            ImageView imageView = this.f6935e;
            if (imageView != null && z(imageView)) {
                removeView(this.f6935e);
                this.f6923E.remove(this.f6935e);
            }
        }
        ImageView imageView2 = this.f6935e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f6935e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f6934d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            d0.a(this.f6934d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f6934d)) {
                c(this.f6934d, true);
            }
        } else {
            ImageButton imageButton = this.f6934d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f6934d);
                this.f6923E.remove(this.f6934d);
            }
        }
        ImageButton imageButton2 = this.f6934d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f6933c;
            if (textView != null && z(textView)) {
                removeView(this.f6933c);
                this.f6923E.remove(this.f6933c);
            }
        } else {
            if (this.f6933c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f6933c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f6933c.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f6947m;
                if (i5 != 0) {
                    this.f6933c.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.f6919A;
                if (colorStateList != null) {
                    this.f6933c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f6933c)) {
                c(this.f6933c, true);
            }
        }
        TextView textView2 = this.f6933c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f6963y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f6919A = colorStateList;
        TextView textView = this.f6933c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f6932b;
            if (textView != null && z(textView)) {
                removeView(this.f6932b);
                this.f6923E.remove(this.f6932b);
            }
        } else {
            if (this.f6932b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f6932b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f6932b.setEllipsize(TextUtils.TruncateAt.END);
                int i5 = this.f6945l;
                if (i5 != 0) {
                    this.f6932b.setTextAppearance(context, i5);
                }
                ColorStateList colorStateList = this.f6964z;
                if (colorStateList != null) {
                    this.f6932b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f6932b)) {
                c(this.f6932b, true);
            }
        }
        TextView textView2 = this.f6932b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f6962x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f6964z = colorStateList;
        TextView textView = this.f6932b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends p095t0.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f6974d;

        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i5) {
                return new i[i5];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f6973c = parcel.readInt();
            this.f6974d = parcel.readInt() != 0;
        }

        @Override // p095t0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f6973c);
            parcel.writeInt(this.f6974d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    private class f implements androidx.appcompat.view.menu.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.g f6969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.i f6970b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean d(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f6938h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f6938h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f6938h);
            }
            Toolbar.this.f6939i = iVar.getActionView();
            this.f6970b = iVar;
            ViewParent parent2 = Toolbar.this.f6939i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f6939i);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f5984a = (toolbar4.f6949n & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f6972b = 2;
                toolbar4.f6939i.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f6939i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            iVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f6939i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).b();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean f(androidx.appcompat.view.menu.r rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public void g(boolean z4) {
            if (this.f6970b != null) {
                androidx.appcompat.view.menu.g gVar = this.f6969a;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        if (this.f6969a.getItem(i5) == this.f6970b) {
                            return;
                        }
                    }
                }
                i(this.f6969a, this.f6970b);
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean h() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean i(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            KeyEvent.Callback callback = Toolbar.this.f6939i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f6939i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f6938h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f6939i = null;
            toolbar3.a();
            this.f6970b = null;
            Toolbar.this.requestLayout();
            iVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public void j(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f6969a;
            if (gVar2 != null && (iVar = this.f6970b) != null) {
                gVar2.f(iVar);
            }
            this.f6969a = gVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
        }
    }
}
