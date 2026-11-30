package ee;

import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class o extends g<ie.b> {

    class a extends qe.c<ie.b> {
        final /* synthetic */ qe.b d;
        final /* synthetic */ qe.c e;
        final /* synthetic */ ie.b f;

        a(qe.b bVar, qe.c cVar, ie.b bVar2) {
            this.d = bVar;
            this.e = cVar;
            this.f = bVar2;
        }

        @Override // qe.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ie.b a(qe.b<ie.b> bVar) {
            this.d.h(bVar.f(), bVar.a(), bVar.g().a, bVar.b().a, bVar.d(), bVar.c(), bVar.e());
            String str = (String) this.e.a(this.d);
            ie.b bVarB = bVar.c() == 1.0f ? bVar.b() : bVar.g();
            this.f.a(str, bVarB.b, bVarB.c, bVarB.d, bVarB.e, bVarB.f, bVarB.g, bVarB.h, bVarB.i, bVarB.j, bVarB.k, bVarB.l, bVarB.m);
            return this.f;
        }
    }

    public o(List<qe.a<ie.b>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
    public ie.b i(qe.a<ie.b> aVar, float f) {
        ie.b bVar;
        qe.c<A> cVar = this.e;
        if (cVar == 0) {
            return (f != 1.0f || (bVar = aVar.c) == null) ? aVar.b : bVar;
        }
        float f2 = aVar.g;
        Float f3 = aVar.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        ie.b bVar2 = aVar.b;
        ie.b bVar3 = bVar2;
        ie.b bVar4 = aVar.c;
        return (ie.b) cVar.b(f2, fFloatValue, bVar3, bVar4 == null ? bVar2 : bVar4, f, d(), f());
    }

    public void s(qe.c<String> cVar) {
        super.o(new a(new qe.b(), cVar, new ie.b()));
    }
}
