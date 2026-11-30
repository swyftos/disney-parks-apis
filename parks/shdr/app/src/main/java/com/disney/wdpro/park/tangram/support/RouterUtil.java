package com.disney.wdpro.park.tangram.support;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.commons.push.model.PushDeepLinkModel;
import com.disney.wdpro.share_lib.R;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/park/tangram/support/RouterUtil;", "", "<init>", "()V", "APP_HOME_PAGE_DEEPLINK", "", "APP_FINDER_PAGE_DEEPLINK", "DEEP_LINK_TYPE", "HYBRID_TYPE", "BROWSER_TYPE", "WX_MIN_PROGRAM_TYPE", "HTTP_TYPE", "TEL_TYPE", "MAIL_TYPE", "SMS_TYPE", "BUSINESS_CODE", "getRouterClickIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pathUrl", "getPathUrlWithoutBusinessCode", "url", "getBusinessCode", "isTelephonyEnabled", "", "isDeepLink", "needDialogConfirm", "isWXAppInstalled", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RouterUtil {
    public static final String APP_FINDER_PAGE_DEEPLINK = "wdpr-shdr://tabbar?path=SHDRFinder&subDeepLink=wdpr-shdr://map/list?dummyType=attraction";
    public static final String APP_HOME_PAGE_DEEPLINK = "wdpr-shdr://tabbar?path=wdpr-shdr://dynamicPage?pageCategory=Home Page";
    private static final String BROWSER_TYPE = "wdpr-shdr://browserlink";
    private static final String BUSINESS_CODE = "businessCode=";
    private static final String DEEP_LINK_TYPE = "wdpr-shdr://";
    private static final String HTTP_TYPE = "http";
    public static final String HYBRID_TYPE = "wdpr-shdr://hybrid?url=";
    public static final RouterUtil INSTANCE = new RouterUtil();
    private static final String MAIL_TYPE = "mailto:";
    private static final String SMS_TYPE = "smsto:";
    private static final String TEL_TYPE = "tel:";
    private static final String WX_MIN_PROGRAM_TYPE = "wdpr-shdr://WXMiniProgram";

    private RouterUtil() {
    }

    private final String getBusinessCode(String url) {
        int iIndexOf$default;
        if (url == null || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, BUSINESS_CODE, 0, false, 6, (Object) null)) == -1) {
            return "";
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) url, "&", iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            String strSubstring = url.substring(iIndexOf$default + 13);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = url.substring(iIndexOf$default + 13, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    private final String getPathUrlWithoutBusinessCode(String url) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, BUSINESS_CODE, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return url;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) url, "&", iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            if (iIndexOf$default == 0) {
                return "";
            }
            String strSubstring = url.substring(0, iIndexOf$default - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = url.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = url.substring(iIndexOf$default2 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        if (StringsKt.endsWith$default(strSubstring2, "?", false, 2, (Object) null)) {
            return strSubstring2 + strSubstring3;
        }
        return strSubstring2 + "&" + strSubstring3;
    }

    private final boolean isTelephonyEnabled(Context context) {
        Object systemService = context != null ? context.getSystemService("phone") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return ((TelephonyManager) systemService).getSimState() == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isWXAppInstalled(Context context) {
        if (WXAPIFactory.createWXAPI(context, context != 0 ? context.getString(R.string.wechat_app_key) : null).isWXAppInstalled()) {
            return true;
        }
        DialogFragmentNavigationEntry dialogFragmentNavigationEntryBuild = new DialogFragmentNavigationEntry.Builder(MulanBanner.from(context != 0 ? context.getString(com.disney.wdpro.park.R.string.interaction_mini_program_check_wx_install) : null, "").cancelable().build()).withTag("").build();
        NavigationExecutor navigationExecutor = context instanceof NavigationExecutor ? (NavigationExecutor) context : null;
        if (navigationExecutor == null) {
            return false;
        }
        navigationExecutor.navigate("", dialogFragmentNavigationEntryBuild);
        return false;
    }

    public final Intent getRouterClickIntent(Context context, String pathUrl) {
        Intent intent;
        if (TextUtils.isEmpty(pathUrl)) {
            return null;
        }
        Intrinsics.checkNotNull(pathUrl);
        String pathUrlWithoutBusinessCode = getPathUrlWithoutBusinessCode(pathUrl);
        if (StringsKt.startsWith$default(pathUrlWithoutBusinessCode, HYBRID_TYPE, false, 2, (Object) null)) {
            intent = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(Uri.parse((context != null ? context.getString(com.disney.wdpro.shdr.deeplink.R.string.deeplink_shdr_scheme) : null) + "://hybrid"));
            Bundle bundle = new Bundle();
            PushDeepLinkModel pushDeepLinkModel = new PushDeepLinkModel();
            String strSubstring = pathUrlWithoutBusinessCode.substring(23);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            pushDeepLinkModel.setHybridUrl(strSubstring);
            bundle.putSerializable(JPushConstant.DEEPLINK_MODEL, pushDeepLinkModel);
            Intrinsics.checkNotNull(intent.putExtras(bundle));
        } else if (StringsKt.startsWith$default(pathUrlWithoutBusinessCode, WX_MIN_PROGRAM_TYPE, false, 2, (Object) null)) {
            if (!isWXAppInstalled(context)) {
                return null;
            }
            intent = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(Uri.parse(pathUrlWithoutBusinessCode));
        } else if (StringsKt.startsWith$default(pathUrlWithoutBusinessCode, DEEP_LINK_TYPE, false, 2, (Object) null)) {
            intent = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.setData(Uri.parse(pathUrlWithoutBusinessCode));
        } else if (StringsKt.startsWith$default(pathUrlWithoutBusinessCode, "tel:", false, 2, (Object) null) && isTelephonyEnabled(context)) {
            intent = new Intent("android.intent.action.DIAL", Uri.parse(pathUrlWithoutBusinessCode));
        } else {
            intent = (StringsKt.startsWith$default(pathUrlWithoutBusinessCode, "mailto:", false, 2, (Object) null) || StringsKt.startsWith$default(pathUrlWithoutBusinessCode, "smsto:", false, 2, (Object) null)) ? new Intent("android.intent.action.SENDTO", Uri.parse(pathUrlWithoutBusinessCode)) : new Intent("android.intent.action.VIEW", Uri.parse(pathUrlWithoutBusinessCode));
        }
        intent.putExtra("businessCode", getBusinessCode(pathUrl));
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    public final boolean isDeepLink(String pathUrl) {
        String lowerCase;
        String lowerCase2;
        if ((pathUrl == null || !StringsKt.startsWith$default(pathUrl, HYBRID_TYPE, false, 2, (Object) null)) && (pathUrl == null || !StringsKt.startsWith$default(pathUrl, DEEP_LINK_TYPE, false, 2, (Object) null))) {
            if (pathUrl == null) {
                if (pathUrl != null) {
                    if (pathUrl != null) {
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        lowerCase = pathUrl.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null) {
                        }
                    }
                    return false;
                }
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                lowerCase2 = pathUrl.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null) {
                    if (pathUrl != null) {
                        Locale ROOT3 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT3, "ROOT");
                        lowerCase = pathUrl.toLowerCase(ROOT3);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null) {
                        }
                    }
                    return false;
                }
                if (pathUrl != null) {
                    Locale ROOT4 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT4, "ROOT");
                    lowerCase = pathUrl.toLowerCase(ROOT4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                    }
                }
                return false;
            }
            Locale ROOT5 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT5, "ROOT");
            String lowerCase3 = pathUrl.toLowerCase(ROOT5);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (lowerCase3 == null || !StringsKt.startsWith$default(lowerCase3, "mailto:", false, 2, (Object) null)) {
                if (pathUrl != null) {
                    if (pathUrl != null) {
                        Locale ROOT6 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT6, "ROOT");
                        lowerCase = pathUrl.toLowerCase(ROOT6);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null) {
                        }
                    }
                    return false;
                }
                Locale ROOT7 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT7, "ROOT");
                lowerCase2 = pathUrl.toLowerCase(ROOT7);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null || !StringsKt.startsWith$default(lowerCase2, "smsto:", false, 2, (Object) null)) {
                    if (pathUrl != null) {
                        Locale ROOT8 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT8, "ROOT");
                        lowerCase = pathUrl.toLowerCase(ROOT8);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase != null || !StringsKt.startsWith$default(lowerCase, HTTP_TYPE, false, 2, (Object) null)) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean needDialogConfirm(String pathUrl) {
        return (pathUrl != null && StringsKt.startsWith$default(pathUrl, BROWSER_TYPE, false, 2, (Object) null)) || (pathUrl != null && StringsKt.startsWith$default(pathUrl, WX_MIN_PROGRAM_TYPE, false, 2, (Object) null));
    }
}
