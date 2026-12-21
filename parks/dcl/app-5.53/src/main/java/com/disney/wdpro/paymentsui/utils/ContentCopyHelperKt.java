package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContentCopyHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0004\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u0004\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0006\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0006\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a#\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0006\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0006\u001a%\u0010\u001b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u0004\u001a\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010 \u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b \u0010\u0006\u001a\u0011\u0010!\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b!\u0010\u0006\u001a\u0011\u0010\"\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\"\u0010\u0006\u001a\u0013\u0010#\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b#\u0010\u0006\u001a\u0013\u0010$\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b$\u0010\u0006\u001a\u0013\u0010%\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b%\u0010\u0006¨\u0006&"}, d2 = {"Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "", "errKey", "getSuggestedError", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;Ljava/lang/String;)Ljava/lang/String;", "getStoredValueRadioLabelGift", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;)Ljava/lang/String;", "key", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "getSVCardContentByKey", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Ljava/lang/String;", "getGiftCardContentByKey", "getRewardsCardContentByKey", "getStoredValueRadioLabelRewards", "getGlobalByKey", "getStoredValueTitle", "getStoredValueDisclaimer", "", "total", "rcCount", "getMultiStoredValueDisclaimer", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;II)Ljava/lang/String;", "getDuplicateCardLabel", "getEanErrorMessage", "", "isDvis", "getCardNameFromIssuer", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Z)Ljava/lang/String;", "getMobileContentByKey", "getSvcInlineError", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)Ljava/lang/String;", "getDvicSaveLabel", "getDvicSaveHint", "getDvicSaveDisclaimer", "getDvicCongratsLabel", "getDvicExplainLabel", "getWalletLimitLabel", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ContentCopyHelperKt {
    public static final String getSuggestedError(ContentCopyData contentCopyData, String errKey) {
        String str;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(errKey, "errKey");
        Object obj = contentCopyData.getGlobalErrors().get("suggested");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && (str = (String) map.get(errKey)) != null) {
            return str;
        }
        Object obj2 = contentCopyData.getGlobalErrors().get("suggested");
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            return (String) map2.get("fallback-system-failure");
        }
        return null;
    }

    public static final String getStoredValueRadioLabelGift(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        return getGiftCardContentByKey(contentCopyData, "tenderSelectLabel");
    }

    public static final String getSVCardContentByKey(ContentCopyData contentCopyData, String key, IssuerNameEnum issuerNameEnum) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (issuerNameEnum == IssuerNameEnum.GC) {
            return getGiftCardContentByKey(contentCopyData, key);
        }
        return getRewardsCardContentByKey(contentCopyData, key);
    }

    public static final String getGiftCardContentByKey(ContentCopyData contentCopyData, String key) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = contentCopyData.getGIFT_CARD().get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getRewardsCardContentByKey(ContentCopyData contentCopyData, String key) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = contentCopyData.getREWARDS_CARD().get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getStoredValueRadioLabelRewards(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getREWARDS_CARD().get("tenderSelectLabel");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getGlobalByKey(ContentCopyData contentCopyData, String key) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = contentCopyData.getGlobals().get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getStoredValueTitle(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        return getGlobalByKey(contentCopyData, "storedValueHeader");
    }

    public static final String getStoredValueDisclaimer(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        return getGlobalByKey(contentCopyData, "storedValueDisclaimer");
    }

    public static final String getMultiStoredValueDisclaimer(ContentCopyData contentCopyData, int i, int i2) {
        String strReplaceFirst$default;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getGlobals().get("storedValueDisclaimerMultiple");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (strReplaceFirst$default = StringsKt.replaceFirst$default(str, "{{arg}}", String.valueOf(i), false, 4, (Object) null)) == null) {
            return null;
        }
        return StringsKt.replaceFirst$default(strReplaceFirst$default, "{{arg}}", String.valueOf(i2), false, 4, (Object) null);
    }

    public static final String getDuplicateCardLabel(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getValidationErrors().get("cardNumber");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("duplicateCard");
        }
        return null;
    }

    public static final String getEanErrorMessage(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getValidationErrors().get("ean");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("required");
        }
        return null;
    }

    public static /* synthetic */ String getCardNameFromIssuer$default(ContentCopyData contentCopyData, IssuerNameEnum issuerNameEnum, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return getCardNameFromIssuer(contentCopyData, issuerNameEnum, z);
    }

    public static final String getCardNameFromIssuer(ContentCopyData contentCopyData, IssuerNameEnum issuer, boolean z) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        if (z) {
            Map<String, ?> creditCardBrand = contentCopyData.getCreditCardBrand();
            if (!(creditCardBrand instanceof Map)) {
                creditCardBrand = null;
            }
            if (creditCardBrand == null) {
                return null;
            }
            String upperCase = "dvis".toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase()");
            return (String) creditCardBrand.get(upperCase);
        }
        Map<String, ?> creditCardBrand2 = contentCopyData.getCreditCardBrand();
        if (!(creditCardBrand2 instanceof Map)) {
            creditCardBrand2 = null;
        }
        if (creditCardBrand2 != null) {
            return (String) creditCardBrand2.get(issuer.name());
        }
        return null;
    }

    public static final String getMobileContentByKey(ContentCopyData contentCopyData, String key) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = contentCopyData.getMobileSdk().get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getSvcInlineError(ContentCopyData contentCopyData, IssuerNameEnum issuerNameEnum) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        if (issuerNameEnum == IssuerNameEnum.GC) {
            Map<String, ?> gift_card = contentCopyData.getGIFT_CARD();
            if (!(gift_card instanceof Map)) {
                gift_card = null;
            }
            Object obj = gift_card != null ? gift_card.get("declinedCard") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                return (String) map.get("payment");
            }
            return null;
        }
        Map<String, ?> rewards_card = contentCopyData.getREWARDS_CARD();
        if (!(rewards_card instanceof Map)) {
            rewards_card = null;
        }
        Object obj2 = rewards_card != null ? rewards_card.get("declinedCard") : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            return (String) map2.get("payment");
        }
        return null;
    }

    public static final String getDvicSaveLabel(ContentCopyData contentCopyData) {
        String str;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get("formFieldLabels");
        Map map = obj instanceof Map ? (Map) obj : null;
        return (map == null || (str = (String) map.get("storedCardCheckbox")) == null) ? "" : str;
    }

    public static final String getDvicSaveHint(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get("storeCardCheckboxExplanation");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public static final String getDvicSaveDisclaimer(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get("storedCardTermsApp");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public static final String getDvicCongratsLabel(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getDVIC().get("dvicCongratsHeader");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getDvicExplainLabel(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getDVIC().get("dvicExplanation");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getWalletLimitLabel(ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get("walletLimitReachedSingular");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
