package com.disney.wdpro.paymentsui.constants;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "HYPERION", PaymentsConstants.ONE_CLICK_ENUM, "SHOP_DISNEY", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PaymentDisplayType implements Serializable {
    HYPERION,
    ONE_CLICK,
    SHOP_DISNEY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<PaymentDisplayType> getEntries() {
        return $ENTRIES;
    }
}
