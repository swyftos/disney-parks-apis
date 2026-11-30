package xd;

import android.graphics.Path;
import java.util.List;
import wd.s;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class m extends a<de.o, Path> {
    private final de.o i;
    private final Path j;
    private Path k;
    private Path l;
    private List<s> m;

    public m(List<je.a<de.o>> list) {
        super(list);
        this.i = new de.o();
        this.j = new Path();
    }

    @Override // xd.a
    protected boolean p() {
        List<s> list = this.m;
        return (list == null || list.isEmpty()) ? false : true;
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
    public Path i(je.a<de.o> aVar, float f) {
        de.o oVar = aVar.b;
        de.o oVar2 = aVar.c;
        this.i.c(oVar, oVar2 == null ? oVar : oVar2, f);
        de.o oVarG = this.i;
        List<s> list = this.m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                oVarG = this.m.get(size).g(oVarG);
            }
        }
        ie.j.h(oVarG, this.j);
        if (this.e == null) {
            return this.j;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        ie.j.h(oVar, this.k);
        if (oVar2 != null) {
            ie.j.h(oVar2, this.l);
        }
        je.c<A> cVar = this.e;
        float f2 = aVar.g;
        float fFloatValue = aVar.h.floatValue();
        Path path = this.k;
        return (Path) cVar.b(f2, fFloatValue, path, oVar2 == null ? path : this.l, f, e(), f());
    }

    public void s(List<s> list) {
        this.m = list;
    }
}
