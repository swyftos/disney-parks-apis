package apptentive.com.android.feedback.rating.interaction;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppReviewInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/rating/interaction/InAppReviewInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "equals", "", "other", "", "hashCode", "", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InAppReviewInteraction extends Interaction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppReviewInteraction(String str) {
        super(str, InteractionType.INSTANCE.getGoogleInAppReview());
        Intrinsics.checkNotNullParameter(str, "id");
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof InAppReviewInteraction);
    }

    public int hashCode() {
        return super.hashCode();
    }
}
