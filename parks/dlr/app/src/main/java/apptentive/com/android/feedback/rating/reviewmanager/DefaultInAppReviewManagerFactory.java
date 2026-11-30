package apptentive.com.android.feedback.rating.reviewmanager;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import fb.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/rating/reviewmanager/DefaultInAppReviewManagerFactory;", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManagerFactory;", "()V", "createReviewManager", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManager;", "context", "Landroid/content/Context;", "getStatusMessage", "", "result", "", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultInAppReviewManagerFactory implements InAppReviewManagerFactory {
    private final String getStatusMessage(int result) {
        if (result == 1) {
            return "SERVICE_MISSING";
        }
        if (result == 2) {
            return "SERVICE_VERSION_UPDATE_REQUIRED";
        }
        if (result == 3) {
            return "SERVICE_DISABLED";
        }
        if (result == 9) {
            return "SERVICE_INVALID";
        }
        if (result == 18) {
            return "SERVICE_UPDATING";
        }
        return "unknown result: " + result;
    }

    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManagerFactory
    @NotNull
    public InAppReviewManager createReviewManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                if (context instanceof Activity) {
                    fb.d.b(g.a.n(), "Initialized Google Play in-App review manager");
                    return new GooglePlayReviewManager((Activity) context);
                }
                fb.d.b(g.a.n(), "Failed to launch in-app review flow: make sure you pass Activity object into your Apptentive.engage() calls.");
                return new UnSupportedReviewManager();
            }
            fb.d.d(g.a.n(), "Unable to create InAppReviewManager: Google Play Services not available " + getStatusMessage(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context)));
            return new UnSupportedReviewManager();
        } catch (Exception e) {
            fb.d.e(g.a.n(), "Unable to create Google Play in-App review manager", e);
            return new UnSupportedReviewManager();
        }
    }
}
