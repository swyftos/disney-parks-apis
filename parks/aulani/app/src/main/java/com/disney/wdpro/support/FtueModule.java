package com.disney.wdpro.support;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProviders;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import com.disney.wdpro.support.ftue.FtueActivityViewModel;
import com.disney.wdpro.support.ftue.FtueDeepLinkNavigationProvider;
import com.disney.wdpro.support.ftue.full_stack.multi.MultiViewModel;
import com.disney.wdpro.support.ftue.full_stack.single.SingleViewModel;
import com.disney.wdpro.support.ftue.half_stack.HalfStackViewModel;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfViewModel;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleViewModel;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FtueModule.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0017J\"\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0017J:\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0015J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J \u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0015J \u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0015J\b\u0010\u001d\u001a\u00020\u0011H\u0017J \u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0015J \u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0015J \u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/FtueModule;", "", "()V", "provideActivityResultLauncherRegistration", "Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "locationSettingsHelper", "Lcom/disney/wdpro/support/permissions/LocationSettingsHelper;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/BluetoothSettingsHelper;", "notificationsSettingsHelper", "Lcom/disney/wdpro/support/permissions/NotificationsSettingsHelper;", "provideActivityResultLauncherRegistrationWithBackground", "provideFtueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "context", "Landroid/content/Context;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "provideFtueActivityViewModel", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "provideFtueDeepLinks", "Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;", "provideHalfStackViewModel", "ftueActionHelper", "provideMultiViewModel", "providePermissionsUtil", "provideSingleViewModel", "provideStepByStepHalfViewModel", "provideStepByStepSingleViewModel", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Module
public class FtueModule {
    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(FtueActivityViewModel.class)
    protected ViewModel provideFtueActivityViewModel(PermissionsRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new FtueActivityViewModel(repository);
    }

    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(MultiViewModel.class)
    protected ViewModel provideMultiViewModel(PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new MultiViewModel(repository, ftueActionHelper, analyticsHelper);
    }

    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(SingleViewModel.class)
    protected ViewModel provideSingleViewModel(PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new SingleViewModel(repository, ftueActionHelper, analyticsHelper);
    }

    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(HalfStackViewModel.class)
    protected ViewModel provideHalfStackViewModel(PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new HalfStackViewModel(repository, ftueActionHelper, analyticsHelper);
    }

    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(StepByStepHalfViewModel.class)
    protected ViewModel provideStepByStepHalfViewModel(PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new StepByStepHalfViewModel(repository, ftueActionHelper, analyticsHelper);
    }

    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(StepByStepSingleViewModel.class)
    protected ViewModel provideStepByStepSingleViewModel(PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(ftueActionHelper, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new StepByStepSingleViewModel(repository, ftueActionHelper, analyticsHelper);
    }

    @Provides
    @DeepLinkNavigationProviders
    @IntoSet
    @Singleton
    public DeepLinkNavigationProvider provideFtueDeepLinks(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FtueDeepLinkNavigationProvider(context).registerAll();
    }

    @Provides
    @Singleton
    public PermissionsUtil providePermissionsUtil() {
        return new PermissionsUtil();
    }

    @Provides
    @Singleton
    public FtueActionHelper provideFtueActionHelper(Context context, PermissionsUtil permissionsUtil, @Named(SupportConstantsKt.LOCATION_SETTINGS_DEFAULT) LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new FtueActionHelper(context, permissionsUtil, locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }

    @Provides
    @Named(SupportConstantsKt.LAUNCHER_REGISTRATION)
    public ActivityResultLauncherRegistration provideActivityResultLauncherRegistration(@Named(SupportConstantsKt.LOCATION_SETTINGS_DEFAULT) LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        return new ActivityResultLauncherRegistration(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }

    @Provides
    @Named("")
    public ActivityResultLauncherRegistration provideActivityResultLauncherRegistrationWithBackground(@Named(SupportConstantsKt.LOCATION_SETTINGS_ONBOARDING) LocationSettingsHelper locationSettingsHelper, BluetoothSettingsHelper bluetoothSettingsHelper, NotificationsSettingsHelper notificationsSettingsHelper) {
        Intrinsics.checkNotNullParameter(locationSettingsHelper, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bluetoothSettingsHelper, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(notificationsSettingsHelper, "notificationsSettingsHelper");
        return new ActivityResultLauncherRegistration(locationSettingsHelper, bluetoothSettingsHelper, notificationsSettingsHelper);
    }
}
