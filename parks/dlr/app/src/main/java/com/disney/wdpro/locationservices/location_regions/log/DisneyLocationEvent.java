package com.disney.wdpro.locationservices.location_regions.log;

import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationSource;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GPSPointDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GeofenceEventTypeDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001c\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u001c !\"#$%&'()*+,-./0123456789:;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "UserNotLoggedIn", "AnonymousModeEnabled", "TrackingIsDisabled", "TrackingLocationPermissionsGranted", "TrackingStarted", "TrackingStopped", "OnLocationUpdate", "OnLocationEnqueuedForUpload", "OnUpdateGeofence", "OnEnterGeofence", "OnExitGeofence", "OnEnclosedRegionsBoundsUpdate", "OnEnterRegion", "OnExitRegion", "OnUserRegionsChanged", "OnUserRegionsQueried", "OnRegionStatusChange", "OnResendEnterGeofenceEvent", "OnConfigurationChange", "OnBatteryThresholdChanged", "OnMonitoringPolicyChange", "UploadJobStarted", "UploadJobEmpty", "SuccessUploadGPS", "FailedToUploadGPSToService", "SuccessUploadGeofenceEvent", "FailedToUploadGeofenceEvent", "ExceptionOccurred", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$AnonymousModeEnabled;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$ExceptionOccurred;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$FailedToUploadGPSToService;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$FailedToUploadGeofenceEvent;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnBatteryThresholdChanged;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnConfigurationChange;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnEnclosedRegionsBoundsUpdate;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnEnterGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnEnterRegion;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnExitGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnExitRegion;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnLocationEnqueuedForUpload;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnLocationUpdate;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnMonitoringPolicyChange;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnRegionStatusChange;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnResendEnterGeofenceEvent;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnUpdateGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnUserRegionsChanged;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnUserRegionsQueried;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$SuccessUploadGPS;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$SuccessUploadGeofenceEvent;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingIsDisabled;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingLocationPermissionsGranted;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingStarted;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingStopped;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$UploadJobEmpty;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$UploadJobStarted;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$UserNotLoggedIn;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DisneyLocationEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$AnonymousModeEnabled;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousModeEnabled extends DisneyLocationEvent {

        @NotNull
        public static final AnonymousModeEnabled INSTANCE = new AnonymousModeEnabled();

        private AnonymousModeEnabled() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$ExceptionOccurred;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExceptionOccurred extends DisneyLocationEvent {

        @NotNull
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExceptionOccurred(@NotNull Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, "exception");
            this.exception = exc;
        }

        public static /* synthetic */ ExceptionOccurred copy$default(ExceptionOccurred exceptionOccurred, Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                exc = exceptionOccurred.exception;
            }
            return exceptionOccurred.copy(exc);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @NotNull
        public final ExceptionOccurred copy(@NotNull Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new ExceptionOccurred(exception);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExceptionOccurred) && Intrinsics.areEqual(this.exception, ((ExceptionOccurred) other).exception);
        }

        @NotNull
        public final Exception getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExceptionOccurred(exception=" + this.exception + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$FailedToUploadGPSToService;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FailedToUploadGPSToService extends DisneyLocationEvent {

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedToUploadGPSToService(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
        }

        public static /* synthetic */ FailedToUploadGPSToService copy$default(FailedToUploadGPSToService failedToUploadGPSToService, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failedToUploadGPSToService.message;
            }
            return failedToUploadGPSToService.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final FailedToUploadGPSToService copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new FailedToUploadGPSToService(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FailedToUploadGPSToService) && Intrinsics.areEqual(this.message, ((FailedToUploadGPSToService) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "FailedToUploadGPSToService(message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$FailedToUploadGeofenceEvent;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FailedToUploadGeofenceEvent extends DisneyLocationEvent {

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedToUploadGeofenceEvent(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
        }

        public static /* synthetic */ FailedToUploadGeofenceEvent copy$default(FailedToUploadGeofenceEvent failedToUploadGeofenceEvent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failedToUploadGeofenceEvent.message;
            }
            return failedToUploadGeofenceEvent.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final FailedToUploadGeofenceEvent copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new FailedToUploadGeofenceEvent(message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FailedToUploadGeofenceEvent) && Intrinsics.areEqual(this.message, ((FailedToUploadGeofenceEvent) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "FailedToUploadGeofenceEvent(message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnBatteryThresholdChanged;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "clientConfigThresholdDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;)V", "getClientConfigThresholdDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnBatteryThresholdChanged extends DisneyLocationEvent {

        @NotNull
        private final ClientConfigThresholdDTO clientConfigThresholdDTO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnBatteryThresholdChanged(@NotNull ClientConfigThresholdDTO clientConfigThresholdDTO) {
            super(null);
            Intrinsics.checkNotNullParameter(clientConfigThresholdDTO, "clientConfigThresholdDTO");
            this.clientConfigThresholdDTO = clientConfigThresholdDTO;
        }

        public static /* synthetic */ OnBatteryThresholdChanged copy$default(OnBatteryThresholdChanged onBatteryThresholdChanged, ClientConfigThresholdDTO clientConfigThresholdDTO, int i, Object obj) {
            if ((i & 1) != 0) {
                clientConfigThresholdDTO = onBatteryThresholdChanged.clientConfigThresholdDTO;
            }
            return onBatteryThresholdChanged.copy(clientConfigThresholdDTO);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ClientConfigThresholdDTO getClientConfigThresholdDTO() {
            return this.clientConfigThresholdDTO;
        }

        @NotNull
        public final OnBatteryThresholdChanged copy(@NotNull ClientConfigThresholdDTO clientConfigThresholdDTO) {
            Intrinsics.checkNotNullParameter(clientConfigThresholdDTO, "clientConfigThresholdDTO");
            return new OnBatteryThresholdChanged(clientConfigThresholdDTO);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnBatteryThresholdChanged) && Intrinsics.areEqual(this.clientConfigThresholdDTO, ((OnBatteryThresholdChanged) other).clientConfigThresholdDTO);
        }

        @NotNull
        public final ClientConfigThresholdDTO getClientConfigThresholdDTO() {
            return this.clientConfigThresholdDTO;
        }

        public int hashCode() {
            return this.clientConfigThresholdDTO.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBatteryThresholdChanged(clientConfigThresholdDTO=" + this.clientConfigThresholdDTO + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnConfigurationChange;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "clientConfigDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;)V", "getClientConfigDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnConfigurationChange extends DisneyLocationEvent {

        @NotNull
        private final ClientConfigDTO clientConfigDTO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnConfigurationChange(@NotNull ClientConfigDTO clientConfigDTO) {
            super(null);
            Intrinsics.checkNotNullParameter(clientConfigDTO, "clientConfigDTO");
            this.clientConfigDTO = clientConfigDTO;
        }

        public static /* synthetic */ OnConfigurationChange copy$default(OnConfigurationChange onConfigurationChange, ClientConfigDTO clientConfigDTO, int i, Object obj) {
            if ((i & 1) != 0) {
                clientConfigDTO = onConfigurationChange.clientConfigDTO;
            }
            return onConfigurationChange.copy(clientConfigDTO);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ClientConfigDTO getClientConfigDTO() {
            return this.clientConfigDTO;
        }

        @NotNull
        public final OnConfigurationChange copy(@NotNull ClientConfigDTO clientConfigDTO) {
            Intrinsics.checkNotNullParameter(clientConfigDTO, "clientConfigDTO");
            return new OnConfigurationChange(clientConfigDTO);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnConfigurationChange) && Intrinsics.areEqual(this.clientConfigDTO, ((OnConfigurationChange) other).clientConfigDTO);
        }

        @NotNull
        public final ClientConfigDTO getClientConfigDTO() {
            return this.clientConfigDTO;
        }

        public int hashCode() {
            return this.clientConfigDTO.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnConfigurationChange(clientConfigDTO=" + this.clientConfigDTO + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnEnclosedRegionsBoundsUpdate;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location", "Landroid/location/Location;", "radius", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Landroid/location/Location;F)V", "getLocation", "()Landroid/location/Location;", "getRadius", "()F", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnEnclosedRegionsBoundsUpdate extends DisneyLocationEvent {

        @NotNull
        private final Location location;
        private final float radius;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnEnclosedRegionsBoundsUpdate(@NotNull Location location, float f) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            this.location = location;
            this.radius = f;
        }

        public static /* synthetic */ OnEnclosedRegionsBoundsUpdate copy$default(OnEnclosedRegionsBoundsUpdate onEnclosedRegionsBoundsUpdate, Location location, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                location = onEnclosedRegionsBoundsUpdate.location;
            }
            if ((i & 2) != 0) {
                f = onEnclosedRegionsBoundsUpdate.radius;
            }
            return onEnclosedRegionsBoundsUpdate.copy(location, f);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getRadius() {
            return this.radius;
        }

        @NotNull
        public final OnEnclosedRegionsBoundsUpdate copy(@NotNull Location location, float radius) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new OnEnclosedRegionsBoundsUpdate(location, radius);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEnclosedRegionsBoundsUpdate)) {
                return false;
            }
            OnEnclosedRegionsBoundsUpdate onEnclosedRegionsBoundsUpdate = (OnEnclosedRegionsBoundsUpdate) other;
            return Intrinsics.areEqual(this.location, onEnclosedRegionsBoundsUpdate.location) && Float.compare(this.radius, onEnclosedRegionsBoundsUpdate.radius) == 0;
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        public final float getRadius() {
            return this.radius;
        }

        public int hashCode() {
            return (this.location.hashCode() * 31) + Float.hashCode(this.radius);
        }

        @NotNull
        public String toString() {
            return "OnEnclosedRegionsBoundsUpdate(location=" + this.location + ", radius=" + this.radius + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnEnterGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location", "Landroid/location/Location;", "<init>", "(Landroid/location/Location;)V", "getLocation", "()Landroid/location/Location;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnEnterGeofence extends DisneyLocationEvent {

        @NotNull
        private final Location location;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnEnterGeofence(@NotNull Location location) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            this.location = location;
        }

        public static /* synthetic */ OnEnterGeofence copy$default(OnEnterGeofence onEnterGeofence, Location location, int i, Object obj) {
            if ((i & 1) != 0) {
                location = onEnterGeofence.location;
            }
            return onEnterGeofence.copy(location);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        public final OnEnterGeofence copy(@NotNull Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new OnEnterGeofence(location);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEnterGeofence) && Intrinsics.areEqual(this.location, ((OnEnterGeofence) other).location);
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        public int hashCode() {
            return this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEnterGeofence(location=" + this.location + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnEnterRegion;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "region", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRegion", "()Ljava/lang/String;", "getRegionName", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnEnterRegion extends DisneyLocationEvent {

        @NotNull
        private final String region;

        @NotNull
        private final String regionName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnEnterRegion(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "regionName");
            this.region = str;
            this.regionName = str2;
        }

        public static /* synthetic */ OnEnterRegion copy$default(OnEnterRegion onEnterRegion, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onEnterRegion.region;
            }
            if ((i & 2) != 0) {
                str2 = onEnterRegion.regionName;
            }
            return onEnterRegion.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRegion() {
            return this.region;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        @NotNull
        public final OnEnterRegion copy(@NotNull String region, @NotNull String regionName) {
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(regionName, "regionName");
            return new OnEnterRegion(region, regionName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEnterRegion)) {
                return false;
            }
            OnEnterRegion onEnterRegion = (OnEnterRegion) other;
            return Intrinsics.areEqual(this.region, onEnterRegion.region) && Intrinsics.areEqual(this.regionName, onEnterRegion.regionName);
        }

        @NotNull
        public final String getRegion() {
            return this.region;
        }

        @NotNull
        public final String getRegionName() {
            return this.regionName;
        }

        public int hashCode() {
            return (this.region.hashCode() * 31) + this.regionName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEnterRegion(region=" + this.region + ", regionName=" + this.regionName + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnExitGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location", "Landroid/location/Location;", "<init>", "(Landroid/location/Location;)V", "getLocation", "()Landroid/location/Location;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnExitGeofence extends DisneyLocationEvent {

        @NotNull
        private final Location location;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnExitGeofence(@NotNull Location location) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            this.location = location;
        }

        public static /* synthetic */ OnExitGeofence copy$default(OnExitGeofence onExitGeofence, Location location, int i, Object obj) {
            if ((i & 1) != 0) {
                location = onExitGeofence.location;
            }
            return onExitGeofence.copy(location);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        public final OnExitGeofence copy(@NotNull Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new OnExitGeofence(location);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnExitGeofence) && Intrinsics.areEqual(this.location, ((OnExitGeofence) other).location);
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        public int hashCode() {
            return this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnExitGeofence(location=" + this.location + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnExitRegion;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "region", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRegion", "()Ljava/lang/String;", "getRegionName", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnExitRegion extends DisneyLocationEvent {

        @NotNull
        private final String region;

        @NotNull
        private final String regionName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnExitRegion(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "regionName");
            this.region = str;
            this.regionName = str2;
        }

        public static /* synthetic */ OnExitRegion copy$default(OnExitRegion onExitRegion, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onExitRegion.region;
            }
            if ((i & 2) != 0) {
                str2 = onExitRegion.regionName;
            }
            return onExitRegion.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRegion() {
            return this.region;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        @NotNull
        public final OnExitRegion copy(@NotNull String region, @NotNull String regionName) {
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(regionName, "regionName");
            return new OnExitRegion(region, regionName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnExitRegion)) {
                return false;
            }
            OnExitRegion onExitRegion = (OnExitRegion) other;
            return Intrinsics.areEqual(this.region, onExitRegion.region) && Intrinsics.areEqual(this.regionName, onExitRegion.regionName);
        }

        @NotNull
        public final String getRegion() {
            return this.region;
        }

        @NotNull
        public final String getRegionName() {
            return this.regionName;
        }

        public int hashCode() {
            return (this.region.hashCode() * 31) + this.regionName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnExitRegion(region=" + this.region + ", regionName=" + this.regionName + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnLocationEnqueuedForUpload;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location", "Landroid/location/Location;", "locationSource", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "<init>", "(Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;)V", "getLocation", "()Landroid/location/Location;", "getLocationSource", "()Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnLocationEnqueuedForUpload extends DisneyLocationEvent {

        @NotNull
        private final Location location;

        @NotNull
        private final DisneyLocationSource locationSource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLocationEnqueuedForUpload(@NotNull Location location, @NotNull DisneyLocationSource disneyLocationSource) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(disneyLocationSource, "locationSource");
            this.location = location;
            this.locationSource = disneyLocationSource;
        }

        public static /* synthetic */ OnLocationEnqueuedForUpload copy$default(OnLocationEnqueuedForUpload onLocationEnqueuedForUpload, Location location, DisneyLocationSource disneyLocationSource, int i, Object obj) {
            if ((i & 1) != 0) {
                location = onLocationEnqueuedForUpload.location;
            }
            if ((i & 2) != 0) {
                disneyLocationSource = onLocationEnqueuedForUpload.locationSource;
            }
            return onLocationEnqueuedForUpload.copy(location, disneyLocationSource);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DisneyLocationSource getLocationSource() {
            return this.locationSource;
        }

        @NotNull
        public final OnLocationEnqueuedForUpload copy(@NotNull Location location, @NotNull DisneyLocationSource locationSource) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(locationSource, "locationSource");
            return new OnLocationEnqueuedForUpload(location, locationSource);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLocationEnqueuedForUpload)) {
                return false;
            }
            OnLocationEnqueuedForUpload onLocationEnqueuedForUpload = (OnLocationEnqueuedForUpload) other;
            return Intrinsics.areEqual(this.location, onLocationEnqueuedForUpload.location) && this.locationSource == onLocationEnqueuedForUpload.locationSource;
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        public final DisneyLocationSource getLocationSource() {
            return this.locationSource;
        }

        public int hashCode() {
            return (this.location.hashCode() * 31) + this.locationSource.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLocationEnqueuedForUpload(location=" + this.location + ", locationSource=" + this.locationSource + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnLocationUpdate;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location", "Landroid/location/Location;", "locationSource", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "<init>", "(Landroid/location/Location;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;)V", "getLocation", "()Landroid/location/Location;", "getLocationSource", "()Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnLocationUpdate extends DisneyLocationEvent {

        @NotNull
        private final Location location;

        @NotNull
        private final DisneyLocationSource locationSource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnLocationUpdate(@NotNull Location location, @NotNull DisneyLocationSource disneyLocationSource) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(disneyLocationSource, "locationSource");
            this.location = location;
            this.locationSource = disneyLocationSource;
        }

        public static /* synthetic */ OnLocationUpdate copy$default(OnLocationUpdate onLocationUpdate, Location location, DisneyLocationSource disneyLocationSource, int i, Object obj) {
            if ((i & 1) != 0) {
                location = onLocationUpdate.location;
            }
            if ((i & 2) != 0) {
                disneyLocationSource = onLocationUpdate.locationSource;
            }
            return onLocationUpdate.copy(location, disneyLocationSource);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DisneyLocationSource getLocationSource() {
            return this.locationSource;
        }

        @NotNull
        public final OnLocationUpdate copy(@NotNull Location location, @NotNull DisneyLocationSource locationSource) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(locationSource, "locationSource");
            return new OnLocationUpdate(location, locationSource);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLocationUpdate)) {
                return false;
            }
            OnLocationUpdate onLocationUpdate = (OnLocationUpdate) other;
            return Intrinsics.areEqual(this.location, onLocationUpdate.location) && this.locationSource == onLocationUpdate.locationSource;
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        public final DisneyLocationSource getLocationSource() {
            return this.locationSource;
        }

        public int hashCode() {
            return (this.location.hashCode() * 31) + this.locationSource.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLocationUpdate(location=" + this.location + ", locationSource=" + this.locationSource + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnMonitoringPolicyChange;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "monitoringPolicyDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;)V", "getMonitoringPolicyDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnMonitoringPolicyChange extends DisneyLocationEvent {

        @NotNull
        private final ClientMonitoringPolicyDTO monitoringPolicyDTO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnMonitoringPolicyChange(@NotNull ClientMonitoringPolicyDTO clientMonitoringPolicyDTO) {
            super(null);
            Intrinsics.checkNotNullParameter(clientMonitoringPolicyDTO, "monitoringPolicyDTO");
            this.monitoringPolicyDTO = clientMonitoringPolicyDTO;
        }

        public static /* synthetic */ OnMonitoringPolicyChange copy$default(OnMonitoringPolicyChange onMonitoringPolicyChange, ClientMonitoringPolicyDTO clientMonitoringPolicyDTO, int i, Object obj) {
            if ((i & 1) != 0) {
                clientMonitoringPolicyDTO = onMonitoringPolicyChange.monitoringPolicyDTO;
            }
            return onMonitoringPolicyChange.copy(clientMonitoringPolicyDTO);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ClientMonitoringPolicyDTO getMonitoringPolicyDTO() {
            return this.monitoringPolicyDTO;
        }

        @NotNull
        public final OnMonitoringPolicyChange copy(@NotNull ClientMonitoringPolicyDTO monitoringPolicyDTO) {
            Intrinsics.checkNotNullParameter(monitoringPolicyDTO, "monitoringPolicyDTO");
            return new OnMonitoringPolicyChange(monitoringPolicyDTO);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMonitoringPolicyChange) && Intrinsics.areEqual(this.monitoringPolicyDTO, ((OnMonitoringPolicyChange) other).monitoringPolicyDTO);
        }

        @NotNull
        public final ClientMonitoringPolicyDTO getMonitoringPolicyDTO() {
            return this.monitoringPolicyDTO;
        }

        public int hashCode() {
            return this.monitoringPolicyDTO.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMonitoringPolicyChange(monitoringPolicyDTO=" + this.monitoringPolicyDTO + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnRegionStatusChange;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "prevStatus", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "newStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrevStatus", "()Ljava/lang/String;", "getNewStatus", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnRegionStatusChange extends DisneyLocationEvent {

        @NotNull
        private final String newStatus;

        @NotNull
        private final String prevStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnRegionStatusChange(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "prevStatus");
            Intrinsics.checkNotNullParameter(str2, "newStatus");
            this.prevStatus = str;
            this.newStatus = str2;
        }

        public static /* synthetic */ OnRegionStatusChange copy$default(OnRegionStatusChange onRegionStatusChange, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onRegionStatusChange.prevStatus;
            }
            if ((i & 2) != 0) {
                str2 = onRegionStatusChange.newStatus;
            }
            return onRegionStatusChange.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrevStatus() {
            return this.prevStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNewStatus() {
            return this.newStatus;
        }

        @NotNull
        public final OnRegionStatusChange copy(@NotNull String prevStatus, @NotNull String newStatus) {
            Intrinsics.checkNotNullParameter(prevStatus, "prevStatus");
            Intrinsics.checkNotNullParameter(newStatus, "newStatus");
            return new OnRegionStatusChange(prevStatus, newStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnRegionStatusChange)) {
                return false;
            }
            OnRegionStatusChange onRegionStatusChange = (OnRegionStatusChange) other;
            return Intrinsics.areEqual(this.prevStatus, onRegionStatusChange.prevStatus) && Intrinsics.areEqual(this.newStatus, onRegionStatusChange.newStatus);
        }

        @NotNull
        public final String getNewStatus() {
            return this.newStatus;
        }

        @NotNull
        public final String getPrevStatus() {
            return this.prevStatus;
        }

        public int hashCode() {
            return (this.prevStatus.hashCode() * 31) + this.newStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnRegionStatusChange(prevStatus=" + this.prevStatus + ", newStatus=" + this.newStatus + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnResendEnterGeofenceEvent;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "regionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;)V", "getRegionId", "()Ljava/lang/String;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnResendEnterGeofenceEvent extends DisneyLocationEvent {

        @NotNull
        private final String regionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnResendEnterGeofenceEvent(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "regionId");
            this.regionId = str;
        }

        public static /* synthetic */ OnResendEnterGeofenceEvent copy$default(OnResendEnterGeofenceEvent onResendEnterGeofenceEvent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onResendEnterGeofenceEvent.regionId;
            }
            return onResendEnterGeofenceEvent.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        @NotNull
        public final OnResendEnterGeofenceEvent copy(@NotNull String regionId) {
            Intrinsics.checkNotNullParameter(regionId, "regionId");
            return new OnResendEnterGeofenceEvent(regionId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnResendEnterGeofenceEvent) && Intrinsics.areEqual(this.regionId, ((OnResendEnterGeofenceEvent) other).regionId);
        }

        @NotNull
        public final String getRegionId() {
            return this.regionId;
        }

        public int hashCode() {
            return this.regionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnResendEnterGeofenceEvent(regionId=" + this.regionId + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnUpdateGeofence;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "geofenceId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location", "Landroid/location/Location;", "radius", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;Landroid/location/Location;F)V", "getGeofenceId", "()Ljava/lang/String;", "getLocation", "()Landroid/location/Location;", "getRadius", "()F", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnUpdateGeofence extends DisneyLocationEvent {

        @NotNull
        private final String geofenceId;

        @NotNull
        private final Location location;
        private final float radius;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnUpdateGeofence(@NotNull String str, @NotNull Location location, float f) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "geofenceId");
            Intrinsics.checkNotNullParameter(location, "location");
            this.geofenceId = str;
            this.location = location;
            this.radius = f;
        }

        public static /* synthetic */ OnUpdateGeofence copy$default(OnUpdateGeofence onUpdateGeofence, String str, Location location, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onUpdateGeofence.geofenceId;
            }
            if ((i & 2) != 0) {
                location = onUpdateGeofence.location;
            }
            if ((i & 4) != 0) {
                f = onUpdateGeofence.radius;
            }
            return onUpdateGeofence.copy(str, location, f);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGeofenceId() {
            return this.geofenceId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getRadius() {
            return this.radius;
        }

        @NotNull
        public final OnUpdateGeofence copy(@NotNull String geofenceId, @NotNull Location location, float radius) {
            Intrinsics.checkNotNullParameter(geofenceId, "geofenceId");
            Intrinsics.checkNotNullParameter(location, "location");
            return new OnUpdateGeofence(geofenceId, location, radius);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnUpdateGeofence)) {
                return false;
            }
            OnUpdateGeofence onUpdateGeofence = (OnUpdateGeofence) other;
            return Intrinsics.areEqual(this.geofenceId, onUpdateGeofence.geofenceId) && Intrinsics.areEqual(this.location, onUpdateGeofence.location) && Float.compare(this.radius, onUpdateGeofence.radius) == 0;
        }

        @NotNull
        public final String getGeofenceId() {
            return this.geofenceId;
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        public final float getRadius() {
            return this.radius;
        }

        public int hashCode() {
            return (((this.geofenceId.hashCode() * 31) + this.location.hashCode()) * 31) + Float.hashCode(this.radius);
        }

        @NotNull
        public String toString() {
            return "OnUpdateGeofence(geofenceId=" + this.geofenceId + ", location=" + this.location + ", radius=" + this.radius + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnUserRegionsChanged;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "regionsEntered", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "regionsExited", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getRegionsEntered", "()Ljava/util/Set;", "getRegionsExited", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnUserRegionsChanged extends DisneyLocationEvent {

        @NotNull
        private final Set<RegionDTO> regionsEntered;

        @NotNull
        private final Set<RegionDTO> regionsExited;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnUserRegionsChanged(@NotNull Set<RegionDTO> set, @NotNull Set<RegionDTO> set2) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "regionsEntered");
            Intrinsics.checkNotNullParameter(set2, "regionsExited");
            this.regionsEntered = set;
            this.regionsExited = set2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnUserRegionsChanged copy$default(OnUserRegionsChanged onUserRegionsChanged, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                set = onUserRegionsChanged.regionsEntered;
            }
            if ((i & 2) != 0) {
                set2 = onUserRegionsChanged.regionsExited;
            }
            return onUserRegionsChanged.copy(set, set2);
        }

        @NotNull
        public final Set<RegionDTO> component1() {
            return this.regionsEntered;
        }

        @NotNull
        public final Set<RegionDTO> component2() {
            return this.regionsExited;
        }

        @NotNull
        public final OnUserRegionsChanged copy(@NotNull Set<RegionDTO> regionsEntered, @NotNull Set<RegionDTO> regionsExited) {
            Intrinsics.checkNotNullParameter(regionsEntered, "regionsEntered");
            Intrinsics.checkNotNullParameter(regionsExited, "regionsExited");
            return new OnUserRegionsChanged(regionsEntered, regionsExited);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnUserRegionsChanged)) {
                return false;
            }
            OnUserRegionsChanged onUserRegionsChanged = (OnUserRegionsChanged) other;
            return Intrinsics.areEqual(this.regionsEntered, onUserRegionsChanged.regionsEntered) && Intrinsics.areEqual(this.regionsExited, onUserRegionsChanged.regionsExited);
        }

        @NotNull
        public final Set<RegionDTO> getRegionsEntered() {
            return this.regionsEntered;
        }

        @NotNull
        public final Set<RegionDTO> getRegionsExited() {
            return this.regionsExited;
        }

        public int hashCode() {
            return (this.regionsEntered.hashCode() * 31) + this.regionsExited.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUserRegionsChanged(regionsEntered=" + this.regionsEntered + ", regionsExited=" + this.regionsExited + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$OnUserRegionsQueried;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "regionsEntered", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "usedCache", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/util/Set;Z)V", "getRegionsEntered", "()Ljava/util/Set;", "getUsedCache", "()Z", "component1", "component2", "copy", "equals", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnUserRegionsQueried extends DisneyLocationEvent {

        @NotNull
        private final Set<RegionDTO> regionsEntered;
        private final boolean usedCache;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnUserRegionsQueried(@NotNull Set<RegionDTO> set, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "regionsEntered");
            this.regionsEntered = set;
            this.usedCache = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnUserRegionsQueried copy$default(OnUserRegionsQueried onUserRegionsQueried, Set set, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                set = onUserRegionsQueried.regionsEntered;
            }
            if ((i & 2) != 0) {
                z = onUserRegionsQueried.usedCache;
            }
            return onUserRegionsQueried.copy(set, z);
        }

        @NotNull
        public final Set<RegionDTO> component1() {
            return this.regionsEntered;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUsedCache() {
            return this.usedCache;
        }

        @NotNull
        public final OnUserRegionsQueried copy(@NotNull Set<RegionDTO> regionsEntered, boolean usedCache) {
            Intrinsics.checkNotNullParameter(regionsEntered, "regionsEntered");
            return new OnUserRegionsQueried(regionsEntered, usedCache);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnUserRegionsQueried)) {
                return false;
            }
            OnUserRegionsQueried onUserRegionsQueried = (OnUserRegionsQueried) other;
            return Intrinsics.areEqual(this.regionsEntered, onUserRegionsQueried.regionsEntered) && this.usedCache == onUserRegionsQueried.usedCache;
        }

        @NotNull
        public final Set<RegionDTO> getRegionsEntered() {
            return this.regionsEntered;
        }

        public final boolean getUsedCache() {
            return this.usedCache;
        }

        public int hashCode() {
            return (this.regionsEntered.hashCode() * 31) + Boolean.hashCode(this.usedCache);
        }

        @NotNull
        public String toString() {
            return "OnUserRegionsQueried(regionsEntered=" + this.regionsEntered + ", usedCache=" + this.usedCache + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$SuccessUploadGPS;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "gpsPoints", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GPSPointDTO;", "<init>", "(Ljava/util/List;)V", "getGpsPoints", "()Ljava/util/List;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SuccessUploadGPS extends DisneyLocationEvent {

        @NotNull
        private final List<GPSPointDTO> gpsPoints;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessUploadGPS(@NotNull List<GPSPointDTO> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "gpsPoints");
            this.gpsPoints = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SuccessUploadGPS copy$default(SuccessUploadGPS successUploadGPS, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = successUploadGPS.gpsPoints;
            }
            return successUploadGPS.copy(list);
        }

        @NotNull
        public final List<GPSPointDTO> component1() {
            return this.gpsPoints;
        }

        @NotNull
        public final SuccessUploadGPS copy(@NotNull List<GPSPointDTO> gpsPoints) {
            Intrinsics.checkNotNullParameter(gpsPoints, "gpsPoints");
            return new SuccessUploadGPS(gpsPoints);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SuccessUploadGPS) && Intrinsics.areEqual(this.gpsPoints, ((SuccessUploadGPS) other).gpsPoints);
        }

        @NotNull
        public final List<GPSPointDTO> getGpsPoints() {
            return this.gpsPoints;
        }

        public int hashCode() {
            return this.gpsPoints.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessUploadGPS(gpsPoints=" + this.gpsPoints + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$SuccessUploadGeofenceEvent;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "eventTypeDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;)V", "getEventTypeDTO", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GeofenceEventTypeDTO;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SuccessUploadGeofenceEvent extends DisneyLocationEvent {

        @NotNull
        private final GeofenceEventTypeDTO eventTypeDTO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessUploadGeofenceEvent(@NotNull GeofenceEventTypeDTO geofenceEventTypeDTO) {
            super(null);
            Intrinsics.checkNotNullParameter(geofenceEventTypeDTO, "eventTypeDTO");
            this.eventTypeDTO = geofenceEventTypeDTO;
        }

        public static /* synthetic */ SuccessUploadGeofenceEvent copy$default(SuccessUploadGeofenceEvent successUploadGeofenceEvent, GeofenceEventTypeDTO geofenceEventTypeDTO, int i, Object obj) {
            if ((i & 1) != 0) {
                geofenceEventTypeDTO = successUploadGeofenceEvent.eventTypeDTO;
            }
            return successUploadGeofenceEvent.copy(geofenceEventTypeDTO);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GeofenceEventTypeDTO getEventTypeDTO() {
            return this.eventTypeDTO;
        }

        @NotNull
        public final SuccessUploadGeofenceEvent copy(@NotNull GeofenceEventTypeDTO eventTypeDTO) {
            Intrinsics.checkNotNullParameter(eventTypeDTO, "eventTypeDTO");
            return new SuccessUploadGeofenceEvent(eventTypeDTO);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SuccessUploadGeofenceEvent) && this.eventTypeDTO == ((SuccessUploadGeofenceEvent) other).eventTypeDTO;
        }

        @NotNull
        public final GeofenceEventTypeDTO getEventTypeDTO() {
            return this.eventTypeDTO;
        }

        public int hashCode() {
            return this.eventTypeDTO.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessUploadGeofenceEvent(eventTypeDTO=" + this.eventTypeDTO + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingIsDisabled;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrackingIsDisabled extends DisneyLocationEvent {

        @NotNull
        public static final TrackingIsDisabled INSTANCE = new TrackingIsDisabled();

        private TrackingIsDisabled() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingLocationPermissionsGranted;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "permissions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/util/Set;)V", "getPermissions", "()Ljava/util/Set;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackingLocationPermissionsGranted extends DisneyLocationEvent {

        @NotNull
        private final Set<String> permissions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrackingLocationPermissionsGranted(@NotNull Set<String> set) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "permissions");
            this.permissions = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TrackingLocationPermissionsGranted copy$default(TrackingLocationPermissionsGranted trackingLocationPermissionsGranted, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                set = trackingLocationPermissionsGranted.permissions;
            }
            return trackingLocationPermissionsGranted.copy(set);
        }

        @NotNull
        public final Set<String> component1() {
            return this.permissions;
        }

        @NotNull
        public final TrackingLocationPermissionsGranted copy(@NotNull Set<String> permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            return new TrackingLocationPermissionsGranted(permissions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackingLocationPermissionsGranted) && Intrinsics.areEqual(this.permissions, ((TrackingLocationPermissionsGranted) other).permissions);
        }

        @NotNull
        public final Set<String> getPermissions() {
            return this.permissions;
        }

        public int hashCode() {
            return this.permissions.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackingLocationPermissionsGranted(permissions=" + this.permissions + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingStarted;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "permissions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/util/Set;)V", "getPermissions", "()Ljava/util/Set;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TrackingStarted extends DisneyLocationEvent {

        @NotNull
        private final Set<String> permissions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrackingStarted(@NotNull Set<String> set) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "permissions");
            this.permissions = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TrackingStarted copy$default(TrackingStarted trackingStarted, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                set = trackingStarted.permissions;
            }
            return trackingStarted.copy(set);
        }

        @NotNull
        public final Set<String> component1() {
            return this.permissions;
        }

        @NotNull
        public final TrackingStarted copy(@NotNull Set<String> permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            return new TrackingStarted(permissions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackingStarted) && Intrinsics.areEqual(this.permissions, ((TrackingStarted) other).permissions);
        }

        @NotNull
        public final Set<String> getPermissions() {
            return this.permissions;
        }

        public int hashCode() {
            return this.permissions.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackingStarted(permissions=" + this.permissions + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$TrackingStopped;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrackingStopped extends DisneyLocationEvent {

        @NotNull
        public static final TrackingStopped INSTANCE = new TrackingStopped();

        private TrackingStopped() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$UploadJobEmpty;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UploadJobEmpty extends DisneyLocationEvent {

        @NotNull
        public static final UploadJobEmpty INSTANCE = new UploadJobEmpty();

        private UploadJobEmpty() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$UploadJobStarted;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UploadJobStarted extends DisneyLocationEvent {

        @NotNull
        public static final UploadJobStarted INSTANCE = new UploadJobStarted();

        private UploadJobStarted() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent$UserNotLoggedIn;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UserNotLoggedIn extends DisneyLocationEvent {

        @NotNull
        public static final UserNotLoggedIn INSTANCE = new UserNotLoggedIn();

        private UserNotLoggedIn() {
            super(null);
        }
    }

    public /* synthetic */ DisneyLocationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DisneyLocationEvent() {
    }
}
