package apptentive.com.android.feedback.ratingdialog;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BC\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/ratingdialog/RatingDialogInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", NotificationUtils.TITLE_DEFAULT, NotificationUtils.BODY_DEFAULT, "rateText", "remindText", "declineText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getDeclineText", "getRateText", "getRemindText", "getTitle", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RatingDialogInteraction extends Interaction {

    @NotNull
    public static final String TAG = "APPTENTIVE_REMIND_DIALOG";

    @Nullable
    private final String body;

    /* JADX INFO: renamed from: declineText, reason: from kotlin metadata and from toString */
    @Nullable
    private final String decline_text;

    /* JADX INFO: renamed from: rateText, reason: from kotlin metadata and from toString */
    @Nullable
    private final String rate_text;

    /* JADX INFO: renamed from: remindText, reason: from kotlin metadata and from toString */
    @Nullable
    private final String remind_text;

    @Nullable
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingDialogInteraction(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        super(str, InteractionType.INSTANCE.getRatingDialog());
        Intrinsics.checkNotNullParameter(str, "id");
        this.title = str2;
        this.body = str3;
        this.rate_text = str4;
        this.remind_text = str5;
        this.decline_text = str6;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RatingDialogInteraction)) {
            return false;
        }
        RatingDialogInteraction ratingDialogInteraction = (RatingDialogInteraction) other;
        return Intrinsics.areEqual(this.title, ratingDialogInteraction.title) && Intrinsics.areEqual(this.body, ratingDialogInteraction.body) && Intrinsics.areEqual(this.rate_text, ratingDialogInteraction.rate_text) && Intrinsics.areEqual(this.remind_text, ratingDialogInteraction.remind_text) && Intrinsics.areEqual(this.decline_text, ratingDialogInteraction.decline_text);
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    /* JADX INFO: renamed from: getDeclineText, reason: from getter */
    public final String getDecline_text() {
        return this.decline_text;
    }

    @Nullable
    /* JADX INFO: renamed from: getRateText, reason: from getter */
    public final String getRate_text() {
        return this.rate_text;
    }

    @Nullable
    /* JADX INFO: renamed from: getRemindText, reason: from getter */
    public final String getRemind_text() {
        return this.remind_text;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.rate_text;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.remind_text;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.decline_text;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    @NotNull
    public String toString() {
        return RatingDialogInteraction.class.getSimpleName() + " (id=" + getId() + ", title=\"" + this.title + "\", body=\"" + this.body + "\", rate_text=\"" + this.rate_text + "\", remind_text=\"" + this.remind_text + "\", decline_text=\"" + this.decline_text + "\")";
    }
}
