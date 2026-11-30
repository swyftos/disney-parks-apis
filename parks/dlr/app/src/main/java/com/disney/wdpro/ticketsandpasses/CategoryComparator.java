package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/CategoryComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "<init>", "()V", "categoryOrder", "", "", "", "compare", "entitlementOne", "entitlementTwo", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class CategoryComparator implements Comparator<Entitlement> {

    @NotNull
    private final Map<String, Integer> categoryOrder = MapsKt.mapOf(new Pair[]{TuplesKt.to(EntitlementLinkingConstants.CATEGORY_CAST_ADMISSIONS, 1), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_ANNUAL_PASS, 2), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_THEME_PARK_TICKET, 3), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_SPECIAL_EVENT, 4), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_WATER_PARK_TICKET, 5), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_PARKING, 6), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_CITY_PASS, 7), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_NBA_TICKET, 8), TuplesKt.to(EntitlementLinkingConstants.CATEGORY_KEYCARD, 9)});

    @Override // java.util.Comparator
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        if ((entitlementOne instanceof MainEntrancePassEntitlement) && (entitlementTwo instanceof MainEntrancePassEntitlement)) {
            String entitlementName = ((MainEntrancePassEntitlement) entitlementOne).getEntitlementName();
            Intrinsics.checkNotNullExpressionValue(entitlementName, "getEntitlementName(...)");
            boolean zContains = StringsKt.contains(entitlementName, "Guest", true);
            String entitlementName2 = ((MainEntrancePassEntitlement) entitlementTwo).getEntitlementName();
            Intrinsics.checkNotNullExpressionValue(entitlementName2, "getEntitlementName(...)");
            if (zContains != StringsKt.contains(entitlementName2, "Guest", true)) {
                return zContains ? 1 : -1;
            }
        }
        String id = entitlementOne.getCategory().getId();
        String id2 = entitlementTwo.getCategory().getId();
        Integer num = this.categoryOrder.get(id);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        Integer num2 = this.categoryOrder.get(id2);
        return iIntValue - (num2 != null ? num2.intValue() : Integer.MAX_VALUE);
    }
}
