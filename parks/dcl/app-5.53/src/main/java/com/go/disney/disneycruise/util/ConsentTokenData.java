package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConsentTokenData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/util/ConsentTokenData;", "", "", "oneTrustToken", AnalyticsConstants.EVENT_ID, "idType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOneTrustToken", "getId", "getIdType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ConsentTokenData {
    public static final int $stable = 0;
    private final String id;
    private final String idType;
    private final String oneTrustToken;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentTokenData)) {
            return false;
        }
        ConsentTokenData consentTokenData = (ConsentTokenData) other;
        return Intrinsics.areEqual(this.oneTrustToken, consentTokenData.oneTrustToken) && Intrinsics.areEqual(this.id, consentTokenData.id) && Intrinsics.areEqual(this.idType, consentTokenData.idType);
    }

    public int hashCode() {
        return (((this.oneTrustToken.hashCode() * 31) + this.id.hashCode()) * 31) + this.idType.hashCode();
    }

    public String toString() {
        return "ConsentTokenData(oneTrustToken=" + this.oneTrustToken + ", id=" + this.id + ", idType=" + this.idType + ')';
    }

    public ConsentTokenData(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "oneTrustToken");
        Intrinsics.checkNotNullParameter(str2, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(str3, "idType");
        this.oneTrustToken = str;
        this.id = str2;
        this.idType = str3;
    }

    public final String getOneTrustToken() {
        return this.oneTrustToken;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdType() {
        return this.idType;
    }
}
