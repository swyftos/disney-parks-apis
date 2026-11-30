package com.disney.wdpro.locationservices.location_regions.strategy;

import android.content.Context;
import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationRequestAccuracy;
import com.disney.wdpro.locationservices.location_core.LocationRequestConfig;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfoReceiver;
import com.disney.wdpro.locationservices.location_core.data.storage.GeofenceEventData;
import com.disney.wdpro.locationservices.location_core.data.storage.GeofenceEventType;
import com.disney.wdpro.locationservices.location_core.data.storage.LastSavedGeofencePrefs;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.commons.models.Circle;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.CoordinatesKt;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeoPointDTOKt;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeofenceEventTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.PlatformDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.model.UploadGeofenceEventRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ActiveClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigAccuracyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.LatLongRect;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource.UploadGeofenceEventUseCase;
import com.disney.wdpro.locationservices.location_regions.extensions.CircleExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.extensions.GeoPolygonExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.extensions.RegionDTOExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.geofence.DisneyGeofenceRequestIdentifiers;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import nx.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001aBQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J0\u0010*\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020#H\u0082@¢\u0006\u0004\b*\u0010+J+\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b1\u00102J8\u0010:\u001a\u00020\u001b2\b\u00103\u001a\u0004\u0018\u00010!2\u0006\u00105\u001a\u0002042\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u001f2\u0006\u00109\u001a\u000208H\u0082@¢\u0006\u0004\b:\u0010;J)\u0010@\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u0001002\u0006\u0010?\u001a\u00020#H\u0002¢\u0006\u0004\b@\u0010AJ$\u0010D\u001a\u00020\u001b2\u0012\u0010C\u001a\n\u0012\u0006\b\u0001\u0012\u0002080B\"\u000208H\u0082@¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u0004\u0018\u00010<2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ(\u0010M\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020,H\u0082@¢\u0006\u0004\bM\u0010NJ \u0010P\u001a\u00020O2\u0006\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010WR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010XR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010YR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010ZR\u0016\u0010?\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010[R\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001c\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00170\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010_\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "disneyLocationManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "regionsManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "remoteConfigManager", "Lnx/b;", "magicAccessAuthProvider", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadGeofenceEventUseCase;", "uploadGeofenceEventUseCase", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "disneyLocationFeatureFlags", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "enteredRegionsSavedPrefs", "Lcom/disney/wdpro/locationservices/location_core/data/storage/LastSavedGeofencePrefs;", "lastSavedGeofenceEventPrefs", "<init>", "(Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;Lnx/b;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadGeofenceEventUseCase;Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;Lcom/disney/wdpro/locationservices/location_core/data/storage/LastSavedGeofencePrefs;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "regionsContainingUser", "enteredRegions", "exitedRegions", C4Constants.LogDomain.DEFAULT, "onRegionEntryChange", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "destinationRegion", C4Constants.LogDomain.DEFAULT, "regions", "Landroid/location/Location;", "location", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "getUserRegionStatus", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;Ljava/util/List;Landroid/location/Location;)Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "configuration", "old", "new", "adjustToRegionStatusChange", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "parentRegionId", "getAllNestedRegions", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "getCurrentMonitoringPolicy", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;)Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "center", C4Constants.LogDomain.DEFAULT, "radius", C4Constants.LogDomain.DEFAULT, "transitionTypes", "Lcom/disney/wdpro/locationservices/location_regions/geofence/DisneyGeofenceRequestIdentifiers;", "requestId", "updateGeofence", "(Landroid/location/Location;FLjava/util/List;Lcom/disney/wdpro/locationservices/location_regions/geofence/DisneyGeofenceRequestIdentifiers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "config", "monitoringPolicy", "userRegionStatus", "pollForLocation", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;)V", C4Constants.LogDomain.DEFAULT, "geofenceIdentifiers", "removeGeofences", "([Lcom/disney/wdpro/locationservices/location_regions/geofence/DisneyGeofenceRequestIdentifiers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "getCurrentPowerConfiguration", "(Landroid/content/Context;)Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "eventTypeDTO", "regionId", "uploadGeofenceEventToServer", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "updateRegionStatus", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Landroid/location/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "Lnx/b;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadGeofenceEventUseCase;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "Lcom/disney/wdpro/locationservices/location_core/data/storage/LastSavedGeofencePrefs;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "currentRegions", "Ljava/util/List;", "destinationRegions", "currentMonitoringPolicy", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "UserRegionStatus", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDisneyUberRegionStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUberRegionStatusManager.kt\ncom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,576:1\n774#2:577\n865#2,2:578\n295#2,2:580\n774#2:582\n865#2,2:583\n1869#2,2:585\n1869#2,2:587\n774#2:589\n865#2,2:590\n774#2:592\n865#2,2:593\n1869#2,2:603\n1869#2,2:605\n2423#2,14:607\n1#3:595\n382#4,7:596\n11561#5:621\n11896#5,3:622\n*S KotlinDebug\n*F\n+ 1 DisneyUberRegionStatusManager.kt\ncom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager\n*L\n144#1:577\n144#1:578,2\n150#1:580,2\n154#1:582\n154#1:583,2\n190#1:585,2\n193#1:587,2\n227#1:589\n227#1:590,2\n241#1:592\n241#1:593,2\n430#1:603,2\n438#1:605,2\n455#1:607,14\n421#1:596,7\n546#1:621\n546#1:622,3\n*E\n"})
public final class DisneyUberRegionStatusManager implements DisneyRegionStatusManager {
    private ClientMonitoringPolicyDTO currentMonitoringPolicy;
    private List<RegionDTO> currentRegions;
    private List<RegionDTO> destinationRegions;
    private final DisneyLocationEventLogger disneyLocationEventLogger;
    private final DisneyLocationRegionFeatureFlags disneyLocationFeatureFlags;
    private final DisneyLocationManager disneyLocationManager;
    private final UsersEnteredRegionsSavedPrefs enteredRegionsSavedPrefs;
    private final LastSavedGeofencePrefs lastSavedGeofenceEventPrefs;
    private final b magicAccessAuthProvider;
    private final AvailableRegionsManager regionsManager;
    private final RemoteConfigManager remoteConfigManager;
    private final UploadGeofenceEventUseCase uploadGeofenceEventUseCase;
    private UserRegionStatus userRegionStatus;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getRegionsStatusMsg", C4Constants.LogDomain.DEFAULT, "OutsideDestinationGeofence", "WithinDestinationGeofence", "WithinDestination", "WithinDestinationInsideRegion", "NotMonitoring", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$NotMonitoring;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$OutsideDestinationGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$WithinDestination;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$WithinDestinationGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$WithinDestinationInsideRegion;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static abstract class UserRegionStatus {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$NotMonitoring;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class NotMonitoring extends UserRegionStatus {
            public static final NotMonitoring INSTANCE = new NotMonitoring();

