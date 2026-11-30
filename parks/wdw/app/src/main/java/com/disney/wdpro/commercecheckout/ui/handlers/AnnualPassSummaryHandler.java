package com.disney.wdpro.commercecheckout.ui.handlers;

import android.text.SpannableStringBuilder;
import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ApSummaryItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.mvp.views.AnnualPassSummaryHandlerView;
import com.disney.wdpro.commercecheckout.util.AnnualPassGuestUtils;
import com.disney.wdpro.commercecheckout.util.ModalConstantsKt;
import com.disney.wdpro.commercecheckout.util.PriceUtils;
import com.disney.wdpro.commons.n;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes35.dex */
public class AnnualPassSummaryHandler {
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");
    private List<ApSummaryItem> apSummaryItemList = q1.i();
    private AnnualPassSummaryHandlerView apSummaryModuleView;
    private CheckoutBody checkoutBody;
    private CheckoutResourceManager checkoutResourceManager;
    private List<CreateOrderModel.Policy> confirmationPolicies;
    private CreateOrderModel createOrderModel;
    private ImportantDetailsHandler importantDetailsHandler;
    private String linkCategory;
    private n parkAppConfiguration;
    private PriceHelper priceHelper;
    private CommerceCheckoutResourceProvider resourceProvider;

    public AnnualPassSummaryHandler(ImportantDetailsHandler importantDetailsHandler) {
        this.importantDetailsHandler = importantDetailsHandler;
    }

