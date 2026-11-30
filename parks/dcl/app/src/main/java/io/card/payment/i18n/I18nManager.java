package io.card.payment.i18n;

import apptentive.com.android.feedback.enjoyment.EnjoymentDialogViewModel;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.Enum;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class I18nManager<E extends Enum<?>> {
    private static final Set<String> RIGHT_TO_LEFT_LOCALE_SET;
    private static final Map<String, String> SPECIAL_LOCALE_MAP;
    private static final String TAG = "I18nManager";
    private SupportedLocale<E> currentLocale;
    private Class<E> enumClazz;
    private Map<String, SupportedLocale<E>> supportedLocales = new LinkedHashMap();

    static {
        HashMap map = new HashMap();
        SPECIAL_LOCALE_MAP = map;
        HashSet hashSet = new HashSet();
        RIGHT_TO_LEFT_LOCALE_SET = hashSet;
        map.put("zh_CN", "zh-Hans");
        map.put("zh_TW", "zh-Hant_TW");
        map.put("zh_HK", "zh-Hant");
        map.put("en_UK", "en_GB");
        map.put("en_IE", "en_GB");
        map.put("iw_IL", "he");
        map.put(EnjoymentDialogViewModel.CODE_POINT_NO, "nb");
        hashSet.add("he");
        hashSet.add("ar");
    }

    public I18nManager(Class<E> cls, List<SupportedLocale<E>> list) {
        this.enumClazz = cls;
        Iterator<SupportedLocale<E>> it = list.iterator();
        while (it.hasNext()) {
            addLocale(it.next());
        }
        setLanguage(null);
    }

    private void logMissingLocalizations(String str) {
        Iterator<String> it = getMissingLocaleMessages(str).iterator();
        while (it.hasNext()) {
            LogInstrumentation.i(TAG, it.next());
        }
    }

    private List<String> getMissingLocaleMessages(String str) {
        SupportedLocale<E> supportedLocale = this.supportedLocales.get(str);
        ArrayList arrayList = new ArrayList();
        for (E e : this.enumClazz.getEnumConstants()) {
            String str2 = "[" + str + AnalyticsConstants.ANALYTICS_DELIMITER + e + "]";
            if (supportedLocale.getAdaptedDisplay(e, null) == null) {
                arrayList.add("Missing " + str2);
            }
        }
        return arrayList;
    }

    public void setLanguage(String str) {
        this.currentLocale = null;
        this.currentLocale = getLocaleFromSpecifier(str);
        LogInstrumentation.d(TAG, "setting locale to:" + this.currentLocale.getName());
    }

    public SupportedLocale<E> getLocaleFromSpecifier(String str) {
        SupportedLocale<E> supportedLocaleLookupSupportedLocale = str != null ? lookupSupportedLocale(str) : null;
        if (supportedLocaleLookupSupportedLocale == null) {
            String string = Locale.getDefault().toString();
            LogInstrumentation.d(TAG, str + " not found.  Attempting to look for " + string);
            supportedLocaleLookupSupportedLocale = lookupSupportedLocale(string);
        }
        if (supportedLocaleLookupSupportedLocale != null) {
            return supportedLocaleLookupSupportedLocale;
        }
        LogInstrumentation.d(TAG, "defaulting to english");
        return this.supportedLocales.get("en");
    }

    private SupportedLocale<E> lookupSupportedLocale(String str) {
        String str2;
        SupportedLocale<E> supportedLocale = null;
        if (str != null && str.length() >= 2) {
            Map<String, String> map = SPECIAL_LOCALE_MAP;
            if (map.containsKey(str)) {
                String str3 = map.get(str);
                SupportedLocale<E> supportedLocale2 = this.supportedLocales.get(str3);
                LogInstrumentation.d(TAG, "Overriding locale specifier " + str + " with " + str3);
                supportedLocale = supportedLocale2;
            }
            if (supportedLocale == null) {
                if (str.contains("_")) {
                    str2 = str;
                } else {
                    str2 = str + "_" + Locale.getDefault().getCountry();
                }
                supportedLocale = this.supportedLocales.get(str2);
            }
            if (supportedLocale == null) {
                supportedLocale = this.supportedLocales.get(str);
            }
            if (supportedLocale == null) {
                return this.supportedLocales.get(str.substring(0, 2));
            }
        }
        return supportedLocale;
    }

    public String getString(E e) {
        return getString(e, this.currentLocale);
    }

    public String getString(E e, SupportedLocale<E> supportedLocale) {
        String upperCase = Locale.getDefault().getCountry().toUpperCase(Locale.US);
        String adaptedDisplay = supportedLocale.getAdaptedDisplay(e, upperCase);
        if (adaptedDisplay == null) {
            LogInstrumentation.i(TAG, "Missing localized string for [" + this.currentLocale.getName() + ",Key." + e.toString() + "]");
            adaptedDisplay = this.supportedLocales.get("en").getAdaptedDisplay(e, upperCase);
        }
        if (adaptedDisplay != null) {
            return adaptedDisplay;
        }
        LogInstrumentation.i(TAG, "Missing localized string for [en,Key." + e.toString() + "], so defaulting to keyname");
        return e.toString();
    }

    private void addLocale(SupportedLocale<E> supportedLocale) {
        String name = supportedLocale.getName();
        if (name == null) {
            throw new RuntimeException("Null localeName");
        }
        if (this.supportedLocales.containsKey(name)) {
            throw new RuntimeException("Locale " + name + " already added");
        }
        this.supportedLocales.put(name, supportedLocale);
        logMissingLocalizations(name);
    }
}
