package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItemListProvider;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.FriendsAndFamilyManager;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.AssignTicketsModuleView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.AssignTicketItem;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.GuestModuleDelegate;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes35.dex */
public class AssignTicketsModulePresenter extends BaseReviewAndPurchasePresenter implements GuestModuleDelegate {
    private static final int ADULT_DEFAULT = 18;
    private static String DAY_TICKET_FORMAT = "%1$s-Day";
    private List<AssignTicketItem> assignTicketItemList;
    private final AssignTicketsModuleView assignTicketsModuleView;
    private CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent;
    private AssignTicketItem currentAssignTicketItem;
    private FriendsAndFamilyManager friendsAndFamilyManager;
    private CheckoutNavigationHandler navigationHandler;
    private n parkAppConfiguration;
    private ProfileEnvironment profileEnvironment;
    private CommerceCheckoutResourceProvider resourceProvider;
    private final TicketOrderItemListProvider ticketOrderItemListProvider;
    private ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent;
    private boolean withFriendsAndFamily;

    /* JADX INFO: renamed from: com.disney.wdpro.commercecheckout.ui.mvp.presenters.AssignTicketsModulePresenter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$commercecheckout$ui$mvp$model$AssignTicketItem$IdType;

        static {
            int[] iArr = new int[AssignTicketItem.IdType.values().length];
            $SwitchMap$com$disney$wdpro$commercecheckout$ui$mvp$model$AssignTicketItem$IdType = iArr;
            try {
                iArr[AssignTicketItem.IdType.SWID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$commercecheckout$ui$mvp$model$AssignTicketItem$IdType[AssignTicketItem.IdType.XID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$commercecheckout$ui$mvp$model$AssignTicketItem$IdType[AssignTicketItem.IdType.GUID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AssignTicketsModulePresenter(Bus bus, CheckoutNavigationHandler checkoutNavigationHandler, ReviewAndPurchaseListener reviewAndPurchaseListener, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration, CheckoutBody checkoutBody, AssignTicketsModuleView assignTicketsModuleView, FriendsAndFamilyManager friendsAndFamilyManager, n nVar, ProfileEnvironment profileEnvironment, CheckoutResourceManager checkoutResourceManager) {
        super(bus);
        this.reviewAndPurchaseListener = reviewAndPurchaseListener;
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.withFriendsAndFamily = reviewAndPurchaseConfiguration.withFriendsAndFamily();
        this.navigationHandler = checkoutNavigationHandler;
        this.assignTicketItemList = q1.i();
        this.friendsAndFamilyManager = friendsAndFamilyManager;
        this.parkAppConfiguration = nVar;
        this.assignTicketsModuleView = assignTicketsModuleView;
        this.profileEnvironment = profileEnvironment;
        assignTicketsModuleView.init(this, checkoutResourceManager);
        if (checkoutBody instanceof TicketOrderItemListProvider) {
            this.ticketOrderItemListProvider = (TicketOrderItemListProvider) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + TicketOrderItemListProvider.class.getSimpleName());
    }

    private boolean areAllTicketsAssigned() {
        if (this.assignTicketItemList.isEmpty()) {
            return false;
        }
        for (AssignTicketItem assignTicketItem : this.assignTicketItemList) {
            if (isNameMissing(assignTicketItem.getFirstName()) || isNameMissing(assignTicketItem.getLastName())) {
                return false;
            }
        }
        return true;
    }

    private void createAssignTicketsList() {
        if (this.assignTicketItemList.isEmpty()) {
            for (CreateOrderModel.OrderItem orderItem : this.createOrderResponseEvent.getPayload().getOrderItems()) {
                TicketOrderItem ticketOrderItemFindValidTicketOrderItem = findValidTicketOrderItem(orderItem.getOrderItemComponents().getProductInstanceIdsSet(), this.ticketOrderItemListProvider.getTicketOrderItemList());
                if (ticketOrderItemFindValidTicketOrderItem == null || ticketOrderItemFindValidTicketOrderItem.getSaleType() != TicketOrderItem.SaleType.PRIMARY) {
                    this.reviewAndPurchaseListener.showCreateOrderErrorBanner();
                } else {
                    createTicketOrderItemForPrimarySaleType(orderItem, ticketOrderItemFindValidTicketOrderItem);
                }
            }
            Collections.sort(this.assignTicketItemList);
            this.assignTicketsModuleView.setAssignTicketsList(this.assignTicketItemList);
            this.reviewAndPurchaseListener.updateViewState();
        }
    }

    private Map<String, List<AssignTicketItem>> createGuestIdAssignTicketItemsMap() {
        HashMap mapT = t1.t();
        for (AssignTicketItem assignTicketItem : this.assignTicketItemList) {
            String strFindValidId = findValidId(assignTicketItem, mapT.size());
            if (mapT.containsKey(strFindValidId)) {
                ((List) mapT.get(strFindValidId)).add(assignTicketItem);
            } else {
                mapT.put(strFindValidId, q1.l(new AssignTicketItem[]{assignTicketItem}));
            }
        }
        return mapT;
    }

    private List<ExpressCheckoutRequest.Guest> createGuestsList() {
        ExpressCheckoutRequest.Guest.Name name;
        String id;
        String id2;
        Map<String, List<AssignTicketItem>> mapCreateGuestIdAssignTicketItemsMap = createGuestIdAssignTicketItemsMap();
        ArrayList arrayListI = q1.i();
        Iterator<Map.Entry<String, List<AssignTicketItem>>> it = mapCreateGuestIdAssignTicketItemsMap.entrySet().iterator();
        while (it.hasNext()) {
            List<AssignTicketItem> value = it.next().getValue();
            AssignTicketItem assignTicketItem = value.get(0);
            if (this.parkAppConfiguration.h().equals(CommerceHybridConstants.WDW_DESTINATION_CODE)) {
                name = new ExpressCheckoutRequest.Guest.Name(assignTicketItem.getFirstName() + " " + assignTicketItem.getLastName(), "");
            } else {
                name = new ExpressCheckoutRequest.Guest.Name(assignTicketItem.getFirstName(), assignTicketItem.getLastName());
            }
            ExpressCheckoutRequest.Guest.Name name2 = name;
            List<String> itemsAssignedIdList = getItemsAssignedIdList(value);
            String strValueOf = String.valueOf(arrayListI.size());
            String str = assignTicketItem.getFirstName() + " " + assignTicketItem.getLastName();
            if (assignTicketItem.getIdType() == null) {
                assignTicketItem.setIdType(AssignTicketItem.IdType.GUID);
            }
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$commercecheckout$ui$mvp$model$AssignTicketItem$IdType[assignTicketItem.getIdType().ordinal()];
            String id3 = null;
            if (i == 1) {
                id = assignTicketItem.getId();
                id2 = null;
            } else if (i == 2) {
                id2 = null;
                id3 = assignTicketItem.getId();
                id = null;
            } else if (i != 3) {
                id = null;
                id2 = null;
            } else {
                id2 = assignTicketItem.getId();
                id = null;
            }
            arrayListI.add(new ExpressCheckoutRequest.Guest(assignTicketItem.getAge(), str, id2, itemsAssignedIdList, name2, strValueOf, assignTicketItem.isPrimaryUser(), id3, id, (ExpressCheckoutRequest.Address) null, (String) null, (String) null, (String) null, (ExpressCheckoutRequest.Guest.GuestPhone) null, StringUtils.getProfileLink(id, id3, id2, this.profileEnvironment)));
        }
        return arrayListI;
    }

    private void createTicketOrderItemForPrimarySaleType(CreateOrderModel.OrderItem orderItem, TicketOrderItem ticketOrderItem) {
        boolean z = false;
        for (int i = 0; i < orderItem.getOrderItemComponents().getQuantity(); i++) {
            AssignTicketItem assignTicketItem = new AssignTicketItem(orderItem.getId(), "", "", "", Integer.valueOf(ticketOrderItem.getNumOfDays()), ticketOrderItem.getAgeGroup(), this.withFriendsAndFamily);
            String assignTicketTitleText = this.resourceProvider.getAssignTicketTitleText();
            if (y.b(assignTicketTitleText)) {
                assignTicketTitleText = String.format(DAY_TICKET_FORMAT, assignTicketItem.getNumberOfSelectedDays());
            }
            assignTicketItem.setTicketTitleText(assignTicketTitleText);
            if (!z && (ticketOrderItem.getAgeGroup().equals(AgeGroup.ADULT.getCategory()) || ticketOrderItem.getAgeGroup().equals(AgeGroup.ALL_AGES.getCategory()))) {
                String str = (String) this.userIdProfileAndPaymentEvent.getPayload().getName().getFirstName().g("");
                String str2 = (String) this.userIdProfileAndPaymentEvent.getPayload().getName().getLastName().g("");
                assignTicketItem.setFirstName(str);
                assignTicketItem.setLastName(str2);
                if (!str.isEmpty() && !str2.isEmpty()) {
                    assignTicketItem.setFullName(str + " " + str2);
                }
                assignTicketItem.setId(this.userIdProfileAndPaymentEvent.getUserIdentification().getSwid());
                assignTicketItem.setIdType(AssignTicketItem.IdType.SWID);
                Avatar avatar = this.userIdProfileAndPaymentEvent.getPayload().getAvatar();
                if (avatar != null) {
                    assignTicketItem.setAvatarId(avatar.getId());
                    assignTicketItem.setAvatarURL(avatar.getImageAvatar());
                }
                assignTicketItem.setAge(18);
                z = true;
                assignTicketItem.setPrimaryUser(true);
            }
            this.assignTicketItemList.add(assignTicketItem);
        }
    }

    private String findValidId(AssignTicketItem assignTicketItem, int i) {
        if (assignTicketItem.getId() != null) {
            return assignTicketItem.getId();
        }
        return assignTicketItem.getFirstName() + assignTicketItem.getLastName() + i;
    }

    private TicketOrderItem findValidTicketOrderItem(Set<String> set, List<TicketOrderItem> list) {
        for (TicketOrderItem ticketOrderItem : list) {
            if (set.contains(ticketOrderItem.getProductInstanceId())) {
                return ticketOrderItem;
            }
        }
        return null;
    }

    private List<String> getItemsAssignedIdList(List<AssignTicketItem> list) {
        ArrayList arrayListI = q1.i();
        Iterator<AssignTicketItem> it = list.iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getItemId());
        }
        return arrayListI;
    }

    private final String getUpdatedContentDescriptionString(String str, String str2) {
        AgeGroup ageGroup = AgeGroup.CHILD;
        return str.equals(ageGroup.getCategory()) ? str2.replace(AccessibilityUtils.AGE_THROUGH_FORMAT, String.format(this.resourceProvider.getAssignTicketsChildPartyMixThrough(), String.valueOf(ageGroup.getMinAge()), String.valueOf(ageGroup.getMaxAge()))) : str2;
    }

    private boolean isNameMissing(String str) {
        return y.b(str) || str.length() < AssignTicketItem.MIN_ASSIGNMENT_NAME_CHARS;
    }

    private void setCurrentUserIdIfNeeded(UIFriend uIFriend) {
        if (uIFriend.getXid().equals(this.userIdProfileAndPaymentEvent.getUserIdentification().getXid())) {
            this.currentAssignTicketItem.setId(this.userIdProfileAndPaymentEvent.getUserIdentification().getSwid());
            this.currentAssignTicketItem.setIdType(AssignTicketItem.IdType.SWID);
        }
    }

    public void assignFromFriendsAndFamily() {
        UIManagedFriend selectedFriend = this.friendsAndFamilyManager.getSelectedFriend();
        if (selectedFriend != null) {
            this.currentAssignTicketItem.setFullName(selectedFriend.getFullName());
            this.currentAssignTicketItem.setFirstName(selectedFriend.getFirstName());
            this.currentAssignTicketItem.setLastName(selectedFriend.getLastName());
            this.currentAssignTicketItem.setAge(selectedFriend.getAge());
            this.currentAssignTicketItem.setAvatarId(selectedFriend.getAvatarId());
            this.currentAssignTicketItem.setAvatarURL(selectedFriend.getAvatarURL());
            if (selectedFriend instanceof UIManagedFriend) {
                this.currentAssignTicketItem.setId(selectedFriend.getGuid());
                this.currentAssignTicketItem.setIdType(AssignTicketItem.IdType.GUID);
            }
            if (selectedFriend instanceof UIRegisterFriend) {
                this.currentAssignTicketItem.setId(((UIRegisterFriend) selectedFriend).getSwid());
                this.currentAssignTicketItem.setIdType(AssignTicketItem.IdType.SWID);
            }
            setCurrentUserIdIfNeeded(selectedFriend);
            this.friendsAndFamilyManager.clearSelectedFriend();
        }
    }

    public void generateAssignTicketTitle(AssignTicketItem assignTicketItem) {
        String ageGroup = assignTicketItem.getAgeGroup();
        AgeGroup ageGroup2 = AgeGroup.CHILD;
        if (ageGroup.equalsIgnoreCase(ageGroup2.getCategory())) {
            assignTicketItem.setTicketName(String.format(this.resourceProvider.getAssignTicketChildNumberDays(), String.valueOf(assignTicketItem.getTicketTitleText()), String.valueOf(ageGroup2.getMinAge()), String.valueOf(ageGroup2.getMaxAge())));
            return;
        }
        String ageGroup3 = assignTicketItem.getAgeGroup();
        AgeGroup ageGroup4 = AgeGroup.SENIOR;
        if (ageGroup3.equalsIgnoreCase(ageGroup4.getCategory())) {
            assignTicketItem.setTicketName(String.format(this.resourceProvider.getAssignTicketAdultNumberDays(), String.valueOf(assignTicketItem.getTicketTitleText()), String.valueOf(ageGroup4.getMinAge())));
            return;
        }
        String ageGroup5 = assignTicketItem.getAgeGroup();
        AgeGroup ageGroup6 = AgeGroup.ALL_AGES;
        if (ageGroup5.equalsIgnoreCase(ageGroup6.getCategory())) {
            assignTicketItem.setTicketName(String.format(this.resourceProvider.getAssignTicketAdultNumberDays(), String.valueOf(assignTicketItem.getTicketTitleText()), String.valueOf(ageGroup6.getMinAge())));
        } else {
            assignTicketItem.setTicketName(String.format(this.resourceProvider.getAssignTicketAdultNumberDays(), String.valueOf(assignTicketItem.getTicketTitleText()), String.valueOf(AgeGroup.ADULT.getMinAge())));
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.GuestModuleDelegate
    public List<String> getGuestFirstNames() {
        ArrayList arrayList = new ArrayList();
        for (AssignTicketItem assignTicketItem : this.assignTicketItemList) {
            if (!y.b(assignTicketItem.getFirstName())) {
                arrayList.add(assignTicketItem.getFirstName());
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.GuestModuleDelegate
    public List<String> getGuestLastNames() {
        ArrayList arrayList = new ArrayList();
        for (AssignTicketItem assignTicketItem : this.assignTicketItemList) {
            if (!y.b(assignTicketItem.getLastName())) {
                arrayList.add(assignTicketItem.getLastName());
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.GuestModuleDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForExpressCheckout() {
        return createGuestsList();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.GuestModuleDelegate
    public List<ExpressCheckoutRequest.Guest> getGuestListForPaymentValidation() {
        return createGuestsList();
    }

    public List<String> getGuestNames() {
        ArrayList arrayList = new ArrayList();
        for (ExpressCheckoutRequest.Guest guest : getGuestListForExpressCheckout()) {
            if (!y.b(guest.getGuestName())) {
                arrayList.add(guest.getGuestName());
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public String getRequirementUnsatisfiedErrorMessage() {
        return this.resourceProvider.getAssignGuestErrorText();
    }

    public int getTicketSubTitleColor(String str) {
        return str.trim().length() >= AssignTicketItem.MIN_ASSIGNMENT_NAME_CHARS ? this.resourceProvider.getAssignTicketAssignedColor() : this.resourceProvider.getAssignTicketUnassignedColor();
    }

    public String getTicketTitleContentDescription(String str, String str2, String str3) {
        return getUpdatedContentDescriptionString(str3, str.trim().length() >= AssignTicketItem.MIN_ASSIGNMENT_NAME_CHARS ? String.format(this.resourceProvider.getAssignTicketAssignedTo(), str2) : String.format(this.resourceProvider.getAssignTicketAssignTicketTo(), str2));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public ReviewAndPurchaseBaseView getView() {
        return this.assignTicketsModuleView;
    }

    public boolean isShowDisclaimerUnderAssignTickets() {
        return this.parkAppConfiguration.h().equals(CommerceHybridConstants.DLR_DESTINATION_CODE) || this.parkAppConfiguration.h().equals("Disneyland Resort");
    }

    public void launchFriendsAndFamily(AssignTicketItem assignTicketItem) {
        this.reviewAndPurchaseListener.isInResetState(false);
        this.currentAssignTicketItem = assignTicketItem;
        this.navigationHandler.navigateToFriendsAndFamily(assignTicketItem);
    }

    @Subscribe
    public void onBookingServiceLoaded(CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent) {
        if (createOrderResponseEvent.isSuccess()) {
            this.createOrderResponseEvent = createOrderResponseEvent;
            createAssignTicketsList();
        }
    }

    @Subscribe
    public void onProfileLoaded(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        if (userIdProfileAndPaymentEvent.isSuccess()) {
            this.userIdProfileAndPaymentEvent = userIdProfileAndPaymentEvent;
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void onViewInflated() {
        this.assignTicketsModuleView.setAssignTicketsHeader(this.resourceProvider.getAssignTicketsHeader());
        this.assignTicketsModuleView.setAssignTicketsSubHeader(this.resourceProvider.getAssignTicketsSubheader());
        this.assignTicketsModuleView.setAssignTicketsList(this.assignTicketItemList);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public boolean purchaseRequirementSatisfied() {
        return areAllTicketsAssigned();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void reloadData() {
        assignFromFriendsAndFamily();
        this.assignTicketsModuleView.setAssignTicketsList(this.assignTicketItemList);
        this.reviewAndPurchaseListener.updateViewState();
    }

    public void reloadView() {
        this.reviewAndPurchaseListener.updateViewState();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseReviewAndPurchasePresenter
    public void setEnabled(boolean z) {
    }

    public void setFullNameToAssignedTicketItem(AssignTicketItem assignTicketItem, String str, String str2, int i) {
        int length = str.length();
        int i2 = AssignTicketItem.MIN_ASSIGNMENT_NAME_CHARS;
        if (length >= i2) {
            assignTicketItem.setFullName(str2);
        } else {
            if (i < i2 || str.length() >= AssignTicketItem.MIN_ASSIGNMENT_NAME_CHARS) {
                return;
            }
            assignTicketItem.setFullName(null);
        }
    }

    public boolean shouldShowAvatar() {
        return this.parkAppConfiguration.h().equals(CommerceHybridConstants.WDW_DESTINATION_CODE) || this.parkAppConfiguration.h().equals("Walt Disney World");
    }
}