    private ApSummaryItem createApSummaryItem(AnnualPass annualPass, String str, String str2, n nVar) {
        String strCreateMonthlyPaymentInfoForApSummaryItem;
        int quantity = annualPass.getQuantity();
        String annualPasses = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_LABEL);
        String annualPasses2 = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASSES_LABEL);
        if (annualPass.getTicketUpgradeDataMap() != null) {
            strCreateMonthlyPaymentInfoForApSummaryItem = createPriceInfoFromUpgradeData(annualPass.getTicketUpgradeDataMap().values(), annualPass.getPaymentPlan());
        } else {
            strCreateMonthlyPaymentInfoForApSummaryItem = annualPass.getPaymentPlan() ? createMonthlyPaymentInfoForApSummaryItem(quantity, annualPass.getPricePerMonth(), annualPass.getDeposit()) : createFullPaymentInfoForApSummaryItem(quantity, annualPass.getBaseUnitPrice().getSubtotal());
        }
        String str3 = strCreateMonthlyPaymentInfoForApSummaryItem;
        if ("APRenewal".equals(str2) || !(nVar.h().equals("Walt Disney World") || nVar.h().equals(CommerceHybridConstants.WDW_DESTINATION_CODE))) {
            if ("APRenewal".equals(str2) && (nVar.h().equals("Walt Disney World") || nVar.h().equals(CommerceHybridConstants.WDW_DESTINATION_CODE))) {
                return new ApSummaryItem(!y.b(annualPass.getName()) ? annualPass.getName() : annualPass.getStandardName(), str3, quantity, annualPasses, annualPasses2);
            }
            return new ApSummaryItem(annualPass.getName(), str3, quantity, annualPasses, annualPasses2);
        }
        return new ApSummaryItem((annualPass.getWdproName() != null ? annualPass.getWdproName() : annualPass.getStandardName()) + " " + AnnualPassGuestUtils.getAgeRangeDescription(AgeGroup.findByCategory(str)), str3, quantity, annualPasses, annualPasses2);
    }

    private String createFullPaymentInfoForApSummaryItem(int i, Price price) {
        return this.resourceProvider.getApSummaryPriceInfoText().replace(ModalConstantsKt.QUANTITY_VARIABLE, String.valueOf(i)).replace(ModalConstantsKt.FROM_PRICE_VARIABLE, this.priceHelper.getDisplayPrice(price));
    }

    private String createMonthlyPaymentInfoForApSummaryItem(int i, Price price, Price price2) {
        return this.resourceProvider.getApSummaryMonthlyPriceInfoText().replace(ModalConstantsKt.QUANTITY_VARIABLE, String.valueOf(i)).replace(ModalConstantsKt.FROM_PRICE_VARIABLE, this.priceHelper.getDisplayPrice(price)).replace("[deposit]", this.priceHelper.getDisplayPrice(price2));
    }

    private String createPriceInfoFromUpgradeData(Collection<AnnualPass.TicketUpgradeData> collection, boolean z) {
        HashMap mapT = t1.t();
        for (AnnualPass.TicketUpgradeData ticketUpgradeData : collection) {
            if (mapT.containsKey(ticketUpgradeData)) {
                mapT.put(ticketUpgradeData, Integer.valueOf(((Integer) mapT.get(ticketUpgradeData)).intValue() + 1));
            } else {
                mapT.put(ticketUpgradeData, 1);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : mapT.entrySet()) {
            AnnualPass.TicketUpgradeData ticketUpgradeData2 = (AnnualPass.TicketUpgradeData) entry.getKey();
            if (!sb.toString().isEmpty()) {
                sb.append(LINE_SEPARATOR);
            }
            if (z) {
                sb.append(createMonthlyPaymentInfoForApSummaryItem(((Integer) entry.getValue()).intValue(), ticketUpgradeData2.getPricePerMonth(), ticketUpgradeData2.getDeposit()));
            } else {
                sb.append(createFullPaymentInfoForApSummaryItem(((Integer) entry.getValue()).intValue(), ticketUpgradeData2.getUnitPrice().getSubtotal()));
            }
        }
        return sb.toString();
    }

    private void setApTotalSummaryInfo() {
        if (this.createOrderModel.getMonthlyPaymentAmount() == null) {
            this.apSummaryModuleView.hideDownPaymentContent();
            this.apSummaryModuleView.hideMonthlyPaymentApr();
            this.apSummaryModuleView.setTotalContent(String.format(this.resourceProvider.getApSummaryTotalPriceText(), this.priceHelper.getDisplayPrice(this.createOrderModel.getPricing().getSubtotal())));
            return;
        }
        this.apSummaryModuleView.setMonthlyPaymentApr(this.resourceProvider.getApSummaryMonthlyPaymentsText());
        this.apSummaryModuleView.setTotalContent(this.resourceProvider.getApSummaryTotalMonthlyPriceText().replace(ModalConstantsKt.FROM_PRICE_VARIABLE, this.priceHelper.getDisplayPrice(this.createOrderModel.getMonthlyPaymentAmount())));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            spannableStringBuilder.append((CharSequence) this.resourceProvider.getApSummaryDownPaymentText().replace(ModalConstantsKt.FROM_PRICE_VARIABLE, PriceUtils.buildPriceSpannableForAnnualPasses(this.priceHelper.getDisplayPrice(this.createOrderModel.getDownPaymentAmount() != null ? this.createOrderModel.getDownPaymentAmount() : new Price(Currency.USD, BigDecimal.ZERO)))));
            this.apSummaryModuleView.setDownPaymentContent(spannableStringBuilder);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public List<CreateOrderModel.Policy> getConfirmationPolicies() {
        return this.confirmationPolicies;
    }

    public List<ImportantDetails> getImportantDetails() {
        return this.importantDetailsHandler.getImportantDetailsList();
    }

    public void init(CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, PriceHelper priceHelper, String str, n nVar, CheckoutBody checkoutBody) {
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.checkoutResourceManager = checkoutResourceManager;
        this.priceHelper = priceHelper;
        this.linkCategory = str;
        this.parkAppConfiguration = nVar;
        this.checkoutBody = checkoutBody;
    }

    public void loadConfirmationFinePrintPolicies(CreateOrderModel createOrderModel) {
        this.confirmationPolicies = createOrderModel.getConfirmationRenewalsPolicies();
    }

    public void loadImportantDetails(List<TicketOrderItem> list) {
        this.importantDetailsHandler.loadImportantDetails(list);
    }

    public void loadScreenInformation(AnnualPassSummaryHandlerView annualPassSummaryHandlerView) {
        this.apSummaryModuleView = annualPassSummaryHandlerView;
        AnnualPassesCheckoutBody annualPassesCheckoutBody = this.checkoutBody;
        if (this.createOrderModel != null) {
            this.apSummaryItemList.clear();
            for (final CreateOrderModel.OrderItem orderItem : this.createOrderModel.getOrderItems()) {
                if (orderItem.getAnnualPass() != null) {
                    this.apSummaryItemList.add(createApSummaryItem(orderItem.getAnnualPass(), (String) annualPassesCheckoutBody.getTicketOrderItemList().stream().filter(new Predicate() { // from class: com.disney.wdpro.commercecheckout.ui.handlers.a
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((TicketOrderItem) obj).getProductInstanceId().equals(orderItem.getAnnualPass().getProductInstanceId());
                        }
                    }).map(new Function() { // from class: com.disney.wdpro.commercecheckout.ui.handlers.b
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((TicketOrderItem) obj).getAgeGroup();
                        }
                    }).findFirst().orElse(""), this.linkCategory, this.parkAppConfiguration));
                }
            }
            Collections.sort(this.apSummaryItemList, new Comparator() { // from class: com.disney.wdpro.commercecheckout.ui.handlers.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((ApSummaryItem) obj).getPassportName().compareTo(((ApSummaryItem) obj2).getPassportName());
                }
            });
            annualPassSummaryHandlerView.setApSummary(this.apSummaryItemList);
            setApTotalSummaryInfo();
        }
    }

    public void onBookingServiceLoaded(CreateOrderModel createOrderModel) {
        this.createOrderModel = createOrderModel;
    }

    public void reloadData() {
        AnnualPassSummaryHandlerView annualPassSummaryHandlerView;
        List<ApSummaryItem> list = this.apSummaryItemList;
        if (list != null && (annualPassSummaryHandlerView = this.apSummaryModuleView) != null) {
            annualPassSummaryHandlerView.setApSummary(list);
        }
        if (this.createOrderModel != null) {
            setApTotalSummaryInfo();
        }
    }
}
