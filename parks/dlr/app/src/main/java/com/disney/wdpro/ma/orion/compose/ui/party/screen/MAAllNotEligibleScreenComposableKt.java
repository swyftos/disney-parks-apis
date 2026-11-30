package com.disney.wdpro.ma.orion.compose.ui.party.screen;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.models.party.MANotEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyCTAData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyLinkTicketDisplayData;
import com.disney.wdpro.ma.orion.compose.models.party.ProductHeaderData;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAGuestListItemKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyCTAComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyDividerKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyHeaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyLinkTicketComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyProductHeaderComposableKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d0.w0;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$AllNotEligibleScreen;", "data", "", "MAAllNotEligibleScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$AllNotEligibleScreen;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAllNotEligibleScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAllNotEligibleScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MAAllNotEligibleScreenComposableKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,91:1\n70#2:92\n67#2,9:93\n77#2:143\n80#3,6:102\n87#3,3:117\n90#3,2:126\n94#3:142\n391#4,9:108\n400#4:128\n401#4,2:140\n4360#5,6:120\n113#6:129\n113#6:136\n113#6:137\n113#6:138\n113#6:139\n113#6:157\n113#6:158\n113#6:159\n113#6:160\n113#6:161\n113#6:162\n1282#7,6:130\n168#8,13:144\n*S KotlinDebug\n*F\n+ 1 MAAllNotEligibleScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MAAllNotEligibleScreenComposableKt\n*L\n32#1:92\n32#1:93,9\n32#1:143\n32#1:102,6\n32#1:117,3\n32#1:126,2\n32#1:142\n32#1:108,9\n32#1:128\n32#1:140,2\n32#1:120,6\n37#1:129\n79#1:136\n80#1:137\n81#1:138\n82#1:139\n41#1:157\n42#1:158\n43#1:159\n47#1:160\n55#1:161\n62#1:162\n37#1:130,6\n68#1:144,13\n*E\n"})
public final class MAAllNotEligibleScreenComposableKt {
    public static final void MAAllNotEligibleScreenComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAModifyYourPartyScreen.AllNotEligibleScreen allNotEligibleScreen, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(allNotEligibleScreen, "data");
        n1.m mVarA = mVar.A(312556446);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(allNotEligibleScreen) : mVarA.P(allNotEligibleScreen) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(312556446, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposable (MAAllNotEligibleScreenComposable.kt:30)");
            }
            androidx.compose.ui.graphics.i0.a aVar = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.e eVar4 = eVar3;
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.foundation.h.d(eVar3, aVar.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar3 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = p2.r(aVar4, 0.0f, 0.0f, 0.0f, x3.h.h(75), 7, (Object) null);
            boolean z = (i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(allNotEligibleScreen));
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.k
                    public final Object invoke(Object obj) {
                        return MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable$lambda$0$0$0(allNotEligibleScreen, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            LazyDslKt.LazyColumn(eVarR, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 6, 510);
            float f = 20;
            float f2 = 16;
            MAPartyCTAComposableKt.MAPartyCTAComposable(p2.q(wVar.h(androidx.compose.foundation.h.d(i3.h(aVar4, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.q(aVar.k(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (x1) null, 2, (Object) null), aVar2.b()), x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), new MAPartyCTAData(allNotEligibleScreen.getCtaText(), false, null, 4, null), mVarA, MAPartyCTAData.$stable << 3, 0);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable$lambda$1(eVar2, allNotEligibleScreen, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAAllNotEligibleScreenComposable$lambda$0$0$0(final MAModifyYourPartyScreen.AllNotEligibleScreen allNotEligibleScreen, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1064785949, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.g
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable$lambda$0$0$0$0(allNotEligibleScreen, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        MAPartyLinkTicketDisplayData linkTicketCTA = allNotEligibleScreen.getLinkTicketCTA();
        final TextWithAccessibility linkTicketCTA2 = linkTicketCTA != null ? linkTicketCTA.getLinkTicketCTA() : null;
        MAPartyLinkTicketDisplayData linkTicketCTA3 = allNotEligibleScreen.getLinkTicketCTA();
        final MAImageConfig guestImageConfig = linkTicketCTA3 != null ? linkTicketCTA3.getGuestImageConfig() : null;
        MAPartyLinkTicketDisplayData linkTicketCTA4 = allNotEligibleScreen.getLinkTicketCTA();
        final Function0<Unit> onPartyTicketCTAClicked = linkTicketCTA4 != null ? linkTicketCTA4.getOnPartyTicketCTAClicked() : null;
        if (linkTicketCTA2 != null && guestImageConfig != null && onPartyTicketCTAClicked != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1324581160, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.h
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable$lambda$0$0$0$1(linkTicketCTA2, guestImageConfig, onPartyTicketCTAClicked, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(36950615, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.i
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable$lambda$0$0$0$2(allNotEligibleScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 3, (Object) null);
        final List<MANotEligibleGuestData> partyMembers = allNotEligibleScreen.getPartyMembers();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.j
            public final Object invoke(Object obj) {
                return MAAllNotEligibleScreenComposableKt.MAAllNotEligibleScreenComposable$lambda$0$0$0$3((MANotEligibleGuestData) obj);
            }
        };
        final MAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$1 mAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m322invoke(MANotEligibleGuestData mANotEligibleGuestData) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m322invoke((MANotEligibleGuestData) obj);
            }
        };
        lazyListScope.items(partyMembers.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(partyMembers.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return mAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$1.invoke(partyMembers.get(i));
            }
        }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposableKt$MAAllNotEligibleScreenComposable$lambda$0$0$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (n1.w.P()) {
                    n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                MANotEligibleGuestData mANotEligibleGuestData = (MANotEligibleGuestData) partyMembers.get(i);
                mVar.s(-102759037);
                float f = 12;
                float f2 = 16;
                MAGuestListItemKt.MANotEligibleGuestListItem(p2.q(androidx.compose.ui.e.a, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), mANotEligibleGuestData, mVar, MANotEligibleGuestData.$stable << 3, 0);
                mVar.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAAllNotEligibleScreenComposable$lambda$0$0$0$0(MAModifyYourPartyScreen.AllNotEligibleScreen allNotEligibleScreen, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1064785949, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAAllNotEligibleScreenComposable.kt:38)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable(p2.r(aVar, x3.h.h(f), x3.h.h(20), x3.h.h(f), 0.0f, 8, (Object) null), allNotEligibleScreen.getProductHeaderData(), mVar, ProductHeaderData.$stable << 3, 0);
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
    public static final Unit MAAllNotEligibleScreenComposable$lambda$0$0$0$1(TextWithAccessibility textWithAccessibility, MAImageConfig mAImageConfig, Function0 function0, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1324581160, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAAllNotEligibleScreenComposable.kt:53)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            MAPartyLinkTicketComposableKt.MAPartyLinkTicketComposable(p2.r(aVar, x3.h.h(f), x3.h.h(f), 0.0f, x3.h.h(20), 4, (Object) null), new MAPartyLinkTicketDisplayData(textWithAccessibility, mAImageConfig, function0), mVar, (MAPartyLinkTicketDisplayData.$stable << 3) | 6, 0);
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
    public static final Unit MAAllNotEligibleScreenComposable$lambda$0$0$0$2(MAModifyYourPartyScreen.AllNotEligibleScreen allNotEligibleScreen, i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(36950615, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAAllNotEligibleScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAAllNotEligibleScreenComposable.kt:65)");
            }
            MAPartyHeaderComposableKt.MAPartyHeaderComposable(null, allNotEligibleScreen.getPartyHeader(), null, null, mVar, 0, 13);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object MAAllNotEligibleScreenComposable$lambda$0$0$0$3(MANotEligibleGuestData mANotEligibleGuestData) {
        Intrinsics.checkNotNullParameter(mANotEligibleGuestData, "it");
        return mANotEligibleGuestData.getGuestId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAAllNotEligibleScreenComposable$lambda$1(androidx.compose.ui.e eVar, MAModifyYourPartyScreen.AllNotEligibleScreen allNotEligibleScreen, int i, int i2, n1.m mVar, int i3) {
        MAAllNotEligibleScreenComposable(eVar, allNotEligibleScreen, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
