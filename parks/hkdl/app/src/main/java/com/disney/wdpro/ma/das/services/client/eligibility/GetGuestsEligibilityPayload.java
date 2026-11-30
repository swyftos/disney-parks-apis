package com.disney.wdpro.ma.das.services.client.eligibility;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload;", "", "queryParameters", "Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;)V", "getQueryParameters", "()Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "QueryParameters", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetGuestsEligibilityPayload {
    private final QueryParameters queryParameters;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/eligibility/GetGuestsEligibilityPayload$QueryParameters;", "", "guestIds", "", "", "primaryGuestId", "experienceId", "parkId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "getPrimaryGuestId", "()Ljava/lang/String;", "getExperienceId", "getParkId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class QueryParameters {
        private final String experienceId;
        private final List<String> guestIds;
        private final String parkId;
        private final String primaryGuestId;

        public QueryParameters(List<String> list, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(list, "guestIds");
            Intrinsics.checkNotNullParameter(str, "primaryGuestId");
            Intrinsics.checkNotNullParameter(str2, "experienceId");
            Intrinsics.checkNotNullParameter(str3, "parkId");
            this.guestIds = list;
            this.primaryGuestId = str;
            this.experienceId = str2;
            this.parkId = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueryParameters copy$default(QueryParameters queryParameters, List list, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = queryParameters.guestIds;
            }
            if ((i & 2) != 0) {
                str = queryParameters.primaryGuestId;
            }
            if ((i & 4) != 0) {
                str2 = queryParameters.experienceId;
            }
            if ((i & 8) != 0) {
                str3 = queryParameters.parkId;
            }
            return queryParameters.copy(list, str, str2, str3);
        }

        public final List<String> component1() {
            return this.guestIds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrimaryGuestId() {
            return this.primaryGuestId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExperienceId() {
            return this.experienceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        public final QueryParameters copy(List<String> guestIds, String primaryGuestId, String experienceId, String parkId) {
            Intrinsics.checkNotNullParameter(guestIds, "guestIds");
            Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
            Intrinsics.checkNotNullParameter(experienceId, "experienceId");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new QueryParameters(guestIds, primaryGuestId, experienceId, parkId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryParameters)) {
                return false;
            }
            QueryParameters queryParameters = (QueryParameters) other;
            return Intrinsics.areEqual(this.guestIds, queryParameters.guestIds) && Intrinsics.areEqual(this.primaryGuestId, queryParameters.primaryGuestId) && Intrinsics.areEqual(this.experienceId, queryParameters.experienceId) && Intrinsics.areEqual(this.parkId, queryParameters.parkId);
        }

        public final String getExperienceId() {
            return this.experienceId;
        }

        public final List<String> getGuestIds() {
            return this.guestIds;
        }

        public final String getParkId() {
            return this.parkId;
        }

        public final String getPrimaryGuestId() {
            return this.primaryGuestId;
        }

        public int hashCode() {
            return (((((this.guestIds.hashCode() * 31) + this.primaryGuestId.hashCode()) * 31) + this.experienceId.hashCode()) * 31) + this.parkId.hashCode();
        }

        public String toString() {
            return "QueryParameters(guestIds=" + this.guestIds + ", primaryGuestId=" + this.primaryGuestId + ", experienceId=" + this.experienceId + ", parkId=" + this.parkId + ")";
        }
    }

    public GetGuestsEligibilityPayload(QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        this.queryParameters = queryParameters;
    }

    public static /* synthetic */ GetGuestsEligibilityPayload copy$default(GetGuestsEligibilityPayload getGuestsEligibilityPayload, QueryParameters queryParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            queryParameters = getGuestsEligibilityPayload.queryParameters;
        }
        return getGuestsEligibilityPayload.copy(queryParameters);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    public final GetGuestsEligibilityPayload copy(QueryParameters queryParameters) {
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        return new GetGuestsEligibilityPayload(queryParameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetGuestsEligibilityPayload) && Intrinsics.areEqual(this.queryParameters, ((GetGuestsEligibilityPayload) other).queryParameters);
    }

    public final QueryParameters getQueryParameters() {
        return this.queryParameters;
    }

    public int hashCode() {
        return this.queryParameters.hashCode();
    }

    public String toString() {
        return "GetGuestsEligibilityPayload(queryParameters=" + this.queryParameters + ")";
    }
}
