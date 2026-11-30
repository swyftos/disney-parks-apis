package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridCommonConfiguration;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/config/TicketSalesHybridConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridCommonConfiguration;", "ticketHelpDeskPhoneNumber", "", "getTicketHelpDeskPhoneNumber", "()Ljava/lang/String;", "ticketSalesSellableDate", "Ljava/util/Calendar;", "getTicketSalesSellableDate", "()Ljava/util/Calendar;", AdmissionOverviewConstants.ANALYTICS_CONVERSATION_ID, "getConversationId", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TicketSalesHybridConfiguration extends CommerceHybridCommonConfiguration {
    @Nullable
    String getConversationId();

    @Nullable
    String getTicketHelpDeskPhoneNumber();

    @Nullable
    Calendar getTicketSalesSellableDate();
}
