package com.disney.wdpro.opp.dine.service.manager;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.g0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowRequestModel;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryCouponUserSelection;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityWrapper;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.opp.dine.data.services.order.model.PlaceOrderInfoWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PlaceOrderError;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.gating.GuestEligibility;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromotionsResponse;
import com.disney.wdpro.opp.dine.service.util.ServiceErrorUtil;
import com.disney.wdpro.opp.dine.util.ProfileManagerJavaHelper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.common.base.p;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import x4.e;

/* JADX INFO: loaded from: classes15.dex */
public class MobileOrderManagerImpl implements MobileOrderManager {
    private final ArrivalWindowServiceApiClient arrivalWindowServiceApiClient;
    private final AuthenticationManager authenticationManager;
    private final MobileOrderApiClient mobileOrderApiClient;
    private final ProfileManager profileManager;
    private final x time;

    @Inject
    public MobileOrderManagerImpl(MobileOrderApiClient mobileOrderApiClient, ArrivalWindowServiceApiClient arrivalWindowServiceApiClient, AuthenticationManager authenticationManager, x xVar, ProfileManager profileManager) {
        this.mobileOrderApiClient = mobileOrderApiClient;
        this.arrivalWindowServiceApiClient = arrivalWindowServiceApiClient;
        this.authenticationManager = authenticationManager;
        this.time = xVar;
        this.profileManager = profileManager;
    }

    private MobileOrderManager.PlaceOrderEvent handleMooPlaceOrderResponseException(MobileOrderManager.PlaceOrderEvent placeOrderEvent, i0 i0Var) {
        MobileOrderManager.PlaceOrderEvent placeOrderEvent2 = (MobileOrderManager.PlaceOrderEvent) handleMooResponseException(placeOrderEvent, i0Var);
        if (i0Var.getServiceError() instanceof PlaceOrderError) {
            List<? extends g0.a> errors = ((PlaceOrderError) i0Var.getServiceError()).getErrors();
            if (errors != null) {
                placeOrderEvent2.setMooErrors(errors);
            }
            PlaceOrderError.Error error = (PlaceOrderError.Error) ServiceErrorUtil.getErrorCodeFromMooErrors(errors).b;
            if (error != null) {
                placeOrderEvent2.setOfferId(error.getOfferId());
                placeOrderEvent2.setBookingId(error.getBookingId());
            }
        }
        return placeOrderEvent2;
    }

