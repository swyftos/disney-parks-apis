package apptentive.com.android.feedback.rating.reviewmanager;

import android.app.Activity;
import android.content.Context;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.google.android.gms.common.GoogleApiAvailability;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultInAppReviewManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/rating/reviewmanager/DefaultInAppReviewManagerFactory;", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManagerFactory;", "()V", "createReviewManager", "Lapptentive/com/android/feedback/rating/reviewmanager/InAppReviewManager;", "context", "Landroid/content/Context;", "getStatusMessage", "", "result", "", "apptentive-in-app-review_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultInAppReviewManagerFactory implements InAppReviewManagerFactory {
    @Override // apptentive.com.android.feedback.rating.reviewmanager.InAppReviewManagerFactory
    public InAppReviewManager createReviewManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0) {
                Log.e(LogTags.INSTANCE.getIN_APP_REVIEW(), "Unable to create InAppReviewManager: Google Play Services not available " + getStatusMessage(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context)));
                return new UnSupportedReviewManager();
            }
            if (context instanceof Activity) {
                Log.d(LogTags.INSTANCE.getIN_APP_REVIEW(), "Initialized Google Play in-App review manager");
                return new GooglePlayReviewManager((Activity) context);
            }
            Log.d(LogTags.INSTANCE.getIN_APP_REVIEW(), "Failed to launch in-app review flow: make sure you pass Activity object into your Apptentive.engage() calls.");
            return new UnSupportedReviewManager();
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getIN_APP_REVIEW(), "Unable to create Google Play in-App review manager", e);
            return new UnSupportedReviewManager();
        }
    }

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
}
