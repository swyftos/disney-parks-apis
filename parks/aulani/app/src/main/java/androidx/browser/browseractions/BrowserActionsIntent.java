package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
public class BrowserActionsIntent {
    public static final String ACTION_BROWSER_ACTIONS_OPEN = "androidx.browser.browseractions.browser_action_open";
    public static final String EXTRA_APP_ID = "androidx.browser.browseractions.APP_ID";
    public static final String EXTRA_MENU_ITEMS = "androidx.browser.browseractions.extra.MENU_ITEMS";
    public static final String EXTRA_SELECTED_ACTION_PENDING_INTENT = "androidx.browser.browseractions.extra.SELECTED_ACTION_PENDING_INTENT";
    public static final String EXTRA_TYPE = "androidx.browser.browseractions.extra.TYPE";
    public static final int ITEM_COPY = 3;
    public static final int ITEM_DOWNLOAD = 2;
    public static final int ITEM_INVALID_ITEM = -1;
    public static final int ITEM_OPEN_IN_INCOGNITO = 1;
    public static final int ITEM_OPEN_IN_NEW_TAB = 0;
    public static final int ITEM_SHARE = 4;
    public static final String KEY_ACTION = "androidx.browser.browseractions.ACTION";
    public static final String KEY_ICON_ID = "androidx.browser.browseractions.ICON_ID";
    private static final String KEY_ICON_URI = "androidx.browser.browseractions.ICON_URI";
    public static final String KEY_TITLE = "androidx.browser.browseractions.TITLE";
    public static final int MAX_CUSTOM_ITEMS = 5;
    private static final String TAG = "BrowserActions";
    private static final String TEST_URL = "https://www.example.com";
    public static final int URL_TYPE_AUDIO = 3;
    public static final int URL_TYPE_FILE = 4;
    public static final int URL_TYPE_IMAGE = 1;
    public static final int URL_TYPE_NONE = 0;
    public static final int URL_TYPE_PLUGIN = 5;
    public static final int URL_TYPE_VIDEO = 2;
    private static BrowserActionsFallDialogListener sDialogListenter;
    private final Intent mIntent;

