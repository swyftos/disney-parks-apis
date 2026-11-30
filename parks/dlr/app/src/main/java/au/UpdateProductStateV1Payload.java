package au;

import eu.UpdateProductBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: au.r, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lau/r;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lau/r$a;", "pathParameters", "Lau/r$a;", "a", "()Lau/r$a;", "Leu/f;", "requestBody", "Leu/f;", "b", "()Leu/f;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateProductStateV1Payload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final UpdateProductBody requestBody;

    /* JADX INFO: renamed from: au.r$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lau/r$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "guestId", "Ljava/lang/String;", "a", "xbandId", "b", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String guestId;

        @NotNull
        private final String xbandId;

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getXbandId() {
            return this.xbandId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PathParameters)) {
                return false;
            }
            PathParameters pathParameters = (PathParameters) other;
            return Intrinsics.areEqual(this.guestId, pathParameters.guestId) && Intrinsics.areEqual(this.xbandId, pathParameters.xbandId);
        }

        public int hashCode() {
            return (this.guestId.hashCode() * 31) + this.xbandId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(guestId=" + this.guestId + ", xbandId=" + this.xbandId + ")";
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final UpdateProductBody getRequestBody() {
        return this.requestBody;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateProductStateV1Payload)) {
            return false;
        }
        UpdateProductStateV1Payload updateProductStateV1Payload = (UpdateProductStateV1Payload) other;
        return Intrinsics.areEqual(this.pathParameters, updateProductStateV1Payload.pathParameters) && Intrinsics.areEqual(this.requestBody, updateProductStateV1Payload.requestBody);
    }

    public int hashCode() {
        return (this.pathParameters.hashCode() * 31) + this.requestBody.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateProductStateV1Payload(pathParameters=" + this.pathParameters + ", requestBody=" + this.requestBody + ")";
    }
}
