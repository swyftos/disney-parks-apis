package com.disney.wdpro.service.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.common.base.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CreditCardUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils;", "", "<init>", "()V", "", "year", "ensureTwoDigitYear", "(Ljava/lang/String;)Ljava/lang/String;", "cardNumber", "", "isCardMasked", "(Ljava/lang/String;)Z", "BrandName", "CreditCardType", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@SourceDebugExtension({"SMAP\nCreditCardUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardUtils.kt\ncom/disney/wdpro/service/util/CreditCardUtils\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,364:1\n107#2:365\n79#2,22:366\n107#2:388\n79#2,22:389\n*S KotlinDebug\n*F\n+ 1 CreditCardUtils.kt\ncom/disney/wdpro/service/util/CreditCardUtils\n*L\n143#1:365\n143#1:366,22\n169#1:388\n169#1:389,22\n*E\n"})
public final class CreditCardUtils {
    public static final CreditCardUtils INSTANCE = new CreditCardUtils();

    private CreditCardUtils() {
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    public static final String ensureTwoDigitYear(String year) {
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
        Preconditions.checkArgument(string.length() > 0, "empty year", new Object[0]);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy", Locale.US);
        Calendar calendar = Calendar.getInstance();
        calendar.set(Integer.parseInt(string), 0, 1);
        String str = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "sdf.format(calendar.time)");
        return str;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    public static final boolean isCardMasked(String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        return new Regex("^[^0-9]+(\\d+)").matches(cardNumber);
    }

    /* JADX INFO: compiled from: CreditCardUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$BrandName;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getValue", "Companion", "GENERIC", "DISNEY", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    public enum BrandName {
        GENERIC("GENERIC"),
        DISNEY("DISNEY");

        private final String value;

        BrandName(String str) {
            this.value = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: CreditCardUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "", "", "shortName", "fullName", "numRegexPattern", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getShortName", "()Ljava/lang/String;", "getFullName", "getNumRegexPattern", "Companion", "VISA", "VISA_DISNEY", "MASTERCARD", "DISCOVER", "AMERICAN_EXPRESS", "DINERS_CLUB", "JCB", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
    public enum CreditCardType {
        VISA("VI", "Visa", "^4[0-9]{12}(?:[0-9]{3})?$"),
        VISA_DISNEY("VI", "Visa", "^(?:434769|426690)[0-9]{7}(?:[0-9]{3})?$"),
        MASTERCARD("MC", "Master Card", "^[2,5][1-5][0-9]{14}$"),
        DISCOVER("DS", "Discover", "^6(?:011|5[0-9]{2}|4[0-9]{2}|2[0-9]{2})[0-9]{12}$"),
        AMERICAN_EXPRESS("AX", "American Express", "^3[47][0-9]{13}$"),
        DINERS_CLUB("DC", "Diners Club", "^3(?:0[0-5]|[68][0-9])[0-9]{11}$"),
        JCB("JCB", "JCB", "^(?:2131|1800|35\\d{3})\\d{11}$");


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String fullName;
        private final String numRegexPattern;
        private final String shortName;

        CreditCardType(String str, String str2, String str3) {
            this.shortName = str;
            this.fullName = str2;
            this.numRegexPattern = str3;
        }

        public final String getShortName() {
            return this.shortName;
        }

        public final String getFullName() {
            return this.fullName;
        }

        /* JADX INFO: compiled from: CreditCardUtils.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType$Companion;", "", "<init>", "()V", "", "shortName", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "getFromShortName", "(Ljava/lang/String;)Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "fullName", "getFromName", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            public final CreditCardType getFromShortName(String shortName) {
                for (CreditCardType creditCardType : CreditCardType.values()) {
                    if (StringsKt.equals(creditCardType.getShortName(), shortName, true)) {
                        return creditCardType;
                    }
                }
                return null;
            }

            @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
            @JvmStatic
            public final CreditCardType getFromName(String fullName) {
                for (CreditCardType creditCardType : CreditCardType.values()) {
                    if (StringsKt.equals(creditCardType.getFullName(), fullName, true)) {
                        return creditCardType;
                    }
                }
                return null;
            }
        }
    }
}