            private NotMonitoring() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$OutsideDestinationGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "center", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "radius", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;F)V", "getCenter", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getRadius", "()F", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class OutsideDestinationGeofence extends UserRegionStatus {
            private final Coordinates center;
            private final float radius;

            public OutsideDestinationGeofence(Coordinates coordinates, float f) {
                super(null);
                this.center = coordinates;
                this.radius = f;
            }

            public static /* synthetic */ OutsideDestinationGeofence copy$default(OutsideDestinationGeofence outsideDestinationGeofence, Coordinates coordinates, float f, int i, Object obj) {
                if ((i & 1) != 0) {
                    coordinates = outsideDestinationGeofence.center;
                }
                if ((i & 2) != 0) {
                    f = outsideDestinationGeofence.radius;
                }
                return outsideDestinationGeofence.copy(coordinates, f);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Coordinates getCenter() {
                return this.center;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            public final OutsideDestinationGeofence copy(Coordinates center, float radius) {
                return new OutsideDestinationGeofence(center, radius);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OutsideDestinationGeofence)) {
                    return false;
                }
                OutsideDestinationGeofence outsideDestinationGeofence = (OutsideDestinationGeofence) other;
                return Intrinsics.areEqual(this.center, outsideDestinationGeofence.center) && Float.compare(this.radius, outsideDestinationGeofence.radius) == 0;
            }

            public final Coordinates getCenter() {
                return this.center;
            }

            public final float getRadius() {
                return this.radius;
            }

            public int hashCode() {
                Coordinates coordinates = this.center;
                return ((coordinates == null ? 0 : coordinates.hashCode()) * 31) + Float.hashCode(this.radius);
            }

            public String toString() {
                return "OutsideDestinationGeofence(center=" + this.center + ", radius=" + this.radius + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$WithinDestination;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "destinationRegion", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "center", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "radius", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;F)V", "getDestinationRegion", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getCenter", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getRadius", "()F", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class WithinDestination extends UserRegionStatus {
            private final Coordinates center;
            private final RegionDTO destinationRegion;
            private final float radius;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WithinDestination(RegionDTO regionDTO, Coordinates coordinates, float f) {
                super(null);
                Intrinsics.checkNotNullParameter(regionDTO, "destinationRegion");
                Intrinsics.checkNotNullParameter(coordinates, "center");
                this.destinationRegion = regionDTO;
                this.center = coordinates;
                this.radius = f;
            }

            public static /* synthetic */ WithinDestination copy$default(WithinDestination withinDestination, RegionDTO regionDTO, Coordinates coordinates, float f, int i, Object obj) {
                if ((i & 1) != 0) {
                    regionDTO = withinDestination.destinationRegion;
                }
                if ((i & 2) != 0) {
                    coordinates = withinDestination.center;
                }
                if ((i & 4) != 0) {
                    f = withinDestination.radius;
                }
                return withinDestination.copy(regionDTO, coordinates, f);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Coordinates getCenter() {
                return this.center;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            public final WithinDestination copy(RegionDTO destinationRegion, Coordinates center, float radius) {
                Intrinsics.checkNotNullParameter(destinationRegion, "destinationRegion");
                Intrinsics.checkNotNullParameter(center, "center");
                return new WithinDestination(destinationRegion, center, radius);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithinDestination)) {
                    return false;
                }
                WithinDestination withinDestination = (WithinDestination) other;
                return Intrinsics.areEqual(this.destinationRegion, withinDestination.destinationRegion) && Intrinsics.areEqual(this.center, withinDestination.center) && Float.compare(this.radius, withinDestination.radius) == 0;
            }

            public final Coordinates getCenter() {
                return this.center;
            }

            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            public final float getRadius() {
                return this.radius;
            }

            public int hashCode() {
                return (((this.destinationRegion.hashCode() * 31) + this.center.hashCode()) * 31) + Float.hashCode(this.radius);
            }

            public String toString() {
                return "WithinDestination(destinationRegion=" + this.destinationRegion + ", center=" + this.center + ", radius=" + this.radius + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$WithinDestinationGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "center", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "radius", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;F)V", "getCenter", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getRadius", "()F", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class WithinDestinationGeofence extends UserRegionStatus {
            private final Coordinates center;
            private final float radius;

            public WithinDestinationGeofence(Coordinates coordinates, float f) {
                super(null);
                this.center = coordinates;
                this.radius = f;
            }

            public static /* synthetic */ WithinDestinationGeofence copy$default(WithinDestinationGeofence withinDestinationGeofence, Coordinates coordinates, float f, int i, Object obj) {
                if ((i & 1) != 0) {
                    coordinates = withinDestinationGeofence.center;
                }
                if ((i & 2) != 0) {
                    f = withinDestinationGeofence.radius;
                }
                return withinDestinationGeofence.copy(coordinates, f);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Coordinates getCenter() {
                return this.center;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            public final WithinDestinationGeofence copy(Coordinates center, float radius) {
                return new WithinDestinationGeofence(center, radius);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithinDestinationGeofence)) {
                    return false;
                }
                WithinDestinationGeofence withinDestinationGeofence = (WithinDestinationGeofence) other;
                return Intrinsics.areEqual(this.center, withinDestinationGeofence.center) && Float.compare(this.radius, withinDestinationGeofence.radius) == 0;
            }

            public final Coordinates getCenter() {
                return this.center;
            }

            public final float getRadius() {
                return this.radius;
            }

            public int hashCode() {
                Coordinates coordinates = this.center;
                return ((coordinates == null ? 0 : coordinates.hashCode()) * 31) + Float.hashCode(this.radius);
            }

            public String toString() {
                return "WithinDestinationGeofence(center=" + this.center + ", radius=" + this.radius + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus$WithinDestinationInsideRegion;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager$UserRegionStatus;", "destinationRegion", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "insideRegions", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;Ljava/util/List;)V", "getDestinationRegion", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getInsideRegions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class WithinDestinationInsideRegion extends UserRegionStatus {
            private final RegionDTO destinationRegion;
            private final List<RegionDTO> insideRegions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WithinDestinationInsideRegion(RegionDTO regionDTO, List<RegionDTO> list) {
                super(null);
                Intrinsics.checkNotNullParameter(regionDTO, "destinationRegion");
                Intrinsics.checkNotNullParameter(list, "insideRegions");
                this.destinationRegion = regionDTO;
                this.insideRegions = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ WithinDestinationInsideRegion copy$default(WithinDestinationInsideRegion withinDestinationInsideRegion, RegionDTO regionDTO, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    regionDTO = withinDestinationInsideRegion.destinationRegion;
                }
                if ((i & 2) != 0) {
                    list = withinDestinationInsideRegion.insideRegions;
                }
                return withinDestinationInsideRegion.copy(regionDTO, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            public final List<RegionDTO> component2() {
                return this.insideRegions;
            }

            public final WithinDestinationInsideRegion copy(RegionDTO destinationRegion, List<RegionDTO> insideRegions) {
                Intrinsics.checkNotNullParameter(destinationRegion, "destinationRegion");
                Intrinsics.checkNotNullParameter(insideRegions, "insideRegions");
                return new WithinDestinationInsideRegion(destinationRegion, insideRegions);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithinDestinationInsideRegion)) {
                    return false;
                }
                WithinDestinationInsideRegion withinDestinationInsideRegion = (WithinDestinationInsideRegion) other;
                return Intrinsics.areEqual(this.destinationRegion, withinDestinationInsideRegion.destinationRegion) && Intrinsics.areEqual(this.insideRegions, withinDestinationInsideRegion.insideRegions);
            }

            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            public final List<RegionDTO> getInsideRegions() {
                return this.insideRegions;
            }

            public int hashCode() {
                return (this.destinationRegion.hashCode() * 31) + this.insideRegions.hashCode();
            }

            public String toString() {
                return "WithinDestinationInsideRegion(destinationRegion=" + this.destinationRegion + ", insideRegions=" + this.insideRegions + ")";
            }
        }

        public /* synthetic */ UserRegionStatus(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final String getRegionsStatusMsg() throws NoWhenBranchMatchedException {
            if (this instanceof WithinDestinationInsideRegion) {
                return "Inside";
            }
            if (this instanceof WithinDestinationGeofence) {
                return "Within Destination Geofence";
            }
            if (this instanceof WithinDestination) {
                return "Within Destination";
            }
            if (this instanceof OutsideDestinationGeofence) {
                return "Outside Destination Geofence";
            }
            if (this instanceof NotMonitoring) {
                return "Not Monitoring";
            }
            throw new NoWhenBranchMatchedException();
        }

        private UserRegionStatus() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClientConfigAccuracyDTO.values().length];
            try {
                iArr[ClientConfigAccuracyDTO.HIGH_ACCURACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClientConfigAccuracyDTO.NORMAL_ACCURACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClientConfigAccuracyDTO.LOW_ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$adjustToRegionStatusChange$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager", f = "DisneyUberRegionStatusManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11}, l = {293, NetworkConstant.HTTP_STATUS_CODE_NOT_MODIFIED, 314, 332, 335, 339, 354, 363, 378, 387, 392, 394}, m = "adjustToRegionStatusChange", n = {"configuration", "location", "old", "new", "context", "currentPowerConfig", "lastSavedGeofenceEvent", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "geofenceRadius", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "currentLocation", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "minDistanceToRegions", "distance", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "minDistanceToRegions", "distance", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "geofenceRadius", "configuration", "location", "old", "new", "context", "currentPowerConfig", "monitoringPolicy", "initialDestinationTransition", "enteredDestinationTransition", "exitedDestinationTransition", "geofenceRadius"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "F$0", "F$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "F$0", "F$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "F$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        float F$1;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyUberRegionStatusManager.this.adjustToRegionStatusChange(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$updateRegionStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager", f = "DisneyUberRegionStatusManager.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {130, 173}, m = "updateRegionStatus", n = {"configuration", "location", "configuration", "location", "allRegions", "regionsWithinDestination", "destinationRegion", "coordinatesData", "regionsContainingUser", "exitedRegions", "enteredRegions", "oldRegionStatus"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"}, v = 1)
    static final class C03611 extends ContinuationImpl {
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

        C03611(Continuation<? super C03611> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyUberRegionStatusManager.this.updateRegionStatus(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$uploadGeofenceEventToServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager", f = "DisneyUberRegionStatusManager.kt", i = {0, 0, 0, 0}, l = {560}, m = "uploadGeofenceEventToServer", n = {"configuration", "eventTypeDTO", "regionId", "userSwid"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C03621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03621(Continuation<? super C03621> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyUberRegionStatusManager.this.uploadGeofenceEventToServer(null, null, null, this);
        }
    }

    @Inject
    public DisneyUberRegionStatusManager(DisneyLocationManager disneyLocationManager, AvailableRegionsManager availableRegionsManager, RemoteConfigManager remoteConfigManager, b bVar, UploadGeofenceEventUseCase uploadGeofenceEventUseCase, DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags, DisneyLocationEventLogger disneyLocationEventLogger, UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, LastSavedGeofencePrefs lastSavedGeofencePrefs) {
        Intrinsics.checkNotNullParameter(disneyLocationManager, "disneyLocationManager");
        Intrinsics.checkNotNullParameter(availableRegionsManager, "regionsManager");
        Intrinsics.checkNotNullParameter(remoteConfigManager, "remoteConfigManager");
        Intrinsics.checkNotNullParameter(bVar, "magicAccessAuthProvider");
        Intrinsics.checkNotNullParameter(uploadGeofenceEventUseCase, "uploadGeofenceEventUseCase");
        Intrinsics.checkNotNullParameter(disneyLocationRegionFeatureFlags, "disneyLocationFeatureFlags");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        Intrinsics.checkNotNullParameter(usersEnteredRegionsSavedPrefs, "enteredRegionsSavedPrefs");
        Intrinsics.checkNotNullParameter(lastSavedGeofencePrefs, "lastSavedGeofenceEventPrefs");
        this.disneyLocationManager = disneyLocationManager;
        this.regionsManager = availableRegionsManager;
        this.remoteConfigManager = remoteConfigManager;
        this.magicAccessAuthProvider = bVar;
        this.uploadGeofenceEventUseCase = uploadGeofenceEventUseCase;
        this.disneyLocationFeatureFlags = disneyLocationRegionFeatureFlags;
        this.disneyLocationEventLogger = disneyLocationEventLogger;
        this.enteredRegionsSavedPrefs = usersEnteredRegionsSavedPrefs;
        this.lastSavedGeofenceEventPrefs = lastSavedGeofencePrefs;
        this.userRegionStatus = UserRegionStatus.NotMonitoring.INSTANCE;
        this.currentRegions = CollectionsKt.emptyList();
        this.destinationRegions = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0353 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0365  */
    /* JADX WARN: Code duplicated, block: B:109:0x0398  */
    /* JADX WARN: Code duplicated, block: B:111:0x039e  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:119:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:121:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:124:0x042d  */
    /* JADX WARN: Code duplicated, block: B:127:0x044c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0450  */
    /* JADX WARN: Code duplicated, block: B:131:0x0478 A[LOOP:1: B:129:0x0472->B:131:0x0478, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:135:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:138:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:139:0x04b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:141:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x0511  */
    /* JADX WARN: Code duplicated, block: B:147:0x0516  */
    /* JADX WARN: Code duplicated, block: B:149:0x051a  */
    /* JADX WARN: Code duplicated, block: B:152:0x054c  */
    /* JADX WARN: Code duplicated, block: B:155:0x055e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0560  */
    /* JADX WARN: Code duplicated, block: B:159:0x0588 A[LOOP:0: B:157:0x0582->B:159:0x0588, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:163:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:166:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:167:0x05c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:169:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:173:0x0618  */
    /* JADX WARN: Code duplicated, block: B:174:0x061d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0621  */
    /* JADX WARN: Code duplicated, block: B:179:0x0653  */
    /* JADX WARN: Code duplicated, block: B:181:0x065e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0666  */
    /* JADX WARN: Code duplicated, block: B:187:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:190:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:191:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:195:0x0716  */
    /* JADX WARN: Code duplicated, block: B:196:0x071a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0722  */
    /* JADX WARN: Code duplicated, block: B:201:0x0734  */
    /* JADX WARN: Code duplicated, block: B:204:0x073a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final Object adjustToRegionStatusChange(LocationRegionsConfiguration locationRegionsConfiguration, Location location, UserRegionStatus userRegionStatus, UserRegionStatus userRegionStatus2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        float f;
        Context context;
        ClientConfigThresholdDTO currentPowerConfiguration;
        float f2;
        Location location2;
        int i;
        LocationRegionsConfiguration locationRegionsConfiguration2;
        int i2;
        UserRegionStatus userRegionStatus3;
        int i3;
        ClientConfigThresholdDTO clientConfigThresholdDTO;
        Context context2;
        ClientMonitoringPolicyDTO currentMonitoringPolicy;
        DisneyGeofenceRequestIdentifiers[] disneyGeofenceRequestIdentifiersArr;
        Context context3;
        int i4;
        Location location3;
        LocationRegionsConfiguration locationRegionsConfiguration3;
        UserRegionStatus userRegionStatus4;
        UserRegionStatus userRegionStatus5;
        int i5;
        ClientConfigThresholdDTO clientConfigThresholdDTO2;
        int i6;
        DisneyGeofenceRequestIdentifiers[] disneyGeofenceRequestIdentifiersArr2;
        UserRegionStatus userRegionStatus6;
        Location location4;
        UserRegionStatus userRegionStatus7;
        Context context4;
        DisneyGeofenceRequestIdentifiers[] disneyGeofenceRequestIdentifiersArr3;
        UserRegionStatus userRegionStatus8;
        DisneyGeofenceRequestIdentifiers[] disneyGeofenceRequestIdentifiersArr4;
        UserRegionStatus userRegionStatus9;
        UserRegionStatus userRegionStatus10;
        Location location5;
        LocationRegionsConfiguration locationRegionsConfiguration4;
        int locationMovementMonitoringRadiusInMeters;
        float f3;
        List<Integer> listListOf;
        DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers;
        ClientConfigThresholdDTO clientConfigThresholdDTO3;
        ClientMonitoringPolicyDTO clientMonitoringPolicyDTO;
        UserRegionStatus userRegionStatus11;
        Location location6;
        Iterator<T> it;
        float fDistanceTo;
        Context context5;
        Float fBoxFloat;
        float fFloatValue;
        float locationMovementMonitoringRadiusInMeters2;
        List<Integer> listListOf2;
        DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers2;
        Iterator<T> it2;
        float fDistanceTo2;
        Float fBoxFloat2;
        float fFloatValue2;
        float locationMovementMonitoringRadiusInMeters3;
        List<Integer> listListOf3;
        Location location7;
        DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers3;
        int locationMovementMonitoringRadiusInMeters4;
        float f4;
        List<Integer> listListOf4;
        DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers4;
        Location location8;
        float f5;
        int i7;
        int i8;
        ClientMonitoringPolicyDTO clientMonitoringPolicyDTO2;
        int i9;
        Context context6;
        Coordinates center;
        Location location9;
        float radius;
        List<Integer> listListOf5;
        DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers5;
        DisneyUberRegionStatusManager disneyUberRegionStatusManager = this;
        UserRegionStatus userRegionStatus12 = userRegionStatus2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = disneyUberRegionStatusManager.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = disneyUberRegionStatusManager.new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                f = 0.8f;
                ResultKt.throwOnFailure(obj);
                context = locationRegionsConfiguration.getAppContext().get();
                if (context != null && (currentPowerConfiguration = disneyUberRegionStatusManager.getCurrentPowerConfiguration(context)) != null) {
                    boolean z = userRegionStatus instanceof UserRegionStatus.NotMonitoring;
                    int i11 = 0;
                    int i12 = ((z && (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion)) || (z && (userRegionStatus12 instanceof UserRegionStatus.WithinDestination)) || (z && (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence))) ? 1 : 0;
                    boolean z2 = userRegionStatus instanceof UserRegionStatus.OutsideDestinationGeofence;
                    int i13 = ((z2 && (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence)) || (z2 && (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion)) || (z2 && (userRegionStatus12 instanceof UserRegionStatus.WithinDestination))) ? 1 : 0;
                    if (((userRegionStatus instanceof UserRegionStatus.WithinDestinationGeofence) && (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence)) || (((userRegionStatus instanceof UserRegionStatus.WithinDestination) && (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence)) || ((userRegionStatus instanceof UserRegionStatus.WithinDestinationInsideRegion) && (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence)))) {
                        i11 = 1;
                    }
                    if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                        disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.clear();
                    }
                    if (i12 != 0) {
                        GeofenceEventData lastSavedGeofenceEventFor = disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.getLastSavedGeofenceEventFor(locationRegionsConfiguration.getParentRegionId());
                        GeofenceEventType eventType = lastSavedGeofenceEventFor != null ? lastSavedGeofenceEventFor.getEventType() : null;
                        f2 = BitmapDescriptorFactory.HUE_RED;
                        if (eventType == GeofenceEventType.ENTER) {
                            disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnResendEnterGeofenceEvent(locationRegionsConfiguration.getParentRegionId()));
                            int i14 = i13;
                            location2 = location;
                            i = i14;
                            clientConfigThresholdDTO = currentPowerConfiguration;
                            context2 = context;
                            locationRegionsConfiguration2 = locationRegionsConfiguration;
                            i2 = i11;
                            userRegionStatus3 = userRegionStatus;
                            i3 = i12;
                            currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                            if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy) && currentMonitoringPolicy != null) {
                                disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                                disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                            }
                            if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                                disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                anonymousClass2.L$1 = location2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus12;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                anonymousClass2.L$5 = clientConfigThresholdDTO;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i3;
                                anonymousClass2.I$1 = i;
                                anonymousClass2.I$2 = i2;
                                anonymousClass2.label = 4;
                                if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                                    userRegionStatus9 = userRegionStatus12;
                                    userRegionStatus10 = userRegionStatus3;
                                    location5 = location2;
                                    locationRegionsConfiguration4 = locationRegionsConfiguration2;
                                    if (currentMonitoringPolicy != null) {
                                        locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                    } else {
                                        locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                    }
                                    f3 = locationMovementMonitoringRadiusInMeters;
                                    listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                                    disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                                    anonymousClass2.L$3 = userRegionStatus9;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.F$0 = f3;
                                    anonymousClass2.label = 5;
                                    if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                        clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                        userRegionStatus11 = userRegionStatus9;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                                disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                anonymousClass2.L$1 = location2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus12;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                anonymousClass2.L$5 = clientConfigThresholdDTO;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i3;
                                anonymousClass2.I$1 = i;
                                anonymousClass2.I$2 = i2;
                                anonymousClass2.label = 6;
                                if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                                    userRegionStatus8 = userRegionStatus3;
                                    userRegionStatus5 = userRegionStatus12;
                                    location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                                    it = disneyUberRegionStatusManager.destinationRegions.iterator();
                                    if (it.hasNext()) {
                                        fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                                        while (it.hasNext()) {
                                            fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                            context2 = context2;
                                        }
                                        context5 = context2;
                                        fBoxFloat = Boxing.boxFloat(fDistanceTo);
                                    } else {
                                        context5 = context2;
                                        fBoxFloat = null;
                                    }
                                    if (fBoxFloat != null) {
                                        fFloatValue = fBoxFloat.floatValue();
                                    } else {
                                        fFloatValue = f2;
                                    }
                                    if (fFloatValue > f2) {
                                        locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                                    } else if (currentMonitoringPolicy != null) {
                                        locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                    } else {
                                        locationMovementMonitoringRadiusInMeters2 = 125.0f;
                                    }
                                    listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                                    disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                                    anonymousClass2.L$3 = userRegionStatus5;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.F$0 = fFloatValue;
                                    anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                                    anonymousClass2.label = 7;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                        clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                        userRegionStatus11 = userRegionStatus5;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else {
                                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                                    if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                                        disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = location2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                        anonymousClass2.L$3 = userRegionStatus12;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.label = 10;
                                        if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                            context3 = context2;
                                            i4 = i2;
                                            location3 = location2;
                                            locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                            userRegionStatus4 = userRegionStatus3;
                                            userRegionStatus5 = userRegionStatus12;
                                            i5 = i3;
                                            clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                            i6 = i;
                                            if (currentMonitoringPolicy != null) {
                                                locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                            } else {
                                                locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                            }
                                            f4 = locationMovementMonitoringRadiusInMeters4;
                                            listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                            disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                            anonymousClass2.L$1 = location3;
                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                            anonymousClass2.L$3 = userRegionStatus5;
                                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                            anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                            anonymousClass2.L$6 = currentMonitoringPolicy;
                                            anonymousClass2.I$0 = i5;
                                            anonymousClass2.I$1 = i6;
                                            anonymousClass2.I$2 = i4;
                                            anonymousClass2.F$0 = f4;
                                            anonymousClass2.label = 11;
                                            if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                                location8 = location3;
                                                f5 = f4;
                                                i7 = i4;
                                                i8 = i6;
                                                clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                                i9 = i5;
                                                context6 = context3;
                                                UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                                center = outsideDestinationGeofence.getCenter();
                                                if (center != null) {
                                                    location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                                } else {
                                                    location9 = null;
                                                }
                                                radius = outsideDestinationGeofence.getRadius();
                                                Location location10 = location8;
                                                listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                                disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location10);
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                anonymousClass2.L$3 = userRegionStatus5;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                                anonymousClass2.I$0 = i9;
                                                anonymousClass2.I$1 = i8;
                                                anonymousClass2.I$2 = i7;
                                                anonymousClass2.F$0 = f5;
                                                anonymousClass2.label = 12;
                                                disneyUberRegionStatusManager = this;
                                                if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                                    clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                                    clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                                    userRegionStatus11 = userRegionStatus5;
                                                    currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                                    clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                                    userRegionStatus12 = userRegionStatus11;
                                                }
                                            }
                                        }
                                    } else {
                                        if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                                        disneyUberRegionStatusManager.disneyLocationManager.stop();
                                    }
                                    if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                        disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                    }
                                    return Unit.INSTANCE;
                                }
                                disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                anonymousClass2.L$1 = location2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus12;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                anonymousClass2.L$5 = clientConfigThresholdDTO;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i3;
                                anonymousClass2.I$1 = i;
                                anonymousClass2.I$2 = i2;
                                anonymousClass2.label = 8;
                                if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                                    userRegionStatus6 = userRegionStatus12;
                                    location4 = location2;
                                    userRegionStatus7 = userRegionStatus3;
                                    context4 = context2;
                                    it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                                    if (it2.hasNext()) {
                                        fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                                        while (it2.hasNext()) {
                                            fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                                        }
                                        fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                                    } else {
                                        fBoxFloat2 = null;
                                    }
                                    if (fBoxFloat2 != null) {
                                        fFloatValue2 = fBoxFloat2.floatValue();
                                    } else {
                                        fFloatValue2 = f2;
                                    }
                                    if (fFloatValue2 > f2) {
                                        locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                                    } else if (currentMonitoringPolicy != null) {
                                        locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                    } else {
                                        locationMovementMonitoringRadiusInMeters3 = 125.0f;
                                    }
                                    listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                                    location7 = location4;
                                    disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                                    anonymousClass2.L$3 = userRegionStatus6;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.F$0 = fFloatValue2;
                                    anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                                    anonymousClass2.label = 9;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                        clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                        userRegionStatus11 = userRegionStatus6;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            GeofenceEventTypeDTO geofenceEventTypeDTO = GeofenceEventTypeDTO.ENTER;
                            String parentRegionId = locationRegionsConfiguration.getParentRegionId();
                            anonymousClass2.L$0 = locationRegionsConfiguration;
                            anonymousClass2.L$1 = location;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus);
                            anonymousClass2.L$3 = userRegionStatus12;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context);
                            anonymousClass2.L$5 = currentPowerConfiguration;
                            anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(lastSavedGeofenceEventFor);
                            anonymousClass2.I$0 = i12;
                            anonymousClass2.I$1 = i13;
                            anonymousClass2.I$2 = i11;
                            anonymousClass2.label = 1;
                            if (disneyUberRegionStatusManager.uploadGeofenceEventToServer(locationRegionsConfiguration, geofenceEventTypeDTO, parentRegionId, anonymousClass2) != coroutine_suspended) {
                                int i15 = i13;
                                location2 = location;
                                i = i15;
                                locationRegionsConfiguration2 = locationRegionsConfiguration;
                                i2 = i11;
                                userRegionStatus3 = userRegionStatus;
                                i3 = i12;
                                disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.saveGeofenceEvent(new GeofenceEventData(locationRegionsConfiguration2.getParentRegionId(), GeofenceEventType.ENTER));
                                Context context7 = context;
                                clientConfigThresholdDTO = currentPowerConfiguration;
                                context2 = context7;
                                currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                                if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                                    disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                                    disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                                }
                                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                                    disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 4;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus9 = userRegionStatus12;
                                        userRegionStatus10 = userRegionStatus3;
                                        location5 = location2;
                                        locationRegionsConfiguration4 = locationRegionsConfiguration2;
                                        if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                        }
                                        f3 = locationMovementMonitoringRadiusInMeters;
                                        listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                                        disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                                        anonymousClass2.L$3 = userRegionStatus9;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = f3;
                                        anonymousClass2.label = 5;
                                        if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus9;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                                    disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 6;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus8 = userRegionStatus3;
                                        userRegionStatus5 = userRegionStatus12;
                                        location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                                        it = disneyUberRegionStatusManager.destinationRegions.iterator();
                                        if (it.hasNext()) {
                                            context5 = context2;
                                            fBoxFloat = null;
                                        } else {
                                            fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                                            while (it.hasNext()) {
                                                fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                                context2 = context2;
                                            }
                                            context5 = context2;
                                            fBoxFloat = Boxing.boxFloat(fDistanceTo);
                                        }
                                        if (fBoxFloat != null) {
                                            fFloatValue = fBoxFloat.floatValue();
                                        } else {
                                            fFloatValue = f2;
                                        }
                                        if (fFloatValue > f2) {
                                            locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                                        } else if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters2 = 125.0f;
                                        }
                                        listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                                        disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                                        anonymousClass2.L$3 = userRegionStatus5;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = fFloatValue;
                                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                                        anonymousClass2.label = 7;
                                        disneyUberRegionStatusManager = this;
                                        if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus5;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                                        if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                                            disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                            anonymousClass2.L$1 = location2;
                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                            anonymousClass2.L$3 = userRegionStatus12;
                                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            anonymousClass2.L$5 = clientConfigThresholdDTO;
                                            anonymousClass2.L$6 = currentMonitoringPolicy;
                                            anonymousClass2.I$0 = i3;
                                            anonymousClass2.I$1 = i;
                                            anonymousClass2.I$2 = i2;
                                            anonymousClass2.label = 10;
                                            if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                                context3 = context2;
                                                i4 = i2;
                                                location3 = location2;
                                                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                                userRegionStatus4 = userRegionStatus3;
                                                userRegionStatus5 = userRegionStatus12;
                                                i5 = i3;
                                                clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                                i6 = i;
                                                if (currentMonitoringPolicy != null) {
                                                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                                } else {
                                                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                                }
                                                f4 = locationMovementMonitoringRadiusInMeters4;
                                                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                anonymousClass2.L$1 = location3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                anonymousClass2.L$3 = userRegionStatus5;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                                anonymousClass2.I$0 = i5;
                                                anonymousClass2.I$1 = i6;
                                                anonymousClass2.I$2 = i4;
                                                anonymousClass2.F$0 = f4;
                                                anonymousClass2.label = 11;
                                                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                                    location8 = location3;
                                                    f5 = f4;
                                                    i7 = i4;
                                                    i8 = i6;
                                                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                                    i9 = i5;
                                                    context6 = context3;
                                                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence2 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                                    center = outsideDestinationGeofence2.getCenter();
                                                    if (center != null) {
                                                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                                    } else {
                                                        location9 = null;
                                                    }
                                                    radius = outsideDestinationGeofence2.getRadius();
                                                    Location location11 = location8;
                                                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location11);
                                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                    anonymousClass2.L$3 = userRegionStatus5;
                                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                                    anonymousClass2.I$0 = i9;
                                                    anonymousClass2.I$1 = i8;
                                                    anonymousClass2.I$2 = i7;
                                                    anonymousClass2.F$0 = f5;
                                                    anonymousClass2.label = 12;
                                                    disneyUberRegionStatusManager = this;
                                                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                                        userRegionStatus11 = userRegionStatus5;
                                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                                        userRegionStatus12 = userRegionStatus11;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                                            disneyUberRegionStatusManager.disneyLocationManager.stop();
                                        }
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 8;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus6 = userRegionStatus12;
                                        location4 = location2;
                                        userRegionStatus7 = userRegionStatus3;
                                        context4 = context2;
                                        it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                                        if (it2.hasNext()) {
                                            fBoxFloat2 = null;
                                        } else {
                                            fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                                            while (it2.hasNext()) {
                                                fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                                            }
                                            fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                                        }
                                        if (fBoxFloat2 != null) {
                                            fFloatValue2 = fBoxFloat2.floatValue();
                                        } else {
                                            fFloatValue2 = f2;
                                        }
                                        if (fFloatValue2 > f2) {
                                            locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                                        } else if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters3 = 125.0f;
                                        }
                                        listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                                        location7 = location4;
                                        disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                                        anonymousClass2.L$3 = userRegionStatus6;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = fFloatValue2;
                                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                                        anonymousClass2.label = 9;
                                        disneyUberRegionStatusManager = this;
                                        if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus6;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        f2 = BitmapDescriptorFactory.HUE_RED;
                        if (i13 != 0) {
                            GeofenceEventTypeDTO geofenceEventTypeDTO2 = GeofenceEventTypeDTO.ENTER;
                            String parentRegionId2 = locationRegionsConfiguration.getParentRegionId();
                            anonymousClass2.L$0 = locationRegionsConfiguration;
                            anonymousClass2.L$1 = location;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus);
                            anonymousClass2.L$3 = userRegionStatus12;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context);
                            anonymousClass2.L$5 = currentPowerConfiguration;
                            anonymousClass2.I$0 = i12;
                            anonymousClass2.I$1 = i13;
                            anonymousClass2.I$2 = i11;
                            anonymousClass2.label = 2;
                            if (disneyUberRegionStatusManager.uploadGeofenceEventToServer(locationRegionsConfiguration, geofenceEventTypeDTO2, parentRegionId2, anonymousClass2) != coroutine_suspended) {
                                int i16 = i13;
                                location2 = location;
                                i = i16;
                                locationRegionsConfiguration2 = locationRegionsConfiguration;
                                i2 = i11;
                                userRegionStatus3 = userRegionStatus;
                                i3 = i12;
                                disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.saveGeofenceEvent(new GeofenceEventData(locationRegionsConfiguration2.getParentRegionId(), GeofenceEventType.ENTER));
                                Context context8 = context;
                                clientConfigThresholdDTO = currentPowerConfiguration;
                                context2 = context8;
                                currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                                if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                                    disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                                    disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                                }
                                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                                    disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 4;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus9 = userRegionStatus12;
                                        userRegionStatus10 = userRegionStatus3;
                                        location5 = location2;
                                        locationRegionsConfiguration4 = locationRegionsConfiguration2;
                                        if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                        }
                                        f3 = locationMovementMonitoringRadiusInMeters;
                                        listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                                        disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                                        anonymousClass2.L$3 = userRegionStatus9;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = f3;
                                        anonymousClass2.label = 5;
                                        if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus9;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                                    disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 6;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus8 = userRegionStatus3;
                                        userRegionStatus5 = userRegionStatus12;
                                        location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                                        it = disneyUberRegionStatusManager.destinationRegions.iterator();
                                        if (it.hasNext()) {
                                            context5 = context2;
                                            fBoxFloat = null;
                                        } else {
                                            fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                                            while (it.hasNext()) {
                                                fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                                context2 = context2;
                                            }
                                            context5 = context2;
                                            fBoxFloat = Boxing.boxFloat(fDistanceTo);
                                        }
                                        if (fBoxFloat != null) {
                                            fFloatValue = fBoxFloat.floatValue();
                                        } else {
                                            fFloatValue = f2;
                                        }
                                        if (fFloatValue > f2) {
                                            locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                                        } else if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters2 = 125.0f;
                                        }
                                        listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                                        disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                                        anonymousClass2.L$3 = userRegionStatus5;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = fFloatValue;
                                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                                        anonymousClass2.label = 7;
                                        disneyUberRegionStatusManager = this;
                                        if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus5;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                                        if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                                            disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                            anonymousClass2.L$1 = location2;
                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                            anonymousClass2.L$3 = userRegionStatus12;
                                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            anonymousClass2.L$5 = clientConfigThresholdDTO;
                                            anonymousClass2.L$6 = currentMonitoringPolicy;
                                            anonymousClass2.I$0 = i3;
                                            anonymousClass2.I$1 = i;
                                            anonymousClass2.I$2 = i2;
                                            anonymousClass2.label = 10;
                                            if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                                context3 = context2;
                                                i4 = i2;
                                                location3 = location2;
                                                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                                userRegionStatus4 = userRegionStatus3;
                                                userRegionStatus5 = userRegionStatus12;
                                                i5 = i3;
                                                clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                                i6 = i;
                                                if (currentMonitoringPolicy != null) {
                                                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                                } else {
                                                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                                }
                                                f4 = locationMovementMonitoringRadiusInMeters4;
                                                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                anonymousClass2.L$1 = location3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                anonymousClass2.L$3 = userRegionStatus5;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                                anonymousClass2.I$0 = i5;
                                                anonymousClass2.I$1 = i6;
                                                anonymousClass2.I$2 = i4;
                                                anonymousClass2.F$0 = f4;
                                                anonymousClass2.label = 11;
                                                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                                    location8 = location3;
                                                    f5 = f4;
                                                    i7 = i4;
                                                    i8 = i6;
                                                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                                    i9 = i5;
                                                    context6 = context3;
                                                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence3 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                                    center = outsideDestinationGeofence3.getCenter();
                                                    if (center != null) {
                                                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                                    } else {
                                                        location9 = null;
                                                    }
                                                    radius = outsideDestinationGeofence3.getRadius();
                                                    Location location12 = location8;
                                                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location12);
                                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                    anonymousClass2.L$3 = userRegionStatus5;
                                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                                    anonymousClass2.I$0 = i9;
                                                    anonymousClass2.I$1 = i8;
                                                    anonymousClass2.I$2 = i7;
                                                    anonymousClass2.F$0 = f5;
                                                    anonymousClass2.label = 12;
                                                    disneyUberRegionStatusManager = this;
                                                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                                        userRegionStatus11 = userRegionStatus5;
                                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                                        userRegionStatus12 = userRegionStatus11;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                                            disneyUberRegionStatusManager.disneyLocationManager.stop();
                                        }
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 8;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus6 = userRegionStatus12;
                                        location4 = location2;
                                        userRegionStatus7 = userRegionStatus3;
                                        context4 = context2;
                                        it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                                        if (it2.hasNext()) {
                                            fBoxFloat2 = null;
                                        } else {
                                            fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                                            while (it2.hasNext()) {
                                                fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                                            }
                                            fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                                        }
                                        if (fBoxFloat2 != null) {
                                            fFloatValue2 = fBoxFloat2.floatValue();
                                        } else {
                                            fFloatValue2 = f2;
                                        }
                                        if (fFloatValue2 > f2) {
                                            locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                                        } else if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters3 = 125.0f;
                                        }
                                        listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                                        location7 = location4;
                                        disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                                        anonymousClass2.L$3 = userRegionStatus6;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = fFloatValue2;
                                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                                        anonymousClass2.label = 9;
                                        disneyUberRegionStatusManager = this;
                                        if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus6;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        } else if (i11 != 0) {
                            GeofenceEventTypeDTO geofenceEventTypeDTO3 = GeofenceEventTypeDTO.EXIT;
                            String parentRegionId3 = locationRegionsConfiguration.getParentRegionId();
                            anonymousClass2.L$0 = locationRegionsConfiguration;
                            anonymousClass2.L$1 = location;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus);
                            anonymousClass2.L$3 = userRegionStatus12;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context);
                            anonymousClass2.L$5 = currentPowerConfiguration;
                            anonymousClass2.I$0 = i12;
                            anonymousClass2.I$1 = i13;
                            anonymousClass2.I$2 = i11;
                            anonymousClass2.label = 3;
                            if (disneyUberRegionStatusManager.uploadGeofenceEventToServer(locationRegionsConfiguration, geofenceEventTypeDTO3, parentRegionId3, anonymousClass2) != coroutine_suspended) {
                                int i17 = i13;
                                location2 = location;
                                i = i17;
                                locationRegionsConfiguration2 = locationRegionsConfiguration;
                                i2 = i11;
                                userRegionStatus3 = userRegionStatus;
                                i3 = i12;
                                disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.saveGeofenceEvent(new GeofenceEventData(locationRegionsConfiguration2.getParentRegionId(), GeofenceEventType.EXIT));
                                Context context9 = context;
                                clientConfigThresholdDTO = currentPowerConfiguration;
                                context2 = context9;
                                currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                                if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                                    disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                                    disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                                }
                                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                                    disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 4;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus9 = userRegionStatus12;
                                        userRegionStatus10 = userRegionStatus3;
                                        location5 = location2;
                                        locationRegionsConfiguration4 = locationRegionsConfiguration2;
                                        if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                        }
                                        f3 = locationMovementMonitoringRadiusInMeters;
                                        listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                                        disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                                        anonymousClass2.L$3 = userRegionStatus9;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = f3;
                                        anonymousClass2.label = 5;
                                        if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus9;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                                    disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 6;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus8 = userRegionStatus3;
                                        userRegionStatus5 = userRegionStatus12;
                                        location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                                        it = disneyUberRegionStatusManager.destinationRegions.iterator();
                                        if (it.hasNext()) {
                                            context5 = context2;
                                            fBoxFloat = null;
                                        } else {
                                            fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                                            while (it.hasNext()) {
                                                fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                                context2 = context2;
                                            }
                                            context5 = context2;
                                            fBoxFloat = Boxing.boxFloat(fDistanceTo);
                                        }
                                        if (fBoxFloat != null) {
                                            fFloatValue = fBoxFloat.floatValue();
                                        } else {
                                            fFloatValue = f2;
                                        }
                                        if (fFloatValue > f2) {
                                            locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                                        } else if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters2 = 125.0f;
                                        }
                                        listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                                        disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                                        anonymousClass2.L$3 = userRegionStatus5;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = fFloatValue;
                                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                                        anonymousClass2.label = 7;
                                        disneyUberRegionStatusManager = this;
                                        if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus5;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                                        if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                                            disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                            anonymousClass2.L$1 = location2;
                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                            anonymousClass2.L$3 = userRegionStatus12;
                                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            anonymousClass2.L$5 = clientConfigThresholdDTO;
                                            anonymousClass2.L$6 = currentMonitoringPolicy;
                                            anonymousClass2.I$0 = i3;
                                            anonymousClass2.I$1 = i;
                                            anonymousClass2.I$2 = i2;
                                            anonymousClass2.label = 10;
                                            if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                                context3 = context2;
                                                i4 = i2;
                                                location3 = location2;
                                                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                                userRegionStatus4 = userRegionStatus3;
                                                userRegionStatus5 = userRegionStatus12;
                                                i5 = i3;
                                                clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                                i6 = i;
                                                if (currentMonitoringPolicy != null) {
                                                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                                } else {
                                                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                                }
                                                f4 = locationMovementMonitoringRadiusInMeters4;
                                                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                anonymousClass2.L$1 = location3;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                anonymousClass2.L$3 = userRegionStatus5;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                                anonymousClass2.I$0 = i5;
                                                anonymousClass2.I$1 = i6;
                                                anonymousClass2.I$2 = i4;
                                                anonymousClass2.F$0 = f4;
                                                anonymousClass2.label = 11;
                                                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                                    location8 = location3;
                                                    f5 = f4;
                                                    i7 = i4;
                                                    i8 = i6;
                                                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                                    i9 = i5;
                                                    context6 = context3;
                                                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence4 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                                    center = outsideDestinationGeofence4.getCenter();
                                                    if (center != null) {
                                                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                                    } else {
                                                        location9 = null;
                                                    }
                                                    radius = outsideDestinationGeofence4.getRadius();
                                                    Location location13 = location8;
                                                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location13);
                                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                    anonymousClass2.L$3 = userRegionStatus5;
                                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                                    anonymousClass2.I$0 = i9;
                                                    anonymousClass2.I$1 = i8;
                                                    anonymousClass2.I$2 = i7;
                                                    anonymousClass2.F$0 = f5;
                                                    anonymousClass2.label = 12;
                                                    disneyUberRegionStatusManager = this;
                                                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                                        userRegionStatus11 = userRegionStatus5;
                                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                                        userRegionStatus12 = userRegionStatus11;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                                            disneyUberRegionStatusManager.disneyLocationManager.stop();
                                        }
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus12;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.label = 8;
                                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                                        userRegionStatus6 = userRegionStatus12;
                                        location4 = location2;
                                        userRegionStatus7 = userRegionStatus3;
                                        context4 = context2;
                                        it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                                        if (it2.hasNext()) {
                                            fBoxFloat2 = null;
                                        } else {
                                            fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                                            while (it2.hasNext()) {
                                                fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                                            }
                                            fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                                        }
                                        if (fBoxFloat2 != null) {
                                            fFloatValue2 = fBoxFloat2.floatValue();
                                        } else {
                                            fFloatValue2 = f2;
                                        }
                                        if (fFloatValue2 > f2) {
                                            locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                                        } else if (currentMonitoringPolicy != null) {
                                            locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                        } else {
                                            locationMovementMonitoringRadiusInMeters3 = 125.0f;
                                        }
                                        listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                                        location7 = location4;
                                        disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                                        anonymousClass2.L$3 = userRegionStatus6;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.F$0 = fFloatValue2;
                                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                                        anonymousClass2.label = 9;
                                        disneyUberRegionStatusManager = this;
                                        if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                            userRegionStatus11 = userRegionStatus6;
                                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                            userRegionStatus12 = userRegionStatus11;
                                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        } else {
                            int i18 = i13;
                            location2 = location;
                            i = i18;
                            clientConfigThresholdDTO = currentPowerConfiguration;
                            context2 = context;
                            locationRegionsConfiguration2 = locationRegionsConfiguration;
                            i2 = i11;
                            userRegionStatus3 = userRegionStatus;
                            i3 = i12;
                            currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                            if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                                disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                                disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                            }
                            if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                                disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                anonymousClass2.L$1 = location2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus12;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                anonymousClass2.L$5 = clientConfigThresholdDTO;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i3;
                                anonymousClass2.I$1 = i;
                                anonymousClass2.I$2 = i2;
                                anonymousClass2.label = 4;
                                if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                                    userRegionStatus9 = userRegionStatus12;
                                    userRegionStatus10 = userRegionStatus3;
                                    location5 = location2;
                                    locationRegionsConfiguration4 = locationRegionsConfiguration2;
                                    if (currentMonitoringPolicy != null) {
                                        locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                    } else {
                                        locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                    }
                                    f3 = locationMovementMonitoringRadiusInMeters;
                                    listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                                    disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                                    anonymousClass2.L$3 = userRegionStatus9;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.F$0 = f3;
                                    anonymousClass2.label = 5;
                                    if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                        clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                        userRegionStatus11 = userRegionStatus9;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                                disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                anonymousClass2.L$1 = location2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus12;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                anonymousClass2.L$5 = clientConfigThresholdDTO;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i3;
                                anonymousClass2.I$1 = i;
                                anonymousClass2.I$2 = i2;
                                anonymousClass2.label = 6;
                                if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                                    userRegionStatus8 = userRegionStatus3;
                                    userRegionStatus5 = userRegionStatus12;
                                    location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                                    it = disneyUberRegionStatusManager.destinationRegions.iterator();
                                    if (it.hasNext()) {
                                        context5 = context2;
                                        fBoxFloat = null;
                                    } else {
                                        fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                                        while (it.hasNext()) {
                                            fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                            context2 = context2;
                                        }
                                        context5 = context2;
                                        fBoxFloat = Boxing.boxFloat(fDistanceTo);
                                    }
                                    if (fBoxFloat != null) {
                                        fFloatValue = fBoxFloat.floatValue();
                                    } else {
                                        fFloatValue = f2;
                                    }
                                    if (fFloatValue > f2) {
                                        locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                                    } else if (currentMonitoringPolicy != null) {
                                        locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                    } else {
                                        locationMovementMonitoringRadiusInMeters2 = 125.0f;
                                    }
                                    listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                                    disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                                    anonymousClass2.L$3 = userRegionStatus5;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.F$0 = fFloatValue;
                                    anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                                    anonymousClass2.label = 7;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                        clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                        userRegionStatus11 = userRegionStatus5;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else {
                                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                                    if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                                        disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                        anonymousClass2.L$1 = location2;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                        anonymousClass2.L$3 = userRegionStatus12;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                                        anonymousClass2.L$6 = currentMonitoringPolicy;
                                        anonymousClass2.I$0 = i3;
                                        anonymousClass2.I$1 = i;
                                        anonymousClass2.I$2 = i2;
                                        anonymousClass2.label = 10;
                                        if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                            context3 = context2;
                                            i4 = i2;
                                            location3 = location2;
                                            locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                            userRegionStatus4 = userRegionStatus3;
                                            userRegionStatus5 = userRegionStatus12;
                                            i5 = i3;
                                            clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                            i6 = i;
                                            if (currentMonitoringPolicy != null) {
                                                locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                            } else {
                                                locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                            }
                                            f4 = locationMovementMonitoringRadiusInMeters4;
                                            listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                            disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                            anonymousClass2.L$1 = location3;
                                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                            anonymousClass2.L$3 = userRegionStatus5;
                                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                            anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                            anonymousClass2.L$6 = currentMonitoringPolicy;
                                            anonymousClass2.I$0 = i5;
                                            anonymousClass2.I$1 = i6;
                                            anonymousClass2.I$2 = i4;
                                            anonymousClass2.F$0 = f4;
                                            anonymousClass2.label = 11;
                                            if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                                location8 = location3;
                                                f5 = f4;
                                                i7 = i4;
                                                i8 = i6;
                                                clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                                i9 = i5;
                                                context6 = context3;
                                                UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence5 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                                center = outsideDestinationGeofence5.getCenter();
                                                if (center != null) {
                                                    location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                                } else {
                                                    location9 = null;
                                                }
                                                radius = outsideDestinationGeofence5.getRadius();
                                                Location location14 = location8;
                                                listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                                disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location14);
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                                anonymousClass2.L$3 = userRegionStatus5;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                                anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                                anonymousClass2.I$0 = i9;
                                                anonymousClass2.I$1 = i8;
                                                anonymousClass2.I$2 = i7;
                                                anonymousClass2.F$0 = f5;
                                                anonymousClass2.label = 12;
                                                disneyUberRegionStatusManager = this;
                                                if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                                    clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                                    clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                                    userRegionStatus11 = userRegionStatus5;
                                                    currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                                    clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                                    userRegionStatus12 = userRegionStatus11;
                                                }
                                            }
                                        }
                                    } else {
                                        if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                                        disneyUberRegionStatusManager.disneyLocationManager.stop();
                                    }
                                    if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                        disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                    }
                                    return Unit.INSTANCE;
                                }
                                disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                anonymousClass2.L$1 = location2;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus12;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                anonymousClass2.L$5 = clientConfigThresholdDTO;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i3;
                                anonymousClass2.I$1 = i;
                                anonymousClass2.I$2 = i2;
                                anonymousClass2.label = 8;
                                if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                                    userRegionStatus6 = userRegionStatus12;
                                    location4 = location2;
                                    userRegionStatus7 = userRegionStatus3;
                                    context4 = context2;
                                    it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                                    if (it2.hasNext()) {
                                        fBoxFloat2 = null;
                                    } else {
                                        fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                                        while (it2.hasNext()) {
                                            fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                                        }
                                        fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                                    }
                                    if (fBoxFloat2 != null) {
                                        fFloatValue2 = fBoxFloat2.floatValue();
                                    } else {
                                        fFloatValue2 = f2;
                                    }
                                    if (fFloatValue2 > f2) {
                                        locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                                    } else if (currentMonitoringPolicy != null) {
                                        locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                    } else {
                                        locationMovementMonitoringRadiusInMeters3 = 125.0f;
                                    }
                                    listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                                    location7 = location4;
                                    disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                                    anonymousClass2.L$3 = userRegionStatus6;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                                    anonymousClass2.L$6 = currentMonitoringPolicy;
                                    anonymousClass2.I$0 = i3;
                                    anonymousClass2.I$1 = i;
                                    anonymousClass2.I$2 = i2;
                                    anonymousClass2.F$0 = fFloatValue2;
                                    anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                                    anonymousClass2.label = 9;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                                        clientMonitoringPolicyDTO = currentMonitoringPolicy;
                                        userRegionStatus11 = userRegionStatus6;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                f = 0.8f;
                i2 = anonymousClass2.I$2;
                i = anonymousClass2.I$1;
                i3 = anonymousClass2.I$0;
                ClientConfigThresholdDTO clientConfigThresholdDTO4 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                context = (Context) anonymousClass2.L$4;
                UserRegionStatus userRegionStatus13 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus3 = (UserRegionStatus) anonymousClass2.L$2;
                location2 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration2 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                currentPowerConfiguration = clientConfigThresholdDTO4;
                userRegionStatus12 = userRegionStatus13;
                f2 = BitmapDescriptorFactory.HUE_RED;
                disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.saveGeofenceEvent(new GeofenceEventData(locationRegionsConfiguration2.getParentRegionId(), GeofenceEventType.ENTER));
                Context context10 = context;
                clientConfigThresholdDTO = currentPowerConfiguration;
                context2 = context10;
                currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                    disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                    disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                }
                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                    disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 4;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus9 = userRegionStatus12;
                        userRegionStatus10 = userRegionStatus3;
                        location5 = location2;
                        locationRegionsConfiguration4 = locationRegionsConfiguration2;
                        if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                        }
                        f3 = locationMovementMonitoringRadiusInMeters;
                        listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                        disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                        anonymousClass2.L$3 = userRegionStatus9;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = f3;
                        anonymousClass2.label = 5;
                        if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus9;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                    disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 6;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus8 = userRegionStatus3;
                        userRegionStatus5 = userRegionStatus12;
                        location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                        it = disneyUberRegionStatusManager.destinationRegions.iterator();
                        if (it.hasNext()) {
                            context5 = context2;
                            fBoxFloat = null;
                        } else {
                            fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                            while (it.hasNext()) {
                                fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                context2 = context2;
                            }
                            context5 = context2;
                            fBoxFloat = Boxing.boxFloat(fDistanceTo);
                        }
                        if (fBoxFloat != null) {
                            fFloatValue = fBoxFloat.floatValue();
                        } else {
                            fFloatValue = f2;
                        }
                        if (fFloatValue > f2) {
                            locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                        } else if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters2 = 125.0f;
                        }
                        listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                        disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                        anonymousClass2.L$3 = userRegionStatus5;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = fFloatValue;
                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                        anonymousClass2.label = 7;
                        disneyUberRegionStatusManager = this;
                        if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus5;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                        if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                            disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                            anonymousClass2.L$1 = location2;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                            anonymousClass2.L$3 = userRegionStatus12;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                            anonymousClass2.L$5 = clientConfigThresholdDTO;
                            anonymousClass2.L$6 = currentMonitoringPolicy;
                            anonymousClass2.I$0 = i3;
                            anonymousClass2.I$1 = i;
                            anonymousClass2.I$2 = i2;
                            anonymousClass2.label = 10;
                            if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                context3 = context2;
                                i4 = i2;
                                location3 = location2;
                                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                userRegionStatus4 = userRegionStatus3;
                                userRegionStatus5 = userRegionStatus12;
                                i5 = i3;
                                clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                i6 = i;
                                if (currentMonitoringPolicy != null) {
                                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                } else {
                                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                }
                                f4 = locationMovementMonitoringRadiusInMeters4;
                                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                anonymousClass2.L$1 = location3;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                anonymousClass2.L$3 = userRegionStatus5;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i5;
                                anonymousClass2.I$1 = i6;
                                anonymousClass2.I$2 = i4;
                                anonymousClass2.F$0 = f4;
                                anonymousClass2.label = 11;
                                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                    location8 = location3;
                                    f5 = f4;
                                    i7 = i4;
                                    i8 = i6;
                                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                    i9 = i5;
                                    context6 = context3;
                                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence6 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                    center = outsideDestinationGeofence6.getCenter();
                                    if (center != null) {
                                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                    } else {
                                        location9 = null;
                                    }
                                    radius = outsideDestinationGeofence6.getRadius();
                                    Location location15 = location8;
                                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location15);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                    anonymousClass2.L$3 = userRegionStatus5;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                    anonymousClass2.I$0 = i9;
                                    anonymousClass2.I$1 = i8;
                                    anonymousClass2.I$2 = i7;
                                    anonymousClass2.F$0 = f5;
                                    anonymousClass2.label = 12;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                        userRegionStatus11 = userRegionStatus5;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                    }
                                }
                            }
                        } else {
                            if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                            disneyUberRegionStatusManager.disneyLocationManager.stop();
                        }
                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                        }
                        return Unit.INSTANCE;
                    }
                    disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 8;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus6 = userRegionStatus12;
                        location4 = location2;
                        userRegionStatus7 = userRegionStatus3;
                        context4 = context2;
                        it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                        if (it2.hasNext()) {
                            fBoxFloat2 = null;
                        } else {
                            fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                            while (it2.hasNext()) {
                                fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                            }
                            fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                        }
                        if (fBoxFloat2 != null) {
                            fFloatValue2 = fBoxFloat2.floatValue();
                        } else {
                            fFloatValue2 = f2;
                        }
                        if (fFloatValue2 > f2) {
                            locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                        } else if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters3 = 125.0f;
                        }
                        listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                        location7 = location4;
                        disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                        anonymousClass2.L$3 = userRegionStatus6;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = fFloatValue2;
                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                        anonymousClass2.label = 9;
                        disneyUberRegionStatusManager = this;
                        if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus6;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                f = 0.8f;
                i2 = anonymousClass2.I$2;
                i = anonymousClass2.I$1;
                i3 = anonymousClass2.I$0;
                ClientConfigThresholdDTO clientConfigThresholdDTO5 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                context = (Context) anonymousClass2.L$4;
                UserRegionStatus userRegionStatus14 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus3 = (UserRegionStatus) anonymousClass2.L$2;
                location2 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration2 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                currentPowerConfiguration = clientConfigThresholdDTO5;
                userRegionStatus12 = userRegionStatus14;
                f2 = BitmapDescriptorFactory.HUE_RED;
                disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.saveGeofenceEvent(new GeofenceEventData(locationRegionsConfiguration2.getParentRegionId(), GeofenceEventType.ENTER));
                Context context11 = context;
                clientConfigThresholdDTO = currentPowerConfiguration;
                context2 = context11;
                currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                    disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                    disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                }
                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                    disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 4;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus9 = userRegionStatus12;
                        userRegionStatus10 = userRegionStatus3;
                        location5 = location2;
                        locationRegionsConfiguration4 = locationRegionsConfiguration2;
                        if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                        }
                        f3 = locationMovementMonitoringRadiusInMeters;
                        listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                        disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                        anonymousClass2.L$3 = userRegionStatus9;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = f3;
                        anonymousClass2.label = 5;
                        if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus9;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                    disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 6;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus8 = userRegionStatus3;
                        userRegionStatus5 = userRegionStatus12;
                        location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                        it = disneyUberRegionStatusManager.destinationRegions.iterator();
                        if (it.hasNext()) {
                            context5 = context2;
                            fBoxFloat = null;
                        } else {
                            fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                            while (it.hasNext()) {
                                fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                context2 = context2;
                            }
                            context5 = context2;
                            fBoxFloat = Boxing.boxFloat(fDistanceTo);
                        }
                        if (fBoxFloat != null) {
                            fFloatValue = fBoxFloat.floatValue();
                        } else {
                            fFloatValue = f2;
                        }
                        if (fFloatValue > f2) {
                            locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                        } else if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters2 = 125.0f;
                        }
                        listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                        disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                        anonymousClass2.L$3 = userRegionStatus5;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = fFloatValue;
                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                        anonymousClass2.label = 7;
                        disneyUberRegionStatusManager = this;
                        if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus5;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                        if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                            disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                            anonymousClass2.L$1 = location2;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                            anonymousClass2.L$3 = userRegionStatus12;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                            anonymousClass2.L$5 = clientConfigThresholdDTO;
                            anonymousClass2.L$6 = currentMonitoringPolicy;
                            anonymousClass2.I$0 = i3;
                            anonymousClass2.I$1 = i;
                            anonymousClass2.I$2 = i2;
                            anonymousClass2.label = 10;
                            if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                context3 = context2;
                                i4 = i2;
                                location3 = location2;
                                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                userRegionStatus4 = userRegionStatus3;
                                userRegionStatus5 = userRegionStatus12;
                                i5 = i3;
                                clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                i6 = i;
                                if (currentMonitoringPolicy != null) {
                                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                } else {
                                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                }
                                f4 = locationMovementMonitoringRadiusInMeters4;
                                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                anonymousClass2.L$1 = location3;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                anonymousClass2.L$3 = userRegionStatus5;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i5;
                                anonymousClass2.I$1 = i6;
                                anonymousClass2.I$2 = i4;
                                anonymousClass2.F$0 = f4;
                                anonymousClass2.label = 11;
                                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                    location8 = location3;
                                    f5 = f4;
                                    i7 = i4;
                                    i8 = i6;
                                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                    i9 = i5;
                                    context6 = context3;
                                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence7 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                    center = outsideDestinationGeofence7.getCenter();
                                    if (center != null) {
                                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                    } else {
                                        location9 = null;
                                    }
                                    radius = outsideDestinationGeofence7.getRadius();
                                    Location location16 = location8;
                                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location16);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                    anonymousClass2.L$3 = userRegionStatus5;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                    anonymousClass2.I$0 = i9;
                                    anonymousClass2.I$1 = i8;
                                    anonymousClass2.I$2 = i7;
                                    anonymousClass2.F$0 = f5;
                                    anonymousClass2.label = 12;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                        userRegionStatus11 = userRegionStatus5;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                    }
                                }
                            }
                        } else {
                            if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                            disneyUberRegionStatusManager.disneyLocationManager.stop();
                        }
                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                        }
                        return Unit.INSTANCE;
                    }
                    disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 8;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus6 = userRegionStatus12;
                        location4 = location2;
                        userRegionStatus7 = userRegionStatus3;
                        context4 = context2;
                        it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                        if (it2.hasNext()) {
                            fBoxFloat2 = null;
                        } else {
                            fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                            while (it2.hasNext()) {
                                fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                            }
                            fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                        }
                        if (fBoxFloat2 != null) {
                            fFloatValue2 = fBoxFloat2.floatValue();
                        } else {
                            fFloatValue2 = f2;
                        }
                        if (fFloatValue2 > f2) {
                            locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                        } else if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters3 = 125.0f;
                        }
                        listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                        location7 = location4;
                        disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                        anonymousClass2.L$3 = userRegionStatus6;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = fFloatValue2;
                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                        anonymousClass2.label = 9;
                        disneyUberRegionStatusManager = this;
                        if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus6;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                f = 0.8f;
                i2 = anonymousClass2.I$2;
                i = anonymousClass2.I$1;
                i3 = anonymousClass2.I$0;
                ClientConfigThresholdDTO clientConfigThresholdDTO6 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                context = (Context) anonymousClass2.L$4;
                UserRegionStatus userRegionStatus15 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus3 = (UserRegionStatus) anonymousClass2.L$2;
                location2 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration2 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                currentPowerConfiguration = clientConfigThresholdDTO6;
                userRegionStatus12 = userRegionStatus15;
                f2 = BitmapDescriptorFactory.HUE_RED;
                disneyUberRegionStatusManager.lastSavedGeofenceEventPrefs.saveGeofenceEvent(new GeofenceEventData(locationRegionsConfiguration2.getParentRegionId(), GeofenceEventType.EXIT));
                Context context12 = context;
                clientConfigThresholdDTO = currentPowerConfiguration;
                context2 = context12;
                currentMonitoringPolicy = disneyUberRegionStatusManager.getCurrentMonitoringPolicy(locationRegionsConfiguration2);
                if (!Intrinsics.areEqual(currentMonitoringPolicy, disneyUberRegionStatusManager.currentMonitoringPolicy)) {
                    disneyUberRegionStatusManager.currentMonitoringPolicy = currentMonitoringPolicy;
                    disneyUberRegionStatusManager.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnMonitoringPolicyChange(currentMonitoringPolicy));
                }
                if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationInsideRegion) {
                    disneyGeofenceRequestIdentifiersArr4 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 4;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr4, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus9 = userRegionStatus12;
                        userRegionStatus10 = userRegionStatus3;
                        location5 = location2;
                        locationRegionsConfiguration4 = locationRegionsConfiguration2;
                        if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                        }
                        f3 = locationMovementMonitoringRadiusInMeters;
                        listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                        disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                        anonymousClass2.L$3 = userRegionStatus9;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = f3;
                        anonymousClass2.label = 5;
                        if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus9;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else if (userRegionStatus12 instanceof UserRegionStatus.WithinDestination) {
                    disneyGeofenceRequestIdentifiersArr3 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS, DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 6;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr3, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus8 = userRegionStatus3;
                        userRegionStatus5 = userRegionStatus12;
                        location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                        it = disneyUberRegionStatusManager.destinationRegions.iterator();
                        if (it.hasNext()) {
                            context5 = context2;
                            fBoxFloat = null;
                        } else {
                            fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                            while (it.hasNext()) {
                                fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                                context2 = context2;
                            }
                            context5 = context2;
                            fBoxFloat = Boxing.boxFloat(fDistanceTo);
                        }
                        if (fBoxFloat != null) {
                            fFloatValue = fBoxFloat.floatValue();
                        } else {
                            fFloatValue = f2;
                        }
                        if (fFloatValue > f2) {
                            locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                        } else if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters2 = 125.0f;
                        }
                        listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                        disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                        anonymousClass2.L$3 = userRegionStatus5;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = fFloatValue;
                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                        anonymousClass2.label = 7;
                        disneyUberRegionStatusManager = this;
                        if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus5;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    if (userRegionStatus12 instanceof UserRegionStatus.WithinDestinationGeofence) {
                        if (userRegionStatus12 instanceof UserRegionStatus.OutsideDestinationGeofence) {
                            disneyGeofenceRequestIdentifiersArr = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_BOUNDS};
                            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                            anonymousClass2.L$1 = location2;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                            anonymousClass2.L$3 = userRegionStatus12;
                            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                            anonymousClass2.L$5 = clientConfigThresholdDTO;
                            anonymousClass2.L$6 = currentMonitoringPolicy;
                            anonymousClass2.I$0 = i3;
                            anonymousClass2.I$1 = i;
                            anonymousClass2.I$2 = i2;
                            anonymousClass2.label = 10;
                            if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr, anonymousClass2) != coroutine_suspended) {
                                context3 = context2;
                                i4 = i2;
                                location3 = location2;
                                locationRegionsConfiguration3 = locationRegionsConfiguration2;
                                userRegionStatus4 = userRegionStatus3;
                                userRegionStatus5 = userRegionStatus12;
                                i5 = i3;
                                clientConfigThresholdDTO2 = clientConfigThresholdDTO;
                                i6 = i;
                                if (currentMonitoringPolicy != null) {
                                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                                } else {
                                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                }
                                f4 = locationMovementMonitoringRadiusInMeters4;
                                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                anonymousClass2.L$1 = location3;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                anonymousClass2.L$3 = userRegionStatus5;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                anonymousClass2.L$6 = currentMonitoringPolicy;
                                anonymousClass2.I$0 = i5;
                                anonymousClass2.I$1 = i6;
                                anonymousClass2.I$2 = i4;
                                anonymousClass2.F$0 = f4;
                                anonymousClass2.label = 11;
                                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                                    location8 = location3;
                                    f5 = f4;
                                    i7 = i4;
                                    i8 = i6;
                                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                                    i9 = i5;
                                    context6 = context3;
                                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence8 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                                    center = outsideDestinationGeofence8.getCenter();
                                    if (center != null) {
                                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                                    } else {
                                        location9 = null;
                                    }
                                    radius = outsideDestinationGeofence8.getRadius();
                                    Location location17 = location8;
                                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location17);
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                                    anonymousClass2.L$3 = userRegionStatus5;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                                    anonymousClass2.I$0 = i9;
                                    anonymousClass2.I$1 = i8;
                                    anonymousClass2.I$2 = i7;
                                    anonymousClass2.F$0 = f5;
                                    anonymousClass2.label = 12;
                                    disneyUberRegionStatusManager = this;
                                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                                        userRegionStatus11 = userRegionStatus5;
                                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                                        userRegionStatus12 = userRegionStatus11;
                                    }
                                }
                            }
                        } else {
                            if (Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            disneyUberRegionStatusManager.enteredRegionsSavedPrefs.deleteSavedData();
                            disneyUberRegionStatusManager.disneyLocationManager.stop();
                        }
                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                        }
                        return Unit.INSTANCE;
                    }
                    disneyGeofenceRequestIdentifiersArr2 = new DisneyGeofenceRequestIdentifiers[]{DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE};
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                    anonymousClass2.L$1 = location2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                    anonymousClass2.L$3 = userRegionStatus12;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass2.L$5 = clientConfigThresholdDTO;
                    anonymousClass2.L$6 = currentMonitoringPolicy;
                    anonymousClass2.I$0 = i3;
                    anonymousClass2.I$1 = i;
                    anonymousClass2.I$2 = i2;
                    anonymousClass2.label = 8;
                    if (disneyUberRegionStatusManager.removeGeofences(disneyGeofenceRequestIdentifiersArr2, anonymousClass2) != coroutine_suspended) {
                        userRegionStatus6 = userRegionStatus12;
                        location4 = location2;
                        userRegionStatus7 = userRegionStatus3;
                        context4 = context2;
                        it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                        if (it2.hasNext()) {
                            fBoxFloat2 = null;
                        } else {
                            fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                            while (it2.hasNext()) {
                                fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                            }
                            fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                        }
                        if (fBoxFloat2 != null) {
                            fFloatValue2 = fBoxFloat2.floatValue();
                        } else {
                            fFloatValue2 = f2;
                        }
                        if (fFloatValue2 > f2) {
                            locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                        } else if (currentMonitoringPolicy != null) {
                            locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                        } else {
                            locationMovementMonitoringRadiusInMeters3 = 125.0f;
                        }
                        listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                        location7 = location4;
                        disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                        anonymousClass2.L$3 = userRegionStatus6;
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                        anonymousClass2.L$5 = clientConfigThresholdDTO;
                        anonymousClass2.L$6 = currentMonitoringPolicy;
                        anonymousClass2.I$0 = i3;
                        anonymousClass2.I$1 = i;
                        anonymousClass2.I$2 = i2;
                        anonymousClass2.F$0 = fFloatValue2;
                        anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                        anonymousClass2.label = 9;
                        disneyUberRegionStatusManager = this;
                        if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                            clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                            clientMonitoringPolicyDTO = currentMonitoringPolicy;
                            userRegionStatus11 = userRegionStatus6;
                            currentMonitoringPolicy = clientMonitoringPolicyDTO;
                            clientConfigThresholdDTO = clientConfigThresholdDTO3;
                            userRegionStatus12 = userRegionStatus11;
                            if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                                disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            case 4:
                i2 = anonymousClass2.I$2;
                i = anonymousClass2.I$1;
                i3 = anonymousClass2.I$0;
                ClientMonitoringPolicyDTO clientMonitoringPolicyDTO3 = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                clientConfigThresholdDTO = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                Context context13 = (Context) anonymousClass2.L$4;
                userRegionStatus9 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus10 = (UserRegionStatus) anonymousClass2.L$2;
                location5 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration4 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                context2 = context13;
                currentMonitoringPolicy = clientMonitoringPolicyDTO3;
                if (currentMonitoringPolicy != null) {
                    locationMovementMonitoringRadiusInMeters = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                } else {
                    locationMovementMonitoringRadiusInMeters = clientConfigThresholdDTO.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                }
                f3 = locationMovementMonitoringRadiusInMeters;
                listListOf = CollectionsKt.listOf(Boxing.boxInt(2));
                disneyGeofenceRequestIdentifiers = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location5);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus10);
                anonymousClass2.L$3 = userRegionStatus9;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                anonymousClass2.L$5 = clientConfigThresholdDTO;
                anonymousClass2.L$6 = currentMonitoringPolicy;
                anonymousClass2.I$0 = i3;
                anonymousClass2.I$1 = i;
                anonymousClass2.I$2 = i2;
                anonymousClass2.F$0 = f3;
                anonymousClass2.label = 5;
                if (disneyUberRegionStatusManager.updateGeofence(location5, f3, listListOf, disneyGeofenceRequestIdentifiers, anonymousClass2) != coroutine_suspended) {
                    clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                    clientMonitoringPolicyDTO = currentMonitoringPolicy;
                    userRegionStatus11 = userRegionStatus9;
                    currentMonitoringPolicy = clientMonitoringPolicyDTO;
                    clientConfigThresholdDTO = clientConfigThresholdDTO3;
                    userRegionStatus12 = userRegionStatus11;
                    if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                        disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 5:
            case 9:
            case 12:
                clientMonitoringPolicyDTO = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                clientConfigThresholdDTO3 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                userRegionStatus11 = (UserRegionStatus) anonymousClass2.L$3;
                ResultKt.throwOnFailure(obj);
                currentMonitoringPolicy = clientMonitoringPolicyDTO;
                clientConfigThresholdDTO = clientConfigThresholdDTO3;
                userRegionStatus12 = userRegionStatus11;
                if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                    disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                }
                return Unit.INSTANCE;
            case 6:
                f = 0.8f;
                i2 = anonymousClass2.I$2;
                i = anonymousClass2.I$1;
                i3 = anonymousClass2.I$0;
                ClientMonitoringPolicyDTO clientMonitoringPolicyDTO4 = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                clientConfigThresholdDTO = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                Context context14 = (Context) anonymousClass2.L$4;
                userRegionStatus5 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus8 = (UserRegionStatus) anonymousClass2.L$2;
                location2 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration2 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                context2 = context14;
                f2 = BitmapDescriptorFactory.HUE_RED;
                currentMonitoringPolicy = clientMonitoringPolicyDTO4;
                location6 = CoordinatesKt.toLocation(((UserRegionStatus.WithinDestination) userRegionStatus5).getCenter(), location2.getProvider());
                it = disneyUberRegionStatusManager.destinationRegions.iterator();
                if (it.hasNext()) {
                    context5 = context2;
                    fBoxFloat = null;
                } else {
                    fDistanceTo = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6);
                    while (it.hasNext()) {
                        fDistanceTo = Math.min(fDistanceTo, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it.next()).getGeoPolygon(), location2.getProvider()).getCenterPoint(), location2.getProvider()).distanceTo(location6));
                        context2 = context2;
                    }
                    context5 = context2;
                    fBoxFloat = Boxing.boxFloat(fDistanceTo);
                }
                if (fBoxFloat != null) {
                    fFloatValue = fBoxFloat.floatValue();
                } else {
                    fFloatValue = f2;
                }
                if (fFloatValue > f2) {
                    locationMovementMonitoringRadiusInMeters2 = fFloatValue;
                } else if (currentMonitoringPolicy != null) {
                    locationMovementMonitoringRadiusInMeters2 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                } else {
                    locationMovementMonitoringRadiusInMeters2 = 125.0f;
                }
                listListOf2 = CollectionsKt.listOf(Boxing.boxInt(2));
                disneyGeofenceRequestIdentifiers2 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus8);
                anonymousClass2.L$3 = userRegionStatus5;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                anonymousClass2.L$5 = clientConfigThresholdDTO;
                anonymousClass2.L$6 = currentMonitoringPolicy;
                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(location6);
                anonymousClass2.I$0 = i3;
                anonymousClass2.I$1 = i;
                anonymousClass2.I$2 = i2;
                anonymousClass2.F$0 = fFloatValue;
                anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters2;
                anonymousClass2.label = 7;
                disneyUberRegionStatusManager = this;
                if (disneyUberRegionStatusManager.updateGeofence(location6, locationMovementMonitoringRadiusInMeters2 * f, listListOf2, disneyGeofenceRequestIdentifiers2, anonymousClass2) != coroutine_suspended) {
                    clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                    clientMonitoringPolicyDTO = currentMonitoringPolicy;
                    userRegionStatus11 = userRegionStatus5;
                    currentMonitoringPolicy = clientMonitoringPolicyDTO;
                    clientConfigThresholdDTO = clientConfigThresholdDTO3;
                    userRegionStatus12 = userRegionStatus11;
                    if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                        disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 7:
                clientMonitoringPolicyDTO = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                clientConfigThresholdDTO3 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                userRegionStatus11 = (UserRegionStatus) anonymousClass2.L$3;
                ResultKt.throwOnFailure(obj);
                currentMonitoringPolicy = clientMonitoringPolicyDTO;
                clientConfigThresholdDTO = clientConfigThresholdDTO3;
                userRegionStatus12 = userRegionStatus11;
                if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                    disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                }
                return Unit.INSTANCE;
            case 8:
                i2 = anonymousClass2.I$2;
                i = anonymousClass2.I$1;
                i3 = anonymousClass2.I$0;
                ClientMonitoringPolicyDTO clientMonitoringPolicyDTO5 = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                clientConfigThresholdDTO = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                context4 = (Context) anonymousClass2.L$4;
                userRegionStatus6 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus7 = (UserRegionStatus) anonymousClass2.L$2;
                Location location18 = (Location) anonymousClass2.L$1;
                f = 0.8f;
                LocationRegionsConfiguration locationRegionsConfiguration5 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                currentMonitoringPolicy = clientMonitoringPolicyDTO5;
                location4 = location18;
                locationRegionsConfiguration2 = locationRegionsConfiguration5;
                f2 = BitmapDescriptorFactory.HUE_RED;
                it2 = disneyUberRegionStatusManager.destinationRegions.iterator();
                if (it2.hasNext()) {
                    fBoxFloat2 = null;
                } else {
                    fDistanceTo2 = CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4);
                    while (it2.hasNext()) {
                        fDistanceTo2 = Math.min(fDistanceTo2, CoordinatesKt.toLocation(GeoPolygonExtensionsKt.getBoundingCircle(((RegionDTO) it2.next()).getGeoPolygon(), location4.getProvider()).getCenterPoint(), location4.getProvider()).distanceTo(location4));
                    }
                    fBoxFloat2 = Boxing.boxFloat(fDistanceTo2);
                }
                if (fBoxFloat2 != null) {
                    fFloatValue2 = fBoxFloat2.floatValue();
                } else {
                    fFloatValue2 = f2;
                }
                if (fFloatValue2 > f2) {
                    locationMovementMonitoringRadiusInMeters3 = fFloatValue2;
                } else if (currentMonitoringPolicy != null) {
                    locationMovementMonitoringRadiusInMeters3 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                } else {
                    locationMovementMonitoringRadiusInMeters3 = 125.0f;
                }
                listListOf3 = CollectionsKt.listOf(Boxing.boxInt(2));
                location7 = location4;
                disneyGeofenceRequestIdentifiers3 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location7);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus7);
                anonymousClass2.L$3 = userRegionStatus6;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                anonymousClass2.L$5 = clientConfigThresholdDTO;
                anonymousClass2.L$6 = currentMonitoringPolicy;
                anonymousClass2.I$0 = i3;
                anonymousClass2.I$1 = i;
                anonymousClass2.I$2 = i2;
                anonymousClass2.F$0 = fFloatValue2;
                anonymousClass2.F$1 = locationMovementMonitoringRadiusInMeters3;
                anonymousClass2.label = 9;
                disneyUberRegionStatusManager = this;
                if (disneyUberRegionStatusManager.updateGeofence(location7, locationMovementMonitoringRadiusInMeters3 * f, listListOf3, disneyGeofenceRequestIdentifiers3, anonymousClass2) != coroutine_suspended) {
                    clientConfigThresholdDTO3 = clientConfigThresholdDTO;
                    clientMonitoringPolicyDTO = currentMonitoringPolicy;
                    userRegionStatus11 = userRegionStatus6;
                    currentMonitoringPolicy = clientMonitoringPolicyDTO;
                    clientConfigThresholdDTO = clientConfigThresholdDTO3;
                    userRegionStatus12 = userRegionStatus11;
                    if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                        disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 10:
                int i19 = anonymousClass2.I$2;
                int i20 = anonymousClass2.I$1;
                int i21 = anonymousClass2.I$0;
                ClientMonitoringPolicyDTO clientMonitoringPolicyDTO6 = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                ClientConfigThresholdDTO clientConfigThresholdDTO7 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                Context context15 = (Context) anonymousClass2.L$4;
                UserRegionStatus userRegionStatus16 = (UserRegionStatus) anonymousClass2.L$3;
                UserRegionStatus userRegionStatus17 = (UserRegionStatus) anonymousClass2.L$2;
                Location location19 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration3 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                i4 = i19;
                context3 = context15;
                userRegionStatus4 = userRegionStatus17;
                location3 = location19;
                currentMonitoringPolicy = clientMonitoringPolicyDTO6;
                userRegionStatus5 = userRegionStatus16;
                clientConfigThresholdDTO2 = clientConfigThresholdDTO7;
                i6 = i20;
                i5 = i21;
                if (currentMonitoringPolicy != null) {
                    locationMovementMonitoringRadiusInMeters4 = currentMonitoringPolicy.getLocationMovementMonitoringRadiusInMeters();
                } else {
                    locationMovementMonitoringRadiusInMeters4 = clientConfigThresholdDTO2.getOutOfRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                }
                f4 = locationMovementMonitoringRadiusInMeters4;
                listListOf4 = CollectionsKt.listOf(Boxing.boxInt(2));
                disneyGeofenceRequestIdentifiers4 = DisneyGeofenceRequestIdentifiers.MOVING_GEOFENCE;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                anonymousClass2.L$1 = location3;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                anonymousClass2.L$3 = userRegionStatus5;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                anonymousClass2.L$6 = currentMonitoringPolicy;
                anonymousClass2.I$0 = i5;
                anonymousClass2.I$1 = i6;
                anonymousClass2.I$2 = i4;
                anonymousClass2.F$0 = f4;
                anonymousClass2.label = 11;
                if (updateGeofence(location3, f4, listListOf4, disneyGeofenceRequestIdentifiers4, anonymousClass2) != coroutine_suspended) {
                    location8 = location3;
                    f5 = f4;
                    i7 = i4;
                    i8 = i6;
                    clientMonitoringPolicyDTO2 = currentMonitoringPolicy;
                    i9 = i5;
                    context6 = context3;
                    UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence9 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                    center = outsideDestinationGeofence9.getCenter();
                    if (center != null) {
                        location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                    } else {
                        location9 = null;
                    }
                    radius = outsideDestinationGeofence9.getRadius();
                    Location location110 = location8;
                    listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                    disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location110);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                    anonymousClass2.L$3 = userRegionStatus5;
                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                    anonymousClass2.L$5 = clientConfigThresholdDTO2;
                    anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                    anonymousClass2.I$0 = i9;
                    anonymousClass2.I$1 = i8;
                    anonymousClass2.I$2 = i7;
                    anonymousClass2.F$0 = f5;
                    anonymousClass2.label = 12;
                    disneyUberRegionStatusManager = this;
                    if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                        clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                        clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                        userRegionStatus11 = userRegionStatus5;
                        currentMonitoringPolicy = clientMonitoringPolicyDTO;
                        clientConfigThresholdDTO = clientConfigThresholdDTO3;
                        userRegionStatus12 = userRegionStatus11;
                        if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                            disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            case 11:
                f5 = anonymousClass2.F$0;
                i7 = anonymousClass2.I$2;
                i8 = anonymousClass2.I$1;
                i9 = anonymousClass2.I$0;
                clientMonitoringPolicyDTO2 = (ClientMonitoringPolicyDTO) anonymousClass2.L$6;
                ClientConfigThresholdDTO clientConfigThresholdDTO8 = (ClientConfigThresholdDTO) anonymousClass2.L$5;
                context6 = (Context) anonymousClass2.L$4;
                UserRegionStatus userRegionStatus18 = (UserRegionStatus) anonymousClass2.L$3;
                userRegionStatus4 = (UserRegionStatus) anonymousClass2.L$2;
                Location location20 = (Location) anonymousClass2.L$1;
                locationRegionsConfiguration3 = (LocationRegionsConfiguration) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                location8 = location20;
                userRegionStatus5 = userRegionStatus18;
                clientConfigThresholdDTO2 = clientConfigThresholdDTO8;
                UserRegionStatus.OutsideDestinationGeofence outsideDestinationGeofence10 = (UserRegionStatus.OutsideDestinationGeofence) userRegionStatus5;
                center = outsideDestinationGeofence10.getCenter();
                if (center != null) {
                    location9 = CoordinatesKt.toLocation(center, location8.getProvider());
                } else {
                    location9 = null;
                }
                radius = outsideDestinationGeofence10.getRadius();
                Location location111 = location8;
                listListOf5 = CollectionsKt.listOf(new Integer[]{Boxing.boxInt(1), Boxing.boxInt(2)});
                disneyGeofenceRequestIdentifiers5 = DisneyGeofenceRequestIdentifiers.DESTINATION_DISTANCE;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location111);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus4);
                anonymousClass2.L$3 = userRegionStatus5;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                anonymousClass2.L$5 = clientConfigThresholdDTO2;
                anonymousClass2.L$6 = clientMonitoringPolicyDTO2;
                anonymousClass2.I$0 = i9;
                anonymousClass2.I$1 = i8;
                anonymousClass2.I$2 = i7;
                anonymousClass2.F$0 = f5;
                anonymousClass2.label = 12;
                disneyUberRegionStatusManager = this;
                if (disneyUberRegionStatusManager.updateGeofence(location9, radius, listListOf5, disneyGeofenceRequestIdentifiers5, anonymousClass2) != coroutine_suspended) {
                    clientMonitoringPolicyDTO = clientMonitoringPolicyDTO2;
                    clientConfigThresholdDTO3 = clientConfigThresholdDTO2;
                    userRegionStatus11 = userRegionStatus5;
                    currentMonitoringPolicy = clientMonitoringPolicyDTO;
                    clientConfigThresholdDTO = clientConfigThresholdDTO3;
                    userRegionStatus12 = userRegionStatus11;
                    if (!Intrinsics.areEqual(userRegionStatus12, UserRegionStatus.NotMonitoring.INSTANCE)) {
                        disneyUberRegionStatusManager.pollForLocation(clientConfigThresholdDTO, currentMonitoringPolicy, userRegionStatus12);
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final List<RegionDTO> getAllNestedRegions(List<RegionDTO> regions, String parentRegionId) {
        HashMap map = new HashMap();
        for (RegionDTO regionDTO : regions) {
            for (String str : regionDTO.getParentRegionIds()) {
                Object arrayList = map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(str, arrayList);
                }
                ((List) arrayList).add(regionDTO);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        List<RegionDTO> list = (List) map.get(parentRegionId);
        if (list != null) {
            for (RegionDTO regionDTO2 : list) {
                if (linkedHashSet.add(regionDTO2.getRegionId())) {
                    arrayDeque.add(regionDTO2);
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            RegionDTO regionDTO3 = (RegionDTO) arrayDeque.removeLast();
            arrayList2.add(regionDTO3);
            List<RegionDTO> list2 = (List) map.get(regionDTO3.getRegionId());
            if (list2 != null) {
                for (RegionDTO regionDTO4 : list2) {
                    if (linkedHashSet.add(regionDTO4.getRegionId())) {
                        arrayDeque.add(regionDTO4);
                    }
                }
            }
        }
        return arrayList2;
    }

    private final ClientMonitoringPolicyDTO getCurrentMonitoringPolicy(LocationRegionsConfiguration configuration) {
        ClientConfigThresholdDTO currentPowerConfiguration;
        Object next;
        ClientMonitoringPolicyPrecisionDTO monitoringPolicyPrecision;
        Context context = configuration.getAppContext().get();
        if (context == null || (currentPowerConfiguration = getCurrentPowerConfiguration(context)) == null) {
            return null;
        }
        if (this.currentRegions.isEmpty()) {
            return this.remoteConfigManager.getOutOfRegionPolicy(currentPowerConfiguration);
        }
        Iterator<T> it = this.currentRegions.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                ClientMonitoringPolicyPrecisionDTO monitoringPolicyPrecision2 = ((RegionDTO) next).getMonitoringPolicyPrecision();
                do {
                    Object next2 = it.next();
                    ClientMonitoringPolicyPrecisionDTO monitoringPolicyPrecision3 = ((RegionDTO) next2).getMonitoringPolicyPrecision();
                    if (monitoringPolicyPrecision2.compareTo(monitoringPolicyPrecision3) > 0) {
                        next = next2;
                        monitoringPolicyPrecision2 = monitoringPolicyPrecision3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        RegionDTO regionDTO = (RegionDTO) next;
        if (regionDTO == null || (monitoringPolicyPrecision = regionDTO.getMonitoringPolicyPrecision()) == null) {
            return null;
        }
        if (monitoringPolicyPrecision == ClientMonitoringPolicyPrecisionDTO.CUSTOM) {
            ClientMonitoringPolicyDTO customMonitoringPolicy = regionDTO.getCustomMonitoringPolicy();
            if (customMonitoringPolicy != null) {
                return customMonitoringPolicy;
            }
            monitoringPolicyPrecision = regionDTO.getMonitoringPolicyPrecision();
        }
        return this.remoteConfigManager.getMonitoringPolicyForPrecision(currentPowerConfiguration, monitoringPolicyPrecision);
    }

    private final ClientConfigThresholdDTO getCurrentPowerConfiguration(Context context) {
        ActiveClientConfigThresholdDTO activeConfigThreshold = this.remoteConfigManager.getActiveConfigThreshold(BatteryInfoReceiver.INSTANCE.getBatteryLevel(context));
        if (activeConfigThreshold != null) {
            return activeConfigThreshold.getClientConfigThreshold();
        }
        return null;
    }

    private final UserRegionStatus getUserRegionStatus(RegionDTO destinationRegion, List<RegionDTO> regions, Location location) {
        ClientConfigDTO activeRemoteConfig = this.remoteConfigManager.getActiveRemoteConfig();
        if (activeRemoteConfig == null) {
            return null;
        }
        if (!activeRemoteConfig.getEnabled() || !this.disneyLocationFeatureFlags.isEnabled()) {
            return UserRegionStatus.NotMonitoring.INSTANCE;
        }
        LatLongRect boundingRect = RegionDTOExtensionsKt.getBoundingRect(regions);
        if (boundingRect == null) {
            return null;
        }
        Coordinates coordinates = new Coordinates(location.getLatitude(), location.getLongitude());
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnEnclosedRegionsBoundsUpdate(CoordinatesKt.toLocation(boundingRect.center(), location.getProvider()), boundingRect.transcribingRadius(location.getProvider())));
        Circle boundingCircle = GeoPolygonExtensionsKt.getBoundingCircle(destinationRegion.getGeoPolygon(), location.getProvider());
        Circle destinationGuestEntranceCircle = destinationRegion.getDestinationGuestEntranceCircle();
        if (!CircleExtensionsKt.contains(boundingCircle, location)) {
            if (destinationGuestEntranceCircle != null && CircleExtensionsKt.contains(destinationGuestEntranceCircle, location) && location.getAccuracy() < boundingCircle.getRadius()) {
                return new UserRegionStatus.WithinDestinationGeofence(boundingCircle.getCenterPoint(), (float) boundingCircle.getRadius());
            }
            GeoPointDTO guestEntrance = destinationRegion.getGuestEntrance();
            return new UserRegionStatus.OutsideDestinationGeofence(guestEntrance != null ? GeoPointDTOKt.toCoordinates(guestEntrance) : null, (float) destinationRegion.getDistance());
        }
        List<RegionDTO> list = regions;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            RegionDTO regionDTO = (RegionDTO) obj;
            if (regionDTO.getRegionLevel() == RegionLevelDTO.AREA || regionDTO.getRegionLevel() == RegionLevelDTO.LAND || regionDTO.getRegionLevel() == RegionLevelDTO.SUBLAND || regionDTO.getRegionLevel() == RegionLevelDTO.LOCATION || regionDTO.getRegionLevel() == RegionLevelDTO.SECTION || regionDTO.getRegionLevel() == RegionLevelDTO.ZONE) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty() && GeoPolygonExtensionsKt.contains(destinationRegion.getGeoPolygon(), new Coordinates(location.getLatitude(), location.getLongitude()))) {
            return new UserRegionStatus.WithinDestinationInsideRegion(destinationRegion, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((RegionDTO) obj2).getRegionLevel() == RegionLevelDTO.AREA) {
                arrayList2.add(obj2);
            }
        }
        Double dValueOf = Double.valueOf(RegionDTOExtensionsKt.getClosestDistanceToLocation(arrayList2, location));
        Double d = dValueOf.doubleValue() >= 0.0d ? dValueOf : null;
        return new UserRegionStatus.WithinDestination(destinationRegion, coordinates, (float) (d != null ? d.doubleValue() : 0.0d));
    }

    private final void onRegionEntryChange(Set<RegionDTO> regionsContainingUser, Set<RegionDTO> enteredRegions, Set<RegionDTO> exitedRegions) {
        for (RegionDTO regionDTO : exitedRegions) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnExitRegion(regionDTO.getRegionId(), regionDTO.getRegionName()));
        }
        for (RegionDTO regionDTO2 : enteredRegions) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnEnterRegion(regionDTO2.getRegionId(), regionDTO2.getRegionName()));
        }
        if (regionsContainingUser.isEmpty()) {
            this.enteredRegionsSavedPrefs.deleteSavedData();
        } else {
            this.enteredRegionsSavedPrefs.saveEnteredRegions(regionsContainingUser);
        }
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsChanged(enteredRegions, exitedRegions));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void pollForLocation(ClientConfigThresholdDTO config, ClientMonitoringPolicyDTO monitoringPolicy, UserRegionStatus userRegionStatus) throws NoWhenBranchMatchedException {
        LocationRequestAccuracy locationRequestAccuracy;
        if (userRegionStatus instanceof UserRegionStatus.WithinDestinationInsideRegion) {
            if (monitoringPolicy == null) {
                monitoringPolicy = config.getInRegionMonitoringPolicy();
            }
        } else if (userRegionStatus instanceof UserRegionStatus.WithinDestinationGeofence) {
            if (monitoringPolicy == null) {
                monitoringPolicy = config.getInRegionMonitoringPolicy();
            }
        } else if (userRegionStatus instanceof UserRegionStatus.WithinDestination) {
            if (monitoringPolicy == null) {
                monitoringPolicy = config.getInRegionMonitoringPolicy();
            }
        } else if (!(userRegionStatus instanceof UserRegionStatus.OutsideDestinationGeofence)) {
            if (!Intrinsics.areEqual(userRegionStatus, UserRegionStatus.NotMonitoring.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        } else if (monitoringPolicy == null) {
            monitoringPolicy = config.getOutOfRegionMonitoringPolicy();
        }
        long millis = TimeUnit.SECONDS.toMillis(monitoringPolicy.getLocationPollingFrequencyInSeconds());
        float fCoerceAtLeast = RangesKt.coerceAtLeast(monitoringPolicy.getLocationPollingDistanceFilterInMeters(), BitmapDescriptorFactory.HUE_RED);
        int i = WhenMappings.$EnumSwitchMapping$0[config.getDesiredAccuracy().ordinal()];
        if (i == 1) {
            locationRequestAccuracy = LocationRequestAccuracy.HIGH_ACCURACY;
        } else if (i == 2) {
            locationRequestAccuracy = LocationRequestAccuracy.NORMAL_ACCURACY;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            locationRequestAccuracy = LocationRequestAccuracy.LOW_ACCURACY;
        }
        if (millis <= 0) {
            this.disneyLocationManager.stopLocationPolling();
        } else {
            this.disneyLocationManager.start(new LocationRequestConfig(millis, fCoerceAtLeast, locationRequestAccuracy));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeGeofences(DisneyGeofenceRequestIdentifiers[] disneyGeofenceRequestIdentifiersArr, Continuation<? super Unit> continuation) {
        DisneyLocationManager disneyLocationManager = this.disneyLocationManager;
        ArrayList arrayList = new ArrayList(disneyGeofenceRequestIdentifiersArr.length);
        for (DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers : disneyGeofenceRequestIdentifiersArr) {
            arrayList.add(disneyGeofenceRequestIdentifiers.getId());
        }
        Object objRemoveAllGeofences = disneyLocationManager.removeAllGeofences(arrayList, continuation);
        return objRemoveAllGeofences == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveAllGeofences : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateGeofence(Location location, float f, List<Integer> list, DisneyGeofenceRequestIdentifiers disneyGeofenceRequestIdentifiers, Continuation<? super Unit> continuation) {
        if (location == null) {
            return Unit.INSTANCE;
        }
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnUpdateGeofence(disneyGeofenceRequestIdentifiers.getId(), location, f));
        Object objAddGeofences = this.disneyLocationManager.addGeofences(CollectionsKt.listOf(new DisneyGeofence(disneyGeofenceRequestIdentifiers.getId(), location.getLatitude(), location.getLongitude(), f, list)), continuation);
        return objAddGeofences == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddGeofences : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object uploadGeofenceEventToServer(LocationRegionsConfiguration locationRegionsConfiguration, GeofenceEventTypeDTO geofenceEventTypeDTO, String str, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C03621 c03621;
        GeofenceEventTypeDTO geofenceEventTypeDTO2;
        if (continuation instanceof C03621) {
            c03621 = (C03621) continuation;
            int i = c03621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03621.label = i - Integer.MIN_VALUE;
            } else {
                c03621 = new C03621(continuation);
            }
        } else {
            c03621 = new C03621(continuation);
        }
        Object objInvoke = c03621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03621.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            String guestSwid = this.magicAccessAuthProvider.getGuestSwid();
            if (guestSwid == null) {
                return Unit.INSTANCE;
            }
            UploadGeofenceEventUseCase uploadGeofenceEventUseCase = this.uploadGeofenceEventUseCase;
            UploadGeofenceEventRequestParams uploadGeofenceEventRequestParams = new UploadGeofenceEventRequestParams(new Date(), geofenceEventTypeDTO, str, guestSwid, GuestIDTypeDTO.SWID, locationRegionsConfiguration.getAppSource(), PlatformDTO.ANDROID, null, null, 384, null);
            c03621.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
            c03621.L$1 = geofenceEventTypeDTO;
            c03621.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c03621.L$3 = SpillingKt.nullOutSpilledVariable(guestSwid);
            c03621.label = 1;
            objInvoke = uploadGeofenceEventUseCase.invoke(uploadGeofenceEventRequestParams, c03621);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            geofenceEventTypeDTO2 = geofenceEventTypeDTO;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            geofenceEventTypeDTO2 = (GeofenceEventTypeDTO) c03621.L$1;
            ResultKt.throwOnFailure(objInvoke);
        }
        Result result = (Result) objInvoke;
        if (result instanceof Result.Success) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.SuccessUploadGeofenceEvent(geofenceEventTypeDTO2));
        } else {
            if (!(result instanceof Result.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            DisneyLocationEventLogger disneyLocationEventLogger = this.disneyLocationEventLogger;
            String message = ((Exception) ((Result.Error) result).getError()).getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            disneyLocationEventLogger.logEvent(new DisneyLocationEvent.FailedToUploadGeofenceEvent(message));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01c7, code lost:
    
        if (adjustToRegionStatusChange(r18, r2, r3, r4, r5) == r6) goto L54;
     */
    @Override // com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateRegionStatus(LocationRegionsConfiguration locationRegionsConfiguration, Location location, Continuation<? super Boolean> continuation) {
        Continuation<? super Unit> c03611;
        Object obj;
        Location location2;
        LocationRegionsConfiguration locationRegionsConfiguration2 = locationRegionsConfiguration;
        if (continuation instanceof C03611) {
            c03611 = (C03611) continuation;
            int i = c03611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03611.label = i - Integer.MIN_VALUE;
            } else {
                c03611 = new C03611(continuation);
            }
        } else {
            c03611 = new C03611(continuation);
        }
        Continuation<? super Unit> continuation2 = c03611;
        Object obj2 = continuation2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = continuation2.label;
        Object obj3 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            l0 l0VarB = g1.b();
            DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1 disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = new DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1(this, locationRegionsConfiguration2, null);
            continuation2.L$0 = locationRegionsConfiguration2;
            continuation2.L$1 = location;
            continuation2.label = 1;
            Object objG = i.g(l0VarB, disneyUberRegionStatusManager$updateRegionStatus$allRegions$1, continuation2);
            if (objG != coroutine_suspended) {
                obj = objG;
                location2 = location;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            Location location3 = (Location) continuation2.L$1;
            LocationRegionsConfiguration locationRegionsConfiguration3 = (LocationRegionsConfiguration) continuation2.L$0;
            ResultKt.throwOnFailure(obj2);
            location2 = location3;
            locationRegionsConfiguration2 = locationRegionsConfiguration3;
            obj = obj2;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Boxing.boxBoolean(!(this.userRegionStatus instanceof UserRegionStatus.NotMonitoring));
        List<RegionDTO> list = (List) obj;
        List<RegionDTO> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            List<RegionDTO> list3 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list3) {
                RegionDTO regionDTO = (RegionDTO) obj4;
                if (!Intrinsics.areEqual(regionDTO.getRegionId(), locationRegionsConfiguration2.getParentRegionId()) && regionDTO.getParentRegionIds().contains(locationRegionsConfiguration2.getParentRegionId())) {
                    arrayList.add(obj4);
                }
            }
            for (Object obj5 : list3) {
                if (Intrinsics.areEqual(((RegionDTO) obj5).getRegionId(), locationRegionsConfiguration2.getParentRegionId())) {
                    obj3 = obj5;
                    break;
                }
            }
            RegionDTO regionDTO2 = (RegionDTO) obj3;
            Coordinates coordinates = new Coordinates(location2.getLatitude(), location2.getLongitude());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj6 : list3) {
                if (GeoPolygonExtensionsKt.contains(((RegionDTO) obj6).getGeoPolygon(), coordinates)) {
                    arrayList2.add(obj6);
                }
            }
            Set<RegionDTO> setSubtract = CollectionsKt.subtract(this.currentRegions, arrayList2);
            Set<RegionDTO> setSubtract2 = CollectionsKt.subtract(arrayList2, this.currentRegions);
            onRegionEntryChange(CollectionsKt.toSet(arrayList2), setSubtract2, setSubtract);
            this.currentRegions = arrayList2;
            this.destinationRegions = getAllNestedRegions(list, locationRegionsConfiguration2.getParentRegionId());
            if (regionDTO2 != null) {
                UserRegionStatus userRegionStatus = this.userRegionStatus;
                UserRegionStatus userRegionStatus2 = getUserRegionStatus(regionDTO2, arrayList, location2);
                if (userRegionStatus2 == null) {
                    return Boxing.boxBoolean(false);
                }
                this.userRegionStatus = userRegionStatus2;
                LocationRegionsConfiguration locationRegionsConfiguration4 = locationRegionsConfiguration2;
                this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnRegionStatusChange(userRegionStatus.getRegionsStatusMsg(), this.userRegionStatus.getRegionsStatusMsg()));
                UserRegionStatus userRegionStatus3 = this.userRegionStatus;
                continuation2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                continuation2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                continuation2.L$2 = SpillingKt.nullOutSpilledVariable(list);
                continuation2.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                continuation2.L$4 = SpillingKt.nullOutSpilledVariable(regionDTO2);
                continuation2.L$5 = SpillingKt.nullOutSpilledVariable(coordinates);
                continuation2.L$6 = SpillingKt.nullOutSpilledVariable(arrayList2);
                continuation2.L$7 = SpillingKt.nullOutSpilledVariable(setSubtract);
                continuation2.L$8 = SpillingKt.nullOutSpilledVariable(setSubtract2);
                continuation2.L$9 = SpillingKt.nullOutSpilledVariable(userRegionStatus);
                continuation2.label = 2;
            }
        }
        return Boxing.boxBoolean(!(this.userRegionStatus instanceof UserRegionStatus.NotMonitoring));
    }
}
