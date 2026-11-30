package com.disney.wdpro.locationservices.location_regions.strategy;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.LocationRequestAccuracy;
import com.disney.wdpro.locationservices.location_core.LocationRequestConfig;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfoReceiver;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.commons.models.Circle;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.disney.wdpro.locationservices.location_regions.commons.models.CoordinatesKt;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeofenceEventTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestIDTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.PlatformDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.geofence_event.model.UploadGeofenceEventRequestParams;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ActiveClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigAccuracyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.LatLongRect;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource.UploadGeofenceEventUseCase;
import com.disney.wdpro.locationservices.location_regions.extensions.CircleExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.extensions.GeoPolygonExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.extensions.RegionDTOExtensionsKt;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 @2\u00020\u0001:\u0002?@BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J.\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010&J$\u0010'\u001a\u00020#2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001f0)H\u0002J&\u0010+\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00100J2\u00101\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u00010\u001b2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020/H\u0082@¢\u0006\u0002\u00108J\u0018\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010=\u001a\u00020>H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "disneyLocationManager", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "regionsManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "remoteConfigManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", "magicAccessAuthProvider", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "uploadGeofenceEventUseCase", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadGeofenceEventUseCase;", "disneyLocationFeatureFlags", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "enteredRegionsSavedPrefs", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;", "<init>", "(Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/input_resource/UploadGeofenceEventUseCase;Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;Lcom/disney/wdpro/locationservices/location_regions/data/storage/UsersEnteredRegionsSavedPrefs;)V", "userRegionStatus", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "updateRegionStatus", "", "configuration", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "location", "Landroid/location/Location;", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Landroid/location/Location;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserRegionStatus", "destinationRegion", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "regions", "", "adjustToRegionStatusChange", "", "old", "new", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRegionEntryChange", "enteredRegions", "", "exitedRegions", "uploadGeofenceEventToServer", "eventTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "regionId", "", "(Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGeofence", "center", "radius", "", "transitionType", "", "requestId", "(Landroid/location/Location;FILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollForLocation", "config", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "getCurrentPowerConfiguration", "context", "Landroid/content/Context;", "UserRegionStatus", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyClassicRegionStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyClassicRegionStatusManager.kt\ncom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,405:1\n774#2:406\n865#2,2:407\n295#2,2:409\n774#2:411\n865#2,2:412\n1869#2,2:414\n1869#2,2:416\n*S KotlinDebug\n*F\n+ 1 DisneyClassicRegionStatusManager.kt\ncom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager\n*L\n118#1:406\n118#1:407,2\n119#1:409,2\n166#1:411\n166#1:412,2\n298#1:414,2\n301#1:416,2\n*E\n"})
public final class DisneyClassicRegionStatusManager implements DisneyRegionStatusManager {

    @NotNull
    private static final String MOVING_GEOFENCE_ID = "com.disney.wdpro.locationservices.region";

    @NotNull
    private final DisneyLocationEventLogger disneyLocationEventLogger;

    @NotNull
    private final DisneyLocationRegionFeatureFlags disneyLocationFeatureFlags;

    @NotNull
    private final DisneyLocationManager disneyLocationManager;

    @NotNull
    private final UsersEnteredRegionsSavedPrefs enteredRegionsSavedPrefs;

    @NotNull
    private final DisneyMagicAccessAuthProvider magicAccessAuthProvider;

    @NotNull
    private final AvailableRegionsManager regionsManager;

    @NotNull
    private final RemoteConfigManager remoteConfigManager;

    @NotNull
    private final UploadGeofenceEventUseCase uploadGeofenceEventUseCase;

    @NotNull
    private UserRegionStatus userRegionStatus;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "", "<init>", "()V", "isWithinDestination", "", "isOutsideDestination", "getRegionsStatusMsg", "", "Outside", "WithinDestination", "Nearby", "Inside", "NotMonitoring", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$Inside;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$Nearby;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$NotMonitoring;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$Outside;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$WithinDestination;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UserRegionStatus {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$Inside;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "destinationRegion", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "insideRegions", "", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;Ljava/util/List;)V", "getDestinationRegion", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getInsideRegions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Inside extends UserRegionStatus {

            @NotNull
            private final RegionDTO destinationRegion;

            @NotNull
            private final List<RegionDTO> insideRegions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Inside(@NotNull RegionDTO regionDTO, @NotNull List<RegionDTO> list) {
                super(null);
                Intrinsics.checkNotNullParameter(regionDTO, "destinationRegion");
                Intrinsics.checkNotNullParameter(list, "insideRegions");
                this.destinationRegion = regionDTO;
                this.insideRegions = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Inside copy$default(Inside inside, RegionDTO regionDTO, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    regionDTO = inside.destinationRegion;
                }
                if ((i & 2) != 0) {
                    list = inside.insideRegions;
                }
                return inside.copy(regionDTO, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            @NotNull
            public final List<RegionDTO> component2() {
                return this.insideRegions;
            }

            @NotNull
            public final Inside copy(@NotNull RegionDTO destinationRegion, @NotNull List<RegionDTO> insideRegions) {
                Intrinsics.checkNotNullParameter(destinationRegion, "destinationRegion");
                Intrinsics.checkNotNullParameter(insideRegions, "insideRegions");
                return new Inside(destinationRegion, insideRegions);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Inside)) {
                    return false;
                }
                Inside inside = (Inside) other;
                return Intrinsics.areEqual(this.destinationRegion, inside.destinationRegion) && Intrinsics.areEqual(this.insideRegions, inside.insideRegions);
            }

            @NotNull
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            @NotNull
            public final List<RegionDTO> getInsideRegions() {
                return this.insideRegions;
            }

            public int hashCode() {
                return (this.destinationRegion.hashCode() * 31) + this.insideRegions.hashCode();
            }

            @NotNull
            public String toString() {
                return "Inside(destinationRegion=" + this.destinationRegion + ", insideRegions=" + this.insideRegions + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$Nearby;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "destinationRegion", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "distanceToClosestRegion", "", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;D)V", "getDestinationRegion", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getDistanceToClosestRegion", "()D", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Nearby extends UserRegionStatus {

            @NotNull
            private final RegionDTO destinationRegion;
            private final double distanceToClosestRegion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Nearby(@NotNull RegionDTO regionDTO, double d) {
                super(null);
                Intrinsics.checkNotNullParameter(regionDTO, "destinationRegion");
                this.destinationRegion = regionDTO;
                this.distanceToClosestRegion = d;
            }

            public static /* synthetic */ Nearby copy$default(Nearby nearby, RegionDTO regionDTO, double d, int i, Object obj) {
                if ((i & 1) != 0) {
                    regionDTO = nearby.destinationRegion;
                }
                if ((i & 2) != 0) {
                    d = nearby.distanceToClosestRegion;
                }
                return nearby.copy(regionDTO, d);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final double getDistanceToClosestRegion() {
                return this.distanceToClosestRegion;
            }

            @NotNull
            public final Nearby copy(@NotNull RegionDTO destinationRegion, double distanceToClosestRegion) {
                Intrinsics.checkNotNullParameter(destinationRegion, "destinationRegion");
                return new Nearby(destinationRegion, distanceToClosestRegion);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Nearby)) {
                    return false;
                }
                Nearby nearby = (Nearby) other;
                return Intrinsics.areEqual(this.destinationRegion, nearby.destinationRegion) && Double.compare(this.distanceToClosestRegion, nearby.distanceToClosestRegion) == 0;
            }

