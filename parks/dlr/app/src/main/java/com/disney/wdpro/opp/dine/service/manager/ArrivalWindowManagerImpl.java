package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowError;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ArrivalWindowManagerImpl implements ArrivalWindowManager {
    private final ArrivalWindowServiceApiClient arrivalWindowServiceApiClient;

    @Inject
    public ArrivalWindowManagerImpl(ArrivalWindowServiceApiClient arrivalWindowServiceApiClient) {
        this.arrivalWindowServiceApiClient = arrivalWindowServiceApiClient;
    }

    private <T extends ArrivalWindowResponseEvent> T handleAtwResponseException(T t, j0 j0Var) {
        ArrivalWindowError.Error error;
        t.setException(j0Var);
        if ((j0Var.getServiceError() instanceof ArrivalWindowError) && (error = ((ArrivalWindowError) j0Var.getServiceError()).getError()) != null) {
            try {
                t.setErrorCode(Integer.parseInt(error.getCode()));
            } catch (NumberFormatException unused) {
                error.getCode();
            }
            t.setErrorStatus(error.getStatus());
            t.setErrorMessage(error.getDescription());
        }
        return t;
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.CancelArrivalWindowEvent cancelArrivalWindow(String str) {
        ArrivalWindowManager.CancelArrivalWindowEvent cancelArrivalWindowEvent = new ArrivalWindowManager.CancelArrivalWindowEvent();
        try {
            cancelArrivalWindowEvent.setResult(this.arrivalWindowServiceApiClient.cancelArrivalWindow(str));
            return cancelArrivalWindowEvent;
        } catch (j0 e) {
            return (ArrivalWindowManager.CancelArrivalWindowEvent) handleAtwResponseException(cancelArrivalWindowEvent, e);
        } catch (IOException e2) {
            cancelArrivalWindowEvent.setException(e2);
            return cancelArrivalWindowEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.FreezeArrivalWindowEvent freezeArrivalWindow(String str, String str2, String str3) {
        ArrivalWindowManager.FreezeArrivalWindowEvent freezeArrivalWindowEvent = new ArrivalWindowManager.FreezeArrivalWindowEvent();
        try {
            freezeArrivalWindowEvent.setResult(this.arrivalWindowServiceApiClient.freezeArrivalWindow(str2, str, str3));
            return freezeArrivalWindowEvent;
        } catch (j0 e) {
            return (ArrivalWindowManager.FreezeArrivalWindowEvent) handleAtwResponseException(freezeArrivalWindowEvent, e);
        } catch (IOException e2) {
            freezeArrivalWindowEvent.setException(e2);
            return freezeArrivalWindowEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ArrivalWindowEvent getAllArrivalWindows() {
        ArrivalWindowManager.ArrivalWindowEvent arrivalWindowEvent = new ArrivalWindowManager.ArrivalWindowEvent();
        try {
            arrivalWindowEvent.setResult(this.arrivalWindowServiceApiClient.getAllArrivalWindows());
            return arrivalWindowEvent;
        } catch (j0 e) {
            return (ArrivalWindowManager.ArrivalWindowEvent) handleAtwResponseException(arrivalWindowEvent, e);
        } catch (IOException e2) {
            arrivalWindowEvent.setException(e2);
            return arrivalWindowEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ArrivalWindowByFacilityEvent getArrivalWindowsByFacility(String str, String str2) {
        return getArrivalWindowsByFacility(str, str2, true);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ThawArrivalWindowEvent thawArrivalWindows(String str, String str2) {
        ArrivalWindowManager.ThawArrivalWindowEvent thawArrivalWindowEvent = new ArrivalWindowManager.ThawArrivalWindowEvent();
        try {
            thawArrivalWindowEvent.setResult(this.arrivalWindowServiceApiClient.thawArrivalWindows(str, str2));
            return thawArrivalWindowEvent;
        } catch (j0 e) {
            return (ArrivalWindowManager.ThawArrivalWindowEvent) handleAtwResponseException(thawArrivalWindowEvent, e);
        } catch (IOException e2) {
            thawArrivalWindowEvent.setException(e2);
            return thawArrivalWindowEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ArrivalWindowByFacilityEvent getArrivalWindowsByFacility(String str, String str2, boolean z) {
        return getArrivalWindowsByFacility(str, str2, null, null, z);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ArrivalWindowByFacilityEvent getArrivalWindowsByFacility(String str, String str2, String str3, String str4) {
        return getArrivalWindowsByFacility(str, str2, str3, str4, true);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ArrivalWindowByFacilityEvent getArrivalWindowsByFacility(String str, String str2, String str3, String str4, boolean z) {
        ArrivalWindowManager.ArrivalWindowByFacilityEvent arrivalWindowByFacilityEvent = new ArrivalWindowManager.ArrivalWindowByFacilityEvent();
        try {
            arrivalWindowByFacilityEvent.setResult(this.arrivalWindowServiceApiClient.getArrivalWindowsByFacility(str, str2, str3, str4, z));
            return arrivalWindowByFacilityEvent;
        } catch (IOException e) {
            arrivalWindowByFacilityEvent.setException(e);
            return arrivalWindowByFacilityEvent;
        } catch (j0 e2) {
            return (ArrivalWindowManager.ArrivalWindowByFacilityEvent) handleAtwResponseException(arrivalWindowByFacilityEvent, e2);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ArrivalWindowEvent getAllArrivalWindows(String str, String str2) {
        ArrivalWindowManager.ArrivalWindowEvent arrivalWindowEvent = new ArrivalWindowManager.ArrivalWindowEvent();
        try {
            arrivalWindowEvent.setResult(this.arrivalWindowServiceApiClient.getAllArrivalWindows(str, str2));
            return arrivalWindowEvent;
        } catch (j0 e) {
            return (ArrivalWindowManager.ArrivalWindowEvent) handleAtwResponseException(arrivalWindowEvent, e);
        } catch (IOException e2) {
            arrivalWindowEvent.setException(e2);
            return arrivalWindowEvent;
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager
    public ArrivalWindowManager.ThawArrivalWindowEvent thawArrivalWindows(String str) {
        return thawArrivalWindows(str, null);
    }
}
