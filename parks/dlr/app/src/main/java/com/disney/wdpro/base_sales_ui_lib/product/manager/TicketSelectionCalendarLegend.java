package com.disney.wdpro.base_sales_ui_lib.product.manager;

import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierName;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketSelectionCalendarLegend {
    private static final EnumMap<TicketTierName, ResourceBundle> TICKET_TIER_NAME_TO_RESOURCE_ID_MAP = createTicketTierNameToResourceIdMap();
    private final int priority;
    private final ResourceBundle resourceBundle;
    private final Price startingFromPrice;
    private final String tierId;
    private final String tierName;

    private static final class ResourceBundle {
        private final Integer drawableResourceId;

        /* JADX INFO: Access modifiers changed from: private */
        public Integer getDrawableResourceId() {
            return this.drawableResourceId;
        }

        private ResourceBundle(Integer num) {
            this.drawableResourceId = num;
        }
    }

    public TicketSelectionCalendarLegend(TicketTierName ticketTierName, String str, Price price, String str2, int i) {
        this.resourceBundle = TICKET_TIER_NAME_TO_RESOURCE_ID_MAP.get(ticketTierName);
        this.tierName = str;
        this.startingFromPrice = price;
        this.tierId = str2;
        this.priority = i;
    }

    private static List<ResourceBundle> createDatedTicketsResourceList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ResourceBundle(Integer.valueOf(R.drawable.ts_value_legend_background_selector)));
        arrayList.add(new ResourceBundle(Integer.valueOf(R.drawable.ts_regular_legend_background_selector)));
        arrayList.add(new ResourceBundle(Integer.valueOf(R.drawable.ts_peak_legend_background_selector)));
        arrayList.add(new ResourceBundle(Integer.valueOf(R.drawable.ts_unavailable_legend_background)));
        return arrayList;
    }

    private static EnumMap<TicketTierName, ResourceBundle> createTicketTierNameToResourceIdMap() {
        EnumMap<TicketTierName, ResourceBundle> enumMapS = q1.s(TicketTierName.class);
        enumMapS.put(TicketTierName.VALUE, new ResourceBundle(Integer.valueOf(R.drawable.ts_value_legend_background_selector)));
        enumMapS.put(TicketTierName.REGULAR, new ResourceBundle(Integer.valueOf(R.drawable.ts_regular_legend_background_selector)));
        enumMapS.put(TicketTierName.PEAK, new ResourceBundle(Integer.valueOf(R.drawable.ts_peak_legend_background_selector)));
        enumMapS.put(TicketTierName.DISABLED, new ResourceBundle(Integer.valueOf(R.drawable.ts_value_legend_background)));
        if (TicketTierName.values().length == enumMapS.size()) {
            return enumMapS;
        }
        throw new IllegalStateException("Not all tiers are mapped for resources.");
    }

    public Integer getDrawableResourceId() {
        return this.resourceBundle.getDrawableResourceId();
    }

    public p<String> getGuestFacingTierName() {
        return p.b(this.tierName);
    }

    public int getPriority() {
        return this.priority;
    }

    public p<Price> getStartingFromPrice() {
        return p.b(this.startingFromPrice);
    }
}
