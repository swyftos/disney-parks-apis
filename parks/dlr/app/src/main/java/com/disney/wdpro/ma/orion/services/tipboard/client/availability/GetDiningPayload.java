package com.disney.wdpro.ma.orion.services.tipboard.client.availability;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$PathParameters;Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetDiningPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$PathParameters;", "", "parkId", "", "<init>", "(Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ6\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$QueryParameters;", "", "userId", "", "guestIds", "", "includeAssets", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)V", "getUserId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "getIncludeAssets", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload$QueryParameters;", "equals", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final List<String> guestIds;

        @Nullable
        private final Boolean includeAssets;

        @NotNull
        private final String userId;

        public QueryParameters(@NotNull String str, @Nullable List<String> list, @Nullable Boolean bool) {
            Intrinsics.checkNotNullParameter(str, "userId");
            this.userId = str;
            this.guestIds = list;
            this.includeAssets = bool;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, List list, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.userId;
            }
            if ((i & 2) != 0) {
                list = queryParameters.guestIds;
            }
            if ((i & 4) != 0) {
                bool = queryParameters.includeAssets;
            }
            return queryParameters.copy(str, list, bool);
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
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getIncludeAssets() {
            return this.includeAssets;
        }

        @NotNull
        public final QueryParameters copy(@NotNull String userId, @Nullable List<String> guestIds, @Nullable Boolean includeAssets) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            return new QueryParameters(userId, guestIds, includeAssets);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.userId, queryParameters.userId) && Intrinsics.areEqual(this.guestIds, queryParameters.guestIds) && Intrinsics.areEqual(this.includeAssets, queryParameters.includeAssets);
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
            Boolean bool = this.includeAssets;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(userId=" + this.userId + ", guestIds=" + this.guestIds + ", includeAssets=" + this.includeAssets + ")";
        }
    }

    public GetDiningPayload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetDiningPayload copy$default(GetDiningPayload getDiningPayload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getDiningPayload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getDiningPayload.queryParameters;
        }
        return getDiningPayload.copy(pathParameters, queryParameters);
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
    public final GetDiningPayload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetDiningPayload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetDiningPayload)) {
            return false;
        }
        GetDiningPayload getDiningPayload = (GetDiningPayload) other;
        return Intrinsics.areEqual(this.pathParameters, getDiningPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getDiningPayload.queryParameters);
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
        return "GetDiningPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
