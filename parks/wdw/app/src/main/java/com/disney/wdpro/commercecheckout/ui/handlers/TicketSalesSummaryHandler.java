package com.disney.wdpro.commercecheckout.ui.handlers;

import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.mvp.model.CrossSellSummaryItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.mvp.model.QuantityPerAgeGroupItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.TicketSummaryItem;
import com.disney.wdpro.commercecheckout.ui.mvp.views.TicketsSummaryHandlerView;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.n;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class TicketSalesSummaryHandler {
    private static final String AGES = " Ages ";
    private static final String DISPLAY_AGE_GROUP = " %s ($%s/%s)";
    private ImportantDetailsHandler importantDetailsHandler;
    private n parkAppConfiguration;
    private CommerceCheckoutResourceProvider resourceProvider;
    private TicketOrderItemListProvider ticketOrderItemListProvider;
    private TicketSummaryItem ticketSummaryItem;
    private TicketsSummaryHandlerView view;
    private List<CrossSellSummaryItem> crossSellSummaryItems = q1.i();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("EEE MMM d, yyyy");
    private final SimpleDateFormat flexDateFormat = new SimpleDateFormat("MMMM d, yyyy");
    private final SimpleDateFormat defaultDateFormat = new SimpleDateFormat("MMMM d, yyyy");

    public TicketSalesSummaryHandler(ImportantDetailsHandler importantDetailsHandler) {
        this.importantDetailsHandler = importantDetailsHandler;
    }

    private CrossSellSummaryItem createCrossSellSummaryItem(TicketOrderItem ticketOrderItem) {
        String string = ticketOrderItem.getQuantity() > 1 ? Integer.toString(ticketOrderItem.getQuantity()) : null;
        return new CrossSellSummaryItem(ticketOrderItem.getProductName(), string, "$" + ticketOrderItem.getSubtotal().toString());
    }

    private QuantityPerAgeGroupItem createQuantityPerAgeGroupItem(TicketOrderItem ticketOrderItem) {
        String str;
        AgeGroup ageGroupFindByCategory = AgeGroup.findByCategory(ticketOrderItem.getAgeGroup());
        String summaryModulePricePerAgeGroupQuantifierText = this.resourceProvider.getSummaryModulePricePerAgeGroupQuantifierText();
        if (y.b(summaryModulePricePerAgeGroupQuantifierText)) {
            summaryModulePricePerAgeGroupQuantifierText = AGES;
        }
        if (ageGroupFindByCategory == AgeGroup.CHILD) {
            str = "-" + ageGroupFindByCategory.getMaxAge();
        } else {
            str = "+";
        }
        String str2 = summaryModulePricePerAgeGroupQuantifierText + ageGroupFindByCategory.getMinAge() + str;
        if (ticketOrderItem.getPerItemSubtotal() != null) {
            str2 = String.format(DISPLAY_AGE_GROUP, str2, ticketOrderItem.getPerItemSubtotal().toString(), ticketOrderItem.getUnit());
        }
        return new QuantityPerAgeGroupItem(Integer.toString(ticketOrderItem.getQuantity()), str2);
    }

    private String getAccessibilityFlexibleTicketValidDate(String str, String str2, int i) {
        return String.format(this.resourceProvider.getSummaryModuleFlexibleTicketValidDate(), str, str2, Integer.valueOf(i));
    }

    private String getAccessibilitySubtotal(String str) {
        return String.format(this.resourceProvider.getSummaryModuleSubtotal(), str);
    }

    private String getAccessibilityTicketTitle(String str) {
        return str.replace("-", " ");
    }

    private String getAccessibilityTicketValidityDates(String str) {
        return str != null ? str.replace("-", AccessibilityUtils.TO) : str;
    }

    private String getTicketValidityDate(TicketOrderItem ticketOrderItem) {
        if (ticketOrderItem.getValidityEndDate() == null || ticketOrderItem.getValidityStartDate() == null) {
            return null;
        }
        int numOfDays = ticketOrderItem.getNumOfDays();
        if (ticketOrderItem.isFlex()) {
            return getAccessibilityFlexibleTicketValidDate(this.flexDateFormat.format(ticketOrderItem.getValidityEndDate()), this.flexDateFormat.format(ticketOrderItem.getValidityStartDate()), numOfDays);
        }
        return getAccessibilityTicketValidDate(ticketOrderItem, this.dateFormat.format(ticketOrderItem.getValidityStartDate()), this.dateFormat.format(ticketOrderItem.getValidityEndDate()), numOfDays);
    }

    public String getAccessibilityAgeGroup(String str) {
        return str.replace(StringUtils.LEFT_BRACKET, AccessibilityUtils.LEFT_BRACKET_SPACE).replace("/", AccessibilityUtils.SPACE_PER_SPACE).replace("-", AccessibilityUtils.SPACE_THROUGH_SPACE);
    }

    public String getAccessibilityQuantity(String str) {
        return String.format(this.resourceProvider.getSummaryModuleQuantity(), str);
    }

    public String getAccessibilityTicketValidDate(TicketOrderItem ticketOrderItem, String str, String str2, int i) {
        if (!str.equals(str2)) {
            return !y.b(this.resourceProvider.getSummaryModuleTicketValidDate()) ? String.format(this.resourceProvider.getSummaryModuleTicketValidDate(), str, str2, Integer.valueOf(i)) : this.view.getTicketValidityDate(i, str, str2);
        }
        String str3 = this.defaultDateFormat.format(ticketOrderItem.getValidityEndDate());
        return !y.b(this.resourceProvider.getSummaryModuleTicketValidDate()) ? String.format(this.resourceProvider.getSummaryModuleTicketValidDate(), str3) : this.view.getTicketValidOnDate(str3);
    }

    public List<ImportantDetails> getImportantDetailsList() {
        return this.importantDetailsHandler.getImportantDetailsList();
    }

    public void init(TicketsSummaryHandlerView ticketsSummaryHandlerView, TicketOrderItemListProvider ticketOrderItemListProvider, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, n nVar) {
        this.view = ticketsSummaryHandlerView;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.ticketOrderItemListProvider = ticketOrderItemListProvider;
        this.parkAppConfiguration = nVar;
    }

    public void loadScreenInformation() {
        List<TicketOrderItem> ticketOrderItemList = this.ticketOrderItemListProvider.getTicketOrderItemList();
        this.importantDetailsHandler.clear();
        this.crossSellSummaryItems.clear();
        ArrayList arrayListI = q1.i();
        BigDecimal subtotal = BigDecimal.ZERO;
        HashSet hashSetG = w2.g();
        String productName = "";
        String ticketValidityDate = " ";
        String str = "";
        for (TicketOrderItem ticketOrderItem : ticketOrderItemList) {
            if (hashSetG.add(ticketOrderItem.getProductTypeId())) {
                if (ticketOrderItem.getSaleType() == TicketOrderItem.SaleType.PRIMARY) {
                    productName = ticketOrderItem.getProductName();
                    ticketValidityDate = getTicketValidityDate(ticketOrderItem);
                    subtotal = ticketOrderItem.getSubtotal();
                    arrayListI.add(createQuantityPerAgeGroupItem(ticketOrderItem));
                } else {
                    this.crossSellSummaryItems.add(createCrossSellSummaryItem(ticketOrderItem));
                }
                this.importantDetailsHandler.addImportantDetailsFromPolicies(ticketOrderItem);
                if (ticketOrderItem.getCategoryId().d()) {
                    str = (String) ticketOrderItem.getCategoryId().c();
                }
            } else {
                subtotal = subtotal.add(ticketOrderItem.getSubtotal());
                arrayListI.add(createQuantityPerAgeGroupItem(ticketOrderItem));
            }
        }
        TicketSummaryItem ticketSummaryItem = new TicketSummaryItem(productName, ticketValidityDate, arrayListI, "$" + subtotal.setScale(2, 4).toString(), str);
        this.ticketSummaryItem = ticketSummaryItem;
        this.view.setTicketSummary(ticketSummaryItem, getAccessibilityTicketTitle(ticketSummaryItem.getTicketTitle()), getAccessibilitySubtotal(this.ticketSummaryItem.getSubtotal()), getAccessibilityTicketValidityDates(this.ticketSummaryItem.getTicketValidityDates()));
        this.view.setCrossSellSummaries(this.crossSellSummaryItems);
    }

    public void reloadData() {
        TicketSummaryItem ticketSummaryItem = this.ticketSummaryItem;
        if (ticketSummaryItem != null) {
            this.view.setTicketSummary(ticketSummaryItem, getAccessibilityTicketTitle(ticketSummaryItem.getTicketTitle()), getAccessibilitySubtotal(this.ticketSummaryItem.getSubtotal()), getAccessibilityTicketValidityDates(this.ticketSummaryItem.getTicketValidityDates()));
        }
        List<CrossSellSummaryItem> list = this.crossSellSummaryItems;
        if (list != null) {
            this.view.setCrossSellSummaries(list);
        }
    }

    public boolean shouldShowValidityDates() {
        return this.parkAppConfiguration.h().equals(CommerceHybridConstants.WDW_DESTINATION_CODE) || this.parkAppConfiguration.h().equals("Walt Disney World") || "SpecialEvent".equals(this.ticketSummaryItem.getCategoryId());
    }
}
