package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWCSGraphQLModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/ResponseData;", "", EWCSService.OPERATION_NAME, "Lcom/go/disney/disneycruise/athome/ewcs/CreateOneTrustTokenResponse;", "<init>", "(Lcom/go/disney/disneycruise/athome/ewcs/CreateOneTrustTokenResponse;)V", "getCreateOneTrustToken", "()Lcom/go/disney/disneycruise/athome/ewcs/CreateOneTrustTokenResponse;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ResponseData {
    public static final int $stable = 0;
    private final CreateOneTrustTokenResponse createOneTrustToken;

    public static /* synthetic */ ResponseData copy$default(ResponseData responseData, CreateOneTrustTokenResponse createOneTrustTokenResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            createOneTrustTokenResponse = responseData.createOneTrustToken;
        }
        return responseData.copy(createOneTrustTokenResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CreateOneTrustTokenResponse getCreateOneTrustToken() {
        return this.createOneTrustToken;
    }

    public final ResponseData copy(CreateOneTrustTokenResponse createOneTrustToken) {
        return new ResponseData(createOneTrustToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResponseData) && Intrinsics.areEqual(this.createOneTrustToken, ((ResponseData) other).createOneTrustToken);
    }

    public int hashCode() {
        CreateOneTrustTokenResponse createOneTrustTokenResponse = this.createOneTrustToken;
        if (createOneTrustTokenResponse == null) {
            return 0;
        }
        return createOneTrustTokenResponse.hashCode();
    }

    public String toString() {
        return "ResponseData(createOneTrustToken=" + this.createOneTrustToken + ")";
    }

    public ResponseData(CreateOneTrustTokenResponse createOneTrustTokenResponse) {
        this.createOneTrustToken = createOneTrustTokenResponse;
    }

    public final CreateOneTrustTokenResponse getCreateOneTrustToken() {
        return this.createOneTrustToken;
    }
}