    private <T extends ErrorResponseEvent> T handleMooResponseException(T t, i0 i0Var) {
        t.setException(i0Var);
        if (i0Var.getServiceError() instanceof g0) {
            e<Integer, g0.a> errorCodeFromMooErrors = ServiceErrorUtil.getErrorCodeFromMooErrors(((g0) i0Var.getServiceError()).getErrors());
            Integer num = (Integer) errorCodeFromMooErrors.a;
            if (num != null) {
                t.setErrorCode(num.intValue());
            }
            g0.a aVar = (g0.a) errorCodeFromMooErrors.b;
            if (aVar != null) {
                t.setErrorMessage(aVar.getMessage());
            }
        }
        return t;
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.CurrentPromotionsEvent fetchCurrentPromotions() {
        MobileOrderManager.CurrentPromotionsEvent currentPromotionsEvent = new MobileOrderManager.CurrentPromotionsEvent();
        try {
            GuestPromotionsResponse currentPromotions = this.mobileOrderApiClient.getCurrentPromotions(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager));
            if (currentPromotions == null || currentPromotions.getPromotions() == null) {
                return currentPromotionsEvent;
            }
            currentPromotionsEvent.setResult(currentPromotions.getPromotions());
            return currentPromotionsEvent;
        } catch (i0 e) {
            return (MobileOrderManager.CurrentPromotionsEvent) handleMooResponseException(currentPromotionsEvent, e);
        } catch (IOException e2) {
            currentPromotionsEvent.setException(e2);
            return currentPromotionsEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.FacilityMenuEvent fetchFacilityMenu(String str) {
        return fetchFacilityMenu(str, null, null);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.AuthTokenEvent getAuthToken(boolean z) {
        MobileOrderManager.AuthTokenEvent authTokenEvent = new MobileOrderManager.AuthTokenEvent();
        try {
            AuthenticationManager authenticationManager = this.authenticationManager;
            authTokenEvent.setResult(authenticationManager.getAuthToken("com.disney.android.guest", com.disney.wdpro.fnb.commons.util.a.a(authenticationManager), z));
            authTokenEvent.setDpayHighTrustError(z);
            return authTokenEvent;
        } catch (AuthenticatorException e) {
            authTokenEvent.setException(e);
            return authTokenEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.DinePlanEvent getDinePlanEligibility(Date date) {
        MobileOrderManager.DinePlanEvent dinePlanEvent = new MobileOrderManager.DinePlanEvent();
        try {
            dinePlanEvent.setResult(this.mobileOrderApiClient.getDinePlanEligibility(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), ProfileManagerJavaHelper.getAggregatedProfileBlocking(this.profileManager).getXid(), this.time.y().format(date)));
            return dinePlanEvent;
        } catch (Exception e) {
            dinePlanEvent.setException(e);
            return dinePlanEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.LocationSettingsEvent getLocationSettings(String str) {
        MobileOrderManager.LocationSettingsEvent locationSettingsEvent = new MobileOrderManager.LocationSettingsEvent();
        try {
            locationSettingsEvent.setResult(this.mobileOrderApiClient.getFacilitySettings(str));
            return locationSettingsEvent;
        } catch (i0 e) {
            return (MobileOrderManager.LocationSettingsEvent) handleMooResponseException(locationSettingsEvent, e);
        } catch (IOException e2) {
            locationSettingsEvent.setException(e2);
            return locationSettingsEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.GuestEligibilityEvent getMobileOrderGuestEligibility() {
        MobileOrderManager.GuestEligibilityEvent guestEligibilityEvent = new MobileOrderManager.GuestEligibilityEvent();
        try {
            GuestEligibility mobileOrderGuestEligibility = this.mobileOrderApiClient.getMobileOrderGuestEligibility(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager));
            if (mobileOrderGuestEligibility == null) {
                return guestEligibilityEvent;
            }
            guestEligibilityEvent.setResult(mobileOrderGuestEligibility);
            return guestEligibilityEvent;
        } catch (IOException e) {
            guestEligibilityEvent.setException(e);
            return guestEligibilityEvent;
        } catch (i0 e2) {
            return (MobileOrderManager.GuestEligibilityEvent) handleMooResponseException(guestEligibilityEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.OrderTotalEvent getOrderTotal(OrderTotalRequestWrapper orderTotalRequestWrapper) {
        MobileOrderManager.OrderTotalEvent orderTotalEvent = new MobileOrderManager.OrderTotalEvent();
        try {
            orderTotalRequestWrapper.setSwid(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager));
            orderTotalEvent.setResult(this.mobileOrderApiClient.getOrderTotal(orderTotalRequestWrapper));
            return orderTotalEvent;
        } catch (IOException e) {
            orderTotalEvent.setException(e);
            return orderTotalEvent;
        } catch (i0 e2) {
            return (MobileOrderManager.OrderTotalEvent) handleMooResponseException(orderTotalEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.PlaceOrderEvent placeOrder(Cart cart, DinePlan dinePlan, PlaceOrderInfoWrapper placeOrderInfoWrapper) {
        MobileOrderManager.PlaceOrderEvent placeOrderEvent = new MobileOrderManager.PlaceOrderEvent();
        try {
            p pVarPlaceOrder = this.mobileOrderApiClient.placeOrder(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), cart, dinePlan, placeOrderInfoWrapper);
            if (!pVarPlaceOrder.d()) {
                return placeOrderEvent;
            }
            placeOrderEvent.setResult((OppOrder) pVarPlaceOrder.c());
            return placeOrderEvent;
        } catch (i0 e) {
            return handleMooPlaceOrderResponseException(placeOrderEvent, e);
        } catch (IOException e2) {
            placeOrderEvent.setException(e2);
            return placeOrderEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.RejectOrderEvent rejectOrder(String str, String str2, String str3, String str4, String str5) {
        MobileOrderManager.RejectOrderEvent rejectOrderEvent = new MobileOrderManager.RejectOrderEvent();
        try {
            rejectOrderEvent.setResult(this.mobileOrderApiClient.rejectOrder(str, str2, str3, str4, str5));
            return rejectOrderEvent;
        } catch (IOException e) {
            rejectOrderEvent.setException(e);
            return rejectOrderEvent;
        } catch (i0 e2) {
            return (MobileOrderManager.RejectOrderEvent) handleMooResponseException(rejectOrderEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.DinePlanOptionChangeEvent requestChangeDinePlanOption(Cart cart, DinePlan dinePlan, CartEntry cartEntry, CartEntryCouponUserSelection cartEntryCouponUserSelection, String str) {
        MobileOrderManager.DinePlanOptionChangeEvent dinePlanOptionChangeEvent = new MobileOrderManager.DinePlanOptionChangeEvent();
        try {
            dinePlanOptionChangeEvent.setResult(this.mobileOrderApiClient.changeDinePlanSelection(cart, dinePlan, cartEntry, cartEntryCouponUserSelection, str));
            return dinePlanOptionChangeEvent;
        } catch (Exception e) {
            dinePlanOptionChangeEvent.setException(e);
            return dinePlanOptionChangeEvent;
        } catch (i0 e2) {
            return (MobileOrderManager.DinePlanOptionChangeEvent) handleMooResponseException(dinePlanOptionChangeEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.DinePlanApplicabilityEvent requestDinePlanApplicability(Cart cart, DinePlan dinePlan, String str) {
        DinePlanApplicability dinePlanApplicabilityApplyDinePlanApplicability;
        MobileOrderManager.DinePlanApplicabilityEvent dinePlanApplicabilityEvent = new MobileOrderManager.DinePlanApplicabilityEvent();
        try {
            if (cart.couponsModifiedByUser()) {
                dinePlanApplicabilityEvent.setCustomApplicability(true);
                dinePlanApplicabilityApplyDinePlanApplicability = this.mobileOrderApiClient.applyCustomDinePlanApplicability(cart, dinePlan, str);
            } else {
                dinePlanApplicabilityApplyDinePlanApplicability = this.mobileOrderApiClient.applyDinePlanApplicability(cart, dinePlan, str);
            }
            dinePlanApplicabilityEvent.setResult(dinePlanApplicabilityApplyDinePlanApplicability);
            return dinePlanApplicabilityEvent;
        } catch (Exception e) {
            dinePlanApplicabilityEvent.setException(e);
            return dinePlanApplicabilityEvent;
        } catch (i0 e2) {
            return (MobileOrderManager.DinePlanApplicabilityEvent) handleMooResponseException(dinePlanApplicabilityEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.UpdateArrivalWindowEvent updateArrivalWindows(ModifyArrivalWindowRequestModel modifyArrivalWindowRequestModel) {
        MobileOrderManager.UpdateArrivalWindowEvent updateArrivalWindowEvent = new MobileOrderManager.UpdateArrivalWindowEvent();
        try {
            updateArrivalWindowEvent.setResult(this.arrivalWindowServiceApiClient.modifyGuestArrivalWindow(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), modifyArrivalWindowRequestModel));
            return updateArrivalWindowEvent;
        } catch (IOException e) {
            updateArrivalWindowEvent.setException(e);
            return updateArrivalWindowEvent;
        } catch (i0 e2) {
            return (MobileOrderManager.UpdateArrivalWindowEvent) handleMooResponseException(updateArrivalWindowEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.MobileOrderManager
    public MobileOrderManager.FacilityMenuEvent fetchFacilityMenu(String str, String str2, String str3) {
        MobileOrderManager.FacilityMenuEvent facilityMenuEvent = new MobileOrderManager.FacilityMenuEvent();
        try {
            FacilityWrapper facilityMenu = this.mobileOrderApiClient.getFacilityMenu(str, com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager), str2, str3);
            if (facilityMenu.getErrorCode() != null && facilityMenu.getErrorCode().intValue() == -2) {
                facilityMenuEvent.errorCode = -2;
                facilityMenuEvent.setException(facilityMenu.getErrorThrowable());
                return facilityMenuEvent;
            }
            Facility facility = facilityMenu.getFacility();
            if (facility == null) {
                return facilityMenuEvent;
            }
            if (!facility.hasActiveMealPeriod()) {
                facilityMenuEvent.setResult(facility);
                return facilityMenuEvent;
            }
            if (facility.getFacilityMenu().isOrdersEnabled()) {
                facilityMenuEvent.setResult(facility);
                return facilityMenuEvent;
            }
            facilityMenuEvent.setException(new Throwable("Orders are not enabled for this menu"));
            facilityMenuEvent.setErrorCode(103);
            return facilityMenuEvent;
        } catch (i0 e) {
            MobileOrderManager.FacilityMenuEvent facilityMenuEvent2 = (MobileOrderManager.FacilityMenuEvent) handleMooResponseException(facilityMenuEvent, e);
            facilityMenuEvent2.setMenuGatingErrors(e);
            return facilityMenuEvent2;
        } catch (IOException e2) {
            facilityMenuEvent.setException(e2);
            return facilityMenuEvent;
        }
    }
}
