package ee;

import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class l extends g<qe.d> {
    private final qe.d i;

    public l(List<qe.a<qe.d>> list) {
        super(list);
        this.i = new qe.d();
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
    @Override // ee.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public qe.d i(qe.a<qe.d> aVar, float f) {
        qe.d dVar;
        float f2;
        qe.d dVar2 = aVar.b;
        if (dVar2 == null || (dVar = aVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        qe.d dVar3 = dVar2;
        qe.d dVar4 = dVar;
        qe.c<A> cVar = this.e;
        if (cVar != 0) {
            f2 = f;
            qe.d dVar5 = (qe.d) cVar.b(aVar.g, aVar.h.floatValue(), dVar3, dVar4, f2, e(), f());
            if (dVar5 != null) {
                return dVar5;
            }
        } else {
            f2 = f;
        }
        this.i.d(pe.j.i(dVar3.b(), dVar4.b(), f2), pe.j.i(dVar3.c(), dVar4.c(), f2));
        return this.i;
    }
}
