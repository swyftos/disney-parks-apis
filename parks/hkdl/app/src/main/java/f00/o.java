package f00;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.m1;
import java.util.List;
import k1.n3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import z.f1;
import z.g0;
import z.o0;
import z.q0;
import z.v0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lu3/h;", "cornerRadius", "lineWidth", "", "durationMillis", "c", "(Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;", "", "Landroidx/compose/ui/graphics/i0;", "VendedBorderColors", "Ljava/util/List;", "", "rotation", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodAnimatedGradientBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodAnimatedGradientBorder.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodAnimatedGradientBorderKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,105:1\n113#2:106\n113#2:107\n1282#3,6:108\n85#4:114\n57#5:115\n61#5:118\n57#5:120\n61#5:123\n57#5:129\n61#5:132\n57#5:134\n61#5:137\n57#5:140\n61#5:143\n60#6:116\n70#6:119\n60#6:121\n70#6:124\n53#6,3:126\n60#6:130\n70#6:133\n60#6:135\n70#6:138\n60#6:141\n70#6:144\n22#7:117\n22#7:122\n22#7:131\n22#7:136\n22#7:139\n22#7:142\n22#7:145\n30#8:125\n221#9,5:146\n249#9,9:151\n138#9:160\n249#9,14:161\n259#9,4:175\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodAnimatedGradientBorder.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodAnimatedGradientBorderKt\n*L\n43#1:106\n44#1:107\n56#1:108,6\n48#1:114\n61#1:115\n61#1:118\n65#1:120\n65#1:123\n67#1:129\n67#1:132\n76#1:134\n77#1:137\n86#1:140\n87#1:143\n61#1:116\n61#1:119\n65#1:121\n65#1:124\n65#1:126,3\n67#1:130\n67#1:133\n76#1:135\n77#1:138\n86#1:141\n87#1:144\n61#1:117\n65#1:122\n67#1:131\n76#1:136\n77#1:139\n86#1:142\n87#1:145\n65#1:125\n94#1:146,5\n94#1:151,9\n95#1:160\n95#1:161,14\n94#1:175,4\n*E\n"})
public final class o {
    private static final List<i0> VendedBorderColors;

    static {
        i0.a aVar = i0.b;
        VendedBorderColors = CollectionsKt.listOf(new i0[]{i0.l(aVar.c()), i0.l(k0.d(4283269362L)), i0.l(k0.d(4287385062L)), i0.l(k0.d(4292424665L)), i0.l(k0.d(4287385062L)), i0.l(k0.d(4283269362L)), i0.l(aVar.c())});
    }

    public static final Modifier c(Modifier modifier, final float f, final float f2, final int i) {
        Intrinsics.checkNotNullParameter(modifier, "$this$wasabiFoodPodAnimatedGradientBorder");
        return androidx.compose.ui.c.c(modifier, (Function1) null, new Function3() { // from class: f00.m
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o.e(i, f2, f, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, (Object) null);
    }

    public static /* synthetic */ Modifier d(Modifier modifier, float f, float f2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = u3.h.h(10);
        }
        if ((i2 & 2) != 0) {
            f2 = u3.h.h(8);
        }
        if ((i2 & 4) != 0) {
            i = 3000;
        }
        return c(modifier, f, f2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier e(int i, final float f, final float f2, Modifier modifier, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(modifier, "$this$composed");
        composer.v(-494865502);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-494865502, i2, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.wasabiFoodPodAnimatedGradientBorder.<anonymous> (WasabiFoodPodAnimatedGradientBorder.kt:46)");
        }
        final n3 n3VarC = v0.c(v0.g("wasabiQrBorder", composer, 6, 0), 0.0f, 360.0f, z.l.e(z.l.l(i, 0, g0.e(), 2, (Object) null), (f1) null, 0L, 6, (Object) null), "wasabiQrBorderRotation", composer, q0.f | 25008 | (o0.d << 9), 0);
        boolean zX = composer.x(f) | composer.x(f2) | composer.changed(n3VarC);
        Object objO = composer.O();
        if (zX || objO == Composer.a.a()) {
            objO = new Function1() { // from class: f00.n
                public final Object invoke(Object obj) {
                    return o.g(f, f2, n3VarC, (g2.c) obj);
                }
            };
            composer.I(objO);
        }
        Modifier modifierD = androidx.compose.ui.draw.b.d(modifier, (Function1) objO);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return modifierD;
    }

    private static final float f(n3<Float> n3Var) {
        return ((Number) n3Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(float f, float f2, n3 n3Var, g2.c cVar) throws Throwable {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(cVar, "$this$drawWithContent");
        cVar.M0();
        float fV1 = cVar.V1(f);
        float fV2 = cVar.V1(f2);
        if (Float.intBitsToFloat((int) (cVar.b() >> 32)) <= fV1 || Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) <= fV1) {
            return Unit.INSTANCE;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.b() >> 32)) / 2.0f;
        long jE = e2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        float fHypot = ((float) Math.hypot(Float.intBitsToFloat((int) (cVar.b() >> 32)), Float.intBitsToFloat((int) (cVar.b() & 4294967295L)))) / 2.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fV2 - fV1, 0.0f);
        k1 k1VarA = androidx.compose.ui.graphics.s.a();
        k1VarA.p(m1.a.a());
        k1.t(k1VarA, e2.j.a(0.0f, 0.0f, Float.intBitsToFloat((int) (cVar.b() >> 32)), Float.intBitsToFloat((int) (cVar.b() & 4294967295L)), fV2, fV2), (k1.b) null, 2, (Object) null);
        k1.t(k1VarA, e2.j.a(fV1, fV1, Float.intBitsToFloat((int) (cVar.b() >> 32)) - fV1, Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) - fV1, fCoerceAtLeast, fCoerceAtLeast), (k1.b) null, 2, (Object) null);
        int iB = h0.a.b();
        g2.d dVarE0 = cVar.E0();
        long jB = dVarE0.b();
        dVarE0.e().u();
        try {
            dVarE0.i().e(k1VarA, iB);
            float f3 = f(n3Var);
            g2.d dVarE1 = cVar.E0();
            long jB2 = dVarE1.b();
            dVarE1.e().u();
            try {
                dVarE1.i().g(f3, jE);
                androidx.compose.ui.graphics.a0 a0VarF = androidx.compose.ui.graphics.a0.b.f(VendedBorderColors, jE);
                j2 = jB2;
                try {
                    g2.f.O1(cVar, a0VarF, fHypot, jE, 0.0f, (g2.g) null, (j0) null, 0, 120, (Object) null);
                    try {
                        dVarE1.e().n();
                        dVarE1.f(j2);
                        dVarE0.e().n();
                        dVarE0.f(jB);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        j = jB;
                        dVarE0.e().n();
                        dVarE0.f(j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jB;
                    try {
                        dVarE1.e().n();
                        dVarE1.f(j2);
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        dVarE0.e().n();
                        dVarE0.f(j);
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                j = jB;
                j2 = jB2;
            }
        } catch (Throwable th5) {
            th = th5;
            j = jB;
        }
    }
}
