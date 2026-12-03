package p087r2;

import B2.a;
import B2.c;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PointKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f19713i;

    public j(List<a<PointF>> list) {
        super(list);
        this.f19713i = new PointF();
    }

    @Override // p087r2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(a<PointF> aVar, float f5) {
        return j(aVar, f5, f5, f5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
    @Override // p087r2.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF j(a<PointF> aVar, float f5, float f6, float f7) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = aVar.f210b;
        if (pointF3 == null || (pointF = aVar.f211c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        c<A> cVar = this.f19693e;
        if (cVar != 0 && (pointF2 = (PointF) cVar.b(aVar.f215g, aVar.f216h.floatValue(), pointF4, pointF5, f5, e(), f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f19713i;
        float f8 = pointF4.x;
        float f9 = f8 + (f6 * (pointF5.x - f8));
        float f10 = pointF4.y;
        pointF6.set(f9, f10 + (f7 * (pointF5.y - f10)));
        return this.f19713i;
    }
}
