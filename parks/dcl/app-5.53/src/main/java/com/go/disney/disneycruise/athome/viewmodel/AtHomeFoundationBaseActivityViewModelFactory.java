package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeFoundationBaseActivityViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u0002H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeFoundationBaseActivityViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomeToOnboardDataBinder", "Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "profileEventHandler", "Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;", "lightBoxSessionManager", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "atHomeAnalyticsUtils", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;", "reinitOneTrustWithCountryUseCase", "Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeFoundationBaseActivityViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeAnalyticsUtils atHomeAnalyticsUtils;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AtHomeToOnboardDataBinder atHomeToOnboardDataBinder;
    private final AuthenticationManager authenticationManager;
    private final LightBoxSessionManager lightBoxSessionManager;
    private final ProfileEventHandler profileEventHandler;
    private final ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public AtHomeFoundationBaseActivityViewModelFactory(AuthenticationManager authenticationManager, AtHomeConfigPreference atHomeConfigPreference, AtHomeAnalytics atHomeAnalytics, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, AtHomeGuestData atHomeGuestData, ProfileEventHandler profileEventHandler, LightBoxSessionManager lightBoxSessionManager, AtHomeAnalyticsUtils atHomeAnalyticsUtils, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataBinder, "atHomeToOnboardDataBinder");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(profileEventHandler, "profileEventHandler");
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(atHomeAnalyticsUtils, "atHomeAnalyticsUtils");
        Intrinsics.checkNotNullParameter(reinitOneTrustWithCountryUseCase, "reinitOneTrustWithCountryUseCase");
        this.authenticationManager = authenticationManager;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomeToOnboardDataBinder = atHomeToOnboardDataBinder;
        this.atHomeGuestData = atHomeGuestData;
        this.profileEventHandler = profileEventHandler;
        this.lightBoxSessionManager = lightBoxSessionManager;
        this.atHomeAnalyticsUtils = atHomeAnalyticsUtils;
        this.reinitOneTrustWithCountryUseCase = reinitOneTrustWithCountryUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(AtHomeFoundationBaseActivityViewModel.class)) {
            return new AtHomeFoundationBaseActivityViewModel(this.authenticationManager, this.atHomeConfigPreference, this.atHomeAnalytics, this.atHomeToOnboardDataBinder, this.atHomeGuestData, this.profileEventHandler, Dispatchers.getIO(), this.lightBoxSessionManager, this.atHomeAnalyticsUtils, this.reinitOneTrustWithCountryUseCase);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
