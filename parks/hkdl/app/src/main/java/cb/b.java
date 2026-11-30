package cb;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.layout.v;
import d3.d0;
import d3.f0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import u2.c0;
import u2.o;
import u2.v0;
import w2.c2;
import w2.e0;
import w2.t;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BE\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J#\u0010\"\u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010!J#\u0010'\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J#\u0010+\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b+\u0010(J#\u0010,\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b,\u0010(J\u0013\u0010/\u001a\u00020.*\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\u00020.*\u000201H\u0016¢\u0006\u0004\b2\u00103R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\b@\u0010DR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\\8&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010N¨\u0006b"}, d2 = {"Lcb/b;", "Landroidx/compose/ui/Modifier$c;", "Lw2/t;", "Lw2/e0;", "Lw2/c2;", "Ly1/e;", "alignment", "Lu2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "clipToBounds", "", "contentDescription", "Lbb/j;", "constraintSizeResolver", "<init>", "(Ly1/e;Lu2/h;FLandroidx/compose/ui/graphics/j0;ZLjava/lang/String;Lbb/j;)V", "Le2/k;", "dstSize", "N2", "(J)J", "Lu3/b;", "constraints", "S2", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lu2/o;", "Lu2/n;", "", "height", "minIntrinsicWidth", "(Lu2/o;Lu2/n;I)I", "maxIntrinsicWidth", "width", "minIntrinsicHeight", "maxIntrinsicHeight", "Lg2/c;", "", "j", "(Lg2/c;)V", "Ld3/f0;", "D0", "(Ld3/f0;)V", "a", "Ly1/e;", "getAlignment", "()Ly1/e;", "T2", "(Ly1/e;)V", "b", "Lu2/h;", "getContentScale", "()Lu2/h;", "X2", "(Lu2/h;)V", "c", "F", "getAlpha", "()F", "(F)V", "d", "Landroidx/compose/ui/graphics/j0;", "getColorFilter", "()Landroidx/compose/ui/graphics/j0;", "f", "(Landroidx/compose/ui/graphics/j0;)V", "e", "Z", "getClipToBounds", "()Z", "U2", "(Z)V", "Ljava/lang/String;", "P2", "()Ljava/lang/String;", "W2", "(Ljava/lang/String;)V", "g", "Lbb/j;", "O2", "()Lbb/j;", "V2", "(Lbb/j;)V", "Li2/d;", "Q2", "()Li2/d;", "painter", "q2", "shouldAutoInvalidate", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentPainterModifier.kt\ncoil3/compose/internal/AbstractContentPainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 utils.kt\ncoil3/compose/internal/UtilsKt\n+ 7 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactor\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,467:1\n148#2:468\n148#2:469\n148#2:470\n148#2:471\n153#2:472\n33#2:481\n153#2:490\n33#2:498\n57#3:473\n61#3:477\n63#3:491\n57#3:492\n65#3:495\n61#3:496\n63#3:502\n57#3:503\n65#3:506\n61#3:507\n60#4:474\n70#4:478\n53#4,3:482\n60#4:486\n70#4:489\n60#4:493\n70#4:497\n53#4,3:499\n60#4:504\n70#4:508\n22#5:475\n22#5:479\n22#5:487\n22#5:494\n22#5:505\n207#6:476\n207#6:480\n41#7:485\n46#7:488\n61#8,3:509\n249#9,14:512\n*S KotlinDebug\n*F\n+ 1 ContentPainterModifier.kt\ncoil3/compose/internal/AbstractContentPainterNode\n*L\n302#1:468\n318#1:469\n334#1:470\n350#1:471\n365#1:472\n369#1:481\n393#1:490\n429#1:498\n370#1:473\n371#1:477\n417#1:491\n417#1:492\n417#1:495\n417#1:496\n429#1:502\n429#1:503\n429#1:506\n429#1:507\n370#1:474\n371#1:478\n369#1:482,3\n374#1:486\n374#1:489\n417#1:493\n417#1:497\n429#1:499,3\n429#1:504\n429#1:508\n370#1:475\n371#1:479\n374#1:487\n417#1:494\n429#1:505\n370#1:476\n371#1:480\n374#1:485\n374#1:488\n438#1:509,3\n444#1:512,14\n*E\n"})
public abstract class b extends Modifier.c implements t, e0, c2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private y1.e alignment;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private u2.h contentScale;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private j0 colorFilter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String contentDescription;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private k1.j constraintSizeResolver;

    public b(y1.e eVar, u2.h hVar, float f, j0 j0Var, boolean z, String str, k1.j jVar) {
        this.alignment = eVar;
        this.contentScale = hVar;
        this.alpha = f;
        this.colorFilter = j0Var;
        this.clipToBounds = z;
        this.contentDescription = str;
        this.constraintSizeResolver = jVar;
    }

    private final long N2(long dstSize) {
        if (e2.k.k(dstSize)) {
            return e2.k.b.b();
        }
        long jK = getPainter().k();
        if (jK == 9205357640488583168L) {
            return dstSize;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jK >> 32));
        if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (dstSize >> 32));
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jK & 4294967295L));
        if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (dstSize & 4294967295L));
        }
        long jD = e2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        long jA = this.contentScale.a(jD, dstSize);
        return (Math.abs(Float.intBitsToFloat((int) (jA >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (4294967295L & jA))) > Float.MAX_VALUE) ? dstSize : v0.b(jA, jD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(v vVar, v.a aVar) {
        v.a.R(aVar, vVar, 0, 0, 0.0f, 4, (Object) null);
        return Unit.INSTANCE;
    }

    private final long S2(long constraints) {
        float fD;
        int iM;
        float fC;
        boolean zJ = u3.b.j(constraints);
        boolean zI = u3.b.i(constraints);
        if (!zJ || !zI) {
            i2.d dVarQ2 = getPainter();
            boolean z = u3.b.h(constraints) && u3.b.g(constraints);
            long jK = dVarQ2.k();
            if (jK != 9205357640488583168L) {
                if (!z || (!zJ && !zI)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jK >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jK & 4294967295L));
                    fD = Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE ? m.d(constraints, fIntBitsToFloat) : u3.b.n(constraints);
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        fC = m.c(constraints, fIntBitsToFloat2);
                    } else {
                        iM = u3.b.m(constraints);
                    }
                    long jN2 = N2(e2.k.d((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fD)) << 32)));
                    return u3.b.d(constraints, u3.c.g(constraints, MathKt.roundToInt(Float.intBitsToFloat((int) (jN2 >> 32)))), 0, u3.c.f(constraints, MathKt.roundToInt(Float.intBitsToFloat((int) (jN2 & 4294967295L)))), 0, 10, (Object) null);
                }
                fD = u3.b.l(constraints);
                iM = u3.b.k(constraints);
                fC = iM;
                long jN3 = N2(e2.k.d((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fD)) << 32)));
                return u3.b.d(constraints, u3.c.g(constraints, MathKt.roundToInt(Float.intBitsToFloat((int) (jN3 >> 32)))), 0, u3.c.f(constraints, MathKt.roundToInt(Float.intBitsToFloat((int) (jN3 & 4294967295L)))), 0, 10, (Object) null);
            }
            if (z && (!(dVarQ2 instanceof k1.e) || ((bb.e.c) ((k1.e) dVarQ2).x().getValue()).getPainter() != null)) {
                return u3.b.d(constraints, u3.b.l(constraints), 0, u3.b.k(constraints), 0, 10, (Object) null);
            }
        }
        return constraints;
    }

    public void D0(f0 f0Var) {
        String str = this.contentDescription;
        if (str != null) {
            d0.d0(f0Var, str);
            d0.m0(f0Var, d3.j.b.e());
        }
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final k1.j getConstraintSizeResolver() {
        return this.constraintSizeResolver;
    }

    /* JADX INFO: renamed from: P2, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: Q2 */
    public abstract i2.d getPainter();

    public final void T2(y1.e eVar) {
        this.alignment = eVar;
    }

    public final void U2(boolean z) {
        this.clipToBounds = z;
    }

    public final void V2(k1.j jVar) {
        this.constraintSizeResolver = jVar;
    }

    public final void W2(String str) {
        this.contentDescription = str;
    }

    public final void X2(u2.h hVar) {
        this.contentScale = hVar;
    }

    public final void c(float f) {
        this.alpha = f;
    }

    public final void f(j0 j0Var) {
        this.colorFilter = j0Var;
    }

    public void j(g2.c cVar) {
        long jN2 = N2(cVar.b());
        long jA = this.alignment.a(m.o(jN2), m.o(cVar.b()), cVar.getLayoutDirection());
        int i = u3.n.i(jA);
        int iJ = u3.n.j(jA);
        g2.d dVarE0 = cVar.E0();
        long jB = dVarE0.b();
        dVarE0.e().u();
        try {
            g2.h hVarI = dVarE0.i();
            if (this.clipToBounds) {
                g2.h.j(hVarI, 0.0f, 0.0f, 0.0f, 0.0f, 0, 31, (Object) null);
            }
            hVarI.d(i, iJ);
            getPainter().j(cVar, jN2, this.alpha, this.colorFilter);
            dVarE0.e().n();
            dVarE0.f(jB);
            cVar.M0();
        } catch (Throwable th) {
            dVarE0.e().n();
            dVarE0.f(jB);
            throw th;
        }
    }

    public int maxIntrinsicHeight(o oVar, u2.n nVar, int i) {
        long jB = u3.c.b(0, i, 0, 0, 13, (Object) null);
        k1.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.w(jB);
        }
        if (getPainter().k() == 9205357640488583168L) {
            return nVar.S(i);
        }
        long jS2 = S2(jB);
        return Math.max(u3.b.m(jS2), nVar.S(i));
    }

    public int maxIntrinsicWidth(o oVar, u2.n nVar, int i) {
        long jB = u3.c.b(0, 0, 0, i, 7, (Object) null);
        k1.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.w(jB);
        }
        if (getPainter().k() == 9205357640488583168L) {
            return nVar.m0(i);
        }
        long jS2 = S2(jB);
        return Math.max(u3.b.n(jS2), nVar.m0(i));
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public u2.e0 m203measure3p2s80s(androidx.compose.ui.layout.m mVar, c0 c0Var, long j) {
        k1.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.w(j);
        }
        final v vVarN0 = c0Var.n0(S2(j));
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.P0(), vVarN0.C0(), (Map) null, new Function1() { // from class: cb.a
            public final Object invoke(Object obj) {
                return b.R2(vVarN0, (v.a) obj);
            }
        }, 4, (Object) null);
    }

    public int minIntrinsicHeight(o oVar, u2.n nVar, int i) {
        long jB = u3.c.b(0, i, 0, 0, 13, (Object) null);
        k1.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.w(jB);
        }
        if (getPainter().k() == 9205357640488583168L) {
            return nVar.a0(i);
        }
        long jS2 = S2(jB);
        return Math.max(u3.b.m(jS2), nVar.a0(i));
    }

    public int minIntrinsicWidth(o oVar, u2.n nVar, int i) {
        long jB = u3.c.b(0, 0, 0, i, 7, (Object) null);
        k1.j jVar = this.constraintSizeResolver;
        if (jVar != null) {
            jVar.w(jB);
        }
        if (getPainter().k() == 9205357640488583168L) {
            return nVar.k0(i);
        }
        long jS2 = S2(jB);
        return Math.max(u3.b.n(jS2), nVar.k0(i));
    }

    public boolean q2() {
        return false;
    }
}
