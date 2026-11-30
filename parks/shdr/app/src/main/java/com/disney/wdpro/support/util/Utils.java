package com.disney.wdpro.support.util;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.guestphotolib.utils.GuestPhotoAnalyticsConstants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ConfigurableId;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class Utils {
    private static final String APP_FORCE_UPDATE = "?internal_source_code=app-appdownload-202306-force_upgrade-button";
    private static final String APP_REGULAR_UPDATE = "?internal_source_code=app-appdownload-202306-regular_release-button";
    private static final String COUNTRY_CN = "CN";
    private static final String GOOGLE_PLAY_PACKAGE_NAME = "com.android.vending";
    private static final String LANGUAGE_ZH = "zh";
    private static final int MICKEY_ICON_AND_SCREEN_WIDTH_PROPORTION = 4;
    private static final double MICKEY_ICON_WIDTH_HEIGHT_PROPORTION = 0.84d;
    public static final int PRIVACY_CURRENT_VERSION = 33;
    public static final String PRIVACY_POLICY = "privacyPolicy";
    public static final String PRIVATE_POLICY_ACP_VERSION = "privacyPolicyAcpVersion";
    public static final String SHOW_TNC_POPUP_ON_SPLASH_PAGE = "showTncPopupOnSplashPage";

    public static /* synthetic */ void $r8$lambda$xAn1ltj54uJ7YzNg81nnLS4FHzc(Context context, DialogInterface dialogInterface, int i) {
        JumpPermissionManager.INSTANCE.goAppDetailSetting((Activity) context);
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public static void checkAndShowInAppMessage(List<String> list, String str, ACPUtils aCPUtils, boolean z, Context context) {
        if (CollectionsUtils.isNullOrEmpty(list) || TextUtils.isEmpty(str) || !list.contains(str)) {
            return;
        }
        boolean zIsShowInAppMessage = aCPUtils.isShowInAppMessage(z);
        String messageTitle = aCPUtils.getMessageTitle(z);
        String messageContent = aCPUtils.getMessageContent(z);
        String messageCTA = aCPUtils.getMessageCTA(z);
        if (!zIsShowInAppMessage || TextUtils.isEmpty(messageTitle) || TextUtils.isEmpty(messageContent) || TextUtils.isEmpty(messageCTA)) {
            return;
        }
        new DisneyRoundedCornerAlertDialog.Builder(context).setTitle(messageTitle).setMessage(messageContent).setPositiveButton(messageCTA).show();
    }

    public static boolean checkAndShowInAppMessage(List<String> list, String str, ACPUtils aCPUtils, boolean z, Context context, final ErrorBannerFragment.DismissListener dismissListener) {
        if (!CollectionsUtils.isNullOrEmpty(list) && !TextUtils.isEmpty(str) && list.contains(str)) {
            boolean zIsShowInAppMessage = aCPUtils.isShowInAppMessage(z);
            String messageTitle = aCPUtils.getMessageTitle(z);
            String messageContent = aCPUtils.getMessageContent(z);
            String messageCTA = aCPUtils.getMessageCTA(z);
            if (zIsShowInAppMessage && !TextUtils.isEmpty(messageTitle) && !TextUtils.isEmpty(messageContent) && !TextUtils.isEmpty(messageCTA)) {
                DisneyRoundedCornerAlertDialog.Builder positiveButton = new DisneyRoundedCornerAlertDialog.Builder(context).setTitle(messageTitle).setMessage(messageContent).setPositiveButton(messageCTA);
                if (dismissListener != null) {
                    positiveButton.setButtonClickListener(new DisneyRoundedCornerAlertDialog.ClickButtonListener() { // from class: com.disney.wdpro.support.util.Utils.1
                        @Override // com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.ClickButtonListener
                        public void onNegativeButtonClick() {
                        }

                        @Override // com.disney.wdpro.support.dialog.DisneyRoundedCornerAlertDialog.ClickButtonListener
                        public void onPositiveButtonClick() {
                            dismissListener.setIsErrorBannerLocked(false);
                        }
                    });
                }
                positiveButton.show();
                return true;
            }
        }
        return false;
    }

    public static boolean checkNetworkPermission(Context context) {
        return PermissionUtils.networkGranted(context, new StandardChecker());
    }

    public static void close(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static void forwardToAppUpgrade(Context context, String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            str2 = null;
        } else {
            str2 = str + APP_FORCE_UPDATE;
        }
        toUpgradeApp(context, str2);
    }

    public static void forwardToAppUpgradeByCheck(Context context, String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            str2 = null;
        } else {
            str2 = str + APP_REGULAR_UPDATE;
        }
        toUpgradeApp(context, str2);
    }

    public static List<String> getConfigurableIdValues(List<ConfigurableId> list) {
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ConfigurableId> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public static int getCurrentNavigationBarHeight(Activity activity) {
        if (isNavigationBarShown(activity)) {
            return getNavigationBarHeight(activity);
        }
        return 0;
    }

    public static String getDeviceInfo() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("HUAWEI")) {
            return "navigationbar_is_min";
        }
        if (str.equalsIgnoreCase(PaymentConstants.BRAND_XIAOMI)) {
            return "force_fsg_nav_bar";
        }
        return (str.equalsIgnoreCase("VIVO") || str.equalsIgnoreCase("OPPO")) ? "navigation_gesture_on" : "navigationbar_is_min";
    }

    public static int getNavigationBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int getNavigationBarHeightIfRoom(Context context) {
        if (navigationGestureEnabled(context)) {
            return 0;
        }
        return getCurrentNavigationBarHeight((Activity) context);
    }

    public static void goToSettingPage(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static void installApk(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(268435457);
        context.startActivity(intent);
    }

    public static boolean isGooglePlayInstalled(Context context) {
        try {
            context.getPackageManager().getPackageInfo(GOOGLE_PLAY_PACKAGE_NAME, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean isHarmonyOS() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            Object objInvoke = cls.getMethod("getOsBrand", null).invoke(cls, null);
            return GuestPhotoAnalyticsConstants.HARMONY_LINK_CATEGORY.equalsIgnoreCase(objInvoke != null ? objInvoke.toString() : "");
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean isHuaweiAppMarketInstalled(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.appmarket", 0) != null;
        } catch (Exception unused) {
        }
    }

    public static boolean isNavigationBarShown(Activity activity) {
        int visibility;
        View viewFindViewById = activity.findViewById(R.id.navigationBarBackground);
        return (viewFindViewById == null || (visibility = viewFindViewById.getVisibility()) == 8 || visibility == 4) ? false : true;
    }

    public static boolean isSimplifiedChinese() {
        return Locale.getDefault().getLanguage().equals("zh");
    }

    public static void navigateToGooglePlayForUpdate(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details?id=" + context.getPackageName()));
            intent.setPackage(GOOGLE_PLAY_PACKAGE_NAME);
            if (intent.resolveActivity(context.getPackageManager()) == null) {
                throw new ActivityNotFoundException();
            }
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            navigateToGooglePlayWebForUpdate(context);
        }
    }

    public static void navigateToGooglePlayWebForUpdate(Context context) {
        openAppDownloadUrlInBrowser(context, "https://play.google.com/store/search?q=shanghai+disneyland&c=apps");
    }

    public static boolean navigationGestureEnabled(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), getDeviceInfo(), 0) != 0;
    }

    private static void openAppDownloadUrlInBrowser(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = context.getResources().getString(com.disney.wdpro.support.R.string.app_download_url);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void openBrowser(Activity activity, String str) {
        if (activity != null) {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            intent.setAction("android.intent.action.VIEW");
            activity.startActivity(intent);
        }
    }

    public static void openHuaweiAppMarket(Context context) {
        String packageName = context.getPackageName();
        if (!isHuaweiAppMarketInstalled(context)) {
            Toast.makeText(context, "huawei app Market not installed!", 0).show();
            return;
        }
        Intent intent = new Intent("com.huawei.appmarket.intent.action.MainActivity");
        intent.setPackage("com.huawei.appmarket");
        intent.addFlags(268435456);
        Intent intent2 = new Intent("com.huawei.appmarket.intent.action.AppDetail");
        intent2.setPackage("com.huawei.appmarket");
        intent2.putExtra("APP_PACKAGENAME", packageName);
        intent2.addFlags(268435456);
        context.startActivity(intent);
        context.startActivity(intent2);
    }

    public static void openUrlInLocalBrowser(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(Uri.decode(str)));
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void restartApp(Activity activity, Class cls) {
        if (activity == null) {
            return;
        }
        try {
            Intent intent = new Intent(activity, (Class<?>) cls);
            intent.setFlags(268468224);
            activity.startActivity(intent);
            Process.killProcess(Process.myPid());
            System.exit(0);
        } catch (Exception unused) {
        }
    }

    public static void setMickeyImageView(Context context, ImageView imageView, int i) {
        if (context == null || imageView == null) {
            return;
        }
        int i2 = context.getResources().getDisplayMetrics().widthPixels / 4;
        int i3 = (int) (((double) i2) * MICKEY_ICON_WIDTH_HEIGHT_PROPORTION);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i3;
        layoutParams.topMargin = i - i3;
        imageView.setLayoutParams(layoutParams);
    }

    public static void showNetworkDisableDialog(final Context context) {
        new DisneyAlertDialog.Builder(context).setTitle(context.getString(com.disney.wdpro.support.R.string.network_popup_title)).setCancelable(false).setMessage(context.getString(com.disney.wdpro.support.R.string.network_popup_msg)).setPositiveButton(com.disney.wdpro.support.R.string.goto_settings, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.util.Utils$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                Utils.$r8$lambda$xAn1ltj54uJ7YzNg81nnLS4FHzc(context, dialogInterface, i);
            }
        }).show();
    }

    public static void toUpgradeApp(Context context, String str) {
        openAppDownloadUrlInBrowser(context, str);
    }

    public static CharSequence trim(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) <= ' ') {
            i++;
        }
        while (i < length && charSequence.charAt(length - 1) <= ' ') {
            length--;
        }
        return (i > 0 || length < charSequence.length()) ? charSequence.subSequence(i, length) : charSequence;
    }
}
