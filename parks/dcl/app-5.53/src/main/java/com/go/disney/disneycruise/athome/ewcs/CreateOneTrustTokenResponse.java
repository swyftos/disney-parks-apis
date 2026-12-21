package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWCSGraphQLModels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/CreateOneTrustTokenResponse;", "", AnalyticsConstants.EVENT_ID, "", "idType", "oneTrustToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIdType", "getOneTrustToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CreateOneTrustTokenResponse {
    public static final int $stable = 0;
    private final String id;
    private final String idType;
    private final String oneTrustToken;

    public static /* synthetic */ CreateOneTrustTokenResponse copy$default(CreateOneTrustTokenResponse createOneTrustTokenResponse, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createOneTrustTokenResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = createOneTrustTokenResponse.idType;
        }
        if ((i & 4) != 0) {
            str3 = createOneTrustTokenResponse.oneTrustToken;
        }
        return createOneTrustTokenResponse.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdType() {
        return this.idType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneTrustToken() {
        return this.oneTrustToken;
    }

    public final CreateOneTrustTokenResponse copy(String id, String idType, String oneTrustToken) {
        return new CreateOneTrustTokenResponse(id, idType, oneTrustToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOneTrustTokenResponse)) {
            return false;
        }
        CreateOneTrustTokenResponse createOneTrustTokenResponse = (CreateOneTrustTokenResponse) other;
        return Intrinsics.areEqual(this.id, createOneTrustTokenResponse.id) && Intrinsics.areEqual(this.idType, createOneTrustTokenResponse.idType) && Intrinsics.areEqual(this.oneTrustToken, createOneTrustTokenResponse.oneTrustToken);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.idType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oneTrustToken;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CreateOneTrustTokenResponse(id=" + this.id + ", idType=" + this.idType + ", oneTrustToken=" + this.oneTrustToken + ")";
    }

    public CreateOneTrustTokenResponse(String str, String str2, String str3) {
        this.id = str;
        this.idType = str2;
        this.oneTrustToken = str3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getOneTrustToken() {
        return this.oneTrustToken;
    }
}
