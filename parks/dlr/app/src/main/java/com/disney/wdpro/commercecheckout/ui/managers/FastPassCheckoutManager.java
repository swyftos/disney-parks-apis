package com.disney.wdpro.commercecheckout.ui.managers;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.bookingservices.model.GuestType;
import com.disney.wdpro.bookingservices.model.fastpass.order.FastPassCheckoutBody;
import com.disney.wdpro.bookingservices.model.fastpass.order.FastPassOrderItem;
import com.disney.wdpro.bookingservices.model.fastpass.products.FastPassProductState;
import com.disney.wdpro.bookingservices.model.fastpass.products.FastPassProductType;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.mvp.mapper.OrderItemDataMapper;
import com.disney.wdpro.commercecheckout.ui.mvp.model.FastPassTicketBrickUIModel;
import com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoader;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Observable;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FastPassCheckoutManager extends Observable {
    private Object[] assignmentMask;
    private List<Avatar> avatars = n1.i();
    private final Bus bus;
    private String checkoutId;
    private final CommerceCheckoutAvatarLoader commerceCheckoutAvatarLoader;
    private FastPassProductState fastPassProductState;
    private List<FastPassOrderItem> fpBundleOrderItems;
    private LinkedHashMap<String, ExpressCheckoutRequest.Guest> guestAssignmentMap;
    private boolean isRegisteredOnBus;
    private final OrderItemDataMapper orderItemDataMapper;
    private ProfileEnvironment profileEnvironment;
    private CommerceCheckoutResourceProvider resourceProvider;
    private final Resources resources;
    private ReviewAndPurchaseListener reviewAndPurchaseListener;
    private FastPassTicketBrickUIModel[] uiModels;

    public static class OrderItemDataParsedResponseEvent {
        private final FastPassTicketBrickUIModel[] parsedData;

        public OrderItemDataParsedResponseEvent(FastPassTicketBrickUIModel[] fastPassTicketBrickUIModelArr) {
            this.parsedData = (FastPassTicketBrickUIModel[]) Arrays.copyOf(fastPassTicketBrickUIModelArr, fastPassTicketBrickUIModelArr.length);
        }

        public FastPassTicketBrickUIModel[] getParsedData() {
            return (FastPassTicketBrickUIModel[]) this.parsedData.clone();
        }
    }

    @Inject
    public FastPassCheckoutManager(Context context, Bus bus, OrderItemDataMapper orderItemDataMapper, CommerceCheckoutAvatarLoader commerceCheckoutAvatarLoader, ProfileEnvironment profileEnvironment) {
        this.bus = bus;
        this.orderItemDataMapper = orderItemDataMapper;
        this.resources = context.getResources();
        this.commerceCheckoutAvatarLoader = commerceCheckoutAvatarLoader;
        this.profileEnvironment = profileEnvironment;
    }

    private void safeRegisterBus(boolean z) {
        if (z) {
            if (this.isRegisteredOnBus) {
                return;
            }
            this.bus.register(this);
            this.isRegisteredOnBus = true;
            return;
        }
        if (this.isRegisteredOnBus) {
            this.bus.unregister(this);
            this.isRegisteredOnBus = false;
        }
    }

    private boolean validateData(CreateOrderModel.OrderItem orderItem) {
        CreateOrderModel.FastPassItem fastPassProductItem = orderItem.getFastPassProductItem();
        return (fastPassProductItem == null || d.a(fastPassProductItem.getFacilities()) || d.a(fastPassProductItem.getPolicyIds()) || d.a(fastPassProductItem.getGuests())) ? false : true;
    }

    public String getAnimationFileName() {
        for (FastPassTicketBrickUIModel fastPassTicketBrickUIModel : this.uiModels) {
            FastPassProductType fastPassProductType = FastPassProductType.ALL_ACCESS;
            if (fastPassProductType.equals(fastPassTicketBrickUIModel.fastPassProductType)) {
                return fastPassProductType.getAnimationFileName();
            }
        }
        return FastPassProductType.ON_DEMAND_BUNDLE.getAnimationFileName();
    }

    public List<Avatar> getAvatars() {
        return this.avatars;
    }

    public String getCheckoutId() {
        return this.checkoutId;
    }

    public FastPassTicketBrickUIModel getFastPassTicketBrickUIModelForPresenter() throws IllegalStateException {
        return this.uiModels[getOrderItemIndex()];
    }

    public List<ExpressCheckoutRequest.Guest> getGuestList() {
        ArrayList arrayListI = n1.i();
        if (!d.b(this.guestAssignmentMap) && !this.guestAssignmentMap.isEmpty()) {
            arrayListI.addAll(this.guestAssignmentMap.values());
        }
        return arrayListI;
    }

    public int getOrderItemIndex() throws IllegalStateException {
        int i = 0;
        while (true) {
            Object[] objArr = this.assignmentMask;
            if (i >= objArr.length) {
                throw new IllegalStateException("Incorrect number of presenter added to the checkout flow.");
            }
            if (objArr[i] == null) {
                objArr[i] = new Object();
                return i;
            }
            i++;
        }
    }

    public void init(FastPassCheckoutBody fastPassCheckoutBody, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, ReviewAndPurchaseListener reviewAndPurchaseListener) {
        this.reviewAndPurchaseListener = reviewAndPurchaseListener;
        ArrayList arrayListJ = n1.j(fastPassCheckoutBody.getOrderItems());
        this.fpBundleOrderItems = arrayListJ;
        this.assignmentMask = new Object[arrayListJ.size()];
        this.resourceProvider = commerceCheckoutResourceProvider;
        this.fastPassProductState = fastPassCheckoutBody.getProductState();
        this.checkoutId = fastPassCheckoutBody.getCheckoutId();
        safeRegisterBus(true);
    }

    @Subscribe
    public void onAvatarsLoaded(CommerceCheckoutAvatarLoader.CommerceCheckoutAvatarLoadEvent commerceCheckoutAvatarLoadEvent) {
        safeRegisterBus(false);
        if (commerceCheckoutAvatarLoadEvent.isSuccess()) {
            this.avatars = commerceCheckoutAvatarLoadEvent.getPayload();
        }
        setChanged();
        notifyObservers();
    }

    @Subscribe
    public void onBookingServiceLoaded(CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent) {
        String id;
        String id2;
        String id3;
        if (createOrderResponseEvent.isSuccess()) {
            Set setF = t2.f();
            CreateOrderModel payload = createOrderResponseEvent.getPayload();
            v0 v0VarR = v0.r(payload.getOrderItems());
            if (this.fpBundleOrderItems.size() != v0VarR.size()) {
                this.reviewAndPurchaseListener.showCreateOrderErrorBanner();
                return;
            }
            this.uiModels = new FastPassTicketBrickUIModel[v0VarR.size()];
            this.guestAssignmentMap = q1.x();
            String str = null;
            int i = 0;
            for (int i2 = 0; i2 < v0VarR.size(); i2++) {
                CreateOrderModel.OrderItem orderItem = (CreateOrderModel.OrderItem) v0VarR.get(i2);
                if (!validateData(orderItem)) {
                    this.reviewAndPurchaseListener.showCreateOrderErrorBanner();
                    return;
                }
                CreateOrderModel.FastPassItem fastPassProductItem = orderItem.getFastPassProductItem();
                if (fastPassProductItem != null) {
                    String validityStartDate = fastPassProductItem.getValidityStartDate();
                    try {
                        this.uiModels[i2] = this.orderItemDataMapper.transform(fastPassProductItem, payload.getPricing(), str == null || !str.equals(validityStartDate), this.fastPassProductState, this.resourceProvider, this.resources, payload.getFastPassPolicies());
                        for (CreateOrderModel.FastPassItem.GuestModel guestModel : fastPassProductItem.getGuests()) {
                            setF.add(guestModel.getAvatarImage());
                            String id4 = guestModel.getId();
                            if (this.guestAssignmentMap.containsKey(id4)) {
                                this.guestAssignmentMap.get(id4).getItemsAssigned().add(orderItem.getId());
                            } else {
                                String strValueOf = String.valueOf(i);
                                i++;
                                GuestType typeId = guestModel.getTypeId();
                                GuestType guestType = GuestType.SWID;
                                if (typeId == guestType) {
                                    id3 = guestModel.getId();
                                    id = null;
                                    id2 = null;
                                } else {
                                    if (guestModel.getTypeId() == GuestType.XID) {
                                        id2 = guestModel.getId();
                                        id = null;
                                    } else {
                                        id = guestModel.getTypeId() == GuestType.GUID ? guestModel.getId() : null;
                                        id2 = null;
                                    }
                                    id3 = null;
                                }
                                this.guestAssignmentMap.put(id4, new ExpressCheckoutRequest.Guest(0, guestModel.getFullName(), id, n1.l(new String[]{orderItem.getId()}), new ExpressCheckoutRequest.Guest.Name(guestModel.getFirstName(), guestModel.getLastName()), strValueOf, guestModel.getTypeId() == guestType, id2, id3, (ExpressCheckoutRequest.Address) null, (String) null, (String) null, (String) null, (ExpressCheckoutRequest.Guest.GuestPhone) null, StringUtils.getProfileLink(id3, id2, id, this.profileEnvironment)));
                            }
                        }
                        str = validityStartDate;
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.reviewAndPurchaseListener.showCreateOrderErrorBanner();
                        return;
                    }
                }
            }
            this.commerceCheckoutAvatarLoader.getAvatarEntries();
            this.bus.post(new OrderItemDataParsedResponseEvent(this.uiModels));
        }
    }

    public void release() {
        safeRegisterBus(false);
    }
}
