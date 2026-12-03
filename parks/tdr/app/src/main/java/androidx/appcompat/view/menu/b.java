package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f6315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f6316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected g f6317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected LayoutInflater f6318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f6319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m.a f6320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected n f6323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6324j;

    public b(Context context, int i5, int i6) {
        this.f6315a = context;
        this.f6318d = LayoutInflater.from(context);
        this.f6321g = i5;
        this.f6322h = i6;
    }

    protected void a(View view, int i5) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f6323i).addView(view, i5);
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z4) {
        m.a aVar = this.f6320f;
        if (aVar != null) {
            aVar.b(gVar, z4);
        }
    }

    public abstract void c(i iVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public boolean d(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f6320f = aVar;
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
        m.a aVar = this.f6320f;
        g gVar = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            gVar = this.f6317c;
        }
        return aVar.c(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public void g(boolean z4) {
        ViewGroup viewGroup = (ViewGroup) this.f6323i;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f6317c;
        int i5 = 0;
        if (gVar != null) {
            gVar.r();
            ArrayList<i> arrayListE = this.f6317c.E();
            int size = arrayListE.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                i iVar = arrayListE.get(i7);
                if (q(i6, iVar)) {
                    View childAt = viewGroup.getChildAt(i6);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View viewN = n(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i6);
                    }
                    i6++;
                }
            }
            i5 = i6;
        }
        while (i5 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i5)) {
                i5++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void j(Context context, g gVar) {
        this.f6316b = context;
        this.f6319e = LayoutInflater.from(context);
        this.f6317c = gVar;
    }

    public n.a k(ViewGroup viewGroup) {
        return (n.a) this.f6318d.inflate(this.f6322h, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i5) {
        viewGroup.removeViewAt(i5);
        return true;
    }

    public m.a m() {
        return this.f6320f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(i iVar, View view, ViewGroup viewGroup) {
        n.a aVarK = view instanceof n.a ? (n.a) view : k(viewGroup);
        c(iVar, aVarK);
        return (View) aVarK;
    }

    public n o(ViewGroup viewGroup) {
        if (this.f6323i == null) {
            n nVar = (n) this.f6318d.inflate(this.f6321g, viewGroup, false);
            this.f6323i = nVar;
            nVar.a(this.f6317c);
            g(true);
        }
        return this.f6323i;
    }

    public void p(int i5) {
        this.f6324j = i5;
    }

    public abstract boolean q(int i5, i iVar);
}
