package com.disney.wdpro.ma.orion.services.tipboard.client.availabilityv2;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$PathParameters;Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetExperiencesV2Payload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$PathParameters;", "", "parkId", "", "<init>", "(Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String parkId;

        public PathParameters(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "parkId");
            this.parkId = str;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.parkId;
            }
            return pathParameters.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final PathParameters copy(@NotNull String parkId) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new PathParameters(parkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.parkId, ((PathParameters) other).parkId);
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return this.parkId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(parkId=" + this.parkId + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JT\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$QueryParameters;", "", "userId", "", "guestIds", "", "eligibilityGuestIds", "includeAssets", "", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/time/LocalDate;)V", "getUserId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getEligibilityGuestIds", "getIncludeAssets", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/time/LocalDate;)Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/GetExperiencesV2Payload$QueryParameters;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate date;

        @Nullable
        private final List<String> eligibilityGuestIds;

        @Nullable
        private final List<String> guestIds;

        @Nullable
        private final Boolean includeAssets;

        @NotNull
        private final String userId;

        public QueryParameters(@NotNull String str, @Nullable List<String> list, @Nullable List<String> list2, @Nullable Boolean bool, @Nullable LocalDate localDate) {
            Intrinsics.checkNotNullParameter(str, "userId");
            this.userId = str;
            this.guestIds = list;
            this.eligibilityGuestIds = list2;
            this.includeAssets = bool;
            this.date = localDate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, List list, List list2, Boolean bool, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.userId;
            }
            if ((i & 2) != 0) {
                list = queryParameters.guestIds;
            }
            if ((i & 4) != 0) {
                list2 = queryParameters.eligibilityGuestIds;
            }
            if ((i & 8) != 0) {
                bool = queryParameters.includeAssets;
            }
            if ((i & 16) != 0) {
                localDate = queryParameters.date;
            }
            LocalDate localDate2 = localDate;
            List list3 = list2;
            return queryParameters.copy(str, list, list3, bool, localDate2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        @Nullable
        public final List<String> component2() {
            return this.guestIds;
        }

        @Nullable
        public final List<String> component3() {
            return this.eligibilityGuestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getIncludeAssets() {
            return this.includeAssets;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final QueryParameters copy(@NotNull String userId, @Nullable List<String> guestIds, @Nullable List<String> eligibilityGuestIds, @Nullable Boolean includeAssets, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            return new QueryParameters(userId, guestIds, eligibilityGuestIds, includeAssets, date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.userId, queryParameters.userId) && Intrinsics.areEqual(this.guestIds, queryParameters.guestIds) && Intrinsics.areEqual(this.eligibilityGuestIds, queryParameters.eligibilityGuestIds) && Intrinsics.areEqual(this.includeAssets, queryParameters.includeAssets) && Intrinsics.areEqual(this.date, queryParameters.date);
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final List<String> getEligibilityGuestIds() {
            return this.eligibilityGuestIds;
        }

        @Nullable
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @Nullable
        public final Boolean getIncludeAssets() {
            return this.includeAssets;
        }

        @NotNull
        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iHashCode = this.userId.hashCode() * 31;
            List<String> list = this.guestIds;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.eligibilityGuestIds;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Boolean bool = this.includeAssets;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            LocalDate localDate = this.date;
            return iHashCode4 + (localDate != null ? localDate.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(userId=" + this.userId + ", guestIds=" + this.guestIds + ", eligibilityGuestIds=" + this.eligibilityGuestIds + ", includeAssets=" + this.includeAssets + ", date=" + this.date + ")";
        }
    }

    public GetExperiencesV2Payload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetExperiencesV2Payload copy$default(GetExperiencesV2Payload getExperiencesV2Payload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getExperiencesV2Payload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getExperiencesV2Payload.queryParameters;
        }
        return getExperiencesV2Payload.copy(pathParameters, queryParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    public final GetExperiencesV2Payload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetExperiencesV2Payload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetExperiencesV2Payload)) {
            return false;
        }
        GetExperiencesV2Payload getExperiencesV2Payload = (GetExperiencesV2Payload) other;
        return Intrinsics.areEqual(this.pathParameters, getExperiencesV2Payload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getExperiencesV2Payload.queryParameters);
    }

    @NotNull
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    public int hashCode() {
        return (this.pathParameters.hashCode() * 31) + this.queryParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetExperiencesV2Payload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
