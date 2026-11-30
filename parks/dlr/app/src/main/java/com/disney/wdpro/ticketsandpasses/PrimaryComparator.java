package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.google.common.primitives.a;
import fb.m;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/PrimaryComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "userSwid", "", "loggedInGuestName", "isWDW", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "compare", "", "entitlementOne", "entitlementTwo", "isPrimaryAndNameMatches", "entitlement", "isPrimary", "isOwner", "compareTickets", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class PrimaryComparator implements Comparator<Entitlement> {
    private final boolean isWDW;

    @NotNull
    private final String loggedInGuestName;

    @NotNull
    private final String userSwid;

    public PrimaryComparator(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "userSwid");
        Intrinsics.checkNotNullParameter(str2, "loggedInGuestName");
        this.userSwid = str;
        this.loggedInGuestName = str2;
        this.isWDW = z;
    }

    private final int compareTickets(Entitlement entitlementOne, Entitlement entitlementTwo) {
        boolean z = false;
        boolean z2 = (entitlementOne instanceof MainEntrancePassEntitlement) && isOwner(entitlementOne);
        if ((entitlementTwo instanceof MainEntrancePassEntitlement) && isOwner(entitlementTwo)) {
            z = true;
        }
        if (z2 && !z) {
            return -1;
        }
        if (!z || z2) {
            return a.a(isPrimaryAndNameMatches(entitlementTwo), isPrimaryAndNameMatches(entitlementOne));
        }
        return 1;
    }

    private final boolean isOwner(Entitlement entitlement) {
        return (this.isWDW && m.b(entitlement.getOwnerId())) ? Intrinsics.areEqual(this.userSwid, entitlement.getOwnerId()) : isPrimary(entitlement);
    }

    private final boolean isPrimary(Entitlement entitlement) {
        return Intrinsics.areEqual(this.userSwid, entitlement.getGuestId());
    }

    private final boolean isPrimaryAndNameMatches(Entitlement entitlement) {
        if (entitlement instanceof MainEntrancePassEntitlement) {
            return isOwner(entitlement) && StringsKt.equals(this.loggedInGuestName, ((MainEntrancePassEntitlement) entitlement).getGuestFullName(), true);
        }
        if (entitlement instanceof AnnualPassEntitlement) {
            return isPrimary(entitlement) && StringsKt.equals(this.loggedInGuestName, ((AnnualPassEntitlement) entitlement).getGuestFullName(), true);
        }
        return (entitlement instanceof TicketEntitlement) && isPrimary(entitlement) && StringsKt.equals(this.loggedInGuestName, ((TicketEntitlement) entitlement).getGuestFullName(), true);
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        boolean z = entitlementTwo instanceof MainEntrancePassEntitlement;
        if ((entitlementOne instanceof MainEntrancePassEntitlement) && z) {
            boolean zIsPrimaryAndNameMatches = isPrimaryAndNameMatches(entitlementOne);
            boolean zIsPrimaryAndNameMatches2 = isPrimaryAndNameMatches(entitlementTwo);
            if (zIsPrimaryAndNameMatches && !zIsPrimaryAndNameMatches2) {
                return -1;
            }
            if (zIsPrimaryAndNameMatches2 && !zIsPrimaryAndNameMatches) {
                return 1;
            }
            boolean zIsOwner = isOwner(entitlementOne);
            boolean zIsOwner2 = isOwner(entitlementTwo);
            if (zIsOwner && !zIsOwner2) {
                return -1;
            }
            if (zIsOwner2 && !zIsOwner) {
                return 1;
            }
        }
        return compareTickets(entitlementOne, entitlementTwo);
    }
}
