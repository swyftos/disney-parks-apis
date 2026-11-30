package com.disney.wdpro.ma.das.services.client.entitlementv2;

import com.disney.wdpro.ma.das.services.models.CreateBookingRequestBodyV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlementv2/CreateBookingPayload;", _UrlKt.FRAGMENT_ENCODE_SET, "requestBody", "Lcom/disney/wdpro/ma/das/services/models/CreateBookingRequestBodyV2;", "<init>", "(Lcom/disney/wdpro/ma/das/services/models/CreateBookingRequestBodyV2;)V", "getRequestBody", "()Lcom/disney/wdpro/ma/das/services/models/CreateBookingRequestBodyV2;", "component1", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateBookingPayload {

    @NotNull
    private final CreateBookingRequestBodyV2 requestBody;

    public CreateBookingPayload(@NotNull CreateBookingRequestBodyV2 createBookingRequestBodyV2) {
        Intrinsics.checkNotNullParameter(createBookingRequestBodyV2, "requestBody");
        this.requestBody = createBookingRequestBodyV2;
    }

    public static /* synthetic */ CreateBookingPayload copy$default(CreateBookingPayload createBookingPayload, CreateBookingRequestBodyV2 createBookingRequestBodyV2, int i, Object obj) {
        if ((i & 1) != 0) {
            createBookingRequestBodyV2 = createBookingPayload.requestBody;
        }
        return createBookingPayload.copy(createBookingRequestBodyV2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CreateBookingRequestBodyV2 getRequestBody() {
        return this.requestBody;
    }

    @NotNull
    public final CreateBookingPayload copy(@NotNull CreateBookingRequestBodyV2 requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        return new CreateBookingPayload(requestBody);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreateBookingPayload) && Intrinsics.areEqual(this.requestBody, ((CreateBookingPayload) other).requestBody);
    }

    @NotNull
    public final CreateBookingRequestBodyV2 getRequestBody() {
        return this.requestBody;
    }

    public int hashCode() {
        return this.requestBody.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreateBookingPayload(requestBody=" + this.requestBody + ")";
    }
}
