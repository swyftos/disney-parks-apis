package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.util.MobilePolicyUtil;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Policies;
import com.google.common.base.p;
import com.google.common.collect.t1;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public abstract class TicketCommerceDataManagerImpl implements TicketCommerceDataManager {
    protected AuthenticationManager authenticationManager;
    protected Profile profile;
    protected ProfileManager profileManager;
    protected TicketCommerceConfiguration ticketCommerceConfiguration;
    protected x time;

    public TicketCommerceDataManagerImpl(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar) {
        this.ticketCommerceConfiguration = ticketCommerceConfiguration;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.TicketCommerceDataManager
    public Map<String, MobilePolicy> buildMobilePolicies(p<Map<String, Policies>> pVar) {
        return pVar.d() ? MobilePolicyUtil.buildMobilePolicies((Map) pVar.c()) : t1.t();
    }
}
