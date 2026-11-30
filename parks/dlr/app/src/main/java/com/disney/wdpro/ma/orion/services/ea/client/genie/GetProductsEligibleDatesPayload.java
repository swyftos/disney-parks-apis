package com.disney.wdpro.ma.orion.services.ea.client.genie;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload;", "", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload$QueryParameters;)V", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload$QueryParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetProductsEligibleDatesPayload {

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload$QueryParameters;", "", "dateToSelect", "Ljava/time/LocalDate;", "orderId", "", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;)V", "getDateToSelect", "()Ljava/time/LocalDate;", "getOrderId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate dateToSelect;

        @Nullable
        private final String orderId;

        public QueryParameters(@Nullable LocalDate localDate, @Nullable String str) {
            this.dateToSelect = localDate;
            this.orderId = str;
        }

        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, LocalDate localDate, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = queryParameters.dateToSelect;
            }
            if ((i & 2) != 0) {
                str = queryParameters.orderId;
            }
            return queryParameters.copy(localDate, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDateToSelect() {
            return this.dateToSelect;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final QueryParameters copy(@Nullable LocalDate dateToSelect, @Nullable String orderId) {
            return new QueryParameters(dateToSelect, orderId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.dateToSelect, queryParameters.dateToSelect) && Intrinsics.areEqual(this.orderId, queryParameters.orderId);
        }

        @Nullable
        public final LocalDate getDateToSelect() {
            return this.dateToSelect;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public int hashCode() {
            LocalDate localDate = this.dateToSelect;
            int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
            String str = this.orderId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryParameters(dateToSelect=" + this.dateToSelect + ", orderId=" + this.orderId + ")";
        }
    }

    public GetProductsEligibleDatesPayload(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetProductsEligibleDatesPayload copy$default(GetProductsEligibleDatesPayload getProductsEligibleDatesPayload, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParameters = getProductsEligibleDatesPayload.queryParameters;
        }
        return getProductsEligibleDatesPayload.copy(queryParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    public final GetProductsEligibleDatesPayload copy(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetProductsEligibleDatesPayload(queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetProductsEligibleDatesPayload) && Intrinsics.areEqual(this.queryParameters, ((GetProductsEligibleDatesPayload) other).queryParameters);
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
        return "GetProductsEligibleDatesPayload(queryParameters=" + this.queryParameters + ")";
    }
}
