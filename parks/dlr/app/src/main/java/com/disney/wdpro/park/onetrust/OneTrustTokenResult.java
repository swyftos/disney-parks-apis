package com.disney.wdpro.park.onetrust;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.onetrust.q, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/onetrust/q;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "a", "idType", "b", "oneTrustToken", "c", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneTrustTokenResult {
    public static final int $stable = 0;

    @SerializedName("id")
    @Nullable
    private final String id;

    @SerializedName("idType")
    @Nullable
    private final String idType;

    @SerializedName("oneTrustToken")
    @Nullable
    private final String oneTrustToken;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIdType() {
        return this.idType;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOneTrustToken() {
        return this.oneTrustToken;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneTrustTokenResult)) {
            return false;
        }
        OneTrustTokenResult oneTrustTokenResult = (OneTrustTokenResult) other;
        return Intrinsics.areEqual(this.id, oneTrustTokenResult.id) && Intrinsics.areEqual(this.idType, oneTrustTokenResult.idType) && Intrinsics.areEqual(this.oneTrustToken, oneTrustTokenResult.oneTrustToken);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.idType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.oneTrustToken;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OneTrustTokenResult(id=" + this.id + ", idType=" + this.idType + ", oneTrustToken=" + this.oneTrustToken + ")";
    }
}
