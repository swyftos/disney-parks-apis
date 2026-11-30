package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u000e\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0014\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0014\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\f\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u0014\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012\u001a\f\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0001\u001a\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010\"\u001a\u0012\u0010#\u001a\u00020\u0001*\u00020\u00022\u0006\u0010$\u001a\u00020\u0019\u001a\f\u0010%\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010&\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010'\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010(\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010)\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010*\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010+\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010,\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u0014\u0010-\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001\u001a\f\u0010.\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006/"}, d2 = {"getSuggestedError", "", "Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;", "errKey", "getStoredValueRadioLabelGift", "getSVCardContentByKey", "key", "issuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "getGiftCardContentByKey", "getRewardsCardContentByKey", "getStoredValueRadioLabelRewards", "getGlobalByKey", "getGlobalErrorByKey", "getStoredValueTitle", "getStoredValueDisclaimer", "getMultiStoredValueDisclaimer", PaymentsConstants.TOTAL, "", "rcCount", "getChangeCardLabel", "getDuplicateCardLabel", "getEanErrorMessage", "getCardNameFromIssuer", "isDvis", "", "getMobileContentByKey", "getStringByCopyPath", "path", "getCreditContentByKey", "getSvcInlineError", "getCreditLimitLabelText", "limit", "", "(Lcom/disney/wdpro/payments/models/SubContent/ContentCopyData;Ljava/lang/Double;)Ljava/lang/String;", "getDvicOverCreditLimitAfterMod", "hasMod", "getDvicRadioLabel", "getDvicMatchWarning", "getDvicSaveLabel", "getDvicSaveHint", "getDvicSaveDisclaimer", "getDvicCongratsLabel", "getDvicExplainLabel", "getWalletLimitLabel", "getWalletMergeLabel", "getWalletLogo", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentCopyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentCopyHelper.kt\ncom/disney/wdpro/paymentsui/utils/ContentCopyHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1#2:232\n1563#3:233\n1634#3,3:234\n774#3:237\n865#3,2:238\n*S KotlinDebug\n*F\n+ 1 ContentCopyHelper.kt\ncom/disney/wdpro/paymentsui/utils/ContentCopyHelperKt\n*L\n136#1:233\n136#1:234,3\n136#1:237\n136#1:238,2\n*E\n"})
public final class ContentCopyHelperKt {
    @Nullable
    public static final String getCardNameFromIssuer(@NotNull ContentCopyData contentCopyData, @NotNull IssuerNameEnum issuerNameEnum, boolean z) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(issuerNameEnum, "issuer");
        if (z) {
            Map<String, ?> creditCardBrand = contentCopyData.getCreditCardBrand();
            if (!(creditCardBrand instanceof Map)) {
                creditCardBrand = null;
            }
            if (creditCardBrand == null) {
                return null;
            }
            String upperCase = PaymentsConstants.DVIS.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return (String) creditCardBrand.get(upperCase);
        }
        if (issuerNameEnum == IssuerNameEnum.GC) {
            Map<String, ?> gift_card = contentCopyData.getGIFT_CARD();
            if (!(gift_card instanceof Map)) {
                gift_card = null;
            }
            if (gift_card != null) {
                return (String) gift_card.get("tenderSelectLabel");
            }
            return null;
        }
        Map<String, ?> creditCardBrand2 = contentCopyData.getCreditCardBrand();
        if (!(creditCardBrand2 instanceof Map)) {
            creditCardBrand2 = null;
        }
        if (creditCardBrand2 != null) {
            return (String) creditCardBrand2.get(issuerNameEnum.name());
        }
        return null;
    }

    public static /* synthetic */ String getCardNameFromIssuer$default(ContentCopyData contentCopyData, IssuerNameEnum issuerNameEnum, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return getCardNameFromIssuer(contentCopyData, issuerNameEnum, z);
    }

    @Nullable
    public static final String getChangeCardLabel(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get(PaymentsConstants.CHANGE_CARD);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getCreditContentByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = contentCopyData.getCREDIT_CARD().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getCreditLimitLabelText(@NotNull ContentCopyData contentCopyData, @Nullable Double d) {
        String str;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Map<String, ?> dvic = contentCopyData.getDVIC();
        if (!(dvic instanceof Map)) {
            dvic = null;
        }
        if (dvic == null || (str = (String) dvic.get(PaymentsConstants.CREDIT_LIMIT_LABEL)) == null) {
            return null;
        }
        String str2 = NumberFormat.getCurrencyInstance(Locale.US).format(d);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return StringsKt.replaceFirst$default(str, PaymentsConstants.ARG_TWO_REPLACE, str2, false, 4, (Object) null);
    }

    @Nullable
    public static final String getDuplicateCardLabel(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getValidationErrors().get(PaymentsConstants.CARD_NUMBER);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get(PaymentsConstants.DUPLICATE_CARD);
        }
        return null;
    }

    @Nullable
    public static final String getDvicCongratsLabel(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getDVIC().get(PaymentsConstants.DVIC_CONGRATS_LABEL);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getDvicExplainLabel(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getDVIC().get(PaymentsConstants.DVIC_EXPL_LABEL);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @NotNull
    public static final String getDvicMatchWarning(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get(PaymentsConstants.DVIC_MATCH_KEY);
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @NotNull
    public static final String getDvicOverCreditLimitAfterMod(@NotNull ContentCopyData contentCopyData, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        if (z) {
            Object obj = contentCopyData.getGlobalErrors().get(PaymentsConstants.CREDIT_LIMIT_MOD_KEY);
            str = obj instanceof String ? (String) obj : null;
            return str == null ? "" : str;
        }
        Object obj2 = contentCopyData.getGlobalErrors().get(PaymentsConstants.CREDIT_LIMIT_KEY);
        str = obj2 instanceof String ? (String) obj2 : null;
        return str == null ? "" : str;
    }

    @Nullable
    public static final String getDvicRadioLabel(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Map<String, ?> creditCardBrand = contentCopyData.getCreditCardBrand();
        String upperCase = PaymentsConstants.DVIS.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        Object obj = creditCardBrand.get(upperCase);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @NotNull
    public static final String getDvicSaveDisclaimer(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get("storedCardTermsApp");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @NotNull
    public static final String getDvicSaveHint(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get("storeCardCheckboxExplanation");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @NotNull
    public static final String getDvicSaveLabel(@NotNull ContentCopyData contentCopyData) {
        String str;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get(PaymentsConstants.FORM_FIELD_LABELS);
        Map map = obj instanceof Map ? (Map) obj : null;
        return (map == null || (str = (String) map.get("storedCardCheckbox")) == null) ? "" : str;
    }

    @Nullable
    public static final String getEanErrorMessage(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getValidationErrors().get(PaymentsConstants.EAN);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get(PaymentsConstants.REQUIRED);
        }
        return null;
    }

    @Nullable
    public static final String getGiftCardContentByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = contentCopyData.getGIFT_CARD().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getGlobalByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = contentCopyData.getGlobals().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getGlobalErrorByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = contentCopyData.getGlobalErrors().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getMobileContentByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj2 = contentCopyData.getMobileSdk().get(str);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null) {
            return str2;
        }
        Object obj3 = contentCopyData.getWalletMerge().get(str);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 != null) {
            return str3;
        }
        Object obj4 = contentCopyData.getGlobals().get(str);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        if (str4 != null) {
            return str4;
        }
        Object obj5 = contentCopyData.getCreditCardBrand().get(str);
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str5 != null) {
            return str5;
        }
        Object obj6 = contentCopyData.getTenderType().get(str);
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        if (str6 != null) {
            return str6;
        }
        Object obj7 = contentCopyData.getWalletApp().get(str);
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        if (str7 != null) {
            return str7;
        }
        Map<String, ?> currencySymbol = contentCopyData.getCurrencySymbol();
        if (!(currencySymbol instanceof Map)) {
            currencySymbol = null;
        }
        if (currencySymbol != null && (obj = currencySymbol.get(str)) != null) {
            String str8 = obj instanceof String ? (String) obj : null;
            if (str8 != null) {
                return str8;
            }
        }
        if (Intrinsics.areEqual(str, PaymentsConstants.DUPLICATE_CARD)) {
            return getDuplicateCardLabel(contentCopyData);
        }
        return null;
    }

    @Nullable
    public static final String getMultiStoredValueDisclaimer(@NotNull ContentCopyData contentCopyData, int i, int i2) {
        String strReplaceFirst$default;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getGlobals().get(PaymentsConstants.SVC_MULTI_DISCLAIMER);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (strReplaceFirst$default = StringsKt.replaceFirst$default(str, PaymentsConstants.ARG_TWO_REPLACE, String.valueOf(i), false, 4, (Object) null)) == null) {
            return null;
        }
        return StringsKt.replaceFirst$default(strReplaceFirst$default, PaymentsConstants.ARG_TWO_REPLACE, String.valueOf(i2), false, 4, (Object) null);
    }

    @Nullable
    public static final String getRewardsCardContentByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = contentCopyData.getREWARDS_CARD().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getSVCardContentByKey(@NotNull ContentCopyData contentCopyData, @NotNull String str, @Nullable IssuerNameEnum issuerNameEnum) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return issuerNameEnum == IssuerNameEnum.GC ? getGiftCardContentByKey(contentCopyData, str) : getRewardsCardContentByKey(contentCopyData, str);
    }

    @Nullable
    public static final String getStoredValueDisclaimer(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        return getGlobalByKey(contentCopyData, "storedValueDisclaimer");
    }

    @Nullable
    public static final String getStoredValueRadioLabelGift(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        return getGiftCardContentByKey(contentCopyData, "tenderSelectLabel");
    }

    @Nullable
    public static final String getStoredValueRadioLabelRewards(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getREWARDS_CARD().get("tenderSelectLabel");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getStoredValueTitle(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        return getGlobalByKey(contentCopyData, PaymentsConstants.SVC_TITLE_HEADER);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ab A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0198  */
    /* JADX WARN: Code duplicated, block: B:92:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    @Nullable
    public static final String getStringByCopyPath(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Object creditCardBrand;
        int size;
        int i;
        Map<?, ?> stringByCopyPath$asMap;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "path");
        String string = StringsKt.trim(str).toString();
        if (string.length() == 0) {
            return null;
        }
        if (StringsKt.startsWith$default(string, "content.copy.", false, 2, (Object) null)) {
            string = StringsKt.trim(StringsKt.removePrefix(string, "content.copy.")).toString();
        } else if (StringsKt.startsWith$default(string, "copy.", false, 2, (Object) null)) {
            string = StringsKt.trim(StringsKt.removePrefix(string, "copy.")).toString();
        }
        List listSplit$default = StringsKt.split$default(string, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        String str2 = (String) arrayList2.get(0);
        switch (str2) {
            case "creditCardBrand":
                creditCardBrand = contentCopyData.getCreditCardBrand();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                for (i = 1; i < size; i++) {
                    String str3 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null || (creditCardBrand = stringByCopyPath$asMap.get(str3)) == null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (!(creditCardBrand instanceof Number) || (creditCardBrand instanceof Boolean)) {
                    return creditCardBrand.toString();
                }
                return null;
            case "images":
                creditCardBrand = contentCopyData.getImages();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str4 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "globalErrors":
                creditCardBrand = contentCopyData.getGlobalErrors();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str5 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "GIFT_CARD":
                creditCardBrand = contentCopyData.getGIFT_CARD();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str6 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "walletMerge":
                creditCardBrand = contentCopyData.getWalletMerge();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str7 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "currencySymbol":
                creditCardBrand = contentCopyData.getCurrencySymbol();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str8 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "DVIC":
                creditCardBrand = contentCopyData.getDVIC();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str9 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "globals":
                creditCardBrand = contentCopyData.getGlobals();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str10 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "mobileSdk":
                creditCardBrand = contentCopyData.getMobileSdk();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str11 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "REWARDS_CARD":
                creditCardBrand = contentCopyData.getREWARDS_CARD();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str12 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "tenderType":
                creditCardBrand = contentCopyData.getTenderType();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str13 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "GIFT_CARD_PARCEL":
                creditCardBrand = contentCopyData.getGIFT_CARD_PARCEL();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str14 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "validationErrors":
                creditCardBrand = contentCopyData.getValidationErrors();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str15 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "walletApp":
                creditCardBrand = contentCopyData.getWalletApp();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str16 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            case "CREDIT_CARD":
                creditCardBrand = contentCopyData.getCREDIT_CARD();
                if (creditCardBrand == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str17 = (String) arrayList2.get(i);
                    stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                    if (stringByCopyPath$asMap != null) {
                        return null;
                    }
                }
                if (creditCardBrand instanceof String) {
                    return (String) creditCardBrand;
                }
                if (creditCardBrand instanceof Number) {
                    break;
                }
                return creditCardBrand.toString();
            default:
                if (str2.equals("creditCardBrand")) {
                    creditCardBrand = contentCopyData.getCreditCardBrand();
                    if (creditCardBrand == null) {
                        return null;
                    }
                    size = arrayList2.size();
                    for (i = 1; i < size; i++) {
                        String str18 = (String) arrayList2.get(i);
                        stringByCopyPath$asMap = getStringByCopyPath$asMap(creditCardBrand);
                        if (stringByCopyPath$asMap != null || (creditCardBrand = stringByCopyPath$asMap.get(str18)) == null) {
                            return null;
                        }
                    }
                    if (creditCardBrand instanceof String) {
                        return (String) creditCardBrand;
                    }
                    if (!(creditCardBrand instanceof Number) || (creditCardBrand instanceof Boolean)) {
                        return creditCardBrand.toString();
                    }
                    return null;
                }
                return null;
        }
    }

    private static final Map<?, ?> getStringByCopyPath$asMap(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Nullable
    public static final String getSuggestedError(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        String str2;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "errKey");
        Object obj = contentCopyData.getGlobalErrors().get(PaymentsConstants.SUGGESTED_KEY);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && (str2 = (String) map.get(str)) != null) {
            return str2;
        }
        Object obj2 = contentCopyData.getGlobalErrors().get(PaymentsConstants.SUGGESTED_KEY);
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            return (String) map2.get(PaymentsConstants.FALLBACK_SYSTEM_FAILURE);
        }
        return null;
    }

    @Nullable
    public static final String getSvcInlineError(@NotNull ContentCopyData contentCopyData, @Nullable IssuerNameEnum issuerNameEnum) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        if (issuerNameEnum == IssuerNameEnum.GC) {
            Map<String, ?> gift_card = contentCopyData.getGIFT_CARD();
            if (!(gift_card instanceof Map)) {
                gift_card = null;
            }
            Object obj = gift_card != null ? gift_card.get(PaymentsConstants.DECLINE_CARD) : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                return (String) map.get(PaymentsConstants.PAYMENT_KEY);
            }
            return null;
        }
        Map<String, ?> rewards_card = contentCopyData.getREWARDS_CARD();
        if (!(rewards_card instanceof Map)) {
            rewards_card = null;
        }
        Object obj2 = rewards_card != null ? rewards_card.get(PaymentsConstants.DECLINE_CARD) : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            return (String) map2.get(PaymentsConstants.PAYMENT_KEY);
        }
        return null;
    }

    @Nullable
    public static final String getWalletLimitLabel(@NotNull ContentCopyData contentCopyData) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Object obj = contentCopyData.getCREDIT_CARD().get(PaymentsConstants.WALLET_LIMIT);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String getWalletLogo(@NotNull ContentCopyData contentCopyData) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Map<String, Map<String, String>> images = contentCopyData.getImages();
        if (images == null || (map = images.get(PaymentsConstants.WALLET_LOGO)) == null) {
            return null;
        }
        return map.get("url");
    }

    @Nullable
    public static final String getWalletMergeLabel(@NotNull ContentCopyData contentCopyData, @NotNull String str) {
        Intrinsics.checkNotNullParameter(contentCopyData, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = contentCopyData.getWalletMerge().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
