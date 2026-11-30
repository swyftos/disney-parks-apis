package com.disney.wdpro.profile_ui.utils;

import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.service.util.CreditCardUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/CreditCardLogos;", "", "iconResId", "", "<init>", "(Ljava/lang/String;II)V", "getIconResId", "()I", "VISA", "VISA_DISNEY", "VISA_DISNEY_NEW_ICON", "MASTERCARD", "DISCOVER", "AMERICAN_EXPRESS", "DINERS_CLUB", "JCB", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum CreditCardLogos {
    VISA(R.drawable.visa_icon),
    VISA_DISNEY(R.drawable.disneyvisa_icon),
    VISA_DISNEY_NEW_ICON(R.drawable.disneyvisa_icon_new),
    MASTERCARD(R.drawable.mc_icon),
    DISCOVER(R.drawable.discover_icon),
    AMERICAN_EXPRESS(R.drawable.amex_icon),
    DINERS_CLUB(R.drawable.diners_icon),
    JCB(R.drawable.jcb_icon);

    private final int iconResId;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/CreditCardLogos$Companion;", "", "<init>", "()V", "getFromCreditCardType", "Lcom/disney/wdpro/profile_ui/utils/CreditCardLogos;", "type", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "isNewDisneyVisaLogoEnabled", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final CreditCardLogos getFromCreditCardType(@NotNull CreditCardUtils.CreditCardType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return CreditCardLogos.valueOf(type.name());
        }

        private Companion() {
        }

        @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
        @JvmStatic
        @NotNull
        public final CreditCardLogos getFromCreditCardType(@NotNull CreditCardUtils.CreditCardType type, boolean isNewDisneyVisaLogoEnabled) {
            Intrinsics.checkNotNullParameter(type, "type");
            CreditCardLogos fromCreditCardType = getFromCreditCardType(type);
            return (isNewDisneyVisaLogoEnabled && fromCreditCardType == CreditCardLogos.VISA_DISNEY) ? CreditCardLogos.VISA_DISNEY_NEW_ICON : fromCreditCardType;
        }
    }

    CreditCardLogos(int i) {
        this.iconResId = i;
    }

    @NotNull
    public static EnumEntries<CreditCardLogos> getEntries() {
        return $ENTRIES;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final CreditCardLogos getFromCreditCardType(@NotNull CreditCardUtils.CreditCardType creditCardType) {
        return INSTANCE.getFromCreditCardType(creditCardType);
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    @Deprecated(message = "This function should no longer be used, since payment method functionality has moved to Wallet UI.")
    @JvmStatic
    @NotNull
    public static final CreditCardLogos getFromCreditCardType(@NotNull CreditCardUtils.CreditCardType creditCardType, boolean z) {
        return INSTANCE.getFromCreditCardType(creditCardType, z);
    }
}
