package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lco/ujet/android/api/request/SendTextRequest;", "", "", "text", "Ljava/lang/String;", "", "smartActionId", "Ljava/lang/Integer;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SendTextRequest {

    @SerializedName("smart_action_id")
    private Integer smartActionId;

    @SerializedName("text")
    private String text;

    public SendTextRequest(String text, Integer num) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.smartActionId = num;
    }
}
