package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.LandingPageAnalytics;
import com.disney.cruise.disneycruise.fcm.JobFcmInterface;
import com.disney.cruise.disneycruise.viewmodels.viewstate.LandingPageViewState;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.settings.GtmConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: LandingPageViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0013J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0015J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b \u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020+0.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/fcm/JobFcmInterface;", "Lcom/disney/cruise/disneycruise/analytics/LandingPageAnalytics;", "analytics", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "adobeIdentityHelper", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/LandingPageAnalytics;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;)V", "", "fromError", "", "navigateToAtHomeExperienceIfAuthenticated", "(Z)V", "loadAtHome", "()V", "onAuthenticationSuccess", "creatingAccount", "onAuthenticationError", "onAuthenticationCancel", "isGJEEnabled", "()Z", "trackLandingPageState", "()Lkotlin/Unit;", "trackOnBoardCardClickAction", "trackAtHomeCardClickAction", "trackAppInfoClickAction", "Lcom/disney/cruise/disneycruise/analytics/LandingPageAnalytics;", "getAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/LandingPageAnalytics;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;", "_voyageState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/Flow;", "voyageState", "Lkotlinx/coroutines/flow/Flow;", "getVoyageState", "()Lkotlinx/coroutines/flow/Flow;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LandingPageViewModel extends ViewModel implements JobFcmInterface {
    private final MutableStateFlow<LandingPageViewState> _voyageState;
    private final AdobeIdentityHelper adobeIdentityHelper;
    private final LandingPageAnalytics analytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AuthenticationManager authenticationManager;
    private final GtmConfig gtmConfig;
    private final Flow<LandingPageViewState> voyageState;

    @Inject
    public LandingPageViewModel(LandingPageAnalytics landingPageAnalytics, AuthenticationManager authenticationManager, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper) {
        Intrinsics.checkNotNullParameter(landingPageAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(adobeIdentityHelper, "adobeIdentityHelper");
        this.analytics = landingPageAnalytics;
        this.authenticationManager = authenticationManager;
        this.gtmConfig = gtmConfig;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.adobeIdentityHelper = adobeIdentityHelper;
        MutableStateFlow<LandingPageViewState> MutableStateFlow = StateFlowKt.MutableStateFlow(LandingPageViewState.CancelState.INSTANCE);
        this._voyageState = MutableStateFlow;
        this.voyageState = MutableStateFlow;
    }

    public final Flow<LandingPageViewState> getVoyageState() {
        return this.voyageState;
    }

    static /* synthetic */ void navigateToAtHomeExperienceIfAuthenticated$default(LandingPageViewModel landingPageViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        landingPageViewModel.navigateToAtHomeExperienceIfAuthenticated(z);
    }

    private final void navigateToAtHomeExperienceIfAuthenticated(boolean fromError) {
        if (!this.authenticationManager.isUserAuthenticated()) {
            if (fromError) {
                this._voyageState.setValue(LandingPageViewState.ErrorState.INSTANCE);
            }
        } else {
            AdobeIdentityHelper adobeIdentityHelper = this.adobeIdentityHelper;
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid == null) {
                userSwid = "";
            }
            adobeIdentityHelper.resetIdentities(userSwid, AuthType.SWID);
            this._voyageState.setValue(LandingPageViewState.AtHomeSuccessState.INSTANCE);
        }
    }

    public final void loadAtHome() {
        this._voyageState.setValue(LandingPageViewState.LoadingState.INSTANCE);
    }

    public final void onAuthenticationSuccess() {
        navigateToAtHomeExperienceIfAuthenticated$default(this, false, 1, null);
    }

    public final void onAuthenticationError(boolean creatingAccount) {
        if (creatingAccount) {
            navigateToAtHomeExperienceIfAuthenticated(true);
        } else {
            this._voyageState.setValue(LandingPageViewState.ErrorState.INSTANCE);
        }
    }

    public final void onAuthenticationCancel() {
        this._voyageState.setValue(LandingPageViewState.CancelState.INSTANCE);
    }

    public final boolean isGJEEnabled() {
        return this.atHomeConfigPreference.isGuestJourneyFeatureEnabled() || this.gtmConfig.isGJEEnabled();
    }

    public final Unit trackLandingPageState() {
        return this.analytics.trackLandingPageState();
    }

    public final Unit trackOnBoardCardClickAction() {
        return this.analytics.trackOnBoardCardClickAction();
    }

    public final Unit trackAtHomeCardClickAction() {
        return this.analytics.trackAtHomeCardClickAction();
    }

    public final Unit trackAppInfoClickAction() {
        return this.analytics.trackAppInfoClickAction();
    }
}
