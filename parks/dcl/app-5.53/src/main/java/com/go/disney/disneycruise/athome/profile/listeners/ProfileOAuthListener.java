package com.go.disney.disneycruise.athome.profile.listeners;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.authentication.OAuthListener;
import com.disney.wdpro.profile_ui.authentication.TrustLevel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.DashboardActivityModel;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.um.UMManager;
import com.go.disney.disneycruise.athome.um.UMNotificationSyncHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.google.common.base.Strings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;

/* JADX INFO: compiled from: ProfileOAuthListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\u001dH\u0016J\u0012\u0010\"\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/listeners/ProfileOAuthListener;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "umManager", "Lcom/go/disney/disneycruise/athome/um/UMManager;", "umNotificationSyncHelper", "Lcom/go/disney/disneycruise/athome/um/UMNotificationSyncHelper;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "atHomeToOnboardDataSource", "Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "reinitOneTrustWithCountryUseCase", "Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;", "ewcsIntegrationCoordinator", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;", "oneTrustHelper", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/go/disney/disneycruise/athome/um/UMManager;Lcom/go/disney/disneycruise/athome/um/UMNotificationSyncHelper;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/util/ApiHeaderProvider;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;Lcom/go/disney/disneycruise/util/OneTrustHelper;Lkotlinx/coroutines/CoroutineScope;)V", "onLogin", "", "onLogout", "onLogoutFromCurrentApp", "onNewUserData", "showSignIn", "reinitOneTrustWithConsent", AnalyticsConstants.KEY_SWID, "", "clearAtHomeData", "reinitializeOneTrust", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ProfileOAuthListener implements OAuthListener {
    public static final int $stable = 8;
    private final ApiHeaderProvider apiHeaderProvider;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeToOnboardDataSource atHomeToOnboardDataSource;
    private final AuthenticationManager authenticationManager;
    private final CoroutineScope coroutineScope;
    private final EwcsIntegrationCoordinator ewcsIntegrationCoordinator;
    private final OneTrustHelper oneTrustHelper;
    private final ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase;
    private final ReservationsRepository reservationsRepository;
    private final UMManager umManager;
    private final UMNotificationSyncHelper umNotificationSyncHelper;

    public void onNewUserData() {
    }

    public /* bridge */ /* synthetic */ void onStartup(boolean z, TrustLevel trustLevel) {
        super.onStartup(z, trustLevel);
    }

    public ProfileOAuthListener(UMManager uMManager, UMNotificationSyncHelper uMNotificationSyncHelper, AuthenticationManager authenticationManager, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, AtHomeToOnboardDataSource atHomeToOnboardDataSource, AtHomeConfigPreference atHomeConfigPreference, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, EwcsIntegrationCoordinator ewcsIntegrationCoordinator, OneTrustHelper oneTrustHelper, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(uMManager, "umManager");
        Intrinsics.checkNotNullParameter(uMNotificationSyncHelper, "umNotificationSyncHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "apiHeaderProvider");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataSource, "atHomeToOnboardDataSource");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(reinitOneTrustWithCountryUseCase, "reinitOneTrustWithCountryUseCase");
        Intrinsics.checkNotNullParameter(ewcsIntegrationCoordinator, "ewcsIntegrationCoordinator");
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.umManager = uMManager;
        this.umNotificationSyncHelper = uMNotificationSyncHelper;
        this.authenticationManager = authenticationManager;
        this.apiHeaderProvider = apiHeaderProvider;
        this.atHomeAnalytics = atHomeAnalytics;
        this.reservationsRepository = reservationsRepository;
        this.atHomeToOnboardDataSource = atHomeToOnboardDataSource;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.reinitOneTrustWithCountryUseCase = reinitOneTrustWithCountryUseCase;
        this.ewcsIntegrationCoordinator = ewcsIntegrationCoordinator;
        this.oneTrustHelper = oneTrustHelper;
        this.coroutineScope = coroutineScope;
    }

    public /* synthetic */ ProfileOAuthListener(UMManager uMManager, UMNotificationSyncHelper uMNotificationSyncHelper, AuthenticationManager authenticationManager, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, AtHomeToOnboardDataSource atHomeToOnboardDataSource, AtHomeConfigPreference atHomeConfigPreference, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, EwcsIntegrationCoordinator ewcsIntegrationCoordinator, OneTrustHelper oneTrustHelper, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uMManager, uMNotificationSyncHelper, authenticationManager, apiHeaderProvider, atHomeAnalytics, reservationsRepository, atHomeToOnboardDataSource, atHomeConfigPreference, reinitOneTrustWithCountryUseCase, ewcsIntegrationCoordinator, oneTrustHelper, (i & 2048) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()) : coroutineScope);
    }

    public void onLogin() {
        DLog.d("onLogin reached!", new Object[0]);
        String userSwid = this.authenticationManager.getUserSwid();
        if (Strings.isNullOrEmpty(userSwid)) {
            return;
        }
        this.umManager.subscribeToSwidRecipientLists();
        this.umNotificationSyncHelper.syncNotificationWithUMSubscriptionList(userSwid == null ? "" : userSwid);
        reinitOneTrustWithConsent(userSwid);
    }

    public void onLogout() {
        DLog.d("onLogout reached!", new Object[0]);
        clearAtHomeData();
    }

    public void onLogoutFromCurrentApp() {
        DLog.d("onLogoutFromCurrentApp reached!", new Object[0]);
        clearAtHomeData();
    }

    public void showSignIn() {
        DLog.d("showSignIn reached!", new Object[0]);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener$reinitOneTrustWithConsent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileOAuthListener.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener$reinitOneTrustWithConsent$1", f = "ProfileOAuthListener.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class C05021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05021(String str, Continuation<? super C05021> continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileOAuthListener.this.new C05021(this.$swid, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            C05021 c05021;
            Exception exc;
            String countryCode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase = ProfileOAuthListener.this.reinitOneTrustWithCountryUseCase;
                    String str = this.$swid;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    this.label = 1;
                    c05021 = this;
                    try {
                        if (ReinitOneTrustWithCountryUseCase.execute$default(reinitOneTrustWithCountryUseCase, str2, null, c05021, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        DLog.e("Failed to reinitialise OneTrust: " + exc.getMessage(), new Object[0]);
                        ProfileOAuthListener.this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
                        countryCode = ProfileOAuthListener.this.atHomeConfigPreference.getCountryCode();
                        if (countryCode != null) {
                            OneTrustHelper.startSdkWithCountryCode$default(ProfileOAuthListener.this.oneTrustHelper, countryCode, null, false, 6, null);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    c05021 = this;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    exc = e3;
                    c05021 = this;
                    DLog.e("Failed to reinitialise OneTrust: " + exc.getMessage(), new Object[0]);
                    ProfileOAuthListener.this.atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
                    countryCode = ProfileOAuthListener.this.atHomeConfigPreference.getCountryCode();
                    if (countryCode != null && countryCode.length() != 0) {
                        OneTrustHelper.startSdkWithCountryCode$default(ProfileOAuthListener.this.oneTrustHelper, countryCode, null, false, 6, null);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void reinitOneTrustWithConsent(String swid) {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C05021(swid, null), 3, (Object) null);
    }

    private final void clearAtHomeData() {
        this.umManager.unsubscribeSwid();
        this.apiHeaderProvider.deleteConversationID();
        Constants.lastVisibleValue = 2.0f;
        this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.LOG_OUT_CONTEXT).trackAction(AnalyticsConstants.LOG_OUT);
        this.atHomeAnalytics.clearSWID();
        this.atHomeAnalytics.setDefaultValueToReservationIds();
        this.atHomeAnalytics.setPageVariant(null);
        DashboardActivityModel.setCastawayID(null);
        DashboardActivityModel.setCastawayLevel(null);
        UserReservations.getInstance().clearData();
        reinitializeOneTrust();
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        this.atHomeToOnboardDataSource.clearAtHomeToOnboardLoginData();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener$clearAtHomeData$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileOAuthListener.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener$clearAtHomeData$1", f = "ProfileOAuthListener.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileOAuthListener.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReservationsRepository reservationsRepository = ProfileOAuthListener.this.reservationsRepository;
                this.label = 1;
                if (reservationsRepository.clearReservationsData(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener$reinitializeOneTrust$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileOAuthListener.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.profile.listeners.ProfileOAuthListener$reinitializeOneTrust$1", f = "ProfileOAuthListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05031(Continuation<? super C05031> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileOAuthListener.this.new C05031(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ProfileOAuthListener.this.ewcsIntegrationCoordinator.clearAllOnLogout();
                ProfileOAuthListener.this.oneTrustHelper.clearData();
                OneTrustHelper.startSdkWithCountryCode$default(ProfileOAuthListener.this.oneTrustHelper, null, null, false, 7, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void reinitializeOneTrust() {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C05031(null), 3, (Object) null);
    }
}
