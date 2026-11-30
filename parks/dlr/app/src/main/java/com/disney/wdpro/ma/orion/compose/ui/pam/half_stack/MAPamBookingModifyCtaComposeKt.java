package com.disney.wdpro.ma.orion.compose.ui.pam.half_stack;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.halfStack.PamPurchasedModifyCtaComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.half_stack.MAPamBookingModifyCtaComposeKt;
import f0.l;
import g3.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/halfStack/PamPurchasedModifyCtaComposableConfig;", "data", "", "MAPamBookingModifyCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/halfStack/PamPurchasedModifyCtaComposableConfig;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPamBookingModifyCtaCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPamBookingModifyCtaCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/half_stack/MAPamBookingModifyCtaComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,77:1\n1282#2,6:78\n1282#2,6:85\n113#3:84\n113#3:124\n113#3:162\n113#3:167\n99#4,6:91\n106#4:213\n80#5,6:97\n87#5,3:112\n90#5,2:121\n80#5,6:135\n87#5,3:150\n90#5,2:159\n94#5:165\n80#5,6:179\n87#5,3:194\n90#5,2:203\n94#5:208\n94#5:212\n391#6,9:103\n400#6:123\n391#6,9:141\n400#6:161\n401#6,2:163\n391#6,9:185\n400#6,3:205\n401#6,2:210\n4360#7,6:115\n4360#7,6:153\n4360#7,6:197\n70#8:125\n67#8,9:126\n77#8:166\n87#9:168\n83#9,10:169\n94#9:209\n*S KotlinDebug\n*F\n+ 1 MAPamBookingModifyCtaCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/half_stack/MAPamBookingModifyCtaComposeKt\n*L\n36#1:78,6\n43#1:85,6\n40#1:84\n53#1:124\n58#1:162\n62#1:167\n37#1:91,6\n37#1:213\n37#1:97,6\n37#1:112,3\n37#1:121,2\n51#1:135,6\n51#1:150,3\n51#1:159,2\n51#1:165\n63#1:179,6\n63#1:194,3\n63#1:203,2\n63#1:208\n37#1:212\n37#1:103,9\n37#1:123\n51#1:141,9\n51#1:161\n51#1:163,2\n63#1:185,9\n63#1:205,3\n37#1:210,2\n37#1:115,6\n51#1:153,6\n63#1:197,6\n51#1:125\n51#1:126,9\n51#1:166\n63#1:168\n63#1:169,10\n63#1:209\n*E\n"})
public final class MAPamBookingModifyCtaComposeKt {
    public static final void MAPamBookingModifyCompose(@Nullable e eVar, @NotNull final PamPurchasedModifyCtaComposableConfig pamPurchasedModifyCtaComposableConfig, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final e eVar2;
        Intrinsics.checkNotNullParameter(pamPurchasedModifyCtaComposableConfig, "data");
        m mVarA = mVar.A(-1642179073);
        if ((i & 48) == 0) {
            i3 = ((i & 64) == 0 ? mVarA.changed(pamPurchasedModifyCtaComposableConfig) : mVarA.P(pamPurchasedModifyCtaComposableConfig) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if (mVarA.e((i3 & 17) != 16, i3 & 1)) {
            e eVar3 = (i2 & 1) != 0 ? e.a : eVar;
            if (w.P()) {
                w.Y(-1642179073, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.half_stack.MAPamBookingModifyCompose (MAPamBookingModifyCtaCompose.kt:34)");
            }
            Function0<Unit> clickAction = pamPurchasedModifyCtaComposableConfig.getClickAction();
            if (clickAction == null) {
                mVarA.s(1815864769);
                Object objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = new Function0() { // from class: wz.a
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                clickAction = (Function0) objN;
            } else {
                mVarA.s(-1881086987);
            }
            mVarA.q();
            Function0<Unit> function0 = clickAction;
            e.a aVar = e.a;
            e eVarH = i3.h(p2.n(h.d(aVar, i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(16)), 0.0f, 1, (Object) null);
            Object objN2 = mVarA.N();
            if (objN2 == m.a.a()) {
                objN2 = l.a();
                mVarA.G(objN2);
            }
            e eVarF = z.f(eVarH, (f0.m) objN2, (e1) null, false, (String) null, j.j(j.b.a()), function0, 12, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            b2.e.c cVarI = aVar2.i();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarF);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            float f = 25;
            e eVarB = g3.a.b(i3.r(aVar, x3.h.h(f)), aVar2.i());
            d0 d0VarI = q.i(aVar2.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarB);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(aVar, x3.h.h(f)), pamPurchasedModifyCtaComposableConfig.getImageAssetType(), (String) null, (x2.h) null, mVarA, 6, 12);
            mVarA.i();
            l3.a(i3.w(aVar, x3.h.h(8)), mVarA, 6);
            d0 d0VarA = c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, aVar);
            Function0 function0A3 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar3.f());
            g0 g0Var = g0.a;
            oa.l(pamPurchasedModifyCtaComposableConfig.getGuestName().getText(), aVar, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVarA, 48, 0, 65532);
            mVarA = mVarA;
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: wz.b
                public final Object invoke(Object obj, Object obj2) {
                    return MAPamBookingModifyCtaComposeKt.MAPamBookingModifyCompose$lambda$3(eVar2, pamPurchasedModifyCtaComposableConfig, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamBookingModifyCompose$lambda$3(e eVar, PamPurchasedModifyCtaComposableConfig pamPurchasedModifyCtaComposableConfig, int i, int i2, m mVar, int i3) {
        MAPamBookingModifyCompose(eVar, pamPurchasedModifyCtaComposableConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
