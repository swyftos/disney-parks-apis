package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dinecheckin.interceptor.DineCheckInInterceptor;
import com.disney.wdpro.dinecheckin.service.manager.reservation.DiningReservationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class i7 {

    private static class a implements TicketSalesHostContext {
        private Context context;
        private GlobalResourceManager globalResourceManager;

        a(Context context, GlobalResourceManager globalResourceManager) {
            this.context = context;
            this.globalResourceManager = globalResourceManager;
        }

        public String getAPRenewalsHelpDeskPhoneNumber() {
            return this.globalResourceManager.getHelpDeskNumber("annualPasses");
        }

        public int getButtonTextResourceIdForMobileWebUrl(ProductCategoryType productCategoryType) {
            return vk.k.disney_world_url;
        }

        public GuestGroup getGuestGroup() {
            return GuestGroup.WDW;
        }

        public String getHelpDeskPhoneNumber(ProductCategoryType productCategoryType) {
            return this.globalResourceManager.getHelpDeskNumber("tickets");
        }

        public String getMobileWebTicketsUrl(ProductCategoryType productCategoryType) {
            return this.context.getString(vk.k.mobile_web_tickets_url);
        }
    }

    @Named("AppSpecificInterceptors")
    protected List<com.disney.wdpro.httpclient.v> a(c5 c5Var) {
        ArrayList arrayListI = com.google.common.collect.q1.i();
        String strC = c5Var.C();
        if (strC != null && !strC.isEmpty()) {
            arrayListI.add(new DineCheckInInterceptor(strC));
        }
        arrayListI.add(new com.disney.wdpro.httpclient.l0(c5Var));
        return arrayListI;
    }

    com.disney.wdpro.httpclient.l b(com.disney.wdpro.httpclient.o oVar, com.disney.wdpro.httpclient.l.b bVar, com.disney.wdpro.httpclient.h.a aVar, az.a aVar2) {
        return new com.disney.wdpro.httpclient.l(oVar, bVar, aVar, aVar2);
    }

    @Singleton
    com.disney.wdpro.android.mdx.business.my_plan.a c(ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.business.my_plan.b bVar) {
        return (com.disney.wdpro.android.mdx.business.my_plan.a) proxyFactory.createProxy(bVar);
    }

    @Singleton
    com.disney.wdpro.android.mdx.dashboard.commands.a d(ProxyFactory proxyFactory, com.disney.wdpro.android.mdx.dashboard.commands.d dVar) {
        return (com.disney.wdpro.android.mdx.dashboard.commands.a) proxyFactory.createProxy(dVar);
    }

    @Singleton
    TicketSalesHostContext e(Context context, GlobalResourceManager globalResourceManager) {
        return new a(context, globalResourceManager);
    }

    @Singleton
    public com.disney.wdpro.park.dashboard.sources.q0 f(com.disney.wdpro.commons.x xVar, Context context, oo.m mVar, com.disney.wdpro.facilityui.manager.k kVar, DiningReservationManager diningReservationManager, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.park.util.o oVar) {
        return new com.disney.wdpro.park.dashboard.sources.q0(xVar, context, mVar, kVar, diningReservationManager, DestinationCode.WDW, oVar, lVar);
    }
}
