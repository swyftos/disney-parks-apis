package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.SettablePersonName;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.PrecheckoutSelectedAPItem;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesGuestModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassesRenewalsDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.factory.AnnualPassesGuestListFactory;
import com.disney.wdpro.commercecheckout.ui.utils.PassHolderViewUtils;
import com.disney.wdpro.commercecheckout.ui.views.PassHolderViewItem;
import com.disney.wdpro.commercecheckout.util.SerializablePair;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class AnnualPassesRenewalsDelegate implements AnnualPassGuestDelegate {
    private AnnualPassesGuestListFactory annualPassesGuestListFactory;
    private AnnualPassesCheckoutBody checkoutBody;
    private n parkAppConfiguration;
    private CommerceCheckoutResourceProvider resourceProvider;
    private List<SerializablePair<UserDataContainer, p<String>>> userDataContainerList = new ArrayList();

    public AnnualPassesRenewalsDelegate(n nVar, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutBody checkoutBody) {
        this.parkAppConfiguration = nVar;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.checkoutBody = (AnnualPassesCheckoutBody) checkoutBody;
    }

    public static /* synthetic */ int b(CreateOrderModel.GuestInOrder guestInOrder, CreateOrderModel.GuestInOrder guestInOrder2) {
        return AnnualPassesDelegateUtils.getAge(guestInOrder2.getBirthDate()) - AnnualPassesDelegateUtils.getAge(guestInOrder.getBirthDate());
    }

    private void buildUserDataContainer(AnnualPass annualPass, final CreateOrderModel.GuestInOrder guestInOrder) {
        PrecheckoutSelectedAPItem precheckoutSelectedAPItem;
        UserDataContainer.UserDataContainerBuilder userDataContainerBuilder = new UserDataContainer.UserDataContainerBuilder();
        HashMap map = new HashMap();
        map.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), new Media(guestInOrder.getAvatarImageUrl()));
        userDataContainerBuilder.setPersonName(SettablePersonName.fromPersonName(guestInOrder.getPersonName() != null ? guestInOrder.getPersonName() : new PersonName("", "", "", "", "")));
        userDataContainerBuilder.setAssignedEntitlementId(annualPass.getProductInstanceId());
        CreateOrderModel.GuestInOrder.Address address = guestInOrder.getAddress();
        userDataContainerBuilder.setAddresses(n1.l(new Address[]{address != null ? AnnualPassesDelegateUtils.buildAddress(address) : null}));
        userDataContainerBuilder.setAvatar(new Avatar("id", f0.NAME_PROPERTY, map));
        userDataContainerBuilder.setEmail(guestInOrder.getEmail());
        userDataContainerBuilder.setIdWithType(guestInOrder.getIdWithType());
        userDataContainerBuilder.setPhones(n1.l(new Phone[]{guestInOrder.getPhone()}));
        userDataContainerBuilder.setBirthDate(guestInOrder.getBirthDate());
        userDataContainerBuilder.setGuestLocalId(guestInOrder.getParticipantId());
        p pVarB = p.b(!y.b(annualPass.getName()) ? annualPass.getName() : annualPass.getStandardName());
        if (!d.a(this.checkoutBody.getPrecheckoutSelectedAPItemList()) && (precheckoutSelectedAPItem = (PrecheckoutSelectedAPItem) e0.p(this.checkoutBody.getPrecheckoutSelectedAPItemList()).o(new t() { // from class: am.c
            public final boolean apply(Object obj) {
                return ((PrecheckoutSelectedAPItem) obj).getEntitlementId().equals(guestInOrder.getAssignedEntitlementId());
            }
        }).h()) != null) {
            userDataContainerBuilder.setIsConnectedGuest(precheckoutSelectedAPItem.isConnectedGuest());
        }
        this.userDataContainerList.add(new SerializablePair<>(userDataContainerBuilder.build(), pVarB));
    }

    public static /* synthetic */ boolean c(CreateOrderModel.GuestInOrder guestInOrder) {
        return guestInOrder.getBirthDate() != null;
    }

    private void createUserDataContainer(List<CreateOrderModel.OrderItem> list, Map<String, CreateOrderModel.GuestInOrder> map) {
        if (d.a(list)) {
            return;
        }
        v0<CreateOrderModel.GuestInOrder> v0VarX = e0.p(map.values()).k(new t() { // from class: am.a
            public final boolean apply(Object obj) {
                return AnnualPassesRenewalsDelegate.c((CreateOrderModel.GuestInOrder) obj);
            }
        }).x(new Comparator() { // from class: am.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AnnualPassesRenewalsDelegate.b((CreateOrderModel.GuestInOrder) obj, (CreateOrderModel.GuestInOrder) obj2);
            }
        });
        if (d.a(v0VarX)) {
            v0VarX = e0.p(map.values()).t();
        }
        for (CreateOrderModel.GuestInOrder guestInOrder : v0VarX) {
            for (CreateOrderModel.OrderItem orderItem : list) {
                for (String str : orderItem.getGuestParticipantIdsWithThisOrderItem()) {
                    if (orderItem.getAnnualPass() != null && guestInOrder.getParticipantId().equals(str)) {
                        buildUserDataContainer(orderItem.getAnnualPass(), guestInOrder);
                    }
                }
            }
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<SerializablePair<UserDataContainer, p<String>>> buildUserDataPassholders(CreateOrderModel createOrderModel, Profile profile) {
        this.userDataContainerList = new ArrayList();
        Map<String, CreateOrderModel.GuestInOrder> guests = createOrderModel.getGuests();
        if (guests.isEmpty()) {
            throw new IllegalStateException("There aren't guests for Ap renewals flow.");
        }
        createUserDataContainer(createOrderModel.getOrderItems(), guests);
        return this.userDataContainerList;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<String> getGuestFirstNames() {
        return this.annualPassesGuestListFactory.getGuestFirstNames();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<String> getGuestLastNames() {
        return this.annualPassesGuestListFactory.getGuestLastNames();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForExpressCheckout() {
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForPaymentValidation() {
        return this.annualPassesGuestListFactory.getGuestListForPaymentValidation();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public DemographicData getMasterUserDataContainer() {
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public boolean purchaseRequirementSatisfied(List<SerializablePair<UserDataContainer, p<String>>> list) {
        return true;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public void setAnnualPassesGuestListFactory(AnnualPassesGuestListFactory annualPassesGuestListFactory) {
        this.annualPassesGuestListFactory = annualPassesGuestListFactory;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public void setAssignTicketList(AnnualPassesGuestModuleView annualPassesGuestModuleView, List<SerializablePair<UserDataContainer, p<String>>> list) {
        annualPassesGuestModuleView.clear();
        for (SerializablePair<UserDataContainer, p<String>> serializablePair : list) {
            PassHolderViewItem passHolderViewItemCreatePassHolderViewItemWithCustomDetails = annualPassesGuestModuleView.createPassHolderViewItemWithCustomDetails(serializablePair, this.resourceProvider.getChangePassholderDetailsStringText(), this.resourceProvider.getApHelpDeskPhoneNumber(), this.parkAppConfiguration);
            if (serializablePair.first.isConnectedGuest()) {
                passHolderViewItemCreatePassHolderViewItemWithCustomDetails.setPassholderDetailsVisibility(8);
            } else {
                passHolderViewItemCreatePassHolderViewItemWithCustomDetails.showPassHolderDetailsView();
            }
            PassHolderViewUtils.BuildAvatarView(this.parkAppConfiguration.h(), passHolderViewItemCreatePassHolderViewItemWithCustomDetails, serializablePair.first.getAvatar().getImageAvatar());
        }
    }
}
