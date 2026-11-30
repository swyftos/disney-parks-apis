package apptentive.com.android.feedback.engagement.interactions;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InteractionType {

    @NotNull
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String ENJOYMENT_DIALOG = "EnjoymentDialog";

    @NotNull
    private static final InteractionType EnjoymentDialog = new InteractionType(ENJOYMENT_DIALOG);

    @NotNull
    private static final String RATING_DIALOG = "RatingDialog";

    @NotNull
    private static final InteractionType RatingDialog = new InteractionType(RATING_DIALOG);

    @NotNull
    private static final String MESSAGE_CENTER = "MessageCenter";

    @NotNull
    private static final InteractionType MessageCenter = new InteractionType(MESSAGE_CENTER);

    @NotNull
    private static final String APP_STORE_RATING = "AppStoreRating";

    @NotNull
    private static final InteractionType AppStoreRating = new InteractionType(APP_STORE_RATING);

    @NotNull
    private static final String GOOGLE_IN_APP_REVIEW = "InAppRatingDialog";

    @NotNull
    private static final InteractionType GoogleInAppReview = new InteractionType(GOOGLE_IN_APP_REVIEW);

    @NotNull
    private static final String SURVEY = "Survey";

    @NotNull
    private static final InteractionType Survey = new InteractionType(SURVEY);

    @NotNull
    private static final String TEXT_MODAL = "TextModal";

    @NotNull
    private static final InteractionType TextModal = new InteractionType(TEXT_MODAL);

    @NotNull
    private static final String NAVIGATE_TO_LINK = "NavigateToLink";

    @NotNull
    private static final InteractionType NavigateToLink = new InteractionType(NAVIGATE_TO_LINK);

    @NotNull
    private static final String INITIATOR = "Initiator";

    @NotNull
    private static final InteractionType Initiator = new InteractionType(INITIATOR);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\"H\u0000¢\u0006\u0002\b#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\b¨\u0006$"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionType$Companion;", "", "()V", "APP_STORE_RATING", "", InteractionType.APP_STORE_RATING, "Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "getAppStoreRating", "()Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "ENJOYMENT_DIALOG", InteractionType.ENJOYMENT_DIALOG, "getEnjoymentDialog", "GOOGLE_IN_APP_REVIEW", "GoogleInAppReview", "getGoogleInAppReview", "INITIATOR", InteractionType.INITIATOR, "getInitiator", "MESSAGE_CENTER", InteractionType.MESSAGE_CENTER, "getMessageCenter", "NAVIGATE_TO_LINK", InteractionType.NAVIGATE_TO_LINK, "getNavigateToLink", "RATING_DIALOG", InteractionType.RATING_DIALOG, "getRatingDialog", "SURVEY", InteractionType.SURVEY, "getSurvey", "TEXT_MODAL", InteractionType.TEXT_MODAL, "getTextModal", "names", "", "names$apptentive_feedback_release", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InteractionType getAppStoreRating() {
            return InteractionType.AppStoreRating;
        }

        @NotNull
        public final InteractionType getEnjoymentDialog() {
            return InteractionType.EnjoymentDialog;
        }

        @NotNull
        public final InteractionType getGoogleInAppReview() {
            return InteractionType.GoogleInAppReview;
        }

        @NotNull
        public final InteractionType getInitiator() {
            return InteractionType.Initiator;
        }

        @NotNull
        public final InteractionType getMessageCenter() {
            return InteractionType.MessageCenter;
        }

        @NotNull
        public final InteractionType getNavigateToLink() {
            return InteractionType.NavigateToLink;
        }

        @NotNull
        public final InteractionType getRatingDialog() {
            return InteractionType.RatingDialog;
        }

        @NotNull
        public final InteractionType getSurvey() {
            return InteractionType.Survey;
        }

        @NotNull
        public final InteractionType getTextModal() {
            return InteractionType.TextModal;
        }

        @NotNull
        public final List<String> names$apptentive_feedback_release() {
            return CollectionsKt.listOf(new String[]{InteractionType.ENJOYMENT_DIALOG, InteractionType.RATING_DIALOG, InteractionType.MESSAGE_CENTER, InteractionType.APP_STORE_RATING, InteractionType.GOOGLE_IN_APP_REVIEW, InteractionType.SURVEY, InteractionType.TEXT_MODAL, InteractionType.NAVIGATE_TO_LINK, InteractionType.INITIATOR});
        }

        private Companion() {
        }
    }

    public InteractionType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
    }

    public static /* synthetic */ InteractionType copy$default(InteractionType interactionType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interactionType.name;
        }
        return interactionType.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final InteractionType copy(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new InteractionType(name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InteractionType) && Intrinsics.areEqual(this.name, ((InteractionType) other).name);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name;
    }
}
