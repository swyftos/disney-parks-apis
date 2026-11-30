package au;

import eu.CreateTicketAssociationBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: au.n, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lau/n;", StringUtils.EMPTY, "Lau/n$a;", "pathParameters", "Leu/c;", "requestBody", "<init>", "(Lau/n$a;Leu/c;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lau/n$a;", "a", "()Lau/n$a;", "Leu/c;", "b", "()Leu/c;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateGuestProductAssociationPayload {

    @NotNull
    private final PathParameters pathParameters;

    @NotNull
    private final CreateTicketAssociationBody requestBody;

    /* JADX INFO: renamed from: au.n$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lau/n$a;", StringUtils.EMPTY, StringUtils.EMPTY, "guestId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String guestId;

        public PathParameters(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "guestId");
            this.guestId = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.guestId, ((PathParameters) other).guestId);
        }

        public int hashCode() {
            return this.guestId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(guestId=" + this.guestId + ")";
        }
    }

    public UpdateGuestProductAssociationPayload(@NotNull PathParameters pathParameters, @NotNull CreateTicketAssociationBody createTicketAssociationBody) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        Intrinsics.checkNotNullParameter(createTicketAssociationBody, "requestBody");
        this.pathParameters = pathParameters;
        this.requestBody = createTicketAssociationBody;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CreateTicketAssociationBody getRequestBody() {
        return this.requestBody;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateGuestProductAssociationPayload)) {
            return false;
        }
        UpdateGuestProductAssociationPayload updateGuestProductAssociationPayload = (UpdateGuestProductAssociationPayload) other;
        return Intrinsics.areEqual(this.pathParameters, updateGuestProductAssociationPayload.pathParameters) && Intrinsics.areEqual(this.requestBody, updateGuestProductAssociationPayload.requestBody);
    }

    public int hashCode() {
        return (this.pathParameters.hashCode() * 31) + this.requestBody.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateGuestProductAssociationPayload(pathParameters=" + this.pathParameters + ", requestBody=" + this.requestBody + ")";
    }
}
