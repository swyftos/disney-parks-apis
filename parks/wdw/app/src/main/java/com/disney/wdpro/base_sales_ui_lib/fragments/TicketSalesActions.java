package com.disney.wdpro.base_sales_ui_lib.fragments;

import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.models.SpannableAboutElement;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.AboutElement;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.google.common.collect.y0;
import java.util.Calendar;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public interface TicketSalesActions extends CommonFragmentActions {
    List<AboutElement> getAboutTierTicketsContent(String str);

    y0<TicketProductParameters> getDatedTicketProducts(Parties parties, Calendar calendar);

    int getDaySelectorPricePerDayContentDescriptionStringId();

    int getDaySelectorPricePerDayStringId();

    int getDaySelectorPricePerDayStringIdForChild();

    int getLegendPricePerDayStringId();

    int getOneDayVaryNoteStringId();

    BasePartyMixFragment getPartyMixFragment(WebStoreId webStoreId, ResidentOfferManager residentOfferManager);

    CharSequence getPartyMixTextByAgeGroup(AgeGroup ageGroup, TicketSalesConfigManager ticketSalesConfigManager);

    y0<AgeGroup> getSupportedAgeGroups(boolean z);

    TicketProductParameters getTicketProductParameterForPricePerDay(int i, String str, String str2);

    y0<TicketProductParameters> getTicketProducts(int i, Parties parties, String str, ResidentOfferManager residentOfferManager, Set<String> set);

    String getTicketTextByAgeGroup(AgeGroup ageGroup, TicketSalesConfigManager ticketSalesConfigManager);

    void showAboutFragment(List<AboutElement> list, String str);

    void showAboutFragment(List<AboutElement> list, String str, String str2, WebStoreId webStoreId);

    void showAboutFragment(List<AboutElement> list, String str, boolean z);

    void showSpannableAboutFragment(List<SpannableAboutElement> list, String str, String str2, String str3, WebStoreId webStoreId);
}
