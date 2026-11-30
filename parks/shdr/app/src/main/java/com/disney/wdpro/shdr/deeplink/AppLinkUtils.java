package com.disney.wdpro.shdr.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/shdr/deeplink/AppLinkUtils;", "", "<init>", "()V", "Companion", "deeplink_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppLinkUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEFAULT_URL_PREFIX = "https://www.shanghaidisneyresort.com/guestapp/";
    private static final String EXTRA_KEY_SMS_APP_LINK_URL = "sms_app_link_url";
    private static final String SHDRCN_URL_PREFIX = "https://shdr.cn/g/";
    private static final String TARGET_SCHEME = "wdpr-shdr://";

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J:\u0010\u0011\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007J\u001a\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010%\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010&\u001a\u00020$H\u0002J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u001a\u0010)\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/shdr/deeplink/AppLinkUtils$Companion;", "", "<init>", "()V", "EXTRA_KEY_SMS_APP_LINK_URL", "", "TARGET_SCHEME", "DEFAULT_URL_PREFIX", "SHDRCN_URL_PREFIX", "routerAppLinkFromFinderActivity", "", ActionFloatingViewItem.a, "Lcom/disney/wdpro/commons/BaseActivity;", "smsAppLinkApiImpl", "Lcom/disney/wdpro/shdr/deeplink/AppLinkApiImpl;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "appLinkRouter", "intent", "Landroid/content/Intent;", "isNeedFinishActivity", "", "saveAppLinkUrlToLocalCache", "context", "Landroid/content/Context;", "appLinkUrl", "getAppLinkUrlForLocalCache", "clearAppLinkLocalCache", "launchMainActivity", "appLink", "getDefaultUrlPrefix", "isHttps", "getSHDRCNUrlPrefix", "getDefaultShortLinkUrlPrefix", "getSHDRCNShortLinkUrlPrefix", "getTargetUri", "Landroid/net/Uri;", "handleAppLinkFlow", "targetUri", "isContainUUID", "isHttpsStart", "finishActivity", "getTrackDeeplinkPrefix", "deeplink_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void appLinkRouter$default(Companion companion, BaseActivity baseActivity, Intent intent, AppLinkApiImpl appLinkApiImpl, AnalyticsHelper analyticsHelper, boolean z, int i, Object obj) {
            if ((i & 16) != 0) {
                z = false;
            }
            companion.appLinkRouter(baseActivity, intent, appLinkApiImpl, analyticsHelper, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void finishActivity(BaseActivity activity, boolean isNeedFinishActivity) {
            if (!isNeedFinishActivity || activity == 0) {
                return;
            }
            activity.finish();
        }

        private final String getDefaultShortLinkUrlPrefix(boolean isHttps) {
            return isHttps ? "https://www.shanghaidisneyresort.com/guestapp/s/" : StringsKt.replaceFirst$default("https://www.shanghaidisneyresort.com/guestapp/s/", "https", "http", false, 4, null);
        }

        private final String getDefaultUrlPrefix(boolean isHttps) {
            return isHttps ? AppLinkUtils.DEFAULT_URL_PREFIX : StringsKt.replaceFirst$default(AppLinkUtils.DEFAULT_URL_PREFIX, "https", "http", false, 4, null);
        }

        private final String getSHDRCNShortLinkUrlPrefix(boolean isHttps) {
            return isHttps ? "https://shdr.cn/g/s/" : StringsKt.replaceFirst$default("https://shdr.cn/g/s/", "https", "http", false, 4, null);
        }

        private final String getSHDRCNUrlPrefix(boolean isHttps) {
            return isHttps ? AppLinkUtils.SHDRCN_URL_PREFIX : StringsKt.replaceFirst$default(AppLinkUtils.SHDRCN_URL_PREFIX, "https", "http", false, 4, null);
        }

        private final Uri getTargetUri(String appLinkUrl) {
            if (appLinkUrl != null && appLinkUrl.length() != 0 && (StringsKt.startsWith$default(appLinkUrl, getDefaultUrlPrefix(true), false, 2, (Object) null) || StringsKt.startsWith$default(appLinkUrl, getDefaultUrlPrefix(false), false, 2, (Object) null))) {
                return Uri.parse(Uri.decode(StringsKt.replaceFirst$default(StringsKt.replaceFirst$default(appLinkUrl, getDefaultUrlPrefix(true), AppLinkUtils.TARGET_SCHEME, false, 4, null), getDefaultUrlPrefix(false), AppLinkUtils.TARGET_SCHEME, false, 4, null)));
            }
            if (appLinkUrl == null || appLinkUrl.length() == 0 || !(StringsKt.startsWith$default(appLinkUrl, getSHDRCNUrlPrefix(true), false, 2, (Object) null) || StringsKt.startsWith$default(appLinkUrl, getSHDRCNUrlPrefix(false), false, 2, (Object) null))) {
                return null;
            }
            return Uri.parse(Uri.decode(StringsKt.replaceFirst$default(StringsKt.replaceFirst$default(appLinkUrl, getSHDRCNUrlPrefix(true), AppLinkUtils.TARGET_SCHEME, false, 4, null), getSHDRCNUrlPrefix(false), AppLinkUtils.TARGET_SCHEME, false, 4, null)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getTrackDeeplinkPrefix(String appLinkUrl) {
            if (isHttpsStart(appLinkUrl)) {
                if (StringsKt.startsWith$default(appLinkUrl, getDefaultShortLinkUrlPrefix(true), false, 2, (Object) null)) {
                    return getDefaultShortLinkUrlPrefix(true);
                }
                if (StringsKt.startsWith$default(appLinkUrl, getSHDRCNShortLinkUrlPrefix(true), false, 2, (Object) null)) {
                    return getSHDRCNShortLinkUrlPrefix(true);
                }
            } else {
                if (StringsKt.startsWith$default(appLinkUrl, getDefaultShortLinkUrlPrefix(false), false, 2, (Object) null)) {
                    return getDefaultShortLinkUrlPrefix(false);
                }
                if (StringsKt.startsWith$default(appLinkUrl, getSHDRCNShortLinkUrlPrefix(false), false, 2, (Object) null)) {
                    return getSHDRCNShortLinkUrlPrefix(false);
                }
            }
            return appLinkUrl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void handleAppLinkFlow(Context context, Uri targetUri) {
            Intent intent = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(targetUri);
            context.startActivity(intent);
        }

        private final boolean isContainUUID(String appLinkUrl) {
            return StringsKt.startsWith$default(appLinkUrl, getDefaultShortLinkUrlPrefix(true), false, 2, (Object) null) || StringsKt.startsWith$default(appLinkUrl, getDefaultShortLinkUrlPrefix(false), false, 2, (Object) null) || StringsKt.startsWith$default(appLinkUrl, getSHDRCNShortLinkUrlPrefix(true), false, 2, (Object) null) || StringsKt.startsWith$default(appLinkUrl, getSHDRCNShortLinkUrlPrefix(false), false, 2, (Object) null);
        }

        private final boolean isHttpsStart(String appLinkUrl) {
            return StringsKt.startsWith$default(appLinkUrl, "https", false, 2, (Object) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void appLinkRouter(BaseActivity activity, Intent intent, AppLinkApiImpl smsAppLinkApiImpl, AnalyticsHelper analyticsHelper, boolean isNeedFinishActivity) {
            if (activity == 0 || activity.isFinishing()) {
                return;
            }
            if (intent == null || smsAppLinkApiImpl == null) {
                finishActivity(activity, isNeedFinishActivity);
                return;
            }
            String dataString = intent.getDataString();
            if (dataString == null) {
                dataString = "";
            }
            String str = dataString;
            if (isContainUUID(str)) {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new AppLinkUtils$Companion$appLinkRouter$1(activity, isNeedFinishActivity, smsAppLinkApiImpl, str, analyticsHelper, null), 3, null);
                return;
            }
            if (!TextUtils.isEmpty(str) && StringsKt.startsWith$default(str, AppLinkUtils.TARGET_SCHEME, false, 2, (Object) null)) {
                Uri uri = Uri.parse(Uri.decode(str));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                handleAppLinkFlow(activity, uri);
            } else {
                Uri targetUri = getTargetUri(str);
                if (targetUri != null) {
                    AppLinkUtils.INSTANCE.handleAppLinkFlow(activity, targetUri);
                }
                finishActivity(activity, isNeedFinishActivity);
            }
        }

        public final void clearAppLinkLocalCache(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            saveAppLinkUrlToLocalCache(context, "");
        }

        public final String getAppLinkUrlForLocalCache(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = SharedPreferenceUtility.getString(context, AppLinkUtils.EXTRA_KEY_SMS_APP_LINK_URL, "");
            return string == null ? "" : string;
        }

        public final void launchMainActivity(Context context, String appLink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                if (appLink != null) {
                    saveAppLinkUrlToLocalCache(context, appLink);
                }
                launchIntentForPackage.addFlags(268435456);
                launchIntentForPackage.addFlags(67108864);
                context.getApplicationContext().startActivity(launchIntentForPackage);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void routerAppLinkFromFinderActivity(BaseActivity activity, AppLinkApiImpl smsAppLinkApiImpl, AnalyticsHelper analyticsHelper) {
            if (activity == 0 || activity.isFinishing() || smsAppLinkApiImpl == null) {
                return;
            }
            String appLinkUrlForLocalCache = getAppLinkUrlForLocalCache(activity);
            clearAppLinkLocalCache(activity);
            if (appLinkUrlForLocalCache.length() > 0) {
                Intent intent = new Intent();
                intent.setData(Uri.parse(appLinkUrlForLocalCache));
                intent.setAction("android.intent.action.VIEW");
                Unit unit = Unit.INSTANCE;
                appLinkRouter(activity, intent, smsAppLinkApiImpl, analyticsHelper, false);
            }
        }

        public final void saveAppLinkUrlToLocalCache(Context context, String appLinkUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferenceUtility.putString(context, AppLinkUtils.EXTRA_KEY_SMS_APP_LINK_URL, appLinkUrl);
        }
    }

    public static final void appLinkRouter(BaseActivity baseActivity, Intent intent, AppLinkApiImpl appLinkApiImpl, AnalyticsHelper analyticsHelper, boolean z) {
        INSTANCE.appLinkRouter(baseActivity, intent, appLinkApiImpl, analyticsHelper, z);
    }

    public static final void clearAppLinkLocalCache(Context context) {
        INSTANCE.clearAppLinkLocalCache(context);
    }

    public static final String getAppLinkUrlForLocalCache(Context context) {
        return INSTANCE.getAppLinkUrlForLocalCache(context);
    }

    public static final void launchMainActivity(Context context, String str) {
        INSTANCE.launchMainActivity(context, str);
    }

    public static final void routerAppLinkFromFinderActivity(BaseActivity baseActivity, AppLinkApiImpl appLinkApiImpl, AnalyticsHelper analyticsHelper) {
        INSTANCE.routerAppLinkFromFinderActivity(baseActivity, appLinkApiImpl, analyticsHelper);
    }

    public static final void saveAppLinkUrlToLocalCache(Context context, String str) {
        INSTANCE.saveAppLinkUrlToLocalCache(context, str);
    }
}