            @NotNull
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            public final double getDistanceToClosestRegion() {
                return this.distanceToClosestRegion;
            }

            public int hashCode() {
                return (this.destinationRegion.hashCode() * 31) + Double.hashCode(this.distanceToClosestRegion);
            }

            @NotNull
            public String toString() {
                return "Nearby(destinationRegion=" + this.destinationRegion + ", distanceToClosestRegion=" + this.distanceToClosestRegion + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$NotMonitoring;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotMonitoring extends UserRegionStatus {

            @NotNull
            public static final NotMonitoring INSTANCE = new NotMonitoring();

            private NotMonitoring() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$Outside;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "center", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "radius", "", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;F)V", "getCenter", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getRadius", "()F", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Outside extends UserRegionStatus {

            @Nullable
            private final Coordinates center;
            private final float radius;

            public Outside(@Nullable Coordinates coordinates, float f) {
                super(null);
                this.center = coordinates;
                this.radius = f;
            }

            public static /* synthetic */ Outside copy$default(Outside outside, Coordinates coordinates, float f, int i, Object obj) {
                if ((i & 1) != 0) {
                    coordinates = outside.center;
                }
                if ((i & 2) != 0) {
                    f = outside.radius;
                }
                return outside.copy(coordinates, f);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Coordinates getCenter() {
                return this.center;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            @NotNull
            public final Outside copy(@Nullable Coordinates center, float radius) {
                return new Outside(center, radius);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Outside)) {
                    return false;
                }
                Outside outside = (Outside) other;
                return Intrinsics.areEqual(this.center, outside.center) && Float.compare(this.radius, outside.radius) == 0;
            }

            @Nullable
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

            @NotNull
            public String toString() {
                return "Outside(center=" + this.center + ", radius=" + this.radius + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus$WithinDestination;", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyClassicRegionStatusManager$UserRegionStatus;", "destinationRegion", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "center", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "radius", "", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;F)V", "getDestinationRegion", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "getCenter", "()Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "getRadius", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WithinDestination extends UserRegionStatus {

            @NotNull
            private final Coordinates center;

            @NotNull
            private final RegionDTO destinationRegion;
            private final float radius;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WithinDestination(@NotNull RegionDTO regionDTO, @NotNull Coordinates coordinates, float f) {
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

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Coordinates getCenter() {
                return this.center;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            @NotNull
            public final WithinDestination copy(@NotNull RegionDTO destinationRegion, @NotNull Coordinates center, float radius) {
                Intrinsics.checkNotNullParameter(destinationRegion, "destinationRegion");
                Intrinsics.checkNotNullParameter(center, "center");
                return new WithinDestination(destinationRegion, center, radius);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WithinDestination)) {
                    return false;
                }
                WithinDestination withinDestination = (WithinDestination) other;
                return Intrinsics.areEqual(this.destinationRegion, withinDestination.destinationRegion) && Intrinsics.areEqual(this.center, withinDestination.center) && Float.compare(this.radius, withinDestination.radius) == 0;
            }

            @NotNull
            public final Coordinates getCenter() {
                return this.center;
            }

            @NotNull
            public final RegionDTO getDestinationRegion() {
                return this.destinationRegion;
            }

            public final float getRadius() {
                return this.radius;
            }

            public int hashCode() {
                return (((this.destinationRegion.hashCode() * 31) + this.center.hashCode()) * 31) + Float.hashCode(this.radius);
            }

            @NotNull
            public String toString() {
                return "WithinDestination(destinationRegion=" + this.destinationRegion + ", center=" + this.center + ", radius=" + this.radius + ")";
            }
        }

        public /* synthetic */ UserRegionStatus(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final String getRegionsStatusMsg() throws NoWhenBranchMatchedException {
            if (this instanceof Outside) {
                return "Outside";
            }
            if (this instanceof WithinDestination) {
                return "Within Destination";
            }
            if (!(this instanceof Nearby)) {
                if (this instanceof Inside) {
                    return "Inside";
                }
                if (this instanceof NotMonitoring) {
                    return "Not Monitoring";
                }
                throw new NoWhenBranchMatchedException();
            }
            double distanceToClosestRegion = ((Nearby) this).getDistanceToClosestRegion();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(distanceToClosestRegion)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return "closest region: " + str + "m";
        }

        public final boolean isOutsideDestination() {
            return this instanceof Outside;
        }

        public final boolean isWithinDestination() {
            return (this instanceof WithinDestination) || (this instanceof Nearby) || (this instanceof Inside);
        }

        private UserRegionStatus() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$adjustToRegionStatusChange$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager", f = "DisneyClassicRegionStatusManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED, OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED, OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED, OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED, OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED, OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED, OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED}, l = {199, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 221, 230, 231, 240, 241, 255, 261, 266, 271, 273, 283}, m = "adjustToRegionStatusChange", n = {"configuration", "location", "old", "new", "context", "currentPowerConfig", "geofenceRadius", "configuration", "location", "old", "new", "context", "currentPowerConfig", "exitedRegions", "configuration", "location", "old", "new", "context", "currentPowerConfig", "exitedRegions", "configuration", "location", "old", "new", "context", "currentPowerConfig", "exitedRegions", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "geofenceRadius", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig", "configuration", "location", "old", "new", "context", "currentPowerConfig"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyClassicRegionStatusManager.this.adjustToRegionStatusChange(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$updateRegionStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager", f = "DisneyClassicRegionStatusManager.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {104, 131}, m = "updateRegionStatus", n = {"configuration", "location", "configuration", "location", "allRegions", "regionsWithinDestination", "destinationRegion", "oldRegionStatus"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class C00931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00931(Continuation<? super C00931> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyClassicRegionStatusManager.this.updateRegionStatus(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$uploadGeofenceEventToServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager", f = "DisneyClassicRegionStatusManager.kt", i = {0, 0, 0, 0}, l = {320}, m = "uploadGeofenceEventToServer", n = {"configuration", "eventTypeDTO", "regionId", "userSwid"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C00941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisneyClassicRegionStatusManager.this.uploadGeofenceEventToServer(null, null, null, this);
        }
    }

    @Inject
    public DisneyClassicRegionStatusManager(@NotNull DisneyLocationManager disneyLocationManager, @NotNull AvailableRegionsManager availableRegionsManager, @NotNull RemoteConfigManager remoteConfigManager, @NotNull DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, @NotNull UploadGeofenceEventUseCase uploadGeofenceEventUseCase, @NotNull DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags, @NotNull DisneyLocationEventLogger disneyLocationEventLogger, @NotNull UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs) {
        Intrinsics.checkNotNullParameter(disneyLocationManager, "disneyLocationManager");
        Intrinsics.checkNotNullParameter(availableRegionsManager, "regionsManager");
        Intrinsics.checkNotNullParameter(remoteConfigManager, "remoteConfigManager");
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuthProvider, "magicAccessAuthProvider");
        Intrinsics.checkNotNullParameter(uploadGeofenceEventUseCase, "uploadGeofenceEventUseCase");
        Intrinsics.checkNotNullParameter(disneyLocationRegionFeatureFlags, "disneyLocationFeatureFlags");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        Intrinsics.checkNotNullParameter(usersEnteredRegionsSavedPrefs, "enteredRegionsSavedPrefs");
        this.disneyLocationManager = disneyLocationManager;
        this.regionsManager = availableRegionsManager;
        this.remoteConfigManager = remoteConfigManager;
        this.magicAccessAuthProvider = disneyMagicAccessAuthProvider;
        this.uploadGeofenceEventUseCase = uploadGeofenceEventUseCase;
        this.disneyLocationFeatureFlags = disneyLocationRegionFeatureFlags;
        this.disneyLocationEventLogger = disneyLocationEventLogger;
        this.enteredRegionsSavedPrefs = usersEnteredRegionsSavedPrefs;
        this.userRegionStatus = UserRegionStatus.NotMonitoring.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:103:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:143:0x0692  */
    /* JADX WARN: Code duplicated, block: B:86:0x0422  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x045e  */
    public final Object adjustToRegionStatusChange(LocationRegionsConfiguration locationRegionsConfiguration, Location location, UserRegionStatus userRegionStatus, UserRegionStatus userRegionStatus2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        ClientConfigThresholdDTO currentPowerConfiguration;
        UserRegionStatus userRegionStatus3;
        AnonymousClass1 anonymousClass2;
        Location location2;
        AnonymousClass1 anonymousClass3;
        Location location3;
        UserRegionStatus userRegionStatus4;
        ClientConfigThresholdDTO clientConfigThresholdDTO;
        LocationRegionsConfiguration locationRegionsConfiguration2;
        Context context;
        UserRegionStatus userRegionStatus5;
        UserRegionStatus userRegionStatus6;
        ClientConfigThresholdDTO clientConfigThresholdDTO2;
        UserRegionStatus userRegionStatus7;
        ClientConfigThresholdDTO clientConfigThresholdDTO3;
        UserRegionStatus userRegionStatus8;
        ClientConfigThresholdDTO clientConfigThresholdDTO4;
        LocationRegionsConfiguration locationRegionsConfiguration3;
        Context context2;
        UserRegionStatus userRegionStatus9;
        Context context3;
        ClientConfigThresholdDTO clientConfigThresholdDTO5;
        LocationRegionsConfiguration locationRegionsConfiguration4;
        UserRegionStatus userRegionStatus10;
        ClientConfigThresholdDTO clientConfigThresholdDTO6;
        UserRegionStatus userRegionStatus11;
        ClientConfigThresholdDTO clientConfigThresholdDTO7;
        UserRegionStatus userRegionStatus12;
        ClientConfigThresholdDTO clientConfigThresholdDTO8;
        UserRegionStatus userRegionStatus13;
        ClientConfigThresholdDTO clientConfigThresholdDTO9;
        float radius;
        UserRegionStatus userRegionStatus14;
        ClientConfigThresholdDTO clientConfigThresholdDTO10;
        Location location4;
        float radius2;
        UserRegionStatus userRegionStatus15;
        ClientConfigThresholdDTO clientConfigThresholdDTO11;
        Location location5;
        float radius3;
        UserRegionStatus userRegionStatus16;
        ClientConfigThresholdDTO clientConfigThresholdDTO12;
        UserRegionStatus userRegionStatus17 = userRegionStatus2;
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
        AnonymousClass1 anonymousClass4 = anonymousClass1;
        Object obj = anonymousClass4.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Location location6 = null;
        switch (anonymousClass4.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Context context4 = locationRegionsConfiguration.getAppContext().get();
                if (context4 != null && (currentPowerConfiguration = getCurrentPowerConfiguration(context4)) != null) {
                    boolean z = userRegionStatus instanceof UserRegionStatus.Inside;
                    if (z && (userRegionStatus17 instanceof UserRegionStatus.Inside)) {
                        UserRegionStatus.Inside inside = (UserRegionStatus.Inside) userRegionStatus;
                        UserRegionStatus.Inside inside2 = (UserRegionStatus.Inside) userRegionStatus17;
                        if (!Intrinsics.areEqual(inside.getInsideRegions(), inside2.getInsideRegions())) {
                            onRegionEntryChange(SetsKt.plus(CollectionsKt.subtract(inside2.getInsideRegions(), inside.getInsideRegions()), inside2.getDestinationRegion()), CollectionsKt.subtract(inside.getInsideRegions(), inside2.getInsideRegions()));
                        }
                        int locationMovementMonitoringRadiusInMeters = currentPowerConfiguration.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                        anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                        anonymousClass4.L$1 = SpillingKt.nullOutSpilledVariable(location);
                        anonymousClass4.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus);
                        anonymousClass4.L$3 = userRegionStatus17;
                        anonymousClass4.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                        anonymousClass4.L$5 = currentPowerConfiguration;
                        anonymousClass4.I$0 = locationMovementMonitoringRadiusInMeters;
                        anonymousClass4.label = 1;
                        if (updateGeofence$default(this, location, locationMovementMonitoringRadiusInMeters, 2, null, anonymousClass4, 8, null) != coroutine_suspended) {
                            userRegionStatus13 = userRegionStatus17;
                            clientConfigThresholdDTO9 = currentPowerConfiguration;
                            pollForLocation(clientConfigThresholdDTO9, userRegionStatus13);
                            anonymousClass3 = anonymousClass2;
                            return Unit.INSTANCE;
                        }
                    } else {
                        userRegionStatus3 = userRegionStatus;
                        if (z && (userRegionStatus17 instanceof UserRegionStatus.Nearby)) {
                            List<RegionDTO> insideRegions = ((UserRegionStatus.Inside) userRegionStatus3).getInsideRegions();
                            UserRegionStatus.Nearby nearby = (UserRegionStatus.Nearby) userRegionStatus17;
                            onRegionEntryChange(SetsKt.setOf(nearby.getDestinationRegion()), CollectionsKt.toSet(insideRegions));
                            float distanceToClosestRegion = 0.8f * ((float) nearby.getDistanceToClosestRegion());
                            anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                            anonymousClass4.L$1 = SpillingKt.nullOutSpilledVariable(location);
                            anonymousClass4.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                            anonymousClass4.L$3 = userRegionStatus17;
                            anonymousClass4.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                            anonymousClass4.L$5 = currentPowerConfiguration;
                            anonymousClass4.L$6 = SpillingKt.nullOutSpilledVariable(insideRegions);
                            anonymousClass4.label = 2;
                            if (updateGeofence$default(this, location, distanceToClosestRegion, 2, null, anonymousClass4, 8, null) != coroutine_suspended) {
                                userRegionStatus12 = userRegionStatus17;
                                clientConfigThresholdDTO8 = currentPowerConfiguration;
                                pollForLocation(clientConfigThresholdDTO8, userRegionStatus12);
                                anonymousClass3 = anonymousClass2;
                                return Unit.INSTANCE;
                            }
                        } else {
                            anonymousClass2 = anonymousClass4;
                            location2 = location;
                            if (z && (userRegionStatus17 instanceof UserRegionStatus.WithinDestination)) {
                                List<RegionDTO> insideRegions2 = ((UserRegionStatus.Inside) userRegionStatus3).getInsideRegions();
                                UserRegionStatus.WithinDestination withinDestination = (UserRegionStatus.WithinDestination) userRegionStatus17;
                                onRegionEntryChange(SetsKt.setOf(withinDestination.getDestinationRegion()), CollectionsKt.toSet(insideRegions2));
                                Location location7 = CoordinatesKt.toLocation(withinDestination.getCenter(), location2.getProvider());
                                float radius4 = withinDestination.getRadius();
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus17;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                anonymousClass2.L$5 = currentPowerConfiguration;
                                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(insideRegions2);
                                anonymousClass2.label = 3;
                                if (updateGeofence$default(this, location7, radius4, 3, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                    userRegionStatus11 = userRegionStatus17;
                                    clientConfigThresholdDTO7 = currentPowerConfiguration;
                                    pollForLocation(clientConfigThresholdDTO7, userRegionStatus11);
                                    anonymousClass3 = anonymousClass2;
                                    return Unit.INSTANCE;
                                }
                            } else if (z && (userRegionStatus17 instanceof UserRegionStatus.Outside)) {
                                List<RegionDTO> insideRegions3 = ((UserRegionStatus.Inside) userRegionStatus3).getInsideRegions();
                                onRegionEntryChange(SetsKt.emptySet(), CollectionsKt.toSet(insideRegions3));
                                UserRegionStatus.Outside outside = (UserRegionStatus.Outside) userRegionStatus17;
                                Coordinates center = outside.getCenter();
                                location6 = center != null ? CoordinatesKt.toLocation(center, location2.getProvider()) : null;
                                float radius5 = outside.getRadius();
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                anonymousClass2.L$3 = userRegionStatus17;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                anonymousClass2.L$5 = currentPowerConfiguration;
                                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(insideRegions3);
                                anonymousClass2.label = 4;
                                if (updateGeofence$default(this, location6, radius5, 3, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                    userRegionStatus10 = userRegionStatus17;
                                    clientConfigThresholdDTO6 = currentPowerConfiguration;
                                    pollForLocation(clientConfigThresholdDTO6, userRegionStatus10);
                                    anonymousClass3 = anonymousClass2;
                                    return Unit.INSTANCE;
                                }
                            } else {
                                boolean z2 = userRegionStatus3 instanceof UserRegionStatus.WithinDestination;
                                if (z2 && (userRegionStatus17 instanceof UserRegionStatus.Outside)) {
                                    UserRegionStatus.WithinDestination withinDestination2 = (UserRegionStatus.WithinDestination) userRegionStatus3;
                                    onRegionEntryChange(SetsKt.emptySet(), SetsKt.setOf(withinDestination2.getDestinationRegion()));
                                    GeofenceEventTypeDTO geofenceEventTypeDTO = GeofenceEventTypeDTO.EXIT;
                                    String regionId = withinDestination2.getDestinationRegion().getRegionId();
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus17;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                    anonymousClass2.L$5 = currentPowerConfiguration;
                                    anonymousClass2.label = 5;
                                    if (uploadGeofenceEventToServer(locationRegionsConfiguration, geofenceEventTypeDTO, regionId, anonymousClass2) != coroutine_suspended) {
                                        context3 = context4;
                                        clientConfigThresholdDTO5 = currentPowerConfiguration;
                                        locationRegionsConfiguration4 = locationRegionsConfiguration;
                                        UserRegionStatus.Outside outside2 = (UserRegionStatus.Outside) userRegionStatus17;
                                        Coordinates center2 = outside2.getCenter();
                                        location6 = center2 != null ? CoordinatesKt.toLocation(center2, location2.getProvider()) : null;
                                        radius = outside2.getRadius();
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                        anonymousClass2.L$3 = userRegionStatus17;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                                        anonymousClass2.L$5 = clientConfigThresholdDTO5;
                                        anonymousClass2.label = 6;
                                        if (updateGeofence$default(this, location6, radius, 3, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                            userRegionStatus14 = userRegionStatus17;
                                            clientConfigThresholdDTO10 = clientConfigThresholdDTO5;
                                            pollForLocation(clientConfigThresholdDTO10, userRegionStatus14);
                                            anonymousClass3 = anonymousClass2;
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    boolean z3 = userRegionStatus3 instanceof UserRegionStatus.Outside;
                                    if (!z3 || !(userRegionStatus17 instanceof UserRegionStatus.WithinDestination)) {
                                        if ((!z2 || !(userRegionStatus17 instanceof UserRegionStatus.WithinDestination)) && (!z3 || !(userRegionStatus17 instanceof UserRegionStatus.Outside))) {
                                            if ((userRegionStatus3 instanceof UserRegionStatus.Nearby) && (userRegionStatus17 instanceof UserRegionStatus.Nearby)) {
                                                float distanceToClosestRegion2 = 0.8f * ((float) ((UserRegionStatus.Nearby) userRegionStatus17).getDistanceToClosestRegion());
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                                anonymousClass2.L$3 = userRegionStatus17;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                                anonymousClass2.L$5 = currentPowerConfiguration;
                                                anonymousClass2.label = 9;
                                                if (updateGeofence$default(this, location2, distanceToClosestRegion2, 2, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                                    userRegionStatus8 = userRegionStatus17;
                                                    clientConfigThresholdDTO4 = currentPowerConfiguration;
                                                    pollForLocation(clientConfigThresholdDTO4, userRegionStatus8);
                                                }
                                            } else if (userRegionStatus17 instanceof UserRegionStatus.Inside) {
                                                UserRegionStatus.Inside inside3 = (UserRegionStatus.Inside) userRegionStatus17;
                                                onRegionEntryChange(SetsKt.plus(SetsKt.setOf(inside3.getDestinationRegion()), inside3.getInsideRegions()), SetsKt.emptySet());
                                                int locationMovementMonitoringRadiusInMeters2 = currentPowerConfiguration.getInRegionMonitoringPolicy().getLocationMovementMonitoringRadiusInMeters();
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location);
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                                anonymousClass2.L$3 = userRegionStatus17;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                                anonymousClass2.L$5 = currentPowerConfiguration;
                                                anonymousClass2.I$0 = locationMovementMonitoringRadiusInMeters2;
                                                anonymousClass2.label = 10;
                                                if (updateGeofence$default(this, location, locationMovementMonitoringRadiusInMeters2, 2, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                                    userRegionStatus7 = userRegionStatus17;
                                                    clientConfigThresholdDTO3 = currentPowerConfiguration;
                                                    pollForLocation(clientConfigThresholdDTO3, userRegionStatus7);
                                                }
                                            } else if (userRegionStatus17 instanceof UserRegionStatus.Nearby) {
                                                UserRegionStatus.Nearby nearby2 = (UserRegionStatus.Nearby) userRegionStatus17;
                                                onRegionEntryChange(SetsKt.setOf(nearby2.getDestinationRegion()), SetsKt.emptySet());
                                                float distanceToClosestRegion3 = 0.8f * ((float) nearby2.getDistanceToClosestRegion());
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location);
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                                anonymousClass2.L$3 = userRegionStatus17;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                                anonymousClass2.L$5 = currentPowerConfiguration;
                                                anonymousClass2.label = 11;
                                                if (updateGeofence$default(this, location, distanceToClosestRegion3, 2, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                                    userRegionStatus6 = userRegionStatus17;
                                                    clientConfigThresholdDTO2 = currentPowerConfiguration;
                                                    pollForLocation(clientConfigThresholdDTO2, userRegionStatus6);
                                                }
                                            } else {
                                                location3 = location;
                                                if (userRegionStatus17 instanceof UserRegionStatus.WithinDestination) {
                                                    UserRegionStatus.WithinDestination withinDestination3 = (UserRegionStatus.WithinDestination) userRegionStatus17;
                                                    onRegionEntryChange(SetsKt.setOf(withinDestination3.getDestinationRegion()), SetsKt.emptySet());
                                                    GeofenceEventTypeDTO geofenceEventTypeDTO2 = GeofenceEventTypeDTO.ENTER;
                                                    String regionId2 = withinDestination3.getDestinationRegion().getRegionId();
                                                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                                    anonymousClass3.L$1 = location3;
                                                    anonymousClass3.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                                    anonymousClass3.L$3 = userRegionStatus17;
                                                    anonymousClass3.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                                    anonymousClass3.L$5 = currentPowerConfiguration;
                                                    anonymousClass3.label = 12;
                                                    if (uploadGeofenceEventToServer(locationRegionsConfiguration, geofenceEventTypeDTO2, regionId2, anonymousClass3) != coroutine_suspended) {
                                                        anonymousClass3 = anonymousClass2;
                                                        locationRegionsConfiguration2 = locationRegionsConfiguration;
                                                        context = context4;
                                                        userRegionStatus5 = userRegionStatus3;
                                                        UserRegionStatus.WithinDestination withinDestination4 = (UserRegionStatus.WithinDestination) userRegionStatus17;
                                                        location5 = CoordinatesKt.toLocation(withinDestination4.getCenter(), location3.getProvider());
                                                        radius3 = withinDestination4.getRadius();
                                                        anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                                                        anonymousClass3.L$1 = SpillingKt.nullOutSpilledVariable(location3);
                                                        anonymousClass3.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus5);
                                                        anonymousClass3.L$3 = userRegionStatus17;
                                                        anonymousClass3.L$4 = SpillingKt.nullOutSpilledVariable(context);
                                                        anonymousClass3.L$5 = currentPowerConfiguration;
                                                        anonymousClass3.label = 13;
                                                        if (updateGeofence$default(this, location5, radius3, 3, null, anonymousClass3, 8, null) != coroutine_suspended) {
                                                            userRegionStatus16 = userRegionStatus17;
                                                            clientConfigThresholdDTO12 = currentPowerConfiguration;
                                                            pollForLocation(clientConfigThresholdDTO12, userRegionStatus16);
                                                        }
                                                    }
                                                } else if (userRegionStatus17 instanceof UserRegionStatus.Outside) {
                                                    this.enteredRegionsSavedPrefs.deleteSavedData();
                                                    UserRegionStatus.Outside outside3 = (UserRegionStatus.Outside) userRegionStatus17;
                                                    Coordinates center3 = outside3.getCenter();
                                                    if (center3 != null) {
                                                        anonymousClass3 = anonymousClass2;
                                                        location6 = CoordinatesKt.toLocation(center3, location3.getProvider());
                                                    }
                                                    anonymousClass3 = anonymousClass2;
                                                    float radius6 = outside3.getRadius();
                                                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                                    anonymousClass3.L$1 = SpillingKt.nullOutSpilledVariable(location3);
                                                    anonymousClass3.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                                    anonymousClass3.L$3 = userRegionStatus17;
                                                    anonymousClass3.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                                    anonymousClass3.L$5 = currentPowerConfiguration;
                                                    anonymousClass3.label = 14;
                                                    if (updateGeofence$default(this, location6, radius6, 3, null, anonymousClass3, 8, null) != coroutine_suspended) {
                                                        userRegionStatus4 = userRegionStatus17;
                                                        clientConfigThresholdDTO = currentPowerConfiguration;
                                                        pollForLocation(clientConfigThresholdDTO, userRegionStatus4);
                                                    }
                                                } else if (userRegionStatus17 instanceof UserRegionStatus.NotMonitoring) {
                                                    anonymousClass3 = anonymousClass2;
                                                    this.enteredRegionsSavedPrefs.deleteSavedData();
                                                    this.disneyLocationManager.stop();
                                                }
                                            }
                                        }
                                        anonymousClass3 = anonymousClass2;
                                        return Unit.INSTANCE;
                                    }
                                    UserRegionStatus.WithinDestination withinDestination5 = (UserRegionStatus.WithinDestination) userRegionStatus17;
                                    onRegionEntryChange(SetsKt.setOf(withinDestination5.getDestinationRegion()), SetsKt.emptySet());
                                    GeofenceEventTypeDTO geofenceEventTypeDTO3 = GeofenceEventTypeDTO.ENTER;
                                    String regionId3 = withinDestination5.getDestinationRegion().getRegionId();
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                                    anonymousClass2.L$1 = location2;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                                    anonymousClass2.L$3 = userRegionStatus17;
                                    anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                                    anonymousClass2.L$5 = currentPowerConfiguration;
                                    anonymousClass2.label = 7;
                                    if (uploadGeofenceEventToServer(locationRegionsConfiguration, geofenceEventTypeDTO3, regionId3, anonymousClass2) != coroutine_suspended) {
                                        locationRegionsConfiguration3 = locationRegionsConfiguration;
                                        context2 = context4;
                                        userRegionStatus9 = userRegionStatus3;
                                        UserRegionStatus.WithinDestination withinDestination6 = (UserRegionStatus.WithinDestination) userRegionStatus17;
                                        location4 = CoordinatesKt.toLocation(withinDestination6.getCenter(), location2.getProvider());
                                        radius2 = withinDestination6.getRadius();
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                                        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus9);
                                        anonymousClass2.L$3 = userRegionStatus17;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        anonymousClass2.L$5 = currentPowerConfiguration;
                                        anonymousClass2.label = 8;
                                        if (updateGeofence$default(this, location4, radius2, 3, null, anonymousClass2, 8, null) != coroutine_suspended) {
                                            userRegionStatus15 = userRegionStatus17;
                                            clientConfigThresholdDTO11 = currentPowerConfiguration;
                                            pollForLocation(clientConfigThresholdDTO11, userRegionStatus15);
                                            anonymousClass3 = anonymousClass2;
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    anonymousClass3 = anonymousClass2;
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                clientConfigThresholdDTO9 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus13 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO9, userRegionStatus13);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case 2:
                clientConfigThresholdDTO8 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus12 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO8, userRegionStatus12);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case 3:
                clientConfigThresholdDTO7 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus11 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO7, userRegionStatus11);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case 4:
                clientConfigThresholdDTO6 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus10 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO6, userRegionStatus10);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case 5:
                ClientConfigThresholdDTO clientConfigThresholdDTO13 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                context3 = (Context) anonymousClass4.L$4;
                UserRegionStatus userRegionStatus18 = (UserRegionStatus) anonymousClass4.L$3;
                userRegionStatus3 = (UserRegionStatus) anonymousClass4.L$2;
                Location location8 = (Location) anonymousClass4.L$1;
                locationRegionsConfiguration4 = (LocationRegionsConfiguration) anonymousClass4.L$0;
                ResultKt.throwOnFailure(obj);
                clientConfigThresholdDTO5 = clientConfigThresholdDTO13;
                anonymousClass2 = anonymousClass4;
                location2 = location8;
                userRegionStatus17 = userRegionStatus18;
                UserRegionStatus.Outside outside4 = (UserRegionStatus.Outside) userRegionStatus17;
                Coordinates center4 = outside4.getCenter();
                if (center4 != null) {
                }
                radius = outside4.getRadius();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration4);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus3);
                anonymousClass2.L$3 = userRegionStatus17;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context3);
                anonymousClass2.L$5 = clientConfigThresholdDTO5;
                anonymousClass2.label = 6;
                if (updateGeofence$default(this, location6, radius, 3, null, anonymousClass2, 8, null) != coroutine_suspended) {
                    userRegionStatus14 = userRegionStatus17;
                    clientConfigThresholdDTO10 = clientConfigThresholdDTO5;
                    pollForLocation(clientConfigThresholdDTO10, userRegionStatus14);
                    anonymousClass3 = anonymousClass2;
                    return Unit.INSTANCE;
                }
                anonymousClass3 = anonymousClass2;
                return coroutine_suspended;
            case 6:
                clientConfigThresholdDTO10 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus14 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO10, userRegionStatus14);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case 7:
                ClientConfigThresholdDTO clientConfigThresholdDTO14 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                context2 = (Context) anonymousClass4.L$4;
                UserRegionStatus userRegionStatus19 = (UserRegionStatus) anonymousClass4.L$3;
                userRegionStatus9 = (UserRegionStatus) anonymousClass4.L$2;
                Location location9 = (Location) anonymousClass4.L$1;
                LocationRegionsConfiguration locationRegionsConfiguration5 = (LocationRegionsConfiguration) anonymousClass4.L$0;
                ResultKt.throwOnFailure(obj);
                currentPowerConfiguration = clientConfigThresholdDTO14;
                anonymousClass2 = anonymousClass4;
                location2 = location9;
                locationRegionsConfiguration3 = locationRegionsConfiguration5;
                userRegionStatus17 = userRegionStatus19;
                UserRegionStatus.WithinDestination withinDestination7 = (UserRegionStatus.WithinDestination) userRegionStatus17;
                location4 = CoordinatesKt.toLocation(withinDestination7.getCenter(), location2.getProvider());
                radius2 = withinDestination7.getRadius();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration3);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(location2);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus9);
                anonymousClass2.L$3 = userRegionStatus17;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                anonymousClass2.L$5 = currentPowerConfiguration;
                anonymousClass2.label = 8;
                if (updateGeofence$default(this, location4, radius2, 3, null, anonymousClass2, 8, null) != coroutine_suspended) {
                    userRegionStatus15 = userRegionStatus17;
                    clientConfigThresholdDTO11 = currentPowerConfiguration;
                    pollForLocation(clientConfigThresholdDTO11, userRegionStatus15);
                    anonymousClass3 = anonymousClass2;
                    return Unit.INSTANCE;
                }
                anonymousClass3 = anonymousClass2;
                return coroutine_suspended;
            case 8:
                clientConfigThresholdDTO11 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus15 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO11, userRegionStatus15);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                clientConfigThresholdDTO4 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus8 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO4, userRegionStatus8);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE /* 10 */:
                clientConfigThresholdDTO3 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus7 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO3, userRegionStatus7);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
                clientConfigThresholdDTO2 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus6 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO2, userRegionStatus6);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                ClientConfigThresholdDTO clientConfigThresholdDTO15 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                context = (Context) anonymousClass4.L$4;
                UserRegionStatus userRegionStatus20 = (UserRegionStatus) anonymousClass4.L$3;
                userRegionStatus5 = (UserRegionStatus) anonymousClass4.L$2;
                Location location10 = (Location) anonymousClass4.L$1;
                LocationRegionsConfiguration locationRegionsConfiguration6 = (LocationRegionsConfiguration) anonymousClass4.L$0;
                ResultKt.throwOnFailure(obj);
                currentPowerConfiguration = clientConfigThresholdDTO15;
                anonymousClass3 = anonymousClass4;
                location3 = location10;
                locationRegionsConfiguration2 = locationRegionsConfiguration6;
                userRegionStatus17 = userRegionStatus20;
                UserRegionStatus.WithinDestination withinDestination8 = (UserRegionStatus.WithinDestination) userRegionStatus17;
                location5 = CoordinatesKt.toLocation(withinDestination8.getCenter(), location3.getProvider());
                radius3 = withinDestination8.getRadius();
                anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration2);
                anonymousClass3.L$1 = SpillingKt.nullOutSpilledVariable(location3);
                anonymousClass3.L$2 = SpillingKt.nullOutSpilledVariable(userRegionStatus5);
                anonymousClass3.L$3 = userRegionStatus17;
                anonymousClass3.L$4 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass3.L$5 = currentPowerConfiguration;
                anonymousClass3.label = 13;
                if (updateGeofence$default(this, location5, radius3, 3, null, anonymousClass3, 8, null) != coroutine_suspended) {
                    userRegionStatus16 = userRegionStatus17;
                    clientConfigThresholdDTO12 = currentPowerConfiguration;
                    pollForLocation(clientConfigThresholdDTO12, userRegionStatus16);
                    anonymousClass3 = anonymousClass2;
                    return Unit.INSTANCE;
                }
                anonymousClass3 = anonymousClass2;
                return coroutine_suspended;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                clientConfigThresholdDTO12 = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus16 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO12, userRegionStatus16);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                clientConfigThresholdDTO = (ClientConfigThresholdDTO) anonymousClass4.L$5;
                userRegionStatus4 = (UserRegionStatus) anonymousClass4.L$3;
                ResultKt.throwOnFailure(obj);
                pollForLocation(clientConfigThresholdDTO, userRegionStatus4);
                anonymousClass3 = anonymousClass2;
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final ClientConfigThresholdDTO getCurrentPowerConfiguration(Context context) {
        ActiveClientConfigThresholdDTO activeConfigThreshold = this.remoteConfigManager.getActiveConfigThreshold(BatteryInfoReceiver.INSTANCE.getBatteryLevel(context));
        if (activeConfigThreshold != null) {
            return activeConfigThreshold.getClientConfigThreshold();
        }
        return null;
    }

    private final UserRegionStatus getUserRegionStatus(RegionDTO destinationRegion, List<RegionDTO> regions, Location location) {
        List<RegionDTO> list;
        LatLongRect boundingRect;
        ClientConfigDTO activeRemoteConfig = this.remoteConfigManager.getActiveRemoteConfig();
        if (activeRemoteConfig == null || (boundingRect = RegionDTOExtensionsKt.getBoundingRect((list = regions))) == null) {
            return null;
        }
        if (!activeRemoteConfig.getEnabled() || !this.disneyLocationFeatureFlags.isEnabled()) {
            return UserRegionStatus.NotMonitoring.INSTANCE;
        }
        Coordinates coordinates = new Coordinates(location.getLatitude(), location.getLongitude());
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnEnclosedRegionsBoundsUpdate(CoordinatesKt.toLocation(boundingRect.center(), location.getProvider()), boundingRect.transcribingRadius(location.getProvider())));
        Circle destinationGuestEntranceCircle = destinationRegion.getDestinationGuestEntranceCircle();
        if (!boundingRect.contains(coordinates)) {
            if (destinationGuestEntranceCircle == null || !CircleExtensionsKt.contains(destinationGuestEntranceCircle, location)) {
                return new UserRegionStatus.Outside(destinationGuestEntranceCircle != null ? destinationGuestEntranceCircle.getCenterPoint() : null, destinationGuestEntranceCircle != null ? (float) destinationGuestEntranceCircle.getRadius() : 0.0f);
            }
            return new UserRegionStatus.WithinDestination(destinationRegion, boundingRect.center(), boundingRect.transcribingRadius(location.getProvider()));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : regions) {
            if (GeoPolygonExtensionsKt.contains(((RegionDTO) obj).getGeoPolygon(), coordinates)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() > 0 ? new UserRegionStatus.Inside(destinationRegion, arrayList) : new UserRegionStatus.Nearby(destinationRegion, RegionDTOExtensionsKt.getClosestDistanceToLocation(list, location));
    }

    private final void onRegionEntryChange(Set<RegionDTO> enteredRegions, Set<RegionDTO> exitedRegions) {
        for (RegionDTO regionDTO : exitedRegions) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnExitRegion(regionDTO.getRegionId(), regionDTO.getRegionName()));
        }
        for (RegionDTO regionDTO2 : enteredRegions) {
            this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnEnterRegion(regionDTO2.getRegionId(), regionDTO2.getRegionName()));
        }
        if (enteredRegions.isEmpty()) {
            this.enteredRegionsSavedPrefs.deleteSavedData();
        } else {
            this.enteredRegionsSavedPrefs.saveEnteredRegions(enteredRegions);
        }
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnUserRegionsChanged(enteredRegions, exitedRegions));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void pollForLocation(ClientConfigThresholdDTO config, UserRegionStatus userRegionStatus) throws NoWhenBranchMatchedException {
        int locationPollingFrequencyInSeconds;
        LocationRequestAccuracy locationRequestAccuracy;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        boolean z = userRegionStatus instanceof UserRegionStatus.Outside;
        int locationPollingDistanceFilterInMeters = 0;
        if (z || (userRegionStatus instanceof UserRegionStatus.WithinDestination) || (userRegionStatus instanceof UserRegionStatus.Nearby)) {
            locationPollingFrequencyInSeconds = config.getOutOfRegionMonitoringPolicy().getLocationPollingFrequencyInSeconds();
        } else if (userRegionStatus instanceof UserRegionStatus.Inside) {
            locationPollingFrequencyInSeconds = config.getInRegionMonitoringPolicy().getLocationPollingFrequencyInSeconds();
        } else {
            if (!Intrinsics.areEqual(userRegionStatus, UserRegionStatus.NotMonitoring.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            locationPollingFrequencyInSeconds = 0;
        }
        long millis = timeUnit.toMillis(locationPollingFrequencyInSeconds);
        if (z || (userRegionStatus instanceof UserRegionStatus.WithinDestination) || (userRegionStatus instanceof UserRegionStatus.Nearby)) {
            locationPollingDistanceFilterInMeters = config.getOutOfRegionMonitoringPolicy().getLocationPollingDistanceFilterInMeters();
        } else if (userRegionStatus instanceof UserRegionStatus.Inside) {
            locationPollingDistanceFilterInMeters = config.getInRegionMonitoringPolicy().getLocationPollingDistanceFilterInMeters();
        } else if (!Intrinsics.areEqual(userRegionStatus, UserRegionStatus.NotMonitoring.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(locationPollingDistanceFilterInMeters, 0.0f);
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
    public final Object updateGeofence(Location location, float f, int i, String str, Continuation<? super Unit> continuation) {
        if (location == null) {
            return Unit.INSTANCE;
        }
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnUpdateGeofence(str, location, f));
        Object objAddGeofences = this.disneyLocationManager.addGeofences(CollectionsKt.listOf(new DisneyGeofence(str, location.getLatitude(), location.getLongitude(), f, CollectionsKt.listOf(Boxing.boxInt(i)))), continuation);
        return objAddGeofences == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddGeofences : Unit.INSTANCE;
    }

    static /* synthetic */ Object updateGeofence$default(DisneyClassicRegionStatusManager disneyClassicRegionStatusManager, Location location, float f, int i, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = MOVING_GEOFENCE_ID;
        }
        return disneyClassicRegionStatusManager.updateGeofence(location, f, i, str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object uploadGeofenceEventToServer(LocationRegionsConfiguration locationRegionsConfiguration, GeofenceEventTypeDTO geofenceEventTypeDTO, String str, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00941 c00941;
        GeofenceEventTypeDTO geofenceEventTypeDTO2;
        if (continuation instanceof C00941) {
            c00941 = (C00941) continuation;
            int i = c00941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00941.label = i - Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object objInvoke = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00941.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            String guestSwid = this.magicAccessAuthProvider.getGuestSwid();
            if (guestSwid == null) {
                return Unit.INSTANCE;
            }
            UploadGeofenceEventUseCase uploadGeofenceEventUseCase = this.uploadGeofenceEventUseCase;
            UploadGeofenceEventRequestParams uploadGeofenceEventRequestParams = new UploadGeofenceEventRequestParams(new Date(), geofenceEventTypeDTO, str, guestSwid, GuestIDTypeDTO.SWID, locationRegionsConfiguration.getAppSource(), PlatformDTO.ANDROID, null, null, 384, null);
            c00941.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
            c00941.L$1 = geofenceEventTypeDTO;
            c00941.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c00941.L$3 = SpillingKt.nullOutSpilledVariable(guestSwid);
            c00941.label = 1;
            objInvoke = uploadGeofenceEventUseCase.invoke(uploadGeofenceEventRequestParams, c00941);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            geofenceEventTypeDTO2 = geofenceEventTypeDTO;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            geofenceEventTypeDTO2 = (GeofenceEventTypeDTO) c00941.L$1;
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

    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0135, code lost:
    
        if (r1.adjustToRegionStatusChange(r12, r13, r4, r5, r6) == r0) goto L46;
     */
    @Override // com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateRegionStatus(@NotNull LocationRegionsConfiguration locationRegionsConfiguration, @NotNull Location location, @NotNull Continuation<? super Boolean> continuation) {
        C00931 c00931;
        DisneyClassicRegionStatusManager disneyClassicRegionStatusManager;
        if (continuation instanceof C00931) {
            c00931 = (C00931) continuation;
            int i = c00931.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00931.label = i - Integer.MIN_VALUE;
            } else {
                c00931 = new C00931(continuation);
            }
        } else {
            c00931 = new C00931(continuation);
        }
        C00931 c00932 = c00931;
        Object objG = c00932.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00932.label;
        Object obj = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0VarB = g1.b();
            DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = new DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1(this, locationRegionsConfiguration, null);
            c00932.L$0 = locationRegionsConfiguration;
            c00932.L$1 = location;
            c00932.label = 1;
            objG = i.g(l0VarB, disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1, c00932);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            location = (Location) c00932.L$1;
            locationRegionsConfiguration = (LocationRegionsConfiguration) c00932.L$0;
            ResultKt.throwOnFailure(objG);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        disneyClassicRegionStatusManager = this;
        return Boxing.boxBoolean(disneyClassicRegionStatusManager.userRegionStatus instanceof UserRegionStatus.Inside);
        List list = (List) objG;
        if (list == null || list.isEmpty()) {
            disneyClassicRegionStatusManager = this;
        } else {
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                RegionDTO regionDTO = (RegionDTO) obj2;
                if (!Intrinsics.areEqual(regionDTO.getRegionId(), locationRegionsConfiguration.getParentRegionId()) && regionDTO.getParentRegionIds().contains(locationRegionsConfiguration.getParentRegionId())) {
                    arrayList.add(obj2);
                }
            }
            for (Object obj3 : list2) {
                if (Intrinsics.areEqual(((RegionDTO) obj3).getRegionId(), locationRegionsConfiguration.getParentRegionId())) {
                    obj = obj3;
                    break;
                }
            }
            RegionDTO regionDTO2 = (RegionDTO) obj;
            if (regionDTO2 != null) {
                UserRegionStatus userRegionStatus = this.userRegionStatus;
                UserRegionStatus userRegionStatus2 = getUserRegionStatus(regionDTO2, arrayList, location);
                if (userRegionStatus2 == null) {
                    return Boxing.boxBoolean(false);
                }
                this.userRegionStatus = userRegionStatus2;
                this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnRegionStatusChange(userRegionStatus.getRegionsStatusMsg(), this.userRegionStatus.getRegionsStatusMsg()));
                UserRegionStatus userRegionStatus3 = this.userRegionStatus;
                c00932.L$0 = SpillingKt.nullOutSpilledVariable(locationRegionsConfiguration);
                c00932.L$1 = SpillingKt.nullOutSpilledVariable(location);
                c00932.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c00932.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                c00932.L$4 = SpillingKt.nullOutSpilledVariable(regionDTO2);
                c00932.L$5 = SpillingKt.nullOutSpilledVariable(userRegionStatus);
                c00932.label = 2;
                disneyClassicRegionStatusManager = this;
            } else {
                disneyClassicRegionStatusManager = this;
            }
        }
        return Boxing.boxBoolean(disneyClassicRegionStatusManager.userRegionStatus instanceof UserRegionStatus.Inside);
    }
}
