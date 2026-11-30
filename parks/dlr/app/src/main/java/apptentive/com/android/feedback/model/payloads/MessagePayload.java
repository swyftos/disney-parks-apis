package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.payload.MediaType;
import apptentive.com.android.feedback.payload.PayloadType;
import bb.n;
import fb.d;
import fb.g;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0010¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0017J\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b)\u0010(J \u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b*\u0010+Jh\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u0017J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010%\"\u0004\b9\u0010:R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b;\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010<\u001a\u0004\b>\u0010(R'\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010+¨\u0006A"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/MessagePayload;", "Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "", "messageNonce", "", "Lapptentive/com/android/feedback/model/Message$Attachment;", "attachments", NotificationUtils.BODY_DEFAULT, "", "hidden", "automated", "", "", "customData", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V", "Lapptentive/com/android/feedback/payload/PayloadType;", "getPayloadType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "Lbb/n;", "getHttpMethod", "()Lbb/n;", "getHttpPath", "()Ljava/lang/String;", "getJsonContainer", "includeContainerKey$apptentive_feedback_release", "()Z", "includeContainerKey", "forceMultipart$apptentive_feedback_release", "forceMultipart", "embeddedToken", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "getParts$apptentive_feedback_release", "(Ljava/lang/String;)Ljava/util/List;", "getParts", "component1", "component2", "()Ljava/util/List;", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)Lapptentive/com/android/feedback/model/payloads/MessagePayload;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageNonce", "Ljava/util/List;", "getAttachments", "setAttachments", "(Ljava/util/List;)V", "getBody", "Ljava/lang/Boolean;", "getHidden", "getAutomated", "Ljava/util/Map;", "getCustomData", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessagePayload extends ConversationPayload {

    @NotNull
    private transient List<Message.Attachment> attachments;

    @Nullable
    private final Boolean automated;

    @Nullable
    private final String body;

    @Nullable
    private final Map<String, Object> customData;

    @Nullable
    private final Boolean hidden;

    @NotNull
    private final transient String messageNonce;

    public /* synthetic */ MessagePayload(String str, List list, String str2, Boolean bool, Boolean bool2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, bool, bool2, (i & 32) != 0 ? null : map);
    }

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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageNonce() {
        return this.messageNonce;
    }

    @NotNull
    public final List<Message.Attachment> component2() {
        return this.attachments;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAutomated() {
        return this.automated;
    }

    @Nullable
    public final Map<String, Object> component6() {
        return this.customData;
    }

    @NotNull
    public final MessagePayload copy(@NotNull String messageNonce, @NotNull List<Message.Attachment> attachments, @Nullable String body, @Nullable Boolean hidden, @Nullable Boolean automated, @Nullable Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(messageNonce, "messageNonce");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new MessagePayload(messageNonce, attachments, body, hidden, automated, customData);
    }

    @Override // apptentive.com.android.feedback.model.payloads.ConversationPayload, apptentive.com.android.feedback.model.payloads.Payload
    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public final List<Message.Attachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final Boolean getAutomated() {
        return this.automated;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final Map<String, Object> getCustomData() {
        return this.customData;
    }

    @Nullable
    public final Boolean getHidden() {
        return this.hidden;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected n getHttpMethod() {
        return n.POST;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getHttpPath() {
        return Constants.INSTANCE.buildHttpPath("messages");
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected String getJsonContainer() {
        return "message";
    }

    @NotNull
    public final String getMessageNonce() {
        return this.messageNonce;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    public List<PayloadPart> getParts$apptentive_feedback_release(@Nullable String embeddedToken) {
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
                d.e(g.a.s(), "Error reading Message Payload attachment: \"" + attachment.getLocalFilePath() + "\".", e);
            }
        }
        return mutableList;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    @NotNull
    protected PayloadType getPayloadType() {
        return PayloadType.Message;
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

    public final void setAttachments(@NotNull List<Message.Attachment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.attachments = list;
    }

    @NotNull
    public String toString() {
        return "MessagePayload(messageNonce=" + this.messageNonce + ", attachments=" + this.attachments + ", body=" + this.body + ", hidden=" + this.hidden + ", automated=" + this.automated + ", customData=" + this.customData + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessagePayload(@NotNull String str, @NotNull List<Message.Attachment> list, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Map<String, ? extends Object> map) {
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
}
