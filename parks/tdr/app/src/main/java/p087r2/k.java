package p087r2;

import A2.g;
import B2.a;
import B2.c;
import B2.d;
import java.util.List;

/* JADX INFO: compiled from: ScaleKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k extends f<d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f19714i;

    public k(List<a<d>> list) {
        super(list);
        this.f19714i = new d();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p087r2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public d i(a<d> aVar, float f5) {
        d dVar;
        float f6;
        d dVar2 = aVar.f210b;
        if (dVar2 == null || (dVar = aVar.f211c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        d dVar3 = dVar2;
        d dVar4 = dVar;
        c<A> cVar = this.f19693e;
        if (cVar != 0) {
            f6 = f5;
            d dVar5 = (d) cVar.b(aVar.f215g, aVar.f216h.floatValue(), dVar3, dVar4, f6, e(), f());
            if (dVar5 != null) {
                return dVar5;
            }
        } else {
            f6 = f5;
        }
        this.f19714i.d(g.k(dVar3.b(), dVar4.b(), f6), g.k(dVar3.c(), dVar4.c(), f6));
        return this.f19714i;
    }
}
