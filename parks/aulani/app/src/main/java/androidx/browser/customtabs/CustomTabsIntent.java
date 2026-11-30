package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.IntentCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class CustomTabsIntent {
    public static final int ACTIVITY_HEIGHT_ADJUSTABLE = 1;
    public static final int ACTIVITY_HEIGHT_DEFAULT = 0;
    public static final int ACTIVITY_HEIGHT_FIXED = 2;
    private static final int ACTIVITY_HEIGHT_MAX = 2;
    public static final int ACTIVITY_SIDE_SHEET_DECORATION_TYPE_DEFAULT = 0;
    public static final int ACTIVITY_SIDE_SHEET_DECORATION_TYPE_DIVIDER = 3;
    private static final int ACTIVITY_SIDE_SHEET_DECORATION_TYPE_MAX = 3;
    public static final int ACTIVITY_SIDE_SHEET_DECORATION_TYPE_NONE = 1;
    public static final int ACTIVITY_SIDE_SHEET_DECORATION_TYPE_SHADOW = 2;
    public static final int ACTIVITY_SIDE_SHEET_POSITION_DEFAULT = 0;
    public static final int ACTIVITY_SIDE_SHEET_POSITION_END = 2;
    private static final int ACTIVITY_SIDE_SHEET_POSITION_MAX = 2;
    public static final int ACTIVITY_SIDE_SHEET_POSITION_START = 1;
    public static final int ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_DEFAULT = 0;
    private static final int ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_MAX = 2;
    public static final int ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_NONE = 1;
    public static final int ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_TOP = 2;
    public static final int CLOSE_BUTTON_POSITION_DEFAULT = 0;
    public static final int CLOSE_BUTTON_POSITION_END = 2;
    private static final int CLOSE_BUTTON_POSITION_MAX = 2;
    public static final int CLOSE_BUTTON_POSITION_START = 1;
    public static final int COLOR_SCHEME_DARK = 2;
    public static final int COLOR_SCHEME_LIGHT = 1;
    private static final int COLOR_SCHEME_MAX = 2;
    public static final int COLOR_SCHEME_SYSTEM = 0;
    public static final int CONTENT_TARGET_TYPE_IMAGE = 1;
    public static final int CONTENT_TARGET_TYPE_LINK = 2;
    public static final String EXTRA_ACTION_BUTTON_BUNDLE = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
    public static final String EXTRA_ACTIVITY_HEIGHT_RESIZE_BEHAVIOR = "androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR";
    public static final String EXTRA_ACTIVITY_SIDE_SHEET_BREAKPOINT_DP = "androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_BREAKPOINT_DP";
    public static final String EXTRA_ACTIVITY_SIDE_SHEET_DECORATION_TYPE = "androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_DECORATION_TYPE";
    public static final String EXTRA_ACTIVITY_SIDE_SHEET_ENABLE_MAXIMIZATION = "androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_ENABLE_MAXIMIZATION";
    public static final String EXTRA_ACTIVITY_SIDE_SHEET_POSITION = "androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_POSITION";
    public static final String EXTRA_ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION = "androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION";
    public static final String EXTRA_CLICKED_CONTENT_TARGET_TYPE = "androidx.browser.customtabs.extra.CLICKED_CONTENT_TARGET_TYPE";
    public static final String EXTRA_CLOSE_BUTTON_ENABLED = "androidx.browser.customtabs.extra.CLOSE_BUTTON_ENABLED";
    public static final String EXTRA_CLOSE_BUTTON_ICON = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";
    public static final String EXTRA_CLOSE_BUTTON_POSITION = "androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION";
    public static final String EXTRA_COLOR_SCHEME = "androidx.browser.customtabs.extra.COLOR_SCHEME";
    public static final String EXTRA_COLOR_SCHEME_PARAMS = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
    public static final String EXTRA_CONTEXT_IMAGE_ALT_TEXT = "androidx.browser.customtabs.extra.CONTEXT_IMAGE_ALT_TEXT";
    public static final String EXTRA_CONTEXT_IMAGE_DATA_URI = "androidx.browser.customtabs.extra.CONTEXT_IMAGE_DATA_URI";
    public static final String EXTRA_CONTEXT_IMAGE_URL = "androidx.browser.customtabs.extra.CONTEXT_IMAGE_URL";
    public static final String EXTRA_CONTEXT_LINK_TEXT = "androidx.browser.customtabs.extra.CONTEXT_LINK_TEXT";
    public static final String EXTRA_CONTEXT_LINK_URL = "androidx.browser.customtabs.extra.CONTEXT_LINK_URL";
    public static final String EXTRA_CUSTOM_CONTENT_ACTIONS = "androidx.browser.customtabs.extra.CUSTOM_CONTENT_ACTIONS";

    @Deprecated
    public static final String EXTRA_DEFAULT_SHARE_MENU_ITEM = "android.support.customtabs.extra.SHARE_MENU_ITEM";
    public static final String EXTRA_DISABLE_BACKGROUND_INTERACTION = "androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION";
    public static final String EXTRA_DISABLE_BOOKMARKS_BUTTON = "org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON";
    public static final String EXTRA_DISABLE_DOWNLOAD_BUTTON = "org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON";
    public static final String EXTRA_ENABLE_EPHEMERAL_BROWSING = "androidx.browser.customtabs.extra.ENABLE_EPHEMERAL_BROWSING";
    public static final String EXTRA_ENABLE_INSTANT_APPS = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
    public static final String EXTRA_ENABLE_URLBAR_HIDING = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
    public static final String EXTRA_EXIT_ANIMATION_BUNDLE = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";
    public static final String EXTRA_INITIAL_ACTIVITY_HEIGHT_PX = "androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX";
    public static final String EXTRA_INITIAL_ACTIVITY_WIDTH_PX = "androidx.browser.customtabs.extra.INITIAL_ACTIVITY_WIDTH_PX";
    public static final String EXTRA_MENU_ITEMS = "android.support.customtabs.extra.MENU_ITEMS";
    public static final String EXTRA_NAVIGATION_BAR_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR";
    public static final String EXTRA_NAVIGATION_BAR_DIVIDER_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR";
    public static final String EXTRA_NETWORK = "androidx.browser.customtabs.extra.NETWORK";
    public static final String EXTRA_OPEN_IN_BROWSER_STATE = "androidx.browser.customtabs.extra.OPEN_IN_BROWSER_STATE";
    public static final String EXTRA_REMOTEVIEWS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
    public static final String EXTRA_REMOTEVIEWS_CLICKED_ID = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID";
    public static final String EXTRA_REMOTEVIEWS_PENDINGINTENT = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
    public static final String EXTRA_REMOTEVIEWS_VIEW_IDS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
    public static final String EXTRA_SECONDARY_TOOLBAR_COLOR = "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR";
    public static final String EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE = "androidx.browser.customtabs.extra.SECONDARY_TOOLBAR_SWIPE_UP_GESTURE";
    public static final String EXTRA_SEND_TO_EXTERNAL_DEFAULT_HANDLER = "android.support.customtabs.extra.SEND_TO_EXTERNAL_HANDLER";
    public static final String EXTRA_SESSION = "android.support.customtabs.extra.SESSION";
    public static final String EXTRA_SESSION_ID = "android.support.customtabs.extra.SESSION_ID";
    public static final String EXTRA_SHARE_STATE = "androidx.browser.customtabs.extra.SHARE_STATE";
    public static final String EXTRA_TINT_ACTION_BUTTON = "android.support.customtabs.extra.TINT_ACTION_BUTTON";
    public static final String EXTRA_TITLE_VISIBILITY_STATE = "android.support.customtabs.extra.TITLE_VISIBILITY";
    public static final String EXTRA_TOOLBAR_COLOR = "android.support.customtabs.extra.TOOLBAR_COLOR";
    public static final String EXTRA_TOOLBAR_CORNER_RADIUS_DP = "androidx.browser.customtabs.extra.TOOLBAR_CORNER_RADIUS_DP";
    public static final String EXTRA_TOOLBAR_ITEMS = "android.support.customtabs.extra.TOOLBAR_ITEMS";
    public static final String EXTRA_TRANSLATE_LANGUAGE_TAG = "androidx.browser.customtabs.extra.TRANSLATE_LANGUAGE_TAG";
    public static final String EXTRA_TRIGGERED_CUSTOM_CONTENT_ACTION_ID = "androidx.browser.customtabs.extra.TRIGGERED_CUSTOM_CONTENT_ACTION_ID";
    private static final String EXTRA_USER_OPT_OUT_FROM_CUSTOM_TABS = "android.support.customtabs.extra.user_opt_out";
    private static final String HTTP_ACCEPT_LANGUAGE = "Accept-Language";
    public static final String KEY_DESCRIPTION = "android.support.customtabs.customaction.DESCRIPTION";
    public static final String KEY_ICON = "android.support.customtabs.customaction.ICON";
    public static final String KEY_ID = "android.support.customtabs.customaction.ID";
    public static final String KEY_MENU_ITEM_TITLE = "android.support.customtabs.customaction.MENU_ITEM_TITLE";
    public static final String KEY_PENDING_INTENT = "android.support.customtabs.customaction.PENDING_INTENT";
    private static final int MAX_TOOLBAR_CORNER_RADIUS_DP = 16;
    private static final int MAX_TOOLBAR_ITEMS = 5;
    public static final int NO_TITLE = 0;
    public static final int OPEN_IN_BROWSER_STATE_DEFAULT = 0;
    private static final int OPEN_IN_BROWSER_STATE_MAX = 2;
    public static final int OPEN_IN_BROWSER_STATE_OFF = 2;
    public static final int OPEN_IN_BROWSER_STATE_ON = 1;
    public static final int SHARE_STATE_DEFAULT = 0;
    private static final int SHARE_STATE_MAX = 2;
    public static final int SHARE_STATE_OFF = 2;
    public static final int SHARE_STATE_ON = 1;
    public static final int SHOW_PAGE_TITLE = 1;
    public static final int TOOLBAR_ACTION_BUTTON_ID = 0;
    public final Intent intent;
    public final Bundle startAnimationBundle;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityHeightResizeBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivitySideSheetDecorationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivitySideSheetPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivitySideSheetRoundedCornersPosition {
    }

    private static class Api21Impl {
        private Api21Impl() {
        }

        static void setLanguageTag(Intent r1, Locale r2) {
            r1.putExtra(CustomTabsIntent.EXTRA_TRANSLATE_LANGUAGE_TAG, r2.toLanguageTag());
        }

        static Locale getLocaleForLanguageTag(Intent r1) {
            String r2 = r1.getStringExtra(CustomTabsIntent.EXTRA_TRANSLATE_LANGUAGE_TAG);
            if (r2 != null) goto L5;
            return null;
        L5:
            return Locale.forLanguageTag(r2);
        }
    }

    private static class Api23Impl {
        private Api23Impl() {
        }

        static ActivityOptions makeBasicActivityOptions() {
            return ActivityOptions.makeBasic();
        }
    }

    private static class Api24Impl {
        private Api24Impl() {
        }

        static String getDefaultLocale() {
            LocaleList r0 = LocaleList.getAdjustedDefault();
            if (r0.size() > 0) goto L5;
            return null;
        L5:
            return r0.get(0).toLanguageTag();
        }
    }

    private static class Api34Impl {
        private Api34Impl() {
        }

        static void setShareIdentityEnabled(ActivityOptions r0, boolean r1) {
            r0.setShareIdentityEnabled(r1);
        }
    }

    private static class Api36Impl {
        private Api36Impl() {
        }

        static void setAllowPassThroughOnTouchOutside(ActivityOptions r0, boolean r1) {
            r0.setAllowPassThroughOnTouchOutside(r1);
        }
    }

    public static final class Builder {
        private ArrayList<Bundle> mActionButtons;
        private ActivityOptions mActivityOptions;
        private SparseArray<Bundle> mColorSchemeParamBundles;
        private ArrayList<Bundle> mCustomContentActionBundles;
        private final CustomTabColorSchemeParams.Builder mDefaultColorSchemeBuilder;
        private Bundle mDefaultColorSchemeBundle;
        private boolean mInstantAppsEnabled;
        private final Intent mIntent;
        private ArrayList<Bundle> mMenuItems;
        private boolean mShareIdentity;
        private int mShareState;

        public Builder() {
            this.mIntent = new Intent("android.intent.action.VIEW");
            this.mDefaultColorSchemeBuilder = new CustomTabColorSchemeParams.Builder();
            this.mShareState = 0;
            this.mInstantAppsEnabled = true;
        }

        public Builder(CustomTabsSession r3) {
            this.mIntent = new Intent("android.intent.action.VIEW");
            this.mDefaultColorSchemeBuilder = new CustomTabColorSchemeParams.Builder();
            this.mShareState = 0;
            this.mInstantAppsEnabled = true;
            if (r3 == null) goto L6;
            setSession(r3);
            return;
        }

        public Builder setSession(CustomTabsSession r3) {
            this.mIntent.setPackage(r3.getComponentName().getPackageName());
            setSessionParameters(r3.getBinder(), r3.getId());
            return this;
        }

        public Builder setPendingSession(CustomTabsSession.PendingSession r2) {
            setSessionParameters(null, r2.getId());
            return this;
        }

        private void setSessionParameters(IBinder r3, PendingIntent r4) {
            Bundle r0 = new Bundle();
            r0.putBinder(CustomTabsIntent.EXTRA_SESSION, r3);
            if (r4 == null) goto L5;
            r0.putParcelable(CustomTabsIntent.EXTRA_SESSION_ID, r4);
        L5:
            this.mIntent.putExtras(r0);
        }

        @Deprecated
        public Builder setToolbarColor(int r2) {
            this.mDefaultColorSchemeBuilder.setToolbarColor(r2);
            return this;
        }

        @Deprecated
        public Builder enableUrlBarHiding() {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ENABLE_URLBAR_HIDING, true);
            return this;
        }

        public Builder setUrlBarHidingEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ENABLE_URLBAR_HIDING, r3);
            return this;
        }

        public Builder setCloseButtonIcon(Bitmap r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_CLOSE_BUTTON_ICON, r3);
            return this;
        }

        public Builder setShowTitle(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_TITLE_VISIBILITY_STATE, r3 ? 1 : 0);
            return this;
        }

        public Builder addMenuItem(String r3, PendingIntent r4) {
            if (this.mMenuItems != null) goto L5;
            this.mMenuItems = new ArrayList();
        L5:
            Bundle r0 = new Bundle();
            r0.putString(CustomTabsIntent.KEY_MENU_ITEM_TITLE, r3);
            r0.putParcelable(CustomTabsIntent.KEY_PENDING_INTENT, r4);
            this.mMenuItems.add(r0);
            return this;
        }

        @Deprecated
        public Builder addDefaultShareMenuItem() {
            setShareState(1);
            return this;
        }

        @Deprecated
        public Builder setDefaultShareMenuItemEnabled(boolean r1) {
            if (r1 == false) goto L5;
            setShareState(1);
            return this;
        L5:
            setShareState(2);
            return this;
        }

        public Builder setShareState(int r4) {
            if (r4 < 0) goto L15;
            if (r4 > 2) goto L15;
            this.mShareState = r4;
            if (r4 != 1) goto L9;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_DEFAULT_SHARE_MENU_ITEM, true);
            return this;
        L9:
            if (r4 != 2) goto L12;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_DEFAULT_SHARE_MENU_ITEM, false);
            return this;
        L12:
            this.mIntent.removeExtra(CustomTabsIntent.EXTRA_DEFAULT_SHARE_MENU_ITEM);
            return this;
        L15:
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }

        public Builder setActionButton(Bitmap r4, String r5, PendingIntent r6, boolean r7) {
            Bundle r0 = new Bundle();
            r0.putInt(CustomTabsIntent.KEY_ID, 0);
            r0.putParcelable(CustomTabsIntent.KEY_ICON, r4);
            r0.putString(CustomTabsIntent.KEY_DESCRIPTION, r5);
            r0.putParcelable(CustomTabsIntent.KEY_PENDING_INTENT, r6);
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTION_BUTTON_BUNDLE, r0);
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_TINT_ACTION_BUTTON, r7);
            return this;
        }

        public Builder setActionButton(Bitmap r2, String r3, PendingIntent r4) {
            return setActionButton(r2, r3, r4, false);
        }

        @Deprecated
        public Builder addToolbarItem(int r3, Bitmap r4, String r5, PendingIntent r6) throws IllegalStateException {
            if (this.mActionButtons != null) goto L6;
            this.mActionButtons = new ArrayList();
        L6:
            if (this.mActionButtons.size() >= 5) goto L10;
            Bundle r0 = new Bundle();
            r0.putInt(CustomTabsIntent.KEY_ID, r3);
            r0.putParcelable(CustomTabsIntent.KEY_ICON, r4);
            r0.putString(CustomTabsIntent.KEY_DESCRIPTION, r5);
            r0.putParcelable(CustomTabsIntent.KEY_PENDING_INTENT, r6);
            this.mActionButtons.add(r0);
            return this;
        L10:
            throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
        }

        @Deprecated
        public Builder setSecondaryToolbarColor(int r2) {
            this.mDefaultColorSchemeBuilder.setSecondaryToolbarColor(r2);
            return this;
        }

        @Deprecated
        public Builder setNavigationBarColor(int r2) {
            this.mDefaultColorSchemeBuilder.setNavigationBarColor(r2);
            return this;
        }

        @Deprecated
        public Builder setNavigationBarDividerColor(int r2) {
            this.mDefaultColorSchemeBuilder.setNavigationBarDividerColor(r2);
            return this;
        }

        public Builder setSecondaryToolbarViews(RemoteViews r3, int[] r4, PendingIntent r5) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_REMOTEVIEWS, r3);
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_REMOTEVIEWS_VIEW_IDS, r4);
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_REMOTEVIEWS_PENDINGINTENT, r5);
            return this;
        }

        public Builder setSecondaryToolbarSwipeUpGesture(PendingIntent r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE, r3);
            return this;
        }

        public Builder setInstantAppsEnabled(boolean r1) {
            this.mInstantAppsEnabled = r1;
            return this;
        }

        public Builder setStartAnimations(Context r1, int r2, int r3) {
            this.mActivityOptions = ActivityOptions.makeCustomAnimation(r1, r2, r3);
            return this;
        }

        public Builder setExitAnimations(Context r1, int r2, int r3) {
            Bundle r4 = ActivityOptionsCompat.makeCustomAnimation(r1, r2, r3).toBundle();
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_EXIT_ANIMATION_BUNDLE, r4);
            return this;
        }

        public Builder setColorScheme(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 2) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_COLOR_SCHEME, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the colorScheme argument");
        }

        public Builder setColorSchemeParams(int r2, CustomTabColorSchemeParams r3) {
            if (r2 < 0) goto L12;
            if (r2 > 2) goto L12;
            if (r2 == 0) goto L12;
            if (this.mColorSchemeParamBundles != null) goto L9;
            this.mColorSchemeParamBundles = new SparseArray();
        L9:
            this.mColorSchemeParamBundles.put(r2, r3.toBundle());
            return this;
        L12:
            throw new IllegalArgumentException("Invalid colorScheme: " + r2);
        }

        public Builder setDefaultColorSchemeParams(CustomTabColorSchemeParams r1) {
            this.mDefaultColorSchemeBundle = r1.toBundle();
            return this;
        }

        public Builder setInitialActivityHeightPx(int r3, int r4) {
            if (r3 <= 0) goto L11;
            if (r4 < 0) goto L9;
            if (r4 > 2) goto L9;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_INITIAL_ACTIVITY_HEIGHT_PX, r3);
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTIVITY_HEIGHT_RESIZE_BEHAVIOR, r4);
            return this;
        L9:
            throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
        L11:
            throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
        }

        public Builder setInitialActivityHeightPx(int r2) {
            return setInitialActivityHeightPx(r2, 0);
        }

        public Builder setInitialActivityWidthPx(int r3) {
            if (r3 <= 0) goto L6;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_INITIAL_ACTIVITY_WIDTH_PX, r3);
            return this;
        L6:
            throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
        }

        public Builder setActivitySideSheetBreakpointDp(int r3) {
            if (r3 <= 0) goto L6;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTIVITY_SIDE_SHEET_BREAKPOINT_DP, r3);
            return this;
        L6:
            throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
        }

        public Builder setActivitySideSheetMaximizationEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTIVITY_SIDE_SHEET_ENABLE_MAXIMIZATION, r3);
            return this;
        }

        public Builder setActivitySideSheetPosition(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 2) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTIVITY_SIDE_SHEET_POSITION, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the sideSheetPosition argument");
        }

        public Builder setActivitySideSheetDecorationType(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 3) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTIVITY_SIDE_SHEET_DECORATION_TYPE, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the decorationType argument");
        }

        public Builder setActivitySideSheetRoundedCornersPosition(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 2) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the roundedCornersPosition./ argument");
        }

        public Builder setToolbarCornerRadiusDp(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 16) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_TOOLBAR_CORNER_RADIUS_DP, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the cornerRadiusDp argument");
        }

        public Builder setCloseButtonPosition(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 2) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_CLOSE_BUTTON_POSITION, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the position argument");
        }

        public Builder setOpenInBrowserButtonState(int r3) {
            if (r3 < 0) goto L8;
            if (r3 > 2) goto L8;
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_OPEN_IN_BROWSER_STATE, r3);
            return this;
        L8:
            throw new IllegalArgumentException("Invalid value for the openInBrowserState argument.");
        }

        public Builder setBookmarksButtonEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_DISABLE_BOOKMARKS_BUTTON, !r3);
            return this;
        }

        public Builder setDownloadButtonEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_DISABLE_DOWNLOAD_BUTTON, !r3);
            return this;
        }

        public Builder setSendToExternalDefaultHandlerEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_SEND_TO_EXTERNAL_DEFAULT_HANDLER, r3);
            return this;
        }

        public Builder setTranslateLocale(Locale r1) {
            setLanguageTag(r1);
            return this;
        }

        public Builder setBackgroundInteractionEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_DISABLE_BACKGROUND_INTERACTION, !r3);
            return this;
        }

        public Builder setShareIdentityEnabled(boolean r1) {
            this.mShareIdentity = r1;
            return this;
        }

        public Builder setNetwork(Network r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_NETWORK, r3);
            return this;
        }

        public Builder setEphemeralBrowsingEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ENABLE_EPHEMERAL_BROWSING, r3);
            return this;
        }

        public Builder setCloseButtonEnabled(boolean r3) {
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_CLOSE_BUTTON_ENABLED, r3);
            return this;
        }

        public Builder addCustomContentAction(CustomContentAction r4) {
            if (this.mCustomContentActionBundles != null) goto L5;
            this.mCustomContentActionBundles = new ArrayList();
        L5:
            Iterator<Bundle> r0 = this.mCustomContentActionBundles.iterator();
        L7:
            if (r0.hasNext() == false) goto L13;
            if (r0.next().getInt("androidx.browser.customtabs.customcontentaction.ID") != r4.getId()) goto L7;
            throw new IllegalArgumentException("CustomContentAction with ID " + r4.getId() + " already exists.");
        L13:
            this.mCustomContentActionBundles.add(r4.toBundle());
            return this;
        }

        public CustomTabsIntent build() {
            Bundle r1 = null;
            if (this.mIntent.hasExtra(CustomTabsIntent.EXTRA_SESSION) == true) goto L5;
            setSessionParameters(null, null);
        L5:
            ArrayList<Bundle> r0 = this.mMenuItems;
            if (r0 == null) goto L8;
            this.mIntent.putParcelableArrayListExtra(CustomTabsIntent.EXTRA_MENU_ITEMS, r0);
        L8:
            ArrayList<Bundle> r2 = this.mActionButtons;
            if (r2 == null) goto L11;
            this.mIntent.putParcelableArrayListExtra(CustomTabsIntent.EXTRA_TOOLBAR_ITEMS, r2);
        L11:
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_ENABLE_INSTANT_APPS, this.mInstantAppsEnabled);
            this.mIntent.putExtras(this.mDefaultColorSchemeBuilder.build().toBundle());
            Bundle r3 = this.mDefaultColorSchemeBundle;
            if (r3 == null) goto L15;
            this.mIntent.putExtras(r3);
        L15:
            if (this.mColorSchemeParamBundles == null) goto L17;
            Bundle r4 = new Bundle();
            r4.putSparseParcelableArray(CustomTabsIntent.EXTRA_COLOR_SCHEME_PARAMS, this.mColorSchemeParamBundles);
            this.mIntent.putExtras(r4);
        L17:
            this.mIntent.putExtra(CustomTabsIntent.EXTRA_SHARE_STATE, this.mShareState);
            ArrayList<Bundle> r5 = this.mCustomContentActionBundles;
            if (r5 != null) goto L20;
        L22:
            setCurrentLocaleAsDefaultAcceptLanguage();
            if (Build.VERSION.SDK_INT < 34) goto L26;
            setShareIdentityEnabled();
        L26:
            if (Build.VERSION.SDK_INT < 36) goto L28;
            setAllowPassThroughOnTouchOutside();
        L28:
            ActivityOptions r6 = this.mActivityOptions;
            if (r6 == null) goto L32;
            r1 = r6.toBundle();
        L32:
            return new CustomTabsIntent(this.mIntent, r1);
        L20:
            if (r5.isEmpty() == true) goto L22;
            this.mIntent.putParcelableArrayListExtra(CustomTabsIntent.EXTRA_CUSTOM_CONTENT_ACTIONS, this.mCustomContentActionBundles);
            goto L22
        }

        private void setCurrentLocaleAsDefaultAcceptLanguage() {
            String r0 = Api24Impl.getDefaultLocale();
            if (TextUtils.isEmpty(r0) == false) goto L5;
            return;
        L5:
            if (this.mIntent.hasExtra("com.android.browser.headers") == false) goto L7;
            Bundle r1 = this.mIntent.getBundleExtra("com.android.browser.headers");
        L9:
            if (r1.containsKey(CustomTabsIntent.HTTP_ACCEPT_LANGUAGE) == true) goto L13;
            r1.putString(CustomTabsIntent.HTTP_ACCEPT_LANGUAGE, r0);
            this.mIntent.putExtra("com.android.browser.headers", r1);
            return;
        L13:
            return;
        L7:
            r1 = new Bundle();
            goto L9
        }

        private void setLanguageTag(Locale r1) {
            Api21Impl.setLanguageTag(this.mIntent, r1);
        }

        private void setShareIdentityEnabled() {
            if (this.mActivityOptions != null) goto L5;
            this.mActivityOptions = Api23Impl.makeBasicActivityOptions();
        L5:
            Api34Impl.setShareIdentityEnabled(this.mActivityOptions, this.mShareIdentity);
        }

        private void setAllowPassThroughOnTouchOutside() {
            if (this.mActivityOptions != null) goto L5;
            this.mActivityOptions = Api23Impl.makeBasicActivityOptions();
        L5:
            boolean r0 = CustomTabsIntent.isBackgroundInteractionEnabled(this.mIntent);
            Api36Impl.setAllowPassThroughOnTouchOutside(this.mActivityOptions, r0);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface CloseButtonPosition {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ContentTargetType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OpenInBrowserState {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareState {
    }

    public static int getMaxToolbarItems() {
        return 5;
    }

    public void launchUrl(Context r2, Uri r3) {
        this.intent.setData(r3);
        ContextCompat.startActivity(r2, this.intent, this.startAnimationBundle);
    }

    CustomTabsIntent(Intent r1, Bundle r2) {
        this.intent = r1;
        this.startAnimationBundle = r2;
    }

    public boolean isEphemeralBrowsingEnabled() {
        return this.intent.getBooleanExtra(EXTRA_ENABLE_EPHEMERAL_BROWSING, false);
    }

    public static Intent setAlwaysUseBrowserUI(Intent r2) {
        if (r2 != null) goto L4;
        r2 = new Intent("android.intent.action.VIEW");
    L4:
        r2.addFlags(268435456);
        r2.putExtra(EXTRA_USER_OPT_OUT_FROM_CUSTOM_TABS, true);
        return r2;
    }

    public static boolean shouldAlwaysUseBrowserUI(Intent r2) {
        if (r2.getBooleanExtra(EXTRA_USER_OPT_OUT_FROM_CUSTOM_TABS, false) == true) goto L5;
    L8:
        return false;
    L5:
        if ((r2.getFlags() & 268435456) == 0) goto L8;
        return true;
    }

    public static CustomTabColorSchemeParams getColorSchemeParams(Intent r2, int r3) {
        if (r3 < 0) goto L18;
        if (r3 > 2) goto L18;
        if (r3 == 0) goto L18;
        Bundle r4 = r2.getExtras();
        if (r4 == null) goto L9;
        CustomTabColorSchemeParams r0 = CustomTabColorSchemeParams.fromBundle(r4);
        SparseArray r5 = r4.getSparseParcelableArray(EXTRA_COLOR_SCHEME_PARAMS);
        if (r5 == null) goto L16;
        Bundle r6 = (Bundle) r5.get(r3);
        if (r6 == null) goto L16;
        return CustomTabColorSchemeParams.fromBundle(r6).withDefaults(r0);
    L16:
        return r0;
    L9:
        return CustomTabColorSchemeParams.fromBundle(null);
    L18:
        throw new IllegalArgumentException("Invalid colorScheme: " + r3);
    }

    public static int getActivityResizeBehavior(Intent r2) {
        return r2.getIntExtra(EXTRA_ACTIVITY_HEIGHT_RESIZE_BEHAVIOR, 0);
    }

    public static int getInitialActivityHeightPx(Intent r2) {
        return r2.getIntExtra(EXTRA_INITIAL_ACTIVITY_HEIGHT_PX, 0);
    }

    public static int getInitialActivityWidthPx(Intent r2) {
        return r2.getIntExtra(EXTRA_INITIAL_ACTIVITY_WIDTH_PX, 0);
    }

    public static int getActivitySideSheetBreakpointDp(Intent r2) {
        return r2.getIntExtra(EXTRA_ACTIVITY_SIDE_SHEET_BREAKPOINT_DP, 0);
    }

    public static boolean isActivitySideSheetMaximizationEnabled(Intent r2) {
        return r2.getBooleanExtra(EXTRA_ACTIVITY_SIDE_SHEET_ENABLE_MAXIMIZATION, false);
    }

    public static int getActivitySideSheetPosition(Intent r2) {
        return r2.getIntExtra(EXTRA_ACTIVITY_SIDE_SHEET_POSITION, 0);
    }

    public static int getActivitySideSheetDecorationType(Intent r2) {
        return r2.getIntExtra(EXTRA_ACTIVITY_SIDE_SHEET_DECORATION_TYPE, 0);
    }

    public static int getActivitySideSheetRoundedCornersPosition(Intent r2) {
        return r2.getIntExtra(EXTRA_ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION, 0);
    }

    public static int getToolbarCornerRadiusDp(Intent r2) {
        return r2.getIntExtra(EXTRA_TOOLBAR_CORNER_RADIUS_DP, 16);
    }

    public static int getCloseButtonPosition(Intent r2) {
        return r2.getIntExtra(EXTRA_CLOSE_BUTTON_POSITION, 0);
    }

    public static int getOpenInBrowserButtonState(Intent r2) {
        return r2.getIntExtra(EXTRA_OPEN_IN_BROWSER_STATE, 0);
    }

    public static boolean isBookmarksButtonEnabled(Intent r2) {
        return !r2.getBooleanExtra(EXTRA_DISABLE_BOOKMARKS_BUTTON, false);
    }

    public static boolean isDownloadButtonEnabled(Intent r2) {
        return !r2.getBooleanExtra(EXTRA_DISABLE_DOWNLOAD_BUTTON, false);
    }

    public static boolean isSendToExternalDefaultHandlerEnabled(Intent r2) {
        return r2.getBooleanExtra(EXTRA_SEND_TO_EXTERNAL_DEFAULT_HANDLER, false);
    }

    public static Locale getTranslateLocale(Intent r0) {
        return getLocaleForLanguageTag(r0);
    }

    private static Locale getLocaleForLanguageTag(Intent r0) {
        return Api21Impl.getLocaleForLanguageTag(r0);
    }

    public static Network getNetwork(Intent r2) {
        return (Network) IntentCompat.getParcelableExtra(r2, EXTRA_NETWORK, Network.class);
    }

    public static boolean isBackgroundInteractionEnabled(Intent r2) {
        return !r2.getBooleanExtra(EXTRA_DISABLE_BACKGROUND_INTERACTION, false);
    }

    public static PendingIntent getSecondaryToolbarSwipeUpGesture(Intent r1) {
        return (PendingIntent) r1.getParcelableExtra(EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE);
    }

    public static boolean isCloseButtonEnabled(Intent r2) {
        return r2.getBooleanExtra(EXTRA_CLOSE_BUTTON_ENABLED, true);
    }

    public static List<CustomContentAction> getCustomContentActions(Intent r2) {
        ArrayList r3 = IntentCompat.getParcelableArrayListExtra(r2, EXTRA_CUSTOM_CONTENT_ACTIONS, Bundle.class);
        if (r3 == null) goto L5;
        ArrayList r0 = new ArrayList(r3.size());
        Iterator r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L13;
        CustomContentAction r1 = CustomContentAction.fromBundle((Bundle) r4.next());
        if (r1 == null) goto L8;
        r0.add(r1);
        goto L8
    L13:
        return Collections.unmodifiableList(r0);
    L5:
        return Collections.emptyList();
    }
}
