package xd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class o extends g<be.b> {

    class a extends je.c<be.b> {
        final /* synthetic */ je.b d;
        final /* synthetic */ je.c e;
        final /* synthetic */ be.b f;

        a(je.b bVar, je.c cVar, be.b bVar2) {
            this.d = bVar;
            this.e = cVar;
            this.f = bVar2;
        }

        @Override // je.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public be.b a(je.b<be.b> bVar) {
            this.d.h(bVar.f(), bVar.a(), bVar.g().a, bVar.b().a, bVar.d(), bVar.c(), bVar.e());
            String str = (String) this.e.a(this.d);
            be.b bVarB = bVar.c() == 1.0f ? bVar.b() : bVar.g();
            this.f.a(str, bVarB.b, bVarB.c, bVarB.d, bVarB.e, bVarB.f, bVarB.g, bVarB.h, bVarB.i, bVarB.j, bVarB.k, bVarB.l, bVarB.m);
            return this.f;
        }
    }

    public o(List<je.a<be.b>> list) {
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
    @Override // xd.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public be.b i(je.a<be.b> aVar, float f) {
        be.b bVar;
        je.c<A> cVar = this.e;
        if (cVar == 0) {
            return (f != 1.0f || (bVar = aVar.c) == null) ? aVar.b : bVar;
        }
        float f2 = aVar.g;
        Float f3 = aVar.h;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        be.b bVar2 = aVar.b;
        be.b bVar3 = bVar2;
        be.b bVar4 = aVar.c;
        return (be.b) cVar.b(f2, fFloatValue, bVar3, bVar4 == null ? bVar2 : bVar4, f, d(), f());
    }

    public void s(je.c<String> cVar) {
        super.o(new a(new je.b(), cVar, new be.b()));
    }
}
