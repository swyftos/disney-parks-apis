package co.ujet.android.data.model;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lco/ujet/android/data/model/ChatTranscriptResponse;", "", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "", "chatTranscriptId", "failedReason", "chatId", "transcriptRequestedCount", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "getFailedReason", "getChatId", "getTranscriptRequestedCount", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ChatTranscriptResponse {
    public File a;
    public String b;

    @SerializedName("chat_id")
    private final Integer chatId;

    @SerializedName("chat_transcript_id")
    private final Integer chatTranscriptId;

    @SerializedName("failed_reason")
    private final String failedReason;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private final String status;

    @SerializedName("transcript_requested_count")
    private final Integer transcriptRequestedCount;

    @Keep
    public ChatTranscriptResponse() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getChatTranscriptId() {
        return this.chatTranscriptId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatTranscriptResponse)) {
            return false;
        }
        ChatTranscriptResponse chatTranscriptResponse = (ChatTranscriptResponse) obj;
        return Intrinsics.areEqual(this.status, chatTranscriptResponse.status) && Intrinsics.areEqual(this.chatTranscriptId, chatTranscriptResponse.chatTranscriptId) && Intrinsics.areEqual(this.failedReason, chatTranscriptResponse.failedReason) && Intrinsics.areEqual(this.chatId, chatTranscriptResponse.chatId) && Intrinsics.areEqual(this.transcriptRequestedCount, chatTranscriptResponse.transcriptRequestedCount);
    }

    public final int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.chatTranscriptId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.failedReason;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.chatId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.transcriptRequestedCount;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "ChatTranscriptResponse(status=" + this.status + ", chatTranscriptId=" + this.chatTranscriptId + ", failedReason=" + this.failedReason + ", chatId=" + this.chatId + ", transcriptRequestedCount=" + this.transcriptRequestedCount + ")";
    }

    @Keep
    public ChatTranscriptResponse(String str, Integer num, String str2, Integer num2, Integer num3) {
        this.status = str;
        this.chatTranscriptId = num;
        this.failedReason = str2;
        this.chatId = num2;
        this.transcriptRequestedCount = num3;
    }

    public final void a(File file) {
        this.a = file;
    }

    public /* synthetic */ ChatTranscriptResponse(String str, Integer num, String str2, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3);
    }

    public final void a(String str) {
        this.b = str;
    }
}
