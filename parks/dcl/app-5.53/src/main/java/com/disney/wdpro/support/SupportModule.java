package com.disney.wdpro.support;

import android.content.Context;
import androidx.room.Room;
import androidx.room.migration.Migration;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dash.dao.CBPermissionsDAO;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.badging.BadgeCounterDao;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import com.disney.wdpro.support.badging.BadgeCounterRepository;
import com.disney.wdpro.support.badging.BadgeCounterRepositoryImpl;
import com.disney.wdpro.support.ftue.FtueDeepLinkNavigationProvider;
import com.disney.wdpro.support.permissions.BluetoothSettingsHelper;
import com.disney.wdpro.support.permissions.LocationSettingsHelper;
import com.disney.wdpro.support.permissions.NotificationsSettingsHelper;
import com.disney.wdpro.support.permissions.OverrideSettingsHelper;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Module
public class SupportModule {
    @Provides
    @Singleton
    BadgeCounterDatabase provideBadgeCounterDatabase(Context context) {
        return (BadgeCounterDatabase) Room.databaseBuilder(context, BadgeCounterDatabase.class, "NEW_MESSAGES").addMigrations(new Migration[]{BadgeCounterDatabase.MIGRATION_1_2}).build();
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
    DeepLinkNavigationProvider provideFtueDeepLinks(Context context) {
        return new FtueDeepLinkNavigationProvider(context).registerAll();
    }

    @Provides
    @Named("locationSettingsDefault")
    public LocationSettingsHelper provideDefaultLocationSettingsHelper(PermissionsUtil permissionsUtil, AnalyticsHelper analyticsHelper) {
        return new LocationSettingsHelper(permissionsUtil, false, analyticsHelper);
    }

    @Provides
    @Named("locationSettingsOnboarding")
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
    public OverrideSettingsHelper provideOverrideSettingsHelper(AnalyticsHelper analyticsHelper) {
        return new OverrideSettingsHelper(analyticsHelper);
    }

    @Provides
    @Singleton
    public PermissionsRepository providePermissionsRepository(@Named("finderDB") Database finderDB) {
        return new CBPermissionsDAO(finderDB, finderDB.getCBChannelByName(CouchBaseChannel.BaseChannelName.PERMISSIONS));
    }
}
