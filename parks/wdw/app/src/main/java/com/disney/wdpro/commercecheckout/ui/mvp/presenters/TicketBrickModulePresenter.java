package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.BookingType;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.Entitlement;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.TicketBrickModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.google.common.base.l;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes35.dex */
public class TicketBrickModulePresenter extends BaseConfirmationPresenter {
    private static final String EMPTY_STRING = "";
    private static final int ORDER_ITEM_FIRST_INDEX = 0;
    private ExpressCheckoutModel expressCheckoutModel;
    private n parkAppConfiguration;
    private CommerceCheckoutResourceProvider resourceProvider;
    private final TicketBrickModuleView ticketBrickModuleView;
    private TicketOrderItemListProvider ticketOrderItemListProvider;
    private x time;

    public TicketBrickModulePresenter(Bus bus, x xVar, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CheckoutBody checkoutBody, CommerceCheckoutDataManager commerceCheckoutDataManager, n nVar, TicketBrickModuleView ticketBrickModuleView) {
        super(bus);
        this.time = xVar;
        this.ticketBrickModuleView = ticketBrickModuleView;
        this.parkAppConfiguration = nVar;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
        ticketBrickModuleView.init(this, checkoutResourceManager);
        if (checkoutBody instanceof TicketOrderItemListProvider) {
            this.ticketOrderItemListProvider = (TicketOrderItemListProvider) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + TicketOrderItemListProvider.class.getSimpleName());
    }

    private TicketOrderItem findValidTicketOrderItem(Set<String> set, List<TicketOrderItem> list) {
        for (TicketOrderItem ticketOrderItem : list) {
            if (set.contains(ticketOrderItem.getProductInstanceId())) {
                return ticketOrderItem;
            }
        }
        return null;
    }

    private List<Entitlement> generateDisplayEntitlements(ExpressCheckoutModel.OrderItem orderItem, TicketOrderItem ticketOrderItem, BookingType bookingType) {
        String productName = ticketOrderItem.getProductNameAlt().d() ? (String) ticketOrderItem.getProductNameAlt().c() : ticketOrderItem.getProductName();
        ArrayList arrayListI = q1.i();
        int i = 0;
        for (String str : orderItem.getNewEntitlementIds()) {
            String strGenerateGuestName = generateGuestName((ExpressCheckoutModel.GuestInOrder) this.expressCheckoutModel.getGuestsInOrder().get((String) orderItem.getGuestParticipantIdsWithThisOrderItem().get(i)));
            String str2 = ticketOrderItem.getValidityStartDate() != null ? new SimpleDateFormat(x.MM_DD_YYYY).format(ticketOrderItem.getValidityStartDate()) : null;
            String string = ticketOrderItem.getValidityEndDate() != null ? new SimpleDateFormat(x.MM_DD_YYYY).format(ticketOrderItem.getValidityEndDate()) : null;
            int daysRemaining = BookingType.TICKET_UPGRADE.equals(bookingType) ? ticketOrderItem.getDaysRemaining() : ticketOrderItem.getNumOfDays();
            if (string == null) {
                daysRemaining = 0;
            }
            boolean z = true;
            boolean z2 = (ticketOrderItem.getValidityStartDate() == null || ticketOrderItem.getValidityEndDate() == null) ? false : true;
            if (!ticketOrderItem.isFlex() && !ticketOrderItem.isSpecialOffer()) {
                z = false;
            }
            if (!z && z2 && !this.time.K(ticketOrderItem.getValidityStartDate(), ticketOrderItem.getValidityEndDate())) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str2);
                stringBuffer.append(" ");
                stringBuffer.append("-");
                stringBuffer.append(" ");
                stringBuffer.append(string);
                string = stringBuffer.toString();
            }
            arrayListI.add(new Entitlement.Builder().setEntitlementName(productName).setOwnerName(strGenerateGuestName).setVisualId(str).setDaysRemaining(daysRemaining).setEndDate(string).setAgeGroup(AgeGroup.findByCategory(ticketOrderItem.getAgeGroup())).setIsValidThrough(z).build());
            i++;
        }
        return arrayListI;
    }

    private String generateGuestName(ExpressCheckoutModel.GuestInOrder guestInOrder) {
        ExpressCheckoutModel.GuestInOrder.PersonName name;
        return (guestInOrder.getName() == null || (name = guestInOrder.getName()) == null) ? "" : l.k(" ").l().g(name.getFirstName(), name.getLastName(), new Object[0]);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.ticketBrickModuleView;
    }

    protected void loadData() {
        ArrayList arrayListI = q1.i();
        for (ExpressCheckoutModel.OrderItem orderItem : this.expressCheckoutModel.getOrderItems()) {
            TicketOrderItem ticketOrderItemFindValidTicketOrderItem = this.resourceProvider.isShowTicketBrickAgeGroup() ? findValidTicketOrderItem(orderItem.getProductInstanceIds(), this.ticketOrderItemListProvider.getTicketOrderItemList()) : (TicketOrderItem) this.ticketOrderItemListProvider.getTicketOrderItemList().get(0);
            if (ticketOrderItemFindValidTicketOrderItem != null) {
                arrayListI.addAll(generateDisplayEntitlements(orderItem, ticketOrderItemFindValidTicketOrderItem, this.expressCheckoutModel.getBookingType()));
            }
        }
        this.ticketBrickModuleView.setEntitlementsData(arrayListI, this.parkAppConfiguration.h().equals(CommerceHybridConstants.DLR_DESTINATION_CODE), this.resourceProvider.isShowTicketBrickAgeGroup(), this.resourceProvider.isShowZeroDaysRemaining());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        super.onViewInflated();
        if (BookingStatus.PENDED.equals(this.expressCheckoutModel.getBookingStatus())) {
            this.ticketBrickModuleView.showTicketBrickView(false);
        } else {
            this.ticketBrickModuleView.showTicketBrickView(true);
            loadData();
        }
    }
}
