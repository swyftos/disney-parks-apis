package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f1195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f1196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected f f1197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected LayoutInflater f1198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f1199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k.a f1200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected l f1203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1204j;

    public a(Context context, int i6, int i7) {
        this.f1195a = context;
        this.f1198d = LayoutInflater.from(context);
        this.f1201g = i6;
        this.f1202h = i7;
    }

    protected void a(View view, int i6) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f1203i).addView(view, i6);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(f fVar, boolean z5) {
        k.a aVar = this.f1200f;
        if (aVar != null) {
            aVar.b(fVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean c(f fVar, h hVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.k
    public void d(boolean z5) {
        ViewGroup viewGroup = (ViewGroup) this.f1203i;
        if (viewGroup == null) {
            return;
        }
        f fVar = this.f1197c;
        int i6 = 0;
        if (fVar != null) {
            fVar.r();
            ArrayList<h> arrayListE = this.f1197c.E();
            int size = arrayListE.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                h hVar = arrayListE.get(i8);
                if (q(i7, hVar)) {
                    View childAt = viewGroup.getChildAt(i7);
                    h itemData = childAt instanceof l.a ? ((l.a) childAt).getItemData() : null;
                    View viewN = n(hVar, childAt, viewGroup);
                    if (hVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i7);
                    }
                    i7++;
                }
            }
            i6 = i7;
        }
        while (i6 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i6)) {
                i6++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean f(f fVar, h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void g(Context context, f fVar) {
        this.f1196b = context;
        this.f1199e = LayoutInflater.from(context);
        this.f1197c = fVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public void h(k.a aVar) {
        this.f1200f = aVar;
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
    @Override // androidx.appcompat.view.menu.k
    public boolean i(o oVar) {
        k.a aVar = this.f1200f;
        f fVar = oVar;
        if (aVar == null) {
            return false;
        }
        if (oVar == null) {
            fVar = this.f1197c;
        }
        return aVar.c(fVar);
    }

    public abstract void j(h hVar, l.a aVar);

    public l.a k(ViewGroup viewGroup) {
        return (l.a) this.f1198d.inflate(this.f1202h, viewGroup, false);
    }

    protected boolean l(ViewGroup viewGroup, int i6) {
        viewGroup.removeViewAt(i6);
        return true;
    }

    public k.a m() {
        return this.f1200f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(h hVar, View view, ViewGroup viewGroup) {
        l.a aVarK = view instanceof l.a ? (l.a) view : k(viewGroup);
        j(hVar, aVarK);
        return (View) aVarK;
    }

    public l o(ViewGroup viewGroup) {
        if (this.f1203i == null) {
            l lVar = (l) this.f1198d.inflate(this.f1201g, viewGroup, false);
            this.f1203i = lVar;
            lVar.c(this.f1197c);
            d(true);
        }
        return this.f1203i;
    }

    public void p(int i6) {
        this.f1204j = i6;
    }

    public abstract boolean q(int i6, h hVar);
}
