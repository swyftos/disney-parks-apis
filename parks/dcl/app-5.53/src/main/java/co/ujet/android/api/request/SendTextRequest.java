package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lco/ujet/android/api/request/SendTextRequest;", "", "", MessagingConstants.ContentCard.UIKeys.TEXT, "Ljava/lang/String;", "", "smartActionId", "Ljava/lang/Integer;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SendTextRequest {

    @SerializedName("smart_action_id")
    private Integer smartActionId;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
    private String text;

    public SendTextRequest(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, MessagingConstants.ContentCard.UIKeys.TEXT);
        this.text = str;
        this.smartActionId = num;
    }
}
