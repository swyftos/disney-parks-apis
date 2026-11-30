package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/config/TicketSalesHybridConstants;", "", "<init>", "()V", "TICKET_SALES_ENTRYPOINT", "", "TICKET_MODS_ENTRYPOINT", "UC_CHECKOUT_URL", "CHANGE_TICKETS_URL", "ADMISSIONS_TICKETS_DATES_URL", "ADMISSIONS_TICKETS_ADDONS_URL", "CHANGE_TICKET_DEEP_LINK", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketSalesHybridConstants {

    @NotNull
    public static final String ADMISSIONS_TICKETS_ADDONS_URL = "admission/tickets/addons";

    @NotNull
    public static final String ADMISSIONS_TICKETS_DATES_URL = "admission/tickets/dates";

    @NotNull
    public static final String CHANGE_TICKETS_URL = "change-tickets";

    @NotNull
    public static final String CHANGE_TICKET_DEEP_LINK = "tickets/mods";

    @NotNull
    public static final TicketSalesHybridConstants INSTANCE = new TicketSalesHybridConstants();

    @NotNull
    public static final String TICKET_MODS_ENTRYPOINT = "ticket-mods-entry-point";

    @NotNull
    public static final String TICKET_SALES_ENTRYPOINT = "ticket-sales-entry-point";

    @NotNull
    public static final String UC_CHECKOUT_URL = "checkout-booking";

    private TicketSalesHybridConstants() {
    }
}
