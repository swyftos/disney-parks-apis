package com.disney.wdpro.ma.orion.compose.ui.party.components;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyLinkTicketDisplayData;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "data", "", "MAPartyLinkTicketComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyLinkTicketComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyLinkTicketComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyLinkTicketComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,65:1\n1282#2,6:66\n1282#2,6:72\n1282#2,6:116\n99#3:78\n96#3,9:79\n106#3:125\n80#4,6:88\n87#4,3:103\n90#4,2:112\n94#4:124\n391#5,9:94\n400#5:114\n401#5,2:122\n4360#6,6:106\n113#7:115\n*S KotlinDebug\n*F\n+ 1 MAPartyLinkTicketComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyLinkTicketComposableKt\n*L\n38#1:66,6\n37#1:72,6\n50#1:116,6\n32#1:78\n32#1:79,9\n32#1:125\n32#1:88,6\n32#1:103,3\n32#1:112,2\n32#1:124\n32#1:94,9\n32#1:114\n32#1:122,2\n32#1:106,6\n49#1:115\n*E\n"})
public final class MAPartyLinkTicketComposableKt {
    public static final void MAPartyLinkTicketComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAPartyLinkTicketDisplayData, "data");
        n1.m mVarA = mVar.A(1703567661);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(mAPartyLinkTicketDisplayData) : mVarA.P(mAPartyLinkTicketDisplayData) ? 32 : 16;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1703567661, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyLinkTicketComposable (MAPartyLinkTicketComposable.kt:30)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = f0.l.a();
                mVarA.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            int i6 = i5 & 112;
            boolean z = i6 == 32 || ((i5 & 64) != 0 && mVarA.P(mAPartyLinkTicketDisplayData));
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.a0
                    public final Object invoke() {
                        return MAPartyLinkTicketComposableKt.MAPartyLinkTicketComposable$lambda$1$0(mAPartyLinkTicketDisplayData);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.z.f(eVarD, mVar2, (e1) null, false, (String) null, (g3.j) null, (Function0) objN2, 28, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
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
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(aVar3, mAPartyLinkTicketDisplayData.getGuestImageConfig().getImageSize-D9Ej5fM()), mAPartyLinkTicketDisplayData.getGuestImageConfig().getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            androidx.compose.ui.e eVarR = p2.r(aVar3, x3.h.h(7), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            boolean z2 = i6 == 32 || ((i5 & 64) != 0 && mVarA.P(mAPartyLinkTicketDisplayData));
            Object objN3 = mVarA.N();
            if (z2 || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.b0
                    public final Object invoke(Object obj) {
                        return MAPartyLinkTicketComposableKt.MAPartyLinkTicketComposable$lambda$2$0$0(mAPartyLinkTicketDisplayData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarC = g3.u.c(eVarR, (Function1) objN3);
            String text = mAPartyLinkTicketDisplayData.getLinkTicketCTA().getText();
            int iF = u3.j.b.f();
            j3.g3 g3Var2 = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.BLACK_900, 16, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (n3.m) null, 24, 8, (Object) null);
            u3.j jVarH = u3.j.h(iF);
            eVar3 = eVar4;
            oa.l(text, eVarC, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, jVarH, 0L, 0, false, 0, 0, (Function1) null, g3Var2, mVarA, 0, 0, 65020);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.c0
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyLinkTicketComposableKt.MAPartyLinkTicketComposable$lambda$3(eVar3, mAPartyLinkTicketDisplayData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyLinkTicketComposable$lambda$1$0(MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData) {
        mAPartyLinkTicketDisplayData.getOnPartyTicketCTAClicked().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyLinkTicketComposable$lambda$2$0$0(MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, mAPartyLinkTicketDisplayData.getLinkTicketCTA().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyLinkTicketComposable$lambda$3(androidx.compose.ui.e eVar, MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, int i, int i2, n1.m mVar, int i3) {
        MAPartyLinkTicketComposable(eVar, mAPartyLinkTicketDisplayData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
