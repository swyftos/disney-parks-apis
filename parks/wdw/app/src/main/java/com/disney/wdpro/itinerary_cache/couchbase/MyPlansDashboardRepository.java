package com.disney.wdpro.itinerary_cache.couchbase;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface MyPlansDashboardRepository {
    void addDashboardDocumentChangeListener(CBMyPlansDashboardDAO.DScribeConfigListener dScribeConfigListener);

    String getCompleteChannelName();

    List<DashboardCardCTA> getResortCardCTAs();

    /* JADX INFO: renamed from: getResortCardConfigs */
    DashboardCardConfig getResortCardConfig();

    void syncDocument();
}
