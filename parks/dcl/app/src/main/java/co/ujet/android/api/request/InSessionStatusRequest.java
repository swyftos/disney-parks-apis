package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/request/InSessionStatusRequest;", "", "", "status", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InSessionStatusRequest {

    @SerializedName("status")
    private String status;

    public InSessionStatusRequest(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
    }
}
