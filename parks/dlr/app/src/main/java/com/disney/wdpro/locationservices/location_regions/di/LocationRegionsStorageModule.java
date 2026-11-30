package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import androidx.room.x;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.DisneyGeofenceDatabase;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DateTimeHelperImpl;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabaseKt;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsQuery;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.GPSPointsRoom;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.AvailableRegionsRoom;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.ActiveConfigThresholdManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigDataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManagerImpl;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigQuery;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigSharedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever.ClientConfigThresholdDTORetriever;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.remote_config.GetRemoteConfigUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.google.gson.Gson;
import i9.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J(\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\u00052\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0011H\u0007J2\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J \u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007J\b\u0010!\u001a\u00020\u0011H\u0007J\b\u0010\"\u001a\u00020#H\u0007J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020#H\u0007J\b\u0010)\u001a\u00020*H\u0007J\b\u0010+\u001a\u00020,H\u0007J\b\u0010-\u001a\u00020.H\u0007J\u0010\u0010/\u001a\u0002002\u0006\u0010\u0015\u001a\u00020\u0017H\u0007J\u0010\u00101\u001a\u0002022\u0006\u0010\u0015\u001a\u00020\u0017H\u0007J\u0018\u00103\u001a\u0002042\u0006\u0010\u0015\u001a\u00020\u00172\u0006\u00105\u001a\u000206H\u0007J(\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0007J\b\u0010A\u001a\u00020BH\u0007J\u0018\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020B2\u0006\u0010;\u001a\u00020<H\u0007J\u0010\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u000200H\u0007J\u0010\u0010G\u001a\u00020\u00102\u0006\u0010F\u001a\u000200H\u0007¨\u0006H"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsStorageModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideGPSPointsDataAccess", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestLocationsData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "dao", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationsDao;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GPSPointsRoomMapper;", "provideAvailableRegionsDataAccess", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/NoQuery;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsDao;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsRoomMapper;", "provideRemoteConfigDataAccess", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigQuery;", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "defaultRemoteConfigGenerator", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorData;", "provideGPSPointsRoomMapper", "keyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "aesCryptoWorker", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;", "provideRegionsRoomMapper", "provideExpirationTimeLimit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "provideDateTimeHelper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DateTimeHelper;", "deviceTime", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "millisTimeLimit", "provideGPSPointsDataMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsDataMapper;", "provideAvailableRegionsDataMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsDataMapper;", "provideRemoteConfigurationDataMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigDataMapper;", "provideLocationRegionsDatabase", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsDatabase;", "provideGeofenceDatabase", "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/DisneyGeofenceDatabase;", "provideGeofenceRepository", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "geofenceRoomRepository", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRoomRepository;", "provideRemoteConfigManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "getRemoteConfigUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/remote_config/GetRemoteConfigUseCase;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "activeConfigThresholdManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/ActiveConfigThresholdManager;", "provideClientConfigThresholdDTORetriever", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/retriever/ClientConfigThresholdDTORetriever;", "provideActiveConfigThresholdRetriever", "clientConfigThresholdDTORetriever", "provideGuestLocationDao", "database", "provideRegionsDao", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsStorageModule {
    @Singleton
    @NotNull
    public final ActiveConfigThresholdManager provideActiveConfigThresholdRetriever(@NotNull ClientConfigThresholdDTORetriever clientConfigThresholdDTORetriever, @NotNull DisneyLocationEventLogger disneyLocationEventLogger) {
        Intrinsics.checkNotNullParameter(clientConfigThresholdDTORetriever, "clientConfigThresholdDTORetriever");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        return new ActiveConfigThresholdManager(clientConfigThresholdDTORetriever, disneyLocationEventLogger);
    }

    @Singleton
    @NotNull
    public final DataAccess<AvailableRegionsData, Unit> provideAvailableRegionsDataAccess(@NotNull RegionsDao dao, @NotNull RegionsRoomMapper mapper) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new AvailableRegionsRoom(dao, mapper);
    }

    @Singleton
    @NotNull
    public final AvailableRegionsDataMapper provideAvailableRegionsDataMapper() {
        return new AvailableRegionsDataMapper();
    }

    @Singleton
    @NotNull
    public final ClientConfigThresholdDTORetriever provideClientConfigThresholdDTORetriever() {
        return new ClientConfigThresholdDTORetriever();
    }

    @Singleton
    @NotNull
    public final DateTimeHelper provideDateTimeHelper(@NotNull DeviceTime deviceTime, long millisTimeLimit) {
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        return new DateTimeHelperImpl(deviceTime, millisTimeLimit);
    }

    @Singleton
    public final long provideExpirationTimeLimit() {
        return TimeUnit.HOURS.toMillis(24L);
    }

    @Singleton
    @NotNull
    public final DataAccess<GuestLocationsData, GPSPointsQuery> provideGPSPointsDataAccess(@NotNull GuestLocationsDao dao, @NotNull GPSPointsRoomMapper mapper) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new GPSPointsRoom(dao, mapper);
    }

    @Singleton
    @NotNull
    public final GPSPointsDataMapper provideGPSPointsDataMapper() {
        return new GPSPointsDataMapper();
    }

    @Singleton
    @NotNull
    public final GPSPointsRoomMapper provideGPSPointsRoomMapper(@NotNull Gson gson, @NotNull KeyStoreManager keyStoreManager, @NotNull AESCryptoWorker aesCryptoWorker) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(keyStoreManager, "keyStoreManager");
        Intrinsics.checkNotNullParameter(aesCryptoWorker, "aesCryptoWorker");
        return new GPSPointsRoomMapper(gson, keyStoreManager, aesCryptoWorker);
    }

    @Singleton
    @NotNull
    public final DisneyGeofenceDatabase provideGeofenceDatabase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return (DisneyGeofenceDatabase) x.a(applicationContext, DisneyGeofenceDatabase.class, DisneyGeofenceDatabase.DB_NAME).f().e();
    }

    @Singleton
    @NotNull
    public final DisneyLocationGeofenceRepository provideGeofenceRepository(@NotNull Context context, @NotNull DisneyLocationGeofenceRoomRepository geofenceRoomRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(geofenceRoomRepository, "geofenceRoomRepository");
        return geofenceRoomRepository;
    }

    @Singleton
    @NotNull
    public final GuestLocationsDao provideGuestLocationDao(@NotNull LocationRegionsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.guestLocationsDao();
    }

    @Singleton
    @NotNull
    public final LocationRegionsDatabase provideLocationRegionsDatabase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return (LocationRegionsDatabase) x.a(applicationContext, LocationRegionsDatabase.class, LocationRegionsDatabase.DB_NAME).b(new b[]{LocationRegionsDatabaseKt.getMIGRATION_1_2()}).b(new b[]{LocationRegionsDatabaseKt.getMIGRATION_2_3()}).f().e();
    }

    @Singleton
    @NotNull
    public final RegionsDao provideRegionsDao(@NotNull LocationRegionsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.regionsDao();
    }

    @Singleton
    @NotNull
    public final RegionsRoomMapper provideRegionsRoomMapper() {
        return new RegionsRoomMapper();
    }

    @Singleton
    @NotNull
    public final DataAccess<ClientConfigData, RemoteConfigQuery> provideRemoteConfigDataAccess(@NotNull WeakReference<Context> context, @NotNull Gson gson, @NotNull DefaultRemoteConfigGeneratorData defaultRemoteConfigGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(defaultRemoteConfigGenerator, "defaultRemoteConfigGenerator");
        return new RemoteConfigSharedPrefs(context, gson, defaultRemoteConfigGenerator);
    }

    @Singleton
    @NotNull
    public final RemoteConfigManager provideRemoteConfigManager(@NotNull GetRemoteConfigUseCase getRemoteConfigUseCase, @NotNull DisneyLocationEventLogger disneyLocationEventLogger, @NotNull DeviceInfo deviceInfo, @NotNull ActiveConfigThresholdManager activeConfigThresholdManager) {
        Intrinsics.checkNotNullParameter(getRemoteConfigUseCase, "getRemoteConfigUseCase");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(activeConfigThresholdManager, "activeConfigThresholdManager");
        return new RemoteConfigManagerImpl(getRemoteConfigUseCase, disneyLocationEventLogger, deviceInfo, activeConfigThresholdManager);
    }

    @Singleton
    @NotNull
    public final RemoteConfigDataMapper provideRemoteConfigurationDataMapper() {
        return new RemoteConfigDataMapper();
    }
}
