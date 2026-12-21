package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lco/ujet/android/api/request/ChatUpdateRequest;", "", "Lco/ujet/android/api/request/ChatUpdateRequest$Chat;", "chat", "Lco/ujet/android/api/request/ChatUpdateRequest$Chat;", "getChat", "()Lco/ujet/android/api/request/ChatUpdateRequest$Chat;", "Chat", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatUpdateRequest {

    @SerializedName("chat")
    private final Chat chat;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lco/ujet/android/api/request/ChatUpdateRequest$Chat;", "", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "postSessionTransferStatus", "getPostSessionTransferStatus", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Chat {

        @SerializedName("post_session_transfer_status")
        private final String postSessionTransferStatus;

        @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
        private final String status;

        public Chat(String str, String str2) {
            this.status = str;
            this.postSessionTransferStatus = str2;
        }
    }

    public ChatUpdateRequest() {
        this.chat = new Chat(null, null);
    }

    public ChatUpdateRequest(String str, String str2) {
        this.chat = new Chat(str, str2);
    }
}
