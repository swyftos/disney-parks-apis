package com.baidu.mapapi.search.base;

import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanConstant;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public enum InputLanguageType {
    AUTO("auto"),
    ENGLISH(BusRoutePlanConstant.Language.ENGLISH),
    CANTONESE("yue"),
    CLASSICAL_CHINESE("wyw"),
    JAPANESE("jp"),
    KOREAN("kor"),
    FRENCH("fra"),
    SPANISH("spa"),
    THAI("th"),
    ARABIC("ara"),
    RUSSIAN("ru"),
    PORTUGUESE("pt"),
    GERMAN("de"),
    ITALIAN("it"),
    Greek("el"),
    DUTCH("nl"),
    Polish("pl"),
    BULGARIAN("bul"),
    ESTONIAN("est"),
    DANISH("dan"),
    FINNISH("fin"),
    CZECH("cs"),
    ROMANIAN("rom"),
    SLOVENIAN("slo"),
    SWEDISH("swe"),
    HUNGARIAN("hu"),
    TRADITIONAL_CHINESE("cht"),
    VIETNAMESE("vie");

    private final String value;

    InputLanguageType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
