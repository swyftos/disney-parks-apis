package com.disney.wdpro.general_ticket_sales_ui.helpers;

import android.text.TextUtils;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyDescription;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.collect.d3;
import com.google.common.collect.n1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class TicketOrderItemHelper {
    private static final String TICKET_UNIT = "Ticket";

    /* JADX INFO: renamed from: com.disney.wdpro.general_ticket_sales_ui.helpers.TicketOrderItemHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup = iArr;
            try {
                iArr[AgeGroup.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.SENIOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.ALL_AGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Inject
    TicketOrderItemHelper() {
    }

    public void addPoliciesToTicketOrder(SelectedTicketProducts selectedTicketProducts, String str, TicketOrderItem.Builder builder) {
        for (Policy policy : selectedTicketProducts.getPolicies()) {
            for (Map.Entry<String, PolicyDescription> entry : policy.getDescriptions().entrySet()) {
                addPolicy(PolicyGroup.PolicyDescriptionKey.TERMS_OF_USE_DESCRIPTION, entry, policy, builder, str);
                addPolicy(PolicyGroup.PolicyDescriptionKey.TOGGLE_DESCRIPTION, entry, policy, builder, str);
                addPolicy(PolicyGroup.PolicyDescriptionKey.MAX_PASS_TOGGLE_HEADER, entry, policy, builder, str);
                addPolicy(PolicyGroup.PolicyDescriptionKey.MAX_PASS_TOGGLE_BODY, entry, policy, builder, str);
            }
        }
    }

    public void addPolicy(PolicyGroup.PolicyDescriptionKey policyDescriptionKey, Map.Entry<String, PolicyDescription> entry, Policy policy, TicketOrderItem.Builder builder, String str) {
        if (TextUtils.isEmpty((String) policy.getPolicyDescriptionMap().get(policyDescriptionKey))) {
            return;
        }
        if (policyDescriptionKey != PolicyGroup.PolicyDescriptionKey.TOGGLE_DESCRIPTION) {
            str = StringUtils.EMPTY;
        }
        builder.addPolicy(entry.getValue().getKey(), new PolicyItem(str, entry.getValue().getText(), (List) null));
    }

    public TicketOrderItem.Builder configureTicketOrder(SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i) {
        StringBuilder sb = new StringBuilder();
        DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) selectedTicketProduct.getTicketDisplayNames().getTicketTitle().c();
        DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
        sb.append(ticketTitle.getCaption(type));
        sb.append(StringUtils.SPACE);
        sb.append(((DisplayNames.TicketTitle) selectedTicketProduct.getTicketDisplayNames().getTicketTitle().c()).getTitle(type));
        TicketOrderItem.Builder builder = new TicketOrderItem.Builder(selectedTicketProduct.getProductInstanceId(), str, sb.toString(), i, false, TICKET_UNIT, StringUtils.EMPTY);
        builder.withProductSKU(str2);
        builder.withPerItemSubtotal(bigDecimal);
        builder.withSubtotal(bigDecimal2);
        return builder;
    }

    public String getAgeGroupCategoryId(AgeGroup ageGroup, SelectedTicketProducts selectedTicketProducts) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
        if (i == 1) {
            return (String) selectedTicketProducts.getAdultCategoryId().h();
        }
        if (i == 2) {
            return (String) selectedTicketProducts.getChildCategoryId().h();
        }
        if (i == 3) {
            return (String) selectedTicketProducts.getSeniorCategoryId().h();
        }
        if (i == 4) {
            return (String) selectedTicketProducts.getAllAgesCategoryId().h();
        }
        throw new IllegalArgumentException("Section not specified");
    }

    public List<TicketOrderItem> getTicketOrderItems(SelectedTicketProducts selectedTicketProducts, String str) {
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        d3 d3VarJ = selectedTicketProducts.getAgeGroupToSelectedTicketsMap().v().j();
        while (d3VarJ.hasNext()) {
            Map.Entry entry = (Map.Entry) d3VarJ.next();
            SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct = (SelectedTicketProducts.SelectedTicketProduct) entry.getValue();
            AgeGroup ageGroup = (AgeGroup) entry.getKey();
            if (!arrayListI2.contains(ageGroup)) {
                TicketOrderItem.Builder ticketOrderItemBuilderByAgeGroup = setTicketOrderItemBuilderByAgeGroup(ageGroup, selectedTicketProduct, selectedTicketProducts);
                ticketOrderItemBuilderByAgeGroup.withAgeGroup(com.disney.wdpro.bookingservices.product.AgeGroup.valueOf(ageGroup.name()).getCategory());
                ticketOrderItemBuilderByAgeGroup.withValidityDates((Date) null, (Date) null, selectedTicketProducts.getNumberOfSelectedDays().intValue());
                ticketOrderItemBuilderByAgeGroup.withTax(((Price) selectedTicketProducts.getCombinedTax().c()).getValue());
                ticketOrderItemBuilderByAgeGroup.withTotal(((Price) selectedTicketProducts.getCombinedTotal().c()).getValue());
                ticketOrderItemBuilderByAgeGroup.withCategoryId(getAgeGroupCategoryId(ageGroup, selectedTicketProducts));
                addPoliciesToTicketOrder(selectedTicketProducts, str, ticketOrderItemBuilderByAgeGroup);
                arrayListI2.add(ageGroup);
                arrayListI.add(ticketOrderItemBuilderByAgeGroup.build());
            }
        }
        return arrayListI;
    }

    public TicketOrderItem.Builder setTicketOrderItemBuilderByAgeGroup(AgeGroup ageGroup, SelectedTicketProducts.SelectedTicketProduct selectedTicketProduct, SelectedTicketProducts selectedTicketProducts) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
        if (i == 1) {
            return configureTicketOrder(selectedTicketProduct, selectedTicketProducts.getProductId(), (String) selectedTicketProducts.getAdultATSCode().c(), ((Price) selectedTicketProducts.getPricePerTicket().getAdultPricePerTicket().c()).getValue(), ((Price) selectedTicketProducts.getAdultCombinedSubtotal().c()).getValue(), selectedTicketProducts.getNumberOfAdultTickets());
        }
        if (i == 2) {
            return configureTicketOrder(selectedTicketProduct, selectedTicketProducts.getProductId(), (String) selectedTicketProducts.getChildATSCode().c(), ((Price) selectedTicketProducts.getPricePerTicket().getChildPricePerTicket().c()).getValue(), ((Price) selectedTicketProducts.getChildCombinedSubtotal().c()).getValue(), selectedTicketProducts.getNumberOfChildTickets());
        }
        if (i == 3) {
            return configureTicketOrder(selectedTicketProduct, selectedTicketProducts.getProductId(), (String) selectedTicketProducts.getSeniorATSCode().c(), ((Price) selectedTicketProducts.getPricePerTicket().getSeniorPricePerTicket().c()).getValue(), ((Price) selectedTicketProducts.getSeniorCombinedSubtotal().c()).getValue(), selectedTicketProducts.getNumberOfSeniorTickets());
        }
        if (i == 4) {
            return configureTicketOrder(selectedTicketProduct, selectedTicketProducts.getProductId(), (String) selectedTicketProducts.getAllAgesATSCode().c(), ((Price) selectedTicketProducts.getPricePerTicket().getAllAgesPricePerTicket().c()).getValue(), ((Price) selectedTicketProducts.getCombinedSubtotal().c()).getValue(), selectedTicketProducts.getNumberOfAllAgesTickets());
        }
        throw new IllegalArgumentException("Section not specified");
    }
}
