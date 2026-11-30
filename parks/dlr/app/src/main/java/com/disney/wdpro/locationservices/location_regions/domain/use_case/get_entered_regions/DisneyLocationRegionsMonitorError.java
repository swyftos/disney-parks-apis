package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "NoLocationPermissions", "UnknownException", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError$NoLocationPermissions;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError$UnknownException;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DisneyLocationRegionsMonitorError {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError$NoLocationPermissions;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoLocationPermissions extends DisneyLocationRegionsMonitorError {

        @NotNull
        public static final NoLocationPermissions INSTANCE = new NoLocationPermissions();

        private NoLocationPermissions() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError$UnknownException;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UnknownException extends DisneyLocationRegionsMonitorError {

        @NotNull
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownException(@NotNull Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, "exception");
            this.exception = exc;
        }

        public static /* synthetic */ UnknownException copy$default(UnknownException unknownException, Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                exc = unknownException.exception;
            }
            return unknownException.copy(exc);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @NotNull
        public final UnknownException copy(@NotNull Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            return new UnknownException(exception);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnknownException) && Intrinsics.areEqual(this.exception, ((UnknownException) other).exception);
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
            return "UnknownException(exception=" + this.exception + ")";
        }
    }

    public /* synthetic */ DisneyLocationRegionsMonitorError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DisneyLocationRegionsMonitorError() {
    }
}
