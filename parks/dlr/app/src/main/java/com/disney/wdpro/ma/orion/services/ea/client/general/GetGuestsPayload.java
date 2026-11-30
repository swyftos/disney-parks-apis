package com.disney.wdpro.ma.orion.services.ea.client.general;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload;", "", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload$QueryParameters;)V", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload$QueryParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetGuestsPayload {

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload$QueryParameters;", "", "userId", "", "productType", "productId", "experienceId", "parkId", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;)V", "getUserId", "()Ljava/lang/String;", "getProductType", "getProductId", "getExperienceId", "getParkId", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate date;

        @Nullable
        private final String experienceId;

        @Nullable
        private final String parkId;

        @Nullable
        private final String productId;

        @Nullable
        private final String productType;

        @NotNull
        private final String userId;

        public QueryParameters(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable LocalDate localDate) {
            Intrinsics.checkNotNullParameter(str, "userId");
            this.userId = str;
            this.productType = str2;
            this.productId = str3;
            this.experienceId = str4;
            this.parkId = str5;
            this.date = localDate;
        }

        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, String str2, String str3, String str4, String str5, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.userId;
            }
            if ((i & 2) != 0) {
                str2 = queryParameters.productType;
            }
            if ((i & 4) != 0) {
                str3 = queryParameters.productId;
            }
            if ((i & 8) != 0) {
                str4 = queryParameters.experienceId;
            }
            if ((i & 16) != 0) {
                str5 = queryParameters.parkId;
            }
            if ((i & 32) != 0) {
                localDate = queryParameters.date;
            }
            String str6 = str5;
            LocalDate localDate2 = localDate;
            return queryParameters.copy(str, str2, str3, str4, str6, localDate2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductType() {
            return this.productType;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getExperienceId() {
            return this.experienceId;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final QueryParameters copy(@NotNull String userId, @Nullable String productType, @Nullable String productId, @Nullable String experienceId, @Nullable String parkId, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            return new QueryParameters(userId, productType, productId, experienceId, parkId, date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.userId, queryParameters.userId) && Intrinsics.areEqual(this.productType, queryParameters.productType) && Intrinsics.areEqual(this.productId, queryParameters.productId) && Intrinsics.areEqual(this.experienceId, queryParameters.experienceId) && Intrinsics.areEqual(this.parkId, queryParameters.parkId) && Intrinsics.areEqual(this.date, queryParameters.date);
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final String getExperienceId() {
            return this.experienceId;
        }

        @Nullable
        public final String getParkId() {
            return this.parkId;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        public final String getProductType() {
            return this.productType;
        }

        @NotNull
        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iHashCode = this.userId.hashCode() * 31;
            String str = this.productType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.productId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.experienceId;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.parkId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            LocalDate localDate = this.date;
            return iHashCode5 + (localDate != null ? localDate.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(userId=" + this.userId + ", productType=" + this.productType + ", productId=" + this.productId + ", experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", date=" + this.date + ")";
        }
    }

    public GetGuestsPayload(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetGuestsPayload copy$default(GetGuestsPayload getGuestsPayload, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParameters = getGuestsPayload.queryParameters;
        }
        return getGuestsPayload.copy(queryParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    public final GetGuestsPayload copy(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetGuestsPayload(queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetGuestsPayload) && Intrinsics.areEqual(this.queryParameters, ((GetGuestsPayload) other).queryParameters);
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
        return "GetGuestsPayload(queryParameters=" + this.queryParameters + ")";
    }
}
