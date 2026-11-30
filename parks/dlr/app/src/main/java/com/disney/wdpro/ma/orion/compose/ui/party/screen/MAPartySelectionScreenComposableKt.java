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
import com.disney.wdpro.ma.orion.compose.models.party.MACheckboxWithLabelData;
import com.disney.wdpro.ma.orion.compose.models.party.MAEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.models.party.MANotEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyCTAData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyLinkTicketDisplayData;
import com.disney.wdpro.ma.orion.compose.models.party.ProductHeaderData;
import com.disney.wdpro.ma.orion.compose.ui.party.components.MACheckboxWithLabelComposableKt;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;", "data", "", "MAPartySelectionScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartySelectionScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartySelectionScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MAPartySelectionScreenComposableKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,176:1\n70#2:177\n67#2,9:178\n77#2:228\n80#3,6:187\n87#3,3:202\n90#3,2:211\n94#3:227\n391#4,9:193\n400#4:213\n401#4,2:225\n4360#5,6:205\n113#6:214\n113#6:221\n113#6:222\n113#6:223\n113#6:224\n113#6:268\n113#6:269\n113#6:270\n113#6:271\n113#6:272\n1282#7,6:215\n168#8,13:229\n168#8,13:242\n168#8,13:255\n*S KotlinDebug\n*F\n+ 1 MAPartySelectionScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/screen/MAPartySelectionScreenComposableKt\n*L\n38#1:177\n38#1:178,9\n38#1:228\n38#1:187,6\n38#1:202,3\n38#1:211,2\n38#1:227\n38#1:193,9\n38#1:213\n38#1:225,2\n38#1:205,6\n45#1:214\n167#1:221\n168#1:222\n169#1:223\n170#1:224\n51#1:268\n52#1:269\n53#1:270\n58#1:271\n127#1:272\n46#1:215,6\n75#1:229,13\n104#1:242,13\n150#1:255,13\n*E\n"})
public final class MAPartySelectionScreenComposableKt {
    public static final void MAPartySelectionScreenComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(partySelectionScreen, "data");
        n1.m mVarA = mVar.A(-1986939173);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(partySelectionScreen) : mVarA.P(partySelectionScreen) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1986939173, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposable (MAPartySelectionScreenComposable.kt:36)");
            }
            androidx.compose.ui.e eVar4 = eVar3;
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.foundation.h.d(eVar3, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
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
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = p2.r(aVar3, 0.0f, 0.0f, 0.0f, x3.h.h(80), 7, (Object) null);
            boolean z = (i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(partySelectionScreen));
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.c0
                    public final Object invoke(Object obj) {
                        return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0(partySelectionScreen, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            LazyDslKt.LazyColumn(eVarR, lazyListStateC, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 6, 508);
            float f = 20;
            float f2 = 16;
            MAPartyCTAComposableKt.MAPartyCTAComposable(p2.q(wVar.h(i3.h(aVar3, 0.0f, 1, (Object) null), aVar.b()), x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), partySelectionScreen.getCtaData(), mVarA, MAPartyCTAData.$stable << 3, 0);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.d0
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$1(eVar2, partySelectionScreen, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartySelectionScreenComposable$lambda$0$0$0(final MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(930685728, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.u
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$0(partySelectionScreen, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        if (!partySelectionScreen.getSelectedPartyMembers().isEmpty()) {
            ComposableSingletons$MAPartySelectionScreenComposableKt composableSingletons$MAPartySelectionScreenComposableKt = ComposableSingletons$MAPartySelectionScreenComposableKt.INSTANCE;
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$MAPartySelectionScreenComposableKt.m321getLambda$974914459$orion_compose_ui_release(), 3, (Object) null);
            LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(717465049, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.v
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$1(partySelectionScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
            final List<MAEligibleGuestData> selectedPartyMembers = partySelectionScreen.getSelectedPartyMembers();
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.w
                public final Object invoke(Object obj) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$2((MAEligibleGuestData) obj);
                }
            };
            final MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$1 mAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m323invoke(MAEligibleGuestData mAEligibleGuestData) {
                    return null;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m323invoke((MAEligibleGuestData) obj);
                }
            };
            lazyListScope.items(selectedPartyMembers.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Object invoke(int i) {
                    return function1.invoke(selectedPartyMembers.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Object invoke(int i) {
                    return mAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$1.invoke(selectedPartyMembers.get(i));
                }
            }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$4
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                    int i3;
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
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
                    MAEligibleGuestData mAEligibleGuestData = (MAEligibleGuestData) selectedPartyMembers.get(i);
                    mVar.s(1961139205);
                    float f = 16;
                    MAGuestListItemKt.MAEligibleGuestListItem(i0.h.a(hVar, androidx.compose.foundation.h.d(p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), (a0.h0) null, (a0.h0) null, (a0.h0) null, 7, (Object) null), mAEligibleGuestData, mVar, MAEligibleGuestData.$stable << 3, 0);
                    mVar.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                }
            }));
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$MAPartySelectionScreenComposableKt.m319getLambda$1621000946$orion_compose_ui_release(), 3, (Object) null);
        }
        if (!partySelectionScreen.getNotSelectedPartyMembers().isEmpty()) {
            ComposableSingletons$MAPartySelectionScreenComposableKt composableSingletons$MAPartySelectionScreenComposableKt2 = ComposableSingletons$MAPartySelectionScreenComposableKt.INSTANCE;
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$MAPartySelectionScreenComposableKt2.m318getLambda$1269805298$orion_compose_ui_release(), 3, (Object) null);
            LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1609264002, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.x
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$4(partySelectionScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
            final List<MAEligibleGuestData> notSelectedPartyMembers = partySelectionScreen.getNotSelectedPartyMembers();
            final Function1 function2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.y
                public final Object invoke(Object obj) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$5((MAEligibleGuestData) obj);
                }
            };
            final MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$5 mAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$5
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m324invoke(MAEligibleGuestData mAEligibleGuestData) {
                    return null;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m324invoke((MAEligibleGuestData) obj);
                }
            };
            lazyListScope.items(notSelectedPartyMembers.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$6
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Object invoke(int i) {
                    return function2.invoke(notSelectedPartyMembers.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$7
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Object invoke(int i) {
                    return mAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$5.invoke(notSelectedPartyMembers.get(i));
                }
            }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$8
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                    int i3;
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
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
                    MAEligibleGuestData mAEligibleGuestData = (MAEligibleGuestData) notSelectedPartyMembers.get(i);
                    mVar.s(-127611780);
                    float f = 16;
                    MAGuestListItemKt.MAEligibleGuestListItem(i0.h.a(hVar, androidx.compose.foundation.h.d(p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), (a0.h0) null, (a0.h0) null, (a0.h0) null, 7, (Object) null), mAEligibleGuestData, mVar, MAEligibleGuestData.$stable << 3, 0);
                    mVar.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                }
            }));
            if (partySelectionScreen.getLinkTicketCTA() == null) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$MAPartySelectionScreenComposableKt2.getLambda$1301178579$orion_compose_ui_release(), 3, (Object) null);
            }
        }
        MAPartyLinkTicketDisplayData linkTicketCTA = partySelectionScreen.getLinkTicketCTA();
        final TextWithAccessibility linkTicketCTA2 = linkTicketCTA != null ? linkTicketCTA.getLinkTicketCTA() : null;
        MAPartyLinkTicketDisplayData linkTicketCTA3 = partySelectionScreen.getLinkTicketCTA();
        final MAImageConfig guestImageConfig = linkTicketCTA3 != null ? linkTicketCTA3.getGuestImageConfig() : null;
        MAPartyLinkTicketDisplayData linkTicketCTA4 = partySelectionScreen.getLinkTicketCTA();
        final Function0<Unit> onPartyTicketCTAClicked = linkTicketCTA4 != null ? linkTicketCTA4.getOnPartyTicketCTAClicked() : null;
        if (linkTicketCTA2 != null && guestImageConfig != null && onPartyTicketCTAClicked != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1511502611, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.z
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$7(linkTicketCTA2, guestImageConfig, onPartyTicketCTAClicked, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        if (!partySelectionScreen.getNotEligiblePartyMembers().isEmpty()) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$MAPartySelectionScreenComposableKt.INSTANCE.m320getLambda$1753199924$orion_compose_ui_release(), 3, (Object) null);
            LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1125869376, true, new Function4() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.a0
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$8(partySelectionScreen, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
            final List<MANotEligibleGuestData> notEligiblePartyMembers = partySelectionScreen.getNotEligiblePartyMembers();
            final Function1 function3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.b0
                public final Object invoke(Object obj) {
                    return MAPartySelectionScreenComposableKt.MAPartySelectionScreenComposable$lambda$0$0$0$9((MANotEligibleGuestData) obj);
                }
            };
            final MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$9 mAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$9 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$9
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m325invoke(MANotEligibleGuestData mANotEligibleGuestData) {
                    return null;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m325invoke((MANotEligibleGuestData) obj);
                }
            };
            lazyListScope.items(notEligiblePartyMembers.size(), new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$10
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Object invoke(int i) {
                    return function3.invoke(notEligiblePartyMembers.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$11
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }

                public final Object invoke(int i) {
                    return mAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$9.invoke(notEligiblePartyMembers.get(i));
                }
            }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposableKt$MAPartySelectionScreenComposable$lambda$0$0$0$$inlined$items$default$12
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) {
                    int i3;
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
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
                    MANotEligibleGuestData mANotEligibleGuestData = (MANotEligibleGuestData) notEligiblePartyMembers.get(i);
                    mVar.s(1373811891);
                    float f = 16;
                    MAGuestListItemKt.MANotEligibleGuestListItem(androidx.compose.foundation.h.d(p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), mANotEligibleGuestData, mVar, (MANotEligibleGuestData.$stable << 3) | 6, 0);
                    mVar.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartySelectionScreenComposable$lambda$0$0$0$0(MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(930685728, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAPartySelectionScreenComposable.kt:48)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            MAPartyProductHeaderComposableKt.MAPartyProductHeaderComposable(p2.r(aVar, x3.h.h(f), x3.h.h(20), x3.h.h(f), 0.0f, 8, (Object) null), partySelectionScreen.getProductHeaderData(), mVar, ProductHeaderData.$stable << 3, 0);
            MAPartyDividerKt.MAPartyDivider(p2.r(aVar, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), mVar, 6, 0);
            MACheckboxWithLabelComposableKt.MACheckboxWithLabelComposable(null, partySelectionScreen.getSelectAllData(), mVar, MACheckboxWithLabelData.$stable << 3, 1);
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
    public static final Unit MAPartySelectionScreenComposable$lambda$0$0$0$1(MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(717465049, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAPartySelectionScreenComposable.kt:67)");
            }
            MAPartyHeaderComposableKt.MAPartyHeaderComposable(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), partySelectionScreen.getSelectedHeader(), null, null, mVar, 6, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object MAPartySelectionScreenComposable$lambda$0$0$0$2(MAEligibleGuestData mAEligibleGuestData) {
        Intrinsics.checkNotNullParameter(mAEligibleGuestData, "it");
        return "selected_" + mAEligibleGuestData.getGuestId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAPartySelectionScreenComposable$lambda$0$0$0$4(MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1609264002, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAPartySelectionScreenComposable.kt:95)");
            }
            MAPartyHeaderComposableKt.MAPartyHeaderComposable(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), partySelectionScreen.getNotSelectedHeader(), null, partySelectionScreen.getNotSelectedHeaderAnimationSpec(), mVar, 6, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object MAPartySelectionScreenComposable$lambda$0$0$0$5(MAEligibleGuestData mAEligibleGuestData) {
        Intrinsics.checkNotNullParameter(mAEligibleGuestData, "it");
        return "notSelected_" + mAEligibleGuestData.getGuestId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartySelectionScreenComposable$lambda$0$0$0$7(TextWithAccessibility textWithAccessibility, MAImageConfig mAImageConfig, Function0 function0, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1511502611, i, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAPartySelectionScreenComposable.kt:125)");
            }
            float f = 16;
            MAPartyLinkTicketComposableKt.MAPartyLinkTicketComposable(p2.r(androidx.compose.ui.e.a, x3.h.h(f), x3.h.h(f), 0.0f, x3.h.h(20), 4, (Object) null), new MAPartyLinkTicketDisplayData(textWithAccessibility, mAImageConfig, function0), mVar, MAPartyLinkTicketDisplayData.$stable << 3, 0);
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
    public static final Unit MAPartySelectionScreenComposable$lambda$0$0$0$8(MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1125869376, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.party.screen.MAPartySelectionScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MAPartySelectionScreenComposable.kt:142)");
            }
            MAPartyHeaderComposableKt.MAPartyHeaderComposable(androidx.compose.foundation.h.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), partySelectionScreen.getNotEligibleHeader(), null, null, mVar, 6, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object MAPartySelectionScreenComposable$lambda$0$0$0$9(MANotEligibleGuestData mANotEligibleGuestData) {
        Intrinsics.checkNotNullParameter(mANotEligibleGuestData, "it");
        return "notEligible_" + mANotEligibleGuestData.getGuestId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartySelectionScreenComposable$lambda$1(androidx.compose.ui.e eVar, MAModifyYourPartyScreen.PartySelectionScreen partySelectionScreen, int i, int i2, n1.m mVar, int i3) {
        MAPartySelectionScreenComposable(eVar, partySelectionScreen, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
