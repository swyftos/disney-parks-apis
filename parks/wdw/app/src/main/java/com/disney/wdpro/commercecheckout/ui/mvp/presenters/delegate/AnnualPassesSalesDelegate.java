package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.SettablePersonName;
import com.disney.wdpro.bookingservices.checkout.IdWithType;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.annualpass.PrecheckoutSelectedAPItem;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesGuestModuleView;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassesSalesDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.factory.AnnualPassesGuestListFactory;
import com.disney.wdpro.commercecheckout.ui.utils.PassHolderViewUtils;
import com.disney.wdpro.commercecheckout.ui.views.PassHolderViewItem;
import com.disney.wdpro.commercecheckout.util.AnnualPassGuestUtils;
import com.disney.wdpro.commercecheckout.util.SerializablePair;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import com.google.common.collect.g0;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class AnnualPassesSalesDelegate implements AnnualPassGuestDelegate {
    private static final int GUEST_SORT_OPTION = -1;
    private AnnualPassesGuestListFactory annualPassesGuestListFactory;
    private AuthenticationManager authenticationManager;
    private AnnualPassesCheckoutBody checkoutBody;
    private CheckoutResourceManager checkoutResourceManager;
    private n parkAppConfiguration;
    private x time;
    private List<SerializablePair<UserDataContainer, p<String>>> userDataContainerList = new ArrayList();
    private boolean canUseDemographicDataFromOtherGuest = false;

    public AnnualPassesSalesDelegate(CheckoutBody checkoutBody, AuthenticationManager authenticationManager, x xVar, n nVar, CheckoutResourceManager checkoutResourceManager) {
        this.checkoutBody = (AnnualPassesCheckoutBody) checkoutBody;
        this.authenticationManager = authenticationManager;
        this.time = xVar;
        this.parkAppConfiguration = nVar;
        this.checkoutResourceManager = checkoutResourceManager;
    }

    public static /* synthetic */ int a(PrecheckoutSelectedAPItem precheckoutSelectedAPItem, PrecheckoutSelectedAPItem precheckoutSelectedAPItem2) {
        if ("swid".equals(precheckoutSelectedAPItem.getGuestIdType())) {
            return -1;
        }
        return precheckoutSelectedAPItem2.getAgeGroup().getMaxAge().intValue() - precheckoutSelectedAPItem.getAgeGroup().getMaxAge().intValue();
    }

    private void addAddressFromProfile(UserDataContainer.UserDataContainerBuilder userDataContainerBuilder, Profile profile) {
        DemographicData userDataFromProfileData = AnnualPassesDelegateUtils.getUserDataFromProfileData(profile);
        if (userDataFromProfileData.getAddress() != null) {
            userDataContainerBuilder.setAddresses(q1.l(new Address[]{userDataFromProfileData.getAddress()}));
        }
    }

    private void addDemographicData(PrecheckoutSelectedAPItem precheckoutSelectedAPItem, Profile profile, UserDataContainer.UserDataContainerBuilder userDataContainerBuilder) {
        if (precheckoutSelectedAPItem.getDemographicData() != null && precheckoutSelectedAPItem.getDemographicData().d()) {
            userDataContainerBuilder.setDemographicData((DemographicData) precheckoutSelectedAPItem.getDemographicData().c());
            if (((DemographicData) precheckoutSelectedAPItem.getDemographicData().c()).getAddress() == null && !this.canUseDemographicDataFromOtherGuest) {
                addAddressFromProfile(userDataContainerBuilder, profile);
            }
        } else if (this.authenticationManager.getUserSwid().equals(precheckoutSelectedAPItem.getGuestId())) {
            userDataContainerBuilder.setDemographicData(AnnualPassesDelegateUtils.getUserDataFromProfileData(profile));
        } else if (!this.canUseDemographicDataFromOtherGuest) {
            addAddressFromProfile(userDataContainerBuilder, profile);
        }
        if (precheckoutSelectedAPItem.getAffiliationType() == null || !precheckoutSelectedAPItem.getAffiliationType().d()) {
            return;
        }
        userDataContainerBuilder.setAffiliationType((AffiliationType) precheckoutSelectedAPItem.getAffiliationType().c());
    }

    private SerializablePair<UserDataContainer, p<String>> buildUserDataContainer(AnnualPass annualPass, PrecheckoutSelectedAPItem precheckoutSelectedAPItem, Profile profile) {
        HashMap map = new HashMap();
        map.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), new Media(precheckoutSelectedAPItem.getAvatarImageUrl()));
        String name = "";
        UserDataContainer.UserDataContainerBuilder gender = new UserDataContainer.UserDataContainerBuilder().setAvatar(new Avatar("id", f0.NAME_PROPERTY, map)).setAgeGroup(precheckoutSelectedAPItem.getAgeGroup()).setCanUseMasterData(this.canUseDemographicDataFromOtherGuest).setGender("");
        if (precheckoutSelectedAPItem.getGuestName() != null && precheckoutSelectedAPItem.getGuestName().d()) {
            gender.setPersonName(SettablePersonName.fromPersonName((PersonName) precheckoutSelectedAPItem.getGuestName().c()));
        }
        if (precheckoutSelectedAPItem.getGuestIdType() != null && precheckoutSelectedAPItem.getGuestId() != null) {
            gender.setIdWithType(new IdWithType(UserDataContainer.IdType.findById(precheckoutSelectedAPItem.getGuestIdType()), precheckoutSelectedAPItem.getGuestId()));
        }
        gender.setXid(precheckoutSelectedAPItem.getXid());
        gender.setAssignedEntitlementId(annualPass.getProductInstanceId());
        if (precheckoutSelectedAPItem.getBirthdate() != null) {
            SimpleDateFormat simpleDateFormatY = this.time.y();
            Calendar calendarI = this.time.i();
            try {
                calendarI.setTime(simpleDateFormatY.parse(precheckoutSelectedAPItem.getBirthdate()));
                gender.setBirthDate(calendarI);
            } catch (ParseException e) {
                e.toString();
            }
        }
        gender.setIsMe(this.authenticationManager.getUserSwid().equals(precheckoutSelectedAPItem.getGuestId()));
        addDemographicData(precheckoutSelectedAPItem, profile, gender);
        String strH = this.parkAppConfiguration.h();
        strH.getClass();
        switch (strH) {
            case "Walt Disney World":
            case "WDW":
                name = (annualPass.getWdproName() != null ? annualPass.getWdproName() : annualPass.getStandardName()) + " " + AnnualPassGuestUtils.getAgeRangeDescription(precheckoutSelectedAPItem.getAgeGroup());
                break;
            case "Disneyland Resort":
            case "DLR":
                name = annualPass.getName();
                break;
        }
        return new SerializablePair<>(gender.build(), p.b(name));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<SerializablePair<UserDataContainer, p<String>>> buildUserDataPassholders(CreateOrderModel createOrderModel, Profile profile) {
        y0 y0VarS = y0.s(createOrderModel.getOrderItems());
        this.userDataContainerList = new ArrayList();
        y0<PrecheckoutSelectedAPItem> y0VarX = g0.q(this.checkoutBody.getPrecheckoutSelectedAPItemList()).x(new Comparator() { // from class: tm.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AnnualPassesSalesDelegate.a((PrecheckoutSelectedAPItem) obj, (PrecheckoutSelectedAPItem) obj2);
            }
        });
        if (!d.a(y0VarX)) {
            for (PrecheckoutSelectedAPItem precheckoutSelectedAPItem : y0VarX) {
                i3 i3VarJ = y0VarS.j();
                while (i3VarJ.hasNext()) {
                    AnnualPass annualPass = ((CreateOrderModel.OrderItem) i3VarJ.next()).getAnnualPass();
                    if (annualPass != null && annualPass.getProductInstanceId().equals(precheckoutSelectedAPItem.getProductInstanceId())) {
                        this.userDataContainerList.add(buildUserDataContainer(annualPass, precheckoutSelectedAPItem, profile));
                        this.canUseDemographicDataFromOtherGuest = true;
                    }
                }
            }
        }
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
        return this.annualPassesGuestListFactory.getGuestList();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForPaymentValidation() {
        return this.annualPassesGuestListFactory.getGuestListForPaymentValidation();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public DemographicData getMasterUserDataContainer() {
        if (this.userDataContainerList.isEmpty() || !this.userDataContainerList.get(0).first.getUserDataFromContainer().isUserDemographicDataAvailable()) {
            return null;
        }
        return AnnualPassesDelegateUtils.getDemographicData(this.userDataContainerList.get(0).first.getUserDataFromContainer());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.AnnualPassGuestDelegate
    public boolean purchaseRequirementSatisfied(List<SerializablePair<UserDataContainer, p<String>>> list) {
        Iterator<SerializablePair<UserDataContainer, p<String>>> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().first.getUserDataFromContainer().isUserDemographicDataAvailable()) {
                return false;
            }
        }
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
            boolean zIsUserDemographicDataAvailable = serializablePair.first.getUserDataFromContainer().isUserDemographicDataAvailable();
            PassHolderViewItem passHolderViewItemCreatePassHolderViewItem = annualPassesGuestModuleView.createPassHolderViewItem(serializablePair, "", this.parkAppConfiguration);
            annualPassesGuestModuleView.showError(!zIsUserDemographicDataAvailable);
            if (zIsUserDemographicDataAvailable) {
                annualPassesGuestModuleView.setupPassholderDetailsView(passHolderViewItemCreatePassHolderViewItem, serializablePair.first);
            } else {
                annualPassesGuestModuleView.setAddPassholderViewItemText(passHolderViewItemCreatePassHolderViewItem);
                passHolderViewItemCreatePassHolderViewItem.showAddPassHolderView();
            }
            PassHolderViewUtils.BuildAvatarView(this.parkAppConfiguration.h(), passHolderViewItemCreatePassHolderViewItem, serializablePair.first.getAvatar().getImageAvatar());
        }
    }
}
