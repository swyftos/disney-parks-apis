package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;
import p159m0.AbstractC4507b;

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActionMenuPresenter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C2249c extends androidx.appcompat.view.menu.b implements AbstractC4507b.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    RunnableC0190c f16358A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f16359B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final f f16360C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f16361D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d f16362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f16363l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16364m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16365n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f16369r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16370s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16371t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16372u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f16373v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f16374w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f16375x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    e f16376y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    a f16377z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, R$attr.actionOverflowMenuStyle);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = C2249c.this.f16362k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) C2249c.this).f15675i : view2);
            }
            j(C2249c.this.f16360C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            C2249c c2249c = C2249c.this;
            c2249c.f16377z = null;
            c2249c.f16361D = 0;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            a aVar = C2249c.this.f16377z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class RunnableC0190c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f16380a;

        public RunnableC0190c(e eVar) {
            this.f16380a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) C2249c.this).f15669c != null) {
                ((androidx.appcompat.view.menu.b) C2249c.this).f15669c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) C2249c.this).f15675i;
            if (view != null && view.getWindowToken() != null && this.f16380a.m()) {
                C2249c.this.f16376y = this.f16380a;
            }
            C2249c.this.f16358A = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class d extends AppCompatImageView implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        /* JADX INFO: compiled from: ActionMenuPresenter.java */
        class a extends J {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ C2249c f16383j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C2249c c2249c) {
                super(view);
                this.f16383j = c2249c;
            }

            @Override // androidx.appcompat.widget.J
            public androidx.appcompat.view.menu.p b() {
                e eVar = C2249c.this.f16376y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.J
            public boolean c() {
                C2249c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.J
            public boolean d() {
                C2249c c2249c = C2249c.this;
                if (c2249c.f16358A != null) {
                    return false;
                }
                c2249c.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R$attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            d0.a(this, getContentDescription());
            setOnTouchListener(new a(this, C2249c.this));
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
            C2249c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                p028c0.a.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z10) {
            super(context, gVar, view, z10, R$attr.actionOverflowMenuStyle);
            h(8388613);
            j(C2249c.this.f16360C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (((androidx.appcompat.view.menu.b) C2249c.this).f15669c != null) {
                ((androidx.appcompat.view.menu.b) C2249c.this).f15669c.close();
            }
            C2249c.this.f16376y = null;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class f implements androidx.appcompat.view.menu.m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.D().e(false);
            }
            androidx.appcompat.view.menu.m.a aVarM = C2249c.this.m();
            if (aVarM != null) {
                aVarM.b(gVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            if (gVar == ((androidx.appcompat.view.menu.b) C2249c.this).f15669c) {
                return false;
            }
            C2249c.this.f16361D = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            androidx.appcompat.view.menu.m.a aVarM = C2249c.this.m();
            if (aVarM != null) {
                return aVarM.c(gVar);
            }
            return false;
        }
    }

    public C2249c(Context context) {
        super(context, R$layout.abc_action_menu_layout, R$layout.abc_action_menu_item_layout);
        this.f16375x = new SparseBooleanArray();
        this.f16360C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f15675i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.n.a) && ((androidx.appcompat.view.menu.n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f16362k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f16364m) {
            return this.f16363l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0190c runnableC0190c = this.f16358A;
        if (runnableC0190c != null && (obj = this.f15675i) != null) {
            ((View) obj).removeCallbacks(runnableC0190c);
            this.f16358A = null;
            return true;
        }
        e eVar = this.f16376y;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f16377z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.f16358A != null || E();
    }

    public boolean E() {
        e eVar = this.f16376y;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f16370s) {
            this.f16369r = androidx.appcompat.view.a.b(this.f15668b).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f15669c;
        if (gVar != null) {
            gVar.K(true);
        }
    }

    public void G(boolean z10) {
        this.f16373v = z10;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f15675i = actionMenuView;
        actionMenuView.a(this.f15669c);
    }

    public void I(Drawable drawable) {
        d dVar = this.f16362k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f16364m = true;
            this.f16363l = drawable;
        }
    }

    public void J(boolean z10) {
        this.f16365n = z10;
        this.f16366o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f16365n || E() || (gVar = this.f15669c) == null || this.f15675i == null || this.f16358A != null || gVar.z().isEmpty()) {
            return false;
        }
        RunnableC0190c runnableC0190c = new RunnableC0190c(new e(this.f15668b, this.f15669c, this.f16362k, true));
        this.f16358A = runnableC0190c;
        ((View) this.f15675i).post(runnableC0190c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
        y();
        super.b(gVar, z10);
    }

    @Override // androidx.appcompat.view.menu.b
    public void c(androidx.appcompat.view.menu.i iVar, androidx.appcompat.view.menu.n.a aVar) {
        aVar.c(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f15675i);
        if (this.f16359B == null) {
            this.f16359B = new b();
        }
        actionMenuItemView.setPopupCallback(this.f16359B);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean f(androidx.appcompat.view.menu.r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.e0() != this.f15669c) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.e0();
        }
        View viewZ = z(rVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.f16361D = rVar.getItem().getItemId();
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f15668b, rVar, viewZ);
        this.f16377z = aVar;
        aVar.g(z10);
        this.f16377z.k();
        super.f(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void g(boolean z10) {
        super.g(z10);
        ((View) this.f15675i).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f15669c;
        boolean z11 = false;
        if (gVar != null) {
            ArrayList<androidx.appcompat.view.menu.i> arrayListS = gVar.s();
            int size = arrayListS.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC4507b abstractC4507bA = arrayListS.get(i10).a();
                if (abstractC4507bA != null) {
                    abstractC4507bA.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f15669c;
        ArrayList<androidx.appcompat.view.menu.i> arrayListZ = gVar2 != null ? gVar2.z() : null;
        if (this.f16365n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z11 = !arrayListZ.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f16362k == null) {
                this.f16362k = new d(this.f15667a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f16362k.getParent();
            if (viewGroup != this.f15675i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f16362k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f15675i;
                actionMenuView.addView(this.f16362k, actionMenuView.F());
            }
        } else {
            d dVar = this.f16362k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f15675i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f16362k);
                }
            }
        }
        ((ActionMenuView) this.f15675i).setOverflowReserved(this.f16365n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.i] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.m
    public boolean h() {
        ArrayList<androidx.appcompat.view.menu.i> arrayListE;
        int size;
        int i10;
        int iL;
        ?? r10;
        C2249c c2249c = this;
        androidx.appcompat.view.menu.g gVar = c2249c.f15669c;
        View view = null;
        ?? r11 = 0;
        if (gVar != null) {
            arrayListE = gVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i11 = c2249c.f16369r;
        int i12 = c2249c.f16368q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c2249c.f15675i;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.i iVar = arrayListE.get(i15);
            if (iVar.o()) {
                i13++;
            } else if (iVar.n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (c2249c.f16373v && iVar.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (c2249c.f16365n && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = c2249c.f16375x;
        sparseBooleanArray.clear();
        if (c2249c.f16371t) {
            int i17 = c2249c.f16374w;
            iL = i12 / i17;
            i10 = i17 + ((i12 % i17) / iL);
        } else {
            i10 = 0;
            iL = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = c2249c;
        while (i18 < size) {
            androidx.appcompat.view.menu.i iVar2 = arrayListE.get(i18);
            if (iVar2.o()) {
                View viewN = r12.n(iVar2, view, viewGroup);
                if (r12.f16371t) {
                    iL -= ActionMenuView.L(viewN, i10, iL, iMakeMeasureSpec, r11);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
                r10 = r11;
            } else if (iVar2.n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f16371t || iL > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewN2 = r12.n(iVar2, null, viewGroup);
                    if (r12.f16371t) {
                        int iL2 = ActionMenuView.L(viewN2, i10, iL, iMakeMeasureSpec, 0);
                        iL -= iL2;
                        if (iL2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f16371t ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.i iVar3 = arrayListE.get(i20);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.l()) {
                                i16++;
                            }
                            iVar3.u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                iVar2.u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                iVar2.u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void j(Context context, androidx.appcompat.view.menu.g gVar) {
        super.j(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f16366o) {
            this.f16365n = aVarB.h();
        }
        if (!this.f16372u) {
            this.f16367p = aVarB.c();
        }
        if (!this.f16370s) {
            this.f16369r = aVarB.d();
        }
        int measuredWidth = this.f16367p;
        if (this.f16365n) {
            if (this.f16362k == null) {
                d dVar = new d(this.f15667a);
                this.f16362k = dVar;
                if (this.f16364m) {
                    dVar.setImageDrawable(this.f16363l);
                    this.f16363l = null;
                    this.f16364m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f16362k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f16362k.getMeasuredWidth();
        } else {
            this.f16362k = null;
        }
        this.f16368q = measuredWidth;
        this.f16374w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean l(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f16362k) {
            return false;
        }
        return super.l(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.b
    public View n(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.n(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f15675i;
        androidx.appcompat.view.menu.n nVarO = super.o(viewGroup);
        if (nVar != nVarO) {
            ((ActionMenuView) nVarO).setPresenter(this);
        }
        return nVarO;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean q(int i10, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }

    public boolean y() {
        return C() | B();
    }
}
