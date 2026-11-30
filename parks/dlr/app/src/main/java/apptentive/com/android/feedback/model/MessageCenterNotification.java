package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/model/MessageCenterNotification;", "", "canShowMessageCenter", "", "unreadMessageCount", "", "personName", "", "personEmail", "(ZILjava/lang/String;Ljava/lang/String;)V", "getCanShowMessageCenter", "()Z", "getPersonEmail", "()Ljava/lang/String;", "getPersonName", "getUnreadMessageCount", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MessageCenterNotification {
    private final boolean canShowMessageCenter;

    @Nullable
    private final String personEmail;

    @Nullable
    private final String personName;
    private final int unreadMessageCount;

    public MessageCenterNotification() {
        this(false, 0, null, null, 15, null);
    }

    public static /* synthetic */ MessageCenterNotification copy$default(MessageCenterNotification messageCenterNotification, boolean z, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = messageCenterNotification.canShowMessageCenter;
        }
        if ((i2 & 2) != 0) {
            i = messageCenterNotification.unreadMessageCount;
        }
        if ((i2 & 4) != 0) {
            str = messageCenterNotification.personName;
        }
        if ((i2 & 8) != 0) {
            str2 = messageCenterNotification.personEmail;
        }
        return messageCenterNotification.copy(z, i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCanShowMessageCenter() {
        return this.canShowMessageCenter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPersonName() {
        return this.personName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPersonEmail() {
        return this.personEmail;
    }

    @NotNull
    public final MessageCenterNotification copy(boolean canShowMessageCenter, int unreadMessageCount, @Nullable String personName, @Nullable String personEmail) {
        return new MessageCenterNotification(canShowMessageCenter, unreadMessageCount, personName, personEmail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageCenterNotification)) {
            return false;
        }
        MessageCenterNotification messageCenterNotification = (MessageCenterNotification) other;
        return this.canShowMessageCenter == messageCenterNotification.canShowMessageCenter && this.unreadMessageCount == messageCenterNotification.unreadMessageCount && Intrinsics.areEqual(this.personName, messageCenterNotification.personName) && Intrinsics.areEqual(this.personEmail, messageCenterNotification.personEmail);
    }

    public final boolean getCanShowMessageCenter() {
        return this.canShowMessageCenter;
    }

    @Nullable
    public final String getPersonEmail() {
        return this.personEmail;
    }

    @Nullable
    public final String getPersonName() {
        return this.personName;
    }

    public final int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.canShowMessageCenter;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((r0 * 31) + Integer.hashCode(this.unreadMessageCount)) * 31;
        String str = this.personName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.personEmail;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageCenterNotification(canShowMessageCenter=" + this.canShowMessageCenter + ", unreadMessageCount=" + this.unreadMessageCount + ", personName=" + this.personName + ", personEmail=" + this.personEmail + ')';
    }

    public MessageCenterNotification(boolean z, int i, @Nullable String str, @Nullable String str2) {
        this.canShowMessageCenter = z;
        this.unreadMessageCount = i;
        this.personName = str;
        this.personEmail = str2;
    }

    public /* synthetic */ MessageCenterNotification(boolean z, int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Apptentive.canShowMessageCenter() : z, (i2 & 2) != 0 ? Apptentive.getUnreadMessageCount() : i, (i2 & 4) != 0 ? Apptentive.getPersonName() : str, (i2 & 8) != 0 ? Apptentive.getPersonEmail() : str2);
    }
}
