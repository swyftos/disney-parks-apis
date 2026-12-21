package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.payload.MediaType;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.network.HttpMethod;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessagePayload.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0019\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fHÆ\u0003Jf\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\rHÖ\u0003J\r\u0010&\u001a\u00020\tH\u0010¢\u0006\u0002\b'J\b\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020\u0003H\u0014J\b\u0010+\u001a\u00020\u0003H\u0014J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00052\b\u0010.\u001a\u0004\u0018\u00010\u0003H\u0010¢\u0006\u0002\b/J\b\u00100\u001a\u000201H\u0014J\t\u00102\u001a\u000203HÖ\u0001J\r\u00104\u001a\u00020\tH\u0010¢\u0006\u0002\b5J\t\u00106\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u00067"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/MessagePayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "messageNonce", "", "attachments", "", "Lapptentive/com/android/feedback/model/Message$Attachment;", "body", "hidden", "", "automated", "customData", "", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V", "getAttachments", "()Ljava/util/List;", "setAttachments", "(Ljava/util/List;)V", "getAutomated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBody", "()Ljava/lang/String;", "getCustomData", "()Ljava/util/Map;", "getHidden", "getMessageNonce", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)Lapptentive/com/android/feedback/model/payloads/MessagePayload;", "equals", "other", "forceMultipart", "forceMultipart$apptentive_feedback_release", "getHttpMethod", "Lapptentive/com/android/network/HttpMethod;", "getHttpPath", "getJsonContainer", "getParts", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "embeddedToken", "getParts$apptentive_feedback_release", "getPayloadType", "Lapptentive/com/android/feedback/payload/PayloadType;", "hashCode", "", "includeContainerKey", "includeContainerKey$apptentive_feedback_release", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessagePayload extends ConversationPayload {
    private transient List<Message.Attachment> attachments;
    private final Boolean automated;
    private final String body;
    private final Map<String, Object> customData;
    private final Boolean hidden;
    private final transient String messageNonce;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessagePayload copy$default(MessagePayload messagePayload, String str, List list, String str2, Boolean bool, Boolean bool2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messagePayload.messageNonce;
        }
        if ((i & 2) != 0) {
            list = messagePayload.attachments;
        }
        if ((i & 4) != 0) {
            str2 = messagePayload.body;
        }
        if ((i & 8) != 0) {
            bool = messagePayload.hidden;
        }
        if ((i & 16) != 0) {
            bool2 = messagePayload.automated;
        }
        if ((i & 32) != 0) {
            map = messagePayload.customData;
        }
        Boolean bool3 = bool2;
        Map map2 = map;
        return messagePayload.copy(str, list, str2, bool, bool3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageNonce() {
        return this.messageNonce;
    }

    public final List<Message.Attachment> component2() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAutomated() {
        return this.automated;
    }

    public final Map<String, Object> component6() {
        return this.customData;
    }

    public final MessagePayload copy(String messageNonce, List<Message.Attachment> attachments, String body, Boolean hidden, Boolean automated, Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(messageNonce, "messageNonce");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new MessagePayload(messageNonce, attachments, body, hidden, automated, customData);
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagePayload)) {
            return false;
        }
        MessagePayload messagePayload = (MessagePayload) other;
        return Intrinsics.areEqual(this.messageNonce, messagePayload.messageNonce) && Intrinsics.areEqual(this.attachments, messagePayload.attachments) && Intrinsics.areEqual(this.body, messagePayload.body) && Intrinsics.areEqual(this.hidden, messagePayload.hidden) && Intrinsics.areEqual(this.automated, messagePayload.automated) && Intrinsics.areEqual(this.customData, messagePayload.customData);
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    public boolean forceMultipart$apptentive_feedback_release() {
        return true;
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public int hashCode() {
        int iHashCode = ((this.messageNonce.hashCode() * 31) + this.attachments.hashCode()) * 31;
        String str = this.body;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hidden;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.automated;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Map<String, Object> map = this.customData;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    public boolean includeContainerKey$apptentive_feedback_release() {
        return false;
    }

    public String toString() {
        return "MessagePayload(messageNonce=" + this.messageNonce + ", attachments=" + this.attachments + ", body=" + this.body + ", hidden=" + this.hidden + ", automated=" + this.automated + ", customData=" + this.customData + ')';
    }

    public /* synthetic */ MessagePayload(String str, List list, String str2, Boolean bool, Boolean bool2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, bool, bool2, (i & 32) != 0 ? null : map);
    }

    public final String getMessageNonce() {
        return this.messageNonce;
    }

    public final List<Message.Attachment> getAttachments() {
        return this.attachments;
    }

    public final void setAttachments(List<Message.Attachment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.attachments = list;
    }

    public final String getBody() {
        return this.body;
    }

    public final Boolean getHidden() {
        return this.hidden;
    }

    public final Boolean getAutomated() {
        return this.automated;
    }

    public final Map<String, Object> getCustomData() {
        return this.customData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessagePayload(String str, List<Message.Attachment> list, String str2, Boolean bool, Boolean bool2, Map<String, ? extends Object> map) {
        super(str, null, 0.0d, 0, 14, null);
        Intrinsics.checkNotNullParameter(str, "messageNonce");
        Intrinsics.checkNotNullParameter(list, "attachments");
        this.messageNonce = str;
        this.attachments = list;
        this.body = str2;
        this.hidden = bool;
        this.automated = bool2;
        this.customData = map;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected PayloadType getPayloadType() {
        return PayloadType.Message;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected HttpMethod getHttpMethod() {
        return HttpMethod.POST;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("messages");
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    protected String getJsonContainer() {
        return "message";
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    public List<PayloadPart> getParts$apptentive_feedback_release(String embeddedToken) {
        MediaType applicationOctetStream;
        List<PayloadPart> mutableList = CollectionsKt.toMutableList(super.getParts$apptentive_feedback_release(embeddedToken));
        for (Message.Attachment attachment : this.attachments) {
            try {
                String localFilePath = attachment.getLocalFilePath();
                if (localFilePath == null) {
                    localFilePath = "";
                }
                byte[] bytes = FilesKt.readBytes(new File(localFilePath));
                String contentType = attachment.getContentType();
                if (contentType == null || (applicationOctetStream = MediaType.INSTANCE.parse(contentType)) == null) {
                    applicationOctetStream = MediaType.INSTANCE.getApplicationOctetStream();
                }
                mutableList.add(new AttachmentPayloadPart(bytes, applicationOctetStream, attachment.getOriginalName()));
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getPAYLOADS(), "Error reading Message Payload attachment: \"" + attachment.getLocalFilePath() + "\".", e);
            }
        }
        return mutableList;
    }
}
