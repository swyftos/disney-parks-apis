package com.disney.wdpro.ma.orion.services.ea.client.individuals;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$PathParameters;Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetIndividualModificationTimeSelectionEligibilityPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$PathParameters;", "", "productId", "", "selectedDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getProductId", "()Ljava/lang/String;", "getSelectedDateTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String productId;

        @NotNull
        private final LocalDateTime selectedDateTime;

        public PathParameters(@NotNull String str, @NotNull LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(str, "productId");
            Intrinsics.checkNotNullParameter(localDateTime, "selectedDateTime");
            this.productId = str;
            this.selectedDateTime = localDateTime;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.productId;
            }
            if ((i & 2) != 0) {
                localDateTime = pathParameters.selectedDateTime;
            }
            return pathParameters.copy(str, localDateTime);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getSelectedDateTime() {
            return this.selectedDateTime;
        }

        @NotNull
        public final PathParameters copy(@NotNull String productId, @NotNull LocalDateTime selectedDateTime) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(selectedDateTime, "selectedDateTime");
            return new PathParameters(productId, selectedDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.productId, pathParameters.productId) && Intrinsics.areEqual(this.selectedDateTime, pathParameters.selectedDateTime);
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final LocalDateTime getSelectedDateTime() {
            return this.selectedDateTime;
        }

        public int hashCode() {
            return (this.productId.hashCode() * 31) + this.selectedDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(productId=" + this.productId + ", selectedDateTime=" + this.selectedDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload$QueryParameters;", "", "guestIds", "", "", "parkId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "getParkId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @NotNull
        private final List<String> guestIds;

        @NotNull
        private final String parkId;

        public QueryParameters(@NotNull List<String> list, @NotNull String str) {
            Intrinsics.checkNotNullParameter(list, "guestIds");
            Intrinsics.checkNotNullParameter(str, "parkId");
            this.guestIds = list;
            this.parkId = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = queryParameters.guestIds;
            }
            if ((i & 2) != 0) {
                str = queryParameters.parkId;
            }
            return queryParameters.copy(list, str);
        }

        @NotNull
        public final List<String> component1() {
            return this.guestIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final QueryParameters copy(@NotNull List<String> guestIds, @NotNull String parkId) {
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new QueryParameters(guestIds, parkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.guestIds, queryParameters.guestIds) && Intrinsics.areEqual(this.parkId, queryParameters.parkId);
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (this.guestIds.hashCode() * 31) + this.parkId.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryParameters(guestIds=" + this.guestIds + ", parkId=" + this.parkId + ")";
        }
    }

    public GetIndividualModificationTimeSelectionEligibilityPayload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetIndividualModificationTimeSelectionEligibilityPayload copy$default(GetIndividualModificationTimeSelectionEligibilityPayload getIndividualModificationTimeSelectionEligibilityPayload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getIndividualModificationTimeSelectionEligibilityPayload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getIndividualModificationTimeSelectionEligibilityPayload.queryParameters;
        }
        return getIndividualModificationTimeSelectionEligibilityPayload.copy(pathParameters, queryParameters);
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
    public final GetIndividualModificationTimeSelectionEligibilityPayload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetIndividualModificationTimeSelectionEligibilityPayload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetIndividualModificationTimeSelectionEligibilityPayload)) {
            return false;
        }
        GetIndividualModificationTimeSelectionEligibilityPayload getIndividualModificationTimeSelectionEligibilityPayload = (GetIndividualModificationTimeSelectionEligibilityPayload) other;
        return Intrinsics.areEqual(this.pathParameters, getIndividualModificationTimeSelectionEligibilityPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getIndividualModificationTimeSelectionEligibilityPayload.queryParameters);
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
        return "GetIndividualModificationTimeSelectionEligibilityPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
