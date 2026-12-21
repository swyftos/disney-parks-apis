package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f15667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f15668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g f15669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected LayoutInflater f15670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f15671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m.a f15672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected n f15675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15676j;

    public b(Context context, int i10, int i11) {
        this.f15667a = context;
        this.f15670d = LayoutInflater.from(context);
        this.f15673g = i10;
        this.f15674h = i11;
    }

    protected void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f15675i).addView(view, i10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z10) {
        m.a aVar = this.f15672f;
        if (aVar != null) {
            aVar.b(gVar, z10);
        }
    }

    public abstract void c(i iVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f15672f = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.m
    public boolean f(r rVar) {
        m.a aVar = this.f15672f;
        g gVar = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            gVar = this.f15669c;
        }
        return aVar.c(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f15675i;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f15669c;
        int i10 = 0;
        if (gVar != null) {
            gVar.r();
            ArrayList<i> arrayListE = this.f15669c.E();
            int size = arrayListE.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i iVar = arrayListE.get(i12);
                if (q(i11, iVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View viewN = n(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void j(Context context, g gVar) {
        this.f15668b = context;
        this.f15671e = LayoutInflater.from(context);
        this.f15669c = gVar;
    }

    public n.a k(ViewGroup viewGroup) {
        return (n.a) this.f15670d.inflate(this.f15674h, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a m() {
        return this.f15672f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(i iVar, View view, ViewGroup viewGroup) {
        n.a aVarK = view instanceof n.a ? (n.a) view : k(viewGroup);
        c(iVar, aVarK);
        return (View) aVarK;
    }

    public n o(ViewGroup viewGroup) {
        if (this.f15675i == null) {
            n nVar = (n) this.f15670d.inflate(this.f15673g, viewGroup, false);
            this.f15675i = nVar;
            nVar.a(this.f15669c);
            g(true);
        }
        return this.f15675i;
    }

    public void p(int i10) {
        this.f15676j = i10;
    }

    public abstract boolean q(int i10, i iVar);
}
