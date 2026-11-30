package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "LimitBy", "DeleteIds", "DeleteOlderThanDate", "DeleteOldestItemsThatExceedLimit", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteIds;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOlderThanDate;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOldestItemsThatExceedLimit;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$LimitBy;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class GPSPointsQuery {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteIds;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "ids", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/util/Set;)V", "getIds", "()Ljava/util/Set;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeleteIds extends GPSPointsQuery {

        @NotNull
        private final Set<String> ids;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteIds(@NotNull Set<String> set) {
            super(null);
            Intrinsics.checkNotNullParameter(set, "ids");
            this.ids = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeleteIds copy$default(DeleteIds deleteIds, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                set = deleteIds.ids;
            }
            return deleteIds.copy(set);
        }

        @NotNull
        public final Set<String> component1() {
            return this.ids;
        }

        @NotNull
        public final DeleteIds copy(@NotNull Set<String> ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            return new DeleteIds(ids);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteIds) && Intrinsics.areEqual(this.ids, ((DeleteIds) other).ids);
        }

        @NotNull
        public final Set<String> getIds() {
            return this.ids;
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeleteIds(ids=" + this.ids + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOlderThanDate;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "date", "Ljava/util/Date;", "<init>", "(Ljava/util/Date;)V", "getDate", "()Ljava/util/Date;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeleteOlderThanDate extends GPSPointsQuery {

        @NotNull
        private final Date date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteOlderThanDate(@NotNull Date date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
        }

        public static /* synthetic */ DeleteOlderThanDate copy$default(DeleteOlderThanDate deleteOlderThanDate, Date date, int i, Object obj) {
            if ((i & 1) != 0) {
                date = deleteOlderThanDate.date;
            }
            return deleteOlderThanDate.copy(date);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        @NotNull
        public final DeleteOlderThanDate copy(@NotNull Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new DeleteOlderThanDate(date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteOlderThanDate) && Intrinsics.areEqual(this.date, ((DeleteOlderThanDate) other).date);
        }

        @NotNull
        public final Date getDate() {
            return this.date;
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeleteOlderThanDate(date=" + this.date + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOldestItemsThatExceedLimit;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "limit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(I)V", "getLimit", "()I", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeleteOldestItemsThatExceedLimit extends GPSPointsQuery {
        private final int limit;

        public DeleteOldestItemsThatExceedLimit(int i) {
            super(null);
            this.limit = i;
        }

        public static /* synthetic */ DeleteOldestItemsThatExceedLimit copy$default(DeleteOldestItemsThatExceedLimit deleteOldestItemsThatExceedLimit, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = deleteOldestItemsThatExceedLimit.limit;
            }
            return deleteOldestItemsThatExceedLimit.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLimit() {
            return this.limit;
        }

        @NotNull
        public final DeleteOldestItemsThatExceedLimit copy(int limit) {
            return new DeleteOldestItemsThatExceedLimit(limit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteOldestItemsThatExceedLimit) && this.limit == ((DeleteOldestItemsThatExceedLimit) other).limit;
        }

        public final int getLimit() {
            return this.limit;
        }

        public int hashCode() {
            return Integer.hashCode(this.limit);
        }

        @NotNull
        public String toString() {
            return "DeleteOldestItemsThatExceedLimit(limit=" + this.limit + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$LimitBy;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "limit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(I)V", "getLimit", "()I", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LimitBy extends GPSPointsQuery {
        private final int limit;

        public LimitBy(int i) {
            super(null);
            this.limit = i;
        }

        public static /* synthetic */ LimitBy copy$default(LimitBy limitBy, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = limitBy.limit;
            }
            return limitBy.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLimit() {
            return this.limit;
        }

        @NotNull
        public final LimitBy copy(int limit) {
            return new LimitBy(limit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LimitBy) && this.limit == ((LimitBy) other).limit;
        }

        public final int getLimit() {
            return this.limit;
        }

        public int hashCode() {
            return Integer.hashCode(this.limit);
        }

        @NotNull
        public String toString() {
            return "LimitBy(limit=" + this.limit + ")";
        }
    }

    public /* synthetic */ GPSPointsQuery(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private GPSPointsQuery() {
    }
}
