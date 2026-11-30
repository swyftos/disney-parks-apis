package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesDataManagerImpl extends TicketCommerceDataManagerImpl implements TicketCommerceDataManager {
    protected o crashHelper;
    protected LexvasApiClient lexvasApiClient;
    protected TicketSalesScriptletApiClient ticketSalesScriptletApiClient;

    public TicketSalesDataManagerImpl(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, o oVar) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar);
        this.lexvasApiClient = lexvasApiClient;
        this.ticketSalesScriptletApiClient = ticketSalesScriptletApiClient;
        this.crashHelper = oVar;
    }
}
