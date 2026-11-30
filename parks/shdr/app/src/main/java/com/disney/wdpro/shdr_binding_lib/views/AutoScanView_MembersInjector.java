package com.disney.wdpro.shdr_binding_lib.views;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class AutoScanView_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;

    public AutoScanView_MembersInjector(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static MembersInjector create(Provider<ACPUtils> provider) {
        return new AutoScanView_MembersInjector(provider);
    }

    public static void injectAcpUtils(AutoScanView autoScanView, ACPUtils aCPUtils) {
        autoScanView.acpUtils = aCPUtils;
    }

    public void injectMembers(AutoScanView autoScanView) {
        injectAcpUtils(autoScanView, this.acpUtilsProvider.get());
    }
}
