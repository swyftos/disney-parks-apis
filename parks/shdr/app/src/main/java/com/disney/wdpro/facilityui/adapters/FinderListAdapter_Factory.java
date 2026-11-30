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
public final class FinderListAdapter_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<Context> contextProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityLocationRule> facilityLocationRuleProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;

    public FinderListAdapter_Factory(Provider<Context> provider, Provider<FacilityLocationRule> provider2, Provider<FacilityStatusRule> provider3, Provider<FacilityDAO> provider4, Provider<FacilityUIManager> provider5, Provider<AuthenticationManager> provider6, Provider<ACPUtils> provider7) {
        this.contextProvider = provider;
        this.facilityLocationRuleProvider = provider2;
        this.facilityStatusRuleProvider = provider3;
        this.facilityDAOProvider = provider4;
        this.facilityUIManagerProvider = provider5;
        this.authenticationManagerProvider = provider6;
        this.acpUtilsProvider = provider7;
    }

    public static FinderListAdapter_Factory create(Provider<Context> provider, Provider<FacilityLocationRule> provider2, Provider<FacilityStatusRule> provider3, Provider<FacilityDAO> provider4, Provider<FacilityUIManager> provider5, Provider<AuthenticationManager> provider6, Provider<ACPUtils> provider7) {
        return new FinderListAdapter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static FinderListAdapter newFinderListAdapter(Context context, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, AuthenticationManager authenticationManager, ACPUtils aCPUtils) {
        return new FinderListAdapter(context, facilityLocationRule, facilityStatusRule, facilityDAO, facilityUIManager, authenticationManager, aCPUtils);
    }

    public static FinderListAdapter provideInstance(Provider<Context> provider, Provider<FacilityLocationRule> provider2, Provider<FacilityStatusRule> provider3, Provider<FacilityDAO> provider4, Provider<FacilityUIManager> provider5, Provider<AuthenticationManager> provider6, Provider<ACPUtils> provider7) {
        return new FinderListAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get());
    }

    @Override // javax.inject.Provider
    public FinderListAdapter get() {
        return provideInstance(this.contextProvider, this.facilityLocationRuleProvider, this.facilityStatusRuleProvider, this.facilityDAOProvider, this.facilityUIManagerProvider, this.authenticationManagerProvider, this.acpUtilsProvider);
    }
}
