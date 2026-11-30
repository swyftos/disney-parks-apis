package com.disney.wdpro.ma.orion.compose.ui.pam.jam;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestItemComposableConfig;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamHeaderComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.OrionPamJamPurchaseScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestItemComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamHeaderComposeKt;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.model.OrionPamJamPurchaseItem;
import d0.w0;
import g3.e0;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;", "state", "", "OrionPamJamPurchaseScreenComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState;Ln1/m;I)V", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$JamOrderDetail;", "JamDataFetchedComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$JamOrderDetail;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "PamJamPurchaseScrollableContentComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/pam/jam/JamPurchaseUiState$JamOrderDetail;Ln1/m;II)V", "", "LOADER_TAG", "Ljava/lang/String;", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamJamPurchaseScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamJamPurchaseScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/OrionPamJamPurchaseScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,156:1\n1282#2,6:157\n70#3:163\n67#3,9:164\n77#3:203\n80#4,6:173\n87#4,3:188\n90#4,2:197\n94#4:202\n80#4,6:214\n87#4,3:229\n90#4,2:238\n94#4:246\n391#5,9:179\n400#5,3:199\n391#5,9:220\n400#5:240\n401#5,2:244\n4360#6,6:191\n4360#6,6:232\n87#7:204\n84#7,9:205\n94#7:247\n1869#8:241\n1870#8:243\n113#9:242\n*S KotlinDebug\n*F\n+ 1 OrionPamJamPurchaseScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/OrionPamJamPurchaseScreenComposableKt\n*L\n89#1:157,6\n87#1:163\n87#1:164,9\n87#1:203\n87#1:173,6\n87#1:188,3\n87#1:197,2\n87#1:202\n108#1:214,6\n108#1:229,3\n108#1:238,2\n108#1:246\n87#1:179,9\n87#1:199,3\n108#1:220,9\n108#1:240\n108#1:244,2\n87#1:191,6\n108#1:232,6\n108#1:204\n108#1:205,9\n108#1:247\n112#1:241\n112#1:243\n139#1:242\n*E\n"})
public final class OrionPamJamPurchaseScreenComposableKt {

