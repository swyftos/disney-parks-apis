package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmUserModel;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.SubmitParticipantsModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.services.checkin.model.GuestBuilderExtensionsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ProfileExtensionsKt;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.support.dialog.p;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002ru\u0018\u0000 x2\u00020\u0001:\u0001xBQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0 H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\u00020\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010\u0018J\u000f\u0010)\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010\u0018J\u0013\u0010,\u001a\u00020\u0016*\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020+0.¢\u0006\u0004\b/\u00100J\u0017\u00105\u001a\u00020\u00162\u0006\u00102\u001a\u000201H\u0010¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00162\u0006\u00102\u001a\u000201H\u0010¢\u0006\u0004\b6\u00104J\u000f\u00108\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u0010\u0018J\r\u00109\u001a\u000201¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00162\u0006\u0010;\u001a\u00020\u001a¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00162\u0006\u0010B\u001a\u00020>¢\u0006\u0004\bC\u0010AJ\u0015\u0010E\u001a\u00020\u00162\u0006\u0010D\u001a\u00020>¢\u0006\u0004\bE\u0010AJ\u0015\u0010G\u001a\u00020\u00162\u0006\u0010F\u001a\u00020>¢\u0006\u0004\bG\u0010AJ\u0017\u0010I\u001a\u00020\u00162\b\b\u0002\u0010H\u001a\u00020\u001a¢\u0006\u0004\bI\u0010=J\r\u0010J\u001a\u00020\u0016¢\u0006\u0004\bJ\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010PR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010QR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R \u0010]\u001a\b\u0012\u0004\u0012\u00020\u001a0\\8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R&\u0010b\u001a\b\u0012\u0004\u0012\u00020a0\\8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bb\u0010^\u0012\u0004\bd\u0010\u0018\u001a\u0004\bc\u0010`R \u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010;\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010jR\u0016\u0010F\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010kR\u0016\u0010l\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010kR\u0016\u0010m\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010kR\u0016\u0010n\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010kR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020+0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010v\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010w¨\u0006y"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "confirmSessionProvider", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "diningBookingManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixNavigator;Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixResourceWrapper;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "", "updateUIAndProfileInfo", "()V", "updateNextActionEnabledLiveData", "", "validateNextForm", "()Z", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "buildPrimaryGuest", "()Lcom/disney/wdpro/service/model/itinerary/Guest;", "", "buildParticipants", "()Ljava/util/List;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "diningItemsOrder", "onSubmitParticipants", "(Lcom/disney/wdpro/commons/t;)V", "trackActionPartyMix", "showErrorBannerProfileError", "showErrorBannerSubmitParticipantsError", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "sendAsLiveData", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "Landroidx/lifecycle/m0;", "getScreenActionsLiveData", "()Landroidx/lifecycle/m0;", "Landroid/os/Bundle;", "bundle", "onSaveInstance$dine_ui_release", "(Landroid/os/Bundle;)V", "onSaveInstance", "onRestore$dine_ui_release", "onRestore", "onResume", "saveState", "()Landroid/os/Bundle;", "isFromSeatingArea", "startFlow", "(Z)V", "", "newAdultPartySize", "onAdultPartySizeChanged", "(I)V", "newChildrenPartySize", "onChildrenPartySizeChanged", "newInfantsPartySize", "onInfantsPartySizeChanged", "adultPartySize", "setAdultPartySize", "isRetry", "onNextClicked", "trackStatePartyMix", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixResourceWrapper;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;", "currentUser", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "partyMixStateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "getPartyMixStateLiveData$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Landroidx/lifecycle/r0;", "nextActionEnabledLiveData", "Landroidx/lifecycle/r0;", "getNextActionEnabledLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "Ljava/lang/Void;", "submitParticipantsRequestLiveData", "getSubmitParticipantsRequestLiveData$dine_ui_release", "getSubmitParticipantsRequestLiveData$dine_ui_release$annotations", "submitParticipantsLiveData", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "Z", "I", "childrenPartySize", "infantsPartySize", "partyMixTotalCount", "Lcom/disney/wdpro/commons/livedata/b;", "screenActionsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "com/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel$profileErrorBannerListener$1", "profileErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel$profileErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel$participantsErrorBannerListener$1", "participantsErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixViewModel$participantsErrorBannerListener$1;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PartyMixViewModel extends BaseViewModel {

    @NotNull
    public static final String ADULT_PARTY_SIZE_KEY = "ADULT_PARTY_SIZE_KEY";

    @NotNull
    public static final String CHILDREN_PARTY_SIZE_KEY = "CHILDREN_PARTY_SIZE_KEY";

    @NotNull
    public static final String INFANTS_PARTY_SIZE_KEY = "INFANTS_PARTY_SIZE_KEY";
    private int adultPartySize;

    @NotNull
    private final AuthenticationManager authenticationManager;
    private int childrenPartySize;

    @NotNull
    private final ConfirmSessionProvider confirmSessionProvider;

    @NotNull
    private final BookingConfirmUserModel currentUser;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;
    private DineConfirmModel dineConfirmModel;

    @NotNull
    private final DineBookingManager diningBookingManager;
    private int infantsPartySize;
    private boolean isFromSeatingArea;

    @NotNull
    private final PartyMixNavigator navigator;

    @NotNull
    private final r0<Boolean> nextActionEnabledLiveData;

    @NotNull
    private final PartyMixViewModel$participantsErrorBannerListener$1 participantsErrorBannerListener;

    @NotNull
    private final SingleLiveEventMediator<PartyMixState> partyMixStateLiveData;
    private int partyMixTotalCount;

    @NotNull
    private final PartyMixViewModel$profileErrorBannerListener$1 profileErrorBannerListener;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final PartyMixResourceWrapper resourceWrapper;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ScreenAction> screenActionsLiveData;

    @NotNull
    private final m0<t<DiningItemsOrder>> submitParticipantsLiveData;

    @NotNull
    private final r0<Void> submitParticipantsRequestLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixViewModel$profileErrorBannerListener$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixViewModel$participantsErrorBannerListener$1] */
    @Inject
    public PartyMixViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull PartyMixNavigator partyMixNavigator, @NotNull ConfirmSessionProvider confirmSessionProvider, @NotNull DineBookingManager dineBookingManager, @NotNull ProfileManager profileManager, @NotNull AuthenticationManager authenticationManager, @NotNull PartyMixResourceWrapper partyMixResourceWrapper, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull RemoteConfiguration remoteConfiguration) {
        super(stickyEventBus, null, 2, null);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(partyMixNavigator, "navigator");
        Intrinsics.checkNotNullParameter(confirmSessionProvider, "confirmSessionProvider");
        Intrinsics.checkNotNullParameter(dineBookingManager, "diningBookingManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(partyMixResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        this.navigator = partyMixNavigator;
        this.confirmSessionProvider = confirmSessionProvider;
        this.diningBookingManager = dineBookingManager;
        this.profileManager = profileManager;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = partyMixResourceWrapper;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.currentUser = new BookingConfirmUserModel(null, null, null, null, null, null, null, null, 0, DineAdapterConstants.CHECK_IN_ERROR_TYPE, null);
        SingleLiveEventMediator<PartyMixState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.partyMixStateLiveData = singleLiveEventMediator;
        this.nextActionEnabledLiveData = new r0<>();
        r0<Void> r0Var = new r0<>();
        this.submitParticipantsRequestLiveData = r0Var;
        m0<t<DiningItemsOrder>> m0VarC = k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.i
            public final Object invoke(Object obj) {
                return PartyMixViewModel.submitParticipantsLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.submitParticipantsLiveData = m0VarC;
        this.screenActionsLiveData = new com.disney.wdpro.commons.livedata.b<>();
        singleLiveEventMediator.addSource(m0VarC, new PartyMixViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.j
            public final Object invoke(Object obj) {
                return PartyMixViewModel._init_$lambda$0(this.a, (t) obj);
            }
        }));
        this.profileErrorBannerListener = new p.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixViewModel$profileErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                this.this$0.updateUIAndProfileInfo();
            }
        };
        this.participantsErrorBannerListener = new p.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixViewModel$participantsErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                this.this$0.onNextClicked(true);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(PartyMixViewModel partyMixViewModel, t tVar) {
        Intrinsics.checkNotNull(tVar);
        partyMixViewModel.onSubmitParticipants(tVar);
        return Unit.INSTANCE;
    }

    private final List<Guest> buildParticipants() {
        List listCreateFakeGuests = DineUtils.createFakeGuests(this.adultPartySize - 1, "ADULT");
        List listCreateFakeGuests2 = DineUtils.createFakeGuests(this.childrenPartySize, "CHILD");
        List listCreateFakeGuests3 = DineUtils.createFakeGuests(this.infantsPartySize, "INFANT");
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(listCreateFakeGuests);
        arrayList.addAll(listCreateFakeGuests);
        Intrinsics.checkNotNull(listCreateFakeGuests2);
        arrayList.addAll(listCreateFakeGuests2);
        Intrinsics.checkNotNull(listCreateFakeGuests3);
        arrayList.addAll(listCreateFakeGuests3);
        return arrayList;
    }

    private final Guest buildPrimaryGuest() {
        Guest.Builder builderXid = new Guest.Builder().firstName(this.currentUser.getFirstName()).lastName(this.currentUser.getLastName()).swid(this.currentUser.getSwid()).xid(this.currentUser.getXid());
        Intrinsics.checkNotNullExpressionValue(builderXid, "xid(...)");
        Guest guestBuild = GuestBuilderExtensionsKt.setRoleOwner(GuestBuilderExtensionsKt.setPhone(GuestBuilderExtensionsKt.setEmail(builderXid, this.currentUser.getEmail()), this.currentUser.getPhone())).avatarId(this.currentUser.getAvatarId()).age(this.currentUser.getAge()).build();
        Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
        return guestBuild;
    }

    public static /* synthetic */ void getSubmitParticipantsRequestLiveData$dine_ui_release$annotations() {
    }

    public static /* synthetic */ void onNextClicked$default(PartyMixViewModel partyMixViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        partyMixViewModel.onNextClicked(z);
    }

    private final void onSubmitParticipants(t<DiningItemsOrder> diningItemsOrder) {
        if (!diningItemsOrder.isSuccess()) {
            this.partyMixStateLiveData.setValue(PartyMixState.SubmitParticipantsFail.INSTANCE);
            showErrorBannerSubmitParticipantsError();
            return;
        }
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        dineConfirmModel.setDiningItemsOrder((DiningItemsOrder) diningItemsOrder.getPayload());
        PartyMixNavigator partyMixNavigator = this.navigator;
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel3;
        }
        partyMixNavigator.toConfirm(dineConfirmModel2, this.isFromSeatingArea);
    }

    private final void sendAsLiveData(ScreenAction screenAction) {
        this.screenActionsLiveData.setValue(screenAction);
    }

    private final void showErrorBannerProfileError() {
        sendAsLiveData(new ScreenAction.ErrorBannerShow(this.resourceWrapper.getBannerServiceErrorTitle(), this.resourceWrapper.getBannerServiceErrorMessage(), true, this.profileErrorBannerListener, false, 16, null));
    }

    private final void showErrorBannerSubmitParticipantsError() {
        sendAsLiveData(new ScreenAction.ErrorBannerShow(this.resourceWrapper.getBannerServiceErrorTitle(), this.resourceWrapper.getBannerServiceErrorMessage(), true, this.participantsErrorBannerListener, false, 16, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 submitParticipantsLiveData$lambda$0(PartyMixViewModel partyMixViewModel, Void r5) {
        DineBookingManager dineBookingManager = partyMixViewModel.diningBookingManager;
        DineConfirmModel dineConfirmModel = partyMixViewModel.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        return new com.disney.wdpro.commons.livedata.a(dineBookingManager.submitParticipants(new SubmitParticipantsModel(diningOrder, partyMixViewModel.buildPrimaryGuest(), partyMixViewModel.buildParticipants())));
    }

    private final void trackActionPartyMix() {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        int i = this.partyMixTotalCount;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        String name = dineConfirmModel.getFinderItem().getName();
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel3;
        }
        dineAnalyticsHelper.trackActionPartyMix(i, name, dineConfirmModel2.getFinderItem().getId(), Integer.valueOf(this.adultPartySize), Integer.valueOf(this.childrenPartySize), Integer.valueOf(this.infantsPartySize));
    }

    private final void updateNextActionEnabledLiveData() {
        this.nextActionEnabledLiveData.setValue(Boolean.valueOf(validateNextForm()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUIAndProfileInfo() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            this.partyMixStateLiveData.setValue(PartyMixState.ProfileLoadError.INSTANCE);
            showErrorBannerProfileError();
            return;
        }
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        if (profile != null) {
            ProfileExtensionsKt.updateProfileInfo(this.currentUser, profile, this.authenticationManager.getUserSwid());
            this.partyMixStateLiveData.setValue(PartyMixState.ProfileLoaded.INSTANCE);
        } else {
            this.partyMixStateLiveData.setValue(PartyMixState.ProfileLoadError.INSTANCE);
            showErrorBannerProfileError();
        }
    }

    private final boolean validateNextForm() {
        int i = this.adultPartySize + this.childrenPartySize + this.infantsPartySize;
        this.partyMixTotalCount = i;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        return i == dineConfirmModel.getPartySize();
    }

    @NotNull
    public final r0<Boolean> getNextActionEnabledLiveData$dine_ui_release() {
        return this.nextActionEnabledLiveData;
    }

    @NotNull
    public final SingleLiveEventMediator<PartyMixState> getPartyMixStateLiveData$dine_ui_release() {
        return this.partyMixStateLiveData;
    }

    @NotNull
    public final m0<ScreenAction> getScreenActionsLiveData() {
        return this.screenActionsLiveData;
    }

    @NotNull
    public final r0<Void> getSubmitParticipantsRequestLiveData$dine_ui_release() {
        return this.submitParticipantsRequestLiveData;
    }

    public final void onAdultPartySizeChanged(int newAdultPartySize) {
        this.adultPartySize = newAdultPartySize;
        updateNextActionEnabledLiveData();
    }

    public final void onChildrenPartySizeChanged(int newChildrenPartySize) {
        this.childrenPartySize = newChildrenPartySize;
        updateNextActionEnabledLiveData();
    }

    public final void onInfantsPartySizeChanged(int newInfantsPartySize) {
        this.infantsPartySize = newInfantsPartySize;
        updateNextActionEnabledLiveData();
    }

    public final void onNextClicked(boolean isRetry) {
        trackActionPartyMix();
        this.partyMixStateLiveData.setValue(isRetry ? PartyMixState.RetrySubmitParticipantsLoading.INSTANCE : PartyMixState.SubmitParticipantsLoading.INSTANCE);
        this.submitParticipantsRequestLiveData.setValue((Object) null);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onRestore$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onRestore$dine_ui_release(bundle);
        this.adultPartySize = bundle.getInt(ADULT_PARTY_SIZE_KEY, 0);
        this.childrenPartySize = bundle.getInt(CHILDREN_PARTY_SIZE_KEY, 0);
        this.infantsPartySize = bundle.getInt(INFANTS_PARTY_SIZE_KEY, 0);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onResume() {
        super.onResume();
        if (this.partyMixStateLiveData.getValue() == null) {
            this.partyMixStateLiveData.setValue(PartyMixState.InitialLoading.INSTANCE);
            updateUIAndProfileInfo();
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onSaveInstance$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onSaveInstance$dine_ui_release(bundle);
        bundle.putInt(ADULT_PARTY_SIZE_KEY, this.adultPartySize);
        bundle.putInt(CHILDREN_PARTY_SIZE_KEY, this.childrenPartySize);
        bundle.putInt(INFANTS_PARTY_SIZE_KEY, this.infantsPartySize);
    }

    @NotNull
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        bundle.putInt(ADULT_PARTY_SIZE_KEY, this.adultPartySize);
        bundle.putInt(CHILDREN_PARTY_SIZE_KEY, this.childrenPartySize);
        bundle.putInt(INFANTS_PARTY_SIZE_KEY, this.infantsPartySize);
        return bundle;
    }

    public final void setAdultPartySize(int adultPartySize) {
        this.adultPartySize = adultPartySize;
    }

    public final void startFlow(boolean isFromSeatingArea) {
        this.isFromSeatingArea = isFromSeatingArea;
        this.dineConfirmModel = this.confirmSessionProvider.getConfirmSession().getDineConfirmModel();
        updateNextActionEnabledLiveData();
    }

    public final void trackStatePartyMix() {
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel != null) {
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            DineConfirmModel dineConfirmModel2 = null;
            if (dineConfirmModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                dineConfirmModel = null;
            }
            String name = dineConfirmModel.getFinderItem().getName();
            DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
            if (dineConfirmModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            } else {
                dineConfirmModel2 = dineConfirmModel3;
            }
            dineAnalyticsHelper.trackStatePartyMix(name, dineConfirmModel2.getFinderItem().getId());
        }
    }
}
