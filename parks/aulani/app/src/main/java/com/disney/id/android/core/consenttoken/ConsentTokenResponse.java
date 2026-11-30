package com.disney.id.android.core.consenttoken;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConsentToken.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/core/consenttoken/ConsentTokenResponse;", "", "id", "", DeepLinkResortHybrid.ID_TYPE, "oneTrustToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIdType", "getOneTrustToken", "toConsentToken", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class ConsentTokenResponse {
    public static final int $stable = 0;
    private final String id;
    private final String idType;
    private final String oneTrustToken;

    public static /* synthetic */ ConsentTokenResponse copy$default(ConsentTokenResponse consentTokenResponse, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = consentTokenResponse.id;
        }
        if ((i & 2) != 0) {
            str2 = consentTokenResponse.idType;
        }
        if ((i & 4) != 0) {
            str3 = consentTokenResponse.oneTrustToken;
        }
        return consentTokenResponse.copy(str, str2, str3);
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

    public final ConsentTokenResponse copy(String id, String idType, String oneTrustToken) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(idType, DeepLinkResortHybrid.ID_TYPE);
        Intrinsics.checkNotNullParameter(oneTrustToken, "oneTrustToken");
        return new ConsentTokenResponse(id, idType, oneTrustToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentTokenResponse)) {
            return false;
        }
        ConsentTokenResponse consentTokenResponse = (ConsentTokenResponse) other;
        return Intrinsics.areEqual(this.id, consentTokenResponse.id) && Intrinsics.areEqual(this.idType, consentTokenResponse.idType) && Intrinsics.areEqual(this.oneTrustToken, consentTokenResponse.oneTrustToken);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.idType.hashCode()) * 31) + this.oneTrustToken.hashCode();
    }

    public String toString() {
        return "ConsentTokenResponse(id=" + this.id + ", idType=" + this.idType + ", oneTrustToken=" + this.oneTrustToken + ")";
    }

    public ConsentTokenResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, DeepLinkResortHybrid.ID_TYPE);
        Intrinsics.checkNotNullParameter(str3, "oneTrustToken");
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

    public final ConsentToken toConsentToken() {
        return new ConsentToken(this.id, this.idType, this.oneTrustToken);
    }
}
