package com.disney.wdpro.ma.orion.services.ea.client.genie;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload;", "", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload$QueryParameters;)V", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload$QueryParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GenieGetGuestsPayload {

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload$QueryParameters;", "", "productId", "", "orderId", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;)V", "getProductId", "()Ljava/lang/String;", "getOrderId", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate date;

        @Nullable
        private final String orderId;

        @NotNull
        private final String productId;

        public QueryParameters(@NotNull String str, @Nullable String str2, @Nullable LocalDate localDate) {
            Intrinsics.checkNotNullParameter(str, "productId");
            this.productId = str;
            this.orderId = str2;
            this.date = localDate;
        }

        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, String str, String str2, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queryParameters.productId;
            }
            if ((i & 2) != 0) {
                str2 = queryParameters.orderId;
            }
            if ((i & 4) != 0) {
                localDate = queryParameters.date;
            }
            return queryParameters.copy(str, str2, localDate);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final QueryParameters copy(@NotNull String productId, @Nullable String orderId, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            return new QueryParameters(productId, orderId, date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.productId, queryParameters.productId) && Intrinsics.areEqual(this.orderId, queryParameters.orderId) && Intrinsics.areEqual(this.date, queryParameters.date);
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int iHashCode = this.productId.hashCode() * 31;
            String str = this.orderId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LocalDate localDate = this.date;
            return iHashCode2 + (localDate != null ? localDate.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(productId=" + this.productId + ", orderId=" + this.orderId + ", date=" + this.date + ")";
        }
    }

    public GenieGetGuestsPayload(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GenieGetGuestsPayload copy$default(GenieGetGuestsPayload genieGetGuestsPayload, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParameters = genieGetGuestsPayload.queryParameters;
        }
        return genieGetGuestsPayload.copy(queryParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    public final GenieGetGuestsPayload copy(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GenieGetGuestsPayload(queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GenieGetGuestsPayload) && Intrinsics.areEqual(this.queryParameters, ((GenieGetGuestsPayload) other).queryParameters);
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
        return "GenieGetGuestsPayload(queryParameters=" + this.queryParameters + ")";
    }
}
