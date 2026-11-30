package com.disney.wdpro.support;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import androidx.room.Room;
import androidx.room.migration.Migration;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProviders;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dash.dao.CBPermissionsDAO;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.badging.BadgeCounterDao;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import com.disney.wdpro.support.badging.BadgeCounterRepository;
import com.disney.wdpro.support.badging.BadgeCounterRepositoryImpl;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import com.disney.wdpro.support.bottombar.BottomNavigationFragment;
import com.disney.wdpro.support.bottombar.BottomTabBarItem;
import com.disney.wdpro.support.ftue.FtueDeepLinkNavigationProvider;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import com.google.common.collect.ImmutableList;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import java.util.List;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Module(includes = {FtueModule.class})
public class SupportModule {
    @Provides
    @Singleton
    BadgeCounterDatabase provideBadgeCounterDatabase(Context context) {
        return (BadgeCounterDatabase) Room.databaseBuilder(context, BadgeCounterDatabase.class, BadgeCounterDatabase.NEW_MESSAGES).addMigrations(new Migration[]{BadgeCounterDatabase.MIGRATION_1_2}).build();
    }

    @Provides
    @Singleton
    BadgeCounterDao provideBadgeCounterDao(BadgeCounterDatabase badgeCounterDatabase) {
        return badgeCounterDatabase.badgeCounterDao();
    }

    @Provides
    BadgeCounterRepository provideBadgeCounterManager(ProxyFactory proxyFactory, BadgeCounterRepositoryImpl badgesManagerImpl) {
        return (BadgeCounterRepository) proxyFactory.createProxy(badgesManagerImpl);
    }

    @Provides
    @Named("view_models")
    @IntoMap
    @ViewModelKey(BottomBarViewModel.class)
    protected ViewModel provideBottomBarViewModel(List<BottomTabBarItem> items, AnalyticsHelper analyticsHelper, BadgeCounterViewModel badgeCounterViewModel) {
        return new BottomBarViewModel(ImmutableList.copyOf(items), analyticsHelper, badgeCounterViewModel);
    }

    public static Provider<NavigationEntry<?>> entryForTab(final Context context, final Class<? extends Activity> clazz, final int position) {
        return new Provider() { // from class: com.disney.wdpro.support.SupportModule$$ExternalSyntheticLambda0
            public final Object get() {
                return new IntentNavigationEntry.Builder(new Intent(context, (Class<?>) clazz).putExtra(BottomNavigationFragment.TAB_POSITION, position)).clearTop().singleTop().build();
            }
        };
    }

    @Provides
    @DeepLinkNavigationProviders
    @IntoSet
    DeepLinkNavigationProvider provideFtueDeepLinks(Context context) {
        return new FtueDeepLinkNavigationProvider(context).registerAll();
    }

    @Provides
    @Named(SupportConstantsKt.LOCATION_SETTINGS_DEFAULT)
    public LocationSettingsHelper provideDefaultLocationSettingsHelper(PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return new LocationSettingsHelper(permissionsUtil, false, analyticsHelper);
    }

    @Provides
    @Named(SupportConstantsKt.LOCATION_SETTINGS_ONBOARDING)
    public LocationSettingsHelper provideOnboardingLocationSettingsHelper(PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return new LocationSettingsHelper(permissionsUtil, true, analyticsHelper);
    }

    @Provides
    @Singleton
    public BluetoothSettingsHelper provideBluetoothSettingsHelper(Context context, PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return new BluetoothSettingsHelper(context, permissionsUtil, analyticsHelper);
    }

    @Provides
    @Singleton
    public NotificationsSettingsHelper provideNotificationsSettingsHelper(Context context, PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return new NotificationsSettingsHelper(context, permissionsUtil, analyticsHelper);
    }

    @Provides
    @Singleton
    public PermissionsRepository providePermissionsRepository(@Named("finderDB") Database finderDB) {
        return new CBPermissionsDAO(finderDB, finderDB.getCBChannelByName(CouchBaseChannel.BaseChannelName.PERMISSIONS));
    }
}
