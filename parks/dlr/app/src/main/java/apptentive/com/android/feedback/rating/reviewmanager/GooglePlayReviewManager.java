package apptentive.com.android.feedback.rating.reviewmanager;

import android.app.Activity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import fb.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/rating/reviewmanager/GooglePlayReviewManager;", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManager;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewCallback;", "callback", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "message", "", "notifyFailure", "(Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewCallback;Ljava/lang/Exception;Ljava/lang/String;)V", "Lcom/google/android/play/core/review/ReviewInfo;", "reviewInfo", "startReview", "(Landroid/app/Activity;Lcom/google/android/play/core/review/ReviewInfo;Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewCallback;)V", "", "isInAppReviewSupported", "()Z", "startReviewFlow", "(Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewCallback;)V", "Landroid/app/Activity;", "Lfa0/b;", "reviewManager", "Lfa0/b;", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GooglePlayReviewManager implements InAppReviewManager {

    @NotNull
    private final Activity activity;

    @NotNull
    private final fa0.b reviewManager;

    public GooglePlayReviewManager(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        fa0.b bVarA = com.google.android.play.core.review.a.a(activity);
        Intrinsics.checkNotNullExpressionValue(bVarA, "create(activity)");
        this.reviewManager = bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyFailure(InAppReviewCallback callback, Exception exception, String message) {
        fb.d.e(g.a.n(), message, exception);
        callback.onReviewFlowFailed(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startReview(Activity activity, ReviewInfo reviewInfo, final InAppReviewCallback callback) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task taskB = this.reviewManager.b(activity, reviewInfo);
        Intrinsics.checkNotNullExpressionValue(taskB, "reviewManager.launchRevi…low(activity, reviewInfo)");
        final Function1<Void, Unit> function1 = new Function1<Void, Unit>() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager.startReview.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Void) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Void r5) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 < 1000) {
                    this.notifyFailure(callback, null, "In-app review flow completed too fast (" + jCurrentTimeMillis2 + " ms) and we have good reasons to believe it just failed silently.");
                    return;
                }
                fb.d.b(g.a.n(), "In-app review complete (took " + jCurrentTimeMillis2 + " ms)");
                callback.onReviewComplete();
            }
        };
        taskB.addOnSuccessListener(new OnSuccessListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.a
            public final void onSuccess(Object obj) {
                GooglePlayReviewManager.startReview$lambda$2(function1, obj);
            }
        });
        taskB.addOnFailureListener(new OnFailureListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.b
            public final void onFailure(Exception exc) {
                GooglePlayReviewManager.startReview$lambda$3(jCurrentTimeMillis, this, callback, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReview$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReview$lambda$3(long j, GooglePlayReviewManager googlePlayReviewManager, InAppReviewCallback inAppReviewCallback, Exception exc) {
        Intrinsics.checkNotNullParameter(googlePlayReviewManager, "this$0");
        Intrinsics.checkNotNullParameter(inAppReviewCallback, "$callback");
        Intrinsics.checkNotNullParameter(exc, "exception");
        googlePlayReviewManager.notifyFailure(inAppReviewCallback, exc, "Unable to launch in-app review (took " + (System.currentTimeMillis() - j) + " ms)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReviewFlow$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReviewFlow$lambda$1(long j, GooglePlayReviewManager googlePlayReviewManager, InAppReviewCallback inAppReviewCallback, Exception exc) {
        Intrinsics.checkNotNullParameter(googlePlayReviewManager, "this$0");
        Intrinsics.checkNotNullParameter(inAppReviewCallback, "$callback");
        Intrinsics.checkNotNullParameter(exc, "exception");
        googlePlayReviewManager.notifyFailure(inAppReviewCallback, exc, "ReviewInfo request failed (took " + (System.currentTimeMillis() - j) + " ms).");
    }

    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager
    public boolean isInAppReviewSupported() {
        return true;
    }

    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManager
    public void startReviewFlow(@NotNull final InAppReviewCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        fb.d.b(g.a.n(), "Requesting in-app review...");
        Task taskA = this.reviewManager.a();
        Intrinsics.checkNotNullExpressionValue(taskA, "reviewManager.requestReviewFlow()");
        final Function1<ReviewInfo, Unit> function1 = new Function1<ReviewInfo, Unit>() { // from class: apptentive.com.android.feedback.rating.reviewmanager.GooglePlayReviewManager.startReviewFlow.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ReviewInfo) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(ReviewInfo reviewInfo) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    fb.d.b(g.a.n(), "ReviewInfo request complete (took " + jCurrentTimeMillis2 + " ms). Launching startReviewFlow...");
                    GooglePlayReviewManager googlePlayReviewManager = this;
                    Activity activity = googlePlayReviewManager.activity;
                    Intrinsics.checkNotNullExpressionValue(reviewInfo, "reviewInfo");
                    googlePlayReviewManager.startReview(activity, reviewInfo, callback);
                } catch (Exception e) {
                    this.notifyFailure(callback, e, "Failure occurred in startReview call (took " + jCurrentTimeMillis2 + " ms)");
                }
            }
        };
        taskA.addOnSuccessListener(new OnSuccessListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.c
            public final void onSuccess(Object obj) {
                GooglePlayReviewManager.startReviewFlow$lambda$0(function1, obj);
            }
        });
        taskA.addOnFailureListener(new OnFailureListener() { // from class: apptentive.com.android.feedback.rating.reviewmanager.d
            public final void onFailure(Exception exc) {
                GooglePlayReviewManager.startReviewFlow$lambda$1(jCurrentTimeMillis, this, callback, exc);
            }
        });
    }
}
