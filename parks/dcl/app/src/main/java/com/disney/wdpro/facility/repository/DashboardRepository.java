package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.model.DashboardConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public interface DashboardRepository {
    Result<DashboardConfiguration> getDashboardConfiguration();

    Result<Boolean> isOnPropertyByDefault();
}
