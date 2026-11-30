package com.disney.wdpro.commons;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rJ\u001e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0018J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010 \u001a\u00020\u0013H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commons/LanguageChangeManager;", "", "<init>", "()V", "appLanguage", "", "SAVE_LANGUAGE_KEY", "SAVE_SYSTEM_LANGUAGE_KEY", "SAVE_SYSTEM_LANGUAGE_SCRIPT_KEY", "IS_LANGUAGE_CHANGED_KEY", "LAN_CHINESE", "LAN_ENGLISH", "wrap", "Landroid/content/Context;", "context", "updateLocale", "", "Landroid/app/Activity;", "getAppLocale", "Ljava/util/Locale;", "getAppLanguage", "changeLanguage", LanguageChangeManager.SAVE_LANGUAGE_KEY, "followSystem", "", "initAppLanguage", "isFollowSystemLanguage", "isLanguageChanged", "setLanguageChangeStatus", "isChange", "isSimpleChinese", "isSystemLanguageChanged", "getSystemLocale", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LanguageChangeManager {
    private static final String IS_LANGUAGE_CHANGED_KEY = "is_language_changed";
    public static final String LAN_CHINESE = "zh-cn";
    public static final String LAN_ENGLISH = "en";
    private static final String SAVE_LANGUAGE_KEY = "language";
    private static final String SAVE_SYSTEM_LANGUAGE_KEY = "systemLanguage";
    private static final String SAVE_SYSTEM_LANGUAGE_SCRIPT_KEY = "systemLanguageScript";
    public static final LanguageChangeManager INSTANCE = new LanguageChangeManager();
    private static String appLanguage = "";

    private LanguageChangeManager() {
    }

    private final Locale getSystemLocale() {
        Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        return locale;
    }

    private static final void updateLocale$action(Activity activity, Resources resources) {
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(INSTANCE.getAppLocale(activity));
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public final void changeLanguage(String language, Context context, boolean followSystem) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(context, "context");
        appLanguage = language;
        if (followSystem) {
            return;
        }
        SharedPreferenceUtility.putString(context, SAVE_LANGUAGE_KEY, language);
        setLanguageChangeStatus(context, true);
    }

    public final String getAppLanguage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(appLanguage)) {
            appLanguage = SharedPreferenceUtility.getString(context, SAVE_LANGUAGE_KEY, "");
        }
        if (TextUtils.isEmpty(appLanguage)) {
            return Intrinsics.areEqual(getSystemLocale().getLanguage(), Locale.CHINESE.getLanguage()) ? "zh-cn" : "en";
        }
        String str = appLanguage;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final Locale getAppLocale(Context context) {
        Locale systemLocale;
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(appLanguage)) {
            appLanguage = SharedPreferenceUtility.getString(context, SAVE_LANGUAGE_KEY, "");
        }
        String str = appLanguage;
        if (Intrinsics.areEqual(str, "en")) {
            systemLocale = Locale.US;
        } else {
            systemLocale = Intrinsics.areEqual(str, "zh-cn") ? Locale.CHINESE : getSystemLocale();
        }
        Intrinsics.checkNotNull(systemLocale);
        return systemLocale;
    }

    public final void initAppLanguage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale systemLocale = getSystemLocale();
        SharedPreferenceUtility.putString(context, SAVE_SYSTEM_LANGUAGE_KEY, systemLocale.getLanguage());
        SharedPreferenceUtility.putString(context, SAVE_SYSTEM_LANGUAGE_SCRIPT_KEY, systemLocale.getScript());
        if (isFollowSystemLanguage(context)) {
            changeLanguage(Intrinsics.areEqual(systemLocale.getLanguage(), Locale.CHINESE.getLanguage()) ? "zh-cn" : "en", context, true);
        }
    }

    public final boolean isFollowSystemLanguage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TextUtils.isEmpty(SharedPreferenceUtility.getString(context, SAVE_LANGUAGE_KEY, ""));
    }

    public final boolean isLanguageChanged(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SharedPreferenceUtility.getBoolean(context, IS_LANGUAGE_CHANGED_KEY, false);
    }

    public final boolean isSimpleChinese(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(getAppLanguage(context), "zh-cn");
    }

    public final boolean isSystemLanguageChanged(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (Intrinsics.areEqual(SharedPreferenceUtility.getString(context, SAVE_SYSTEM_LANGUAGE_KEY, ""), getSystemLocale().getLanguage()) && Intrinsics.areEqual(SharedPreferenceUtility.getString(context, SAVE_SYSTEM_LANGUAGE_SCRIPT_KEY, ""), getSystemLocale().getScript())) ? false : true;
    }

    public final void setLanguageChangeStatus(Context context, boolean isChange) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferenceUtility.putBoolean(context, IS_LANGUAGE_CHANGED_KEY, isChange);
    }

    public final void updateLocale(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getApplication().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        updateLocale$action(context, resources);
    }

    public final Context wrap(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Configuration configuration = resources.getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        Locale appLocale = getAppLocale(context);
        configuration.setLocale(appLocale);
        LocaleList localeList = new LocaleList(appLocale);
        LocaleList.setDefault(localeList);
        configuration.setLocales(localeList);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }
}
