package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lco/ujet/android/api/request/CobrowseCreateRequest;", "", "", "from", "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "code", "getCode", "nonce", "getNonce", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class CobrowseCreateRequest {

    @SerializedName("code")
    private final String code;

    @SerializedName("from")
    private final String from;

    @SerializedName("nonce")
    private final String nonce;

    public CobrowseCreateRequest(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "from");
        Intrinsics.checkNotNullParameter(str2, "code");
        Intrinsics.checkNotNullParameter(str3, "nonce");
        this.from = str;
        this.code = str2;
        this.nonce = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CobrowseCreateRequest)) {
            return false;
        }
        CobrowseCreateRequest cobrowseCreateRequest = (CobrowseCreateRequest) obj;
        return Intrinsics.areEqual(this.from, cobrowseCreateRequest.from) && Intrinsics.areEqual(this.code, cobrowseCreateRequest.code) && Intrinsics.areEqual(this.nonce, cobrowseCreateRequest.nonce);
    }

    public final int hashCode() {
        return this.nonce.hashCode() + ((this.code.hashCode() + (this.from.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CobrowseCreateRequest(from=" + this.from + ", code=" + this.code + ", nonce=" + this.nonce + ")";
    }
}
