package com.disney.id.android.core.configuration;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\bB\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010(\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010)\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010*\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010+\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00103\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00104\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00105\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00106\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010>\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010@\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"AR_XX_CODE", C4Constants.LogDomain.DEFAULT, "BG_BG_CODE", "CS_CZ_CODE", "DA_DK_CODE", "DE_DE_CODE", "EL_GR_CODE", "EN_AU_CODE", "EN_UK_CODE", "EN_US_CODE", "ES_ES_CODE", "ES_LA_CODE", "FI_FI_CODE", "FR_CA_CODE", "FR_FR_CODE", "HE_IL_CODE", "HU_HU_CODE", "ID_ID_CODE", "IT_IT_CODE", "JA_JP_CODE", "KO_KR_CODE", "MS_MY_CODE", "NL_BE_CODE", "NL_NL_CODE", "NN_NO_CODE", "PL_PL_CODE", "PT_BR_CODE", "PT_PT_CODE", "RO_RO_CODE", "RU_RU_CODE", "SK_SK_CODE", "SR_RS_CODE", "SV_SE_CODE", "TH_TH_CODE", "TL_PH_CODE", "TR_TR_CODE", "VI_VN_CODE", "ZH_CN_CODE", "ZH_HK_CODE", "ZH_TW_CODE", "AR_XX_LEGACY_ONE_ID", "EN_GB_CODE", "AR_STREAMING", "CS_STREAMING", "DA_STREAMING", "DE_STREAMING", "EL_STREAMING", "EN_STREAMING", "ES_419_STREAMING", "FI_STREAMING", "HE_STREAMING", "HU_STREAMING", "ID_STREAMING", "IT_STREAMING", "JA_STREAMING", "KO_STREAMING", "MS_STREAMING", "NL_STREAMING", "NO_STREAMING", "PL_STREAMING", "RO_STREAMING", "SK_STREAMING", "SV_STREAMING", "TH_STREAMING", "TR_STREAMING", "ZH_HANS_STREAMING", "ZH_HANT_STREAMING", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LanguageKt {

    @NotNull
    private static final String AR_STREAMING = "ar";

    @NotNull
    private static final String AR_XX_CODE = "ar-XX";

    @NotNull
    private static final String AR_XX_LEGACY_ONE_ID = "ar-AR";

    @NotNull
    private static final String BG_BG_CODE = "bg-BG";

    @NotNull
    private static final String CS_CZ_CODE = "cs-CZ";

    @NotNull
    private static final String CS_STREAMING = "cs";

    @NotNull
    private static final String DA_DK_CODE = "da-DK";

    @NotNull
    private static final String DA_STREAMING = "da";

    @NotNull
    private static final String DE_DE_CODE = "de-DE";

    @NotNull
    private static final String DE_STREAMING = "de";

    @NotNull
    private static final String EL_GR_CODE = "el-GR";

    @NotNull
    private static final String EL_STREAMING = "el";

    @NotNull
    private static final String EN_AU_CODE = "en-AU";

    @NotNull
    private static final String EN_GB_CODE = "en-GB";

    @NotNull
    private static final String EN_STREAMING = "en";

    @NotNull
    private static final String EN_UK_CODE = "en-UK";

    @NotNull
    private static final String EN_US_CODE = "en-US";

    @NotNull
    private static final String ES_419_STREAMING = "es-419";

    @NotNull
    private static final String ES_ES_CODE = "es-ES";

    @NotNull
    private static final String ES_LA_CODE = "es-LA";

    @NotNull
    private static final String FI_FI_CODE = "fi-FI";

    @NotNull
    private static final String FI_STREAMING = "fi";

    @NotNull
    private static final String FR_CA_CODE = "fr-CA";

    @NotNull
    private static final String FR_FR_CODE = "fr-FR";

    @NotNull
    private static final String HE_IL_CODE = "he-IL";

    @NotNull
    private static final String HE_STREAMING = "he";

    @NotNull
    private static final String HU_HU_CODE = "hu-HU";

    @NotNull
    private static final String HU_STREAMING = "hu";

    @NotNull
    private static final String ID_ID_CODE = "id-ID";

    @NotNull
    private static final String ID_STREAMING = "id";

    @NotNull
    private static final String IT_IT_CODE = "it-IT";

    @NotNull
    private static final String IT_STREAMING = "it";

    @NotNull
    private static final String JA_JP_CODE = "ja-JP";

    @NotNull
    private static final String JA_STREAMING = "ja";

    @NotNull
    private static final String KO_KR_CODE = "ko-KR";

    @NotNull
    private static final String KO_STREAMING = "ko";

    @NotNull
    private static final String MS_MY_CODE = "ms-MY";

    @NotNull
    private static final String MS_STREAMING = "ms";

    @NotNull
    private static final String NL_BE_CODE = "nl-BE";

    @NotNull
    private static final String NL_NL_CODE = "nl-NL";

    @NotNull
    private static final String NL_STREAMING = "nl";

    @NotNull
    private static final String NN_NO_CODE = "nn-NO";

    @NotNull
    private static final String NO_STREAMING = "no";

    @NotNull
    private static final String PL_PL_CODE = "pl-PL";

    @NotNull
    private static final String PL_STREAMING = "pl";

    @NotNull
    private static final String PT_BR_CODE = "pt-BR";

    @NotNull
    private static final String PT_PT_CODE = "pt-PT";

    @NotNull
    private static final String RO_RO_CODE = "ro-RO";

    @NotNull
    private static final String RO_STREAMING = "ro";

    @NotNull
    private static final String RU_RU_CODE = "ru-RU";

    @NotNull
    private static final String SK_SK_CODE = "sk-SK";

    @NotNull
    private static final String SK_STREAMING = "sk";

    @NotNull
    private static final String SR_RS_CODE = "sr-RS";

    @NotNull
    private static final String SV_SE_CODE = "sv-SE";

    @NotNull
    private static final String SV_STREAMING = "sv";

    @NotNull
    private static final String TH_STREAMING = "th";

    @NotNull
    private static final String TH_TH_CODE = "th-TH";

    @NotNull
    private static final String TL_PH_CODE = "tl-PH";

    @NotNull
    private static final String TR_STREAMING = "tr";

    @NotNull
    private static final String TR_TR_CODE = "tr-TR";

    @NotNull
    private static final String VI_VN_CODE = "vi-VN";

    @NotNull
    private static final String ZH_CN_CODE = "zh-CN";

    @NotNull
    private static final String ZH_HANS_STREAMING = "zh-Hans";

    @NotNull
    private static final String ZH_HANT_STREAMING = "zh-Hant";

    @NotNull
    private static final String ZH_HK_CODE = "zh-HK";

    @NotNull
    private static final String ZH_TW_CODE = "zh-TW";
}
