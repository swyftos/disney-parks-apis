package com.disney.wdpro.commons.managers;

import android.content.Context;
import android.content.res.Configuration;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.R;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class StaticLocaleManager {
    private static MutableLiveData<Locale> localeListener = new MutableLiveData<>();

    private StaticLocaleManager() {
    }

    public static Context overrideLocale(Context context) {
        boolean z;
        Locale locale = new Locale(context.getString(R.string.environment_locale_language), context.getString(R.string.environment_locale_country));
        boolean z2 = true;
        if (locale.equals(Locale.getDefault())) {
            z = false;
        } else {
            Locale.setDefault(locale);
            z = true;
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (locale.equals(configuration.locale)) {
            z2 = z;
        } else {
            Configuration configuration2 = new Configuration(configuration);
            configuration2.setLocale(locale);
            context = context.createConfigurationContext(configuration2);
        }
        if (z2) {
            localeListener.setValue(locale);
        }
        return context;
    }

    public static LiveData<Locale> locale() {
        return localeListener;
    }
}
