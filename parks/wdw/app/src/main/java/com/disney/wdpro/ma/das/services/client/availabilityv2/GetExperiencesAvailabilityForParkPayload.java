package com.disney.wdpro.ma.das.services.client.availabilityv2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload;", _UrlKt.FRAGMENT_ENCODE_SET, "pathParameters", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload$PathParameters;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload$PathParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload$PathParameters;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "PathParameters", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetExperiencesAvailabilityForParkPayload {

    @NotNull
    private final PathParameters pathParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload$PathParameters;", _UrlKt.FRAGMENT_ENCODE_SET, "parkId", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String parkId;

        public PathParameters(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "parkId");
            this.parkId = str;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.parkId;
            }
            return pathParameters.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final PathParameters copy(@NotNull String parkId) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new PathParameters(parkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.parkId, ((PathParameters) other).parkId);
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return this.parkId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(parkId=" + this.parkId + ")";
        }
    }

    public GetExperiencesAvailabilityForParkPayload(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        this.pathParameters = pathParameters;
    }

    public static /* synthetic */ GetExperiencesAvailabilityForParkPayload copy$default(GetExperiencesAvailabilityForParkPayload getExperiencesAvailabilityForParkPayload, PathParameters pathParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = getExperiencesAvailabilityForParkPayload.pathParameters;
        }
        return getExperiencesAvailabilityForParkPayload.copy(pathParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    public final GetExperiencesAvailabilityForParkPayload copy(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        return new GetExperiencesAvailabilityForParkPayload(pathParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetExperiencesAvailabilityForParkPayload) && Intrinsics.areEqual(this.pathParameters, ((GetExperiencesAvailabilityForParkPayload) other).pathParameters);
    }

    @NotNull
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    public int hashCode() {
        return this.pathParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetExperiencesAvailabilityForParkPayload(pathParameters=" + this.pathParameters + ")";
    }
}
