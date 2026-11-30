package com.disney.wdpro.opp.dine.menu_list.services;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.opp.dine.menu_list.model.Menus;
import com.google.common.base.s;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes14.dex */
public class MenuApiClientImpl implements MenuApiClient {
    private static final String SERVICE_PATH_NEW = "diningMenuSvc/orchestration/menus/";
    private final FacilityEnvironment environment;
    private final x httpClient;

    @Inject
    public MenuApiClientImpl(x xVar, FacilityEnvironment facilityEnvironment) {
        s.s(xVar);
        s.s(facilityEnvironment);
        this.httpClient = xVar;
        this.environment = facilityEnvironment;
    }

    @Override // com.disney.wdpro.opp.dine.menu_list.services.MenuApiClient
    public Menus fetchMenusForFacility(String str, String str2) throws IOException {
        s.t(str, "The facilityId cannot be null.");
        l.d dVarD = this.httpClient.c(this.environment.getMenuUrl(), Menus.class).e().f(SERVICE_PATH_NEW).f(str).m().d();
        if (str2 != null && !str2.isEmpty()) {
            dVarD.u("meal-period-id", str2);
        }
        return (Menus) dVarD.i().c();
    }
}
