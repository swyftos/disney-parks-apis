package com.disney.wdpro.dine.mvvm.reservation.navigator;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceDineReservation;
import com.disney.wdpro.dine.mvvm.assistance.CallForAssistanceStackActivity;
import com.disney.wdpro.dine.mvvm.assistance.KCallForAssistanceFragment;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesFragment;
import com.disney.wdpro.dine.mvvm.guestpolicies.GuestPoliciesModel;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyActivity;
import com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment;
import com.disney.wdpro.dine.mvvm.restaurant.ViewMenuModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.support.activities.l;
import com.disney.wdpro.support.anim.d;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 >2\u00020\u0001:\u0001>B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J5\u00107\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u00104\u001a\u0004\u0018\u00010$2\b\u00105\u001a\u0004\u0018\u00010$2\b\u00106\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u00020$H\u0016¢\u0006\u0004\b:\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=¨\u0006?"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigatorImpl;", "Lcom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigator;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "navigatorProvider", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "", "toModifyFlow", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;)V", "toModifyHybridFlow", "", "assistanceType", "Lcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;", "callForAssistanceDineReservation", "", "asStack", "toCallForAssistance", "(ILcom/disney/wdpro/dine/mvvm/assistance/CallForAssistanceDineReservation;Z)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;", "viewMenuModel", "toViewMenu", "(Lcom/disney/wdpro/dine/mvvm/restaurant/ViewMenuModel;)V", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "toUpdatePartyFlow", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "Lro/x;", "finderItem", "toFindOnMap", "(Lro/x;)V", "", "url", "toCakeLearnMore", "(Ljava/lang/String;)V", CBDineDetailConstants.NUMBER, "toCakeCallToOrder", "exitFlow", "()V", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "guestPoliciesModel", "toGuestPolicies", "(Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "toReservationCheckIn", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "title", CBDineDetailConstants.SUBTITLE, "headerTitle", "toLocationPermissionPrompt", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "toCompletionDeepLink", "Landroid/content/Context;", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailActivityNavigatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailActivityNavigatorImpl.kt\ncom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigatorImpl\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,168:1\n29#2:169\n*S KotlinDebug\n*F\n+ 1 ReservationDetailActivityNavigatorImpl.kt\ncom/disney/wdpro/dine/mvvm/reservation/navigator/ReservationDetailActivityNavigatorImpl\n*L\n123#1:169\n*E\n"})
public final class ReservationDetailActivityNavigatorImpl implements ReservationDetailActivityNavigator {
    public static final int UPDATE_PARTY_ACTIVITY_REQUEST_CODE = 500;

    @NotNull
    private final Context context;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @Inject
    public ReservationDetailActivityNavigatorImpl(@NotNull Context context, @NotNull NavigatorProvider navigatorProvider, @NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        this.context = context;
        this.navigatorProvider = navigatorProvider;
        this.dineConfiguration = dineConfiguration;
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void exitFlow() {
        this.navigatorProvider.finishNavigatorActivity();
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toCakeCallToOrder(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, CBDineDetailConstants.NUMBER);
        ContextUtils.callPhoneNumber(this.context, number);
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toCakeLearnMore(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).m());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toCallForAssistance(int assistanceType, @NotNull CallForAssistanceDineReservation callForAssistanceDineReservation, boolean asStack) {
        FragmentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(callForAssistanceDineReservation, "callForAssistanceDineReservation");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            if (asStack) {
                navigator.o(new IntentNavigationEntry.b(CallForAssistanceStackActivity.INSTANCE.createIntent(this.context, assistanceType, callForAssistanceDineReservation)).withAnimations(new d()).m());
                return;
            }
            FragmentNavigationEntry.b bVarV = navigator.v(KCallForAssistanceFragment.INSTANCE.newInstance(assistanceType, callForAssistanceDineReservation));
            if (bVarV == null || (bVarWithAnimations = bVarV.withAnimations(new e())) == null) {
                return;
            }
            bVarWithAnimations.navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toCompletionDeepLink(@NotNull String completionDeepLink) {
        Intrinsics.checkNotNullParameter(completionDeepLink, DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK);
        IntentNavigationEntry.b bVarO = new IntentNavigationEntry.b(o0.d(completionDeepLink)).q().o();
        int i = R.anim.do_nothing;
        IntentNavigationEntry intentNavigationEntryM = bVarO.withAnimations(new NavigationEntry.b(i, i)).m();
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(intentNavigationEntryM);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toFindOnMap(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.v(v0.newInstance(finderItem, false)).withAnimations(new e()).navigate();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toGuestPolicies(@NotNull GuestPoliciesModel guestPoliciesModel) {
        Intrinsics.checkNotNullParameter(guestPoliciesModel, "guestPoliciesModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(GuestPoliciesFragment.INSTANCE.createNavigationEntry(guestPoliciesModel));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toLocationPermissionPrompt(@NotNull DiningItem diningItem, @Nullable String title, @Nullable String subtitle, @Nullable String headerTitle) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(DinePreCheckInActivity.Companion.newLocationCheckNavigationEntry(this.context, diningItem, title, subtitle, headerTitle, CheckInFlowEntryPoint.MOBILE_APP));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toModifyFlow(@NotNull ModifySession modifySession) {
        Intrinsics.checkNotNullParameter(modifySession, "modifySession");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            Triple triple = navigator.h() instanceof l ? new Triple(new e(), ModifyReservationFlowActivity.AnimationType.FROM_RIGHT, Boolean.FALSE) : new Triple(new d(), ModifyReservationFlowActivity.AnimationType.FROM_BOTTOM, Boolean.TRUE);
            navigator.o(new IntentNavigationEntry.b(ModifyReservationFlowActivity.INSTANCE.createIntent(this.context, modifySession, ((Boolean) triple.component3()).booleanValue(), (ModifyReservationFlowActivity.AnimationType) triple.component2())).v(100).withAnimations((NavigationEntry.b) triple.component1()).m());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toModifyHybridFlow(@NotNull ModifySession modifySession) {
        Intrinsics.checkNotNullParameter(modifySession, "modifySession");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new IntentNavigationEntry.b(DineHybridActivity.Companion.createIntent$default(DineHybridActivity.Companion, this.context, (String) null, (String) null, (String) null, (String) null, modifySession.getDiningReservationDetails().getReservationNumber(), 30, (Object) null)).v(100).m());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toReservationCheckIn(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(CheckInActivity.Companion.newNavigationEntry(this.context, checkInSession));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toUpdatePartyFlow(@NotNull DiningItem diningItem) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(new IntentNavigationEntry.b(UpdatePartyActivity.INSTANCE.createIntent(this.context, diningItem)).withAnimations(new d()).v(500).s(ReservationDetailFragment.TAG).m());
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.reservation.navigator.ReservationDetailActivityNavigator
    public void toViewMenu(@NotNull ViewMenuModel viewMenuModel) {
        Intrinsics.checkNotNullParameter(viewMenuModel, "viewMenuModel");
        c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(ContextUtils.getDeeplinkToMenuList(this.context, viewMenuModel.getFacilityId()));
        }
    }
}
