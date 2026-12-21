package co.ujet.android.ui.domain;

import apptentive.com.android.feedback.utils.StreamSearcher;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.modulemanager.common.ui.domain.FormCardStyle;
import co.ujet.android.modulemanager.common.ui.domain.PostSessionStyle;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatStyles.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\u001aJ\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0099\u0001\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0013\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010[\u001a\u00020\\HÖ\u0001J\t\u0010]\u001a\u00020^HÖ\u0001R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R \u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006_"}, d2 = {"Lco/ujet/android/ui/domain/ChatStyles;", "", "backButton", "Lco/ujet/android/ui/domain/BackButtonStyle;", "header", "Lco/ujet/android/ui/domain/ChatHeaderStyle;", "endChatButton", "Lco/ujet/android/ui/domain/EndButtonStyle;", "timeStamps", "Lco/ujet/android/ui/domain/TimeStampStyle;", "systemMessages", "Lco/ujet/android/ui/domain/SystemMessageStyle;", "agentMessageBubbles", "Lco/ujet/android/ui/domain/AgentMessageStyle;", "consumerMessageBubbles", "Lco/ujet/android/ui/domain/ConsumerMessageStyle;", "userInputBar", "Lco/ujet/android/ui/domain/ChatInputBarStyle;", "chatActionsMenu", "Lco/ujet/android/modulemanager/common/ui/domain/ChatActionsMenuStyle;", "contentCard", "Lco/ujet/android/ui/domain/ContentCardStyle;", "formCard", "Lco/ujet/android/modulemanager/common/ui/domain/FormCardStyle;", "postSession", "Lco/ujet/android/modulemanager/common/ui/domain/PostSessionStyle;", "(Lco/ujet/android/ui/domain/BackButtonStyle;Lco/ujet/android/ui/domain/ChatHeaderStyle;Lco/ujet/android/ui/domain/EndButtonStyle;Lco/ujet/android/ui/domain/TimeStampStyle;Lco/ujet/android/ui/domain/SystemMessageStyle;Lco/ujet/android/ui/domain/AgentMessageStyle;Lco/ujet/android/ui/domain/ConsumerMessageStyle;Lco/ujet/android/ui/domain/ChatInputBarStyle;Lco/ujet/android/modulemanager/common/ui/domain/ChatActionsMenuStyle;Lco/ujet/android/ui/domain/ContentCardStyle;Lco/ujet/android/modulemanager/common/ui/domain/FormCardStyle;Lco/ujet/android/modulemanager/common/ui/domain/PostSessionStyle;)V", "getAgentMessageBubbles", "()Lco/ujet/android/ui/domain/AgentMessageStyle;", "setAgentMessageBubbles", "(Lco/ujet/android/ui/domain/AgentMessageStyle;)V", "getBackButton", "()Lco/ujet/android/ui/domain/BackButtonStyle;", "setBackButton", "(Lco/ujet/android/ui/domain/BackButtonStyle;)V", "getChatActionsMenu", "()Lco/ujet/android/modulemanager/common/ui/domain/ChatActionsMenuStyle;", "setChatActionsMenu", "(Lco/ujet/android/modulemanager/common/ui/domain/ChatActionsMenuStyle;)V", "getConsumerMessageBubbles", "()Lco/ujet/android/ui/domain/ConsumerMessageStyle;", "setConsumerMessageBubbles", "(Lco/ujet/android/ui/domain/ConsumerMessageStyle;)V", "getContentCard", "()Lco/ujet/android/ui/domain/ContentCardStyle;", "setContentCard", "(Lco/ujet/android/ui/domain/ContentCardStyle;)V", "getEndChatButton", "()Lco/ujet/android/ui/domain/EndButtonStyle;", "setEndChatButton", "(Lco/ujet/android/ui/domain/EndButtonStyle;)V", "getFormCard", "()Lco/ujet/android/modulemanager/common/ui/domain/FormCardStyle;", "setFormCard", "(Lco/ujet/android/modulemanager/common/ui/domain/FormCardStyle;)V", "getHeader", "()Lco/ujet/android/ui/domain/ChatHeaderStyle;", "setHeader", "(Lco/ujet/android/ui/domain/ChatHeaderStyle;)V", "getPostSession", "()Lco/ujet/android/modulemanager/common/ui/domain/PostSessionStyle;", "setPostSession", "(Lco/ujet/android/modulemanager/common/ui/domain/PostSessionStyle;)V", "getSystemMessages", "()Lco/ujet/android/ui/domain/SystemMessageStyle;", "setSystemMessages", "(Lco/ujet/android/ui/domain/SystemMessageStyle;)V", "getTimeStamps", "()Lco/ujet/android/ui/domain/TimeStampStyle;", "setTimeStamps", "(Lco/ujet/android/ui/domain/TimeStampStyle;)V", "getUserInputBar", "()Lco/ujet/android/ui/domain/ChatInputBarStyle;", "setUserInputBar", "(Lco/ujet/android/ui/domain/ChatInputBarStyle;)V", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ChatStyles {

    @SerializedName("agent_message_bubble")
    private AgentMessageStyle agentMessageBubbles;

    @SerializedName("back_button")
    private BackButtonStyle backButton;

    @SerializedName("chat_actions_menu")
    private co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenu;

    @SerializedName("consumer_message_bubble")
    private ConsumerMessageStyle consumerMessageBubbles;

    @SerializedName("content_card")
    private ContentCardStyle contentCard;

    @SerializedName("end_chat_button")
    private EndButtonStyle endChatButton;

    @SerializedName("form_card")
    private FormCardStyle formCard;

    @SerializedName("header")
    private ChatHeaderStyle header;

    @SerializedName("post_session")
    private PostSessionStyle postSession;

    @SerializedName("system_message")
    private SystemMessageStyle systemMessages;

    @SerializedName(AssuranceConstants.AssuranceEventKeys.TIMESTAMP)
    private TimeStampStyle timeStamps;

    @SerializedName("user_input_bar")
    private ChatInputBarStyle userInputBar;

    public ChatStyles() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ ChatStyles copy$default(ChatStyles chatStyles, BackButtonStyle backButtonStyle, ChatHeaderStyle chatHeaderStyle, EndButtonStyle endButtonStyle, TimeStampStyle timeStampStyle, SystemMessageStyle systemMessageStyle, AgentMessageStyle agentMessageStyle, ConsumerMessageStyle consumerMessageStyle, ChatInputBarStyle chatInputBarStyle, co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenuStyle, ContentCardStyle contentCardStyle, FormCardStyle formCardStyle, PostSessionStyle postSessionStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            backButtonStyle = chatStyles.backButton;
        }
        if ((i & 2) != 0) {
            chatHeaderStyle = chatStyles.header;
        }
        if ((i & 4) != 0) {
            endButtonStyle = chatStyles.endChatButton;
        }
        if ((i & 8) != 0) {
            timeStampStyle = chatStyles.timeStamps;
        }
        if ((i & 16) != 0) {
            systemMessageStyle = chatStyles.systemMessages;
        }
        if ((i & 32) != 0) {
            agentMessageStyle = chatStyles.agentMessageBubbles;
        }
        if ((i & 64) != 0) {
            consumerMessageStyle = chatStyles.consumerMessageBubbles;
        }
        if ((i & 128) != 0) {
            chatInputBarStyle = chatStyles.userInputBar;
        }
        if ((i & 256) != 0) {
            chatActionsMenuStyle = chatStyles.chatActionsMenu;
        }
        if ((i & 512) != 0) {
            contentCardStyle = chatStyles.contentCard;
        }
        if ((i & StreamSearcher.MAX_PATTERN_LENGTH) != 0) {
            formCardStyle = chatStyles.formCard;
        }
        if ((i & 2048) != 0) {
            postSessionStyle = chatStyles.postSession;
        }
        FormCardStyle formCardStyle2 = formCardStyle;
        PostSessionStyle postSessionStyle2 = postSessionStyle;
        co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenuStyle2 = chatActionsMenuStyle;
        ContentCardStyle contentCardStyle2 = contentCardStyle;
        ConsumerMessageStyle consumerMessageStyle2 = consumerMessageStyle;
        ChatInputBarStyle chatInputBarStyle2 = chatInputBarStyle;
        SystemMessageStyle systemMessageStyle2 = systemMessageStyle;
        AgentMessageStyle agentMessageStyle2 = agentMessageStyle;
        return chatStyles.copy(backButtonStyle, chatHeaderStyle, endButtonStyle, timeStampStyle, systemMessageStyle2, agentMessageStyle2, consumerMessageStyle2, chatInputBarStyle2, chatActionsMenuStyle2, contentCardStyle2, formCardStyle2, postSessionStyle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BackButtonStyle getBackButton() {
        return this.backButton;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ContentCardStyle getContentCard() {
        return this.contentCard;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final FormCardStyle getFormCard() {
        return this.formCard;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PostSessionStyle getPostSession() {
        return this.postSession;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChatHeaderStyle getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EndButtonStyle getEndChatButton() {
        return this.endChatButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TimeStampStyle getTimeStamps() {
        return this.timeStamps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SystemMessageStyle getSystemMessages() {
        return this.systemMessages;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AgentMessageStyle getAgentMessageBubbles() {
        return this.agentMessageBubbles;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ConsumerMessageStyle getConsumerMessageBubbles() {
        return this.consumerMessageBubbles;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ChatInputBarStyle getUserInputBar() {
        return this.userInputBar;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle getChatActionsMenu() {
        return this.chatActionsMenu;
    }

    public final ChatStyles copy(BackButtonStyle backButton, ChatHeaderStyle header, EndButtonStyle endChatButton, TimeStampStyle timeStamps, SystemMessageStyle systemMessages, AgentMessageStyle agentMessageBubbles, ConsumerMessageStyle consumerMessageBubbles, ChatInputBarStyle userInputBar, co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenu, ContentCardStyle contentCard, FormCardStyle formCard, PostSessionStyle postSession) {
        return new ChatStyles(backButton, header, endChatButton, timeStamps, systemMessages, agentMessageBubbles, consumerMessageBubbles, userInputBar, chatActionsMenu, contentCard, formCard, postSession);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatStyles)) {
            return false;
        }
        ChatStyles chatStyles = (ChatStyles) other;
        return Intrinsics.areEqual(this.backButton, chatStyles.backButton) && Intrinsics.areEqual(this.header, chatStyles.header) && Intrinsics.areEqual(this.endChatButton, chatStyles.endChatButton) && Intrinsics.areEqual(this.timeStamps, chatStyles.timeStamps) && Intrinsics.areEqual(this.systemMessages, chatStyles.systemMessages) && Intrinsics.areEqual(this.agentMessageBubbles, chatStyles.agentMessageBubbles) && Intrinsics.areEqual(this.consumerMessageBubbles, chatStyles.consumerMessageBubbles) && Intrinsics.areEqual(this.userInputBar, chatStyles.userInputBar) && Intrinsics.areEqual(this.chatActionsMenu, chatStyles.chatActionsMenu) && Intrinsics.areEqual(this.contentCard, chatStyles.contentCard) && Intrinsics.areEqual(this.formCard, chatStyles.formCard) && Intrinsics.areEqual(this.postSession, chatStyles.postSession);
    }

    public int hashCode() {
        BackButtonStyle backButtonStyle = this.backButton;
        int iHashCode = (backButtonStyle == null ? 0 : backButtonStyle.hashCode()) * 31;
        ChatHeaderStyle chatHeaderStyle = this.header;
        int iHashCode2 = (iHashCode + (chatHeaderStyle == null ? 0 : chatHeaderStyle.hashCode())) * 31;
        EndButtonStyle endButtonStyle = this.endChatButton;
        int iHashCode3 = (iHashCode2 + (endButtonStyle == null ? 0 : endButtonStyle.hashCode())) * 31;
        TimeStampStyle timeStampStyle = this.timeStamps;
        int iHashCode4 = (iHashCode3 + (timeStampStyle == null ? 0 : timeStampStyle.hashCode())) * 31;
        SystemMessageStyle systemMessageStyle = this.systemMessages;
        int iHashCode5 = (iHashCode4 + (systemMessageStyle == null ? 0 : systemMessageStyle.hashCode())) * 31;
        AgentMessageStyle agentMessageStyle = this.agentMessageBubbles;
        int iHashCode6 = (iHashCode5 + (agentMessageStyle == null ? 0 : agentMessageStyle.hashCode())) * 31;
        ConsumerMessageStyle consumerMessageStyle = this.consumerMessageBubbles;
        int iHashCode7 = (iHashCode6 + (consumerMessageStyle == null ? 0 : consumerMessageStyle.hashCode())) * 31;
        ChatInputBarStyle chatInputBarStyle = this.userInputBar;
        int iHashCode8 = (iHashCode7 + (chatInputBarStyle == null ? 0 : chatInputBarStyle.hashCode())) * 31;
        co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenuStyle = this.chatActionsMenu;
        int iHashCode9 = (iHashCode8 + (chatActionsMenuStyle == null ? 0 : chatActionsMenuStyle.hashCode())) * 31;
        ContentCardStyle contentCardStyle = this.contentCard;
        int iHashCode10 = (iHashCode9 + (contentCardStyle == null ? 0 : contentCardStyle.hashCode())) * 31;
        FormCardStyle formCardStyle = this.formCard;
        int iHashCode11 = (iHashCode10 + (formCardStyle == null ? 0 : formCardStyle.hashCode())) * 31;
        PostSessionStyle postSessionStyle = this.postSession;
        return iHashCode11 + (postSessionStyle != null ? postSessionStyle.hashCode() : 0);
    }

    public String toString() {
        return "ChatStyles(backButton=" + this.backButton + ", header=" + this.header + ", endChatButton=" + this.endChatButton + ", timeStamps=" + this.timeStamps + ", systemMessages=" + this.systemMessages + ", agentMessageBubbles=" + this.agentMessageBubbles + ", consumerMessageBubbles=" + this.consumerMessageBubbles + ", userInputBar=" + this.userInputBar + ", chatActionsMenu=" + this.chatActionsMenu + ", contentCard=" + this.contentCard + ", formCard=" + this.formCard + ", postSession=" + this.postSession + ")";
    }

    public ChatStyles(BackButtonStyle backButtonStyle, ChatHeaderStyle chatHeaderStyle, EndButtonStyle endButtonStyle, TimeStampStyle timeStampStyle, SystemMessageStyle systemMessageStyle, AgentMessageStyle agentMessageStyle, ConsumerMessageStyle consumerMessageStyle, ChatInputBarStyle chatInputBarStyle, co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenuStyle, ContentCardStyle contentCardStyle, FormCardStyle formCardStyle, PostSessionStyle postSessionStyle) {
        this.backButton = backButtonStyle;
        this.header = chatHeaderStyle;
        this.endChatButton = endButtonStyle;
        this.timeStamps = timeStampStyle;
        this.systemMessages = systemMessageStyle;
        this.agentMessageBubbles = agentMessageStyle;
        this.consumerMessageBubbles = consumerMessageStyle;
        this.userInputBar = chatInputBarStyle;
        this.chatActionsMenu = chatActionsMenuStyle;
        this.contentCard = contentCardStyle;
        this.formCard = formCardStyle;
        this.postSession = postSessionStyle;
    }

    public /* synthetic */ ChatStyles(BackButtonStyle backButtonStyle, ChatHeaderStyle chatHeaderStyle, EndButtonStyle endButtonStyle, TimeStampStyle timeStampStyle, SystemMessageStyle systemMessageStyle, AgentMessageStyle agentMessageStyle, ConsumerMessageStyle consumerMessageStyle, ChatInputBarStyle chatInputBarStyle, co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenuStyle, ContentCardStyle contentCardStyle, FormCardStyle formCardStyle, PostSessionStyle postSessionStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : backButtonStyle, (i & 2) != 0 ? null : chatHeaderStyle, (i & 4) != 0 ? null : endButtonStyle, (i & 8) != 0 ? null : timeStampStyle, (i & 16) != 0 ? null : systemMessageStyle, (i & 32) != 0 ? null : agentMessageStyle, (i & 64) != 0 ? null : consumerMessageStyle, (i & 128) != 0 ? null : chatInputBarStyle, (i & 256) != 0 ? null : chatActionsMenuStyle, (i & 512) != 0 ? null : contentCardStyle, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? null : formCardStyle, (i & 2048) != 0 ? null : postSessionStyle);
    }

    public final BackButtonStyle getBackButton() {
        return this.backButton;
    }

    public final void setBackButton(BackButtonStyle backButtonStyle) {
        this.backButton = backButtonStyle;
    }

    public final ChatHeaderStyle getHeader() {
        return this.header;
    }

    public final void setHeader(ChatHeaderStyle chatHeaderStyle) {
        this.header = chatHeaderStyle;
    }

    public final EndButtonStyle getEndChatButton() {
        return this.endChatButton;
    }

    public final void setEndChatButton(EndButtonStyle endButtonStyle) {
        this.endChatButton = endButtonStyle;
    }

    public final TimeStampStyle getTimeStamps() {
        return this.timeStamps;
    }

    public final void setTimeStamps(TimeStampStyle timeStampStyle) {
        this.timeStamps = timeStampStyle;
    }

    public final SystemMessageStyle getSystemMessages() {
        return this.systemMessages;
    }

    public final void setSystemMessages(SystemMessageStyle systemMessageStyle) {
        this.systemMessages = systemMessageStyle;
    }

    public final AgentMessageStyle getAgentMessageBubbles() {
        return this.agentMessageBubbles;
    }

    public final void setAgentMessageBubbles(AgentMessageStyle agentMessageStyle) {
        this.agentMessageBubbles = agentMessageStyle;
    }

    public final ConsumerMessageStyle getConsumerMessageBubbles() {
        return this.consumerMessageBubbles;
    }

    public final void setConsumerMessageBubbles(ConsumerMessageStyle consumerMessageStyle) {
        this.consumerMessageBubbles = consumerMessageStyle;
    }

    public final ChatInputBarStyle getUserInputBar() {
        return this.userInputBar;
    }

    public final void setUserInputBar(ChatInputBarStyle chatInputBarStyle) {
        this.userInputBar = chatInputBarStyle;
    }

    public final co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle getChatActionsMenu() {
        return this.chatActionsMenu;
    }

    public final void setChatActionsMenu(co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle chatActionsMenuStyle) {
        this.chatActionsMenu = chatActionsMenuStyle;
    }

    public final ContentCardStyle getContentCard() {
        return this.contentCard;
    }

    public final void setContentCard(ContentCardStyle contentCardStyle) {
        this.contentCard = contentCardStyle;
    }

    public final FormCardStyle getFormCard() {
        return this.formCard;
    }

    public final void setFormCard(FormCardStyle formCardStyle) {
        this.formCard = formCardStyle;
    }

    public final PostSessionStyle getPostSession() {
        return this.postSession;
    }

    public final void setPostSession(PostSessionStyle postSessionStyle) {
        this.postSession = postSessionStyle;
    }
}
