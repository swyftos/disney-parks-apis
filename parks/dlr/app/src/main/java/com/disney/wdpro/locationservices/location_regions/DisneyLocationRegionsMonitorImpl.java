package com.disney.wdpro.locationservices.location_regions;

import android.content.Context;
import android.location.Location;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.AppScope;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationPermissionChecker;
import com.disney.wdpro.locationservices.location_core.LocationRequestConfig;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfoReceiver;
import com.disney.wdpro.locationservices.location_core.geofence.model.CurrentPlace;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationSource;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationUpdateDelegate;
import com.disney.wdpro.locationservices.location_core.sync.LocationRequestCommander;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandlerImpl;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ActiveClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.AnonymousConfigurationSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.GeneralPreferences;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationData;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsGeneralPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsLastSavedLocationPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_country_code.GetCountryCodeUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_current_place.GetCurrentPlaceUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.GetEnteredRegionsUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.LocationRegionsMonitorUseCaseException;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager;
import com.disney.wdpro.locationservices.location_regions.upload.DisneyUploadLocationJobScheduler;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.vision.barcode.Barcode;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0099\u0001\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0018\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b.\u0010/J<\u00106\u001a\u000205*\u00020\u00022'\u00104\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020-01\u0012\u0006\u0012\u0004\u0018\u00010200¢\u0006\u0002\b3H\u0002¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020-H\u0082@¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020-H\u0017¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020-H\u0016¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020<H\u0016¢\u0006\u0004\bB\u0010>J*\u0010I\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F\u0012\u0004\u0012\u00020H0E2\u0006\u0010D\u001a\u00020CH\u0096@¢\u0006\u0004\bI\u0010JJ\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020H0EH\u0096@¢\u0006\u0004\bL\u00109J\u001c\u0010N\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020H0EH\u0096@¢\u0006\u0004\bN\u00109J\"\u0010S\u001a\u00020-2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010UR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010VR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010WR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010XR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010YR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010ZR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010[R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\\R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010]R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010^R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010_R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010`R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010aR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010bR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010cR\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010dR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010eR\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010iR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010kR\u0014\u0010o\u001a\u00020l8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitorImpl;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_core/sync/LocationRequestCommander;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "keyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "disneyLocationFeatureFlags", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "disneyLocationManager", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationReceivedManager;", "disneyLocationReceivedManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "remoteConfigManager", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "disneyMagicAccessAuth", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "disneyUserRegionStatusManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;", "locationSharedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "gpsPointsCacheManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "availableRegionsManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsGeneralPrefs;", "generalPreferences", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/GetEnteredRegionsUseCase;", "getEnteredRegionsUseCase", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "enteredRegionsSavedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_country_code/GetCountryCodeUseCase;", "getCountryCodeUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_current_place/GetCurrentPlaceUseCase;", "getCurrentPlaceUseCase", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;", "anonymousConfigurationSavedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl;", "locationServicesEventHandler", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationReceivedManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsGeneralPrefs;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/GetEnteredRegionsUseCase;Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_country_code/GetCountryCodeUseCase;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_current_place/GetCurrentPlaceUseCase;Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl;)V", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "configuration", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "updateParentRegionIdIfChanged", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/ExtensionFunctionType;", "task", "Lkotlinx/coroutines/f2;", "runCatching", "(Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "clearEncryptedData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialize", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isTrackingStarted", "()Z", "startTracking", "()V", "stopTracking", "isAnonymousMode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "cacheTtlInMillis", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "getEnteredRegions", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getCountryCode", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", "getCurrentPlace", "Landroid/location/Location;", "location", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "source", "handleLocation", "(Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationReceivedManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsGeneralPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/GetEnteredRegionsUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_country_code/GetCountryCodeUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_current_place/GetCurrentPlaceUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/AnonymousConfigurationSavedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "trackingStarted", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationRegionsMonitorImpl implements DisneyLocationRegionsMonitor, p0, LocationRequestCommander, d0 {
    private final /* synthetic */ AppScope $$delegate_0;

    @NotNull
    private final AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs;

    @NotNull
    private final AvailableRegionsManager availableRegionsManager;
    private LocationRegionsConfiguration configuration;

    @NotNull
    private final DisneyLocationEventLogger disneyLocationEventLogger;

    @NotNull
    private final DisneyLocationRegionFeatureFlags disneyLocationFeatureFlags;

    @NotNull
    private final DisneyLocationManager disneyLocationManager;

    @NotNull
    private final DisneyLocationReceivedManager disneyLocationReceivedManager;

    @NotNull
    private final DisneyMagicAccessAuth disneyMagicAccessAuth;

    @NotNull
    private final DisneyRegionStatusManager disneyUserRegionStatusManager;

    @NotNull
    private final UsersEnteredRegionsSavedPrefs enteredRegionsSavedPrefs;

    @NotNull
    private final LocationRegionsGeneralPrefs generalPreferences;

    @NotNull
    private final GetCountryCodeUseCase getCountryCodeUseCase;

    @NotNull
    private final GetCurrentPlaceUseCase getCurrentPlaceUseCase;

    @NotNull
    private final GetEnteredRegionsUseCase getEnteredRegionsUseCase;

    @NotNull
    private final GPSPointsCacheManager gpsPointsCacheManager;

    @NotNull
    private final AtomicBoolean isInitialized;

    @NotNull
    private final KeyStoreManager keyStoreManager;

    @NotNull
    private final LocationServicesEventHandlerImpl locationServicesEventHandler;

    @NotNull
    private final LocationRegionsLastSavedLocationPrefs locationSharedPrefs;

    @NotNull
    private final RemoteConfigManager remoteConfigManager;

    @NotNull
    private final AtomicBoolean trackingStarted;

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$clearEncryptedData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$clearEncryptedData$2", f = "DisneyLocationRegionsMonitorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationRegionsMonitorImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DisneyLocationRegionsMonitorImpl.this.gpsPointsCacheManager.removeAllGPSPoints();
            DisneyLocationRegionsMonitorImpl.this.locationSharedPrefs.deleteSavedData();
            DisneyLocationRegionsMonitorImpl.this.enteredRegionsSavedPrefs.deleteSavedData();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$getCountryCode$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl", f = "DisneyLocationRegionsMonitorImpl.kt", i = {}, l = {274}, m = "getCountryCode", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationRegionsMonitorImpl.this.getCountryCode(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$getCurrentPlace$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl", f = "DisneyLocationRegionsMonitorImpl.kt", i = {}, l = {283}, m = "getCurrentPlace", n = {}, s = {}, v = 1)
    static final class C00321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00321(Continuation<? super C00321> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationRegionsMonitorImpl.this.getCurrentPlace(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$getEnteredRegions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl", f = "DisneyLocationRegionsMonitorImpl.kt", i = {0}, l = {255}, m = "getEnteredRegions", n = {"cacheTtlInMillis"}, s = {"J$0"}, v = 1)
    static final class C00331 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C00331(Continuation<? super C00331> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationRegionsMonitorImpl.this.getEnteredRegions(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$handleLocation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl", f = "DisneyLocationRegionsMonitorImpl.kt", i = {0, 0, 1, 1, 1}, l = {294, 296}, m = "handleLocation", n = {"location", "source", "location", "source", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class C00341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00341(Continuation<? super C00341> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationRegionsMonitorImpl.this.handleLocation(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$initialize$1", f = "DisneyLocationRegionsMonitorImpl.kt", i = {1, 2, 4}, l = {112, 113, 117, 121, Barcode.ITF}, m = "invokeSuspend", n = {"hasGeneratedNewKeys", "hasGeneratedNewKeys", "e"}, s = {"Z$0", "Z$0", "L$0"}, v = 1)
    static final class C00351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocationRegionsConfiguration $configuration;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00351(LocationRegionsConfiguration locationRegionsConfiguration, Continuation<? super C00351> continuation) {
            super(2, continuation);
            this.$configuration = locationRegionsConfiguration;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationRegionsMonitorImpl.this.new C00351(this.$configuration, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x009a  */
        /* JADX WARN: Code duplicated, block: B:32:0x009b A[Catch: Exception -> 0x002d, GeneralSecurityException -> 0x0030, PHI: r1
  0x009b: PHI (r1v7 boolean) = (r1v6 boolean), (r1v9 boolean) binds: [B:30:0x0098, B:20:0x003a] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {GeneralSecurityException -> 0x0030, Exception -> 0x002d, blocks: (B:12:0x0028, B:40:0x00be, B:17:0x0033, B:37:0x00b1, B:20:0x003a, B:32:0x009b, B:34:0x00a4, B:21:0x003e, B:29:0x007e, B:24:0x0045, B:26:0x0060), top: B:50:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[Catch: Exception -> 0x002d, GeneralSecurityException -> 0x0030, TryCatch #2 {GeneralSecurityException -> 0x0030, Exception -> 0x002d, blocks: (B:12:0x0028, B:40:0x00be, B:17:0x0033, B:37:0x00b1, B:20:0x003a, B:32:0x009b, B:34:0x00a4, B:21:0x003e, B:29:0x007e, B:24:0x0045, B:26:0x0060), top: B:50:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00b1 A[Catch: Exception -> 0x002d, GeneralSecurityException -> 0x0030, TryCatch #2 {GeneralSecurityException -> 0x0030, Exception -> 0x002d, blocks: (B:12:0x0028, B:40:0x00be, B:17:0x0033, B:37:0x00b1, B:20:0x003a, B:32:0x009b, B:34:0x00a4, B:21:0x003e, B:29:0x007e, B:24:0x0045, B:26:0x0060), top: B:50:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
        public final Object invokeSuspend(Object obj) {
            GeneralSecurityException generalSecurityException;
            boolean zBooleanValue;
            RemoteConfigManager remoteConfigManager;
            SourceDTO appSource;
            DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl;
            DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl2;
            LocationRegionsConfiguration locationRegionsConfiguration;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DisneyLocationRegionsMonitorImpl.this.anonymousConfigurationSavedPrefs.save(this.$configuration.getAnonymousConfig());
                    if (DisneyLocationRegionsMonitorImpl.this.isInitialized.get()) {
                        disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                        locationRegionsConfiguration = this.$configuration;
                        this.label = 4;
                        if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                        }
                        DisneyLocationRegionsMonitorImpl.this.isInitialized.set(true);
                        DisneyLocationRegionsMonitorImpl.this.startTracking();
                    } else {
                        x0.i.a().getLifecycle().a(DisneyLocationRegionsMonitorImpl.this);
                        KeyStoreManager keyStoreManager = DisneyLocationRegionsMonitorImpl.this.keyStoreManager;
                        this.label = 1;
                        obj = keyStoreManager.initialize(this);
                        if (obj != coroutine_suspended) {
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            remoteConfigManager = DisneyLocationRegionsMonitorImpl.this.remoteConfigManager;
                            appSource = this.$configuration.getAppSource();
                            this.Z$0 = zBooleanValue;
                            this.label = 2;
                            if (remoteConfigManager.initialize(appSource, this) == coroutine_suspended) {
                                DisneyLocationUpdateDelegate.INSTANCE.setDelegate(DisneyLocationRegionsMonitorImpl.this);
                                if (zBooleanValue) {
                                    disneyLocationRegionsMonitorImpl = DisneyLocationRegionsMonitorImpl.this;
                                    this.Z$0 = zBooleanValue;
                                    this.label = 3;
                                    if (disneyLocationRegionsMonitorImpl.clearEncryptedData(this) != coroutine_suspended) {
                                        disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                                        locationRegionsConfiguration = this.$configuration;
                                        this.label = 4;
                                        if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                                        }
                                        DisneyLocationRegionsMonitorImpl.this.isInitialized.set(true);
                                        DisneyLocationRegionsMonitorImpl.this.startTracking();
                                    }
                                } else {
                                    disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                                    locationRegionsConfiguration = this.$configuration;
                                    this.label = 4;
                                    if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                                    }
                                    DisneyLocationRegionsMonitorImpl.this.isInitialized.set(true);
                                    DisneyLocationRegionsMonitorImpl.this.startTracking();
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    remoteConfigManager = DisneyLocationRegionsMonitorImpl.this.remoteConfigManager;
                    appSource = this.$configuration.getAppSource();
                    this.Z$0 = zBooleanValue;
                    this.label = 2;
                    if (remoteConfigManager.initialize(appSource, this) == coroutine_suspended) {
                        DisneyLocationUpdateDelegate.INSTANCE.setDelegate(DisneyLocationRegionsMonitorImpl.this);
                        if (zBooleanValue) {
                            disneyLocationRegionsMonitorImpl = DisneyLocationRegionsMonitorImpl.this;
                            this.Z$0 = zBooleanValue;
                            this.label = 3;
                            if (disneyLocationRegionsMonitorImpl.clearEncryptedData(this) != coroutine_suspended) {
                                disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                                locationRegionsConfiguration = this.$configuration;
                                this.label = 4;
                                if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                                }
                            }
                        } else {
                            disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                            locationRegionsConfiguration = this.$configuration;
                            this.label = 4;
                            if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 2) {
                    zBooleanValue = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    DisneyLocationUpdateDelegate.INSTANCE.setDelegate(DisneyLocationRegionsMonitorImpl.this);
                    if (zBooleanValue) {
                        disneyLocationRegionsMonitorImpl = DisneyLocationRegionsMonitorImpl.this;
                        this.Z$0 = zBooleanValue;
                        this.label = 3;
                        if (disneyLocationRegionsMonitorImpl.clearEncryptedData(this) != coroutine_suspended) {
                            disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                            locationRegionsConfiguration = this.$configuration;
                            this.label = 4;
                            if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                            }
                        }
                    } else {
                        disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                        locationRegionsConfiguration = this.$configuration;
                        this.label = 4;
                        if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    disneyLocationRegionsMonitorImpl2 = DisneyLocationRegionsMonitorImpl.this;
                    locationRegionsConfiguration = this.$configuration;
                    this.label = 4;
                    if (disneyLocationRegionsMonitorImpl2.updateParentRegionIdIfChanged(locationRegionsConfiguration, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    generalSecurityException = (GeneralSecurityException) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    DisneyLocationRegionsMonitorImpl.this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(generalSecurityException));
                }
                DisneyLocationRegionsMonitorImpl.this.isInitialized.set(true);
                DisneyLocationRegionsMonitorImpl.this.startTracking();
            } catch (GeneralSecurityException e) {
                DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl3 = DisneyLocationRegionsMonitorImpl.this;
                this.L$0 = e;
                this.label = 5;
                if (disneyLocationRegionsMonitorImpl3.clearEncryptedData(this) != coroutine_suspended) {
                    generalSecurityException = e;
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                DisneyLocationRegionsMonitorImpl.this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(e2));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$runCatching$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$runCatching$1", f = "DisneyLocationRegionsMonitorImpl.kt", i = {0, 1, 1}, l = {221, 223}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "e"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C00361 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<p0, Continuation<? super Unit>, Object> $task;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DisneyLocationRegionsMonitorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00361(Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl, Continuation<? super C00361> continuation) {
            super(2, continuation);
            this.$task = function2;
            this.this$0 = disneyLocationRegionsMonitorImpl;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00361 c00361 = new C00361(this.$task, this.this$0, continuation);
            c00361.L$0 = obj;
            return c00361;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            if (r5 == r1) goto L22;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$runCatching$1, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v1, types: [com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$runCatching$1] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v4, types: [com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$runCatching$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r5v6, types: [com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$runCatching$1] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            GeneralSecurityException generalSecurityException;
            ?? r5;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2<p0, Continuation<? super Unit>, Object> function2 = this.$task;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.label = 1;
                    Object objInvoke = function2.invoke(p0Var, (Object) this);
                    this = objInvoke;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        generalSecurityException = (GeneralSecurityException) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        this = this;
                        r5.this$0.stopTracking();
                        r5.this$0.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(generalSecurityException));
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (GeneralSecurityException e) {
                DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = e;
                this.label = 2;
                if (disneyLocationRegionsMonitorImpl.clearEncryptedData(this) != coroutine_suspended) {
                    generalSecurityException = e;
                    r5 = this;
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                this.this$0.stopTracking();
                this.this$0.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(e2));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$startTracking$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$startTracking$1", f = "DisneyLocationRegionsMonitorImpl.kt", i = {1, 1}, l = {198, 210}, m = "invokeSuspend", n = {"locationData", "location"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00371 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00371(Context context, Continuation<? super C00371> continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationRegionsMonitorImpl.this.new C00371(this.$appContext, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
        
            if (r4.updateRegionStatus(r1, r3, r10) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LocationRegionsLastSavedLocationPrefs locationRegionsLastSavedLocationPrefs = DisneyLocationRegionsMonitorImpl.this.locationSharedPrefs;
                this.label = 1;
                obj = locationRegionsLastSavedLocationPrefs.getLastSavedLocation(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            LocationData locationData = (LocationData) obj;
            LocationRegionsConfiguration locationRegionsConfiguration = null;
            if (locationData == null) {
                ActiveClientConfigThresholdDTO activeConfigThreshold = DisneyLocationRegionsMonitorImpl.this.remoteConfigManager.getActiveConfigThreshold(BatteryInfoReceiver.INSTANCE.getBatteryLevel(this.$appContext));
                DisneyLocationRegionsMonitorImpl.this.disneyLocationManager.start(activeConfigThreshold != null ? new LocationRequestConfig(TimeUnit.SECONDS.toMillis(activeConfigThreshold.getClientConfigThreshold().getOnAppForegroundLocationCheckFrequencyInSeconds()), BitmapDescriptorFactory.HUE_RED, null, 6, null) : null);
                Unit unit = Unit.INSTANCE;
            } else {
                Location location = locationData.toLocation();
                DisneyRegionStatusManager disneyRegionStatusManager = DisneyLocationRegionsMonitorImpl.this.disneyUserRegionStatusManager;
                LocationRegionsConfiguration locationRegionsConfiguration2 = DisneyLocationRegionsMonitorImpl.this.configuration;
                if (locationRegionsConfiguration2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configuration");
                } else {
                    locationRegionsConfiguration = locationRegionsConfiguration2;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(locationData);
                this.L$1 = SpillingKt.nullOutSpilledVariable(location);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$updateParentRegionIdIfChanged$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl", f = "DisneyLocationRegionsMonitorImpl.kt", i = {0, 1, 1}, l = {142, 144}, m = "updateParentRegionIdIfChanged", n = {"configuration", "configuration", "savedParentRegionId"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C00381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00381(Continuation<? super C00381> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyLocationRegionsMonitorImpl.this.updateParentRegionIdIfChanged(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$updateParentRegionIdIfChanged$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl$updateParentRegionIdIfChanged$2", f = "DisneyLocationRegionsMonitorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00392 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00392(Continuation<? super C00392> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyLocationRegionsMonitorImpl.this.new C00392(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DisneyLocationRegionsMonitorImpl.this.availableRegionsManager.removeAllStoredRegions();
            DisneyLocationRegionsMonitorImpl.this.locationSharedPrefs.deleteSavedData();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DisneyLocationRegionsMonitorImpl(@NotNull KeyStoreManager keyStoreManager, @NotNull DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags, @NotNull DisneyLocationManager disneyLocationManager, @NotNull DisneyLocationReceivedManager disneyLocationReceivedManager, @NotNull RemoteConfigManager remoteConfigManager, @NotNull DisneyMagicAccessAuth disneyMagicAccessAuth, @NotNull DisneyRegionStatusManager disneyRegionStatusManager, @NotNull LocationRegionsLastSavedLocationPrefs locationRegionsLastSavedLocationPrefs, @NotNull GPSPointsCacheManager gPSPointsCacheManager, @NotNull AvailableRegionsManager availableRegionsManager, @NotNull LocationRegionsGeneralPrefs locationRegionsGeneralPrefs, @NotNull DisneyLocationEventLogger disneyLocationEventLogger, @NotNull GetEnteredRegionsUseCase getEnteredRegionsUseCase, @NotNull UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, @NotNull GetCountryCodeUseCase getCountryCodeUseCase, @NotNull GetCurrentPlaceUseCase getCurrentPlaceUseCase, @NotNull AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs, @NotNull LocationServicesEventHandlerImpl locationServicesEventHandlerImpl) {
        Intrinsics.checkNotNullParameter(keyStoreManager, "keyStoreManager");
        Intrinsics.checkNotNullParameter(disneyLocationRegionFeatureFlags, "disneyLocationFeatureFlags");
        Intrinsics.checkNotNullParameter(disneyLocationManager, "disneyLocationManager");
        Intrinsics.checkNotNullParameter(disneyLocationReceivedManager, "disneyLocationReceivedManager");
        Intrinsics.checkNotNullParameter(remoteConfigManager, "remoteConfigManager");
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuth, "disneyMagicAccessAuth");
        Intrinsics.checkNotNullParameter(disneyRegionStatusManager, "disneyUserRegionStatusManager");
        Intrinsics.checkNotNullParameter(locationRegionsLastSavedLocationPrefs, "locationSharedPrefs");
        Intrinsics.checkNotNullParameter(gPSPointsCacheManager, "gpsPointsCacheManager");
        Intrinsics.checkNotNullParameter(availableRegionsManager, "availableRegionsManager");
        Intrinsics.checkNotNullParameter(locationRegionsGeneralPrefs, "generalPreferences");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        Intrinsics.checkNotNullParameter(getEnteredRegionsUseCase, "getEnteredRegionsUseCase");
        Intrinsics.checkNotNullParameter(usersEnteredRegionsSavedPrefs, "enteredRegionsSavedPrefs");
        Intrinsics.checkNotNullParameter(getCountryCodeUseCase, "getCountryCodeUseCase");
        Intrinsics.checkNotNullParameter(getCurrentPlaceUseCase, "getCurrentPlaceUseCase");
        Intrinsics.checkNotNullParameter(anonymousConfigurationSavedPrefs, "anonymousConfigurationSavedPrefs");
        Intrinsics.checkNotNullParameter(locationServicesEventHandlerImpl, "locationServicesEventHandler");
        this.$$delegate_0 = AppScope.INSTANCE;
        this.keyStoreManager = keyStoreManager;
        this.disneyLocationFeatureFlags = disneyLocationRegionFeatureFlags;
        this.disneyLocationManager = disneyLocationManager;
        this.disneyLocationReceivedManager = disneyLocationReceivedManager;
        this.remoteConfigManager = remoteConfigManager;
        this.disneyMagicAccessAuth = disneyMagicAccessAuth;
        this.disneyUserRegionStatusManager = disneyRegionStatusManager;
        this.locationSharedPrefs = locationRegionsLastSavedLocationPrefs;
        this.gpsPointsCacheManager = gPSPointsCacheManager;
        this.availableRegionsManager = availableRegionsManager;
        this.generalPreferences = locationRegionsGeneralPrefs;
        this.disneyLocationEventLogger = disneyLocationEventLogger;
        this.getEnteredRegionsUseCase = getEnteredRegionsUseCase;
        this.enteredRegionsSavedPrefs = usersEnteredRegionsSavedPrefs;
        this.getCountryCodeUseCase = getCountryCodeUseCase;
        this.getCurrentPlaceUseCase = getCurrentPlaceUseCase;
        this.anonymousConfigurationSavedPrefs = anonymousConfigurationSavedPrefs;
        this.locationServicesEventHandler = locationServicesEventHandlerImpl;
        this.isInitialized = new AtomicBoolean(false);
        this.trackingStarted = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearEncryptedData(Continuation<? super Unit> continuation) {
        Object objG = i.g(g1.b(), new AnonymousClass2(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisneyLocationRegionsMonitorError getCountryCode$lambda$0(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        return exc instanceof LocationRegionsMonitorUseCaseException ? ((LocationRegionsMonitorUseCaseException) exc).getError() : new DisneyLocationRegionsMonitorError.UnknownException(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisneyLocationRegionsMonitorError getCurrentPlace$lambda$0(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        return exc instanceof LocationRegionsMonitorUseCaseException ? ((LocationRegionsMonitorUseCaseException) exc).getError() : new DisneyLocationRegionsMonitorError.UnknownException(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisneyLocationRegionsMonitorError getEnteredRegions$lambda$0(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        return exc instanceof LocationRegionsMonitorUseCaseException ? ((LocationRegionsMonitorUseCaseException) exc).getError() : new DisneyLocationRegionsMonitorError.UnknownException(exc);
    }

    private final f2 runCatching(p0 p0Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return i.d(p0Var, (CoroutineContext) null, (r0) null, new C00361(function2, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (kotlinx.coroutines.i.g(r2, r4, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateParentRegionIdIfChanged(LocationRegionsConfiguration locationRegionsConfiguration, Continuation<? super Unit> continuation) {
        C00381 c00381;
        String parentRegionId;
        if (continuation instanceof C00381) {
            c00381 = (C00381) continuation;
            int i = c00381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00381.label = i - Integer.MIN_VALUE;
            } else {
                c00381 = new C00381(continuation);
            }
        } else {
            c00381 = new C00381(continuation);
        }
        Object obj = c00381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LocationRegionsGeneralPrefs locationRegionsGeneralPrefs = this.generalPreferences;
            c00381.L$0 = locationRegionsConfiguration;
            c00381.label = 1;
            obj = locationRegionsGeneralPrefs.get(c00381);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            locationRegionsConfiguration = (LocationRegionsConfiguration) c00381.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            locationRegionsConfiguration = (LocationRegionsConfiguration) c00381.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.generalPreferences.save(new GeneralPreferences(locationRegionsConfiguration.getParentRegionId()));
        return Unit.INSTANCE;
        GeneralPreferences generalPreferences = (GeneralPreferences) obj;
        if (generalPreferences == null || (parentRegionId = generalPreferences.getParentRegionId()) == null) {
            parentRegionId = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (!Intrinsics.areEqual(locationRegionsConfiguration.getParentRegionId(), parentRegionId)) {
            l0 l0VarB = g1.b();
            C00392 c00392 = new C00392(null);
            c00381.L$0 = locationRegionsConfiguration;
            c00381.L$1 = SpillingKt.nullOutSpilledVariable(parentRegionId);
            c00381.label = 2;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    @Nullable
    public Object getCountryCode(@NotNull Continuation<? super Result<String, ? extends DisneyLocationRegionsMonitorError>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetCountryCodeUseCase getCountryCodeUseCase = this.getCountryCodeUseCase;
            LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
            if (locationRegionsConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configuration");
                locationRegionsConfiguration = null;
            }
            anonymousClass1.label = 1;
            objInvoke = getCountryCodeUseCase.invoke(locationRegionsConfiguration, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        return com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.mapError((Result) objInvoke, new Function1() { // from class: com.disney.wdpro.locationservices.location_regions.b
            public final Object invoke(Object obj) {
                return DisneyLocationRegionsMonitorImpl.getCountryCode$lambda$0((Exception) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    @Nullable
    public Object getCurrentPlace(@NotNull Continuation<? super Result<CurrentPlace, ? extends DisneyLocationRegionsMonitorError>> continuation) {
        C00321 c00321;
        if (continuation instanceof C00321) {
            c00321 = (C00321) continuation;
            int i = c00321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00321.label = i - Integer.MIN_VALUE;
            } else {
                c00321 = new C00321(continuation);
            }
        } else {
            c00321 = new C00321(continuation);
        }
        Object objInvoke = c00321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetCurrentPlaceUseCase getCurrentPlaceUseCase = this.getCurrentPlaceUseCase;
            LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
            if (locationRegionsConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configuration");
                locationRegionsConfiguration = null;
            }
            c00321.label = 1;
            objInvoke = getCurrentPlaceUseCase.invoke(locationRegionsConfiguration, c00321);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        return com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.mapError((Result) objInvoke, new Function1() { // from class: com.disney.wdpro.locationservices.location_regions.c
            public final Object invoke(Object obj) {
                return DisneyLocationRegionsMonitorImpl.getCurrentPlace$lambda$0((Exception) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    @Nullable
    public Object getEnteredRegions(long j, @NotNull Continuation<? super Result<? extends Set<Region>, ? extends DisneyLocationRegionsMonitorError>> continuation) {
        C00331 c00331;
        if (continuation instanceof C00331) {
            c00331 = (C00331) continuation;
            int i = c00331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00331.label = i - Integer.MIN_VALUE;
            } else {
                c00331 = new C00331(continuation);
            }
        } else {
            c00331 = new C00331(continuation);
        }
        Object objInvokeWithCacheTTL$location_regions_release = c00331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00331.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvokeWithCacheTTL$location_regions_release);
            GetEnteredRegionsUseCase getEnteredRegionsUseCase = this.getEnteredRegionsUseCase;
            LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
            if (locationRegionsConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configuration");
                locationRegionsConfiguration = null;
            }
            c00331.J$0 = j;
            c00331.label = 1;
            objInvokeWithCacheTTL$location_regions_release = getEnteredRegionsUseCase.invokeWithCacheTTL$location_regions_release(j, locationRegionsConfiguration, c00331);
            if (objInvokeWithCacheTTL$location_regions_release == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvokeWithCacheTTL$location_regions_release);
        }
        return com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.mapError((Result) objInvokeWithCacheTTL$location_regions_release, new Function1() { // from class: com.disney.wdpro.locationservices.location_regions.a
            public final Object invoke(Object obj) {
                return DisneyLocationRegionsMonitorImpl.getEnteredRegions$lambda$0((Exception) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        if (r10.onLocationUpdate(r2, r8, r9, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        if (clearEncryptedData(r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        return r1;
     */
    @Override // com.disney.wdpro.locationservices.location_core.sync.LocationRequestCommander
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object handleLocation(@Nullable Location location, @NotNull DisneyLocationSource disneyLocationSource, @NotNull Continuation<? super Unit> continuation) {
        C00341 c00341;
        GeneralSecurityException generalSecurityException;
        if (continuation instanceof C00341) {
            c00341 = (C00341) continuation;
            int i = c00341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00341.label = i - Integer.MIN_VALUE;
            } else {
                c00341 = new C00341(continuation);
            }
        } else {
            c00341 = new C00341(continuation);
        }
        Object obj = c00341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00341.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.isInitialized.get()) {
                    DisneyLocationReceivedManager disneyLocationReceivedManager = this.disneyLocationReceivedManager;
                    LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
                    if (locationRegionsConfiguration == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configuration");
                        locationRegionsConfiguration = null;
                    }
                    c00341.L$0 = SpillingKt.nullOutSpilledVariable(location);
                    c00341.L$1 = SpillingKt.nullOutSpilledVariable(disneyLocationSource);
                    c00341.label = 1;
                }
            } else if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                generalSecurityException = (GeneralSecurityException) c00341.L$2;
                ResultKt.throwOnFailure(obj);
                stopTracking();
                this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(generalSecurityException));
            }
        } catch (GeneralSecurityException e) {
            generalSecurityException = e;
            c00341.L$0 = SpillingKt.nullOutSpilledVariable(location);
            c00341.L$1 = SpillingKt.nullOutSpilledVariable(disneyLocationSource);
            c00341.L$2 = generalSecurityException;
            c00341.label = 2;
        } catch (CancellationException e2) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(e2));
        } catch (Exception e3) {
            stopTracking();
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.ExceptionOccurred(e3));
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    public void initialize(@NotNull LocationRegionsConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
        i.d(this, (CoroutineContext) null, (r0) null, new C00351(configuration, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    public boolean isAnonymousMode() {
        LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
        if (locationRegionsConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
            locationRegionsConfiguration = null;
        }
        return locationRegionsConfiguration.getAnonymousConfig().getUseAnonymousTracking();
    }

    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    public boolean isTrackingStarted() {
        return this.trackingStarted.get();
    }

    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    @t0(u.a.ON_RESUME)
    public void startTracking() {
        if (this.isInitialized.get() && !isTrackingStarted()) {
            if (this.disneyMagicAccessAuth.getGuestSwid() == null) {
                LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
                if (locationRegionsConfiguration == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configuration");
                    locationRegionsConfiguration = null;
                }
                if (!locationRegionsConfiguration.getAnonymousConfig().getUseAnonymousTracking()) {
                    DisneyLocationEventLogger disneyLocationEventLogger = this.disneyLocationEventLogger;
                    DisneyLocationEvent.UserNotLoggedIn userNotLoggedIn = DisneyLocationEvent.UserNotLoggedIn.INSTANCE;
                    disneyLocationEventLogger.logEvent(userNotLoggedIn);
                    this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.LS_USER_NOT_LOGGED), TuplesKt.to(LSEventsConstantsKt.MESSAGE, userNotLoggedIn)}));
                    return;
                }
            }
            LocationRegionsConfiguration locationRegionsConfiguration2 = this.configuration;
            if (locationRegionsConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configuration");
                locationRegionsConfiguration2 = null;
            }
            if (locationRegionsConfiguration2.getAnonymousConfig().getUseAnonymousTracking()) {
                DisneyLocationEventLogger disneyLocationEventLogger2 = this.disneyLocationEventLogger;
                DisneyLocationEvent.AnonymousModeEnabled anonymousModeEnabled = DisneyLocationEvent.AnonymousModeEnabled.INSTANCE;
                disneyLocationEventLogger2.logEvent(anonymousModeEnabled);
                this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.LS_LOG_ANONYMOUS), TuplesKt.to(LSEventsConstantsKt.MESSAGE, anonymousModeEnabled)}));
            }
            if (!this.disneyLocationFeatureFlags.isEnabled()) {
                DisneyLocationEventLogger disneyLocationEventLogger3 = this.disneyLocationEventLogger;
                DisneyLocationEvent.TrackingIsDisabled trackingIsDisabled = DisneyLocationEvent.TrackingIsDisabled.INSTANCE;
                disneyLocationEventLogger3.logEvent(trackingIsDisabled);
                this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.LS_REGION_TRACKING), TuplesKt.to(LSEventsConstantsKt.MESSAGE, trackingIsDisabled)}));
                return;
            }
            LocationRegionsConfiguration locationRegionsConfiguration3 = this.configuration;
            if (locationRegionsConfiguration3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configuration");
                locationRegionsConfiguration3 = null;
            }
            Context context = locationRegionsConfiguration3.getAppContext().get();
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context2 = context;
            LocationPermissionChecker locationPermissionChecker = LocationPermissionChecker.INSTANCE;
            Set<String> locationPermissionsGranted = locationPermissionChecker.getLocationPermissionsGranted(context2);
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.TrackingLocationPermissionsGranted(locationPermissionsGranted));
            this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.LS_LOCATION_PERMISSION), TuplesKt.to(LSEventsConstantsKt.MESSAGE, new DisneyLocationEvent.TrackingLocationPermissionsGranted(locationPermissionsGranted))}));
            if (LocationPermissionChecker.hasMinimumLocationPermissions$default(locationPermissionChecker, context2, null, 2, null)) {
                runCatching(this, new C00371(context2, null));
                this.trackingStarted.set(true);
                this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.TrackingStarted(locationPermissionsGranted));
                this.locationServicesEventHandler.recordLocationServiceEvent(LSEventsConstantsKt.LOCATION_SERVICES_EVENT, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(LSEventsConstantsKt.TYPE, LSEventsConstantsKt.LS_TRACKING_STARTED), TuplesKt.to(LSEventsConstantsKt.MESSAGE, new DisneyLocationEvent.TrackingStarted(locationPermissionsGranted))}));
            }
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor
    public void stopTracking() {
        this.trackingStarted.set(false);
        LocationRegionsConfiguration locationRegionsConfiguration = this.configuration;
        if (locationRegionsConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
            locationRegionsConfiguration = null;
        }
        Context context = locationRegionsConfiguration.getAppContext().get();
        if (context != null) {
            DisneyUploadLocationJobScheduler.INSTANCE.cancel$location_regions_release(context);
        }
        this.disneyLocationManager.stop();
        this.disneyLocationEventLogger.logEvent(DisneyLocationEvent.TrackingStopped.INSTANCE);
    }
}
