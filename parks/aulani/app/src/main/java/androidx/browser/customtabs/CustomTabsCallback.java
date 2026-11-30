package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class CustomTabsCallback {
    public static final int ACTIVITY_LAYOUT_STATE_BOTTOM_SHEET = 1;
    public static final int ACTIVITY_LAYOUT_STATE_BOTTOM_SHEET_MAXIMIZED = 2;
    public static final int ACTIVITY_LAYOUT_STATE_FULL_SCREEN = 5;
    public static final int ACTIVITY_LAYOUT_STATE_SIDE_SHEET = 3;
    public static final int ACTIVITY_LAYOUT_STATE_SIDE_SHEET_MAXIMIZED = 4;
    public static final int ACTIVITY_LAYOUT_STATE_UNKNOWN = 0;
    public static final int NAVIGATION_ABORTED = 4;
    public static final int NAVIGATION_FAILED = 3;
    public static final int NAVIGATION_FINISHED = 2;
    public static final int NAVIGATION_STARTED = 1;
    public static final String ONLINE_EXTRAS_KEY = "online";
    public static final int TAB_HIDDEN = 6;
    public static final int TAB_SHOWN = 5;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityLayoutState {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface NavigationEvent {
    }

    public void extraCallback(String r1, Bundle r2) {
    }

    public Bundle extraCallbackWithResult(String r1, Bundle r2) {
        return null;
    }

    public void onActivityLayout(int r1, int r2, int r3, int r4, int r5, Bundle r6) {
    }

    public void onActivityResized(int r1, int r2, Bundle r3) {
    }

    public void onMessageChannelReady(Bundle r1) {
    }

    public void onMinimized(Bundle r1) {
    }

    public void onNavigationEvent(int r1, Bundle r2) {
    }

    public void onPostMessage(String r1, Bundle r2) {
    }

    public void onRelationshipValidationResult(int r1, Uri r2, boolean r3, Bundle r4) {
    }

    public void onUnminimized(Bundle r1) {
    }

    public void onWarmupCompleted(Bundle r1) {
    }

    public CustomTabsCallback() {
    }
}
