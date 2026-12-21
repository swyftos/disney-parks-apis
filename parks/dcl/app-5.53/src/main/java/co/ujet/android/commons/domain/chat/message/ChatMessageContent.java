package co.ujet.android.commons.domain.chat.message;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.commons.domain.Deflection;
import co.ujet.android.commons.domain.Document;
import co.ujet.android.commons.domain.Image;
import co.ujet.android.commons.domain.Video;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.agent.VirtualAgent;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatMessageContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\\\u001a\u00020\u0010R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0012R\u0018\u0010&\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0012R \u0010(\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0012R\u001a\u00100\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b1\u0010\"R\u0018\u00102\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u00106\u001a\u00020 8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001a\u00109\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b:\u0010\"R\u0012\u0010;\u001a\u0004\u0018\u00010\u00108\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0018\u0010<\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0012R\u0018\u0010>\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0012R\u0018\u0010@\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0012R\u0018\u0010B\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0012R\u0018\u0010D\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0012R\u0016\u0010F\u001a\u00020G8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0012R\u0018\u0010L\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0006R\u0018\u0010N\u001a\u0004\u0018\u00010O8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0012R\u001a\u0010T\u001a\u0004\u0018\u00010G8\u0006X\u0087D¢\u0006\n\n\u0002\u0010W\u001a\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010Y8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;", "", "()V", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "getAgent", "()Lco/ujet/android/commons/domain/agent/Agent;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "", "Lco/ujet/android/commons/domain/chat/message/ChatButtonMessage;", "getButtons", "()Ljava/util/List;", "cards", "Lco/ujet/android/commons/domain/chat/ContentCard;", "getCards", MessagingConstants.ContentCard.UIKeys.CONTENT, "", "getContent", "()Ljava/lang/String;", "data", "Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;", "getData", "()Lco/ujet/android/commons/domain/chat/message/FormCompleteEventData;", "deflection", "Lco/ujet/android/commons/domain/Deflection;", "getDeflection", "()Lco/ujet/android/commons/domain/Deflection;", "document", "Lco/ujet/android/commons/domain/Document;", "getDocument", "()Lco/ujet/android/commons/domain/Document;", "escalationId", "", "getEscalationId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "escalationReason", "getEscalationReason", TextModalViewModel.CODE_POINT_EVENT, "getEvent", "form", "Lco/ujet/android/commons/domain/chat/WebForm;", "getForm", "()Lco/ujet/android/commons/domain/chat/WebForm;", "setForm", "(Lco/ujet/android/commons/domain/chat/WebForm;)V", "formTitle", "getFormTitle", "groupMessageId", "getGroupMessageId", MessagingConstants.ContentCard.UIKeys.IMAGE, "Lco/ujet/android/commons/domain/Image;", "getImage", "()Lco/ujet/android/commons/domain/Image;", "localId", "getLocalId", "()I", "mediaId", "getMediaId", "memberIdentity", "memberName", "getMemberName", "name", "getName", "reason", "getReason", "signature", "getSignature", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "getStatus", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "", "getTimeout", "()Z", "title", "getTitle", "toAgent", "getToAgent", "toVirtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "getToVirtualAgent", "()Lco/ujet/android/commons/domain/agent/VirtualAgent;", "type", "getType", "vaToVaSystemMessageVisibility", "getVaToVaSystemMessageVisibility", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "video", "Lco/ujet/android/commons/domain/Video;", "getVideo", "()Lco/ujet/android/commons/domain/Video;", "getMemberIdentity", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChatMessageContent {

    @SerializedName("agent")
    private final Agent agent;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.BUTTONS)
    private final List<ChatButtonMessage> buttons;

    @SerializedName("cards")
    private final List<ContentCard> cards;

    @SerializedName("data")
    private final FormCompleteEventData data;

    @SerializedName("deflection")
    private final Deflection deflection;

    @SerializedName("document")
    private final Document document;

    @SerializedName("escalation_id")
    private final Integer escalationId;

    @SerializedName("escalation_reason")
    private final String escalationReason;

    @SerializedName(TextModalViewModel.CODE_POINT_EVENT)
    private final String event;

    @SerializedName("form")
    private WebForm form;

    @SerializedName("form_title")
    private final String formTitle;

    @SerializedName("groupMessageId")
    private final Integer groupMessageId;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.IMAGE)
    private final Image image;

    @SerializedName("local_id")
    private final int localId;

    @SerializedName("media_id")
    private final Integer mediaId;

    @SerializedName("memberIdentity")
    private final String memberIdentity;

    @SerializedName("memberName")
    private final String memberName;

    @SerializedName("name")
    private final String name;

    @SerializedName("reason")
    private final String reason;

    @SerializedName("signature")
    private final String signature;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private final String status;

    @SerializedName(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT)
    private final boolean timeout;

    @SerializedName("title")
    private final String title;

    @SerializedName("to_agent")
    private final Agent toAgent;

    @SerializedName("to_virtual_agent")
    private final VirtualAgent toVirtualAgent;

    @SerializedName("type")
    private final String type;

    @SerializedName("video")
    private final Video video;

    @SerializedName("visible")
    private final Boolean vaToVaSystemMessageVisibility = Boolean.TRUE;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.CONTENT)
    private final String content = "";

    public final String getType() {
        return this.type;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getEvent() {
        return this.event;
    }

    public final Boolean getVaToVaSystemMessageVisibility() {
        return this.vaToVaSystemMessageVisibility;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getLocalId() {
        return this.localId;
    }

    public final Integer getMediaId() {
        return this.mediaId;
    }

    public final Agent getAgent() {
        return this.agent;
    }

    public final Agent getToAgent() {
        return this.toAgent;
    }

    public final VirtualAgent getToVirtualAgent() {
        return this.toVirtualAgent;
    }

    public final String getMemberName() {
        return this.memberName;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getTimeout() {
        return this.timeout;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<ChatButtonMessage> getButtons() {
        return this.buttons;
    }

    public final Integer getEscalationId() {
        return this.escalationId;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getEscalationReason() {
        return this.escalationReason;
    }

    public final Deflection getDeflection() {
        return this.deflection;
    }

    public final Document getDocument() {
        return this.document;
    }

    public final Image getImage() {
        return this.image;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final String getStatus() {
        return this.status;
    }

    public final List<ContentCard> getCards() {
        return this.cards;
    }

    public final WebForm getForm() {
        return this.form;
    }

    public final void setForm(WebForm webForm) {
        this.form = webForm;
    }

    public final FormCompleteEventData getData() {
        return this.data;
    }

    public final String getFormTitle() {
        return this.formTitle;
    }

    public final Integer getGroupMessageId() {
        return this.groupMessageId;
    }

    public final String getMemberIdentity() {
        String str = this.memberIdentity;
        return str == null ? "" : str;
    }
}
