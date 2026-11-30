package com.disney.wdpro.ma.orion.services.tipboard.client.availability;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$PathParameters;", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$PathParameters;Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$QueryParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$PathParameters;", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$QueryParameters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "PathParameters", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetFlexModificationExperiencesPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$PathParameters;", "", "parkId", "", "experienceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getExperienceId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String experienceId;

        @NotNull
        private final String parkId;

        public PathParameters(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "parkId");
            Intrinsics.checkNotNullParameter(str2, "experienceId");
            this.parkId = str;
            this.experienceId = str2;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.parkId;
            }
            if ((i & 2) != 0) {
                str2 = pathParameters.experienceId;
            }
            return pathParameters.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExperienceId() {
            return this.experienceId;
        }

        @NotNull
        public final PathParameters copy(@NotNull String parkId, @NotNull String experienceId) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(experienceId, "experienceId");
            return new PathParameters(parkId, experienceId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.parkId, pathParameters.parkId) && Intrinsics.areEqual(this.experienceId, pathParameters.experienceId);
        }

        @NotNull
        public final String getExperienceId() {
            return this.experienceId;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (this.parkId.hashCode() * 31) + this.experienceId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(parkId=" + this.parkId + ", experienceId=" + this.experienceId + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload$QueryParameters;", "", "guestIds", "", "", "onboardedGuestIds", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/time/LocalDate;)V", "getGuestIds", "()Ljava/util/List;", "getOnboardedGuestIds", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate date;

        @NotNull
        private final List<String> guestIds;

        @Nullable
        private final List<String> onboardedGuestIds;

        public QueryParameters(@NotNull List<String> list, @Nullable List<String> list2, @Nullable LocalDate localDate) {
            Intrinsics.checkNotNullParameter(list, "guestIds");
            this.guestIds = list;
            this.onboardedGuestIds = list2;
            this.date = localDate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, List list, List list2, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                list = queryParameters.guestIds;
            }
            if ((i & 2) != 0) {
                list2 = queryParameters.onboardedGuestIds;
            }
            if ((i & 4) != 0) {
                localDate = queryParameters.date;
            }
            return queryParameters.copy(list, list2, localDate);
        }

        @NotNull
        public final List<String> component1() {
            return this.guestIds;
        }

        @Nullable
        public final List<String> component2() {
            return this.onboardedGuestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final QueryParameters copy(@NotNull List<String> guestIds, @Nullable List<String> onboardedGuestIds, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            return new QueryParameters(guestIds, onboardedGuestIds, date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.guestIds, queryParameters.guestIds) && Intrinsics.areEqual(this.onboardedGuestIds, queryParameters.onboardedGuestIds) && Intrinsics.areEqual(this.date, queryParameters.date);
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        @Nullable
        public final List<String> getOnboardedGuestIds() {
            return this.onboardedGuestIds;
        }

        public int hashCode() {
            int iHashCode = this.guestIds.hashCode() * 31;
            List<String> list = this.onboardedGuestIds;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            LocalDate localDate = this.date;
            return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(guestIds=" + this.guestIds + ", onboardedGuestIds=" + this.onboardedGuestIds + ", date=" + this.date + ")";
        }
    }

    public GetFlexModificationExperiencesPayload(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.pathParameters = pathParameters;
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetFlexModificationExperiencesPayload copy$default(GetFlexModificationExperiencesPayload getFlexModificationExperiencesPayload, PathParameters pathParameters, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getFlexModificationExperiencesPayload.pathParameters;
        }
        if ((i & 2) != 0) {
            queryParameters = getFlexModificationExperiencesPayload.queryParameters;
        }
        return getFlexModificationExperiencesPayload.copy(pathParameters, queryParameters);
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
    public final GetFlexModificationExperiencesPayload copy(@NotNull PathParameters pathParameters, @NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetFlexModificationExperiencesPayload(pathParameters, queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFlexModificationExperiencesPayload)) {
            return false;
        }
        GetFlexModificationExperiencesPayload getFlexModificationExperiencesPayload = (GetFlexModificationExperiencesPayload) other;
        return Intrinsics.areEqual(this.pathParameters, getFlexModificationExperiencesPayload.pathParameters) && Intrinsics.areEqual(this.queryParameters, getFlexModificationExperiencesPayload.queryParameters);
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
        return "GetFlexModificationExperiencesPayload(pathParameters=" + this.pathParameters + ", queryParameters=" + this.queryParameters + ")";
    }
}
