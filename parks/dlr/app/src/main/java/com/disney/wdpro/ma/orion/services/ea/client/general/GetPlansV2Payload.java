package com.disney.wdpro.ma.orion.services.ea.client.general;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$PathParameters;Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetPlansV2Payload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$PathParameters;", "", "userId", "", "guestIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getUserId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final List<String> guestIds;

        @NotNull
        private final String userId;

        public PathParameters(@NotNull String str, @NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(str, "userId");
            Intrinsics.checkNotNullParameter(list, "guestIds");
            this.userId = str;
            this.guestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.userId;
            }
            if ((i & 2) != 0) {
                list = pathParameters.guestIds;
            }
            return pathParameters.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        @NotNull
        public final List<String> component2() {
            return this.guestIds;
        }

        @NotNull
        public final PathParameters copy(@NotNull String userId, @NotNull List<String> guestIds) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            return new PathParameters(userId, guestIds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.userId, pathParameters.userId) && Intrinsics.areEqual(this.guestIds, pathParameters.guestIds);
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @NotNull
        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return (this.userId.hashCode() * 31) + this.guestIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(userId=" + this.userId + ", guestIds=" + this.guestIds + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload$QueryParameters;", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public GetPlansV2Payload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetPlansV2Payload copy$default(GetPlansV2Payload getPlansV2Payload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getPlansV2Payload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getPlansV2Payload.queryParameters;
        }
        return getPlansV2Payload.copy(pathParameters, queryParameters);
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
    public final GetPlansV2Payload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetPlansV2Payload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPlansV2Payload)) {
            return false;
        }
        GetPlansV2Payload getPlansV2Payload = (GetPlansV2Payload) other;
        return Intrinsics.areEqual(this.pathParameters, getPlansV2Payload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getPlansV2Payload.queryParameters);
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
        return "GetPlansV2Payload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
