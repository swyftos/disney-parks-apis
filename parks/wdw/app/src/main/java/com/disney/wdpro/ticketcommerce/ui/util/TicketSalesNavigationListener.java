package com.disney.wdpro.ticketcommerce.ui.util;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ticketcommerce.mvp.models.CMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH&¢\u0006\u0004\b\u001e\u0010\f¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/util/TicketSalesNavigationListener;", "Lcom/disney/wdpro/aligator/c$b;", "Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;", "sellableProduct", "", "selectedViewYPosition", "Lcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;", "ticketSalesContentData", "", "navigateToConfigureTicketsFragment", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/SellableProduct;ILcom/disney/wdpro/ticketcommerce/mvp/models/TicketSalesContentData;)V", "navigateToSalesDownFragment", "()V", "Lcom/disney/wdpro/ticketcommerce/mvp/models/CMSContent;", "cmsContent", "persistCMSContentInActivity", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/CMSContent;)V", "navigateToUpdateAppScreen", "", "description", "navigateToBlockoutDatesScreen", "(Ljava/lang/String;)V", "url", "campaignTrackingParam", "navigateToAvailCalendar", "(Ljava/lang/String;Ljava/lang/String;)V", "", "dismissScreen", "navigateToBrowser", "(Ljava/lang/String;Z)V", "finishScreen", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TicketSalesNavigationListener extends c.b {
    void finishScreen();

    void navigateToAvailCalendar(@Nullable String url, @Nullable String campaignTrackingParam);

    void navigateToBlockoutDatesScreen(@Nullable String description);

    void navigateToBrowser(@Nullable String url, boolean dismissScreen);

    void navigateToConfigureTicketsFragment(@Nullable SellableProduct sellableProduct, int selectedViewYPosition, @Nullable TicketSalesContentData ticketSalesContentData);

    void navigateToSalesDownFragment();

    void navigateToUpdateAppScreen();

    /* synthetic */ boolean onNavigate(c cVar, NavigationEntry navigationEntry);

    void persistCMSContentInActivity(@Nullable CMSContent cmsContent);
}
