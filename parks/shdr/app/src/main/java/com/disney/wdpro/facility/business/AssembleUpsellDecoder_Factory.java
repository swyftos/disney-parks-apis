package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AssembleUpsellDecoder_Factory implements Factory {
    private final Provider<FacilityUpdateDAO> daoProvider;
    private final Provider<ReportWriter> syncReportWriterProvider;

    public AssembleUpsellDecoder_Factory(Provider<FacilityUpdateDAO> provider, Provider<ReportWriter> provider2) {
        this.daoProvider = provider;
        this.syncReportWriterProvider = provider2;
    }

    public static AssembleUpsellDecoder_Factory create(Provider<FacilityUpdateDAO> provider, Provider<ReportWriter> provider2) {
        return new AssembleUpsellDecoder_Factory(provider, provider2);
    }

    public static AssembleUpsellDecoder newAssembleUpsellDecoder(FacilityUpdateDAO facilityUpdateDAO, ReportWriter reportWriter) {
        return new AssembleUpsellDecoder(facilityUpdateDAO, reportWriter);
    }

    public static AssembleUpsellDecoder provideInstance(Provider<FacilityUpdateDAO> provider, Provider<ReportWriter> provider2) {
        return new AssembleUpsellDecoder(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public AssembleUpsellDecoder get() {
        return provideInstance(this.daoProvider, this.syncReportWriterProvider);
    }
}
