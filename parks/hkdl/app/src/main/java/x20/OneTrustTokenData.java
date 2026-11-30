package x20;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x20.o, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lx20/o;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lx20/q;", "createOneTrustToken", "Lx20/q;", "a", "()Lx20/q;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OneTrustTokenData {

    @SerializedName("createOneTrustToken")
    private final OneTrustTokenResult createOneTrustToken;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OneTrustTokenResult getCreateOneTrustToken() {
        return this.createOneTrustToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OneTrustTokenData) && Intrinsics.areEqual(this.createOneTrustToken, ((OneTrustTokenData) other).createOneTrustToken);
    }

    public int hashCode() {
        OneTrustTokenResult oneTrustTokenResult = this.createOneTrustToken;
        if (oneTrustTokenResult == null) {
            return 0;
        }
        return oneTrustTokenResult.hashCode();
    }

    public String toString() {
        return "OneTrustTokenData(createOneTrustToken=" + this.createOneTrustToken + ")";
    }
}
