package p087r2;

import A2.g;
import B2.a;
import java.util.List;

/* JADX INFO: compiled from: FloatKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c extends f<Float> {
    public c(List<a<Float>> list) {
        super(list);
    }

    public float p() {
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
    float q(a<Float> aVar, float f5) {
        float f6;
        if (aVar.f210b == null || aVar.f211c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        B2.c<A> cVar = this.f19693e;
        if (cVar != 0) {
            f6 = f5;
            Float f7 = (Float) cVar.b(aVar.f215g, aVar.f216h.floatValue(), aVar.f210b, aVar.f211c, f6, e(), f());
            if (f7 != null) {
                return f7.floatValue();
            }
        } else {
            f6 = f5;
        }
        return g.k(aVar.f(), aVar.c(), f6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p087r2.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float i(a<Float> aVar, float f5) {
        return Float.valueOf(q(aVar, f5));
    }
}
