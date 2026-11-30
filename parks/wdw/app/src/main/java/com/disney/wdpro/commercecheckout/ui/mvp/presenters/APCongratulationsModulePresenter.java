package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.PrecheckoutSelectedAPItem;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesCongratulationsModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commercecheckout.util.MocksUtil;
import com.disney.wdpro.service.model.PersonName;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.squareup.otto.Bus;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes35.dex */
public class APCongratulationsModulePresenter extends BaseConfirmationPresenter {
    private static final int GUEST_SORT_OPTION = -1;
    private CheckoutBody checkoutBody;
    private CheckoutResourceManager checkoutResourceManager;
    private AnnualPassesCongratulationsModuleView congratulationsModuleViewView;
    private ExpressCheckoutModel expressCheckoutModel;
    private CommerceCheckoutResourceProvider resourceProvider;

    public APCongratulationsModulePresenter(Bus bus, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, CheckoutBody checkoutBody, CommerceCheckoutDataManager commerceCheckoutDataManager, AnnualPassesCongratulationsModuleView annualPassesCongratulationsModuleView) {
        super(bus);
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.checkoutResourceManager = checkoutResourceManager;
        this.checkoutBody = checkoutBody;
        this.congratulationsModuleViewView = annualPassesCongratulationsModuleView;
        annualPassesCongratulationsModuleView.init(this, checkoutResourceManager);
        this.expressCheckoutModel = commerceCheckoutDataManager.getExpressCheckoutModel();
    }

    public static /* synthetic */ int a(ExpressCheckoutModel.GuestInOrder guestInOrder, ExpressCheckoutModel.GuestInOrder guestInOrder2) {
        if (guestInOrder.getName().getPrimary()) {
            return -1;
        }
        return guestInOrder2.getAge() - guestInOrder.getAge();
    }

    private void addGuest(ExpressCheckoutModel.GuestInOrder.PersonName personName, AnnualPass annualPass, PrecheckoutSelectedAPItem precheckoutSelectedAPItem) {
        if (personName != null) {
            String avatarImageUrl = precheckoutSelectedAPItem != null ? precheckoutSelectedAPItem.getAvatarImageUrl() : null;
            boolean zEquals = precheckoutSelectedAPItem != null ? "swid".equals(precheckoutSelectedAPItem.getGuestIdType()) : false;
            if (this.resourceProvider.isApConfirmationExpireDateEnabled()) {
                this.congratulationsModuleViewView.createGuestPassHolderView(personName.getFullName(), annualPass.getName(), getAnnualExpireDate(annualPass), avatarImageUrl, zEquals, this.resourceProvider.isApConfirmationGuestAvatarEnabled());
            } else {
                this.congratulationsModuleViewView.createGuestPassHolderView(personName.getFullName(), annualPass.getName(), avatarImageUrl, zEquals, this.resourceProvider.isApConfirmationGuestAvatarEnabled());
            }
        }
    }

    private PrecheckoutSelectedAPItem findPrecheckoutSelectedAPItemFromGuestName(ExpressCheckoutModel.GuestInOrder.PersonName personName) {
        for (PrecheckoutSelectedAPItem precheckoutSelectedAPItem : this.checkoutBody.getPrecheckoutSelectedAPItemList()) {
            if (precheckoutSelectedAPItem.getGuestName().d()) {
                PersonName personName2 = (PersonName) precheckoutSelectedAPItem.getGuestName().c();
                String str = (String) personName2.getFirstName().g("");
                String str2 = (String) personName2.getLastName().g("");
                if (str.equals(personName.getFirstName()) && str2.equals(personName.getLastName())) {
                    return precheckoutSelectedAPItem;
                }
            }
        }
        return null;
    }

    private String getAnnualExpireDate(AnnualPass annualPass) {
        Map ticketUpgradeDataMap = annualPass.getTicketUpgradeDataMap();
        return !com.disney.wdpro.commons.utils.d.b(ticketUpgradeDataMap) ? getFormattedExpirationDate(((AnnualPass.TicketUpgradeData) ((Map.Entry) ticketUpgradeDataMap.entrySet().iterator().next()).getValue()).getExpirationDate()) : "";
    }

    private String getFormattedExpirationDate(String str) {
        Date date;
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MocksUtil.SERVICE_DATE_FORMAT, locale);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("MMM dd, yyyy", locale);
        try {
            date = simpleDateFormat.parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            date = null;
        }
        return date != null ? simpleDateFormat2.format(date) : "";
    }

    private void showCongratulationsSection() {
        this.congratulationsModuleViewView.showCongratulationsView(true);
        this.congratulationsModuleViewView.setCongratulationsHeader(this.resourceProvider.getCongratulationsHeader());
        this.congratulationsModuleViewView.setCongratulationsSubheader(this.resourceProvider.getCongratulationsSubheader());
        ExpressCheckoutModel.OrderItem orderItem = (ExpressCheckoutModel.OrderItem) this.expressCheckoutModel.getOrderItems().get(0);
        this.congratulationsModuleViewView.setConfirmationCode(orderItem.getConfirmationNumber());
        this.congratulationsModuleViewView.setConfirmationCodeAccessibility(AccessibilityUtils.buildConfirmationCodeAccessibility(orderItem.getConfirmationNumber(), this.resourceProvider.getZeroAccessibilityText()));
        this.congratulationsModuleViewView.setCongratulationsText(this.resourceProvider.getAPCongratulationsText().replace("[email]", this.expressCheckoutModel.getConfirmationEmail() != null ? this.expressCheckoutModel.getConfirmationEmail() : ""));
    }

    private void showGuestSection() {
        if (com.disney.wdpro.commons.utils.d.b(this.expressCheckoutModel.getGuestsInOrder())) {
            return;
        }
        for (ExpressCheckoutModel.GuestInOrder guestInOrder : g0.q(this.expressCheckoutModel.getGuestsInOrder().values()).x(new Comparator() { // from class: com.disney.wdpro.commercecheckout.ui.mvp.presenters.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return APCongratulationsModulePresenter.a((ExpressCheckoutModel.GuestInOrder) obj, (ExpressCheckoutModel.GuestInOrder) obj2);
            }
        })) {
            for (ExpressCheckoutModel.OrderItem orderItem : this.expressCheckoutModel.getOrderItems()) {
                AnnualPass annualPass = orderItem.getAnnualPass();
                if (annualPass != null && !y.b(annualPass.getName()) && orderItem.getGuestParticipantIdsWithThisOrderItem().contains(guestInOrder.getParticipantId())) {
                    addGuest(guestInOrder.getName(), annualPass, findPrecheckoutSelectedAPItemFromGuestName(guestInOrder.getName()));
                }
            }
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public ConfirmationBaseView getView() {
        return this.congratulationsModuleViewView;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter
    public void onViewInflated() {
        super.onViewInflated();
        ExpressCheckoutModel expressCheckoutModel = this.expressCheckoutModel;
        if (expressCheckoutModel == null || !BookingStatus.BOOKED.equals(expressCheckoutModel.getBookingStatus())) {
            this.congratulationsModuleViewView.showCongratulationsView(false);
        } else {
            showCongratulationsSection();
            showGuestSection();
        }
    }
}
