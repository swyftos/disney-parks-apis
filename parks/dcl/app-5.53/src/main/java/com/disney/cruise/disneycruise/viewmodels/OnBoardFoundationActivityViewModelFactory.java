package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.BottomNavigationAnalytics;
import com.disney.cruise.disneycruise.manager.BookableDataProvider;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import com.go.disney.disneycruise.util.OneTrustHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardFoundationActivityViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u0002H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "bottomNavigationAnalytics", "Lcom/disney/cruise/disneycruise/analytics/BottomNavigationAnalytics;", "bookableDataProvider", "Lcom/disney/cruise/disneycruise/manager/BookableDataProvider;", "onBoardBookableSettings", "Lcom/go/disney/disneycruise/onboard/settings/OnBoardBookableSettings;", "atHomeToOnboardEmbarking", "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "biometricsManager", "Lcom/go/disney/disneycruise/biometrics/BiometricsManager;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "xControlRepository", "Lcom/go/disney/disneycruise/onboard/remote/xcontrol/repository/XControlRepository;", "oneTrustHelper", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/disney/cruise/disneycruise/analytics/BottomNavigationAnalytics;Lcom/disney/cruise/disneycruise/manager/BookableDataProvider;Lcom/go/disney/disneycruise/onboard/settings/OnBoardBookableSettings;Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;Lcom/go/disney/disneycruise/biometrics/BiometricsManager;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/onboard/remote/xcontrol/repository/XControlRepository;Lcom/go/disney/disneycruise/util/OneTrustHelper;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OnBoardFoundationActivityViewModelFactory implements ViewModelProvider.Factory {
    private final AtHomeToOnboardEmbarking atHomeToOnboardEmbarking;
    private final BiometricsManager biometricsManager;
    private final BookableDataProvider bookableDataProvider;
    private final BottomNavigationAnalytics bottomNavigationAnalytics;
    private final GuestData guestData;
    private final OnBoardBookableSettings onBoardBookableSettings;
    private final OneTrustHelper oneTrustHelper;
    private final RemoteConfig remoteConfig;
    private final XControlRepository xControlRepository;

    @Inject
    public OnBoardFoundationActivityViewModelFactory(GuestData guestData, BottomNavigationAnalytics bottomNavigationAnalytics, BookableDataProvider bookableDataProvider, OnBoardBookableSettings onBoardBookableSettings, AtHomeToOnboardEmbarking atHomeToOnboardEmbarking, BiometricsManager biometricsManager, RemoteConfig remoteConfig, XControlRepository xControlRepository, OneTrustHelper oneTrustHelper) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(bottomNavigationAnalytics, "bottomNavigationAnalytics");
        Intrinsics.checkNotNullParameter(bookableDataProvider, "bookableDataProvider");
        Intrinsics.checkNotNullParameter(onBoardBookableSettings, "onBoardBookableSettings");
        Intrinsics.checkNotNullParameter(atHomeToOnboardEmbarking, "atHomeToOnboardEmbarking");
        Intrinsics.checkNotNullParameter(biometricsManager, "biometricsManager");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(xControlRepository, "xControlRepository");
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        this.guestData = guestData;
        this.bottomNavigationAnalytics = bottomNavigationAnalytics;
        this.bookableDataProvider = bookableDataProvider;
        this.onBoardBookableSettings = onBoardBookableSettings;
        this.atHomeToOnboardEmbarking = atHomeToOnboardEmbarking;
        this.biometricsManager = biometricsManager;
        this.remoteConfig = remoteConfig;
        this.xControlRepository = xControlRepository;
        this.oneTrustHelper = oneTrustHelper;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(OnBoardFoundationActivityViewModel.class)) {
            return new OnBoardFoundationActivityViewModel(this.guestData, this.bottomNavigationAnalytics, this.bookableDataProvider, this.onBoardBookableSettings, this.atHomeToOnboardEmbarking, this.biometricsManager, this.remoteConfig, this.xControlRepository, this.oneTrustHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
