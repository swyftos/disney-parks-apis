package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import t4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class LocaleManagerCompat {

    static class Api24Impl {
        private Api24Impl() {
        }

        static j getLocales(Configuration configuration) {
            return j.b(configuration.getLocales().toLanguageTags());
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static LocaleList localeManagerGetApplicationLocales(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static LocaleList localeManagerGetSystemLocales(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    private LocaleManagerCompat() {
    }

    public static j getApplicationLocales(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return j.b(AppLocalesStorageHelper.readLocales(context));
        }
        Object localeManagerForApplication = getLocaleManagerForApplication(context);
        return localeManagerForApplication != null ? j.j(Api33Impl.localeManagerGetApplicationLocales(localeManagerForApplication)) : j.e();
    }

    static j getConfigurationLocales(Configuration configuration) {
        return Api24Impl.getLocales(configuration);
    }

    private static Object getLocaleManagerForApplication(Context context) {
        return context.getSystemService("locale");
    }

    public static j getSystemLocales(Context context) {
        j jVarE = j.e();
        if (Build.VERSION.SDK_INT < 33) {
            return getConfigurationLocales(Resources.getSystem().getConfiguration());
        }
        Object localeManagerForApplication = getLocaleManagerForApplication(context);
        return localeManagerForApplication != null ? j.j(Api33Impl.localeManagerGetSystemLocales(localeManagerForApplication)) : jVarE;
    }
}
