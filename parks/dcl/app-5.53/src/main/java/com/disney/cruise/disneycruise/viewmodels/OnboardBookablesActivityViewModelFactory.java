package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.OBBookableWebViewAnalytics;
import com.disney.cruise.disneycruise.cache.AppOfflineCachePreferences;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnboardBookablesActivityViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesActivityViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "appOfflineCachePreferences", "Lcom/disney/cruise/disneycruise/cache/AppOfflineCachePreferences;", "oBBookableWebViewAnalytics", "Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;", "unauthorizedHelper", "Lcom/go/disney/disneycruise/network/UnauthorizedHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/disney/cruise/disneycruise/cache/AppOfflineCachePreferences;Lcom/disney/cruise/disneycruise/analytics/OBBookableWebViewAnalytics;Lcom/go/disney/disneycruise/network/UnauthorizedHelper;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OnboardBookablesActivityViewModelFactory implements ViewModelProvider.Factory {
    private final AppMetricsHelper appMetricsHelper;
    private final AppOfflineCachePreferences appOfflineCachePreferences;
    private final OBBookableWebViewAnalytics oBBookableWebViewAnalytics;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final UnauthorizedHelper unauthorizedHelper;

    @Inject
    public OnboardBookablesActivityViewModelFactory(AppMetricsHelper appMetricsHelper, ShipConnectivityLiveData shipConnectivityLiveData, AppOfflineCachePreferences appOfflineCachePreferences, OBBookableWebViewAnalytics oBBookableWebViewAnalytics, UnauthorizedHelper unauthorizedHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(appOfflineCachePreferences, "appOfflineCachePreferences");
        Intrinsics.checkNotNullParameter(oBBookableWebViewAnalytics, "oBBookableWebViewAnalytics");
        Intrinsics.checkNotNullParameter(unauthorizedHelper, "unauthorizedHelper");
        this.appMetricsHelper = appMetricsHelper;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.appOfflineCachePreferences = appOfflineCachePreferences;
        this.oBBookableWebViewAnalytics = oBBookableWebViewAnalytics;
        this.unauthorizedHelper = unauthorizedHelper;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(OnboardBookablesActivityViewModel.class)) {
            return new OnboardBookablesActivityViewModel(this.appMetricsHelper, this.shipConnectivityLiveData, this.appOfflineCachePreferences, this.oBBookableWebViewAnalytics, this.unauthorizedHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
