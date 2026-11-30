package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005\u001a\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u001a\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0010\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0001\u001a\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u001a!\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0014\u001a\u000e\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001\u001a\u000e\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001\u001a\u000e\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0001\u001a\u000e\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0001\u001a \u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u001e\u001a\u00020\u0001*\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0014\u0010 \u001a\u0004\u0018\u00010!*\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\"\u001a\u00020\u0001*\u00020\u001f2\u0006\u0010\t\u001a\u00020\u0005\u001a\u0012\u0010#\u001a\u00020\u0001*\u00020\u001f2\u0006\u0010\t\u001a\u00020\u0005\u001a\u000e\u0010$\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u000e\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(\u001a\u0018\u0010)\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00050*2\u0006\u0010+\u001a\u00020\u0001\u001a\u0018\u0010,\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00050*2\u0006\u0010-\u001a\u00020\u0001\u001a\n\u0010.\u001a\u00020\b*\u00020\u0005\u001a\n\u0010/\u001a\u00020\b*\u000200\u001a\n\u00101\u001a\u00020\b*\u000200\u001a\u0012\u00102\u001a\u00020\b*\u0002032\u0006\u00104\u001a\u00020\b\u001a(\u00105\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050*2\b\b\u0002\u00107\u001a\u00020\bH\u0000\u001a\u0016\u00108\u001a\u00020\b*\u0002002\b\b\u0002\u00109\u001a\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"BLANK_STRING", "", "getCreditCardImageResource", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Ljava/lang/Integer;", "isCreditCard", "", "displayCard", "getRewardsCardIconUrl", "getGiftCardIconUrl", "getCreditCardImageUrlForSavedCard", "getCreditCardImageUrlForDvicCard", "cardIconName", "getCreditCardImageDescription", "getCreditCardIssuer", "issuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "isDisneyVisa", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;Ljava/lang/Boolean;)Ljava/lang/String;", "formatExpiryDate", "dateString", "formatExpiryDateCompact", "formatExpiryDateForceFourDigitYear", "expiryDate", "formatExpiryDateTwoDigitYear", "formatDate", "inputPattern", "outputPattern", "getCreditCardTokenizedNumber", "Landroid/view/View;", "getIssuerName", "", "getCreditCardTokenizedNumberWithExpirationDate", "getCreditCardTokenizedNumberWithExpirationDateContentDescription", "applyFlagsForProcessing", "", "formatPoints", "points", "", "isCardInList", "", "token", "isCardNicknameInList", "nickname", "isExpired", "cannotAddCCToWallet", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "cannotAddGCToWallet", "shouldHideSaveCheckbox", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "checked", "addUniqueCardToList", "list", "prepend", "needBackupCard", "isEmpty", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardHelper.kt\ncom/disney/wdpro/paymentsui/utils/CardHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1#2:282\n1761#3,3:283\n1761#3,3:286\n774#3:289\n865#3,2:290\n774#3:292\n865#3,2:293\n*S KotlinDebug\n*F\n+ 1 CardHelper.kt\ncom/disney/wdpro/paymentsui/utils/CardHelperKt\n*L\n216#1:283,3\n220#1:286,3\n228#1:289\n228#1:290,2\n234#1:292\n234#1:293,2\n*E\n"})
public final class CardHelperKt {

    @NotNull
    private static final String BLANK_STRING = "";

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

