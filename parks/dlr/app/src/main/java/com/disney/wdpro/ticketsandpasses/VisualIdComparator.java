package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \r2\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/VisualIdComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "<init>", "()V", "compare", "", "entitlementOne", "entitlementTwo", "getLastFourDigits", "", TicketsAndPassesConstants.KEY_ID, "Companion", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class VisualIdComparator implements Comparator<Entitlement> {
    private static final int LAST_FOUR_DIGITS = 4;

    private final String getLastFourDigits(String id) {
        if (id != null) {
            return StringsKt.takeLast(id, LAST_FOUR_DIGITS);
        }
        return null;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        String lastFourDigits = getLastFourDigits(entitlementOne.getEntitlementId());
        String lastFourDigits2 = getLastFourDigits(entitlementTwo.getEntitlementId());
        if ((lastFourDigits == null || StringsKt.isBlank(lastFourDigits)) && (lastFourDigits2 == null || StringsKt.isBlank(lastFourDigits2))) {
            return 0;
        }
        if (lastFourDigits == null || StringsKt.isBlank(lastFourDigits)) {
            return 1;
        }
        if (lastFourDigits2 == null || StringsKt.isBlank(lastFourDigits2)) {
            return -1;
        }
        Integer intOrNull = StringsKt.toIntOrNull(lastFourDigits);
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        Integer intOrNull2 = StringsKt.toIntOrNull(lastFourDigits2);
        int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
        if (iIntValue == iIntValue2) {
            return 0;
        }
        return iIntValue > iIntValue2 ? -1 : 1;
    }
}
