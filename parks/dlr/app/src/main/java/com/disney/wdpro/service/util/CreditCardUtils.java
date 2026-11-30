package com.disney.wdpro.service.util;

import com.disney.wdpro.secommerce.util.RecyclerViewConstants;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.s;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002,-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0005H\u0007J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0005H\u0007J\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016H\u0007J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0007J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0007J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u0005H\u0007J\u001a\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils;", "", "<init>", "()V", "VISA_REGEX_PATTERN", "", "VISA_DISNEY_REGEX_PATTERN", "MASTERCARD_REGEX_PATTERN", "AMEX_REGEX_PATTERN", "DINERS_CLUB_REGEX_PATTERN", "DISCOVER_REGEX_PATTERN", "JCB_REGEX_PATTERN", "NOT_MASKED_CARD_REGEX", "VISA_NAME", "MASTERCARD_NAME", "AMEX_NAME", "DINERS_CLUB_NAME", "DISCOVER_NAME", "JCB_NAME", "CENTURY_FIRST_TWO_DIGITS", "EXPIRATION_DATE_FORMAT", "CALENDAR_MONTH_ADJUSTMENT_CONSTANT", "", "getTypeByNumber", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "ccNumber", "validateNumber", "", "checkNumber", "digits", "", "isCvvValid", "type", "cvvString", "validateExpMonthYear", "monthOneBased", "year", "ensureFourDigitYear", "ensureTwoDigitYear", "isCardMasked", "cardNumber", "formatExpirationDateToString", "expirationMonth", "expirationYear", "BrandName", "CreditCardType", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardUtils.kt\ncom/disney/wdpro/service/util/CreditCardUtils\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,363:1\n106#2:364\n78#2,22:365\n106#2:387\n78#2,22:388\n*S KotlinDebug\n*F\n+ 1 CreditCardUtils.kt\ncom/disney/wdpro/service/util/CreditCardUtils\n*L\n142#1:364\n142#1:365,22\n168#1:387\n168#1:388,22\n*E\n"})
public final class CreditCardUtils {

    @NotNull
    private static final String AMEX_NAME = "American Express";

    @NotNull
    private static final String AMEX_REGEX_PATTERN = "^3[47][0-9]{13}$";
    private static final int CALENDAR_MONTH_ADJUSTMENT_CONSTANT = 1;

    @NotNull
    private static final String CENTURY_FIRST_TWO_DIGITS = "20";

    @NotNull
    private static final String DINERS_CLUB_NAME = "Diners Club";

    @NotNull
    private static final String DINERS_CLUB_REGEX_PATTERN = "^3(?:0[0-5]|[68][0-9])[0-9]{11}$";

    @NotNull
    private static final String DISCOVER_NAME = "Discover";

    @NotNull
    private static final String DISCOVER_REGEX_PATTERN = "^6(?:011|5[0-9]{2}|4[0-9]{2}|2[0-9]{2})[0-9]{12}$";

    @NotNull
    private static final String EXPIRATION_DATE_FORMAT = "MMMM yyyy";

    @NotNull
    public static final CreditCardUtils INSTANCE = new CreditCardUtils();

    @NotNull
    private static final String JCB_NAME = "JCB";

    @NotNull
    private static final String JCB_REGEX_PATTERN = "^(?:2131|1800|35\\d{3})\\d{11}$";

    @NotNull
    private static final String MASTERCARD_NAME = "Master Card";

    @NotNull
    private static final String MASTERCARD_REGEX_PATTERN = "^[2,5][1-5][0-9]{14}$";

    @NotNull
    private static final String NOT_MASKED_CARD_REGEX = "^[^0-9]+(\\d+)";

    @NotNull
    private static final String VISA_DISNEY_REGEX_PATTERN = "^(?:434769|426690)[0-9]{7}(?:[0-9]{3})?$";

    @NotNull
    private static final String VISA_NAME = "Visa";

    @NotNull
    private static final String VISA_REGEX_PATTERN = "^4[0-9]{12}(?:[0-9]{3})?$";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "", Constants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "GENERIC", "DISNEY", "toString", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    public enum BrandName {
        GENERIC("GENERIC"),
        DISNEY("DISNEY");


        @NotNull
        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName$Companion;", "", "<init>", "()V", "getBrandNameFromCCType", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "type", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            @NotNull
            public final BrandName getBrandNameFromCCType(@Nullable CreditCardType type) {
                return (type == null || type != CreditCardType.VISA_DISNEY) ? BrandName.GENERIC : BrandName.DISNEY;
            }

            private Companion() {
            }
        }

