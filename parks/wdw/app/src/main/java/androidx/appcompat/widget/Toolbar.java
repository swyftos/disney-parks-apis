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
import androidx.core.view.r0;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.r {
    private ColorStateList A;
    private boolean B;
    private boolean C;
    private final ArrayList<View> D;
    private final ArrayList<View> E;
    private final int[] F;
    final androidx.core.view.u G;
    private ArrayList<MenuItem> H;
    h I;
    private final ActionMenuView.e J;
    private l0 K;
    private ActionMenuPresenter L;
    private f M;
    private androidx.appcompat.view.menu.k.a N;
    androidx.appcompat.view.menu.f.a O;
    private boolean Q;
    private OnBackInvokedCallback R;
    private OnBackInvokedDispatcher S;
    private boolean T;
    private final Runnable V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ActionMenuView f1647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f1648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f1649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f1650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f1651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f1653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f1654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f1655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f1656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1659m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f1660n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1661o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1662p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1663q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1664r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1665s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a0 f1666t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1667u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1668v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1669w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f1670x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f1671y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f1672z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.G.h(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.I;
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

    class c implements androidx.appcompat.view.menu.f.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.f.a aVar = Toolbar.this.O;
            return aVar != null && aVar.a(fVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void b(androidx.appcompat.view.menu.f fVar) {
            if (!Toolbar.this.f1647a.m()) {
                Toolbar.this.G.i(fVar);
            }
            androidx.appcompat.view.menu.f.a aVar = Toolbar.this.O;
            if (aVar != null) {
                aVar.b(fVar);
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
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.k0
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

    private class f implements androidx.appcompat.view.menu.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.f f1679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.h f1680b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.k
        public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.k
        public boolean c(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.h hVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f1654h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1654h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1654h);
            }
            Toolbar.this.f1655i = hVar.getActionView();
            this.f1680b = hVar;
            ViewParent parent2 = Toolbar.this.f1655i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1655i);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f971a = (toolbar4.f1660n & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f1682b = 2;
                toolbar4.f1655i.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1655i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            hVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f1655i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewExpanded();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.k
        public void d(boolean z5) {
            if (this.f1680b != null) {
                androidx.appcompat.view.menu.f fVar = this.f1679a;
                if (fVar != null) {
                    int size = fVar.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        if (this.f1679a.getItem(i6) == this.f1680b) {
                            return;
                        }
                    }
                }
                f(this.f1679a, this.f1680b);
            }
        }

        @Override // androidx.appcompat.view.menu.k
        public boolean e() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.k
        public boolean f(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.h hVar) {
            KeyEvent.Callback callback = Toolbar.this.f1655i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1655i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1654h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1655i = null;
            toolbar3.a();
            this.f1680b = null;
            Toolbar.this.requestLayout();
            hVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.k
        public void g(Context context, androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.h hVar;
            androidx.appcompat.view.menu.f fVar2 = this.f1679a;
            if (fVar2 != null && (hVar = this.f1680b) != null) {
                fVar2.f(hVar);
            }
            this.f1679a = fVar;
        }

        @Override // androidx.appcompat.view.menu.k
        public boolean i(androidx.appcompat.view.menu.o oVar) {
            return false;
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.toolbarStyle);
    }

    private int C(View view, int i6, int[] iArr, int i7) {
        g gVar = (g) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i6 + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        int iQ = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i6, int[] iArr, int i7) {
        g gVar = (g) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int iQ = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i10) + Math.max(0, i11);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + iMax + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i6, int i7, int i8, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i10 >= 0) {
            if (mode != 0) {
                i10 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i10);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.G.f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.V);
        post(this.V);
    }

    private boolean O() {
        if (!this.Q) {
            return false;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i6) {
        boolean z5 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iB = androidx.core.view.o.b(i6, getLayoutDirection());
        list.clear();
        if (!z5) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f1682b == 0 && P(childAt) && p(gVar.f971a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f1682b == 0 && P(childAt2) && p(gVar2.f971a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z5) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f1682b = 1;
        if (!z5 || this.f1655i == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.E.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f1666t == null) {
            this.f1666t = new a0();
        }
    }

    private void i() {
        if (this.f1651e == null) {
            this.f1651e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f1647a.q() == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) this.f1647a.getMenu();
            if (this.M == null) {
                this.M = new f();
            }
            this.f1647a.setExpandedActionViewsExclusive(true);
            fVar.c(this.M, this.f1656j);
            R();
        }
    }

    private void k() {
        if (this.f1647a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1647a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1657k);
            this.f1647a.setOnMenuItemClickListener(this.J);
            this.f1647a.r(this.N, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f971a = (this.f1660n & 112) | 8388613;
            this.f1647a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f1647a, false);
        }
    }

    private void l() {
        if (this.f1650d == null) {
            this.f1650d = new AppCompatImageButton(getContext(), null, i.a.toolbarNavigationButtonStyle);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f971a = (this.f1660n & 112) | 8388611;
            this.f1650d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i6) {
        int layoutDirection = getLayoutDirection();
        int iB = androidx.core.view.o.b(i6, layoutDirection) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    private int q(View view, int i6) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = i6 > 0 ? (measuredHeight - i6) / 2 : 0;
        int iR = r(gVar.f971a);
        if (iR == 48) {
            return getPaddingTop() - i7;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i7;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i8 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i8) {
            iMax = i8;
        } else {
            int i9 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i9 < i10) {
                iMax = Math.max(0, iMax - (i10 - i9));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i6) {
        int i7 = i6 & 112;
        return (i7 == 16 || i7 == 48 || i7 == 80) ? i7 : this.f1669w & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i6 = iArr[0];
        int i7 = iArr[1];
        int size = list.size();
        int i8 = 0;
        int measuredWidth = 0;
        while (i8 < size) {
            View view = list.get(i8);
            g gVar = (g) view.getLayoutParams();
            int i9 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i6;
            int i10 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i7;
            int iMax = Math.max(0, i9);
            int iMax2 = Math.max(0, i10);
            int iMax3 = Math.max(0, -i9);
            int iMax4 = Math.max(0, -i10);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i8++;
            i7 = iMax4;
            i6 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f1647a;
        return actionMenuView != null && actionMenuView.l();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f1647a;
        return actionMenuView != null && actionMenuView.m();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f1682b != 2 && childAt != this.f1647a) {
                removeViewAt(childCount);
                this.E.add(childAt);
            }
        }
    }

    public void J(int i6, int i7) {
        h();
        this.f1666t.g(i6, i7);
    }

    public void K(androidx.appcompat.view.menu.f fVar, ActionMenuPresenter actionMenuPresenter) {
        if (fVar == null && this.f1647a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.f fVarQ = this.f1647a.q();
        if (fVarQ == fVar) {
            return;
        }
        if (fVarQ != null) {
            fVarQ.P(this.L);
            fVarQ.P(this.M);
        }
        if (this.M == null) {
            this.M = new f();
        }
        actionMenuPresenter.G(true);
        if (fVar != null) {
            fVar.c(actionMenuPresenter, this.f1656j);
            fVar.c(this.M, this.f1656j);
        } else {
            actionMenuPresenter.g(this.f1656j, null);
            this.M.g(this.f1656j, null);
            actionMenuPresenter.d(true);
            this.M.d(true);
        }
        this.f1647a.setPopupTheme(this.f1657k);
        this.f1647a.setPresenter(actionMenuPresenter);
        this.L = actionMenuPresenter;
        R();
    }

    public void L(androidx.appcompat.view.menu.k.a aVar, androidx.appcompat.view.menu.f.a aVar2) {
        this.N = aVar;
        this.O = aVar2;
        ActionMenuView actionMenuView = this.f1647a;
        if (actionMenuView != null) {
            actionMenuView.r(aVar, aVar2);
        }
    }

    public void M(Context context, int i6) {
        this.f1659m = i6;
        TextView textView = this.f1649c;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public void N(Context context, int i6) {
        this.f1658l = i6;
        TextView textView = this.f1648b;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f1647a;
        return actionMenuView != null && actionMenuView.s();
    }

    void R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z5 = v() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.T;
            if (z5 && this.S == null) {
                if (this.R == null) {
                    this.R = e.b(new Runnable() { // from class: androidx.appcompat.widget.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f1773a.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.R);
                this.S = onBackInvokedDispatcherA;
                return;
            }
            if (z5 || (onBackInvokedDispatcher = this.S) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.R);
            this.S = null;
        }
    }

    void a() {
        for (int size = this.E.size() - 1; size >= 0; size--) {
            addView(this.E.get(size));
        }
        this.E.clear();
    }

    @Override // androidx.core.view.r
    public void addMenuProvider(androidx.core.view.w wVar) {
        this.G.c(wVar);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1647a) != null && actionMenuView.n();
    }

    public void e() {
        f fVar = this.M;
        androidx.appcompat.view.menu.h hVar = fVar == null ? null : fVar.f1680b;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f1647a;
        if (actionMenuView != null) {
            actionMenuView.a();
        }
    }

    void g() {
        if (this.f1654h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, i.a.toolbarNavigationButtonStyle);
            this.f1654h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f1652f);
            this.f1654h.setContentDescription(this.f1653g);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f971a = (this.f1660n & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f1682b = 2;
            this.f1654h.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f1654h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1654h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1654h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        a0 a0Var = this.f1666t;
        if (a0Var != null) {
            return a0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f1668v;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        a0 a0Var = this.f1666t;
        if (a0Var != null) {
            return a0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        a0 a0Var = this.f1666t;
        if (a0Var != null) {
            return a0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        a0 a0Var = this.f1666t;
        if (a0Var != null) {
            return a0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f1667u;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.f fVarQ;
        ActionMenuView actionMenuView = this.f1647a;
        return (actionMenuView == null || (fVarQ = actionMenuView.q()) == null || !fVarQ.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1668v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1667u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1651e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1651e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f1647a.getMenu();
    }

    View getNavButtonView() {
        return this.f1650d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1650d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1650d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.L;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f1647a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1656j;
    }

    public int getPopupTheme() {
        return this.f1657k;
    }

    public CharSequence getSubtitle() {
        return this.f1671y;
    }

    final TextView getSubtitleTextView() {
        return this.f1649c;
    }

    public CharSequence getTitle() {
        return this.f1670x;
    }

    public int getTitleMarginBottom() {
        return this.f1665s;
    }

    public int getTitleMarginEnd() {
        return this.f1663q;
    }

    public int getTitleMarginStart() {
        return this.f1662p;
    }

    public int getTitleMarginTop() {
        return this.f1664r;
    }

    final TextView getTitleTextView() {
        return this.f1648b;
    }

    public r getWrapper() {
        if (this.K == null) {
            this.K = new l0(this, true);
        }
        return this.K;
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
        if (layoutParams instanceof androidx.appcompat.app.a.C0013a) {
            return new g((androidx.appcompat.app.a.C0013a) layoutParams);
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
        removeCallbacks(this.V);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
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
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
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
        int i10;
        boolean z6;
        int i11;
        int i12;
        int paddingTop;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iMax2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int size;
        int iC2;
        int i25;
        int size2;
        int i26;
        int i27;
        int i28;
        int size3;
        boolean z7 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iA = r0.A(this);
        int iMin2 = iA >= 0 ? Math.min(iA, i9 - i7) : 0;
        if (P(this.f1650d)) {
            if (z7) {
                iD = D(this.f1650d, i29, iArr, iMin2);
                iC = paddingLeft;
            } else {
                iC = C(this.f1650d, paddingLeft, iArr, iMin2);
            }
            if (P(this.f1654h)) {
                if (z7) {
                    iD = D(this.f1654h, iD, iArr, iMin2);
                } else {
                    iC = C(this.f1654h, iC, iArr, iMin2);
                }
            }
            if (P(this.f1647a)) {
                if (z7) {
                    iC = C(this.f1647a, iC, iArr, iMin2);
                } else {
                    iD = D(this.f1647a, iD, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iC);
            iArr[1] = Math.max(0, currentContentInsetRight - (i29 - iD));
            iMax = Math.max(iC, currentContentInsetLeft);
            iMin = Math.min(iD, i29 - currentContentInsetRight);
            if (P(this.f1655i)) {
                if (z7) {
                    iMin = D(this.f1655i, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f1655i, iMax, iArr, iMin2);
                }
            }
            if (P(this.f1651e)) {
                if (z7) {
                    iMin = D(this.f1651e, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f1651e, iMax, iArr, iMin2);
                }
            }
            zP = P(this.f1648b);
            zP2 = P(this.f1649c);
            if (zP) {
                g gVar3 = (g) this.f1648b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f1648b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zP2) {
                g gVar4 = (g) this.f1649c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.f1649c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zP || zP2) {
                if (zP) {
                    textView = this.f1648b;
                } else {
                    textView = this.f1649c;
                }
                if (zP2) {
                    textView2 = this.f1649c;
                } else {
                    textView2 = this.f1648b;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                i10 = measuredHeight;
                z6 = (!zP && this.f1648b.getMeasuredWidth() > 0) || (zP2 && this.f1649c.getMeasuredWidth() > 0);
                i11 = this.f1669w & 112;
                i12 = iMax;
                if (i11 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f1664r;
                } else if (i11 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i10) / 2;
                    i20 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i21 = this.f1664r;
                    if (iMax2 < i20 + i21) {
                        iMax2 = i20 + i21;
                    } else {
                        i22 = (((height - paddingBottom) - i10) - iMax2) - paddingTop2;
                        i23 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i24 = this.f1665s;
                        if (i22 < i23 + i24) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i24) - i22));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f1665s) - i10;
                }
                if (z7) {
                    if (z6) {
                        i17 = this.f1662p;
                    } else {
                        i17 = 0;
                    }
                    int i30 = i17 - iArr[1];
                    iMin -= Math.max(0, i30);
                    iArr[1] = Math.max(0, -i30);
                    if (zP) {
                        g gVar5 = (g) this.f1648b.getLayoutParams();
                        int measuredWidth = iMin - this.f1648b.getMeasuredWidth();
                        int measuredHeight2 = this.f1648b.getMeasuredHeight() + paddingTop;
                        this.f1648b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i18 = measuredWidth - this.f1663q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i18 = iMin;
                    }
                    if (zP2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1649c.getLayoutParams())).topMargin;
                        this.f1649c.layout(iMin - this.f1649c.getMeasuredWidth(), i31, iMin, this.f1649c.getMeasuredHeight() + i31);
                        i19 = iMin - this.f1663q;
                    } else {
                        i19 = iMin;
                    }
                    if (z6) {
                        iMin = Math.min(i18, i19);
                    }
                    iMax = i12;
                    i14 = 0;
                } else {
                    if (z6) {
                        i13 = this.f1662p;
                    } else {
                        i13 = 0;
                    }
                    i14 = 0;
                    int i32 = i13 - iArr[0];
                    iMax = i12 + Math.max(0, i32);
                    iArr[0] = Math.max(0, -i32);
                    if (zP) {
                        g gVar6 = (g) this.f1648b.getLayoutParams();
                        int measuredWidth2 = this.f1648b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f1648b.getMeasuredHeight() + paddingTop;
                        this.f1648b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i15 = measuredWidth2 + this.f1663q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i15 = iMax;
                    }
                    if (zP2) {
                        int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1649c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f1649c.getMeasuredWidth() + iMax;
                        this.f1649c.layout(iMax, i33, measuredWidth3, this.f1649c.getMeasuredHeight() + i33);
                        i16 = measuredWidth3 + this.f1663q;
                    } else {
                        i16 = iMax;
                    }
                    if (z6) {
                        iMax = Math.max(i15, i16);
                    }
                }
            } else {
                i14 = 0;
            }
            b(this.D, 3);
            size = this.D.size();
            iC2 = iMax;
            for (i25 = i14; i25 < size; i25++) {
                iC2 = C(this.D.get(i25), iC2, iArr, iMin2);
            }
            b(this.D, 5);
            size2 = this.D.size();
            for (i26 = i14; i26 < size2; i26++) {
                iMin = D(this.D.get(i26), iMin, iArr, iMin2);
            }
            b(this.D, 1);
            int iU = u(this.D, iArr);
            i27 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU / 2);
            i28 = iU + i27;
            if (i27 >= iC2) {
                if (i28 > iMin) {
                    iC2 = i27 - (i28 - iMin);
                } else {
                    iC2 = i27;
                }
            }
            size3 = this.D.size();
            while (i14 < size3) {
                iC2 = C(this.D.get(i14), iC2, iArr, iMin2);
                i14++;
            }
            this.D.clear();
        }
        iC = paddingLeft;
        iD = i29;
        if (P(this.f1654h)) {
            if (z7) {
                iD = D(this.f1654h, iD, iArr, iMin2);
            } else {
                iC = C(this.f1654h, iC, iArr, iMin2);
            }
        }
        if (P(this.f1647a)) {
            if (z7) {
                iC = C(this.f1647a, iC, iArr, iMin2);
            } else {
                iD = D(this.f1647a, iD, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iC);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - iD));
        iMax = Math.max(iC, currentContentInsetLeft2);
        iMin = Math.min(iD, i29 - currentContentInsetRight2);
        if (P(this.f1655i)) {
            if (z7) {
                iMin = D(this.f1655i, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f1655i, iMax, iArr, iMin2);
            }
        }
        if (P(this.f1651e)) {
            if (z7) {
                iMin = D(this.f1651e, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f1651e, iMax, iArr, iMin2);
            }
        }
        zP = P(this.f1648b);
        zP2 = P(this.f1649c);
        if (zP) {
            g gVar7 = (g) this.f1648b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.f1648b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zP2) {
            g gVar8 = (g) this.f1649c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.f1649c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zP) {
            if (zP) {
                textView = this.f1648b;
            } else {
                textView = this.f1649c;
            }
            if (zP2) {
                textView2 = this.f1649c;
            } else {
                textView2 = this.f1648b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i10 = measuredHeight;
            if (zP) {
            }
            i11 = this.f1669w & 112;
            i12 = iMax;
            if (i11 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f1664r;
            } else if (i11 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i10) / 2;
                i20 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i21 = this.f1664r;
                if (iMax2 < i20 + i21) {
                    iMax2 = i20 + i21;
                } else {
                    i22 = (((height - paddingBottom) - i10) - iMax2) - paddingTop2;
                    i23 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i24 = this.f1665s;
                    if (i22 < i23 + i24) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i24) - i22));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f1665s) - i10;
            }
            if (z7) {
                if (z6) {
                    i17 = this.f1662p;
                } else {
                    i17 = 0;
                }
                int i34 = i17 - iArr[1];
                iMin -= Math.max(0, i34);
                iArr[1] = Math.max(0, -i34);
                if (zP) {
                    g gVar9 = (g) this.f1648b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f1648b.getMeasuredWidth();
                    int measuredHeight4 = this.f1648b.getMeasuredHeight() + paddingTop;
                    this.f1648b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i18 = measuredWidth4 - this.f1663q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i18 = iMin;
                }
                if (zP2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1649c.getLayoutParams())).topMargin;
                    this.f1649c.layout(iMin - this.f1649c.getMeasuredWidth(), i35, iMin, this.f1649c.getMeasuredHeight() + i35);
                    i19 = iMin - this.f1663q;
                } else {
                    i19 = iMin;
                }
                if (z6) {
                    iMin = Math.min(i18, i19);
                }
                iMax = i12;
                i14 = 0;
            } else {
                if (z6) {
                    i13 = this.f1662p;
                } else {
                    i13 = 0;
                }
                i14 = 0;
                int i36 = i13 - iArr[0];
                iMax = i12 + Math.max(0, i36);
                iArr[0] = Math.max(0, -i36);
                if (zP) {
                    g gVar10 = (g) this.f1648b.getLayoutParams();
                    int measuredWidth5 = this.f1648b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f1648b.getMeasuredHeight() + paddingTop;
                    this.f1648b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i15 = measuredWidth5 + this.f1663q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i15 = iMax;
                }
                if (zP2) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1649c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f1649c.getMeasuredWidth() + iMax;
                    this.f1649c.layout(iMax, i37, measuredWidth6, this.f1649c.getMeasuredHeight() + i37);
                    i16 = measuredWidth6 + this.f1663q;
                } else {
                    i16 = iMax;
                }
                if (z6) {
                    iMax = Math.max(i15, i16);
                }
            }
        } else {
            if (zP) {
                textView = this.f1648b;
            } else {
                textView = this.f1649c;
            }
            if (zP2) {
                textView2 = this.f1649c;
            } else {
                textView2 = this.f1648b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i10 = measuredHeight;
            if (zP) {
            }
            i11 = this.f1669w & 112;
            i12 = iMax;
            if (i11 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f1664r;
            } else if (i11 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i10) / 2;
                i20 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i21 = this.f1664r;
                if (iMax2 < i20 + i21) {
                    iMax2 = i20 + i21;
                } else {
                    i22 = (((height - paddingBottom) - i10) - iMax2) - paddingTop2;
                    i23 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i24 = this.f1665s;
                    if (i22 < i23 + i24) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i24) - i22));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f1665s) - i10;
            }
            if (z7) {
                if (z6) {
                    i17 = this.f1662p;
                } else {
                    i17 = 0;
                }
                int i38 = i17 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zP) {
                    g gVar11 = (g) this.f1648b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f1648b.getMeasuredWidth();
                    int measuredHeight6 = this.f1648b.getMeasuredHeight() + paddingTop;
                    this.f1648b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i18 = measuredWidth7 - this.f1663q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i18 = iMin;
                }
                if (zP2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1649c.getLayoutParams())).topMargin;
                    this.f1649c.layout(iMin - this.f1649c.getMeasuredWidth(), i39, iMin, this.f1649c.getMeasuredHeight() + i39);
                    i19 = iMin - this.f1663q;
                } else {
                    i19 = iMin;
                }
                if (z6) {
                    iMin = Math.min(i18, i19);
                }
                iMax = i12;
                i14 = 0;
            } else {
                if (z6) {
                    i13 = this.f1662p;
                } else {
                    i13 = 0;
                }
                i14 = 0;
                int i310 = i13 - iArr[0];
                iMax = i12 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zP) {
                    g gVar12 = (g) this.f1648b.getLayoutParams();
                    int measuredWidth8 = this.f1648b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f1648b.getMeasuredHeight() + paddingTop;
                    this.f1648b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i15 = measuredWidth8 + this.f1663q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i15 = iMax;
                }
                if (zP2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f1649c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f1649c.getMeasuredWidth() + iMax;
                    this.f1649c.layout(iMax, i311, measuredWidth9, this.f1649c.getMeasuredHeight() + i311);
                    i16 = measuredWidth9 + this.f1663q;
                } else {
                    i16 = iMax;
                }
                if (z6) {
                    iMax = Math.max(i15, i16);
                }
            }
        }
        b(this.D, 3);
        size = this.D.size();
        iC2 = iMax;
        while (i25 < size) {
            iC2 = C(this.D.get(i25), iC2, iArr, iMin2);
        }
        b(this.D, 5);
        size2 = this.D.size();
        while (i26 < size2) {
            iMin = D(this.D.get(i26), iMin, iArr, iMin2);
        }
        b(this.D, 1);
        int iU2 = u(this.D, iArr);
        i27 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU2 / 2);
        i28 = iU2 + i27;
        if (i27 >= iC2) {
            if (i28 > iMin) {
                iC2 = i27 - (i28 - iMin);
            } else {
                iC2 = i27;
            }
        }
        size3 = this.D.size();
        while (i14 < size3) {
            iC2 = C(this.D.get(i14), iC2, iArr, iMin2);
            i14++;
        }
        this.D.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.F;
        boolean zB = o0.b(this);
        int i8 = !zB ? 1 : 0;
        if (P(this.f1650d)) {
            F(this.f1650d, i6, 0, i7, 0, this.f1661o);
            measuredWidth = this.f1650d.getMeasuredWidth() + s(this.f1650d);
            iMax = Math.max(0, this.f1650d.getMeasuredHeight() + t(this.f1650d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1650d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (P(this.f1654h)) {
            F(this.f1654h, i6, 0, i7, 0, this.f1661o);
            measuredWidth = this.f1654h.getMeasuredWidth() + s(this.f1654h);
            iMax = Math.max(iMax, this.f1654h.getMeasuredHeight() + t(this.f1654h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1654h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (P(this.f1647a)) {
            F(this.f1647a, i6, iMax3, i7, 0, this.f1661o);
            measuredWidth2 = this.f1647a.getMeasuredWidth() + s(this.f1647a);
            iMax = Math.max(iMax, this.f1647a.getMeasuredHeight() + t(this.f1647a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1647a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i8] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (P(this.f1655i)) {
            iArr = iArr2;
            iMax4 += E(this.f1655i, i6, iMax4, i7, 0, iArr);
            iMax = Math.max(iMax, this.f1655i.getMeasuredHeight() + t(this.f1655i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1655i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (P(this.f1651e)) {
            iMax4 += E(this.f1651e, i6, iMax4, i7, 0, iArr);
            iMax = Math.max(iMax, this.f1651e.getMeasuredHeight() + t(this.f1651e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1651e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (((g) childAt.getLayoutParams()).f1682b == 0 && P(childAt)) {
                iMax4 += E(childAt, i6, iMax4, i7, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i10 = iMax4;
        int i11 = this.f1664r + this.f1665s;
        int i12 = this.f1662p + this.f1663q;
        if (P(this.f1648b)) {
            E(this.f1648b, i6, i10 + i12, i7, i11, iArr);
            int measuredWidth3 = this.f1648b.getMeasuredWidth() + s(this.f1648b);
            int measuredHeight2 = this.f1648b.getMeasuredHeight() + t(this.f1648b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1648b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (P(this.f1649c)) {
            iMax2 = Math.max(iMax2, E(this.f1649c, i6, i10 + i12, i7, i11 + measuredHeight, iArr));
            measuredHeight += this.f1649c.getMeasuredHeight() + t(this.f1649c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1649c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i10 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, (-16777216) & iCombineMeasuredStates2), O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        ActionMenuView actionMenuView = this.f1647a;
        androidx.appcompat.view.menu.f fVarQ = actionMenuView != null ? actionMenuView.q() : null;
        int i6 = savedState.f1673c;
        if (i6 != 0 && this.M != null && fVarQ != null && (menuItemFindItem = fVarQ.findItem(i6)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f1674d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        h();
        this.f1666t.f(i6 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.h hVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.M;
        if (fVar != null && (hVar = fVar.f1680b) != null) {
            savedState.f1673c = hVar.getItemId();
        }
        savedState.f1674d = B();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    @Override // androidx.core.view.r
    public void removeMenuProvider(androidx.core.view.w wVar) {
        this.G.j(wVar);
    }

    public void setBackInvokedCallbackEnabled(boolean z5) {
        if (this.T != z5) {
            this.T = z5;
            R();
        }
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(j.a.b(getContext(), i6));
    }

    public void setCollapsible(boolean z5) {
        this.Q = z5;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = androidx.customview.widget.a.INVALID_ID;
        }
        if (i6 != this.f1668v) {
            this.f1668v = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = androidx.customview.widget.a.INVALID_ID;
        }
        if (i6 != this.f1667u) {
            this.f1667u = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(j.a.b(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(j.a.b(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f1650d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.I = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f1647a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f1657k != i6) {
            this.f1657k = i6;
            if (i6 == 0) {
                this.f1656j = getContext();
            } else {
                this.f1656j = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f1665s = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f1663q = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f1662p = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f1664r = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public boolean v() {
        f fVar = this.M;
        return (fVar == null || fVar.f1680b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f1647a;
        return actionMenuView != null && actionMenuView.k();
    }

    public void x(int i6) {
        getMenuInflater().inflate(i6, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it = this.H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        G();
    }

    public static class g extends androidx.appcompat.app.a.C0013a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1682b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1682b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i6, int i7) {
            super(i6, i7);
            this.f1682b = 0;
            this.f971a = 8388627;
        }

        public g(g gVar) {
            super((androidx.appcompat.app.a.C0013a) gVar);
            this.f1682b = 0;
            this.f1682b = gVar.f1682b;
        }

        public g(androidx.appcompat.app.a.C0013a c0013a) {
            super(c0013a);
            this.f1682b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1682b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1682b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1669w = 8388627;
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new int[2];
        this.G = new androidx.core.view.u(new Runnable() { // from class: androidx.appcompat.widget.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f1776a.y();
            }
        });
        this.H = new ArrayList<>();
        this.J = new a();
        this.V = new b();
        h0 h0VarV = h0.v(getContext(), attributeSet, i.j.Toolbar, i6, 0);
        r0.l0(this, context, i.j.Toolbar, attributeSet, h0VarV.r(), i6, 0);
        this.f1658l = h0VarV.n(i.j.Toolbar_titleTextAppearance, 0);
        this.f1659m = h0VarV.n(i.j.Toolbar_subtitleTextAppearance, 0);
        this.f1669w = h0VarV.l(i.j.Toolbar_android_gravity, this.f1669w);
        this.f1660n = h0VarV.l(i.j.Toolbar_buttonGravity, 48);
        int iE = h0VarV.e(i.j.Toolbar_titleMargin, 0);
        iE = h0VarV.s(i.j.Toolbar_titleMargins) ? h0VarV.e(i.j.Toolbar_titleMargins, iE) : iE;
        this.f1665s = iE;
        this.f1664r = iE;
        this.f1663q = iE;
        this.f1662p = iE;
        int iE2 = h0VarV.e(i.j.Toolbar_titleMarginStart, -1);
        if (iE2 >= 0) {
            this.f1662p = iE2;
        }
        int iE3 = h0VarV.e(i.j.Toolbar_titleMarginEnd, -1);
        if (iE3 >= 0) {
            this.f1663q = iE3;
        }
        int iE4 = h0VarV.e(i.j.Toolbar_titleMarginTop, -1);
        if (iE4 >= 0) {
            this.f1664r = iE4;
        }
        int iE5 = h0VarV.e(i.j.Toolbar_titleMarginBottom, -1);
        if (iE5 >= 0) {
            this.f1665s = iE5;
        }
        this.f1661o = h0VarV.f(i.j.Toolbar_maxButtonHeight, -1);
        int iE6 = h0VarV.e(i.j.Toolbar_contentInsetStart, androidx.customview.widget.a.INVALID_ID);
        int iE7 = h0VarV.e(i.j.Toolbar_contentInsetEnd, androidx.customview.widget.a.INVALID_ID);
        int iF = h0VarV.f(i.j.Toolbar_contentInsetLeft, 0);
        int iF2 = h0VarV.f(i.j.Toolbar_contentInsetRight, 0);
        h();
        this.f1666t.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f1666t.g(iE6, iE7);
        }
        this.f1667u = h0VarV.e(i.j.Toolbar_contentInsetStartWithNavigation, androidx.customview.widget.a.INVALID_ID);
        this.f1668v = h0VarV.e(i.j.Toolbar_contentInsetEndWithActions, androidx.customview.widget.a.INVALID_ID);
        this.f1652f = h0VarV.g(i.j.Toolbar_collapseIcon);
        this.f1653g = h0VarV.p(i.j.Toolbar_collapseContentDescription);
        CharSequence charSequenceP = h0VarV.p(i.j.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = h0VarV.p(i.j.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f1656j = getContext();
        setPopupTheme(h0VarV.n(i.j.Toolbar_popupTheme, 0));
        Drawable drawableG = h0VarV.g(i.j.Toolbar_navigationIcon);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = h0VarV.p(i.j.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = h0VarV.g(i.j.Toolbar_logo);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = h0VarV.p(i.j.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        if (h0VarV.s(i.j.Toolbar_titleTextColor)) {
            setTitleTextColor(h0VarV.c(i.j.Toolbar_titleTextColor));
        }
        if (h0VarV.s(i.j.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(h0VarV.c(i.j.Toolbar_subtitleTextColor));
        }
        if (h0VarV.s(i.j.Toolbar_menu)) {
            x(h0VarV.n(i.j.Toolbar_menu, 0));
        }
        h0VarV.x();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f1654h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f1654h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1654h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1652f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f1651e)) {
                c(this.f1651e, true);
            }
        } else {
            ImageView imageView = this.f1651e;
            if (imageView != null && z(imageView)) {
                removeView(this.f1651e);
                this.E.remove(this.f1651e);
            }
        }
        ImageView imageView2 = this.f1651e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f1651e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f1650d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            m0.a(this.f1650d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f1650d)) {
                c(this.f1650d, true);
            }
        } else {
            ImageButton imageButton = this.f1650d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f1650d);
                this.E.remove(this.f1650d);
            }
        }
        ImageButton imageButton2 = this.f1650d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1649c;
            if (textView != null && z(textView)) {
                removeView(this.f1649c);
                this.E.remove(this.f1649c);
            }
        } else {
            if (this.f1649c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1649c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1649c.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f1659m;
                if (i6 != 0) {
                    this.f1649c.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f1649c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1649c)) {
                c(this.f1649c, true);
            }
        }
        TextView textView2 = this.f1649c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1671y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f1649c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1648b;
            if (textView != null && z(textView)) {
                removeView(this.f1648b);
                this.E.remove(this.f1648b);
            }
        } else {
            if (this.f1648b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1648b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1648b.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f1658l;
                if (i6 != 0) {
                    this.f1648b.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f1672z;
                if (colorStateList != null) {
                    this.f1648b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1648b)) {
                c(this.f1648b, true);
            }
        }
        TextView textView2 = this.f1648b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1670x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1672z = colorStateList;
        TextView textView = this.f1648b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1674d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1673c = parcel.readInt();
            this.f1674d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f1673c);
            parcel.writeInt(this.f1674d ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
