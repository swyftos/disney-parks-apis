package com.disney.commerce.hkdlcommercelib.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase;
import com.disney.commerce.hkdlcommercelib.repos.services.CommerceService;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import js.d0;
import js.m;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/di/HKDLCommerceComponent;", "Lcom/disney/commerce/hkdlcommercelib/di/HKDLCommerceInjector;", "Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;", "getCommerceDatabase", "()Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;", "Lcom/disney/commerce/hkdlcommercelib/repos/services/CommerceService;", "getCommerceService", "()Lcom/disney/commerce/hkdlcommercelib/repos/services/CommerceService;", "Ljs/m;", "getFacilityRepository", "()Ljs/m;", "Lqt/m;", "getFacilityUIManager", "()Lqt/m;", "Ljs/d0;", "getFacilityScheduleRepository", "()Ljs/d0;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "getCommerceResourceManager", "()Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLCommerceComponent extends HKDLCommerceInjector {
    HKDLCommerceDatabase getCommerceDatabase();

    HKDLCommerceResourceManager getCommerceResourceManager();

    CommerceService getCommerceService();

    HKDLCommonResourceManager getCommonResourceManager();

    m getFacilityRepository();

    d0 getFacilityScheduleRepository();

    qt.m getFacilityUIManager();
}
