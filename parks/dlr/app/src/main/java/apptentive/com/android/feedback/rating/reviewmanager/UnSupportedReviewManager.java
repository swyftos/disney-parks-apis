package apptentive.com.android.feedback.rating.reviewmanager;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/rating/reviewmanager/UnSupportedReviewManager;", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManager;", "()V", "isInAppReviewSupported", "", "startReviewFlow", "", "callback", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewCallback;", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UnSupportedReviewManager implements InAppReviewManager {
    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager
    public boolean isInAppReviewSupported() {
        return false;
    }

    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager
    public void startReviewFlow(@NotNull InAppReviewCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onReviewFlowFailed("In-app review is not supported");
    }
}
