package p212q2;

import A2.a;
import A2.c;
import A2.d;
import java.util.List;
import p329z2.g;

/* JADX INFO: compiled from: ScaleKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k extends f<d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f50311i;

    public k(List<a<d>> list) {
        super(list);
        this.f50311i = new d();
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
    @Override // p212q2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public d i(a<d> aVar, float f10) {
        d dVar;
        float f11;
        d dVar2 = aVar.f104b;
        if (dVar2 == null || (dVar = aVar.f105c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        d dVar3 = dVar2;
        d dVar4 = dVar;
        c<A> cVar = this.f50290e;
        if (cVar != 0) {
            f11 = f10;
            d dVar5 = (d) cVar.b(aVar.f109g, aVar.f110h.floatValue(), dVar3, dVar4, f11, e(), f());
            if (dVar5 != null) {
                return dVar5;
            }
        } else {
            f11 = f10;
        }
        this.f50311i.d(g.k(dVar3.b(), dVar4.b(), f11), g.k(dVar3.c(), dVar4.c(), f11));
        return this.f50311i;
    }
}
