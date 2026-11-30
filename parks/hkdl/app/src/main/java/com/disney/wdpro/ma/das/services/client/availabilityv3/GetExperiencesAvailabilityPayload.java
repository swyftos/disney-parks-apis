package com.disney.wdpro.ma.das.services.client.availabilityv3;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$PathParameters;Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetExperiencesAvailabilityPayload {
    private final PathParameters pathParameters;
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$PathParameters;", "", "experienceId", "", "<init>", "(Ljava/lang/String;)V", "getExperienceId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {
        private final String experienceId;

        public PathParameters(String str) {
            Intrinsics.checkNotNullParameter(str, "experienceId");
            this.experienceId = str;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.experienceId;
            }
            return pathParameters.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExperienceId() {
            return this.experienceId;
        }

        public final PathParameters copy(String experienceId) {
            Intrinsics.checkNotNullParameter(experienceId, "experienceId");
            return new PathParameters(experienceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.experienceId, ((PathParameters) other).experienceId);
        }

        public final String getExperienceId() {
            return this.experienceId;
        }

        public int hashCode() {
            return this.experienceId.hashCode();
        }

        public String toString() {
            return "PathParameters(experienceId=" + this.experienceId + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload$QueryParameters;", "", "primaryGuestId", "", "guestIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPrimaryGuestId", "()Ljava/lang/String;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {
        private final List<String> guestIds;
        private final String primaryGuestId;

        public QueryParameters(String str, List<String> list) {
            Intrinsics.checkNotNullParameter(str, "primaryGuestId");
            Intrinsics.checkNotNullParameter(list, "guestIds");
            this.primaryGuestId = str;
            this.guestIds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.primaryGuestId;
            }
            if ((i & 2) != 0) {
                list = queryParameters.guestIds;
            }
            return queryParameters.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryGuestId() {
            return this.primaryGuestId;
        }

        public final List<String> component2() {
            return this.guestIds;
        }

        public final QueryParameters copy(String primaryGuestId, List<String> guestIds) {
            Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            return new QueryParameters(primaryGuestId, guestIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.primaryGuestId, queryParameters.primaryGuestId) && Intrinsics.areEqual(this.guestIds, queryParameters.guestIds);
        }

        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public final String getPrimaryGuestId() {
            return this.primaryGuestId;
        }

        public int hashCode() {
            return (this.primaryGuestId.hashCode() * 31) + this.guestIds.hashCode();
        }

        public String toString() {
            return "QueryParameters(primaryGuestId=" + this.primaryGuestId + ", guestIds=" + this.guestIds + ")";
        }
    }

    public GetExperiencesAvailabilityPayload(PathParameters pathParameters, QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetExperiencesAvailabilityPayload copy$default(GetExperiencesAvailabilityPayload getExperiencesAvailabilityPayload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getExperiencesAvailabilityPayload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getExperiencesAvailabilityPayload.queryParameters;
        }
        return getExperiencesAvailabilityPayload.copy(pathParameters, queryParameters);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    public final GetExperiencesAvailabilityPayload copy(PathParameters pathParameters, QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetExperiencesAvailabilityPayload(pathParameters, queryParameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetExperiencesAvailabilityPayload)) {
            return false;
        }
        GetExperiencesAvailabilityPayload getExperiencesAvailabilityPayload = (GetExperiencesAvailabilityPayload) other;
        return Intrinsics.areEqual(this.pathParameters, getExperiencesAvailabilityPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getExperiencesAvailabilityPayload.queryParameters);
    }

    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    public int hashCode() {
        return (this.pathParameters.hashCode() * 31) + this.queryParameters.hashCode();
    }

    public String toString() {
        return "GetExperiencesAvailabilityPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
