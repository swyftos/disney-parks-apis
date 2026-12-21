package co.ujet.android.common.util;

import android.content.Context;
import android.content.res.Configuration;
import co.ujet.android.libs.logger.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class LocaleUtil {
    public static Locale a(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    public static boolean a(Context context, String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (localeForLanguageTag == null) {
            return false;
        }
        return a(context, localeForLanguageTag);
    }

    public static boolean a(Context context, Locale locale) {
        if (a(context).equals(locale)) {
            return false;
        }
        Configuration configuration = new Configuration();
        configuration.setLocale(locale);
        context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
        Logger.b("Updated locale to %s in %s", locale, context);
        return true;
    }
}
