package com.disney.wdpro.ticketsandpasses.service.api.tms;

import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.ListOfSellableProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.DirtyWordCheck;
import com.disney.wdpro.ticketsandpasses.service.model.tms.EntitlementResponse;
import com.disney.wdpro.ticketsandpasses.service.model.tms.GuestShareRequestContext;
import com.disney.wdpro.ticketsandpasses.service.model.tms.GuestShareResponseContext;
import com.disney.wdpro.ticketsandpasses.service.model.tms.LinkEntitlementGuestRequest;
import com.disney.wdpro.ticketsandpasses.service.model.tms.NicknameResource;
import com.disney.wdpro.ticketsandpasses.service.model.tms.NicknameResourceResponse;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface TicketsAndPassesTmsApiClient {
    NicknameResourceResponse assignTicketNickname(String str, NicknameResource nicknameResource) throws IOException;

    DirtyWordCheck checkDirtyWordsNickname(String str) throws IOException;

    EntitlementResponse getEntitlement(String str) throws IOException;

    ListOfEntitlementsResponse getListOfEntitlementsResponse(EntitlementRequestData entitlementRequestData) throws IOException;

    ListOfSellableProductsResponse getListOfSellableProductsResponse(SellableProductsRequestData sellableProductsRequestData) throws IOException;

    GuestShareResponseContext linkEntitlement(String str, GuestShareRequestContext guestShareRequestContext) throws IOException;

    boolean linkEntitlementPrimaryGuest(LinkEntitlementGuestRequest linkEntitlementGuestRequest, String str) throws IOException;

    void unlinkEntitlement(String str, String str2) throws IOException;
}
