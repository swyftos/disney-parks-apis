package com.looksery.sdk;

import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.os.LocaleList;
import android.text.format.DateUtils;
import com.looksery.sdk.listener.LocalizationListener;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class DefaultLocalizationListener implements LocalizationListener {
    private static final Map<String, String> DIFFERINTIATED_LOCALES;
    private static final int MAXIMUM_ALLOWED_FONTS = 400;
    private static final int MAXIMUM_METERS = 100;
    private static final double METERS_IN_A_FOOT = 0.3048d;
    private static final double METERS_IN_A_MILE = 1609.0d;
    private final FallbackFontParser mFallbackFontParser = FallbackFontParser.newInstance(true);
    private static final NumberFormat NUMBER_FORMAT = NumberFormat.getInstance();
    private static final DateFormat DATE_FORMAT = DateFormat.getDateInstance(2);
    private static final DateFormat SHORT_DATE_FORMAT = DateFormat.getDateInstance(3);
    private static final DateFormat TIME_FORMAT = DateFormat.getTimeInstance(3);
    private static final DateFormat DATE_TIME_FORMAT = DateFormat.getDateTimeInstance(2, 3);
    private static final DateFormat MONTH_FORMAT = new SimpleDateFormat("LLLL");
    private static final DateFormat DAY_FORMAT = new SimpleDateFormat("EEEE");

    static {
        HashMap map = new HashMap();
        DIFFERINTIATED_LOCALES = map;
        map.put("zh_TW", "zh-Hant");
        map.put("pt_PT", "pt-PT");
        map.put("en_GB", "en-GB");
        map.put("bn_BD", "bn-BD");
        map.put("bn_IN", "bn-IN");
        map.put("es_AR", "es-AR");
        map.put("es_MX", "es-MX");
        map.put("es_ES", "es-ES");
        map.put("in", DistributedTracing.NR_ID_ATTRIBUTE);
    }

    private static double convertCelciusToFahrenheit(double d) {
        return ((d * 9.0d) / 5.0d) + 32.0d;
    }

    private static double convertMetersToFeet(double d) {
        return d / METERS_IN_A_FOOT;
    }

    private static double convertMetersToMiles(double d) {
        return d / METERS_IN_A_MILE;
    }

    private static String getCoreFormattedLanguageCode(Locale locale) {
        String string = locale.toString();
        for (String str : DIFFERINTIATED_LOCALES.keySet()) {
            if (string.startsWith(str)) {
                return DIFFERINTIATED_LOCALES.get(str);
            }
        }
        if (string.startsWith("zh")) {
            return string.contains("Hant") ? "zh-Hant" : "zh-Hans";
        }
        int iIndexOf = string.indexOf(95);
        return iIndexOf > 0 ? string.substring(0, iIndexOf) : string;
    }

    private static MeasureFormat getMeasureFormatter() {
        return MeasureFormat.getInstance(Locale.getDefault(), MeasureFormat.FormatWidth.SHORT);
    }

    private static boolean shouldUseFahrenheit() {
        return Locale.getDefault().equals(Locale.US);
    }

    private static boolean shouldUseImperialUnits() {
        Locale locale = Locale.getDefault();
        return locale.equals(Locale.US) || locale.equals(Locale.UK);
    }

    private static boolean useKilometersOrMiles(double d) {
        return d > 100.0d;
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getDayOfWeek(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3);
        return DAY_FORMAT.format(calendar.getTime());
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String[] getDeviceLanguages() {
        LocaleList localeList = LocaleList.getDefault();
        String[] strArr = new String[localeList.size() + 1];
        for (int i = 0; i < localeList.size(); i++) {
            strArr[i] = getCoreFormattedLanguageCode(localeList.get(i));
        }
        strArr[strArr.length - 1] = "en";
        return strArr;
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String[] getFallbackFonts(String[] strArr) {
        String[] fallbackFontsForLanguage = this.mFallbackFontParser.getFallbackFontsForLanguage(FallbackFontParser.findFontsXmlFile(), (strArr == null || strArr.length <= 0) ? "en" : strArr[0]);
        return fallbackFontsForLanguage.length > MAXIMUM_ALLOWED_FONTS ? (String[]) Arrays.copyOf(fallbackFontsForLanguage, MAXIMUM_ALLOWED_FONTS) : fallbackFontsForLanguage;
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedDate(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3);
        return DATE_FORMAT.format(calendar.getTime());
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedDateAndTime(int i, int i2, int i3, int i4, int i5, int i6) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3, i4, i5, i6);
        return DATE_TIME_FORMAT.format(calendar.getTime());
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedDateShort(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3);
        return SHORT_DATE_FORMAT.format(calendar.getTime());
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedDistanceFromMeters(double d) {
        if (useKilometersOrMiles(d)) {
            if (!shouldUseImperialUnits()) {
                return getMeasureFormatter().format(new Measure(Double.valueOf(d / 1000.0d), MeasureUnit.KILOMETER));
            }
            return getMeasureFormatter().format(new Measure(Double.valueOf(convertMetersToMiles(d)), MeasureUnit.MILE));
        }
        if (!shouldUseImperialUnits()) {
            return getMeasureFormatter().format(new Measure(Double.valueOf(d), MeasureUnit.METER));
        }
        return getMeasureFormatter().format(new Measure(Double.valueOf(convertMetersToFeet(d)), MeasureUnit.FOOT));
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedNumber(double d) {
        return NUMBER_FORMAT.format(d);
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedSeconds(long j) {
        return DateUtils.formatElapsedTime(j);
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedTemperatureFromCelsius(double d) {
        if (!shouldUseFahrenheit()) {
            return getMeasureFormatter().format(new Measure(Double.valueOf(d), MeasureUnit.CELSIUS));
        }
        return getMeasureFormatter().format(new Measure(Double.valueOf(convertCelciusToFahrenheit(d)), MeasureUnit.FAHRENHEIT));
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getFormattedTime(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(0, 0, 0, i, i2, i3);
        return TIME_FORMAT.format(calendar.getTime());
    }

    @Override // com.looksery.sdk.listener.LocalizationListener
    public String getMonth(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1970, i, 1);
        return MONTH_FORMAT.format(calendar.getTime());
    }
}