    @NotNull
    private static final String LOADER_TAG = "OrionPamJamPurchaseLoader";

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void JamDataFetchedComposable(final JamPurchaseUiState.JamOrderDetail jamOrderDetail, m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(-1418797298);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(jamOrderDetail) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1418797298, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.JamDataFetchedComposable (OrionPamJamPurchaseScreenComposable.kt:85)");
            }
            e.a aVar = e.a;
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: xz.c
                    public final Object invoke(Object obj) {
                        return OrionPamJamPurchaseScreenComposableKt.JamDataFetchedComposable$lambda$0$0((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVarF = i3.f(x2.a(u.f(aVar, false, (Function1) objN, 1, (Object) null), "bwgs_screen_id"), 0.0f, 1, (Object) null);
            d0 d0VarI = q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarF);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            PamJamPurchaseScrollableContentComposable(androidx.compose.foundation.h.d(aVar, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), jamOrderDetail, mVarA, ((i2 << 3) & 112) | 6, 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xz.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPamJamPurchaseScreenComposableKt.JamDataFetchedComposable$lambda$2(jamOrderDetail, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JamDataFetchedComposable$lambda$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        e0.a(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit JamDataFetchedComposable$lambda$2(JamPurchaseUiState.JamOrderDetail jamOrderDetail, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        JamDataFetchedComposable(jamOrderDetail, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void OrionPamJamPurchaseScreenComposable(@Nullable final JamPurchaseUiState jamPurchaseUiState, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        m mVarA = mVar.A(390215572);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(jamPurchaseUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(390215572, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.OrionPamJamPurchaseScreenComposable (OrionPamJamPurchaseScreenComposable.kt:59)");
            }
            if (Intrinsics.areEqual(jamPurchaseUiState, JamPurchaseUiState.Initialized.INSTANCE)) {
                mVarA.s(-1564246708);
                mVarA.q();
            } else if (jamPurchaseUiState instanceof JamPurchaseUiState.JamOrderDetail) {
                mVarA.s(-1564213073);
                JamDataFetchedComposable((JamPurchaseUiState.JamOrderDetail) jamPurchaseUiState, mVarA, i2 & 14);
                mVarA.q();
            } else if (jamPurchaseUiState instanceof JamPurchaseUiState.Loading) {
                mVarA.s(-1564122212);
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "OrionPamJamPurchaseScreenComposable", null, ((JamPurchaseUiState.Loading) jamPurchaseUiState).getText(), null, null, null, null, mVarA, 54, 244);
                mVarA.q();
            } else if (jamPurchaseUiState instanceof JamPurchaseUiState.Error) {
                mVarA.s(-1563875204);
                MAErrorBannerComposableKt.MAErrorBannerComposable(((JamPurchaseUiState.Error) jamPurchaseUiState).getErrorBannerConfig(), (e) null, mVarA, MABannerConfig.$stable, 2);
                mVarA.q();
            } else {
                mVarA.s(-1563716980);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xz.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPamJamPurchaseScreenComposableKt.OrionPamJamPurchaseScreenComposable$lambda$0(jamPurchaseUiState, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionPamJamPurchaseScreenComposable$lambda$0(JamPurchaseUiState jamPurchaseUiState, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        OrionPamJamPurchaseScreenComposable(jamPurchaseUiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PamJamPurchaseScrollableContentComposable(e eVar, final JamPurchaseUiState.JamOrderDetail jamOrderDetail, m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        e eVar2;
        int i3;
        final e eVar3;
        m mVarA = mVar.A(722150621);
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
            i3 |= mVarA.P(jamOrderDetail) ? 32 : 16;
        }
        int i5 = 1;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(722150621, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.PamJamPurchaseScrollableContentComposable (OrionPamJamPurchaseScreenComposable.kt:106)");
            }
            e eVarI = l2.i(eVar3, l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarI);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVarA.s(-524903487);
            int i6 = 0;
            for (OrionPamJamPurchaseItem orionPamJamPurchaseItem : jamOrderDetail.getScrollableItems()) {
                if (orionPamJamPurchaseItem instanceof OrionPamJamPurchaseItem.Header) {
                    mVarA.s(-1466425100);
                    OrionPamJamPurchaseItem.Header header = (OrionPamJamPurchaseItem.Header) orionPamJamPurchaseItem;
                    MAPamJamHeaderComposeKt.MAPamJamHeaderComposable(null, new JamHeaderComposableConfig(header.getHeaderText(), header.getSubHeading()), mVarA, JamHeaderComposableConfig.$stable << 3, i5);
                    mVarA.q();
                } else if (orionPamJamPurchaseItem instanceof OrionPamJamPurchaseItem.OrderItem) {
                    mVarA.s(-1466100809);
                    OrionPamJamPurchaseItem.OrderItem orderItem = (OrionPamJamPurchaseItem.OrderItem) orionPamJamPurchaseItem;
                    MAPamJamGuestItemComposeKt.MAPamJamGuestItemCompose(null, new JamGuestItemComposableConfig(orderItem.getGuestList(), orderItem.getGuestBtnText(), orderItem.getGuestBtn(), false, 8, null), orderItem.getOrderIdentifier(), Integer.valueOf(i6), mVarA, JamGuestItemComposableConfig.$stable << 3, 1);
                    i6++;
                    mVarA.q();
                } else if (orionPamJamPurchaseItem instanceof OrionPamJamPurchaseItem.Divider) {
                    mVarA.s(-1465576258);
                    OrionPamJamPurchaseItem.Divider divider = (OrionPamJamPurchaseItem.Divider) orionPamJamPurchaseItem;
                    m mVar2 = mVarA;
                    h1.b(p2.q(e.a, divider.getPadding().getStart-D9Ej5fM(), divider.getPadding().getTop-D9Ej5fM(), divider.getPadding().getEnd-D9Ej5fM(), divider.getPadding().getBottom-D9Ej5fM()), MAHyperionColors.INSTANCE.getCoolGrey().getColor100-0d7_KjU(), x3.h.h(i5), 0.0f, mVar2, 384, 8);
                    mVarA = mVar2;
                    mVarA.q();
                } else {
                    if (!(orionPamJamPurchaseItem instanceof OrionPamJamPurchaseItem.Spacer)) {
                        mVarA.s(1615263765);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-1465105089);
                    l3.a(i3.r(e.a, ((OrionPamJamPurchaseItem.Spacer) orionPamJamPurchaseItem).m312getWidthD9Ej5fM()), mVarA, 0);
                    mVarA.q();
                }
                i5 = 1;
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: xz.a
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPamJamPurchaseScreenComposableKt.PamJamPurchaseScrollableContentComposable$lambda$1(eVar3, jamOrderDetail, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PamJamPurchaseScrollableContentComposable$lambda$1(e eVar, JamPurchaseUiState.JamOrderDetail jamOrderDetail, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        PamJamPurchaseScrollableContentComposable(eVar, jamOrderDetail, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
