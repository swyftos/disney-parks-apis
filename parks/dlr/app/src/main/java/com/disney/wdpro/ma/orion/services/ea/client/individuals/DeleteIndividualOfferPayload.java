package com.disney.wdpro.ma.orion.services.ea.client.individuals;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload;", "", "pathParameters", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload$PathParameters;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload$PathParameters;)V", "getPathParameters", "()Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload$PathParameters;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PathParameters", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeleteIndividualOfferPayload {

    @NotNull
    private final PathParameters pathParameters;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload$PathParameters;", "", "offerId", "", "<init>", "(Ljava/lang/String;)V", "getOfferId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PathParameters {

        @NotNull
        private final String offerId;

        public PathParameters(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "offerId");
            this.offerId = str;
        }

        public static /* synthetic */ PathParameters copy$default(PathParameters pathParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pathParameters.offerId;
            }
            return pathParameters.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        public final PathParameters copy(@NotNull String offerId) {
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            return new PathParameters(offerId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PathParameters) && Intrinsics.areEqual(this.offerId, ((PathParameters) other).offerId);
        }

        @NotNull
        public final String getOfferId() {
            return this.offerId;
        }

        public int hashCode() {
            return this.offerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PathParameters(offerId=" + this.offerId + ")";
        }
    }

    public DeleteIndividualOfferPayload(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        this.pathParameters = pathParameters;
    }

    public static /* synthetic */ DeleteIndividualOfferPayload copy$default(DeleteIndividualOfferPayload deleteIndividualOfferPayload, PathParameters pathParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            pathParameters = deleteIndividualOfferPayload.pathParameters;
        }
        return deleteIndividualOfferPayload.copy(pathParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PathParameters getPathParameters() {
        return this.pathParameters;
    }

    @NotNull
    public final DeleteIndividualOfferPayload copy(@NotNull PathParameters pathParameters) {
        Intrinsics.checkNotNullParameter(pathParameters, "pathParameters");
        return new DeleteIndividualOfferPayload(pathParameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeleteIndividualOfferPayload) && Intrinsics.areEqual(this.pathParameters, ((DeleteIndividualOfferPayload) other).pathParameters);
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
        return "DeleteIndividualOfferPayload(pathParameters=" + this.pathParameters + ")";
    }
}
