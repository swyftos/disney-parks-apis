package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;", "errorModel", "", "OrionOrderItemRemovalErrorComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;Ln1/m;II)V", MMEConstants.ML_MODEL, "OrderItemRemovalErrorComposablePreview", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOrderItemRemovalErrorComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOrderItemRemovalErrorComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionOrderItemRemovalErrorComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,138:1\n113#2:139\n113#2:177\n113#2:178\n113#2:179\n113#2:180\n113#2:224\n113#2:231\n113#2:252\n113#2:253\n99#3:140\n96#3,9:141\n106#3:251\n80#4,6:150\n87#4,3:165\n90#4,2:174\n80#4,6:191\n87#4,3:206\n90#4,2:215\n94#4:246\n94#4:250\n391#5,9:156\n400#5:176\n391#5,9:197\n400#5:217\n401#5,2:244\n401#5,2:248\n4360#6,6:168\n4360#6,6:209\n87#7:181\n84#7,9:182\n94#7:247\n1282#8,6:218\n1282#8,6:225\n1282#8,6:232\n1282#8,6:238\n*S KotlinDebug\n*F\n+ 1 OrionOrderItemRemovalErrorComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionOrderItemRemovalErrorComposableKt\n*L\n47#1:139\n50#1:177\n51#1:178\n52#1:179\n63#1:180\n79#1:224\n93#1:231\n57#1:252\n58#1:253\n45#1:140\n45#1:141,9\n45#1:251\n45#1:150,6\n45#1:165,3\n45#1:174,2\n63#1:191,6\n63#1:206,3\n63#1:215,2\n63#1:246\n45#1:250\n45#1:156,9\n45#1:176\n63#1:197,9\n63#1:217\n63#1:244,2\n45#1:248,2\n45#1:168,6\n63#1:209,6\n63#1:181\n63#1:182,9\n63#1:247\n66#1:218,6\n80#1:225,6\n96#1:232,6\n99#1:238,6\n*E\n"})
public final class OrionOrderItemRemovalErrorComposableKt {
    public static final void OrderItemRemovalErrorComposablePreview(@NotNull final OrderItemRemovalErrorModel orderItemRemovalErrorModel, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orderItemRemovalErrorModel, MMEConstants.ML_MODEL);
        n1.m mVarA = mVar.A(-487195468);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orderItemRemovalErrorModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-487195468, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemRemovalErrorComposablePreview (OrionOrderItemRemovalErrorComposable.kt:132)");
            }
            OrionOrderItemRemovalErrorComposable(null, orderItemRemovalErrorModel, mVarA, (i2 << 3) & 112, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.p
                public final Object invoke(Object obj, Object obj2) {
                    return OrionOrderItemRemovalErrorComposableKt.OrderItemRemovalErrorComposablePreview$lambda$0(orderItemRemovalErrorModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemRemovalErrorComposablePreview$lambda$0(OrderItemRemovalErrorModel orderItemRemovalErrorModel, int i, n1.m mVar, int i2) {
        OrderItemRemovalErrorComposablePreview(orderItemRemovalErrorModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrionOrderItemRemovalErrorComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final OrderItemRemovalErrorModel orderItemRemovalErrorModel, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(orderItemRemovalErrorModel, "errorModel");
        n1.m mVarA = mVar.A(1819622000);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(orderItemRemovalErrorModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1819622000, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionOrderItemRemovalErrorComposable (OrionOrderItemRemovalErrorComposable.kt:43)");
            }
            androidx.compose.ui.e eVarN = p2.n(i3.f(eVar3, 0.0f, 1, (Object) null), x3.h.h(16));
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ = jVar.j();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarB = c3.b(eVarJ, aVar.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarN);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVar4 = eVar3;
            v7.c(f2.e.a(i3.i(i3.w(eVar3, x3.h.h(35)), x3.h.h(24)), o0.h.d(x3.h.h(12))), (x1) null, androidx.compose.ui.graphics.k0.d(4294498815L), 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(507107856, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.k
                public final Object invoke(Object obj, Object obj2) {
                    return OrionOrderItemRemovalErrorComposableKt.OrionOrderItemRemovalErrorComposable$lambda$0$0(orderItemRemovalErrorModel, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1573248, 58);
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            float f = 8;
            androidx.compose.ui.e eVarR = p2.r(aVar3, x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            boolean zP = mVarA.P(orderItemRemovalErrorModel);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.l
                    public final Object invoke(Object obj) {
                        return OrionOrderItemRemovalErrorComposableKt.OrionOrderItemRemovalErrorComposable$lambda$0$1$0$0(orderItemRemovalErrorModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar3, false, (Function1) objN, 1, (Object) null);
            MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
            MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
            MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
            oa.l(orderItemRemovalErrorModel.getTitle().getText(), eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
            androidx.compose.ui.e eVarR2 = p2.r(aVar3, 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null);
            boolean zP2 = mVarA.P(orderItemRemovalErrorModel);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.m
                    public final Object invoke(Object obj) {
                        return OrionOrderItemRemovalErrorComposableKt.OrionOrderItemRemovalErrorComposable$lambda$0$1$1$0(orderItemRemovalErrorModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(orderItemRemovalErrorModel.getDescription().getText(), g3.u.f(eVarR2, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, androidx.compose.ui.graphics.k0.d(4278190080L), (n3.m) null, (Integer) null, 24, (Object) null), mVarA, 0, 0, 65532);
            androidx.compose.ui.e eVarP = p2.p(aVar3, 0.0f, x3.h.h(4), 1, (Object) null);
            Function0<Unit> reloadCtaListener = orderItemRemovalErrorModel.getReloadCtaListener();
            Object objN3 = mVarA.N();
            n1.m.a aVar4 = n1.m.a;
            if (objN3 == aVar4.a()) {
                objN3 = f0.l.a();
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarF2 = androidx.compose.foundation.z.f(eVarP, (f0.m) objN3, (e1) null, false, (String) null, (g3.j) null, reloadCtaListener, 28, (Object) null);
            boolean zP3 = mVarA.P(orderItemRemovalErrorModel);
            Object objN4 = mVarA.N();
            if (zP3 || objN4 == aVar4.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.n
                    public final Object invoke(Object obj) {
                        return OrionOrderItemRemovalErrorComposableKt.OrionOrderItemRemovalErrorComposable$lambda$0$1$3$0(orderItemRemovalErrorModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            mVar2 = mVarA;
            oa.l(orderItemRemovalErrorModel.getReloadCta().getText(), g3.u.c(eVarF2, (Function1) objN4), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, mAHyperionColors.getBlue().getColor700-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65020);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.review.detail.o
                public final Object invoke(Object obj, Object obj2) {
                    return OrionOrderItemRemovalErrorComposableKt.OrionOrderItemRemovalErrorComposable$lambda$1(eVar2, orderItemRemovalErrorModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionOrderItemRemovalErrorComposable$lambda$0$0(OrderItemRemovalErrorModel orderItemRemovalErrorModel, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(507107856, i, -1, "com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionOrderItemRemovalErrorComposable.<anonymous>.<anonymous> (OrionOrderItemRemovalErrorComposable.kt:54)");
            }
            MAAssetComposableKt.MAAssetComposable(p2.o(i3.r(androidx.compose.ui.e.a, x3.h.h(16)), x3.h.h(9), x3.h.h(4)), orderItemRemovalErrorModel.getAssetType(), (String) null, (x2.h) null, mVar, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionOrderItemRemovalErrorComposable$lambda$0$1$0$0(OrderItemRemovalErrorModel orderItemRemovalErrorModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orderItemRemovalErrorModel.getTitle().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionOrderItemRemovalErrorComposable$lambda$0$1$1$0(OrderItemRemovalErrorModel orderItemRemovalErrorModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orderItemRemovalErrorModel.getDescription().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionOrderItemRemovalErrorComposable$lambda$0$1$3$0(OrderItemRemovalErrorModel orderItemRemovalErrorModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, orderItemRemovalErrorModel.getReloadCta().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionOrderItemRemovalErrorComposable$lambda$1(androidx.compose.ui.e eVar, OrderItemRemovalErrorModel orderItemRemovalErrorModel, int i, int i2, n1.m mVar, int i3) {
        OrionOrderItemRemovalErrorComposable(eVar, orderItemRemovalErrorModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
