package apptentive.com.android.feedback.rating.reviewmanager;

import android.app.Activity;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GooglePlayReviewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0012\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/rating/reviewmanager/GooglePlayReviewManager;", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManager;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "reviewManager", "Lcom/google/android/play/core/review/ReviewManager;", "isInAppReviewSupported", "", "notifyFailure", "", "callback", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewCallback;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "startReview", "reviewInfo", "Lcom/google/android/play/core/review/ReviewInfo;", "startReviewFlow", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GooglePlayReviewManager implements InAppReviewManager {
    private final Activity activity;
    private final ReviewManager reviewManager;

    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager
    public boolean isInAppReviewSupported() {
        return true;
    }

    public GooglePlayReviewManager(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        ReviewManager reviewManagerCreate = ReviewManagerFactory.create(activity);
        Intrinsics.checkNotNullExpressionValue(reviewManagerCreate, "create(activity)");
        this.reviewManager = reviewManagerCreate;
    }

    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager
    public void startReviewFlow(final InAppReviewCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d(LogTags.INSTANCE.getIN_APP_REVIEW(), "Requesting in-app review...");
        Task<ReviewInfo> taskRequestReviewFlow = this.reviewManager.requestReviewFlow();
        Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "reviewManager.requestReviewFlow()");
        final Function1<ReviewInfo, Unit> function1 = new Function1<ReviewInfo, Unit>() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager.startReviewFlow.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ReviewInfo reviewInfo) {
                invoke2(reviewInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ReviewInfo reviewInfo) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    Log.d(LogTags.INSTANCE.getIN_APP_REVIEW(), "ReviewInfo request complete (took " + jCurrentTimeMillis2 + " ms). Launching startReviewFlow...");
                    GooglePlayReviewManager googlePlayReviewManager = this;
                    Activity activity = googlePlayReviewManager.activity;
                    Intrinsics.checkNotNullExpressionValue(reviewInfo, "reviewInfo");
                    googlePlayReviewManager.startReview(activity, reviewInfo, callback);
                } catch (Exception e) {
                    this.notifyFailure(callback, e, "Failure occurred in startReview call (took " + jCurrentTimeMillis2 + " ms)");
                }
            }
        };
        taskRequestReviewFlow.addOnSuccessListener(new OnSuccessListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                GooglePlayReviewManager.startReviewFlow$lambda$0(function1, obj);
            }
        });
        taskRequestReviewFlow.addOnFailureListener(new OnFailureListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GooglePlayReviewManager.startReviewFlow$lambda$1(jCurrentTimeMillis, this, callback, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReviewFlow$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReviewFlow$lambda$1(long j, GooglePlayReviewManager this$0, InAppReviewCallback callback, Exception exception) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this$0.notifyFailure(callback, exception, "ReviewInfo request failed (took " + (System.currentTimeMillis() - j) + " ms).");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyFailure(InAppReviewCallback callback, Exception exception, String message) {
        Log.e(LogTags.INSTANCE.getIN_APP_REVIEW(), message, exception);
        callback.onReviewFlowFailed(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startReview(Activity activity, ReviewInfo reviewInfo, final InAppReviewCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task<Void> taskLaunchReviewFlow = this.reviewManager.launchReviewFlow(activity, reviewInfo);
        Intrinsics.checkNotNullExpressionValue(taskLaunchReviewFlow, "reviewManager.launchRevi…low(activity, reviewInfo)");
        final Function1<Void, Unit> function1 = new Function1<Void, Unit>() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager.startReview.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Void r1) {
                invoke2(r1);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Void r5) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 < 1000) {
                    this.notifyFailure(callback, null, "In-app review flow completed too fast (" + jCurrentTimeMillis2 + " ms) and we have good reasons to believe it just failed silently.");
                    return;
                }
                Log.d(LogTags.INSTANCE.getIN_APP_REVIEW(), "In-app review complete (took " + jCurrentTimeMillis2 + " ms)");
                callback.onReviewComplete();
            }
        };
        taskLaunchReviewFlow.addOnSuccessListener(new OnSuccessListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                GooglePlayReviewManager.startReview$lambda$2(function1, obj);
            }
        });
        taskLaunchReviewFlow.addOnFailureListener(new OnFailureListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GooglePlayReviewManager.startReview$lambda$3(jCurrentTimeMillis, this, callback, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReview$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReview$lambda$3(long j, GooglePlayReviewManager this$0, InAppReviewCallback callback, Exception exception) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this$0.notifyFailure(callback, exception, "Unable to launch in-app review (took " + (System.currentTimeMillis() - j) + " ms)");
    }
}