    interface BrowserActionsFallDialogListener {
        void onDialogShown();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface BrowserActionsItemId {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface BrowserActionsUrlType {
    }

    public static final class Builder {
        private Context mContext;
        private List<Uri> mImageUris;
        private final Intent mIntent;
        private ArrayList<Bundle> mMenuItems;
        private PendingIntent mOnItemSelectedPendingIntent;
        private int mType;
        private Uri mUri;

        public Builder(Context r3, Uri r4) {
            this.mIntent = new Intent(BrowserActionsIntent.ACTION_BROWSER_ACTIONS_OPEN);
            this.mType = 0;
            this.mMenuItems = new ArrayList();
            this.mOnItemSelectedPendingIntent = null;
            this.mImageUris = new ArrayList();
            this.mContext = r3;
            this.mUri = r4;
        }

        public Builder setUrlType(int r1) {
            this.mType = r1;
            return this;
        }

        public Builder setCustomItems(ArrayList<BrowserActionItem> r4) {
            if (r4.size() > 5) goto L19;
            int r0 = 0;
        L6:
            if (r0 >= r4.size()) goto L17;
            if (TextUtils.isEmpty(r4.get(r0).getTitle()) == true) goto L16;
            if (r4.get(r0).getAction() == null) goto L16;
            this.mMenuItems.add(getBundleFromItem(r4.get(r0)));
            if (r4.get(r0).getIconUri() == null) goto L14;
            this.mImageUris.add(r4.get(r0).getIconUri());
        L14:
            r0 = r0 + 1;
        L16:
            throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
        L17:
            return this;
        L19:
            throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
        }

        public Builder setCustomItems(BrowserActionItem... r2) {
            return setCustomItems(new ArrayList(Arrays.asList(r2)));
        }

        public Builder setOnItemSelectedAction(PendingIntent r1) {
            this.mOnItemSelectedPendingIntent = r1;
            return this;
        }

        private Bundle getBundleFromItem(BrowserActionItem r3) {
            Bundle r2 = new Bundle();
            r2.putString(BrowserActionsIntent.KEY_TITLE, r3.getTitle());
            r2.putParcelable(BrowserActionsIntent.KEY_ACTION, r3.getAction());
            if (r3.getIconId() == 0) goto L6;
            r2.putInt(BrowserActionsIntent.KEY_ICON_ID, r3.getIconId());
        L6:
            if (r3.getIconUri() == null) goto L8;
            r2.putParcelable(BrowserActionsIntent.KEY_ICON_URI, r3.getIconUri());
        L8:
            return r2;
        }

        public BrowserActionsIntent build() {
            this.mIntent.setData(this.mUri);
            this.mIntent.putExtra(BrowserActionsIntent.EXTRA_TYPE, this.mType);
            this.mIntent.putParcelableArrayListExtra(BrowserActionsIntent.EXTRA_MENU_ITEMS, this.mMenuItems);
            PendingIntent r0 = PendingIntent.getActivity(this.mContext, 0, new Intent(), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            this.mIntent.putExtra(BrowserActionsIntent.EXTRA_APP_ID, r0);
            PendingIntent r1 = this.mOnItemSelectedPendingIntent;
            if (r1 == null) goto L5;
            this.mIntent.putExtra(BrowserActionsIntent.EXTRA_SELECTED_ACTION_PENDING_INTENT, r1);
        L5:
            BrowserServiceFileProvider.grantReadPermission(this.mIntent, this.mImageUris, this.mContext);
            return new BrowserActionsIntent(this.mIntent);
        }
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    BrowserActionsIntent(Intent r1) {
        this.mIntent = r1;
    }

    public static void openBrowserAction(Context r1, Uri r2) {
        launchIntent(r1, new Builder(r1, r2).build().getIntent());
    }

    public static void openBrowserAction(Context r1, Uri r2, int r3, ArrayList<BrowserActionItem> r4, PendingIntent r5) {
        launchIntent(r1, new Builder(r1, r2).setUrlType(r3).setCustomItems(r4).setOnItemSelectedAction(r5).build().getIntent());
    }

    public static void launchIntent(Context r1, Intent r2) {
        launchIntent(r1, r2, getBrowserActionsIntentHandlers(r1));
    }

    static void launchIntent(Context r4, Intent r5, List<ResolveInfo> r6) {
        if (r6 != null) goto L4;
    L20:
        openFallbackBrowserActionsMenu(r4, r5);
        return;
    L4:
        if (r6.size() == 0) goto L20;
        int r1 = 0;
        if (r6.size() != 1) goto L9;
        r5.setPackage(r6.get(0).activityInfo.packageName);
    L18:
        ContextCompat.startActivity(r4, r5, null);
        return;
    L9:
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(TEST_URL));
        ResolveInfo r2 = r4.getPackageManager().resolveActivity(r0, 65536);
        if (r2 == null) goto L18;
        String r3 = r2.activityInfo.packageName;
    L13:
        if (r1 >= r6.size()) goto L18;
        if (r3.equals(r6.get(r1).activityInfo.packageName) == true) goto L16;
        r1 = r1 + 1;
        goto L13
    L16:
        r5.setPackage(r3);
        goto L18
    }

    public static List<ResolveInfo> getBrowserActionsIntentHandlers(Context r3) {
        Intent r0 = new Intent(ACTION_BROWSER_ACTIONS_OPEN, Uri.parse(TEST_URL));
        return r3.getPackageManager().queryIntentActivities(r0, 131072);
    }

    private static void openFallbackBrowserActionsMenu(Context r2, Intent r3) {
        Uri r0 = r3.getData();
        ArrayList r4 = r3.getParcelableArrayListExtra(EXTRA_MENU_ITEMS);
        if (r4 == null) goto L5;
        List<BrowserActionItem> r5 = parseBrowserActionItems(r4);
    L6:
        openFallbackBrowserActionsMenu(r2, r0, r5);
        return;
    L5:
        r5 = null;
        goto L6
    }

    static void setDialogShownListenter(BrowserActionsFallDialogListener r0) {
        sDialogListenter = r0;
    }

    private static void openFallbackBrowserActionsMenu(Context r1, Uri r2, List<BrowserActionItem> r3) {
        new BrowserActionsFallbackMenuUi(r1, r2, r3).displayMenu();
        BrowserActionsFallDialogListener r4 = sDialogListenter;
        if (r4 == null) goto L6;
        r4.onDialogShown();
        return;
    }

    public static List<BrowserActionItem> parseBrowserActionItems(ArrayList<Bundle> r7) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r7.size()) goto L14;
        Bundle r2 = r7.get(r1);
        String r3 = r2.getString(KEY_TITLE);
        PendingIntent r4 = (PendingIntent) r2.getParcelable(KEY_ACTION);
        int r5 = r2.getInt(KEY_ICON_ID);
        Uri r6 = (Uri) r2.getParcelable(KEY_ICON_URI);
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (r4 == null) goto L13;
        if (r5 == 0) goto L10;
        BrowserActionItem r8 = new BrowserActionItem(r3, r4, r5);
    L11:
        r0.add(r8);
        r1 = r1 + 1;
        goto L4
    L10:
        r8 = new BrowserActionItem(r3, r4, r6);
    L13:
        throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
    L14:
        return r0;
    }

    public static String getUntrustedCreatorPackageName(Intent r1) {
        PendingIntent r2 = (PendingIntent) r1.getParcelableExtra(EXTRA_APP_ID);
        if (r2 != null) goto L5;
        return null;
    L5:
        return r2.getTargetPackage();
    }

    @Deprecated
    public static String getCreatorPackageName(Intent r0) {
        return getUntrustedCreatorPackageName(r0);
    }
}
