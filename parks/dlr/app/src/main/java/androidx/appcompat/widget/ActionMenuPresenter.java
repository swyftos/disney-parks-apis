package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class ActionMenuPresenter extends androidx.appcompat.view.menu.a implements androidx.core.view.b.a {
    c A;
    private b B;
    final e C;
    int D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    OverflowMenuButton f1423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f1424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1426n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1427o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1428p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1429q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1430r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1431s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1432t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f1433u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1434v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1435w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f1436x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    d f1437y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    a f1438z;

    private class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.a {

        class a extends u {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f1440j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f1440j = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.u
            public n.b b() {
                d dVar = ActionMenuPresenter.this.f1437y;
                if (dVar == null) {
                    return null;
                }
                return dVar.c();
            }

            @Override // androidx.appcompat.widget.u
            public boolean c() {
                ActionMenuPresenter.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.u
            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.A != null) {
                    return false;
                }
                actionMenuPresenter.B();
                return true;
            }
        }

        public OverflowMenuButton(Context context) {
            super(context, null, i.a.f12157k);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            m0.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i6, int i7, int i8, int i9) {
            boolean frame = super.setFrame(i6, i7, i8, i9);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                n4.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    private class a extends androidx.appcompat.view.menu.j {
        public a(Context context, androidx.appcompat.view.menu.o oVar, View view) {
            super(context, oVar, view, false, i.a.f12158l);
            if (!((androidx.appcompat.view.menu.h) oVar.getItem()).l()) {
                View view2 = ActionMenuPresenter.this.f1423k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1206i : view2);
            }
            j(ActionMenuPresenter.this.C);
        }

        @Override // androidx.appcompat.view.menu.j
        protected void e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f1438z = null;
            actionMenuPresenter.D = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public n.b a() {
            a aVar = ActionMenuPresenter.this.f1438z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f1444a;

        public c(d dVar) {
            this.f1444a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1200c != null) {
                ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1200c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1206i;
            if (view != null && view.getWindowToken() != null && this.f1444a.m()) {
                ActionMenuPresenter.this.f1437y = this.f1444a;
            }
            ActionMenuPresenter.this.A = null;
        }
    }

    private class d extends androidx.appcompat.view.menu.j {
        public d(Context context, androidx.appcompat.view.menu.f fVar, View view, boolean z5) {
            super(context, fVar, view, z5, i.a.f12158l);
            h(8388613);
            j(ActionMenuPresenter.this.C);
        }

        @Override // androidx.appcompat.view.menu.j
        protected void e() {
            if (((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1200c != null) {
                ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1200c.close();
            }
            ActionMenuPresenter.this.f1437y = null;
            super.e();
        }
    }

    private class e implements androidx.appcompat.view.menu.k.a {
        e() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
            if (fVar instanceof androidx.appcompat.view.menu.o) {
                fVar.D().e(false);
            }
            androidx.appcompat.view.menu.k.a aVarM = ActionMenuPresenter.this.m();
            if (aVarM != null) {
                aVarM.b(fVar, z5);
            }
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean c(androidx.appcompat.view.menu.f fVar) {
            if (fVar == ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f1200c) {
                return false;
            }
            ActionMenuPresenter.this.D = ((androidx.appcompat.view.menu.o) fVar).getItem().getItemId();
            androidx.appcompat.view.menu.k.a aVarM = ActionMenuPresenter.this.m();
            if (aVarM != null) {
                return aVarM.c(fVar);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, i.g.f12247c, i.g.f12246b);
        this.f1436x = new SparseBooleanArray();
        this.C = new e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1206i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof androidx.appcompat.view.menu.l.a) && ((androidx.appcompat.view.menu.l.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        OverflowMenuButton overflowMenuButton = this.f1423k;
        if (overflowMenuButton != null) {
            return overflowMenuButton.getDrawable();
        }
        if (this.f1425m) {
            return this.f1424l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        c cVar = this.A;
        if (cVar != null && (obj = this.f1206i) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.A = null;
            return true;
        }
        d dVar = this.f1437y;
        if (dVar == null) {
            return false;
        }
        dVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f1438z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.A != null || E();
    }

    public boolean E() {
        d dVar = this.f1437y;
        return dVar != null && dVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f1431s) {
            this.f1430r = androidx.appcompat.view.a.b(this.f1199b).d();
        }
        androidx.appcompat.view.menu.f fVar = this.f1200c;
        if (fVar != null) {
            fVar.L(true);
        }
    }

    public void G(boolean z5) {
        this.f1434v = z5;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f1206i = actionMenuView;
        actionMenuView.c(this.f1200c);
    }

    public void I(Drawable drawable) {
        OverflowMenuButton overflowMenuButton = this.f1423k;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
        } else {
            this.f1425m = true;
            this.f1424l = drawable;
        }
    }

    public void J(boolean z5) {
        this.f1426n = z5;
        this.f1427o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.f1426n || E() || (fVar = this.f1200c) == null || this.f1206i == null || this.A != null || fVar.z().isEmpty()) {
            return false;
        }
        c cVar = new c(new d(this.f1199b, this.f1200c, this.f1423k, true));
        this.A = cVar;
        ((View) this.f1206i).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.f fVar, boolean z5) {
        y();
        super.b(fVar, z5);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.k
    public void d(boolean z5) {
        super.d(z5);
        ((View) this.f1206i).requestLayout();
        androidx.appcompat.view.menu.f fVar = this.f1200c;
        boolean z6 = false;
        if (fVar != null) {
            ArrayList<androidx.appcompat.view.menu.h> arrayListS = fVar.s();
            int size = arrayListS.size();
            for (int i6 = 0; i6 < size; i6++) {
                androidx.core.view.b bVarA = arrayListS.get(i6).a();
                if (bVarA != null) {
                    bVarA.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.f fVar2 = this.f1200c;
        ArrayList<androidx.appcompat.view.menu.h> arrayListZ = fVar2 != null ? fVar2.z() : null;
        if (this.f1426n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z6 = !arrayListZ.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z6 = true;
            }
        }
        if (z6) {
            if (this.f1423k == null) {
                this.f1423k = new OverflowMenuButton(this.f1198a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1423k.getParent();
            if (viewGroup != this.f1206i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1423k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1206i;
                actionMenuView.addView(this.f1423k, actionMenuView.i());
            }
        } else {
            OverflowMenuButton overflowMenuButton = this.f1423k;
            if (overflowMenuButton != null) {
                Object parent = overflowMenuButton.getParent();
                Object obj = this.f1206i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1423k);
                }
            }
        }
        ((ActionMenuView) this.f1206i).setOverflowReserved(this.f1426n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.h] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.k
    public boolean e() {
        ArrayList<androidx.appcompat.view.menu.h> arrayListE;
        int size;
        int i6;
        int iO;
        ?? r6;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.f fVar = actionMenuPresenter.f1200c;
        View view = null;
        ?? r7 = 0;
        if (fVar != null) {
            arrayListE = fVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i7 = actionMenuPresenter.f1430r;
        int i8 = actionMenuPresenter.f1429q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f1206i;
        boolean z5 = false;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.appcompat.view.menu.h hVar = arrayListE.get(i11);
            if (hVar.o()) {
                i9++;
            } else if (hVar.n()) {
                i10++;
            } else {
                z5 = true;
            }
            if (actionMenuPresenter.f1434v && hVar.isActionViewExpanded()) {
                i7 = 0;
            }
        }
        if (actionMenuPresenter.f1426n && (z5 || i10 + i9 > i7)) {
            i7--;
        }
        int i12 = i7 - i9;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f1436x;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f1432t) {
            int i13 = actionMenuPresenter.f1435w;
            iO = i8 / i13;
            i6 = i13 + ((i8 % i13) / iO);
        } else {
            i6 = 0;
            iO = 0;
        }
        int i14 = 0;
        int i15 = 0;
        ?? r8 = actionMenuPresenter;
        while (i14 < size) {
            androidx.appcompat.view.menu.h hVar2 = arrayListE.get(i14);
            if (hVar2.o()) {
                View viewN = r8.n(hVar2, view, viewGroup);
                if (r8.f1432t) {
                    iO -= ActionMenuView.o(viewN, i6, iO, iMakeMeasureSpec, r7);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i8 -= measuredWidth;
                if (i15 == 0) {
                    i15 = measuredWidth;
                }
                int groupId = hVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                hVar2.u(true);
                r6 = r7;
            } else if (hVar2.n()) {
                int groupId2 = hVar2.getGroupId();
                boolean z6 = sparseBooleanArray.get(groupId2);
                boolean z7 = (i12 > 0 || z6) && i8 > 0 && (!r8.f1432t || iO > 0);
                boolean z8 = z7;
                if (z7) {
                    View viewN2 = r8.n(hVar2, null, viewGroup);
                    if (r8.f1432t) {
                        int iO2 = ActionMenuView.o(viewN2, i6, iO, iMakeMeasureSpec, 0);
                        iO -= iO2;
                        if (iO2 == 0) {
                            z8 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z9 = z8;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i8 -= measuredWidth2;
                    if (i15 == 0) {
                        i15 = measuredWidth2;
                    }
                    z7 = z9 & (!r8.f1432t ? i8 + i15 <= 0 : i8 < 0);
                }
                if (z7 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z6) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i16 = 0; i16 < i14; i16++) {
                        androidx.appcompat.view.menu.h hVar3 = arrayListE.get(i16);
                        if (hVar3.getGroupId() == groupId2) {
                            if (hVar3.l()) {
                                i12++;
                            }
                            hVar3.u(false);
                        }
                    }
                }
                if (z7) {
                    i12--;
                }
                hVar2.u(z7);
                r6 = 0;
            } else {
                r6 = r7;
                hVar2.u(r6);
            }
            i14++;
            r7 = r6;
            size = size;
            view = null;
            r8 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.k
    public void g(Context context, androidx.appcompat.view.menu.f fVar) {
        super.g(context, fVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f1427o) {
            this.f1426n = aVarB.h();
        }
        if (!this.f1433u) {
            this.f1428p = aVarB.c();
        }
        if (!this.f1431s) {
            this.f1430r = aVarB.d();
        }
        int measuredWidth = this.f1428p;
        if (this.f1426n) {
            if (this.f1423k == null) {
                OverflowMenuButton overflowMenuButton = new OverflowMenuButton(this.f1198a);
                this.f1423k = overflowMenuButton;
                if (this.f1425m) {
                    overflowMenuButton.setImageDrawable(this.f1424l);
                    this.f1424l = null;
                    this.f1425m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1423k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1423k.getMeasuredWidth();
        } else {
            this.f1423k = null;
        }
        this.f1429q = measuredWidth;
        this.f1435w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.k
    public boolean i(androidx.appcompat.view.menu.o oVar) {
        boolean z5 = false;
        if (!oVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.o oVar2 = oVar;
        while (oVar2.f0() != this.f1200c) {
            oVar2 = (androidx.appcompat.view.menu.o) oVar2.f0();
        }
        View viewZ = z(oVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.D = oVar.getItem().getItemId();
        int size = oVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = oVar.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                z5 = true;
                break;
            }
        }
        a aVar = new a(this.f1199b, oVar, viewZ);
        this.f1438z = aVar;
        aVar.g(z5);
        this.f1438z.k();
        super.i(oVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public void j(androidx.appcompat.view.menu.h hVar, androidx.appcompat.view.menu.l.a aVar) {
        aVar.e(hVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1206i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.setPopupCallback(this.B);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i6) {
        if (viewGroup.getChildAt(i6) == this.f1423k) {
            return false;
        }
        return super.l(viewGroup, i6);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.h hVar, View view, ViewGroup viewGroup) {
        View actionView = hVar.getActionView();
        if (actionView == null || hVar.j()) {
            actionView = super.n(hVar, view, viewGroup);
        }
        actionView.setVisibility(hVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.l o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.l lVar = this.f1206i;
        androidx.appcompat.view.menu.l lVarO = super.o(viewGroup);
        if (lVar != lVarO) {
            ((ActionMenuView) lVarO).setPresenter(this);
        }
        return lVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i6, androidx.appcompat.view.menu.h hVar) {
        return hVar.l();
    }

    public boolean y() {
        return C() | B();
    }
}
