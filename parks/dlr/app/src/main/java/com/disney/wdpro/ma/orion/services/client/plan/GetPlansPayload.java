package com.disney.wdpro.ma.orion.services.client.plan;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$PathParameters;Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetPlansPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$PathParameters;", "", "guestIds", "", "", "<init>", "(Ljava/util/List;)V", "getGuestIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final List<String> guestIds;

        public PathParameters(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "guestIds");
            this.guestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = pathParameters.guestIds;
            }
            return pathParameters.copy(list);
        }

        @NotNull
        public final List<String> component1() {
            return this.guestIds;
        }

        @NotNull
        public final PathParameters copy(@NotNull List<String> guestIds) {
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            return new PathParameters(guestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.guestIds, ((PathParameters) other).guestIds);
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public int hashCode() {
            return this.guestIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(guestIds=" + this.guestIds + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/plan/GetPlansPayload$QueryParameters;", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @NotNull
        private final LocalDateTime endDateTime;

        @NotNull
        private final LocalDateTime startDateTime;

        public QueryParameters(@NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
            this.startDateTime = localDateTime;
            this.endDateTime = localDateTime2;
        }

        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = queryParameters.startDateTime;
            }
            if ((i & 2) != 0) {
                localDateTime2 = queryParameters.endDateTime;
            }
            return queryParameters.copy(localDateTime, localDateTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final QueryParameters copy(@NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new QueryParameters(startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.startDateTime, queryParameters.startDateTime) && Intrinsics.areEqual(this.endDateTime, queryParameters.endDateTime);
        }

        @NotNull
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueryParameters(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    public GetPlansPayload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetPlansPayload copy$default(GetPlansPayload getPlansPayload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getPlansPayload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getPlansPayload.queryParameters;
        }
        return getPlansPayload.copy(pathParameters, queryParameters);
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
    public final GetPlansPayload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetPlansPayload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPlansPayload)) {
            return false;
        }
        GetPlansPayload getPlansPayload = (GetPlansPayload) other;
        return Intrinsics.areEqual(this.pathParameters, getPlansPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getPlansPayload.queryParameters);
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
        return "GetPlansPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
