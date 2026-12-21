package p212q2;

import A2.a;
import A2.c;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i extends f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f50306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f50307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PathMeasure f50308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h f50309l;

    public i(List<? extends a<PointF>> list) {
        super(list);
        this.f50306i = new PointF();
        this.f50307j = new float[2];
        this.f50308k = new PathMeasure();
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
    @Override // p212q2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(a<PointF> aVar, float f10) {
        float f11;
        h hVar = (h) aVar;
        Path pathJ = hVar.j();
        if (pathJ == null) {
            return aVar.f104b;
        }
        c<A> cVar = this.f50290e;
        if (cVar != 0) {
            f11 = f10;
            PointF pointF = (PointF) cVar.b(hVar.f109g, hVar.f110h.floatValue(), hVar.f104b, hVar.f105c, e(), f11, f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f11 = f10;
        }
        if (this.f50309l != hVar) {
            this.f50308k.setPath(pathJ, false);
            this.f50309l = hVar;
        }
        PathMeasure pathMeasure = this.f50308k;
        pathMeasure.getPosTan(pathMeasure.getLength() * f11, this.f50307j, null);
        PointF pointF2 = this.f50306i;
        float[] fArr = this.f50307j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f50306i;
    }
}
