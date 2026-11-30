package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/FirstNameComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "<init>", "()V", "compare", "", "entitlementOne", "entitlementTwo", "getFirstName", "", "entitlement", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class FirstNameComparator implements Comparator<Entitlement> {
    private final String getFirstName(Entitlement entitlement) {
        if (entitlement instanceof MainEntrancePassEntitlement) {
            return ((MainEntrancePassEntitlement) entitlement).getGuestFirstName();
        }
        if (entitlement instanceof AnnualPassEntitlement) {
            return ((AnnualPassEntitlement) entitlement).getGuestFirstName();
        }
        if (entitlement instanceof TicketEntitlement) {
            return ((TicketEntitlement) entitlement).getGuestFirstName();
        }
        return null;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        String firstName = getFirstName(entitlementOne);
        String firstName2 = getFirstName(entitlementTwo);
        if ((firstName == null || StringsKt.isBlank(firstName)) && (firstName2 == null || StringsKt.isBlank(firstName2))) {
            return 0;
        }
        if (firstName == null || StringsKt.isBlank(firstName)) {
            return 1;
        }
        if (firstName2 == null || StringsKt.isBlank(firstName2)) {
            return -1;
        }
        return StringsKt.compareTo(firstName, firstName2, true);
    }
}
