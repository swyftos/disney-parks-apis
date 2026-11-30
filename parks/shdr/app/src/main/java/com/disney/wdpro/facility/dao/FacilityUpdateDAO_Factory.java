package com.disney.wdpro.facility.dao;

import com.disney.wdpro.configuration.FacilityServicesConfiguration;
import com.disney.wdpro.database.DisneySqliteOpenHelperWrapper;
import com.disney.wdpro.facility.business.ReportWriter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUpdateDAO_Factory implements Factory {
    private final Provider<FacilityServicesConfiguration> facilityServiceConfigurationProvider;
    private final Provider<DisneySqliteOpenHelperWrapper> sqliteOpenHelperProvider;
    private final Provider<ReportWriter> syncReportWriterProvider;

    public FacilityUpdateDAO_Factory(Provider<DisneySqliteOpenHelperWrapper> provider, Provider<ReportWriter> provider2, Provider<FacilityServicesConfiguration> provider3) {
        this.sqliteOpenHelperProvider = provider;
        this.syncReportWriterProvider = provider2;
        this.facilityServiceConfigurationProvider = provider3;
    }

    public static FacilityUpdateDAO_Factory create(Provider<DisneySqliteOpenHelperWrapper> provider, Provider<ReportWriter> provider2, Provider<FacilityServicesConfiguration> provider3) {
        return new FacilityUpdateDAO_Factory(provider, provider2, provider3);
    }

    public static FacilityUpdateDAO newFacilityUpdateDAO(DisneySqliteOpenHelperWrapper disneySqliteOpenHelperWrapper, ReportWriter reportWriter, FacilityServicesConfiguration facilityServicesConfiguration) {
        return new FacilityUpdateDAO(disneySqliteOpenHelperWrapper, reportWriter, facilityServicesConfiguration);
    }

    public static FacilityUpdateDAO provideInstance(Provider<DisneySqliteOpenHelperWrapper> provider, Provider<ReportWriter> provider2, Provider<FacilityServicesConfiguration> provider3) {
        return new FacilityUpdateDAO(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public FacilityUpdateDAO get() {
        return provideInstance(this.sqliteOpenHelperProvider, this.syncReportWriterProvider, this.facilityServiceConfigurationProvider);
    }
}
