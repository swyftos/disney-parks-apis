package com.disney.cruise.disneycruise.onboard.authentication.di;

import android.app.Application;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.manager.MyPlansDataProvider;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.biometrics.CryptographyManager;
import com.go.disney.disneycruise.biometrics.CryptographyManagerImpl;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.onboard.settings.OnBoardBookableSettings;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Module
public class DclOnBoardAuthenticationModule {
    private OnBoardBookableSettings onBoardBookableSettings;

    public DclOnBoardAuthenticationModule(OnBoardBookableSettings onBoardBookableSettings) {
        this.onBoardBookableSettings = onBoardBookableSettings;
    }

    public static /* synthetic */ boolean $r8$lambda$lh1CCPe9DZOTIMsOsU0KrH2SMQ4(Navigator navigator, NavigationEntry navigationEntry) {
        return false;
    }

    @Provides
    Navigator.NavigationListener provideNavigationListener() {
        return new Navigator.NavigationListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationModule$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.aligator.Navigator.NavigationListener
            public final boolean onNavigate(Navigator navigator, NavigationEntry navigationEntry) {
                return DclOnBoardAuthenticationModule.$r8$lambda$lh1CCPe9DZOTIMsOsU0KrH2SMQ4(navigator, navigationEntry);
            }
        };
    }

    @Provides
    MyPlansDataProvider provideMyPlansDataProvider(DashboardRepository dashboardRepository) {
        return new MyPlansDataProvider(dashboardRepository.isOnboardBookableToggleEnabled());
    }

    @Provides
    OnBoardBookableSettings provideOnBoardBookableSettings() {
        return this.onBoardBookableSettings;
    }

    @Provides
    WorkManager provideWorkManager(Application application) {
        return WorkManager.getInstance(application);
    }

    @Provides
    CryptographyManager provideCryptographyManager() {
        return new CryptographyManagerImpl();
    }

    @Provides
    BiometricsManager provideBiometricManager(CryptographyManager cryptographyManager) {
        return new BiometricsManager(cryptographyManager);
    }
}
