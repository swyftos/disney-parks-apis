package hm;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.s;
import com.disney.wdpro.commons.utils.x;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c {
    private static r0<Locale> localeListener = new r0<>();

    private static String a(Context context, String str) {
        return !x.c(context, LiveConfigurations.PREF_NON_ENGLISH_LOCALE_ALLOWED, true) ? Locale.ENGLISH.getLanguage() : str;
    }

    public static String b(Context context) {
        return a(context, context.getString(s.environment_language));
    }

    public static m0<Locale> c() {
        return localeListener;
    }
}
