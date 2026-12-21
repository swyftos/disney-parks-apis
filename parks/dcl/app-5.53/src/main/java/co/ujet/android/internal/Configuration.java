package co.ujet.android.internal;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.UjetOption;
import co.ujet.android.common.UjetException;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.UjetLogger;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/internal/Configuration;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class Configuration {
    public static Configuration C;
    public final Integer A;
    public final boolean B;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final int g;
    public final String h;
    public final String i;
    public final boolean j;
    public final double k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final String t;
    public final String u;
    public final UjetStylesOptions v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final int z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/internal/Configuration$Companion;", "", "", "API_PATH", "Ljava/lang/String;", "UJET_TENANT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static Configuration a() {
            Configuration configuration = Configuration.C;
            if (configuration != null) {
                return configuration;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }

        public static Configuration a(Context context, UjetOption ujetOption) {
            StringBuilder sb;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ujetOption, "ujetOption");
            SharedPreferences sharedPreferences = context.getSharedPreferences("co.ujet.android.internal.config", 0);
            String string = sharedPreferences.getString("company_key", null);
            if (string == null || string.length() == 0) {
                string = ApplicationUtil.b(context, "co.ujet.android.companyKey");
            }
            if (string == null || string.length() == 0) {
                string = ApplicationUtil.a(context, "ujet_company_key");
            }
            String str = string;
            if (str == null || str.length() == 0) {
                throw new UjetException("Please put 'co.ujet.android.companyKey' in AndroidManifest.xml");
            }
            String string2 = sharedPreferences.getString("subdomain", null);
            if (string2 == null || string2.length() == 0) {
                string2 = ApplicationUtil.b(context, "co.ujet.android.subdomain");
            }
            if (string2 == null || string2.length() == 0) {
                string2 = ApplicationUtil.a(context, "ujet_subdomain");
            }
            if (string2 == null || string2.length() == 0) {
                throw new UjetException("Please put 'co.ujet.android.subdomain' in AndroidManifest.xml");
            }
            String string3 = sharedPreferences.getString("company_name", null);
            if (string3 == null || string3.length() == 0) {
                string3 = ApplicationUtil.b(context, "co.ujet.android.companyName");
            }
            if (string3 == null || string3.length() == 0) {
                string3 = ApplicationUtil.a(context, "ujet_company_name");
            }
            String str2 = string3;
            if (str2 == null || str2.length() == 0) {
                throw new UjetException("Please put 'co.ujet.android.companyName' in AndroidManifest.xml");
            }
            String strB = ApplicationUtil.b(context, "co.ujet.android.companyUrl");
            if (strB == null || strB.length() == 0) {
                strB = sharedPreferences.getString("endpoint_url", null);
                if (strB == null || strB.length() == 0) {
                    sb = new StringBuilder();
                    sb.append("https://");
                    sb.append(string2);
                    sb.append(".api.ujet.co/api/v2/");
                    strB = sb.toString();
                }
            } else if (StringsKt.contains$default(strB, ".ujet.", false, 2, (Object) null)) {
                sb = new StringBuilder();
                sb.append("https://");
                sb.append(string2);
                sb.append(".api.ujet.co/api/v2/");
                strB = sb.toString();
            } else if (!StringsKt.endsWith$default(strB, "/", false, 2, (Object) null)) {
                sb = new StringBuilder();
                sb.append(strB);
                sb.append("/");
                strB = sb.toString();
            }
            String str3 = strB;
            int i = sharedPreferences.getInt("ujet_style", R.style.Ujet);
            int logLevel = ujetOption.getLogLevel();
            String defaultLanguage = ujetOption.getDefaultLanguage();
            String fallbackPhoneNumber = ujetOption.getFallbackPhoneNumber();
            boolean isUncaughtExceptionHandlerEnabled = ujetOption.getIsUncaughtExceptionHandlerEnabled();
            double pstnFallbackSensitivity = ujetOption.getPstnFallbackSensitivity();
            boolean isDarkModeEnabled = ujetOption.getIsDarkModeEnabled();
            boolean isShowSingleChannelEnabled = ujetOption.getIsShowSingleChannelEnabled();
            boolean autoMinimizeCallView = ujetOption.getAutoMinimizeCallView();
            boolean isRemoveAgentIconBorderEnabled = ujetOption.getIsRemoveAgentIconBorderEnabled();
            boolean staticFontSizeInPickerView = ujetOption.getStaticFontSizeInPickerView();
            boolean hideMediaAttachmentInChat = ujetOption.getHideMediaAttachmentInChat();
            boolean showCsatSkipButton = ujetOption.getShowCsatSkipButton();
            boolean ignoreReadPhoneStatePermission = ujetOption.getIgnoreReadPhoneStatePermission();
            String packageName = context.getApplicationContext().getPackageName();
            String customChatHeaderTitle = ujetOption.getCustomChatHeaderTitle();
            UjetStylesOptions ujetStylesOptions = ujetOption.getUjetStylesOptions();
            boolean blockChatTerminationByEndUser = ujetOption.getBlockChatTerminationByEndUser();
            boolean hideStatusBar = ujetOption.getHideStatusBar();
            boolean hideStartNewConversation = ujetOption.getHideStartNewConversation();
            int hideDownloadChatTranscript = ujetOption.getHideDownloadChatTranscript();
            Integer spinnerDrawableRes = ujetOption.getSpinnerDrawableRes();
            boolean disableLandscapeOrientation = ujetOption.getDisableLandscapeOrientation();
            String strB2 = ApplicationUtil.b(context);
            String strA = ApplicationUtil.a(context);
            Intrinsics.checkNotNullExpressionValue(packageName, "appIdentifier");
            Configuration configuration = new Configuration(str, str2, str3, fallbackPhoneNumber, logLevel, defaultLanguage, i, strB2, strA, isUncaughtExceptionHandlerEnabled, pstnFallbackSensitivity, isDarkModeEnabled, isShowSingleChannelEnabled, autoMinimizeCallView, isRemoveAgentIconBorderEnabled, staticFontSizeInPickerView, hideMediaAttachmentInChat, showCsatSkipButton, ignoreReadPhoneStatePermission, packageName, customChatHeaderTitle, ujetStylesOptions, blockChatTerminationByEndUser, hideStatusBar, hideStartNewConversation, hideDownloadChatTranscript, spinnerDrawableRes, disableLandscapeOrientation);
            Intrinsics.checkNotNullParameter(configuration, "<set-?>");
            Configuration.C = configuration;
            Logger.a(new UjetLogger(context, Injection.b(), Injection.a(), Injection.j(context)));
            return configuration;
        }
    }

    public Configuration(String str, String str2, String str3, String str4, int i, String str5, int i2, String str6, String str7, boolean z, double d, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, String str8, String str9, UjetStylesOptions ujetStylesOptions, boolean z10, boolean z11, boolean z12, int i3, Integer num, boolean z13) {
        Intrinsics.checkNotNullParameter(str, "companyKey");
        Intrinsics.checkNotNullParameter(str2, "companyName");
        Intrinsics.checkNotNullParameter(str3, "endpointUrl");
        Intrinsics.checkNotNullParameter(str6, "appVersionName");
        Intrinsics.checkNotNullParameter(str7, "appVersion");
        Intrinsics.checkNotNullParameter(str8, "appIdentifier");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
        this.g = i2;
        this.h = str6;
        this.i = str7;
        this.j = z;
        this.k = d;
        this.l = z2;
        this.m = z3;
        this.n = z4;
        this.o = z5;
        this.p = z6;
        this.q = z7;
        this.r = z8;
        this.s = z9;
        this.t = str8;
        this.u = str9;
        this.v = ujetStylesOptions;
        this.w = z10;
        this.x = z11;
        this.y = z12;
        this.z = i3;
        this.A = num;
        this.B = z13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final UjetStylesOptions getV() {
        return this.v;
    }
}
