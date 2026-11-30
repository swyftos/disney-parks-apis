package apptentive.com.android.feedback.enjoyment;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/enjoyment/EnjoymentDialogInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", NotificationUtils.TITLE_DEFAULT, "yesText", "noText", "dismissText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDismissText", "()Ljava/lang/String;", "getNoText", "getTitle", "getYesText", "toString", "Companion", "apptentive-enjoyment-dialog_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnjoymentDialogInteraction extends Interaction {

    @NotNull
    public static final String TAG = "APPTENTIVE_LOVE_DIALOG";

    @Nullable
    private final String dismissText;

    @NotNull
    private final String noText;

    @NotNull
    private final String title;

    @NotNull
    private final String yesText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnjoymentDialogInteraction(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5) {
        super(str, InteractionType.INSTANCE.getEnjoymentDialog());
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.TITLE_DEFAULT);
        Intrinsics.checkNotNullParameter(str3, "yesText");
        Intrinsics.checkNotNullParameter(str4, "noText");
        this.title = str2;
        this.yesText = str3;
        this.noText = str4;
        this.dismissText = str5;
    }

    @Nullable
    public final String getDismissText() {
        return this.dismissText;
    }

    @NotNull
    public final String getNoText() {
        return this.noText;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getYesText() {
        return this.yesText;
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    @NotNull
    public String toString() {
        return EnjoymentDialogInteraction.class.getSimpleName() + "(id=" + getId() + ", title=\"" + this.title + "\", yesText=\"" + this.yesText + "\", noText=\"" + this.noText + "\")";
    }
}
