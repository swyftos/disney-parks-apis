package androidx.appcompat.widget;

import Ta.AbstractC1293b;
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

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActionMenuPresenter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0776c extends androidx.appcompat.view.menu.b implements AbstractC1293b.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    RunnableC0074c f7006A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f7007B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final f f7008C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f7009D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d f7010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f7011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7013n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7015p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f7016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f7017r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f7018s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7019t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f7020u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f7021v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f7022w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f7023x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    e f7024y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    a f7025z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, R$attr.actionOverflowMenuStyle);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = C0776c.this.f7010k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) C0776c.this).f6323i : view2);
            }
            j(C0776c.this.f7008C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            C0776c c0776c = C0776c.this;
            c0776c.f7025z = null;
            c0776c.f7009D = 0;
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
            a aVar = C0776c.this.f7025z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class RunnableC0074c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f7028a;

        public RunnableC0074c(e eVar) {
            this.f7028a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) C0776c.this).f6317c != null) {
                ((androidx.appcompat.view.menu.b) C0776c.this).f6317c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) C0776c.this).f6323i;
            if (view != null && view.getWindowToken() != null && this.f7028a.m()) {
                C0776c.this.f7024y = this.f7028a;
            }
            C0776c.this.f7006A = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class d extends AppCompatImageView implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        /* JADX INFO: compiled from: ActionMenuPresenter.java */
        class a extends J {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ C0776c f7031j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C0776c c0776c) {
                super(view);
                this.f7031j = c0776c;
            }

            @Override // androidx.appcompat.widget.J
            public androidx.appcompat.view.menu.p b() {
                e eVar = C0776c.this.f7024y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.J
            public boolean c() {
                C0776c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.J
            public boolean d() {
                C0776c c0776c = C0776c.this;
                if (c0776c.f7006A != null) {
                    return false;
                }
                c0776c.B();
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
            setOnTouchListener(new a(this, C0776c.this));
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
            C0776c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i5, int i6, int i7, int i8) {
            boolean frame = super.setFrame(i5, i6, i7, i8);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                p017d0.a.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z4) {
            super(context, gVar, view, z4, R$attr.actionOverflowMenuStyle);
            h(8388613);
            j(C0776c.this.f7008C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (((androidx.appcompat.view.menu.b) C0776c.this).f6317c != null) {
                ((androidx.appcompat.view.menu.b) C0776c.this).f6317c.close();
            }
            C0776c.this.f7024y = null;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    private class f implements androidx.appcompat.view.menu.m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.D().e(false);
            }
            androidx.appcompat.view.menu.m.a aVarM = C0776c.this.m();
            if (aVarM != null) {
                aVarM.b(gVar, z4);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            if (gVar == ((androidx.appcompat.view.menu.b) C0776c.this).f6317c) {
                return false;
            }
            C0776c.this.f7009D = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            androidx.appcompat.view.menu.m.a aVarM = C0776c.this.m();
            if (aVarM != null) {
                return aVarM.c(gVar);
            }
            return false;
        }
    }

    public C0776c(Context context) {
        super(context, R$layout.abc_action_menu_layout, R$layout.abc_action_menu_item_layout);
        this.f7023x = new SparseBooleanArray();
        this.f7008C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f6323i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if ((childAt instanceof androidx.appcompat.view.menu.n.a) && ((androidx.appcompat.view.menu.n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f7010k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f7012m) {
            return this.f7011l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0074c runnableC0074c = this.f7006A;
        if (runnableC0074c != null && (obj = this.f6323i) != null) {
            ((View) obj).removeCallbacks(runnableC0074c);
            this.f7006A = null;
            return true;
        }
        e eVar = this.f7024y;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f7025z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.f7006A != null || E();
    }

    public boolean E() {
        e eVar = this.f7024y;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f7018s) {
            this.f7017r = androidx.appcompat.view.a.b(this.f6316b).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f6317c;
        if (gVar != null) {
            gVar.K(true);
        }
    }

    public void G(boolean z4) {
        this.f7021v = z4;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f6323i = actionMenuView;
        actionMenuView.a(this.f6317c);
    }

    public void I(Drawable drawable) {
        d dVar = this.f7010k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f7012m = true;
            this.f7011l = drawable;
        }
    }

    public void J(boolean z4) {
        this.f7013n = z4;
        this.f7014o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f7013n || E() || (gVar = this.f6317c) == null || this.f6323i == null || this.f7006A != null || gVar.z().isEmpty()) {
            return false;
        }
        RunnableC0074c runnableC0074c = new RunnableC0074c(new e(this.f6316b, this.f6317c, this.f7010k, true));
        this.f7006A = runnableC0074c;
        ((View) this.f6323i).post(runnableC0074c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void b(androidx.appcompat.view.menu.g gVar, boolean z4) {
        y();
        super.b(gVar, z4);
    }

    @Override // androidx.appcompat.view.menu.b
    public void c(androidx.appcompat.view.menu.i iVar, androidx.appcompat.view.menu.n.a aVar) {
        aVar.c(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f6323i);
        if (this.f7007B == null) {
            this.f7007B = new b();
        }
        actionMenuItemView.setPopupCallback(this.f7007B);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean f(androidx.appcompat.view.menu.r rVar) {
        boolean z4 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.e0() != this.f6317c) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.e0();
        }
        View viewZ = z(rVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.f7009D = rVar.getItem().getItemId();
        int size = rVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = rVar.getItem(i5);
            if (item.isVisible() && item.getIcon() != null) {
                z4 = true;
                break;
            }
        }
        a aVar = new a(this.f6316b, rVar, viewZ);
        this.f7025z = aVar;
        aVar.g(z4);
        this.f7025z.k();
        super.f(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void g(boolean z4) {
        super.g(z4);
        ((View) this.f6323i).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f6317c;
        boolean z5 = false;
        if (gVar != null) {
            ArrayList<androidx.appcompat.view.menu.i> arrayListS = gVar.s();
            int size = arrayListS.size();
            for (int i5 = 0; i5 < size; i5++) {
                AbstractC1293b abstractC1293bB = arrayListS.get(i5).b();
                if (abstractC1293bB != null) {
                    abstractC1293bB.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f6317c;
        ArrayList<androidx.appcompat.view.menu.i> arrayListZ = gVar2 != null ? gVar2.z() : null;
        if (this.f7013n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z5 = !arrayListZ.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z5 = true;
            }
        }
        if (z5) {
            if (this.f7010k == null) {
                this.f7010k = new d(this.f6315a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f7010k.getParent();
            if (viewGroup != this.f6323i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f7010k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f6323i;
                actionMenuView.addView(this.f7010k, actionMenuView.F());
            }
        } else {
            d dVar = this.f7010k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f6323i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f7010k);
                }
            }
        }
        ((ActionMenuView) this.f6323i).setOverflowReserved(this.f7013n);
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
        int i5;
        int iL;
        ?? r5;
        C0776c c0776c = this;
        androidx.appcompat.view.menu.g gVar = c0776c.f6317c;
        View view = null;
        ?? r6 = 0;
        if (gVar != null) {
            arrayListE = gVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i6 = c0776c.f7017r;
        int i7 = c0776c.f7016q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0776c.f6323i;
        boolean z4 = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.appcompat.view.menu.i iVar = arrayListE.get(i10);
            if (iVar.o()) {
                i8++;
            } else if (iVar.n()) {
                i9++;
            } else {
                z4 = true;
            }
            if (c0776c.f7021v && iVar.isActionViewExpanded()) {
                i6 = 0;
            }
        }
        if (c0776c.f7013n && (z4 || i9 + i8 > i6)) {
            i6--;
        }
        int i11 = i6 - i8;
        SparseBooleanArray sparseBooleanArray = c0776c.f7023x;
        sparseBooleanArray.clear();
        if (c0776c.f7019t) {
            int i12 = c0776c.f7022w;
            iL = i7 / i12;
            i5 = i12 + ((i7 % i12) / iL);
        } else {
            i5 = 0;
            iL = 0;
        }
        int i13 = 0;
        int i14 = 0;
        ?? r7 = c0776c;
        while (i13 < size) {
            androidx.appcompat.view.menu.i iVar2 = arrayListE.get(i13);
            if (iVar2.o()) {
                View viewN = r7.n(iVar2, view, viewGroup);
                if (r7.f7019t) {
                    iL -= ActionMenuView.L(viewN, i5, iL, iMakeMeasureSpec, r6);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i7 -= measuredWidth;
                if (i14 == 0) {
                    i14 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
                r5 = r6;
            } else if (iVar2.n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z5 = sparseBooleanArray.get(groupId2);
                boolean z6 = (i11 > 0 || z5) && i7 > 0 && (!r7.f7019t || iL > 0);
                boolean z7 = z6;
                if (z6) {
                    View viewN2 = r7.n(iVar2, null, viewGroup);
                    if (r7.f7019t) {
                        int iL2 = ActionMenuView.L(viewN2, i5, iL, iMakeMeasureSpec, 0);
                        iL -= iL2;
                        if (iL2 == 0) {
                            z7 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z8 = z7;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i7 -= measuredWidth2;
                    if (i14 == 0) {
                        i14 = measuredWidth2;
                    }
                    z6 = z8 & (!r7.f7019t ? i7 + i14 <= 0 : i7 < 0);
                }
                if (z6 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z5) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i15 = 0; i15 < i13; i15++) {
                        androidx.appcompat.view.menu.i iVar3 = arrayListE.get(i15);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.l()) {
                                i11++;
                            }
                            iVar3.u(false);
                        }
                    }
                }
                if (z6) {
                    i11--;
                }
                iVar2.u(z6);
                r5 = 0;
            } else {
                r5 = r6;
                iVar2.u(r5);
            }
            i13++;
            r6 = r5;
            size = size;
            view = null;
            r7 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void j(Context context, androidx.appcompat.view.menu.g gVar) {
        super.j(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f7014o) {
            this.f7013n = aVarB.h();
        }
        if (!this.f7020u) {
            this.f7015p = aVarB.c();
        }
        if (!this.f7018s) {
            this.f7017r = aVarB.d();
        }
        int measuredWidth = this.f7015p;
        if (this.f7013n) {
            if (this.f7010k == null) {
                d dVar = new d(this.f6315a);
                this.f7010k = dVar;
                if (this.f7012m) {
                    dVar.setImageDrawable(this.f7011l);
                    this.f7011l = null;
                    this.f7012m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f7010k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f7010k.getMeasuredWidth();
        } else {
            this.f7010k = null;
        }
        this.f7016q = measuredWidth;
        this.f7022w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean l(ViewGroup viewGroup, int i5) {
        if (viewGroup.getChildAt(i5) == this.f7010k) {
            return false;
        }
        return super.l(viewGroup, i5);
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
        androidx.appcompat.view.menu.n nVar = this.f6323i;
        androidx.appcompat.view.menu.n nVarO = super.o(viewGroup);
        if (nVar != nVarO) {
            ((ActionMenuView) nVarO).setPresenter(this);
        }
        return nVarO;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean q(int i5, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }

    public boolean y() {
        return C() | B();
    }
}
