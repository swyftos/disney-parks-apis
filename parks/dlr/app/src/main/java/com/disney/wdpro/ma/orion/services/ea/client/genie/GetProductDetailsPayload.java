package com.disney.wdpro.ma.orion.services.ea.client.genie;

import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload;", "", "queryParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload$QueryParameters;)V", "getQueryParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload$QueryParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetProductDetailsPayload {

    @NotNull
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload$QueryParameters;", "", "guestIds", "", "", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/util/List;Ljava/time/LocalDate;)V", "getGuestIds", "()Ljava/util/List;", "getDate", "()Ljava/time/LocalDate;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {

        @Nullable
        private final LocalDate date;

        @NotNull
        private final List<String> guestIds;

        public QueryParameters(@NotNull List<String> list, @Nullable LocalDate localDate) {
            Intrinsics.checkNotNullParameter(list, "guestIds");
            this.guestIds = list;
            this.date = localDate;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, List list, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                list = queryParameters.guestIds;
            }
            if ((i & 2) != 0) {
                localDate = queryParameters.date;
            }
            return queryParameters.copy(list, localDate);
        }

        @NotNull
        public final List<String> component1() {
            return this.guestIds;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final QueryParameters copy(@NotNull List<String> guestIds, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            return new QueryParameters(guestIds, date);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.guestIds, queryParameters.guestIds) && Intrinsics.areEqual(this.date, queryParameters.date);
        }

        @Nullable
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public int hashCode() {
            int iHashCode = this.guestIds.hashCode() * 31;
            LocalDate localDate = this.date;
            return iHashCode + (localDate == null ? 0 : localDate.hashCode());
        }

        @NotNull
        public String toString() {
            return "QueryParameters(guestIds=" + this.guestIds + ", date=" + this.date + ")";
        }
    }

    public GetProductDetailsPayload(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetProductDetailsPayload copy$default(GetProductDetailsPayload getProductDetailsPayload, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParameters = getProductDetailsPayload.queryParameters;
        }
        return getProductDetailsPayload.copy(queryParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    @NotNull
    public final GetProductDetailsPayload copy(@NotNull QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetProductDetailsPayload(queryParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetProductDetailsPayload) && Intrinsics.areEqual(this.queryParameters, ((GetProductDetailsPayload) other).queryParameters);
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
        return "GetProductDetailsPayload(queryParameters=" + this.queryParameters + ")";
    }
}
