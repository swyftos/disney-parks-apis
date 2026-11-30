package com.disney.wdpro.locationservices.location_regions;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.locationservices.location_core.AppScope;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationSource;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsAnonymousConfiguration;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.GuestLocation;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.LocationGPSPointDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationData;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsLastSavedLocationPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.SimpleLocation;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager;
import com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler;
import com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationValidaterKt;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010%\u001a\u00020\"8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationReceivedManager;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/LocationGPSPointDTOMapper;", "locationGPSPointDTOMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "remoteConfigManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "gpsPointsCacheManager", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "disneyMagicAccessAuth", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;", "locationSharedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "disneyUserRegionStatusManager", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/LocationGPSPointDTOMapper;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;)V", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "configuration", "Landroid/location/Location;", "location", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "locationSource", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onLocationUpdate", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/input_resource/single_guest_gps_locations/mapper/LocationGPSPointDTOMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationReceivedManager implements p0 {
    private static final int MINIMUM_ELAPSED_TIME_BETWEEN_LOCATION_UPDATE_IN_MILLIS = 1000;
    private final /* synthetic */ AppScope $$delegate_0;

    @NotNull
    private final DisneyLocationEventLogger disneyLocationEventLogger;

    @NotNull
    private final DisneyMagicAccessAuth disneyMagicAccessAuth;

    @NotNull
    private final DisneyRegionStatusManager disneyUserRegionStatusManager;

    @NotNull
    private final GPSPointsCacheManager gpsPointsCacheManager;

    @NotNull
    private final LocationGPSPointDTOMapper locationGPSPointDTOMapper;

    @NotNull
    private final LocationRegionsLastSavedLocationPrefs locationSharedPrefs;

    @NotNull
    private final RemoteConfigManager remoteConfigManager;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationReceivedManager$onLocationUpdate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationReceivedManager", f = "DisneyLocationReceivedManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {49, 73, 116}, m = "onLocationUpdate", n = {"configuration", "location", "locationSource", "anonymousConfiguration", "configuration", "location", "locationSource", "anonymousConfiguration", "savedLocation", "savedLocationInternal", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "configuration", "location", "locationSource", "anonymousConfiguration", "savedLocation", "savedLocationInternal", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "context", "it", "activeConfig", "$i$a$-let-DisneyLocationReceivedManager$onLocationUpdate$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationReceivedManager.this.onLocationUpdate(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationReceivedManager$onLocationUpdate$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationReceivedManager$onLocationUpdate$2", f = "DisneyLocationReceivedManager.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocationRegionsAnonymousConfiguration $anonymousConfiguration;
        final /* synthetic */ LocationRegionsConfiguration $configuration;
        final /* synthetic */ Location $location;
        final /* synthetic */ DisneyLocationSource $locationSource;
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Location location, DisneyLocationSource disneyLocationSource, LocationRegionsConfiguration locationRegionsConfiguration, String str, LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$location = location;
            this.$locationSource = disneyLocationSource;
            this.$configuration = locationRegionsConfiguration;
            this.$swid = str;
            this.$anonymousConfiguration = locationRegionsAnonymousConfiguration;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationReceivedManager.this.new AnonymousClass2(this.$location, this.$locationSource, this.$configuration, this.$swid, this.$anonymousConfiguration, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            GPSPointDTO map;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DisneyLocationReceivedManager.this.locationSharedPrefs.saveLocation(new LocationData(new SimpleLocation(this.$location.getLatitude(), this.$location.getLongitude(), this.$location.getProvider(), this.$location.getTime()), this.$locationSource));
                DisneyLocationReceivedManager.this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnLocationUpdate(this.$location, this.$locationSource));
                DisneyRegionStatusManager disneyRegionStatusManager = DisneyLocationReceivedManager.this.disneyUserRegionStatusManager;
                LocationRegionsConfiguration locationRegionsConfiguration = this.$configuration;
                Location location = this.$location;
                this.label = 1;
                obj = disneyRegionStatusManager.updateRegionStatus(locationRegionsConfiguration, location, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                String str = this.$swid;
                if (str == null || str.length() <= 0) {
                    map = this.$anonymousConfiguration instanceof LocationRegionsAnonymousConfiguration.AnonymousUploadingEnabled ? DisneyLocationReceivedManager.this.locationGPSPointDTOMapper.map(new GuestLocation(((LocationRegionsAnonymousConfiguration.AnonymousUploadingEnabled) this.$anonymousConfiguration).getAnonymousAppId(), GuestIDTypeDTO.ANONYMOUS_APP_ID, this.$location)) : null;
                } else {
                    map = DisneyLocationReceivedManager.this.locationGPSPointDTOMapper.map(new GuestLocation(this.$swid, GuestIDTypeDTO.SWID, this.$location));
                }
                if (map != null) {
                    GuestLocationsDTO guestLocationsDTO = new GuestLocationsDTO(CollectionsKt.listOf(map), null, null, 6, null);
                    DisneyLocationReceivedManager disneyLocationReceivedManager = DisneyLocationReceivedManager.this;
                    Location location2 = this.$location;
                    DisneyLocationSource disneyLocationSource = this.$locationSource;
                    disneyLocationReceivedManager.gpsPointsCacheManager.createGPSPointsForGuest(guestLocationsDTO);
                    disneyLocationReceivedManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnLocationEnqueuedForUpload(location2, disneyLocationSource));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DisneyLocationReceivedManager(@NotNull LocationGPSPointDTOMapper locationGPSPointDTOMapper, @NotNull RemoteConfigManager remoteConfigManager, @NotNull GPSPointsCacheManager gPSPointsCacheManager, @NotNull DisneyMagicAccessAuth disneyMagicAccessAuth, @NotNull LocationRegionsLastSavedLocationPrefs locationRegionsLastSavedLocationPrefs, @NotNull DisneyLocationEventLogger disneyLocationEventLogger, @NotNull DisneyRegionStatusManager disneyRegionStatusManager) {
        Intrinsics.checkNotNullParameter(locationGPSPointDTOMapper, "locationGPSPointDTOMapper");
        Intrinsics.checkNotNullParameter(remoteConfigManager, "remoteConfigManager");
        Intrinsics.checkNotNullParameter(gPSPointsCacheManager, "gpsPointsCacheManager");
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuth, "disneyMagicAccessAuth");
        Intrinsics.checkNotNullParameter(locationRegionsLastSavedLocationPrefs, "locationSharedPrefs");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        Intrinsics.checkNotNullParameter(disneyRegionStatusManager, "disneyUserRegionStatusManager");
        this.$$delegate_0 = AppScope.INSTANCE;
        this.locationGPSPointDTOMapper = locationGPSPointDTOMapper;
        this.remoteConfigManager = remoteConfigManager;
        this.gpsPointsCacheManager = gPSPointsCacheManager;
        this.disneyMagicAccessAuth = disneyMagicAccessAuth;
        this.locationSharedPrefs = locationRegionsLastSavedLocationPrefs;
        this.disneyLocationEventLogger = disneyLocationEventLogger;
        this.disneyUserRegionStatusManager = disneyRegionStatusManager;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Nullable
    public final Object onLocationUpdate(@NotNull LocationRegionsConfiguration locationRegionsConfiguration, @Nullable Location location, @NotNull DisneyLocationSource disneyLocationSource, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        LocationRegionsConfiguration locationRegionsConfiguration2;
        Location location2;
        Object obj;
        DisneyLocationSource disneyLocationSource2;
        LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration;
        Location location3;
        LocationRegionsConfiguration locationRegionsConfiguration3;
        String str;
        LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration2;
        LocationData locationData;
        DisneyLocationSource disneyLocationSource3;
        Location location4;
        WeakReference<Context> appContext;
        Context context;
        ClientConfigDTO activeRemoteConfig;
        Object objG;
        Object obj2;
        Context context2;
        ClientConfigDTO clientConfigDTO;
        GuestLocationsDTO guestLocationsDTO;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj3 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            if (location == null) {
                return Unit.INSTANCE;
            }
            LocationRegionsAnonymousConfiguration anonymousConfig = locationRegionsConfiguration.getAnonymousConfig();
            LocationRegionsLastSavedLocationPrefs locationRegionsLastSavedLocationPrefs = this.locationSharedPrefs;
            locationRegionsConfiguration2 = locationRegionsConfiguration;
            anonymousClass2.L$0 = locationRegionsConfiguration2;
            anonymousClass2.L$1 = location;
            anonymousClass2.L$2 = disneyLocationSource;
            anonymousClass2.L$3 = anonymousConfig;
            anonymousClass2.label = 1;
            Object lastSavedLocation = locationRegionsLastSavedLocationPrefs.getLastSavedLocation(anonymousClass2);
            if (lastSavedLocation != coroutine_suspended) {
                location2 = location;
                obj = lastSavedLocation;
                disneyLocationSource2 = disneyLocationSource;
                locationRegionsAnonymousConfiguration = anonymousConfig;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration3 = (LocationRegionsAnonymousConfiguration) anonymousClass2.L$3;
            disneyLocationSource2 = (DisneyLocationSource) anonymousClass2.L$2;
            Location location5 = (Location) anonymousClass2.L$1;
            locationRegionsConfiguration2 = (LocationRegionsConfiguration) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj3);
            locationRegionsAnonymousConfiguration = locationRegionsAnonymousConfiguration3;
            obj = obj3;
            location2 = location5;
        } else {
            if (i2 == 2) {
                str = (String) anonymousClass2.L$6;
                location4 = (Location) anonymousClass2.L$5;
                locationData = (LocationData) anonymousClass2.L$4;
                locationRegionsAnonymousConfiguration2 = (LocationRegionsAnonymousConfiguration) anonymousClass2.L$3;
                disneyLocationSource3 = (DisneyLocationSource) anonymousClass2.L$2;
                location3 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration3 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj3);
                appContext = locationRegionsConfiguration3.getAppContext();
                context = appContext.get();
                if (context != null && (activeRemoteConfig = this.remoteConfigManager.getActiveRemoteConfig()) != null) {
                    l0 l0VarB = g1.b();
                    DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1 disneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1 = new DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1(this, activeRemoteConfig, null);
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location3);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(disneyLocationSource3);
                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(locationRegionsAnonymousConfiguration2);
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(locationData);
                    anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(location4);
                    anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(appContext);
                    anonymousClass2.L$8 = context;
                    anonymousClass2.L$9 = activeRemoteConfig;
                    anonymousClass2.I$0 = 0;
                    anonymousClass2.label = 3;
                    objG = i.g(l0VarB, disneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1, anonymousClass2);
                    if (objG != coroutine_suspended) {
                        obj2 = objG;
                        context2 = context;
                        clientConfigDTO = activeRemoteConfig;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            clientConfigDTO = (ClientConfigDTO) anonymousClass2.L$9;
            Context context3 = (Context) anonymousClass2.L$8;
            ResultKt.throwOnFailure(obj3);
            context2 = context3;
            obj2 = obj3;
        }
        guestLocationsDTO = (GuestLocationsDTO) obj2;
        if (guestLocationsDTO != null && DisneyUploadLocationValidaterKt.shouldUpload(clientConfigDTO, guestLocationsDTO)) {
            DisneyUploadLocationJobScheduler.Companion.enqueueWork$location_regions_release$default(DisneyUploadLocationJobScheduler.INSTANCE, context2, 0L, 2, null);
        }
        return Unit.INSTANCE;
        LocationRegionsConfiguration locationRegionsConfiguration4 = locationRegionsConfiguration2;
        LocationData locationData2 = (LocationData) obj;
        Location location6 = locationData2 != null ? locationData2.toLocation() : null;
        if (location6 != null) {
            if (location2.getTime() == location6.getTime() || location2.getTime() - location6.getTime() < 1000) {
                return Unit.INSTANCE;
            }
            if (location2.getLatitude() == location6.getLatitude() && location2.getLongitude() == location6.getLongitude()) {
                return Unit.INSTANCE;
            }
        }
        String guestSwid = this.disneyMagicAccessAuth.getGuestSwid();
        if (!locationRegionsAnonymousConfiguration.getUseAnonymousTracking() && guestSwid == null) {
            return Unit.INSTANCE;
        }
        if (disneyLocationSource2 == DisneyLocationSource.GEOFENCE_ENTER) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnEnterGeofence(location2));
        } else if (disneyLocationSource2 == DisneyLocationSource.GEOFENCE_EXIT) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnExitGeofence(location2));
        }
        l0 l0VarB2 = g1.b();
        AnonymousClass2 anonymousClass3 = new AnonymousClass2(location2, disneyLocationSource2, locationRegionsConfiguration4, guestSwid, locationRegionsAnonymousConfiguration, null);
        anonymousClass2.L$0 = locationRegionsConfiguration4;
        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(disneyLocationSource2);
        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(locationRegionsAnonymousConfiguration);
        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(locationData2);
        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(location6);
        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(guestSwid);
        anonymousClass2.label = 2;
        if (i.g(l0VarB2, anonymousClass3, anonymousClass2) != coroutine_suspended) {
            location3 = location2;
            locationRegionsConfiguration3 = locationRegionsConfiguration4;
            str = guestSwid;
            locationRegionsAnonymousConfiguration2 = locationRegionsAnonymousConfiguration;
            locationData = locationData2;
            disneyLocationSource3 = disneyLocationSource2;
            location4 = location6;
            appContext = locationRegionsConfiguration3.getAppContext();
            context = appContext.get();
            if (context != null) {
                l0 l0VarB3 = g1.b();
                DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1 disneyLocationReceivedManager$onLocationUpdate$3$guestLocations$2 = new DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1(this, activeRemoteConfig, null);
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location3);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(disneyLocationSource3);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(locationRegionsAnonymousConfiguration2);
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(locationData);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(location4);
                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(appContext);
                anonymousClass2.L$8 = context;
                anonymousClass2.L$9 = activeRemoteConfig;
                anonymousClass2.I$0 = 0;
                anonymousClass2.label = 3;
                objG = i.g(l0VarB3, disneyLocationReceivedManager$onLocationUpdate$3$guestLocations$2, anonymousClass2);
                if (objG != coroutine_suspended) {
                    obj2 = objG;
                    context2 = context;
                    clientConfigDTO = activeRemoteConfig;
                    guestLocationsDTO = (GuestLocationsDTO) obj2;
                    if (guestLocationsDTO != null) {
                        DisneyUploadLocationJobScheduler.Companion.enqueueWork$location_regions_release$default(DisneyUploadLocationJobScheduler.INSTANCE, context2, 0L, 2, null);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