        BrandName(String str) {
            this.value = str;
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public static final BrandName getBrandNameFromCCType(@Nullable CreditCardType creditCardType) {
            return INSTANCE.getBrandNameFromCCType(creditCardType);
        }

        @NotNull
        public static EnumEntries<BrandName> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "", "shortName", "", "fullName", "numRegexPattern", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getShortName", "()Ljava/lang/String;", "getFullName", "getNumRegexPattern", "VISA", "VISA_DISNEY", "MASTERCARD", "DISCOVER", "AMERICAN_EXPRESS", "DINERS_CLUB", CreditCardUtils.JCB_NAME, "getName", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    public enum CreditCardType {
        VISA("VI", CreditCardUtils.VISA_NAME, CreditCardUtils.VISA_REGEX_PATTERN),
        VISA_DISNEY("VI", CreditCardUtils.VISA_NAME, CreditCardUtils.VISA_DISNEY_REGEX_PATTERN),
        MASTERCARD("MC", CreditCardUtils.MASTERCARD_NAME, CreditCardUtils.MASTERCARD_REGEX_PATTERN),
        DISCOVER("DS", CreditCardUtils.DISCOVER_NAME, CreditCardUtils.DISCOVER_REGEX_PATTERN),
        AMERICAN_EXPRESS("AX", CreditCardUtils.AMEX_NAME, CreditCardUtils.AMEX_REGEX_PATTERN),
        DINERS_CLUB("DC", CreditCardUtils.DINERS_CLUB_NAME, CreditCardUtils.DINERS_CLUB_REGEX_PATTERN),
        JCB(CreditCardUtils.JCB_NAME, CreditCardUtils.JCB_NAME, CreditCardUtils.JCB_REGEX_PATTERN);


        @NotNull
        private final String fullName;

        @NotNull
        private final String numRegexPattern;

        @NotNull
        private final String shortName;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u001e\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType$Companion;", "", "<init>", "()V", "getFromShortName", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "shortName", "", "getFromName", "fullName", "getTypeFromCard", "card", "Lcom/disney/wdpro/service/model/Card;", "cardType", "cardBrandName", "Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "isDisneyVisaCard", "", "getNameByShortName", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            @Nullable
            public final CreditCardType getFromName(@Nullable String fullName) {
                for (CreditCardType creditCardType : CreditCardType.values()) {
                    if (StringsKt.equals(creditCardType.getFullName(), fullName, true)) {
                        return creditCardType;
                    }
                }
                return null;
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            @Nullable
            public final CreditCardType getFromShortName(@Nullable String shortName) {
                for (CreditCardType creditCardType : CreditCardType.values()) {
                    if (StringsKt.equals(creditCardType.getShortName(), shortName, true)) {
                        return creditCardType;
                    }
                }
                return null;
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            @Nullable
            public final String getNameByShortName(@Nullable String shortName) {
                for (CreditCardType creditCardType : CreditCardType.values()) {
                    if (StringsKt.equals(creditCardType.getShortName(), shortName, true)) {
                        return creditCardType.getFullName();
                    }
                }
                return null;
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            @Nullable
            public final CreditCardType getTypeFromCard(@NotNull Card card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return getTypeFromCard(card.getCardType(), card.getBrandName());
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            public final boolean isDisneyVisaCard(@NotNull Card card) {
                Intrinsics.checkNotNullParameter(card, "card");
                CreditCardType fromShortName = getFromShortName(card.getCardType());
                if (fromShortName == null) {
                    fromShortName = getFromName(card.getCardType());
                }
                return CreditCardType.VISA == fromShortName && BrandName.DISNEY == card.getBrandName();
            }

            private Companion() {
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            @Nullable
            public final CreditCardType getTypeFromCard(@Nullable String cardType, @Nullable BrandName cardBrandName) {
                CreditCardType fromShortName = getFromShortName(cardType);
                if (fromShortName == null) {
                    fromShortName = getFromName(cardType);
                }
                return (CreditCardType.VISA == fromShortName && BrandName.DISNEY == cardBrandName) ? CreditCardType.VISA_DISNEY : fromShortName;
            }
        }

        CreditCardType(String str, String str2, String str3) {
            this.shortName = str;
            this.fullName = str2;
            this.numRegexPattern = str3;
        }

        @NotNull
        public static EnumEntries<CreditCardType> getEntries() {
            return $ENTRIES;
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @Nullable
        public static final CreditCardType getFromName(@Nullable String str) {
            return INSTANCE.getFromName(str);
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @Nullable
        public static final CreditCardType getFromShortName(@Nullable String str) {
            return INSTANCE.getFromShortName(str);
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @Nullable
        public static final String getNameByShortName(@Nullable String str) {
            return INSTANCE.getNameByShortName(str);
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @Nullable
        public static final CreditCardType getTypeFromCard(@NotNull Card card) {
            return INSTANCE.getTypeFromCard(card);
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        public static final boolean isDisneyVisaCard(@NotNull Card card) {
            return INSTANCE.isDisneyVisaCard(card);
        }

        @NotNull
        public final String getFullName() {
            return this.fullName;
        }

        @NotNull
        public final String getName() {
            return this.fullName;
        }

        @NotNull
        public final String getNumRegexPattern() {
            return this.numRegexPattern;
        }

        @NotNull
        public final String getShortName() {
            return this.shortName;
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @Nullable
        public static final CreditCardType getTypeFromCard(@Nullable String str, @Nullable BrandName brandName) {
            return INSTANCE.getTypeFromCard(str, brandName);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreditCardType.values().length];
            try {
                iArr[CreditCardType.VISA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreditCardType.VISA_DISNEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreditCardType.MASTERCARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreditCardType.DISCOVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreditCardType.DINERS_CLUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CreditCardType.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CreditCardType.AMERICAN_EXPRESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CreditCardUtils() {
    }

    private final boolean checkNumber(int[] digits) {
        int length = digits.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = digits[(length - i2) - 1];
            if (i2 % 2 == 1) {
                i3 *= 2;
            }
            if (i3 > 9) {
                i3 -= 9;
            }
            i += i3;
        }
        return i % 10 == 0;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final String ensureFourDigitYear(@NotNull String year) {
        Intrinsics.checkNotNullParameter(year, "year");
        int length = year.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(year.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = year.subSequence(i, length + 1).toString();
        s.p(string.length() > 0, "empty year", new Object[0]);
        return string.length() < 4 ? String.valueOf(Integer.parseInt(string) + 2000) : string;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final String ensureTwoDigitYear(@NotNull String year) {
        Intrinsics.checkNotNullParameter(year, "year");
        int length = year.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(year.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = year.subSequence(i, length + 1).toString();
        s.p(string.length() > 0, "empty year", new Object[0]);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", Locale.US);
        Calendar calendar = Calendar.getInstance();
        calendar.set(Integer.parseInt(string), 0, 1);
        String str = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final String formatExpirationDateToString(@Nullable String expirationMonth, @NotNull String expirationYear) {
        Intrinsics.checkNotNullParameter(expirationYear, "expirationYear");
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, Integer.valueOf(expirationMonth).intValue() - 1);
        Integer numValueOf = Integer.valueOf(CENTURY_FIRST_TWO_DIGITS + expirationYear);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        calendar.set(1, numValueOf.intValue());
        String str = new SimpleDateFormat("MMMM yyyy", Locale.US).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @Nullable
    public static final CreditCardType getTypeByNumber(@Nullable String ccNumber) {
        if (ccNumber != null && ccNumber.length() != 0) {
            String strReplace = new Regex("\\D").replace(ccNumber, "");
            for (CreditCardType creditCardType : CreditCardType.values()) {
                if (new Regex(creditCardType.getNumRegexPattern()).matches(strReplace)) {
                    return new Regex(VISA_DISNEY_REGEX_PATTERN).matches(strReplace) ? CreditCardType.VISA_DISNEY : creditCardType;
                }
            }
        }
        return null;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    public static final boolean isCardMasked(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new Regex(NOT_MASKED_CARD_REGEX).matches(cardNumber);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    public static final boolean isCvvValid(@NotNull CreditCardType type, @NotNull String cvvString) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cvvString, "cvvString");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case RecyclerViewConstants.IMPORTANT_DETAILS_ITEM /* 6 */:
                return cvvString.length() == 3;
            case RecyclerViewConstants.CALENDAR_ITEM /* 7 */:
                return cvvString.length() == 4;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    public static final boolean validateExpMonthYear(int monthOneBased, int year) {
        if (monthOneBased >= 1 && monthOneBased <= 12) {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(1);
            int i2 = calendar.get(2) + 1;
            if (year > i) {
                return true;
            }
            if (year == i && monthOneBased >= i2) {
                return true;
            }
        }
        return false;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    public static final boolean validateNumber(@NotNull String ccNumber) {
        Intrinsics.checkNotNullParameter(ccNumber, "ccNumber");
        if (getTypeByNumber(ccNumber) == null) {
            return false;
        }
        char[] charArray = ccNumber.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        int[] iArr = new int[charArray.length];
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = Character.getNumericValue(charArray[i]);
        }
        return INSTANCE.checkNumber(iArr);
    }
}
