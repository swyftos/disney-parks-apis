package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lco/ujet/android/api/request/CallUpdateRequest;", "", "<init>", "()V", "Lco/ujet/android/api/request/CallUpdateRequest$Call;", "call", "Lco/ujet/android/api/request/CallUpdateRequest$Call;", "Call", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallUpdateRequest {

    @SerializedName("call")
    private Call call;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lco/ujet/android/api/request/CallUpdateRequest$Call;", "", "<init>", "()V", "", "status", "Ljava/lang/String;", "failReason", "failDetails", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Call {

        @SerializedName("fail_details")
        private String failDetails;

        @SerializedName("fail_reason")
        private String failReason;

        @SerializedName("status")
        private String status;

        public Call() {
        }

        public Call(CallStatus status, CallFailReason callFailReason, String str) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status.a;
            this.failReason = callFailReason != null ? callFailReason.a : null;
            this.failDetails = str;
        }
    }

    public CallUpdateRequest() {
    }

    public CallUpdateRequest(CallStatus status, CallFailReason callFailReason, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.call = new Call(status, callFailReason, str);
    }
}
