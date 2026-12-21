package androidx.appcompat.widget;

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
import p159m0.C4523s;
import p159m0.C4526v;
import p159m0.C4528x;
import p159m0.InterfaceC4527w;
import p159m0.InterfaceC4530z;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC4527w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f16271A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f16272B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f16273C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ArrayList<View> f16274D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ArrayList<View> f16275E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int[] f16276F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final C4528x f16277G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ArrayList<MenuItem> f16278H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    h f16279I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final ActionMenuView.e f16280J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private c0 f16281V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private C2249c f16282W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ActionMenuView f16283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f16284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f16285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f16286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f16287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f16288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f16289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f16290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f16291i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private f f16292i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f16293j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private androidx.appcompat.view.menu.m.a f16294j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16295k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    androidx.appcompat.view.menu.g.a f16296k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16297l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f16298l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16299m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private OnBackInvokedCallback f16300m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f16301n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private OnBackInvokedDispatcher f16302n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16303o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f16304o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16305p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Runnable f16306p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f16308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f16309s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private P f16310t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f16312v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f16313w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f16314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f16315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f16316z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f16277G.d(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f16279I;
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
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f16296k0;
            return aVar != null && aVar.a(gVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (!Toolbar.this.f16283a.J()) {
                Toolbar.this.f16277G.e(gVar);
            }
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f16296k0;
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

    private int C(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iQ = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iQ = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f16277G.b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f16278H = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f16306p0);
        post(this.f16306p0);
    }

    private boolean O() {
        if (!this.f16298l0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i10) {
        boolean z10 = p159m0.Q.y(this) == 1;
        int childCount = getChildCount();
        int iB = C4523s.b(i10, p159m0.Q.y(this));
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f16324b == 0 && P(childAt) && p(gVar.f15336a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f16324b == 0 && P(childAt2) && p(gVar2.f15336a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z10) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f16324b = 1;
        if (!z10 || this.f16291i == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.f16275E.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f16310t == null) {
            this.f16310t = new P();
        }
    }

    private void i() {
        if (this.f16287e == null) {
            this.f16287e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f16283a.N() == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f16283a.getMenu();
            if (this.f16292i0 == null) {
                this.f16292i0 = new f();
            }
            this.f16283a.setExpandedActionViewsExclusive(true);
            gVar.c(this.f16292i0, this.f16293j);
            R();
        }
    }

    private void k() {
        if (this.f16283a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f16283a = actionMenuView;
            actionMenuView.setPopupTheme(this.f16295k);
            this.f16283a.setOnMenuItemClickListener(this.f16280J);
            this.f16283a.O(this.f16294j0, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f15336a = (this.f16301n & 112) | 8388613;
            this.f16283a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f16283a, false);
        }
    }

    private void l() {
        if (this.f16286d == null) {
            this.f16286d = new C2262p(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f15336a = (this.f16301n & 112) | 8388611;
            this.f16286d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i10) {
        int iY = p159m0.Q.y(this);
        int iB = C4523s.b(i10, iY) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return iY == 1 ? 5 : 3;
    }

    private int q(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iR = r(gVar.f15336a);
        if (iR == 48) {
            return getPaddingTop() - i11;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f16313w & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return C4526v.b(marginLayoutParams) + C4526v.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.f16275E.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f16283a;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f16283a;
        return actionMenuView != null && actionMenuView.J();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f16324b != 2 && childAt != this.f16283a) {
                removeViewAt(childCount);
                this.f16275E.add(childAt);
            }
        }
    }

    public void J(int i10, int i11) {
        h();
        this.f16310t.g(i10, i11);
    }

    public void K(androidx.appcompat.view.menu.g gVar, C2249c c2249c) {
        if (gVar == null && this.f16283a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.g gVarN = this.f16283a.N();
        if (gVarN == gVar) {
            return;
        }
        if (gVarN != null) {
            gVarN.O(this.f16282W);
            gVarN.O(this.f16292i0);
        }
        if (this.f16292i0 == null) {
            this.f16292i0 = new f();
        }
        c2249c.G(true);
        if (gVar != null) {
            gVar.c(c2249c, this.f16293j);
            gVar.c(this.f16292i0, this.f16293j);
        } else {
            c2249c.j(this.f16293j, null);
            this.f16292i0.j(this.f16293j, null);
            c2249c.g(true);
            this.f16292i0.g(true);
        }
        this.f16283a.setPopupTheme(this.f16295k);
        this.f16283a.setPresenter(c2249c);
        this.f16282W = c2249c;
        R();
    }

    public void L(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f16294j0 = aVar;
        this.f16296k0 = aVar2;
        ActionMenuView actionMenuView = this.f16283a;
        if (actionMenuView != null) {
            actionMenuView.O(aVar, aVar2);
        }
    }

    public void M(Context context, int i10) {
        this.f16299m = i10;
        TextView textView = this.f16285c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void N(Context context, int i10) {
        this.f16297l = i10;
        TextView textView = this.f16284b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f16283a;
        return actionMenuView != null && actionMenuView.P();
    }

    void R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z10 = v() && onBackInvokedDispatcherA != null && p159m0.Q.O(this) && this.f16304o0;
            if (z10 && this.f16302n0 == null) {
                if (this.f16300m0 == null) {
                    this.f16300m0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.Z
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f16343a.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f16300m0);
                this.f16302n0 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f16302n0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f16300m0);
            this.f16302n0 = null;
        }
    }

    void a() {
        for (int size = this.f16275E.size() - 1; size >= 0; size--) {
            addView(this.f16275E.get(size));
        }
        this.f16275E.clear();
    }

    @Override // p159m0.InterfaceC4527w
    public void addMenuProvider(InterfaceC4530z interfaceC4530z) {
        this.f16277G.a(interfaceC4530z);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f16283a) != null && actionMenuView.K();
    }

    public void e() {
        f fVar = this.f16292i0;
        androidx.appcompat.view.menu.i iVar = fVar == null ? null : fVar.f16322b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f16283a;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f16290h == null) {
            C2262p c2262p = new C2262p(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            this.f16290h = c2262p;
            c2262p.setImageDrawable(this.f16288f);
            this.f16290h.setContentDescription(this.f16289g);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f15336a = (this.f16301n & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f16324b = 2;
            this.f16290h.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f16290h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f16290h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f16290h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        P p10 = this.f16310t;
        if (p10 != null) {
            return p10.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f16312v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        P p10 = this.f16310t;
        if (p10 != null) {
            return p10.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        P p10 = this.f16310t;
        if (p10 != null) {
            return p10.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        P p10 = this.f16310t;
        if (p10 != null) {
            return p10.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f16311u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.g gVarN;
        ActionMenuView actionMenuView = this.f16283a;
        return (actionMenuView == null || (gVarN = actionMenuView.N()) == null || !gVarN.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f16312v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return p159m0.Q.y(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return p159m0.Q.y(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f16311u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f16287e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f16287e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f16283a.getMenu();
    }

    View getNavButtonView() {
        return this.f16286d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f16286d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f16286d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C2249c getOuterActionMenuPresenter() {
        return this.f16282W;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f16283a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f16293j;
    }

    public int getPopupTheme() {
        return this.f16295k;
    }

    public CharSequence getSubtitle() {
        return this.f16315y;
    }

    final TextView getSubtitleTextView() {
        return this.f16285c;
    }

    public CharSequence getTitle() {
        return this.f16314x;
    }

    public int getTitleMarginBottom() {
        return this.f16309s;
    }

    public int getTitleMarginEnd() {
        return this.f16307q;
    }

    public int getTitleMarginStart() {
        return this.f16305p;
    }

    public int getTitleMarginTop() {
        return this.f16308r;
    }

    final TextView getTitleTextView() {
        return this.f16284b;
    }

    public F getWrapper() {
        if (this.f16281V == null) {
            this.f16281V = new c0(this, true);
        }
        return this.f16281V;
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
        if (layoutParams instanceof androidx.appcompat.app.a.C0186a) {
            return new g((androidx.appcompat.app.a.C0186a) layoutParams);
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
        removeCallbacks(this.f16306p0);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f16273C = false;
        }
        if (!this.f16273C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f16273C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f16273C = false;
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
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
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
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iMax2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int iC2;
        int i29;
        int size2;
        int i30;
        int i31;
        int i32;
        int size3;
        boolean z12 = p159m0.Q.y(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f16276F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iZ = p159m0.Q.z(this);
        int iMin2 = iZ >= 0 ? Math.min(iZ, i13 - i11) : 0;
        if (P(this.f16286d)) {
            if (z12) {
                iD = D(this.f16286d, i33, iArr, iMin2);
                iC = paddingLeft;
            } else {
                iC = C(this.f16286d, paddingLeft, iArr, iMin2);
            }
            if (P(this.f16290h)) {
                if (z12) {
                    iD = D(this.f16290h, iD, iArr, iMin2);
                } else {
                    iC = C(this.f16290h, iC, iArr, iMin2);
                }
            }
            if (P(this.f16283a)) {
                if (z12) {
                    iC = C(this.f16283a, iC, iArr, iMin2);
                } else {
                    iD = D(this.f16283a, iD, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iC);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iD));
            iMax = Math.max(iC, currentContentInsetLeft);
            iMin = Math.min(iD, i33 - currentContentInsetRight);
            if (P(this.f16291i)) {
                if (z12) {
                    iMin = D(this.f16291i, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f16291i, iMax, iArr, iMin2);
                }
            }
            if (P(this.f16287e)) {
                if (z12) {
                    iMin = D(this.f16287e, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f16287e, iMax, iArr, iMin2);
                }
            }
            zP = P(this.f16284b);
            zP2 = P(this.f16285c);
            if (zP) {
                g gVar3 = (g) this.f16284b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f16284b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zP2) {
                g gVar4 = (g) this.f16285c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.f16285c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zP || zP2) {
                if (zP) {
                    textView = this.f16284b;
                } else {
                    textView = this.f16285c;
                }
                if (zP2) {
                    textView2 = this.f16285c;
                } else {
                    textView2 = this.f16284b;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zP && this.f16284b.getMeasuredWidth() > 0) || (zP2 && this.f16285c.getMeasuredWidth() > 0);
                i15 = this.f16313w & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f16308r;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i25 = this.f16308r;
                    if (iMax2 < i24 + i25) {
                        iMax2 = i24 + i25;
                    } else {
                        i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i28 = this.f16309s;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f16309s) - i14;
                }
                if (z12) {
                    if (z11) {
                        i21 = this.f16305p;
                    } else {
                        i21 = 0;
                    }
                    int i34 = i21 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zP) {
                        g gVar5 = (g) this.f16284b.getLayoutParams();
                        int measuredWidth = iMin - this.f16284b.getMeasuredWidth();
                        int measuredHeight2 = this.f16284b.getMeasuredHeight() + paddingTop;
                        this.f16284b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i22 = measuredWidth - this.f16307q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i22 = iMin;
                    }
                    if (zP2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f16285c.getLayoutParams())).topMargin;
                        this.f16285c.layout(iMin - this.f16285c.getMeasuredWidth(), i35, iMin, this.f16285c.getMeasuredHeight() + i35);
                        i23 = iMin - this.f16307q;
                    } else {
                        i23 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i22, i23);
                    }
                    iMax = i16;
                    i18 = 0;
                } else {
                    if (z11) {
                        i17 = this.f16305p;
                    } else {
                        i17 = 0;
                    }
                    i18 = 0;
                    int i36 = i17 - iArr[0];
                    iMax = i16 + Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zP) {
                        g gVar6 = (g) this.f16284b.getLayoutParams();
                        int measuredWidth2 = this.f16284b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f16284b.getMeasuredHeight() + paddingTop;
                        this.f16284b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i19 = measuredWidth2 + this.f16307q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zP2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f16285c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f16285c.getMeasuredWidth() + iMax;
                        this.f16285c.layout(iMax, i37, measuredWidth3, this.f16285c.getMeasuredHeight() + i37);
                        i20 = measuredWidth3 + this.f16307q;
                    } else {
                        i20 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i20);
                    }
                }
            } else {
                i18 = 0;
            }
            b(this.f16274D, 3);
            size = this.f16274D.size();
            iC2 = iMax;
            for (i29 = i18; i29 < size; i29++) {
                iC2 = C(this.f16274D.get(i29), iC2, iArr, iMin2);
            }
            b(this.f16274D, 5);
            size2 = this.f16274D.size();
            for (i30 = i18; i30 < size2; i30++) {
                iMin = D(this.f16274D.get(i30), iMin, iArr, iMin2);
            }
            b(this.f16274D, 1);
            int iU = u(this.f16274D, iArr);
            i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU / 2);
            i32 = iU + i31;
            if (i31 >= iC2) {
                if (i32 > iMin) {
                    iC2 = i31 - (i32 - iMin);
                } else {
                    iC2 = i31;
                }
            }
            size3 = this.f16274D.size();
            while (i18 < size3) {
                iC2 = C(this.f16274D.get(i18), iC2, iArr, iMin2);
                i18++;
            }
            this.f16274D.clear();
        }
        iC = paddingLeft;
        iD = i33;
        if (P(this.f16290h)) {
            if (z12) {
                iD = D(this.f16290h, iD, iArr, iMin2);
            } else {
                iC = C(this.f16290h, iC, iArr, iMin2);
            }
        }
        if (P(this.f16283a)) {
            if (z12) {
                iC = C(this.f16283a, iC, iArr, iMin2);
            } else {
                iD = D(this.f16283a, iD, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iC);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iD));
        iMax = Math.max(iC, currentContentInsetLeft2);
        iMin = Math.min(iD, i33 - currentContentInsetRight2);
        if (P(this.f16291i)) {
            if (z12) {
                iMin = D(this.f16291i, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f16291i, iMax, iArr, iMin2);
            }
        }
        if (P(this.f16287e)) {
            if (z12) {
                iMin = D(this.f16287e, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f16287e, iMax, iArr, iMin2);
            }
        }
        zP = P(this.f16284b);
        zP2 = P(this.f16285c);
        if (zP) {
            g gVar7 = (g) this.f16284b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.f16284b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zP2) {
            g gVar8 = (g) this.f16285c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.f16285c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zP) {
            if (zP) {
                textView = this.f16284b;
            } else {
                textView = this.f16285c;
            }
            if (zP2) {
                textView2 = this.f16285c;
            } else {
                textView2 = this.f16284b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zP) {
            }
            i15 = this.f16313w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f16308r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i25 = this.f16308r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i28 = this.f16309s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f16309s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f16305p;
                } else {
                    i21 = 0;
                }
                int i38 = i21 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zP) {
                    g gVar9 = (g) this.f16284b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f16284b.getMeasuredWidth();
                    int measuredHeight4 = this.f16284b.getMeasuredHeight() + paddingTop;
                    this.f16284b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i22 = measuredWidth4 - this.f16307q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zP2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f16285c.getLayoutParams())).topMargin;
                    this.f16285c.layout(iMin - this.f16285c.getMeasuredWidth(), i39, iMin, this.f16285c.getMeasuredHeight() + i39);
                    i23 = iMin - this.f16307q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f16305p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i310 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zP) {
                    g gVar10 = (g) this.f16284b.getLayoutParams();
                    int measuredWidth5 = this.f16284b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f16284b.getMeasuredHeight() + paddingTop;
                    this.f16284b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i19 = measuredWidth5 + this.f16307q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zP2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f16285c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f16285c.getMeasuredWidth() + iMax;
                    this.f16285c.layout(iMax, i311, measuredWidth6, this.f16285c.getMeasuredHeight() + i311);
                    i20 = measuredWidth6 + this.f16307q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        } else {
            if (zP) {
                textView = this.f16284b;
            } else {
                textView = this.f16285c;
            }
            if (zP2) {
                textView2 = this.f16285c;
            } else {
                textView2 = this.f16284b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zP) {
            }
            i15 = this.f16313w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f16308r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i25 = this.f16308r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i28 = this.f16309s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f16309s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f16305p;
                } else {
                    i21 = 0;
                }
                int i312 = i21 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zP) {
                    g gVar11 = (g) this.f16284b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f16284b.getMeasuredWidth();
                    int measuredHeight6 = this.f16284b.getMeasuredHeight() + paddingTop;
                    this.f16284b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i22 = measuredWidth7 - this.f16307q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zP2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f16285c.getLayoutParams())).topMargin;
                    this.f16285c.layout(iMin - this.f16285c.getMeasuredWidth(), i313, iMin, this.f16285c.getMeasuredHeight() + i313);
                    i23 = iMin - this.f16307q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f16305p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i314 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zP) {
                    g gVar12 = (g) this.f16284b.getLayoutParams();
                    int measuredWidth8 = this.f16284b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f16284b.getMeasuredHeight() + paddingTop;
                    this.f16284b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i19 = measuredWidth8 + this.f16307q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zP2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f16285c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f16285c.getMeasuredWidth() + iMax;
                    this.f16285c.layout(iMax, i315, measuredWidth9, this.f16285c.getMeasuredHeight() + i315);
                    i20 = measuredWidth9 + this.f16307q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        }
        b(this.f16274D, 3);
        size = this.f16274D.size();
        iC2 = iMax;
        while (i29 < size) {
            iC2 = C(this.f16274D.get(i29), iC2, iArr, iMin2);
        }
        b(this.f16274D, 5);
        size2 = this.f16274D.size();
        while (i30 < size2) {
            iMin = D(this.f16274D.get(i30), iMin, iArr, iMin2);
        }
        b(this.f16274D, 1);
        int iU2 = u(this.f16274D, iArr);
        i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU2 / 2);
        i32 = iU2 + i31;
        if (i31 >= iC2) {
            if (i32 > iMin) {
                iC2 = i31 - (i32 - iMin);
            } else {
                iC2 = i31;
            }
        }
        size3 = this.f16274D.size();
        while (i18 < size3) {
            iC2 = C(this.f16274D.get(i18), iC2, iArr, iMin2);
            i18++;
        }
        this.f16274D.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f16276F;
        boolean zB = f0.b(this);
        int i12 = !zB ? 1 : 0;
        if (P(this.f16286d)) {
            F(this.f16286d, i10, 0, i11, 0, this.f16303o);
            measuredWidth = this.f16286d.getMeasuredWidth() + s(this.f16286d);
            iMax = Math.max(0, this.f16286d.getMeasuredHeight() + t(this.f16286d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f16286d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (P(this.f16290h)) {
            F(this.f16290h, i10, 0, i11, 0, this.f16303o);
            measuredWidth = this.f16290h.getMeasuredWidth() + s(this.f16290h);
            iMax = Math.max(iMax, this.f16290h.getMeasuredHeight() + t(this.f16290h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f16290h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (P(this.f16283a)) {
            F(this.f16283a, i10, iMax3, i11, 0, this.f16303o);
            measuredWidth2 = this.f16283a.getMeasuredWidth() + s(this.f16283a);
            iMax = Math.max(iMax, this.f16283a.getMeasuredHeight() + t(this.f16283a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f16283a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (P(this.f16291i)) {
            iArr = iArr2;
            iMax4 += E(this.f16291i, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f16291i.getMeasuredHeight() + t(this.f16291i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f16291i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (P(this.f16287e)) {
            iMax4 += E(this.f16287e, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f16287e.getMeasuredHeight() + t(this.f16287e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f16287e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f16324b == 0 && P(childAt)) {
                iMax4 += E(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f16308r + this.f16309s;
        int i16 = this.f16305p + this.f16307q;
        if (P(this.f16284b)) {
            E(this.f16284b, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f16284b.getMeasuredWidth() + s(this.f16284b);
            int measuredHeight2 = this.f16284b.getMeasuredHeight() + t(this.f16284b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f16284b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (P(this.f16285c)) {
            iMax2 = Math.max(iMax2, E(this.f16285c, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f16285c.getMeasuredHeight() + t(this.f16285c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f16285c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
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
        ActionMenuView actionMenuView = this.f16283a;
        androidx.appcompat.view.menu.g gVarN = actionMenuView != null ? actionMenuView.N() : null;
        int i10 = iVar.f16325c;
        if (i10 != 0 && this.f16292i0 != null && gVarN != null && (menuItemFindItem = gVarN.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f16326d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        h();
        this.f16310t.f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        i iVar2 = new i(super.onSaveInstanceState());
        f fVar = this.f16292i0;
        if (fVar != null && (iVar = fVar.f16322b) != null) {
            iVar2.f16325c = iVar.getItemId();
        }
        iVar2.f16326d = B();
        return iVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f16272B = false;
        }
        if (!this.f16272B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f16272B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f16272B = false;
        }
        return true;
    }

    @Override // p159m0.InterfaceC4527w
    public void removeMenuProvider(InterfaceC4530z interfaceC4530z) {
        this.f16277G.f(interfaceC4530z);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f16304o0 != z10) {
            this.f16304o0 = z10;
            R();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(p053e.a.b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f16298l0 = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f16312v) {
            this.f16312v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f16311u) {
            this.f16311u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(p053e.a.b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(p053e.a.b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f16286d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f16279I = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f16283a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f16295k != i10) {
            this.f16295k = i10;
            if (i10 == 0) {
                this.f16293j = getContext();
            } else {
                this.f16293j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f16309s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f16307q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f16305p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f16308r = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public boolean v() {
        f fVar = this.f16292i0;
        return (fVar == null || fVar.f16322b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f16283a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it = this.f16278H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        G();
    }

    public static class g extends androidx.appcompat.app.a.C0186a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16324b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16324b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f16324b = 0;
            this.f15336a = 8388627;
        }

        public g(g gVar) {
            super((androidx.appcompat.app.a.C0186a) gVar);
            this.f16324b = 0;
            this.f16324b = gVar.f16324b;
        }

        public g(androidx.appcompat.app.a.C0186a c0186a) {
            super(c0186a);
            this.f16324b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f16324b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16324b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16313w = 8388627;
        this.f16274D = new ArrayList<>();
        this.f16275E = new ArrayList<>();
        this.f16276F = new int[2];
        this.f16277G = new C4528x(new Runnable() { // from class: androidx.appcompat.widget.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f16355a.y();
            }
        });
        this.f16278H = new ArrayList<>();
        this.f16280J = new a();
        this.f16306p0 = new b();
        Y yV = Y.v(getContext(), attributeSet, R$styleable.Toolbar, i10, 0);
        p159m0.Q.i0(this, context, R$styleable.Toolbar, attributeSet, yV.r(), i10, 0);
        this.f16297l = yV.n(R$styleable.Toolbar_titleTextAppearance, 0);
        this.f16299m = yV.n(R$styleable.Toolbar_subtitleTextAppearance, 0);
        this.f16313w = yV.l(R$styleable.Toolbar_android_gravity, this.f16313w);
        this.f16301n = yV.l(R$styleable.Toolbar_buttonGravity, 48);
        int iE = yV.e(R$styleable.Toolbar_titleMargin, 0);
        iE = yV.s(R$styleable.Toolbar_titleMargins) ? yV.e(R$styleable.Toolbar_titleMargins, iE) : iE;
        this.f16309s = iE;
        this.f16308r = iE;
        this.f16307q = iE;
        this.f16305p = iE;
        int iE2 = yV.e(R$styleable.Toolbar_titleMarginStart, -1);
        if (iE2 >= 0) {
            this.f16305p = iE2;
        }
        int iE3 = yV.e(R$styleable.Toolbar_titleMarginEnd, -1);
        if (iE3 >= 0) {
            this.f16307q = iE3;
        }
        int iE4 = yV.e(R$styleable.Toolbar_titleMarginTop, -1);
        if (iE4 >= 0) {
            this.f16308r = iE4;
        }
        int iE5 = yV.e(R$styleable.Toolbar_titleMarginBottom, -1);
        if (iE5 >= 0) {
            this.f16309s = iE5;
        }
        this.f16303o = yV.f(R$styleable.Toolbar_maxButtonHeight, -1);
        int iE6 = yV.e(R$styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int iE7 = yV.e(R$styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int iF = yV.f(R$styleable.Toolbar_contentInsetLeft, 0);
        int iF2 = yV.f(R$styleable.Toolbar_contentInsetRight, 0);
        h();
        this.f16310t.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f16310t.g(iE6, iE7);
        }
        this.f16311u = yV.e(R$styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f16312v = yV.e(R$styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f16288f = yV.g(R$styleable.Toolbar_collapseIcon);
        this.f16289g = yV.p(R$styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceP = yV.p(R$styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = yV.p(R$styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f16293j = getContext();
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
        ImageButton imageButton = this.f16290h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f16290h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f16290h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f16288f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f16287e)) {
                c(this.f16287e, true);
            }
        } else {
            ImageView imageView = this.f16287e;
            if (imageView != null && z(imageView)) {
                removeView(this.f16287e);
                this.f16275E.remove(this.f16287e);
            }
        }
        ImageView imageView2 = this.f16287e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f16287e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f16286d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            d0.a(this.f16286d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f16286d)) {
                c(this.f16286d, true);
            }
        } else {
            ImageButton imageButton = this.f16286d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f16286d);
                this.f16275E.remove(this.f16286d);
            }
        }
        ImageButton imageButton2 = this.f16286d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f16285c;
            if (textView != null && z(textView)) {
                removeView(this.f16285c);
                this.f16275E.remove(this.f16285c);
            }
        } else {
            if (this.f16285c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f16285c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f16285c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f16299m;
                if (i10 != 0) {
                    this.f16285c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f16271A;
                if (colorStateList != null) {
                    this.f16285c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f16285c)) {
                c(this.f16285c, true);
            }
        }
        TextView textView2 = this.f16285c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f16315y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f16271A = colorStateList;
        TextView textView = this.f16285c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f16284b;
            if (textView != null && z(textView)) {
                removeView(this.f16284b);
                this.f16275E.remove(this.f16284b);
            }
        } else {
            if (this.f16284b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f16284b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f16284b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f16297l;
                if (i10 != 0) {
                    this.f16284b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f16316z;
                if (colorStateList != null) {
                    this.f16284b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f16284b)) {
                c(this.f16284b, true);
            }
        }
        TextView textView2 = this.f16284b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f16314x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f16316z = colorStateList;
        TextView textView = this.f16284b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends p236s0.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f16326d;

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
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f16325c = parcel.readInt();
            this.f16326d = parcel.readInt() != 0;
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f16325c);
            parcel.writeInt(this.f16326d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    private class f implements androidx.appcompat.view.menu.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.g f16321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.i f16322b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean d(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f16290h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f16290h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f16290h);
            }
            Toolbar.this.f16291i = iVar.getActionView();
            this.f16322b = iVar;
            ViewParent parent2 = Toolbar.this.f16291i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f16291i);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f15336a = (toolbar4.f16301n & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f16324b = 2;
                toolbar4.f16291i.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f16291i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            iVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f16291i;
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
        public void g(boolean z10) {
            if (this.f16322b != null) {
                androidx.appcompat.view.menu.g gVar = this.f16321a;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f16321a.getItem(i10) == this.f16322b) {
                            return;
                        }
                    }
                }
                i(this.f16321a, this.f16322b);
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean h() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean i(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            KeyEvent.Callback callback = Toolbar.this.f16291i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f16291i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f16290h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f16291i = null;
            toolbar3.a();
            this.f16322b = null;
            Toolbar.this.requestLayout();
            iVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public void j(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f16321a;
            if (gVar2 != null && (iVar = this.f16322b) != null) {
                gVar2.f(iVar);
            }
            this.f16321a = gVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }
    }
}
