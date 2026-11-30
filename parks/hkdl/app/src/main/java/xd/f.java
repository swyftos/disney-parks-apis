package xd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class f extends g<Integer> {
    public f(List<je.a<Integer>> list) {
        super(list);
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
    int r(je.a<Integer> aVar, float f) {
        float f2;
        if (aVar.b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iH = aVar.c == null ? aVar.h() : aVar.e();
        je.c<A> cVar = this.e;
        if (cVar != 0) {
            f2 = f;
            Integer num = (Integer) cVar.b(aVar.g, aVar.h.floatValue(), aVar.b, Integer.valueOf(iH), f2, e(), f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        return ie.j.j(aVar.h(), iH, f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // xd.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer i(je.a<Integer> aVar, float f) {
        return Integer.valueOf(r(aVar, f));
    }
}
