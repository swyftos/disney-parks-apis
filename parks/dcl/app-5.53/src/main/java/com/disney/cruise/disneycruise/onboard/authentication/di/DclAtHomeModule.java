package com.disney.cruise.disneycruise.onboard.authentication.di;

import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.go.disney.disneycruise.athome.analytics.AtHomeShipSelectionAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclAtHomeModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0003H\u0007J\b\u0010\u0013\u001a\u00020\u0005H\u0007J\b\u0010\u0014\u001a\u00020\u0007H\u0007J\b\u0010\u0015\u001a\u00020\tH\u0007J\b\u0010\u0016\u001a\u00020\u000bH\u0007J\b\u0010\u0017\u001a\u00020\rH\u0007J\b\u0010\u0018\u001a\u00020\u000fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/di/DclAtHomeModule;", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeToOnboardDataSource", "Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "atHomeToOnboardPrefs", "Landroid/content/SharedPreferences;", "shipSelectionAnalytics", "Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;Landroid/content/SharedPreferences;Lcom/go/disney/disneycruise/athome/analytics/AtHomeShipSelectionAnalytics;)V", "provideAtHomeAnalytics", "provideAuthenticationManager", "provideProfileConfiguration", "provideAtHomeConfigPreferente", "provideAtHomeToOnboardDataSource", "provideAtHomeToOnboardPrefs", "provideShipSelectionAnalytics", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class DclAtHomeModule {
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeToOnboardDataSource atHomeToOnboardDataSource;
    private final SharedPreferences atHomeToOnboardPrefs;
    private final AuthenticationManager authenticationManager;
    private final ProfileConfiguration profileConfiguration;
    private final AtHomeShipSelectionAnalytics shipSelectionAnalytics;

    public DclAtHomeModule(AtHomeAnalytics atHomeAnalytics, AuthenticationManager authenticationManager, ProfileConfiguration profileConfiguration, AtHomeConfigPreference atHomeConfigPreference, AtHomeToOnboardDataSource atHomeToOnboardDataSource, SharedPreferences sharedPreferences, AtHomeShipSelectionAnalytics atHomeShipSelectionAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataSource, "atHomeToOnboardDataSource");
        Intrinsics.checkNotNullParameter(sharedPreferences, "atHomeToOnboardPrefs");
        Intrinsics.checkNotNullParameter(atHomeShipSelectionAnalytics, "shipSelectionAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
        this.authenticationManager = authenticationManager;
        this.profileConfiguration = profileConfiguration;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeToOnboardDataSource = atHomeToOnboardDataSource;
        this.atHomeToOnboardPrefs = sharedPreferences;
        this.shipSelectionAnalytics = atHomeShipSelectionAnalytics;
    }

    @Provides
    /* JADX INFO: renamed from: provideAtHomeAnalytics, reason: from getter */
    public final AtHomeAnalytics getAtHomeAnalytics() {
        return this.atHomeAnalytics;
    }

    @Provides
    /* JADX INFO: renamed from: provideAuthenticationManager, reason: from getter */
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Provides
    /* JADX INFO: renamed from: provideProfileConfiguration, reason: from getter */
    public final ProfileConfiguration getProfileConfiguration() {
        return this.profileConfiguration;
    }

    @Provides
    /* JADX INFO: renamed from: provideAtHomeConfigPreferente, reason: from getter */
    public final AtHomeConfigPreference getAtHomeConfigPreference() {
        return this.atHomeConfigPreference;
    }

    @Provides
    /* JADX INFO: renamed from: provideAtHomeToOnboardDataSource, reason: from getter */
    public final AtHomeToOnboardDataSource getAtHomeToOnboardDataSource() {
        return this.atHomeToOnboardDataSource;
    }

    @Provides
    @Named("CarryOverPrefs")
    /* JADX INFO: renamed from: provideAtHomeToOnboardPrefs, reason: from getter */
    public final SharedPreferences getAtHomeToOnboardPrefs() {
        return this.atHomeToOnboardPrefs;
    }

    @Provides
    /* JADX INFO: renamed from: provideShipSelectionAnalytics, reason: from getter */
    public final AtHomeShipSelectionAnalytics getShipSelectionAnalytics() {
        return this.shipSelectionAnalytics;
    }
}
