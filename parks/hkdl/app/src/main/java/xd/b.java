package xd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b extends g<Integer> {
    public b(List<je.a<Integer>> list) {
        super(list);
    }

    public int r() {
        return s(b(), d());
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
    public int s(je.a<Integer> aVar, float f) {
        float f2;
        Float f3;
        if (aVar.b == null || aVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        je.c<A> cVar = this.e;
        if (cVar == 0 || (f3 = aVar.h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) cVar.b(aVar.g, f3.floatValue(), aVar.b, aVar.c, f2, e(), f());
            if (num != null) {
                return num.intValue();
            }
        }
        return ie.c.c(ie.j.b(f2, 0.0f, 1.0f), aVar.b.intValue(), aVar.c.intValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // xd.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer i(je.a<Integer> aVar, float f) {
        return Integer.valueOf(s(aVar, f));
    }
}
