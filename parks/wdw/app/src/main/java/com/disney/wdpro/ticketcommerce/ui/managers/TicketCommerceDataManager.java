package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Policies;
import com.google.common.base.p;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketCommerceDataManager {
    Map<String, MobilePolicy> buildMobilePolicies(p<Map<String, Policies>> pVar);
}
