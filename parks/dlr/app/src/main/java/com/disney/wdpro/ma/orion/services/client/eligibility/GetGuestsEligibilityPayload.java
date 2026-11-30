package com.disney.wdpro.ma.orion.services.client.eligibility;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$PathParameters;Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetGuestsEligibilityPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$PathParameters;", "", "activeGuestId", "", "guestIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getActiveGuestId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String activeGuestId;

        @NotNull
        private final List<String> guestIds;

        public PathParameters(@NotNull String str, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(str, "activeGuestId");
            Intrinsics.checkNotNullParameter(list, "guestIds");
            this.activeGuestId = str;
            this.guestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.activeGuestId;
            }
            if ((i & 2) != 0) {
                list = pathParameters.guestIds;
            }
            return pathParameters.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final List<String> component2() {
            return this.guestIds;
        }

        @NotNull
        public final PathParameters copy(@NotNull String activeGuestId, @NotNull List<String> guestIds) {
            Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            return new PathParameters(activeGuestId, guestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.activeGuestId, pathParameters.activeGuestId) && Intrinsics.areEqual(this.guestIds, pathParameters.guestIds);
        }

        @NotNull
        public final String getActiveGuestId() {
            return this.activeGuestId;
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public int hashCode() {
            return (this.activeGuestId.hashCode() * 31) + this.guestIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(activeGuestId=" + this.activeGuestId + ", guestIds=" + this.guestIds + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;", "", "productId", "", "parkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getParkId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @NotNull
        private final String parkId;

        @NotNull
        private final String productId;

        public QueryParameters(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(str2, "parkId");
            this.productId = str;
            this.parkId = str2;
        }

        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.productId;
            }
            if ((i & 2) != 0) {
                str2 = queryParameters.parkId;
            }
            return queryParameters.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final QueryParameters copy(@NotNull String productId, @NotNull String parkId) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new QueryParameters(productId, parkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.productId, queryParameters.productId) && Intrinsics.areEqual(this.parkId, queryParameters.parkId);
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            return (this.productId.hashCode() * 31) + this.parkId.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryParameters(productId=" + this.productId + ", parkId=" + this.parkId + ")";
        }
    }

    public GetGuestsEligibilityPayload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetGuestsEligibilityPayload copy$default(GetGuestsEligibilityPayload getGuestsEligibilityPayload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getGuestsEligibilityPayload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getGuestsEligibilityPayload.queryParameters;
        }
        return getGuestsEligibilityPayload.copy(pathParameters, queryParameters);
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
    public final GetGuestsEligibilityPayload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetGuestsEligibilityPayload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetGuestsEligibilityPayload)) {
            return false;
        }
        GetGuestsEligibilityPayload getGuestsEligibilityPayload = (GetGuestsEligibilityPayload) other;
        return Intrinsics.areEqual(this.pathParameters, getGuestsEligibilityPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getGuestsEligibilityPayload.queryParameters);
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
        return "GetGuestsEligibilityPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
