package com.disney.wdpro.paymentsui.utils;

import android.content.res.Resources;
import android.view.View;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CardHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\n\u001a'\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u00020\u0000*\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010!\u001a\u00020\u0000*\u00020\u001a2\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u001c\u001a\u0019\u0010\"\u001a\u00020\u0000*\u00020\u001a2\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u001c\u001a\u0015\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010,\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\u00040*2\u0006\u0010+\u001a\u00020\u0000¢\u0006\u0004\b,\u0010-\u001a\u0011\u0010.\u001a\u00020\u0010*\u00020\u0004¢\u0006\u0004\b.\u0010/\u001a\u0011\u00101\u001a\u00020\u0010*\u000200¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"", "getRewardsCardIconUrl", "()Ljava/lang/String;", "getGiftCardIconUrl", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "getCreditCardImageUrlForSavedCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Ljava/lang/String;", "cardIconName", "getCreditCardImageUrlForDvicCard", "(Ljava/lang/String;)Ljava/lang/String;", "", "getCreditCardImageDescription", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Ljava/lang/Integer;", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "", "isDisneyVisa", "getCreditCardIssuer", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Ljava/lang/Boolean;)Ljava/lang/Integer;", "dateString", "formatExpiryDateCompact", "inputPattern", "outputPattern", "formatDate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/View;", "getCreditCardTokenizedNumber", "(Landroid/view/View;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Ljava/lang/String;", "", "getIssuerName", "(Landroid/view/View;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Ljava/lang/CharSequence;", "displayCard", "getCreditCardTokenizedNumberWithExpirationDate", "getCreditCardTokenizedNumberWithExpirationDateContentDescription", "", "applyFlagsForProcessing", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "points", "formatPoints", "(D)Ljava/lang/String;", "", "token", "isCardInList", "(Ljava/util/List;Ljava/lang/String;)Z", "isExpired", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "cannotAddCCToWallet", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;)Z", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CardHelperKt {

    /* JADX INFO: compiled from: CardHelper.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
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
                iArr[IssuerNameEnum.VIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IssuerNameEnum.DIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IssuerNameEnum.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IssuerNameEnum.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getRewardsCardIconUrl() {
        return CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD");
    }

    public static final String getGiftCardIconUrl() {
        return CardValidator.INSTANCE.getCardImages("m").get("GIFT_CARD");
    }

    public static final String getCreditCardImageUrlForSavedCard(DisplayCard card) {
        String lowerCase;
        String strName;
        String strName2;
        Intrinsics.checkNotNullParameter(card, "card");
        IssuerNameEnum issuer = card.getIssuer();
        Map<String, String> cardImages = CardValidator.INSTANCE.getCardImages("m");
        String lowerCase2 = null;
        if (issuer == null || (strName2 = issuer.name()) == null) {
            lowerCase = null;
        } else {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            lowerCase = strName2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        }
        if (Intrinsics.areEqual(lowerCase, "vis")) {
            return card.getIsDisneyVisa() ? cardImages.get("dvis") : cardImages.get("visBrand");
        }
        if (issuer != null && (strName = issuer.name()) != null) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
            lowerCase2 = strName.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        }
        return cardImages.get(lowerCase2);
    }

    public static final String getCreditCardImageUrlForDvicCard(String cardIconName) {
        Intrinsics.checkNotNullParameter(cardIconName, "cardIconName");
        return CardValidator.INSTANCE.getIconImageforDvic(cardIconName, "m");
    }

    public static final Integer getCreditCardImageDescription(DisplayCard card) {
        int i;
        Intrinsics.checkNotNullParameter(card, "card");
        IssuerNameEnum issuer = card.getIssuer();
        switch (issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case 1:
                return Integer.valueOf(R.string.payment_credit_card_amex);
            case 2:
                return Integer.valueOf(R.string.payment_mastercard);
            case 3:
                return Integer.valueOf(R.string.payment_discover_card);
            case 4:
                if (card.getIsDisneyVisa()) {
                    i = R.string.payment_save_dvic_header;
                } else {
                    i = R.string.payment_visa_card;
                }
                return Integer.valueOf(i);
            case 5:
                return Integer.valueOf(R.string.payment_diners_club_card);
            case 6:
                return Integer.valueOf(R.string.payment_jcb_card);
            case 7:
                return Integer.valueOf(R.string.payment_credit_china_union_pay);
            default:
                return null;
        }
    }

    public static final Integer getCreditCardIssuer(IssuerNameEnum issuerNameEnum, Boolean bool) {
        int i;
        switch (issuerNameEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuerNameEnum.ordinal()]) {
            case 1:
                return Integer.valueOf(R.string.payment_credit_card_amex);
            case 2:
                return Integer.valueOf(R.string.payment_mastercard);
            case 3:
                return Integer.valueOf(R.string.payment_discover_card);
            case 4:
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    i = R.string.payment_save_dvic_header;
                } else {
                    i = R.string.payment_visa_card;
                }
                return Integer.valueOf(i);
            case 5:
                return Integer.valueOf(R.string.payment_diners_club_card);
            case 6:
                return Integer.valueOf(R.string.payment_jcb_card);
            case 7:
                return Integer.valueOf(R.string.payment_credit_china_union_pay);
            default:
                return null;
        }
    }

    public static final String formatExpiryDateCompact(String dateString) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        return formatDate(dateString, "MMyy", "MM/yy");
    }

    private static final String formatDate(String str, String str2, String str3) {
        try {
            Date date = new SimpleDateFormat(str2, Locale.getDefault()).parse(str);
            String str4 = date != null ? new SimpleDateFormat(str3, Locale.getDefault()).format(date) : null;
            return str4 == null ? "" : str4;
        } catch (ParseException unused) {
            return "";
        }
    }

    public static final String getCreditCardTokenizedNumber(View view, DisplayCard card) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(card, "card");
        return view.getResources().getString(R.string.payment_token_credit_card_prefix) + ' ' + StringsKt.takeLast(card.getDisplayNumber(), 4);
    }

    public static final CharSequence getIssuerName(View view, DisplayCard card) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(card, "card");
        Integer creditCardImageDescription = getCreditCardImageDescription(card);
        if (creditCardImageDescription != null) {
            String string = view.getResources().getString(creditCardImageDescription.intValue());
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(it)");
            String string2 = view.getResources().getString(R.string.payment_card_prefix_with_whitespace);
            Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…d_prefix_with_whitespace)");
            strReplace$default = StringsKt.replace$default(string, string2, "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return strReplace$default == null ? "" : strReplace$default;
    }

    public static final String getCreditCardTokenizedNumberWithExpirationDate(View view, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Resources resources = view.getResources();
        int i = R.string.payment_item_wallet_card_tokenized_number_plus_expiry_date;
        String creditCardTokenizedNumber = getCreditCardTokenizedNumber(view, displayCard);
        String exprDate = displayCard.getDetails().getExprDate();
        String string = resources.getString(i, creditCardTokenizedNumber, exprDate != null ? formatExpiryDateCompact(exprDate) : null);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…tExpiryDateCompact(it) })");
        return string;
    }

    public static final String getCreditCardTokenizedNumberWithExpirationDateContentDescription(View view, DisplayCard displayCard) {
        String expiryDateCompact;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
        contentDescriptionBuilder.append(view.getResources().getString(R.string.payment_ending_in));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(displayCard.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        String strReplace = new Regex("[0-9](?!$)").replace(str, "$0 ");
        String string = view.getContext().getString(R.string.payment_zero);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.payment_zero)");
        contentDescriptionBuilder.append(StringsKt.replace$default(strReplace, "0", string, false, 4, (Object) null));
        contentDescriptionBuilder.append(view.getResources().getString(R.string.payment_accessibility_expiration));
        String exprDate = displayCard.getDetails().getExprDate();
        if (exprDate != null) {
            Intrinsics.checkNotNullExpressionValue(exprDate, "exprDate");
            expiryDateCompact = formatExpiryDateCompact(exprDate);
        } else {
            expiryDateCompact = null;
        }
        contentDescriptionBuilder.append(expiryDateCompact);
        String string2 = contentDescriptionBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "with(ContentDescriptionB…\n        toString()\n    }");
        return string2;
    }

    public static final void applyFlagsForProcessing(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        CardDetails details = card.getDetails();
        details.setIssuer(card.getIssuer());
        details.setCardDisplayNumber(card.getDisplayNumber());
        if (card.getDetails().isSaveToProfile()) {
            details.setWalletEdit(false);
            details.setSaveToProfile(true);
        } else if (card.getIsCardOnFile()) {
            details.setWalletEdit(true);
        }
    }

    public static final String formatPoints(double d) {
        String str = new DecimalFormat("0.##").format(d);
        Intrinsics.checkNotNullExpressionValue(str, "DecimalFormat(\"0.##\").format(points)");
        return str;
    }

    public static final boolean isCardInList(List<DisplayCard> list, String token) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(token, "token");
        List<DisplayCard> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().getCardToken(), token)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isExpired(DisplayCard displayCard) {
        String strTake;
        String exprDate;
        String strTakeLast;
        String exprDate2;
        Intrinsics.checkNotNullParameter(displayCard, "<this>");
        CardValidator cardValidator = CardValidator.INSTANCE;
        CardDetails details = displayCard.getDetails();
        String str = "00";
        if (details == null || (exprDate2 = details.getExprDate()) == null || (strTake = StringsKt.take(exprDate2, 2)) == null) {
            strTake = "00";
        }
        CardDetails details2 = displayCard.getDetails();
        if (details2 != null && (exprDate = details2.getExprDate()) != null && (strTakeLast = StringsKt.takeLast(exprDate, 2)) != null) {
            str = strTakeLast;
        }
        return !cardValidator.validateExpirationDate(strTake, str);
    }

    public static final boolean cannotAddCCToWallet(PaymentViewModel paymentViewModel) {
        int size;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        List list = (List) paymentViewModel.getWalletCards().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DisplayCard) obj).getDetails().getType() == CardTypeEnum.CREDIT_CARD) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return size >= CardValidator.INSTANCE.getFinancialSettingsHelper().getCreditWalletLimit();
    }
}
