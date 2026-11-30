package com.disney.wdpro.ma.orion.services.ea.client.flexv2;

import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexOfferRequestBodyV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferPayload;", "", "requestBody", "Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexOfferRequestBodyV2;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexOfferRequestBodyV2;)V", "getRequestBody", "()Lcom/disney/wdpro/ma/orion/services/ea/models/CreateFlexOfferRequestBodyV2;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateFlexOfferPayload {

    @NotNull
    private final CreateFlexOfferRequestBodyV2 requestBody;

    public CreateFlexOfferPayload(@NotNull CreateFlexOfferRequestBodyV2 createFlexOfferRequestBodyV2) {
        Intrinsics.checkNotNullParameter(createFlexOfferRequestBodyV2, "requestBody");
        this.requestBody = createFlexOfferRequestBodyV2;
    }

    public static /* synthetic */ CreateFlexOfferPayload copy$default(CreateFlexOfferPayload createFlexOfferPayload, CreateFlexOfferRequestBodyV2 createFlexOfferRequestBodyV2, int i, Object obj) {
        if ((i & 1) != 0) {
            createFlexOfferRequestBodyV2 = createFlexOfferPayload.requestBody;
        }
        return createFlexOfferPayload.copy(createFlexOfferRequestBodyV2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CreateFlexOfferRequestBodyV2 getRequestBody() {
        return this.requestBody;
    }

    @NotNull
    public final CreateFlexOfferPayload copy(@NotNull CreateFlexOfferRequestBodyV2 requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        return new CreateFlexOfferPayload(requestBody);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreateFlexOfferPayload) && Intrinsics.areEqual(this.requestBody, ((CreateFlexOfferPayload) other).requestBody);
    }

    @NotNull
    public final CreateFlexOfferRequestBodyV2 getRequestBody() {
        return this.requestBody;
    }

    public int hashCode() {
        return this.requestBody.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateFlexOfferPayload(requestBody=" + this.requestBody + ")";
    }
}
