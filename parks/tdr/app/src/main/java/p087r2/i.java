package p087r2;

import B2.a;
import B2.c;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f19709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f19710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PathMeasure f19711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h f19712l;

    public i(List<? extends a<PointF>> list) {
        super(list);
        this.f19709i = new PointF();
        this.f19710j = new float[2];
        this.f19711k = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(a<PointF> aVar, float f5) {
        float f6;
        h hVar = (h) aVar;
        Path pathJ = hVar.j();
        if (pathJ == null) {
            return aVar.f210b;
        }
        c<A> cVar = this.f19693e;
        if (cVar != 0) {
            f6 = f5;
            PointF pointF = (PointF) cVar.b(hVar.f215g, hVar.f216h.floatValue(), hVar.f210b, hVar.f211c, e(), f6, f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f6 = f5;
        }
        if (this.f19712l != hVar) {
            this.f19711k.setPath(pathJ, false);
            this.f19712l = hVar;
        }
        PathMeasure pathMeasure = this.f19711k;
        pathMeasure.getPosTan(pathMeasure.getLength() * f6, this.f19710j, null);
        PointF pointF2 = this.f19709i;
        float[] fArr = this.f19710j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f19709i;
    }
}
