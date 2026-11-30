package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import a0.g0;
import a0.g1;
import a0.o0;
import a0.q0;
import a0.v0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.s;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a/\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "Lx3/h;", "cornerRadius", "lineWidth", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "durationMillis", "wasabiFoodPodAnimatedGradientBorder-ghNngFA", "(Landroidx/compose/ui/e;FFI)Landroidx/compose/ui/e;", "wasabiFoodPodAnimatedGradientBorder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Landroidx/compose/ui/graphics/i0;", "VendedBorderColors", "Ljava/util/List;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "rotation", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodAnimatedGradientBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodAnimatedGradientBorder.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodAnimatedGradientBorderKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,105:1\n113#2:106\n113#2:107\n1282#3,6:108\n85#4:114\n57#5:115\n61#5:118\n57#5:120\n61#5:123\n57#5:129\n61#5:132\n57#5:134\n61#5:137\n57#5:140\n61#5:143\n60#6:116\n70#6:119\n60#6:121\n70#6:124\n53#6,3:126\n60#6:130\n70#6:133\n60#6:135\n70#6:138\n60#6:141\n70#6:144\n22#7:117\n22#7:122\n22#7:131\n22#7:136\n22#7:139\n22#7:142\n22#7:145\n30#8:125\n221#9,5:146\n249#9,9:151\n138#9:160\n249#9,14:161\n259#9,4:175\n*S KotlinDebug\n*F\n+ 1 WasabiFoodPodAnimatedGradientBorder.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/WasabiFoodPodAnimatedGradientBorderKt\n*L\n43#1:106\n44#1:107\n56#1:108,6\n48#1:114\n61#1:115\n61#1:118\n65#1:120\n65#1:123\n67#1:129\n67#1:132\n76#1:134\n77#1:137\n86#1:140\n87#1:143\n61#1:116\n61#1:119\n65#1:121\n65#1:124\n65#1:126,3\n67#1:130\n67#1:133\n76#1:135\n77#1:138\n86#1:141\n87#1:144\n61#1:117\n65#1:122\n67#1:131\n76#1:136\n77#1:139\n86#1:142\n87#1:145\n65#1:125\n94#1:146,5\n94#1:151,9\n95#1:160\n95#1:161,14\n94#1:175,4\n*E\n"})
public final class WasabiFoodPodAnimatedGradientBorderKt {

    @NotNull
    private static final List<i0> VendedBorderColors;

    static {
        i0.a aVar = i0.b;
        VendedBorderColors = CollectionsKt.listOf(new i0[]{i0.m(aVar.c()), i0.m(k0.d(4283269362L)), i0.m(k0.d(4287385062L)), i0.m(k0.d(4292424665L)), i0.m(k0.d(4287385062L)), i0.m(k0.d(4283269362L)), i0.m(aVar.c())});
    }

    @NotNull
    /* JADX INFO: renamed from: wasabiFoodPodAnimatedGradientBorder-ghNngFA, reason: not valid java name */
    public static final androidx.compose.ui.e m352wasabiFoodPodAnimatedGradientBorderghNngFA(@NotNull androidx.compose.ui.e eVar, final float f, final float f2, final int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$wasabiFoodPodAnimatedGradientBorder");
        return androidx.compose.ui.c.c(eVar, (Function1) null, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.d
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WasabiFoodPodAnimatedGradientBorderKt.wasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0(i, f2, f, (androidx.compose.ui.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: renamed from: wasabiFoodPodAnimatedGradientBorder-ghNngFA$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m353wasabiFoodPodAnimatedGradientBorderghNngFA$default(androidx.compose.ui.e eVar, float f, float f2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = x3.h.h(10);
        }
        if ((i2 & 2) != 0) {
            f2 = x3.h.h(8);
        }
        if ((i2 & 4) != 0) {
            i = 3000;
        }
        return m352wasabiFoodPodAnimatedGradientBorderghNngFA(eVar, f, f2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e wasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0(int i, final float f, final float f2, androidx.compose.ui.e eVar, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$composed");
        mVar.s(-494865502);
        if (w.P()) {
            w.Y(-494865502, i2, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.wasabiFoodPodAnimatedGradientBorder.<anonymous> (WasabiFoodPodAnimatedGradientBorder.kt:46)");
        }
        final v4 v4VarC = v0.c(v0.g("wasabiQrBorder", mVar, 6, 0), 0.0f, 360.0f, a0.l.e(a0.l.l(i, 0, g0.e(), 2, (Object) null), (g1) null, 0L, 6, (Object) null), "wasabiQrBorderRotation", mVar, q0.f | 25008 | (o0.d << 9), 0);
        boolean zU = mVar.u(f) | mVar.u(f2) | mVar.changed(v4VarC);
        Object objN = mVar.N();
        if (zU || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.e
                public final Object invoke(Object obj) {
                    return WasabiFoodPodAnimatedGradientBorderKt.wasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0$1$0(f, f2, v4VarC, (j2.c) obj);
                }
            };
            mVar.G(objN);
        }
        androidx.compose.ui.e eVarD = androidx.compose.ui.draw.b.d(eVar, (Function1) objN);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return eVarD;
    }

    private static final float wasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0$0(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0$1$0(float f, float f2, v4 v4Var, j2.c cVar) throws Throwable {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(cVar, "$this$drawWithContent");
        cVar.O0();
        float fT1 = cVar.T1(f);
        float fT2 = cVar.T1(f2);
        if (Float.intBitsToFloat((int) (cVar.b() >> 32)) <= fT1 || Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) <= fT1) {
            return Unit.INSTANCE;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.b() >> 32)) / 2.0f;
        long jE = h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        float fHypot = ((float) Math.hypot(Float.intBitsToFloat((int) (cVar.b() >> 32)), Float.intBitsToFloat((int) (cVar.b() & 4294967295L)))) / 2.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fT2 - fT1, 0.0f);
        k1 k1VarA = s.a();
        k1VarA.q(m1.a.a());
        k1.r(k1VarA, h2.j.a(0.0f, 0.0f, Float.intBitsToFloat((int) (cVar.b() >> 32)), Float.intBitsToFloat((int) (cVar.b() & 4294967295L)), fT2, fT2), (k1.b) null, 2, (Object) null);
        k1.r(k1VarA, h2.j.a(fT1, fT1, Float.intBitsToFloat((int) (cVar.b() >> 32)) - fT1, Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) - fT1, fCoerceAtLeast, fCoerceAtLeast), (k1.b) null, 2, (Object) null);
        int iB = h0.a.b();
        j2.d dVarD0 = cVar.D0();
        long jB = dVarD0.b();
        dVarD0.d().u();
        try {
            dVarD0.h().e(k1VarA, iB);
            float fWasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0$0 = wasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0$0(v4Var);
            j2.d dVarD1 = cVar.D0();
            long jB2 = dVarD1.b();
            dVarD1.d().u();
            try {
                dVarD1.h().h(fWasabiFoodPodAnimatedGradientBorder_ghNngFA$lambda$0$0, jE);
                a0 a0VarF = a0.b.f(VendedBorderColors, jE);
                j2 = jB2;
                try {
                    j2.f.K1(cVar, a0VarF, fHypot, jE, 0.0f, (j2.g) null, (j0) null, 0, 120, (Object) null);
                    try {
                        dVarD1.d().o();
                        dVarD1.e(j2);
                        dVarD0.d().o();
                        dVarD0.e(jB);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        j = jB;
                        dVarD0.d().o();
                        dVarD0.e(j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jB;
                    try {
                        dVarD1.d().o();
                        dVarD1.e(j2);
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        dVarD0.d().o();
                        dVarD0.e(j);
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