    public static final void addUniqueCardToList(@NotNull DisplayCard displayCard, @NotNull List<DisplayCard> list, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(displayCard, "card");
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DisplayCard) next).getDetails().getCardToken(), displayCard.getDetails().getCardToken()));
        DisplayCard displayCard2 = (DisplayCard) next;
        if (displayCard2 == null) {
            if (z) {
                list.add(0, displayCard);
                return;
            } else {
                list.add(displayCard);
                return;
            }
        }
        if (!z) {
            list.set(list.indexOf(displayCard2), displayCard);
        } else {
            list.remove(list.indexOf(displayCard2));
            list.add(0, displayCard);
        }
    }

    public static /* synthetic */ void addUniqueCardToList$default(DisplayCard displayCard, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        addUniqueCardToList(displayCard, list, z);
    }

    public static final void applyFlagsForProcessing(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "card");
        CardDetails details = displayCard.getDetails();
        details.setIssuer(displayCard.getIssuer());
        details.setCardDisplayNumber(displayCard.getDisplayNumber());
        if (displayCard.getDetails().isSaveToProfile()) {
            details.setWalletEdit(false);
            details.setSaveToProfile(true);
            details.setTerms(CardValidator.INSTANCE.getCurrentTermsObj());
        } else if (displayCard.isCardOnFile()) {
            details.setWalletEdit(true);
        }
    }

    public static final boolean cannotAddCCToWallet(@NotNull PaymentViewModel paymentViewModel) {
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

    public static final boolean cannotAddGCToWallet(@NotNull PaymentViewModel paymentViewModel) {
        int size;
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        List list = (List) paymentViewModel.getWalletCards().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DisplayCard) obj).getDetails().getType() == CardTypeEnum.GIFT_CARD) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return size >= CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftWalletLimit();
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

    @NotNull
    public static final String formatExpiryDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "dateString");
        return formatDate(str, "MMyy", "MM/yyyy");
    }

    @NotNull
    public static final String formatExpiryDateCompact(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "dateString");
        return formatDate(str, "MMyy", "MM/yy");
    }

    @NotNull
    public static final String formatExpiryDateForceFourDigitYear(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "expiryDate");
        return str.length() == 6 ? formatDate(str, "MMyyyy", "MM/yyyy") : formatExpiryDate(str);
    }

    @NotNull
    public static final String formatExpiryDateTwoDigitYear(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "expiryDate");
        return formatDate(str, "MMyyyy", "MMyy");
    }

    @NotNull
    public static final String formatPoints(double d) {
        String str = new DecimalFormat("0.##").format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public static final String getCreditCardImageDescription(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "card");
        IssuerNameEnum issuer = displayCard.getIssuer();
        switch (issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case 1:
                return "payment_credit_card_amex";
            case 2:
                return "payment_mastercard";
            case 3:
                return "payment_discover_card";
            case 4:
                return displayCard.isDisneyVisa() ? "payment_save_dvic_header" : "payment_visa_card";
            case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                return "payment_diners_club_card";
            case 6:
                return "payment_jcb_card";
            case 7:
                return "payment_credit_china_union_pay";
            default:
                return null;
        }
    }

    @Nullable
    public static final Integer getCreditCardImageResource(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "card");
        IssuerNameEnum issuer = displayCard.getIssuer();
        switch (issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case 1:
                return Integer.valueOf(com.disney.wdpro.d.amex_icon);
            case 2:
                return Integer.valueOf(com.disney.wdpro.d.mc_icon);
            case 3:
                return Integer.valueOf(com.disney.wdpro.d.discover_icon);
            case 4:
                return Integer.valueOf(displayCard.isDisneyVisa() ? com.disney.wdpro.d.disneyvisa_icon_new : com.disney.wdpro.d.visa_icon);
            case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                return Integer.valueOf(com.disney.wdpro.d.diners_icon);
            case 6:
                return Integer.valueOf(com.disney.wdpro.d.jcb_credit_card);
            case 7:
                return Integer.valueOf(com.disney.wdpro.d.credit_card_union);
            default:
                return null;
        }
    }

    @Nullable
    public static final String getCreditCardImageUrlForDvicCard(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "cardIconName");
        return CardValidator.INSTANCE.getIconImageforDvic(str, "m");
    }

    @Nullable
    public static final String getCreditCardImageUrlForSavedCard(@NotNull DisplayCard displayCard) {
        String lowerCase;
        String strName;
        String strName2;
        Intrinsics.checkNotNullParameter(displayCard, "card");
        IssuerNameEnum issuer = displayCard.getIssuer();
        Map<String, String> cardImages = CardValidator.INSTANCE.getCardImages("m");
        String lowerCase2 = null;
        if (issuer == null || (strName2 = issuer.name()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strName2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, PaymentsConstants.VIS)) {
            return displayCard.isDisneyVisa() ? cardImages.get(PaymentsConstants.DVIS) : cardImages.get(PaymentsConstants.VIS);
        }
        if (issuer != null && (strName = issuer.name()) != null) {
            lowerCase2 = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        return cardImages.get(lowerCase2);
    }

    @Nullable
    public static final String getCreditCardIssuer(@Nullable IssuerNameEnum issuerNameEnum, @Nullable Boolean bool) {
        switch (issuerNameEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuerNameEnum.ordinal()]) {
            case 1:
                return "payment_credit_card_amex";
            case 2:
                return "payment_mastercard";
            case 3:
                return "payment_discover_card";
            case 4:
                return Intrinsics.areEqual(bool, Boolean.TRUE) ? "payment_save_dvic_header" : "payment_visa_card";
            case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                return "payment_diners_club_card";
            case 6:
                return "payment_jcb_card";
            case 7:
                return "payment_credit_china_union_pay";
            default:
                return null;
        }
    }

    @NotNull
    public static final String getCreditCardTokenizedNumber(@NotNull View view, @NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return PaymentCopyTextKt.paymentCopy(context, "payment_token_credit_card_prefix") + " " + StringsKt.takeLast(displayCard.getDisplayNumber(), 4);
    }

    @NotNull
    public static final String getCreditCardTokenizedNumberWithExpirationDate(@NotNull View view, @NotNull DisplayCard displayCard) {
        String expiryDate;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String creditCardTokenizedNumber = getCreditCardTokenizedNumber(view, displayCard);
        String exprDate = displayCard.getDetails().getExprDate();
        if (exprDate == null || (expiryDate = formatExpiryDate(exprDate)) == null) {
            expiryDate = "";
        }
        return PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_tokenized_number_plus_expiry_date", creditCardTokenizedNumber, expiryDate);
    }

    @NotNull
    public static final String getCreditCardTokenizedNumberWithExpirationDateContentDescription(@NotNull View view, @NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dVar.f(PaymentCopyTextKt.paymentCopy(context, "payment_ending_in"));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(displayCard.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String strReplace = new Regex("[0-9](?!$)").replace(str, "$0 ");
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        dVar.f(StringsKt.replace$default(strReplace, "0", PaymentCopyTextKt.paymentCopy(context2, "payment_zero"), false, 4, (Object) null));
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        dVar.f(PaymentCopyTextKt.paymentCopy(context3, "payment_accessibility_expiration"));
        String exprDate = displayCard.getDetails().getExprDate();
        dVar.f(exprDate != null ? formatExpiryDate(exprDate) : null);
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "with(...)");
        return string;
    }

    @Nullable
    public static final String getGiftCardIconUrl() {
        return CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.GC);
    }

    @Nullable
    public static final CharSequence getIssuerName(@NotNull View view, @NotNull DisplayCard displayCard) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        String creditCardImageDescription = getCreditCardImageDescription(displayCard);
        if (creditCardImageDescription == null) {
            return "";
        }
        if (Intrinsics.areEqual(creditCardImageDescription, "payment_save_dvic_header")) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            strReplace$default = PaymentCopyTextKt.paymentCopyAsHtml(context, creditCardImageDescription, new Object[0]);
        } else {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strPaymentCopy = PaymentCopyTextKt.paymentCopy(context2, creditCardImageDescription);
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            strReplace$default = StringsKt.replace$default(strPaymentCopy, PaymentCopyTextKt.paymentCopy(context3, "payment_card_prefix_with_whitespace"), "", false, 4, (Object) null);
        }
        return strReplace$default != null ? strReplace$default : "";
    }

    @Nullable
    public static final String getRewardsCardIconUrl() {
        return CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD");
    }

    public static final boolean isCardInList(@NotNull List<DisplayCard> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "token");
        List<DisplayCard> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().getCardToken(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isCardNicknameInList(@NotNull List<DisplayCard> list, @NotNull String str) {
        String lowerCase;
        String nickname;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "nickname");
        List<DisplayCard> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            CardDetails details = ((DisplayCard) it.next()).getDetails();
            if (details == null || (nickname = details.getNickname()) == null) {
                lowerCase = null;
            } else {
                lowerCase = nickname.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String lowerCase2 = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isCreditCard(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        return (displayCard.getIssuer() == null || displayCard.getIssuer() == IssuerNameEnum.SV || displayCard.getIssuer() == IssuerNameEnum.GC) ? false : true;
    }

    public static final boolean isExpired(@NotNull DisplayCard displayCard) {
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

    public static final boolean needBackupCard(@NotNull PaymentViewModel paymentViewModel, boolean z) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<this>");
        if (paymentViewModel.getCreditCards().isEmpty() == z && DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel.getStoredValueCards(), IssuerNameEnum.SV) > 0 && CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
            return true;
        }
        return DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel.getStoredValueCards(), IssuerNameEnum.GC) > 0 && CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired();
    }

    public static /* synthetic */ boolean needBackupCard$default(PaymentViewModel paymentViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return needBackupCard(paymentViewModel, z);
    }

    public static final boolean shouldHideSaveCheckbox(@NotNull CreditCardEntryViewModel creditCardEntryViewModel, boolean z) {
        Intrinsics.checkNotNullParameter(creditCardEntryViewModel, "<this>");
        if (!creditCardEntryViewModel.getShowSaveCardOption() || !z) {
            return true;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
            return creditCardEntryViewModel.getCardOnFile() || cardValidator.getFinancialSettingsHelper().getCreditWalletLimit() == 0;
        }
        return false;
    }
}
