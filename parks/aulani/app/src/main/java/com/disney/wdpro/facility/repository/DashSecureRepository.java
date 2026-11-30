package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DashSecureRepository<T> {
    Result<T> getPrivateDashboardData();

    Result<T> getPublicDashboardData();

    DocumentRepository<T> getPublicRepository();

    Result<T> getSemiPrivateDashboardData();
}
