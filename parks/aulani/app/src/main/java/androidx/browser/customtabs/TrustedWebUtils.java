package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class TrustedWebUtils {
    public static final String ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA = "android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA";
    public static final String EXTRA_LAUNCH_AS_TRUSTED_WEB_ACTIVITY = "android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY";

    private TrustedWebUtils() {
    }

    public static void launchBrowserSiteSettings(Context r3, CustomTabsSession r4, Uri r5) {
        Intent r0 = new Intent(ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA);
        r0.setPackage(r4.getComponentName().getPackageName());
        r0.setData(r5);
        Bundle r6 = new Bundle();
        r6.putBinder(CustomTabsIntent.EXTRA_SESSION, r4.getBinder());
        r0.putExtras(r6);
        PendingIntent r7 = r4.getId();
        if (r7 == null) goto L5;
        r0.putExtra(CustomTabsIntent.EXTRA_SESSION_ID, r7);
    L5:
        r3.startActivity(r0);
    }

    public static boolean areSplashScreensSupported(Context r2, String r3, String r4) {
        Intent r5 = new Intent().setAction(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION).setPackage(r3);
        ResolveInfo r6 = r2.getPackageManager().resolveService(r5, 64);
        if (r6 != null) goto L5;
        return false;
    L5:
        if (r6.filter != null) goto L8;
        return false;
    L8:
        return r6.filter.hasCategory(r4);
    }

    public static boolean transferSplashImage(Context r0, File r1, String r2, String r3, CustomTabsSession r4) {
        Uri r5 = FileProvider.getUriForFile(r0, r2, r1);
        r0.grantUriPermission(r3, r5, 1);
        return r4.receiveFile(r5, 1, null);
    }

    @Deprecated
    public static void launchAsTrustedWebActivity(Context r3, CustomTabsIntent r4, Uri r5) {
        if (r4.intent.getExtras().getBinder(CustomTabsIntent.EXTRA_SESSION) == null) goto L7;
        r4.intent.putExtra(EXTRA_LAUNCH_AS_TRUSTED_WEB_ACTIVITY, true);
        r4.launchUrl(r3, r5);
        return;
    L7:
        throw new IllegalArgumentException("Given CustomTabsIntent should be associated with a valid CustomTabsSession");
    }
}
