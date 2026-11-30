package com.disney.wdpro.ma.orion.compose.ui.party.screen;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyCTAData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyLinkTicketDisplayData;
import com.disney.wdpro.ma.orion.compose.models.party.ProductHeaderData;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyCTAComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyDividerKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyHeaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyLinkTicketComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyProductHeaderComposableKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d0.w0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$NoTicketAndPassesScreen;", "data", "", "MANoTicketsAndPassesScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$NoTicketAndPassesScreen;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "Message", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMANoTicketsAndPassesScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANoTicketsAndPassesScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MANoTicketsAndPassesScreenComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,120:1\n87#2:121\n85#2,8:122\n94#2:170\n80#3,6:130\n87#3,3:145\n90#3,2:154\n94#3:169\n391#4,9:136\n400#4:156\n401#4,2:167\n4360#5,6:148\n1282#6,6:157\n1282#6,6:172\n113#7:163\n113#7:164\n113#7:165\n113#7:166\n113#7:171\n113#7:178\n113#7:179\n113#7:180\n113#7:181\n113#7:182\n*S KotlinDebug\n*F\n+ 1 MANoTicketsAndPassesScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MANoTicketsAndPassesScreenComposableKt\n*L\n40#1:121\n40#1:122,8\n40#1:170\n40#1:130,6\n40#1:145,3\n40#1:154,2\n40#1:169\n40#1:136,9\n40#1:156\n40#1:167,2\n40#1:148,6\n46#1:157,6\n105#1:172,6\n84#1:163\n85#1:164\n86#1:165\n87#1:166\n103#1:171\n50#1:178\n51#1:179\n52#1:180\n56#1:181\n70#1:182\n*E\n"})
public final class MANoTicketsAndPassesScreenComposableKt {
    public static final void MANoTicketsAndPassesScreenComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAModifyYourPartyScreen.NoTicketAndPassesScreen noTicketAndPassesScreen, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(noTicketAndPassesScreen, "data");
        n1.m mVarA = mVar.A(1296293422);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(noTicketAndPassesScreen) : mVarA.P(noTicketAndPassesScreen) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1296293422, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MANoTicketsAndPassesScreenComposable (MANoTicketsAndPassesScreenComposable.kt:38)");
            }
            androidx.compose.ui.e eVar4 = eVar3;
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.foundation.h.d(eVar3, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.h(), b2.e.a.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.f0.c(g0Var, aVar2, 1.0f, false, 2, (Object) null);
            boolean z = (i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(noTicketAndPassesScreen));
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.q
                    public final Object invoke(Object obj) {
                        return MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable$lambda$0$0$0(noTicketAndPassesScreen, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            LazyDslKt.LazyColumn(eVarC, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 0, 510);
            float f = 20;
            float f2 = 16;
            MAPartyCTAComposableKt.MAPartyCTAComposable(i3.h(p2.q(aVar2, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), 0.0f, 1, (Object) null), new MAPartyCTAData(noTicketAndPassesScreen.getCtaText(), false, null, 4, null), mVarA, MAPartyCTAData.$stable << 3, 0);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar4;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.r
                public final Object invoke(Object obj, Object obj2) {
                    return MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable$lambda$1(eVar2, noTicketAndPassesScreen, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANoTicketsAndPassesScreenComposable$lambda$0$0$0(final MAModifyYourPartyScreen.NoTicketAndPassesScreen noTicketAndPassesScreen, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-503317127, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.m
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable$lambda$0$0$0$0(noTicketAndPassesScreen, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-857175675, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.n
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable$lambda$0$0$0$1(noTicketAndPassesScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.items$default(lazyListScope, noTicketAndPassesScreen.getMessages().size(), (Function1) null, (Function1) null, v1.v.c(-294568510, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.o
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable$lambda$0$0$0$2(noTicketAndPassesScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$MANoTicketsAndPassesScreenComposableKt.INSTANCE.m317getLambda$67560272$orion_compose_ui_release(), 3, (Object) null);
        final MAPartyLinkTicketDisplayData linkTicketCTA = noTicketAndPassesScreen.getLinkTicketCTA();
        if (linkTicketCTA != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-2060573988, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.p
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MANoTicketsAndPassesScreenComposableKt.MANoTicketsAndPassesScreenComposable$lambda$0$0$0$3$0(linkTicketCTA, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANoTicketsAndPassesScreenComposable$lambda$0$0$0$0(MAModifyYourPartyScreen.NoTicketAndPassesScreen noTicketAndPassesScreen, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-503317127, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MANoTicketsAndPassesScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MANoTicketsAndPassesScreenComposable.kt:47)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable(p2.r(aVar, x3.h.h(f), x3.h.h(20), x3.h.h(f), 0.0f, 8, (Object) null), noTicketAndPassesScreen.getProductHeaderData(), mVar, ProductHeaderData.$stable << 3, 0);
            MAPartyDividerKt.MAPartyDivider(p2.r(aVar, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MANoTicketsAndPassesScreenComposable$lambda$0$0$0$1(MAModifyYourPartyScreen.NoTicketAndPassesScreen noTicketAndPassesScreen, i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-857175675, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MANoTicketsAndPassesScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MANoTicketsAndPassesScreenComposable.kt:58)");
            }
            MAPartyHeaderComposableKt.MAPartyHeaderComposable(null, noTicketAndPassesScreen.getNoPartyHeader(), null, null, mVar, 0, 13);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANoTicketsAndPassesScreenComposable$lambda$0$0$0$2(MAModifyYourPartyScreen.NoTicketAndPassesScreen noTicketAndPassesScreen, i0.h hVar, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= mVar.w(i) ? 32 : 16;
        }
        if (mVar.e((i2 & 145) != 144, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-294568510, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MANoTicketsAndPassesScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MANoTicketsAndPassesScreenComposable.kt:61)");
            }
            Message(noTicketAndPassesScreen.getMessages().get(i), mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANoTicketsAndPassesScreenComposable$lambda$0$0$0$3$0(MAPartyLinkTicketDisplayData mAPartyLinkTicketDisplayData, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2060573988, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MANoTicketsAndPassesScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MANoTicketsAndPassesScreenComposable.kt:68)");
            }
            MAPartyLinkTicketComposableKt.MAPartyLinkTicketComposable(p2.r(androidx.compose.ui.e.a, x3.h.h(16), x3.h.h(21), 0.0f, 0.0f, 12, (Object) null), new MAPartyLinkTicketDisplayData(mAPartyLinkTicketDisplayData.getLinkTicketCTA(), mAPartyLinkTicketDisplayData.getGuestImageConfig(), mAPartyLinkTicketDisplayData.getOnPartyTicketCTAClicked()), mVar, (MAPartyLinkTicketDisplayData.$stable << 3) | 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MANoTicketsAndPassesScreenComposable$lambda$1(androidx.compose.ui.e eVar, MAModifyYourPartyScreen.NoTicketAndPassesScreen noTicketAndPassesScreen, int i, int i2, n1.m mVar, int i3) {
        MANoTicketsAndPassesScreenComposable(eVar, noTicketAndPassesScreen, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void Message(final TextWithAccessibility textWithAccessibility, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(1909640989);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(textWithAccessibility) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1909640989, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.Message (MANoTicketsAndPassesScreenComposable.kt:98)");
            }
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), x3.h.h(20), 2, (Object) null);
            boolean zP = mVarA.P(textWithAccessibility);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.s
                    public final Object invoke(Object obj) {
                        return MANoTicketsAndPassesScreenComposableKt.Message$lambda$0$0(textWithAccessibility, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(textWithAccessibility.getText(), g3.u.f(eVarR, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null), mVar2, 0, 0, 65020);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.t
                public final Object invoke(Object obj, Object obj2) {
                    return MANoTicketsAndPassesScreenComposableKt.Message$lambda$1(textWithAccessibility, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Message$lambda$0$0(TextWithAccessibility textWithAccessibility, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, textWithAccessibility.getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Message$lambda$1(TextWithAccessibility textWithAccessibility, int i, n1.m mVar, int i2) {
        Message(textWithAccessibility, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
