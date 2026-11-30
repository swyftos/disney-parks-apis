package com.disney.wdpro.ticketsandpasses.service.api;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ticketsandpasses.service.model.DatedTicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.Product;
import com.disney.wdpro.ticketsandpasses.service.model.ProductCalendarDTO;
import com.disney.wdpro.ticketsandpasses.service.model.TickeratorSession;
import com.disney.wdpro.ticketsandpasses.service.model.TicketAgeMismatch;
import com.disney.wdpro.ticketsandpasses.service.model.TicketBlockoutDetails;
import com.disney.wdpro.ticketsandpasses.service.model.TicketOrders;
import com.disney.wdpro.ticketsandpasses.service.model.TicketPassEntitlementCount;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransfer;
import com.disney.wdpro.ticketsandpasses.service.model.TicketTransferResponse;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesAssignEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesValidateEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypeRequest;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.ProductTypesResponse;
import java.io.IOException;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface TicketsAndPassesApiClient {
    TicketsAndPassesAssignEntitlement assignEntitlement(String str, String str2, String str3, String str4, String str5, String str6) throws IOException;

    List<EntitlementData> commitCollectionSession(String str, String str2) throws IOException;

    EntitlementData commitSession(String str, String str2, String str3) throws IOException;

    TickeratorSession createSession(String str, String str2) throws IOException;

    DatedTicketOrders fetchDatedTicketOrders(String str, boolean z) throws IOException;

    ProductTypesResponse fetchProductTypes(ProductTypeRequest productTypeRequest) throws IOException;

    TicketBlockoutDetails fetchTicketBlockoutDetails(Set<String> set, String str, String str2) throws IOException;

    TicketOrders fetchTickets(String str) throws IOException;

    TicketOrders fetchTickets(String str, String str2) throws IOException;

    ProductCalendarDTO findTicketProductCalendar(String str, boolean z) throws IOException;

    TicketPassEntitlementCount getEntitlementCount(String str, String str2, String str3, int i) throws IOException;

    TicketsAndPassesEntitlementData getListOfTicketsAndPasses(String str) throws IOException;

    TicketAgeMismatch requestTicketAgeGroup(String str) throws IOException;

    f0<TicketTransferResponse> requestTicketTransfer(TicketTransfer ticketTransfer) throws IOException;

    Product retrieveProductInformation(String str) throws IOException;

    Product retrieveProductInformation(String str, String str2) throws IOException;

    EntitlementData retrieveSession(String str, String str2, String str3) throws IOException;

    List<EntitlementData> retrieveWillCallSession(String str, String str2) throws IOException;

    TicketsAndPassesValidateEntitlement validateEntitlement(String str, String str2, String str3, String str4) throws IOException;
}
