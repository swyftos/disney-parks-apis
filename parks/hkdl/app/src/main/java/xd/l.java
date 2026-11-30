package xd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class l extends g<je.d> {
    private final je.d i;

    public l(List<je.a<je.d>> list) {
        super(list);
        this.i = new je.d();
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
    @Override // xd.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public je.d i(je.a<je.d> aVar, float f) {
        je.d dVar;
        float f2;
        je.d dVar2 = aVar.b;
        if (dVar2 == null || (dVar = aVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        je.d dVar3 = dVar2;
        je.d dVar4 = dVar;
        je.c<A> cVar = this.e;
        if (cVar != 0) {
            f2 = f;
            je.d dVar5 = (je.d) cVar.b(aVar.g, aVar.h.floatValue(), dVar3, dVar4, f2, e(), f());
            if (dVar5 != null) {
                return dVar5;
            }
        } else {
            f2 = f;
        }
        this.i.d(ie.j.i(dVar3.b(), dVar4.b(), f2), ie.j.i(dVar3.c(), dVar4.c(), f2));
        return this.i;
    }
}
