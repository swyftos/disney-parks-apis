package com.disney.wdpro.ma.orion.services.tipboard.client.availability;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload;", "", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload$QueryParameters;)V", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload$QueryParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetParksPayload {

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload$QueryParameters;", "", "userId", "", "lastSelectedParkId", "lastSelectedParkDateTime", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;)V", "getUserId", "()Ljava/lang/String;", "getLastSelectedParkId", "getLastSelectedParkDateTime", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate date;

        @Nullable
        private final String lastSelectedParkDateTime;

        @Nullable
        private final String lastSelectedParkId;

        @Nullable
        private final String userId;

        public QueryParameters(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable LocalDate localDate) {
            this.userId = str;
            this.lastSelectedParkId = str2;
            this.lastSelectedParkDateTime = str3;
            this.date = localDate;
        }

        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, String str2, String str3, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.userId;
            }
            if ((i & 2) != 0) {
                str2 = queryParameters.lastSelectedParkId;
            }
            if ((i & 4) != 0) {
                str3 = queryParameters.lastSelectedParkDateTime;
            }
            if ((i & 8) != 0) {
                localDate = queryParameters.date;
            }
            return queryParameters.copy(str, str2, str3, localDate);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLastSelectedParkId() {
            return this.lastSelectedParkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLastSelectedParkDateTime() {
            return this.lastSelectedParkDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final QueryParameters copy(@Nullable String userId, @Nullable String lastSelectedParkId, @Nullable String lastSelectedParkDateTime, @Nullable LocalDate date) {
            return new QueryParameters(userId, lastSelectedParkId, lastSelectedParkDateTime, date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.userId, queryParameters.userId) && Intrinsics.areEqual(this.lastSelectedParkId, queryParameters.lastSelectedParkId) && Intrinsics.areEqual(this.lastSelectedParkDateTime, queryParameters.lastSelectedParkDateTime) && Intrinsics.areEqual(this.date, queryParameters.date);
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final String getLastSelectedParkDateTime() {
            return this.lastSelectedParkDateTime;
        }

        @Nullable
        public final String getLastSelectedParkId() {
            return this.lastSelectedParkId;
        }

        @Nullable
        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            String str = this.userId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.lastSelectedParkId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.lastSelectedParkDateTime;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            LocalDate localDate = this.date;
            return iHashCode3 + (localDate != null ? localDate.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(userId=" + this.userId + ", lastSelectedParkId=" + this.lastSelectedParkId + ", lastSelectedParkDateTime=" + this.lastSelectedParkDateTime + ", date=" + this.date + ")";
        }
    }

    public GetParksPayload(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetParksPayload copy$default(GetParksPayload getParksPayload, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParameters = getParksPayload.queryParameters;
        }
        return getParksPayload.copy(queryParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    public final GetParksPayload copy(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetParksPayload(queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetParksPayload) && Intrinsics.areEqual(this.queryParameters, ((GetParksPayload) other).queryParameters);
    }

    @NotNull
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    public int hashCode() {
        return this.queryParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetParksPayload(queryParameters=" + this.queryParameters + ")";
    }
}
