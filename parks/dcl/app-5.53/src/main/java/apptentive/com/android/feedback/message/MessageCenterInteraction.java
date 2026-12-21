package apptentive.com.android.feedback.message;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageCenterInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u000656789:Ba\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\r\u0010$\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jw\u0010-\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u0006;"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "messageCenterId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "title", "branding", "composer", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "greeting", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "automatedMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "errorMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "profile", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;)V", "getAutomatedMessage", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "getBranding", "()Ljava/lang/String;", "getComposer", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "getErrorMessage", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "getGreeting", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", "getMessageCenterId", "getProfile", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "getStatus", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AutomatedMessage", "Composer", "ErrorMessage", "Greeting", "Profile", "Status", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessageCenterInteraction extends Interaction {
    private final AutomatedMessage automatedMessage;
    private final String branding;
    private final Composer composer;
    private final ErrorMessage errorMessage;
    private final Greeting greeting;
    private final String messageCenterId;
    private final Profile profile;
    private final Status status;
    private final String title;

    public static /* synthetic */ MessageCenterInteraction copy$default(MessageCenterInteraction messageCenterInteraction, String str, String str2, String str3, Composer composer, Greeting greeting, Status status, AutomatedMessage automatedMessage, ErrorMessage errorMessage, Profile profile, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageCenterInteraction.messageCenterId;
        }
        if ((i & 2) != 0) {
            str2 = messageCenterInteraction.title;
        }
        if ((i & 4) != 0) {
            str3 = messageCenterInteraction.branding;
        }
        if ((i & 8) != 0) {
            composer = messageCenterInteraction.composer;
        }
        if ((i & 16) != 0) {
            greeting = messageCenterInteraction.greeting;
        }
        if ((i & 32) != 0) {
            status = messageCenterInteraction.status;
        }
        if ((i & 64) != 0) {
            automatedMessage = messageCenterInteraction.automatedMessage;
        }
        if ((i & 128) != 0) {
            errorMessage = messageCenterInteraction.errorMessage;
        }
        if ((i & 256) != 0) {
            profile = messageCenterInteraction.profile;
        }
        ErrorMessage errorMessage2 = errorMessage;
        Profile profile2 = profile;
        Status status2 = status;
        AutomatedMessage automatedMessage2 = automatedMessage;
        Greeting greeting2 = greeting;
        String str4 = str3;
        return messageCenterInteraction.copy(str, str2, str4, composer, greeting2, status2, automatedMessage2, errorMessage2, profile2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageCenterId() {
        return this.messageCenterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBranding() {
        return this.branding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Composer getComposer() {
        return this.composer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Greeting getGreeting() {
        return this.greeting;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AutomatedMessage getAutomatedMessage() {
        return this.automatedMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    public final MessageCenterInteraction copy(String messageCenterId, String title, String branding, Composer composer, Greeting greeting, Status status, AutomatedMessage automatedMessage, ErrorMessage errorMessage, Profile profile) {
        Intrinsics.checkNotNullParameter(messageCenterId, "messageCenterId");
        return new MessageCenterInteraction(messageCenterId, title, branding, composer, greeting, status, automatedMessage, errorMessage, profile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageCenterInteraction)) {
            return false;
        }
        MessageCenterInteraction messageCenterInteraction = (MessageCenterInteraction) other;
        return Intrinsics.areEqual(this.messageCenterId, messageCenterInteraction.messageCenterId) && Intrinsics.areEqual(this.title, messageCenterInteraction.title) && Intrinsics.areEqual(this.branding, messageCenterInteraction.branding) && Intrinsics.areEqual(this.composer, messageCenterInteraction.composer) && Intrinsics.areEqual(this.greeting, messageCenterInteraction.greeting) && Intrinsics.areEqual(this.status, messageCenterInteraction.status) && Intrinsics.areEqual(this.automatedMessage, messageCenterInteraction.automatedMessage) && Intrinsics.areEqual(this.errorMessage, messageCenterInteraction.errorMessage) && Intrinsics.areEqual(this.profile, messageCenterInteraction.profile);
    }

    public int hashCode() {
        int iHashCode = this.messageCenterId.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.branding;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Composer composer = this.composer;
        int iHashCode4 = (iHashCode3 + (composer == null ? 0 : composer.hashCode())) * 31;
        Greeting greeting = this.greeting;
        int iHashCode5 = (iHashCode4 + (greeting == null ? 0 : greeting.hashCode())) * 31;
        Status status = this.status;
        int iHashCode6 = (iHashCode5 + (status == null ? 0 : status.hashCode())) * 31;
        AutomatedMessage automatedMessage = this.automatedMessage;
        int iHashCode7 = (iHashCode6 + (automatedMessage == null ? 0 : automatedMessage.hashCode())) * 31;
        ErrorMessage errorMessage = this.errorMessage;
        int iHashCode8 = (iHashCode7 + (errorMessage == null ? 0 : errorMessage.hashCode())) * 31;
        Profile profile = this.profile;
        return iHashCode8 + (profile != null ? profile.hashCode() : 0);
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    public String toString() {
        return "MessageCenterInteraction(messageCenterId=" + this.messageCenterId + ", title=" + this.title + ", branding=" + this.branding + ", composer=" + this.composer + ", greeting=" + this.greeting + ", status=" + this.status + ", automatedMessage=" + this.automatedMessage + ", errorMessage=" + this.errorMessage + ", profile=" + this.profile + ')';
    }

    public final String getMessageCenterId() {
        return this.messageCenterId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBranding() {
        return this.branding;
    }

    public final Composer getComposer() {
        return this.composer;
    }

    public final Greeting getGreeting() {
        return this.greeting;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final AutomatedMessage getAutomatedMessage() {
        return this.automatedMessage;
    }

    public final ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    public final Profile getProfile() {
        return this.profile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageCenterInteraction(String str, String str2, String str3, Composer composer, Greeting greeting, Status status, AutomatedMessage automatedMessage, ErrorMessage errorMessage, Profile profile) {
        super(str, InteractionType.INSTANCE.getMessageCenter());
        Intrinsics.checkNotNullParameter(str, "messageCenterId");
        this.messageCenterId = str;
        this.title = str2;
        this.branding = str3;
        this.composer = composer;
        this.greeting = greeting;
        this.status = status;
        this.automatedMessage = automatedMessage;
        this.errorMessage = errorMessage;
        this.profile = profile;
    }

    /* JADX INFO: compiled from: MessageCenterInteraction.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006*"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "", "title", "", "hintText", "sendButton", "sendStart", "sendOk", "sendFail", "closeText", "closeBody", "closeDiscard", "closeCancel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCloseBody", "()Ljava/lang/String;", "getCloseCancel", "getCloseDiscard", "getCloseText", "getHintText", "getSendButton", "getSendFail", "getSendOk", "getSendStart", "getTitle", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Composer {
        private final String closeBody;
        private final String closeCancel;
        private final String closeDiscard;
        private final String closeText;
        private final String hintText;
        private final String sendButton;
        private final String sendFail;
        private final String sendOk;
        private final String sendStart;
        private final String title;

        public static /* synthetic */ Composer copy$default(Composer composer, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
            if ((i & 1) != 0) {
                str = composer.title;
            }
            if ((i & 2) != 0) {
                str2 = composer.hintText;
            }
            if ((i & 4) != 0) {
                str3 = composer.sendButton;
            }
            if ((i & 8) != 0) {
                str4 = composer.sendStart;
            }
            if ((i & 16) != 0) {
                str5 = composer.sendOk;
            }
            if ((i & 32) != 0) {
                str6 = composer.sendFail;
            }
            if ((i & 64) != 0) {
                str7 = composer.closeText;
            }
            if ((i & 128) != 0) {
                str8 = composer.closeBody;
            }
            if ((i & 256) != 0) {
                str9 = composer.closeDiscard;
            }
            if ((i & 512) != 0) {
                str10 = composer.closeCancel;
            }
            String str11 = str9;
            String str12 = str10;
            String str13 = str7;
            String str14 = str8;
            String str15 = str5;
            String str16 = str6;
            return composer.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getCloseCancel() {
            return this.closeCancel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHintText() {
            return this.hintText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSendButton() {
            return this.sendButton;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSendStart() {
            return this.sendStart;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSendOk() {
            return this.sendOk;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSendFail() {
            return this.sendFail;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCloseText() {
            return this.closeText;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCloseBody() {
            return this.closeBody;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCloseDiscard() {
            return this.closeDiscard;
        }

        public final Composer copy(String title, String hintText, String sendButton, String sendStart, String sendOk, String sendFail, String closeText, String closeBody, String closeDiscard, String closeCancel) {
            return new Composer(title, hintText, sendButton, sendStart, sendOk, sendFail, closeText, closeBody, closeDiscard, closeCancel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Composer)) {
                return false;
            }
            Composer composer = (Composer) other;
            return Intrinsics.areEqual(this.title, composer.title) && Intrinsics.areEqual(this.hintText, composer.hintText) && Intrinsics.areEqual(this.sendButton, composer.sendButton) && Intrinsics.areEqual(this.sendStart, composer.sendStart) && Intrinsics.areEqual(this.sendOk, composer.sendOk) && Intrinsics.areEqual(this.sendFail, composer.sendFail) && Intrinsics.areEqual(this.closeText, composer.closeText) && Intrinsics.areEqual(this.closeBody, composer.closeBody) && Intrinsics.areEqual(this.closeDiscard, composer.closeDiscard) && Intrinsics.areEqual(this.closeCancel, composer.closeCancel);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.hintText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sendButton;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sendStart;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.sendOk;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.sendFail;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.closeText;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.closeBody;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.closeDiscard;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.closeCancel;
            return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
        }

        public String toString() {
            return "Composer(title=" + this.title + ", hintText=" + this.hintText + ", sendButton=" + this.sendButton + ", sendStart=" + this.sendStart + ", sendOk=" + this.sendOk + ", sendFail=" + this.sendFail + ", closeText=" + this.closeText + ", closeBody=" + this.closeBody + ", closeDiscard=" + this.closeDiscard + ", closeCancel=" + this.closeCancel + ')';
        }

        public Composer(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            this.title = str;
            this.hintText = str2;
            this.sendButton = str3;
            this.sendStart = str4;
            this.sendOk = str5;
            this.sendFail = str6;
            this.closeText = str7;
            this.closeBody = str8;
            this.closeDiscard = str9;
            this.closeCancel = str10;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getHintText() {
            return this.hintText;
        }

        public final String getSendButton() {
            return this.sendButton;
        }

        public final String getSendStart() {
            return this.sendStart;
        }

        public final String getSendOk() {
            return this.sendOk;
        }

        public final String getSendFail() {
            return this.sendFail;
        }

        public final String getCloseText() {
            return this.closeText;
        }

        public final String getCloseBody() {
            return this.closeBody;
        }

        public final String getCloseDiscard() {
            return this.closeDiscard;
        }

        public final String getCloseCancel() {
            return this.closeCancel;
        }
    }

    /* JADX INFO: compiled from: MessageCenterInteraction.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", "", "title", "", "body", MessagingConstants.ContentCard.UIKeys.IMAGE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getImage", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Greeting {
        private final String body;
        private final String image;
        private final String title;

        public static /* synthetic */ Greeting copy$default(Greeting greeting, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = greeting.title;
            }
            if ((i & 2) != 0) {
                str2 = greeting.body;
            }
            if ((i & 4) != 0) {
                str3 = greeting.image;
            }
            return greeting.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImage() {
            return this.image;
        }

        public final Greeting copy(String title, String body, String image) {
            return new Greeting(title, body, image);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Greeting)) {
                return false;
            }
            Greeting greeting = (Greeting) other;
            return Intrinsics.areEqual(this.title, greeting.title) && Intrinsics.areEqual(this.body, greeting.body) && Intrinsics.areEqual(this.image, greeting.image);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.body;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.image;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Greeting(title=" + this.title + ", body=" + this.body + ", image=" + this.image + ')';
        }

        public Greeting(String str, String str2, String str3) {
            this.title = str;
            this.body = str2;
            this.image = str3;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getImage() {
            return this.image;
        }
    }

    /* JADX INFO: compiled from: MessageCenterInteraction.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "", "httpErrorMessage", "", "networkErrorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "getHttpErrorMessage", "()Ljava/lang/String;", "getNetworkErrorMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ErrorMessage {
        private final String httpErrorMessage;
        private final String networkErrorMessage;

        public static /* synthetic */ ErrorMessage copy$default(ErrorMessage errorMessage, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorMessage.httpErrorMessage;
            }
            if ((i & 2) != 0) {
                str2 = errorMessage.networkErrorMessage;
            }
            return errorMessage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHttpErrorMessage() {
            return this.httpErrorMessage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNetworkErrorMessage() {
            return this.networkErrorMessage;
        }

        public final ErrorMessage copy(String httpErrorMessage, String networkErrorMessage) {
            return new ErrorMessage(httpErrorMessage, networkErrorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorMessage)) {
                return false;
            }
            ErrorMessage errorMessage = (ErrorMessage) other;
            return Intrinsics.areEqual(this.httpErrorMessage, errorMessage.httpErrorMessage) && Intrinsics.areEqual(this.networkErrorMessage, errorMessage.networkErrorMessage);
        }

        public int hashCode() {
            String str = this.httpErrorMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.networkErrorMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ErrorMessage(httpErrorMessage=" + this.httpErrorMessage + ", networkErrorMessage=" + this.networkErrorMessage + ')';
        }

        public ErrorMessage(String str, String str2) {
            this.httpErrorMessage = str;
            this.networkErrorMessage = str2;
        }

        public final String getHttpErrorMessage() {
            return this.httpErrorMessage;
        }

        public final String getNetworkErrorMessage() {
            return this.networkErrorMessage;
        }
    }

    /* JADX INFO: compiled from: MessageCenterInteraction.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "", "body", "", "(Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Status {
        private final String body;

        public static /* synthetic */ Status copy$default(Status status, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = status.body;
            }
            return status.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final Status copy(String body) {
            return new Status(body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Status) && Intrinsics.areEqual(this.body, ((Status) other).body);
        }

        public int hashCode() {
            String str = this.body;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Status(body=" + this.body + ')';
        }

        public Status(String str) {
            this.body = str;
        }

        public final String getBody() {
            return this.body;
        }
    }

    /* JADX INFO: compiled from: MessageCenterInteraction.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "", "body", "", "(Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class AutomatedMessage {
        private final String body;

        public static /* synthetic */ AutomatedMessage copy$default(AutomatedMessage automatedMessage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = automatedMessage.body;
            }
            return automatedMessage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final AutomatedMessage copy(String body) {
            return new AutomatedMessage(body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AutomatedMessage) && Intrinsics.areEqual(this.body, ((AutomatedMessage) other).body);
        }

        public int hashCode() {
            String str = this.body;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "AutomatedMessage(body=" + this.body + ')';
        }

        public AutomatedMessage(String str) {
            this.body = str;
        }

        public final String getBody() {
            return this.body;
        }
    }

    /* JADX INFO: compiled from: MessageCenterInteraction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "", "request", "", "require", "initial", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;", "edit", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;)V", "getEdit", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;", "getInitial", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;", "getRequest", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRequire", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;)Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "equals", "other", "hashCode", "", "toString", "", "Edit", "Initial", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Profile {
        private final Edit edit;
        private final Initial initial;
        private final Boolean request;
        private final Boolean require;

        public static /* synthetic */ Profile copy$default(Profile profile, Boolean bool, Boolean bool2, Initial initial, Edit edit, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = profile.request;
            }
            if ((i & 2) != 0) {
                bool2 = profile.require;
            }
            if ((i & 4) != 0) {
                initial = profile.initial;
            }
            if ((i & 8) != 0) {
                edit = profile.edit;
            }
            return profile.copy(bool, bool2, initial, edit);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getRequire() {
            return this.require;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Initial getInitial() {
            return this.initial;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Edit getEdit() {
            return this.edit;
        }

        public final Profile copy(Boolean request, Boolean require, Initial initial, Edit edit) {
            return new Profile(request, require, initial, edit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return Intrinsics.areEqual(this.request, profile.request) && Intrinsics.areEqual(this.require, profile.require) && Intrinsics.areEqual(this.initial, profile.initial) && Intrinsics.areEqual(this.edit, profile.edit);
        }

        public int hashCode() {
            Boolean bool = this.request;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.require;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Initial initial = this.initial;
            int iHashCode3 = (iHashCode2 + (initial == null ? 0 : initial.hashCode())) * 31;
            Edit edit = this.edit;
            return iHashCode3 + (edit != null ? edit.hashCode() : 0);
        }

        public String toString() {
            return "Profile(request=" + this.request + ", require=" + this.require + ", initial=" + this.initial + ", edit=" + this.edit + ')';
        }

        public Profile(Boolean bool, Boolean bool2, Initial initial, Edit edit) {
            this.request = bool;
            this.require = bool2;
            this.initial = initial;
            this.edit = edit;
        }

        public final Boolean getRequest() {
            return this.request;
        }

        public final Boolean getRequire() {
            return this.require;
        }

        public final Initial getInitial() {
            return this.initial;
        }

        public final Edit getEdit() {
            return this.edit;
        }

        /* JADX INFO: compiled from: MessageCenterInteraction.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Initial;", "", "title", "", "nameHint", "emailHint", "skipButton", "saveButton", "emailExplanation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmailExplanation", "()Ljava/lang/String;", "getEmailHint", "getNameHint", "getSaveButton", "getSkipButton", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Initial {
            private final String emailExplanation;
            private final String emailHint;
            private final String nameHint;
            private final String saveButton;
            private final String skipButton;
            private final String title;

            public static /* synthetic */ Initial copy$default(Initial initial, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = initial.title;
                }
                if ((i & 2) != 0) {
                    str2 = initial.nameHint;
                }
                if ((i & 4) != 0) {
                    str3 = initial.emailHint;
                }
                if ((i & 8) != 0) {
                    str4 = initial.skipButton;
                }
                if ((i & 16) != 0) {
                    str5 = initial.saveButton;
                }
                if ((i & 32) != 0) {
                    str6 = initial.emailExplanation;
                }
                String str7 = str5;
                String str8 = str6;
                return initial.copy(str, str2, str3, str4, str7, str8);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNameHint() {
                return this.nameHint;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getEmailHint() {
                return this.emailHint;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getSkipButton() {
                return this.skipButton;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSaveButton() {
                return this.saveButton;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getEmailExplanation() {
                return this.emailExplanation;
            }

            public final Initial copy(String title, String nameHint, String emailHint, String skipButton, String saveButton, String emailExplanation) {
                return new Initial(title, nameHint, emailHint, skipButton, saveButton, emailExplanation);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Initial)) {
                    return false;
                }
                Initial initial = (Initial) other;
                return Intrinsics.areEqual(this.title, initial.title) && Intrinsics.areEqual(this.nameHint, initial.nameHint) && Intrinsics.areEqual(this.emailHint, initial.emailHint) && Intrinsics.areEqual(this.skipButton, initial.skipButton) && Intrinsics.areEqual(this.saveButton, initial.saveButton) && Intrinsics.areEqual(this.emailExplanation, initial.emailExplanation);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.nameHint;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.emailHint;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.skipButton;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.saveButton;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.emailExplanation;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            public String toString() {
                return "Initial(title=" + this.title + ", nameHint=" + this.nameHint + ", emailHint=" + this.emailHint + ", skipButton=" + this.skipButton + ", saveButton=" + this.saveButton + ", emailExplanation=" + this.emailExplanation + ')';
            }

            public Initial(String str, String str2, String str3, String str4, String str5, String str6) {
                this.title = str;
                this.nameHint = str2;
                this.emailHint = str3;
                this.skipButton = str4;
                this.saveButton = str5;
                this.emailExplanation = str6;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getNameHint() {
                return this.nameHint;
            }

            public final String getEmailHint() {
                return this.emailHint;
            }

            public final String getSkipButton() {
                return this.skipButton;
            }

            public final String getSaveButton() {
                return this.saveButton;
            }

            public final String getEmailExplanation() {
                return this.emailExplanation;
            }
        }

        /* JADX INFO: compiled from: MessageCenterInteraction.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile$Edit;", "", "title", "", "nameHint", "emailHint", "skipButton", "saveButton", "emailExplanation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmailExplanation", "()Ljava/lang/String;", "getEmailHint", "getNameHint", "getSaveButton", "getSkipButton", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Edit {
            private final String emailExplanation;
            private final String emailHint;
            private final String nameHint;
            private final String saveButton;
            private final String skipButton;
            private final String title;

            public static /* synthetic */ Edit copy$default(Edit edit, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = edit.title;
                }
                if ((i & 2) != 0) {
                    str2 = edit.nameHint;
                }
                if ((i & 4) != 0) {
                    str3 = edit.emailHint;
                }
                if ((i & 8) != 0) {
                    str4 = edit.skipButton;
                }
                if ((i & 16) != 0) {
                    str5 = edit.saveButton;
                }
                if ((i & 32) != 0) {
                    str6 = edit.emailExplanation;
                }
                String str7 = str5;
                String str8 = str6;
                return edit.copy(str, str2, str3, str4, str7, str8);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getNameHint() {
                return this.nameHint;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getEmailHint() {
                return this.emailHint;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getSkipButton() {
                return this.skipButton;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSaveButton() {
                return this.saveButton;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getEmailExplanation() {
                return this.emailExplanation;
            }

            public final Edit copy(String title, String nameHint, String emailHint, String skipButton, String saveButton, String emailExplanation) {
                return new Edit(title, nameHint, emailHint, skipButton, saveButton, emailExplanation);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Edit)) {
                    return false;
                }
                Edit edit = (Edit) other;
                return Intrinsics.areEqual(this.title, edit.title) && Intrinsics.areEqual(this.nameHint, edit.nameHint) && Intrinsics.areEqual(this.emailHint, edit.emailHint) && Intrinsics.areEqual(this.skipButton, edit.skipButton) && Intrinsics.areEqual(this.saveButton, edit.saveButton) && Intrinsics.areEqual(this.emailExplanation, edit.emailExplanation);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.nameHint;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.emailHint;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.skipButton;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.saveButton;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.emailExplanation;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            public String toString() {
                return "Edit(title=" + this.title + ", nameHint=" + this.nameHint + ", emailHint=" + this.emailHint + ", skipButton=" + this.skipButton + ", saveButton=" + this.saveButton + ", emailExplanation=" + this.emailExplanation + ')';
            }

            public Edit(String str, String str2, String str3, String str4, String str5, String str6) {
                this.title = str;
                this.nameHint = str2;
                this.emailHint = str3;
                this.skipButton = str4;
                this.saveButton = str5;
                this.emailExplanation = str6;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getNameHint() {
                return this.nameHint;
            }

            public final String getEmailHint() {
                return this.emailHint;
            }

            public final String getSkipButton() {
                return this.skipButton;
            }

            public final String getSaveButton() {
                return this.saveButton;
            }

            public final String getEmailExplanation() {
                return this.emailExplanation;
            }
        }
    }
}
