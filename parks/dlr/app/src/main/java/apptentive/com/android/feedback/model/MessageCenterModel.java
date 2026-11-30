package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.message.MessageCenterInteraction;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0011HÆ\u0003Js\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016¨\u00063"}, d2 = {"Lapptentive/com/android/feedback/model/MessageCenterModel;", "", "interactionId", "", NotificationUtils.TITLE_DEFAULT, "branding", "composer", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "greeting", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", "status", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "automatedMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "errorMessage", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "profile", "Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;)V", "getAutomatedMessage", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$AutomatedMessage;", "getBranding", "()Ljava/lang/String;", "getComposer", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Composer;", "getErrorMessage", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$ErrorMessage;", "getGreeting", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Greeting;", "getInteractionId", "getProfile", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Profile;", "getStatus", "()Lapptentive/com/android/feedback/message/MessageCenterInteraction$Status;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessageCenterModel {

    @Nullable
    private final MessageCenterInteraction.AutomatedMessage automatedMessage;

    @Nullable
    private final String branding;

    @Nullable
    private final MessageCenterInteraction.Composer composer;

    @Nullable
    private final MessageCenterInteraction.ErrorMessage errorMessage;

    @Nullable
    private final MessageCenterInteraction.Greeting greeting;

    @NotNull
    private final String interactionId;

    @Nullable
    private final MessageCenterInteraction.Profile profile;

    @Nullable
    private final MessageCenterInteraction.Status status;

    @Nullable
    private final String title;

    public MessageCenterModel(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable MessageCenterInteraction.Composer composer, @Nullable MessageCenterInteraction.Greeting greeting, @Nullable MessageCenterInteraction.Status status, @Nullable MessageCenterInteraction.AutomatedMessage automatedMessage, @Nullable MessageCenterInteraction.ErrorMessage errorMessage, @Nullable MessageCenterInteraction.Profile profile) {
        Intrinsics.checkNotNullParameter(str, "interactionId");
        this.interactionId = str;
        this.title = str2;
        this.branding = str3;
        this.composer = composer;
        this.greeting = greeting;
        this.status = status;
        this.automatedMessage = automatedMessage;
        this.errorMessage = errorMessage;
        this.profile = profile;
    }

    public static /* synthetic */ MessageCenterModel copy$default(MessageCenterModel messageCenterModel, String str, String str2, String str3, MessageCenterInteraction.Composer composer, MessageCenterInteraction.Greeting greeting, MessageCenterInteraction.Status status, MessageCenterInteraction.AutomatedMessage automatedMessage, MessageCenterInteraction.ErrorMessage errorMessage, MessageCenterInteraction.Profile profile, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageCenterModel.interactionId;
        }
        if ((i & 2) != 0) {
            str2 = messageCenterModel.title;
        }
        if ((i & 4) != 0) {
            str3 = messageCenterModel.branding;
        }
        if ((i & 8) != 0) {
            composer = messageCenterModel.composer;
        }
        if ((i & 16) != 0) {
            greeting = messageCenterModel.greeting;
        }
        if ((i & 32) != 0) {
            status = messageCenterModel.status;
        }
        if ((i & 64) != 0) {
            automatedMessage = messageCenterModel.automatedMessage;
        }
        if ((i & 128) != 0) {
            errorMessage = messageCenterModel.errorMessage;
        }
        if ((i & 256) != 0) {
            profile = messageCenterModel.profile;
        }
        MessageCenterInteraction.ErrorMessage errorMessage2 = errorMessage;
        MessageCenterInteraction.Profile profile2 = profile;
        MessageCenterInteraction.Status status2 = status;
        MessageCenterInteraction.AutomatedMessage automatedMessage2 = automatedMessage;
        MessageCenterInteraction.Greeting greeting2 = greeting;
        String str4 = str3;
        return messageCenterModel.copy(str, str2, str4, composer, greeting2, status2, automatedMessage2, errorMessage2, profile2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInteractionId() {
        return this.interactionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBranding() {
        return this.branding;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MessageCenterInteraction.Composer getComposer() {
        return this.composer;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MessageCenterInteraction.Greeting getGreeting() {
        return this.greeting;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MessageCenterInteraction.Status getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MessageCenterInteraction.AutomatedMessage getAutomatedMessage() {
        return this.automatedMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MessageCenterInteraction.ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MessageCenterInteraction.Profile getProfile() {
        return this.profile;
    }

    @NotNull
    public final MessageCenterModel copy(@NotNull String interactionId, @Nullable String title, @Nullable String branding, @Nullable MessageCenterInteraction.Composer composer, @Nullable MessageCenterInteraction.Greeting greeting, @Nullable MessageCenterInteraction.Status status, @Nullable MessageCenterInteraction.AutomatedMessage automatedMessage, @Nullable MessageCenterInteraction.ErrorMessage errorMessage, @Nullable MessageCenterInteraction.Profile profile) {
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        return new MessageCenterModel(interactionId, title, branding, composer, greeting, status, automatedMessage, errorMessage, profile);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageCenterModel)) {
            return false;
        }
        MessageCenterModel messageCenterModel = (MessageCenterModel) other;
        return Intrinsics.areEqual(this.interactionId, messageCenterModel.interactionId) && Intrinsics.areEqual(this.title, messageCenterModel.title) && Intrinsics.areEqual(this.branding, messageCenterModel.branding) && Intrinsics.areEqual(this.composer, messageCenterModel.composer) && Intrinsics.areEqual(this.greeting, messageCenterModel.greeting) && Intrinsics.areEqual(this.status, messageCenterModel.status) && Intrinsics.areEqual(this.automatedMessage, messageCenterModel.automatedMessage) && Intrinsics.areEqual(this.errorMessage, messageCenterModel.errorMessage) && Intrinsics.areEqual(this.profile, messageCenterModel.profile);
    }

    @Nullable
    public final MessageCenterInteraction.AutomatedMessage getAutomatedMessage() {
        return this.automatedMessage;
    }

    @Nullable
    public final String getBranding() {
        return this.branding;
    }

    @Nullable
    public final MessageCenterInteraction.Composer getComposer() {
        return this.composer;
    }

    @Nullable
    public final MessageCenterInteraction.ErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final MessageCenterInteraction.Greeting getGreeting() {
        return this.greeting;
    }

    @NotNull
    public final String getInteractionId() {
        return this.interactionId;
    }

    @Nullable
    public final MessageCenterInteraction.Profile getProfile() {
        return this.profile;
    }

    @Nullable
    public final MessageCenterInteraction.Status getStatus() {
        return this.status;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.interactionId.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.branding;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MessageCenterInteraction.Composer composer = this.composer;
        int iHashCode4 = (iHashCode3 + (composer == null ? 0 : composer.hashCode())) * 31;
        MessageCenterInteraction.Greeting greeting = this.greeting;
        int iHashCode5 = (iHashCode4 + (greeting == null ? 0 : greeting.hashCode())) * 31;
        MessageCenterInteraction.Status status = this.status;
        int iHashCode6 = (iHashCode5 + (status == null ? 0 : status.hashCode())) * 31;
        MessageCenterInteraction.AutomatedMessage automatedMessage = this.automatedMessage;
        int iHashCode7 = (iHashCode6 + (automatedMessage == null ? 0 : automatedMessage.hashCode())) * 31;
        MessageCenterInteraction.ErrorMessage errorMessage = this.errorMessage;
        int iHashCode8 = (iHashCode7 + (errorMessage == null ? 0 : errorMessage.hashCode())) * 31;
        MessageCenterInteraction.Profile profile = this.profile;
        return iHashCode8 + (profile != null ? profile.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageCenterModel(interactionId=" + this.interactionId + ", title=" + this.title + ", branding=" + this.branding + ", composer=" + this.composer + ", greeting=" + this.greeting + ", status=" + this.status + ", automatedMessage=" + this.automatedMessage + ", errorMessage=" + this.errorMessage + ", profile=" + this.profile + ')';
    }
}
