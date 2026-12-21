package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.ext.OptionalExtensionsKt;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeStackBaseActivityViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u0015J\u0006\u0010,\u001a\u00020*J\u0006\u0010-\u001a\u00020*J\u0006\u0010.\u001a\u00020*J\u0006\u0010/\u001a\u00020*J\u0006\u00100\u001a\u00020*J\u0012\u00101\u001a\u00020*2\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0006\u00104\u001a\u00020*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 ¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "profileEventHandler", "Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "lightBoxSessionManager", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "atHomeAnalyticsUtils", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;)V", "isViewOnTop", "", "cancelLoginTask", "avoidHighTrustCheck", "getAvoidHighTrustCheck", "()Z", "setAvoidHighTrustCheck", "(Z)V", "_showLoader", "Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "showLoader", "getShowLoader", "()Lcom/go/disney/disneycruise/util/SingleLiveEvent;", "_showSignIn", "showSignIn", "getShowSignIn", "_isInHighTrust", "isInHighTrust", "_updatedProfileData", "updatedProfileData", "getUpdatedProfileData", "performHighTrustCheck", "", AnalyticsConstants.LOW_TRUST_NAME, "onResume", "onPause", "cancelLoginCheckTask", "resetLoader", "fetchProfile", "onProfileFetched", "profile", "Lcom/disney/wdpro/service/model/Profile;", "clearGuestData", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeStackBaseActivityViewModel extends ViewModel {
    public static final int $stable = 8;
    private final SingleLiveEvent<Boolean> _isInHighTrust;
    private final SingleLiveEvent<Boolean> _showLoader;
    private final SingleLiveEvent<Boolean> _showSignIn;
    private final SingleLiveEvent<Boolean> _updatedProfileData;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeAnalyticsUtils atHomeAnalyticsUtils;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AuthenticationManager authenticationManager;
    private boolean avoidHighTrustCheck;
    private boolean cancelLoginTask;
    private final CoroutineDispatcher defaultDispatcher;
    private final SingleLiveEvent<Boolean> isInHighTrust;
    private boolean isViewOnTop;
    private final LightBoxSessionManager lightBoxSessionManager;
    private final ProfileEventHandler profileEventHandler;
    private final SingleLiveEvent<Boolean> showLoader;
    private final SingleLiveEvent<Boolean> showSignIn;
    private final SingleLiveEvent<Boolean> updatedProfileData;

    public /* synthetic */ AtHomeStackBaseActivityViewModel(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, AtHomeGuestData atHomeGuestData, ProfileEventHandler profileEventHandler, CoroutineDispatcher coroutineDispatcher, LightBoxSessionManager lightBoxSessionManager, AtHomeAnalyticsUtils atHomeAnalyticsUtils, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authenticationManager, atHomeConfigPreference, atHomeAnalytics, atHomeGuestData, profileEventHandler, (i & 32) != 0 ? Dispatchers.getIO() : coroutineDispatcher, lightBoxSessionManager, atHomeAnalyticsUtils);
    }

    public AtHomeStackBaseActivityViewModel(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, AtHomeGuestData atHomeGuestData, ProfileEventHandler profileEventHandler, CoroutineDispatcher coroutineDispatcher, LightBoxSessionManager lightBoxSessionManager, AtHomeAnalyticsUtils atHomeAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(profileEventHandler, "profileEventHandler");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(atHomeAnalyticsUtils, "atHomeAnalyticsUtils");
        this.authenticationManager = authenticationManager;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomeGuestData = atHomeGuestData;
        this.profileEventHandler = profileEventHandler;
        this.defaultDispatcher = coroutineDispatcher;
        this.lightBoxSessionManager = lightBoxSessionManager;
        this.atHomeAnalyticsUtils = atHomeAnalyticsUtils;
        SingleLiveEvent<Boolean> singleLiveEvent = new SingleLiveEvent<>();
        this._showLoader = singleLiveEvent;
        this.showLoader = singleLiveEvent;
        SingleLiveEvent<Boolean> singleLiveEvent2 = new SingleLiveEvent<>();
        this._showSignIn = singleLiveEvent2;
        this.showSignIn = singleLiveEvent2;
        SingleLiveEvent<Boolean> singleLiveEvent3 = new SingleLiveEvent<>();
        this._isInHighTrust = singleLiveEvent3;
        this.isInHighTrust = singleLiveEvent3;
        SingleLiveEvent<Boolean> singleLiveEvent4 = new SingleLiveEvent<>();
        this._updatedProfileData = singleLiveEvent4;
        this.updatedProfileData = singleLiveEvent4;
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

    public final SingleLiveEvent<Boolean> isInHighTrust() {
        return this.isInHighTrust;
    }

    public final SingleLiveEvent<Boolean> getUpdatedProfileData() {
        return this.updatedProfileData;
    }

    public final void performHighTrustCheck() {
        this.cancelLoginTask = false;
        if (!this.authenticationManager.isUserAuthenticated() || this.avoidHighTrustCheck) {
            return;
        }
        this.avoidHighTrustCheck = true;
        this.atHomeConfigPreference.setLowTrustModeState(false);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new C05171(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModel$performHighTrustCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeStackBaseActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModel$performHighTrustCheck$1", f = "AtHomeStackBaseActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05171(Continuation<? super C05171> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeStackBaseActivityViewModel.this.new C05171(continuation);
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
                        String authToken = AtHomeStackBaseActivityViewModel.this.authenticationManager.getAuthToken("com.disney.android.guest", AtHomeStackBaseActivityViewModel.this.authenticationManager.getUserSwid(), false);
                        if (authToken != null && !StringsKt.isBlank(authToken)) {
                            boolean zIsLowTrust = AtHomeStackBaseActivityViewModel.this.lightBoxSessionManager.isLowTrust();
                            if (AtHomeStackBaseActivityViewModel.this.isViewOnTop && !AtHomeStackBaseActivityViewModel.this.cancelLoginTask) {
                                if (zIsLowTrust) {
                                    AtHomeStackBaseActivityViewModel.this._isInHighTrust.postValue(Boxing.boxBoolean(false));
                                    AtHomeStackBaseActivityViewModel.this._showLoader.postValue(Boxing.boxBoolean(true));
                                    AtHomeStackBaseActivityViewModel.this._showSignIn.postValue(Boxing.boxBoolean(true));
                                } else {
                                    AtHomeStackBaseActivityViewModel.this._isInHighTrust.postValue(Boxing.boxBoolean(true));
                                }
                            }
                        }
                    } catch (Exception e) {
                        AtHomeStackBaseActivityViewModel.this.atHomeAnalytics.recordHandledException(e);
                        e.printStackTrace();
                    }
                    return Unit.INSTANCE;
                } finally {
                    AtHomeStackBaseActivityViewModel.this.setAvoidHighTrustCheck(false);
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

    public final void resetLoader() {
        SingleLiveEvent<Boolean> singleLiveEvent = this._showLoader;
        Boolean bool = Boolean.FALSE;
        singleLiveEvent.postValue(bool);
        this._showSignIn.postValue(bool);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModel$fetchProfile$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeStackBaseActivityViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModel$fetchProfile$1", f = "AtHomeStackBaseActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeStackBaseActivityViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AtHomeStackBaseActivityViewModel atHomeStackBaseActivityViewModel = AtHomeStackBaseActivityViewModel.this;
            ProfileEventHandler profileEventHandler = atHomeStackBaseActivityViewModel.profileEventHandler;
            String userSwid = AtHomeStackBaseActivityViewModel.this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                userSwid = "";
            }
            atHomeStackBaseActivityViewModel.onProfileFetched(profileEventHandler.getProfile(userSwid));
            return Unit.INSTANCE;
        }
    }

    public final void fetchProfile() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onProfileFetched(Profile profile) {
        Optional lastName;
        Optional firstName;
        if (profile != null) {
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

    public final void clearGuestData() {
        this.atHomeGuestData.clearUserData();
    }
}
