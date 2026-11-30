package com.disney.wdpro.dine.util;

import com.disney.wdpro.commercecheckout.ui.mvp.presenters.helper.CreditCardInfoHelper;
import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import com.disney.wdpro.dine.service.manager.cms.CardContentResponse;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.service.util.CreditCardUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J(\u0010\n\u001a\u00020\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007J(\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/util/CardPaymentMethodUtils;", "", "<init>", "()V", "getCardImageFromIssuer", "", "issuerNameEnum", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "isDisneyVisa", "", "getCardImageFromCardType", "issuerMap", "", "Lcom/disney/wdpro/dine/service/manager/cms/CardContentResponse$CardContent;", "cardSubType", "getCardImages", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CardPaymentMethodUtils {

    @NotNull
    public static final CardPaymentMethodUtils INSTANCE = new CardPaymentMethodUtils();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IssuerNameEnum.DNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IssuerNameEnum.DIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IssuerNameEnum.JCB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IssuerNameEnum.CUP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IssuerNameEnum.VIS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CardPaymentMethodUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String getCardImageFromCardType(@Nullable Map<String, ? extends CardContentResponse.CardContent> issuerMap, @Nullable String cardSubType) {
        if (issuerMap != null) {
            try {
                Map<String, String> cardImages = INSTANCE.getCardImages(issuerMap);
                if (cardSubType != null) {
                    if (Intrinsics.areEqual(cardSubType, "VISA")) {
                        String str = cardImages.get("vis");
                        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                        return str;
                    }
                    CreditCardUtils.CreditCardType creditCardType = CreditCardUtils.CreditCardType.VISA;
                    if (Intrinsics.areEqual(cardSubType, creditCardType.getShortName())) {
                        String str2 = cardImages.get("vis");
                        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                        return str2;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType.getName())) {
                        String str3 = cardImages.get("vis");
                        Intrinsics.checkNotNull(str3, "null cannot be cast to non-null type kotlin.String");
                        return str3;
                    }
                    if (Intrinsics.areEqual(cardSubType, "VISA_DISNEY")) {
                        String str4 = cardImages.get("dvis");
                        Intrinsics.checkNotNull(str4, "null cannot be cast to non-null type kotlin.String");
                        return str4;
                    }
                    CreditCardUtils.CreditCardType creditCardType2 = CreditCardUtils.CreditCardType.VISA_DISNEY;
                    if (Intrinsics.areEqual(cardSubType, creditCardType2.getShortName())) {
                        String str5 = cardImages.get("dvis");
                        Intrinsics.checkNotNull(str5, "null cannot be cast to non-null type kotlin.String");
                        return str5;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType2.getName())) {
                        String str6 = cardImages.get("dvis");
                        Intrinsics.checkNotNull(str6, "null cannot be cast to non-null type kotlin.String");
                        return str6;
                    }
                    if (Intrinsics.areEqual(cardSubType, CreditCardInfoHelper.BOOKING_SERVICE_DISNEY_VISA_CARD_SUBTYPE)) {
                        String str7 = cardImages.get("dvis");
                        Intrinsics.checkNotNull(str7, "null cannot be cast to non-null type kotlin.String");
                        return str7;
                    }
                    if (Intrinsics.areEqual(cardSubType, "MASTERCARD")) {
                        String str8 = cardImages.get("mas");
                        Intrinsics.checkNotNull(str8, "null cannot be cast to non-null type kotlin.String");
                        return str8;
                    }
                    CreditCardUtils.CreditCardType creditCardType3 = CreditCardUtils.CreditCardType.MASTERCARD;
                    if (Intrinsics.areEqual(cardSubType, creditCardType3.getShortName())) {
                        String str9 = cardImages.get("mas");
                        Intrinsics.checkNotNull(str9, "null cannot be cast to non-null type kotlin.String");
                        return str9;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType3.getName())) {
                        String str10 = cardImages.get("mas");
                        Intrinsics.checkNotNull(str10, "null cannot be cast to non-null type kotlin.String");
                        return str10;
                    }
                    if (Intrinsics.areEqual(cardSubType, "DISCOVER")) {
                        String str11 = cardImages.get("dnn");
                        Intrinsics.checkNotNull(str11, "null cannot be cast to non-null type kotlin.String");
                        return str11;
                    }
                    CreditCardUtils.CreditCardType creditCardType4 = CreditCardUtils.CreditCardType.DISCOVER;
                    if (Intrinsics.areEqual(cardSubType, creditCardType4.getShortName())) {
                        String str12 = cardImages.get("dnn");
                        Intrinsics.checkNotNull(str12, "null cannot be cast to non-null type kotlin.String");
                        return str12;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType4.getName())) {
                        String str13 = cardImages.get("dnn");
                        Intrinsics.checkNotNull(str13, "null cannot be cast to non-null type kotlin.String");
                        return str13;
                    }
                    if (Intrinsics.areEqual(cardSubType, "AMERICAN_EXPRESS")) {
                        String str14 = cardImages.get("amx");
                        Intrinsics.checkNotNull(str14, "null cannot be cast to non-null type kotlin.String");
                        return str14;
                    }
                    CreditCardUtils.CreditCardType creditCardType5 = CreditCardUtils.CreditCardType.AMERICAN_EXPRESS;
                    if (Intrinsics.areEqual(cardSubType, creditCardType5.getShortName())) {
                        String str15 = cardImages.get("amx");
                        Intrinsics.checkNotNull(str15, "null cannot be cast to non-null type kotlin.String");
                        return str15;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType5.getName())) {
                        String str16 = cardImages.get("amx");
                        Intrinsics.checkNotNull(str16, "null cannot be cast to non-null type kotlin.String");
                        return str16;
                    }
                    if (Intrinsics.areEqual(cardSubType, "AMEX")) {
                        String str17 = cardImages.get("amx");
                        Intrinsics.checkNotNull(str17, "null cannot be cast to non-null type kotlin.String");
                        return str17;
                    }
                    if (Intrinsics.areEqual(cardSubType, "DINERS_CLUB")) {
                        String str18 = cardImages.get("din");
                        Intrinsics.checkNotNull(str18, "null cannot be cast to non-null type kotlin.String");
                        return str18;
                    }
                    CreditCardUtils.CreditCardType creditCardType6 = CreditCardUtils.CreditCardType.DINERS_CLUB;
                    if (Intrinsics.areEqual(cardSubType, creditCardType6.getShortName())) {
                        String str19 = cardImages.get("din");
                        Intrinsics.checkNotNull(str19, "null cannot be cast to non-null type kotlin.String");
                        return str19;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType6.getName())) {
                        String str20 = cardImages.get("din");
                        Intrinsics.checkNotNull(str20, "null cannot be cast to non-null type kotlin.String");
                        return str20;
                    }
                    if (Intrinsics.areEqual(cardSubType, "JCB")) {
                        String str21 = cardImages.get("jcb");
                        Intrinsics.checkNotNull(str21, "null cannot be cast to non-null type kotlin.String");
                        return str21;
                    }
                    CreditCardUtils.CreditCardType creditCardType7 = CreditCardUtils.CreditCardType.JCB;
                    if (Intrinsics.areEqual(cardSubType, creditCardType7.getShortName())) {
                        String str22 = cardImages.get("jcb");
                        Intrinsics.checkNotNull(str22, "null cannot be cast to non-null type kotlin.String");
                        return str22;
                    }
                    if (Intrinsics.areEqual(cardSubType, creditCardType7.getName())) {
                        String str23 = cardImages.get("jcb");
                        Intrinsics.checkNotNull(str23, "null cannot be cast to non-null type kotlin.String");
                        return str23;
                    }
                    if (Intrinsics.areEqual(cardSubType, "China Union Pay")) {
                        String str24 = cardImages.get("cup");
                        Intrinsics.checkNotNull(str24, "null cannot be cast to non-null type kotlin.String");
                        return str24;
                    }
                    if (Intrinsics.areEqual(cardSubType, "CUP")) {
                        String str25 = cardImages.get("cup");
                        Intrinsics.checkNotNull(str25, "null cannot be cast to non-null type kotlin.String");
                        return str25;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    @JvmStatic
    @NotNull
    public static final String getCardImageFromIssuer(@Nullable IssuerNameEnum issuerNameEnum, boolean isDisneyVisa) {
        if (issuerNameEnum != null) {
            try {
                switch (WhenMappings.$EnumSwitchMapping$0[issuerNameEnum.ordinal()]) {
                    case 1:
                        Object obj = CardValidator.INSTANCE.getCardImages("m").get("amx");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj;
                    case 2:
                        Object obj2 = CardValidator.INSTANCE.getCardImages("m").get("mas");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj2;
                    case 3:
                        Object obj3 = CardValidator.INSTANCE.getCardImages("m").get("dnn");
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj3;
                    case 4:
                        Object obj4 = CardValidator.INSTANCE.getCardImages("m").get("din");
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj4;
                    case RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT /* 5 */:
                        Object obj5 = CardValidator.INSTANCE.getCardImages("m").get("jcb");
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj5;
                    case RecyclerViewConstants.PRICE_CHANGE_DESCRIPTION_ITEM /* 6 */:
                        Object obj6 = CardValidator.INSTANCE.getCardImages("m").get("cup");
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj6;
                    case RecyclerViewConstants.PRICE_CHANGE_ITEM /* 7 */:
                        if (isDisneyVisa) {
                            Object obj7 = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                            return (String) obj7;
                        }
                        Object obj8 = CardValidator.INSTANCE.getCardImages("m").get("vis");
                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                        return (String) obj8;
                    default:
                        return "";
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static /* synthetic */ String getCardImageFromIssuer$default(IssuerNameEnum issuerNameEnum, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return getCardImageFromIssuer(issuerNameEnum, z);
    }

    private final Map<String, String> getCardImages(Map<String, ? extends CardContentResponse.CardContent> issuerMap) {
        CardContentResponse.CardContent cardContent;
        CardContentResponse.CardContentMedia media;
        CardContentResponse.CardContent cardContent2;
        CardContentResponse.CardContentMedia media2;
        CardContentResponse.CardContent cardContent3;
        CardContentResponse.CardContentMedia media3;
        CardContentResponse.CardContent cardContent4;
        CardContentResponse.CardContentMedia media4;
        CardContentResponse.CardContent cardContent5;
        CardContentResponse.CardContentMedia media5;
        CardContentResponse.CardContent cardContent6;
        CardContentResponse.CardContentMedia media6;
        CardContentResponse.CardContent cardContent7;
        CardContentResponse.CardContentMedia media7;
        CardContentResponse.CardContent cardContent8;
        CardContentResponse.CardContentMedia media8;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String m = null;
        String m2 = (issuerMap == null || (cardContent8 = issuerMap.get("amx")) == null || (media8 = cardContent8.getMedia()) == null) ? null : media8.getM();
        Intrinsics.checkNotNull(m2, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("amx", m2);
        String m3 = (issuerMap == null || (cardContent7 = issuerMap.get("cup")) == null || (media7 = cardContent7.getMedia()) == null) ? null : media7.getM();
        Intrinsics.checkNotNull(m3, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("cup", m3);
        String m4 = (issuerMap == null || (cardContent6 = issuerMap.get("din")) == null || (media6 = cardContent6.getMedia()) == null) ? null : media6.getM();
        Intrinsics.checkNotNull(m4, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("din", m4);
        String m5 = (issuerMap == null || (cardContent5 = issuerMap.get("dnn")) == null || (media5 = cardContent5.getMedia()) == null) ? null : media5.getM();
        Intrinsics.checkNotNull(m5, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("dnn", m5);
        String m6 = (issuerMap == null || (cardContent4 = issuerMap.get("dvis")) == null || (media4 = cardContent4.getMedia()) == null) ? null : media4.getM();
        Intrinsics.checkNotNull(m6, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("dvis", m6);
        String m7 = (issuerMap == null || (cardContent3 = issuerMap.get("jcb")) == null || (media3 = cardContent3.getMedia()) == null) ? null : media3.getM();
        Intrinsics.checkNotNull(m7, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("jcb", m7);
        String m8 = (issuerMap == null || (cardContent2 = issuerMap.get("mas")) == null || (media2 = cardContent2.getMedia()) == null) ? null : media2.getM();
        Intrinsics.checkNotNull(m8, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("mas", m8);
        if (issuerMap != null && (cardContent = issuerMap.get("vis")) != null && (media = cardContent.getMedia()) != null) {
            m = media.getM();
        }
        Intrinsics.checkNotNull(m, "null cannot be cast to non-null type kotlin.String");
        linkedHashMap.put("vis", m);
        return linkedHashMap;
    }
}
