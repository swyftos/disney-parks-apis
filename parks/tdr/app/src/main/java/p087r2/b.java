package p087r2;

import A2.g;
import B2.a;
import B2.c;
import java.util.List;

/* JADX INFO: compiled from: ColorKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b extends f<Integer> {
    public b(List<a<Integer>> list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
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
    public int q(a<Integer> aVar, float f5) {
        float f6;
        Integer num = aVar.f210b;
        if (num == null || aVar.f211c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Integer num2 = num;
        int iIntValue = num2.intValue();
        Integer num3 = aVar.f211c;
        int iIntValue2 = num3.intValue();
        c<A> cVar = this.f19693e;
        if (cVar != 0) {
            f6 = f5;
            Integer num4 = (Integer) cVar.b(aVar.f215g, aVar.f216h.floatValue(), num2, num3, f6, e(), f());
            if (num4 != null) {
                return num4.intValue();
            }
        } else {
            f6 = f5;
        }
        return A2.b.c(g.c(f6, 0.0f, 1.0f), iIntValue, iIntValue2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p087r2.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer i(a<Integer> aVar, float f5) {
        return Integer.valueOf(q(aVar, f5));
    }
}
