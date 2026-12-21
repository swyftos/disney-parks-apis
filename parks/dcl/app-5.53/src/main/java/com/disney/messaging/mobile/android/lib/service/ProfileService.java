package com.disney.messaging.mobile.android.lib.service;

import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfileImpl;
import com.disney.messaging.mobile.android.lib.model.guest.ProfileOptions;
import com.disney.messaging.mobile.android.lib.model.guest.impl.GuestImpl;
import com.disney.messaging.mobile.android.lib.util.OutdatedGuestException;
import com.disney.messaging.mobile.android.lib.util.ResponseUtils;
import com.disney.messaging.mobile.android.lib.webService.WebServiceFactory;
import com.disney.messaging.mobile.android.lib.webService.profile.ProfileWebService;
import com.disney.messaging.mobile.android.lib.webService.session.SessionHolder;
import com.google.gson.JsonObject;
import java.io.IOException;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ProfileService {
    private SessionHolder sessionHolder;
    private WebServiceFactory webServiceFactory;

    public ProfileService(WebServiceFactory webServiceFactory, SessionHolder sessionHolder) {
        this.webServiceFactory = webServiceFactory;
        this.sessionHolder = sessionHolder;
    }

    public void createProfile(DeliveryProfileImpl deliveryProfileImpl) throws OutdatedGuestException {
        Response responseExecute;
        try {
            responseExecute = ((ProfileWebService) this.webServiceFactory.getWebService(ProfileWebService.class)).addNewProfile(this.sessionHolder.getExternalId(), this.sessionHolder.getEtag(), deliveryProfileImpl).execute();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            responseExecute = null;
        }
        ResponseUtils.handleGuestWriteError(responseExecute);
        String etag = ResponseUtils.getEtag(responseExecute);
        if (etag != null) {
            this.sessionHolder.setEtag(etag);
        }
        deliveryProfileImpl.setId(ResponseUtils.getNewRecordId(responseExecute));
    }

    public void updateProfile(String str, ProfileOptions profileOptions) throws OutdatedGuestException {
        Response responseExecute;
        DeliveryProfileImpl deliveryProfileImplFindProfileBy = this.sessionHolder.getGuest().findProfileBy(str);
        try {
            responseExecute = ((ProfileWebService) this.webServiceFactory.getWebService(ProfileWebService.class)).updateProfile(this.sessionHolder.getExternalId(), str, this.sessionHolder.getEtag(), profileOptions.toJson()).execute();
        } catch (IOException e) {
            ResponseUtils.handleException(e);
            responseExecute = null;
        }
        ResponseUtils.handleGuestWriteError(responseExecute);
        String etag = ResponseUtils.getEtag(responseExecute);
        if (etag != null) {
            this.sessionHolder.setEtag(etag);
        }
        profileOptions.applyToProfile(deliveryProfileImplFindProfileBy);
    }

    public void setProfileEnabled(String str, boolean z) throws OutdatedGuestException {
        ProfileWebService profileWebService = (ProfileWebService) this.webServiceFactory.getWebService(ProfileWebService.class);
        GuestImpl guest = this.sessionHolder.getGuest();
        if (guest.findProfileBy(str).isEnabled() != z) {
            String externalId = guest.getExternalId();
            Response responseExecute = null;
            try {
                if (z) {
                    responseExecute = profileWebService.enableProfile(externalId, str, this.sessionHolder.getEtag()).execute();
                    ResponseUtils.handleGuestWriteError(responseExecute);
                    guest.enableProfile(str);
                } else {
                    responseExecute = profileWebService.disableProfile(externalId, str, this.sessionHolder.getEtag()).execute();
                    ResponseUtils.handleGuestWriteError(responseExecute);
                    guest.disableProfile(str);
                }
            } catch (IOException e) {
                ResponseUtils.handleException(e);
            }
            String etag = ResponseUtils.getEtag(responseExecute);
            if (etag != null) {
                this.sessionHolder.setEtag(etag);
            }
        }
    }

    public void updateProfileLocation(String str, JsonObject jsonObject) throws Exception {
        if (this.sessionHolder.getGuest().findProfileBy(str) == null) {
            throw new Exception("Delivery profile not found");
        }
        try {
            ResponseUtils.handleHttpError(((ProfileWebService) this.webServiceFactory.getWebService(ProfileWebService.class)).updateProfileLocation(this.sessionHolder.getExternalId(), str, jsonObject).execute());
        } catch (Exception e) {
            ResponseUtils.handleException(e);
        }
    }
}
