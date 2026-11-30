package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/di/TicketSalesHybridComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/activities/TicketSalesHybridActivity;", "fragment", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesDownScreenFragment;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TicketSalesHybridComponent {
    void inject(@NotNull TicketSalesHybridActivity activity);

    void inject(@NotNull TicketSalesDownScreenFragment fragment);

    void inject(@NotNull TicketSalesHybridFragment fragment);
}
