package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import java.util.Comparator;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ValidStartDateComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "entitlement", "Ljava/util/Date;", "getStartDate", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)Ljava/util/Date;", "entitlementOne", "entitlementTwo", "", "compare", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)I", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class ValidStartDateComparator implements Comparator<Entitlement> {

    @NotNull
    private final x time;

    public ValidStartDateComparator(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    private final Date getStartDate(Entitlement entitlement) {
        if (entitlement instanceof MainEntrancePassEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((MainEntrancePassEntitlement) entitlement).getFormattedStartDate());
        }
        if (entitlement instanceof AnnualPassEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((AnnualPassEntitlement) entitlement).getFormattedStartDate());
        }
        if (entitlement instanceof TicketEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((TicketEntitlement) entitlement).getValidStartDate());
        }
        return null;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        Date startDate = getStartDate(entitlementOne);
        Date startDate2 = getStartDate(entitlementTwo);
        if (startDate == null && startDate2 == null) {
            return 0;
        }
        if (startDate == null) {
            return 1;
        }
        if (startDate2 == null) {
            return -1;
        }
        return startDate.compareTo(startDate2);
    }
}
