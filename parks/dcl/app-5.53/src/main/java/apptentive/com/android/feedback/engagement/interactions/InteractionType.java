package apptentive.com.android.feedback.engagement.interactions;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InteractionType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InteractionType {
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ENJOYMENT_DIALOG = "EnjoymentDialog";
    private static final InteractionType EnjoymentDialog = new InteractionType(ENJOYMENT_DIALOG);
    private static final String RATING_DIALOG = "RatingDialog";
    private static final InteractionType RatingDialog = new InteractionType(RATING_DIALOG);
    private static final String MESSAGE_CENTER = "MessageCenter";
    private static final InteractionType MessageCenter = new InteractionType(MESSAGE_CENTER);
    private static final String APP_STORE_RATING = "AppStoreRating";
    private static final InteractionType AppStoreRating = new InteractionType(APP_STORE_RATING);
    private static final String GOOGLE_IN_APP_REVIEW = "InAppRatingDialog";
    private static final InteractionType GoogleInAppReview = new InteractionType(GOOGLE_IN_APP_REVIEW);
    private static final String SURVEY = "Survey";
    private static final InteractionType Survey = new InteractionType(SURVEY);
    private static final String TEXT_MODAL = "TextModal";
    private static final InteractionType TextModal = new InteractionType(TEXT_MODAL);
    private static final String NAVIGATE_TO_LINK = "NavigateToLink";
    private static final InteractionType NavigateToLink = new InteractionType(NAVIGATE_TO_LINK);
    private static final String INITIATOR = "Initiator";
    private static final InteractionType Initiator = new InteractionType(INITIATOR);

    public static /* synthetic */ InteractionType copy$default(InteractionType interactionType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interactionType.name;
        }
        return interactionType.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final InteractionType copy(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new InteractionType(name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InteractionType) && Intrinsics.areEqual(this.name, ((InteractionType) other).name);
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public InteractionType(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }

    /* JADX INFO: compiled from: InteractionType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\"H\u0000¢\u0006\u0002\b#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\b¨\u0006$"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionType$Companion;", "", "()V", "APP_STORE_RATING", "", InteractionType.APP_STORE_RATING, "Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "getAppStoreRating", "()Lapptentive/com/android/feedback/engagement/interactions/InteractionType;", "ENJOYMENT_DIALOG", InteractionType.ENJOYMENT_DIALOG, "getEnjoymentDialog", "GOOGLE_IN_APP_REVIEW", "GoogleInAppReview", "getGoogleInAppReview", "INITIATOR", InteractionType.INITIATOR, "getInitiator", "MESSAGE_CENTER", InteractionType.MESSAGE_CENTER, "getMessageCenter", "NAVIGATE_TO_LINK", InteractionType.NAVIGATE_TO_LINK, "getNavigateToLink", "RATING_DIALOG", InteractionType.RATING_DIALOG, "getRatingDialog", "SURVEY", InteractionType.SURVEY, "getSurvey", "TEXT_MODAL", InteractionType.TEXT_MODAL, "getTextModal", "names", "", "names$apptentive_feedback_release", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InteractionType getEnjoymentDialog() {
            return InteractionType.EnjoymentDialog;
        }

        public final InteractionType getRatingDialog() {
            return InteractionType.RatingDialog;
        }

        public final InteractionType getMessageCenter() {
            return InteractionType.MessageCenter;
        }

        public final InteractionType getAppStoreRating() {
            return InteractionType.AppStoreRating;
        }

        public final InteractionType getGoogleInAppReview() {
            return InteractionType.GoogleInAppReview;
        }

        public final InteractionType getSurvey() {
            return InteractionType.Survey;
        }

        public final InteractionType getTextModal() {
            return InteractionType.TextModal;
        }

        public final InteractionType getNavigateToLink() {
            return InteractionType.NavigateToLink;
        }

        public final InteractionType getInitiator() {
            return InteractionType.Initiator;
        }

        public final List<String> names$apptentive_feedback_release() {
            return CollectionsKt.listOf(new String[]{InteractionType.ENJOYMENT_DIALOG, InteractionType.RATING_DIALOG, InteractionType.MESSAGE_CENTER, InteractionType.APP_STORE_RATING, InteractionType.GOOGLE_IN_APP_REVIEW, InteractionType.SURVEY, InteractionType.TEXT_MODAL, InteractionType.NAVIGATE_TO_LINK, InteractionType.INITIATOR});
        }
    }
}
