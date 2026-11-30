package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "LimitBy", "DeleteIds", "DeleteOlderThanDate", "DeleteOldestItemsThatExceedLimit", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteIds;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOlderThanDate;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOldestItemsThatExceedLimit;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$LimitBy;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class GPSPointsQuery {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteIds;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", MethodChannelParams.IDS, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Set;)V", "getIds", "()Ljava/util/Set;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class DeleteIds extends GPSPointsQuery {
        private final Set<String> ids;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteIds(Set<String> set) {
            super(null);
            Intrinsics.checkNotNullParameter(set, MethodChannelParams.IDS);
            this.ids = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeleteIds copy$default(DeleteIds deleteIds, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                set = deleteIds.ids;
            }
            return deleteIds.copy(set);
        }

        public final Set<String> component1() {
            return this.ids;
        }

        public final DeleteIds copy(Set<String> ids) {
            Intrinsics.checkNotNullParameter(ids, MethodChannelParams.IDS);
            return new DeleteIds(ids);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteIds) && Intrinsics.areEqual(this.ids, ((DeleteIds) other).ids);
        }

        public final Set<String> getIds() {
            return this.ids;
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "DeleteIds(ids=" + this.ids + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOlderThanDate;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", MethodChannelParams.DATE, "Ljava/util/Date;", "<init>", "(Ljava/util/Date;)V", "getDate", "()Ljava/util/Date;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class DeleteOlderThanDate extends GPSPointsQuery {
        private final Date date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteOlderThanDate(Date date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
            this.date = date;
        }

        public static /* synthetic */ DeleteOlderThanDate copy$default(DeleteOlderThanDate deleteOlderThanDate, Date date, int i, Object obj) {
            if ((i & 1) != 0) {
                date = deleteOlderThanDate.date;
            }
            return deleteOlderThanDate.copy(date);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        public final DeleteOlderThanDate copy(Date date) {
            Intrinsics.checkNotNullParameter(date, MethodChannelParams.DATE);
            return new DeleteOlderThanDate(date);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteOlderThanDate) && Intrinsics.areEqual(this.date, ((DeleteOlderThanDate) other).date);
        }

        public final Date getDate() {
            return this.date;
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        public String toString() {
            return "DeleteOlderThanDate(date=" + this.date + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$DeleteOldestItemsThatExceedLimit;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "limit", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "getLimit", "()I", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

        public final DeleteOldestItemsThatExceedLimit copy(int limit) {
            return new DeleteOldestItemsThatExceedLimit(limit);
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "DeleteOldestItemsThatExceedLimit(limit=" + this.limit + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery$LimitBy;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "limit", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "getLimit", "()I", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

        public final LimitBy copy(int limit) {
            return new LimitBy(limit);
        }

        public boolean equals(Object other) {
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
