package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderMapCardAdapter_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;

    public FinderMapCardAdapter_Factory(Provider<Context> provider, Provider<FacilityLocationRule> provider2, Provider<FacilityStatusRule> provider3, Provider<FacilityDAO> provider4, Provider<ACPUtils> provider5, Provider<AuthenticationManager> provider6, Provider<FacilityUIManager> provider7) {
        this.contextProvider = provider;
        this.facilityLocationRuleProvider = provider2;
        this.facilityStatusRuleProvider = provider3;
        this.facilityDAOProvider = provider4;
        this.acpUtilsProvider = provider5;
        this.authenticationManagerProvider = provider6;
        this.facilityUIManagerProvider = provider7;
    }

    public static FinderMapCardAdapter_Factory create(Provider<Context> provider, Provider<FacilityLocationRule> provider2, Provider<FacilityStatusRule> provider3, Provider<FacilityDAO> provider4, Provider<ACPUtils> provider5, Provider<AuthenticationManager> provider6, Provider<FacilityUIManager> provider7) {
        return new FinderMapCardAdapter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FinderMapCardAdapter newFinderMapCardAdapter(Context context, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityDAO facilityDAO, ACPUtils aCPUtils, AuthenticationManager authenticationManager, FacilityUIManager facilityUIManager) {
        return new FinderMapCardAdapter(context, facilityLocationRule, facilityStatusRule, facilityDAO, aCPUtils, authenticationManager, facilityUIManager);
    }

    public static FinderMapCardAdapter provideInstance(Provider<Context> provider, Provider<FacilityLocationRule> provider2, Provider<FacilityStatusRule> provider3, Provider<FacilityDAO> provider4, Provider<ACPUtils> provider5, Provider<AuthenticationManager> provider6, Provider<FacilityUIManager> provider7) {
        return new FinderMapCardAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get());
    }

    @Override // javax.inject.Provider
    public FinderMapCardAdapter get() {
        return provideInstance(this.contextProvider, this.facilityLocationRuleProvider, this.facilityStatusRuleProvider, this.facilityDAOProvider, this.acpUtilsProvider, this.authenticationManagerProvider, this.facilityUIManagerProvider);
    }
}
