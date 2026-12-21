package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger;
import com.go.disney.disneycruise.athome.ext.OptionalExtensionsKt;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.SingleLiveEvent;
import com.google.common.base.Optional;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeFoundationBaseActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010+\u001a\u00020,J\u0016\u0010+\u001a\u00020,2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020,0.J\u0006\u0010/\u001a\u00020\u0019J\u0006\u00100\u001a\u00020,J\u0006\u00101\u001a\u00020,J\u0006\u00102\u001a\u00020,J\u0006\u00103\u001a\u00020,J\u0006\u00104\u001a\u00020,J\u0006\u00105\u001a\u00020,J\u0012\u00106\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u000108H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190!¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190!¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeFoundationBaseActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomeToOnboardDataBinder", "Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "profileEventHandler", "Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "lightBoxSessionManager", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "atHomeAnalyticsUtils", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;", "reinitOneTrustWithCountryUseCase", "Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;)V", "isViewOnTop", "", "cancelLoginTask", "avoidHighTrustCheck", "getAvoidHighTrustCheck", "()Z", "setAvoidHighTrustCheck", "(Z)V", "_showLoader", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "showLoader", "getShowLoader", "()Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "_showSignIn", "showSignIn", "getShowSignIn", "_updatedProfileData", "updatedProfileData", "getUpdatedProfileData", "performHighTrustCheck", "", "after", "Lkotlin/Function0;", AnalyticsConstants.LOW_TRUST_NAME, "onResume", "onPause", "cancelLoginCheckTask", "fetchProfile", "reinitOneTrustOnReauth", "resetLoader", "onProfileFetched", "profile", "Lcom/disney/wdpro/service/model/Profile;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeFoundationBaseActivityViewModel extends ViewModel {
    public static final int $stable = 8;
    private final SingleLiveEvent<Boolean> _showLoader;
    private final SingleLiveEvent<Boolean> _showSignIn;
    private final SingleLiveEvent<Boolean> _updatedProfileData;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeAnalyticsUtils atHomeAnalyticsUtils;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AtHomeToOnboardDataBinder atHomeToOnboardDataBinder;
    private final AuthenticationManager authenticationManager;
    private boolean avoidHighTrustCheck;
    private boolean cancelLoginTask;
    private final CoroutineDispatcher defaultDispatcher;
    private boolean isViewOnTop;
    private final LightBoxSessionManager lightBoxSessionManager;
    private final ProfileEventHandler profileEventHandler;
    private final ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase;
    private final SingleLiveEvent<Boolean> showLoader;
    private final SingleLiveEvent<Boolean> showSignIn;
    private final SingleLiveEvent<Boolean> updatedProfileData;

    public /* synthetic */ AtHomeFoundationBaseActivityViewModel(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, AtHomeGuestData atHomeGuestData, ProfileEventHandler profileEventHandler, CoroutineDispatcher coroutineDispatcher, LightBoxSessionManager lightBoxSessionManager, AtHomeAnalyticsUtils atHomeAnalyticsUtils, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authenticationManager, atHomeConfigPreference, atHomeAnalytics, atHomeToOnboardDataBinder, atHomeGuestData, profileEventHandler, (i & 64) != 0 ? Dispatchers.getIO() : coroutineDispatcher, lightBoxSessionManager, atHomeAnalyticsUtils, reinitOneTrustWithCountryUseCase);
    }

    public AtHomeFoundationBaseActivityViewModel(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, AtHomeGuestData atHomeGuestData, ProfileEventHandler profileEventHandler, CoroutineDispatcher coroutineDispatcher, LightBoxSessionManager lightBoxSessionManager, AtHomeAnalyticsUtils atHomeAnalyticsUtils, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataBinder, "atHomeToOnboardDataBinder");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(profileEventHandler, "profileEventHandler");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(atHomeAnalyticsUtils, "atHomeAnalyticsUtils");
        Intrinsics.checkNotNullParameter(reinitOneTrustWithCountryUseCase, "reinitOneTrustWithCountryUseCase");
        this.authenticationManager = authenticationManager;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomeToOnboardDataBinder = atHomeToOnboardDataBinder;
        this.atHomeGuestData = atHomeGuestData;
        this.profileEventHandler = profileEventHandler;
        this.defaultDispatcher = coroutineDispatcher;
        this.lightBoxSessionManager = lightBoxSessionManager;
        this.atHomeAnalyticsUtils = atHomeAnalyticsUtils;
        this.reinitOneTrustWithCountryUseCase = reinitOneTrustWithCountryUseCase;
        SingleLiveEvent<Boolean> singleLiveEvent = new SingleLiveEvent<>();
        this._showLoader = singleLiveEvent;
        this.showLoader = singleLiveEvent;
        SingleLiveEvent<Boolean> singleLiveEvent2 = new SingleLiveEvent<>();
        this._showSignIn = singleLiveEvent2;
        this.showSignIn = singleLiveEvent2;
        SingleLiveEvent<Boolean> singleLiveEvent3 = new SingleLiveEvent<>();
        this._updatedProfileData = singleLiveEvent3;
        this.updatedProfileData = singleLiveEvent3;
    }

    public final boolean getAvoidHighTrustCheck() {
        return this.avoidHighTrustCheck;
    }

    public final void setAvoidHighTrustCheck(boolean z) {
        this.avoidHighTrustCheck = z;
    }

    public final SingleLiveEvent<Boolean> getShowLoader() {
        return this.showLoader;
    }

    public final SingleLiveEvent<Boolean> getShowSignIn() {
        return this.showSignIn;
    }

    public final SingleLiveEvent<Boolean> getUpdatedProfileData() {
        return this.updatedProfileData;
    }

    public final void performHighTrustCheck() {
        performHighTrustCheck(new Function0() { // from class: com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void performHighTrustCheck$default(AtHomeFoundationBaseActivityViewModel atHomeFoundationBaseActivityViewModel, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        atHomeFoundationBaseActivityViewModel.performHighTrustCheck(function0);
    }

    public final void performHighTrustCheck(Function0<Unit> after) {
        Intrinsics.checkNotNullParameter(after, "after");
        this.cancelLoginTask = false;
        if (!this.authenticationManager.isUserAuthenticated() || this.avoidHighTrustCheck) {
            return;
        }
        this.avoidHighTrustCheck = true;
        this.atHomeConfigPreference.setLowTrustModeState(false);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass3(after, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$performHighTrustCheck$3, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeFoundationBaseActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$performHighTrustCheck$3", f = "AtHomeFoundationBaseActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $after;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$after = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeFoundationBaseActivityViewModel.this.new AnonymousClass3(this.$after, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    try {
                        boolean zIsLowTrust = AtHomeFoundationBaseActivityViewModel.this.lightBoxSessionManager.isLowTrust();
                        if (AtHomeFoundationBaseActivityViewModel.this.isViewOnTop && zIsLowTrust && !AtHomeFoundationBaseActivityViewModel.this.cancelLoginTask) {
                            AtHomeFoundationBaseActivityViewModel.this._showLoader.postValue(Boxing.boxBoolean(true));
                            AtHomeFoundationBaseActivityViewModel.this._showSignIn.postValue(Boxing.boxBoolean(true));
                        }
                    } catch (Exception e) {
                        AtHomeFoundationBaseActivityViewModel.this.atHomeAnalytics.recordHandledException(e);
                        e.printStackTrace();
                    }
                    AtHomeFoundationBaseActivityViewModel.this.setAvoidHighTrustCheck(false);
                    this.$after.invoke();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    AtHomeFoundationBaseActivityViewModel.this.setAvoidHighTrustCheck(false);
                    throw th;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean isLowTrust() {
        return this.lightBoxSessionManager.isLowTrust();
    }

    public final void onResume() {
        this.isViewOnTop = true;
    }

    public final void onPause() {
        this.isViewOnTop = false;
    }

    public final void cancelLoginCheckTask() {
        this.cancelLoginTask = true;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$fetchProfile$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeFoundationBaseActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$fetchProfile$1", f = "AtHomeFoundationBaseActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeFoundationBaseActivityViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String userSwid = AtHomeFoundationBaseActivityViewModel.this.authenticationManager.getUserSwid();
                if (userSwid != null) {
                    AtHomeFoundationBaseActivityViewModel atHomeFoundationBaseActivityViewModel = AtHomeFoundationBaseActivityViewModel.this;
                    atHomeFoundationBaseActivityViewModel.onProfileFetched(atHomeFoundationBaseActivityViewModel.profileEventHandler.getProfile(userSwid));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void fetchProfile() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$reinitOneTrustOnReauth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeFoundationBaseActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$reinitOneTrustOnReauth$1", f = "AtHomeFoundationBaseActivityViewModel.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    static final class C05131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05131(Continuation<? super C05131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeFoundationBaseActivityViewModel.this.new C05131(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$reinitOneTrustOnReauth$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel$reinitOneTrustOnReauth$1] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v8 */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String userSwid = AtHomeFoundationBaseActivityViewModel.this.authenticationManager.getUserSwid();
                    if (userSwid == null) {
                        userSwid = "";
                    }
                    ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase = AtHomeFoundationBaseActivityViewModel.this.reinitOneTrustWithCountryUseCase;
                    EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.REAUTH;
                    this.label = 1;
                    Object objExecute = reinitOneTrustWithCountryUseCase.execute(userSwid, ewcsFetchTrigger, this);
                    this = objExecute;
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception e) {
                AtHomeFoundationBaseActivityViewModel.this.atHomeAnalytics.recordHandledException(e);
                DLog.e("reinitOneTrustOnReauth: exception during reinit: " + e.getMessage(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    public final void reinitOneTrustOnReauth() {
        if (this.atHomeConfigPreference.isSellOrShareMyPersonalInformationEnabled()) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05131(null), 2, (Object) null);
        }
    }

    public final void resetLoader() {
        SingleLiveEvent<Boolean> singleLiveEvent = this._showLoader;
        Boolean bool = Boolean.FALSE;
        singleLiveEvent.postValue(bool);
        this._showSignIn.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onProfileFetched(Profile profile) {
        Optional lastName;
        Optional firstName;
        if (profile != null) {
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null) {
                AtHomeToOnboardDataBinder atHomeToOnboardDataBinder = this.atHomeToOnboardDataBinder;
                String dateOfBirth = profile.getDateOfBirth();
                if (dateOfBirth == null) {
                    dateOfBirth = "";
                }
                atHomeToOnboardDataBinder.saveProfileData(userSwid, dateOfBirth);
            }
            AtHomeGuestData atHomeGuestData = this.atHomeGuestData;
            PersonName name = profile.getName();
            String str = null;
            String str2 = (name == null || (firstName = name.getFirstName()) == null) ? null : (String) OptionalExtensionsKt.getIfIsPresent(firstName);
            PersonName name2 = profile.getName();
            if (name2 != null && (lastName = name2.getLastName()) != null) {
                str = (String) OptionalExtensionsKt.getIfIsPresent(lastName);
            }
            atHomeGuestData.saveUserData(new UserData(str2, str, profile.getEmail(), profile.getAvatar(), Boolean.valueOf(profile.isAdult())));
        }
        this._updatedProfileData.postValue(Boolean.valueOf(profile != null));
    }
}
