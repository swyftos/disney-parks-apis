package apptentive.com.android.feedback.messagecenter.view;

import apptentive.com.android.feedback.model.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/messagecenter/view/MessageViewData;", "", "listItemType", "Lapptentive/com/android/feedback/messagecenter/view/ListItemType;", "greetingData", "Lapptentive/com/android/feedback/messagecenter/view/GreetingData;", "profileData", "Lapptentive/com/android/feedback/messagecenter/view/ProfileViewData;", "message", "Lapptentive/com/android/feedback/model/Message;", "(Lapptentive/com/android/feedback/messagecenter/view/ListItemType;Lapptentive/com/android/feedback/messagecenter/view/GreetingData;Lapptentive/com/android/feedback/messagecenter/view/ProfileViewData;Lapptentive/com/android/feedback/model/Message;)V", "getGreetingData", "()Lapptentive/com/android/feedback/messagecenter/view/GreetingData;", "getListItemType", "()Lapptentive/com/android/feedback/messagecenter/view/ListItemType;", "getMessage", "()Lapptentive/com/android/feedback/model/Message;", "getProfileData", "()Lapptentive/com/android/feedback/messagecenter/view/ProfileViewData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-message-center_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessageViewData {

    @Nullable
    private final GreetingData greetingData;

    @NotNull
    private final ListItemType listItemType;

    @Nullable
    private final Message message;

    @Nullable
    private final ProfileViewData profileData;

    public MessageViewData(@NotNull ListItemType listItemType, @Nullable GreetingData greetingData, @Nullable ProfileViewData profileViewData, @Nullable Message message) {
        Intrinsics.checkNotNullParameter(listItemType, "listItemType");
        this.listItemType = listItemType;
        this.greetingData = greetingData;
        this.profileData = profileViewData;
        this.message = message;
    }

    public static /* synthetic */ MessageViewData copy$default(MessageViewData messageViewData, ListItemType listItemType, GreetingData greetingData, ProfileViewData profileViewData, Message message, int i, Object obj) {
        if ((i & 1) != 0) {
            listItemType = messageViewData.listItemType;
        }
        if ((i & 2) != 0) {
            greetingData = messageViewData.greetingData;
        }
        if ((i & 4) != 0) {
            profileViewData = messageViewData.profileData;
        }
        if ((i & 8) != 0) {
            message = messageViewData.message;
        }
        return messageViewData.copy(listItemType, greetingData, profileViewData, message);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ListItemType getListItemType() {
        return this.listItemType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GreetingData getGreetingData() {
        return this.greetingData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProfileViewData getProfileData() {
        return this.profileData;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Message getMessage() {
        return this.message;
    }

    @NotNull
    public final MessageViewData copy(@NotNull ListItemType listItemType, @Nullable GreetingData greetingData, @Nullable ProfileViewData profileData, @Nullable Message message) {
        Intrinsics.checkNotNullParameter(listItemType, "listItemType");
        return new MessageViewData(listItemType, greetingData, profileData, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageViewData)) {
            return false;
        }
        MessageViewData messageViewData = (MessageViewData) other;
        return this.listItemType == messageViewData.listItemType && Intrinsics.areEqual(this.greetingData, messageViewData.greetingData) && Intrinsics.areEqual(this.profileData, messageViewData.profileData) && Intrinsics.areEqual(this.message, messageViewData.message);
    }

    @Nullable
    public final GreetingData getGreetingData() {
        return this.greetingData;
    }

    @NotNull
    public final ListItemType getListItemType() {
        return this.listItemType;
    }

    @Nullable
    public final Message getMessage() {
        return this.message;
    }

    @Nullable
    public final ProfileViewData getProfileData() {
        return this.profileData;
    }

    public int hashCode() {
        int iHashCode = this.listItemType.hashCode() * 31;
        GreetingData greetingData = this.greetingData;
        int iHashCode2 = (iHashCode + (greetingData == null ? 0 : greetingData.hashCode())) * 31;
        ProfileViewData profileViewData = this.profileData;
        int iHashCode3 = (iHashCode2 + (profileViewData == null ? 0 : profileViewData.hashCode())) * 31;
        Message message = this.message;
        return iHashCode3 + (message != null ? message.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageViewData(listItemType=" + this.listItemType + ", greetingData=" + this.greetingData + ", profileData=" + this.profileData + ", message=" + this.message + ')';
    }
}
