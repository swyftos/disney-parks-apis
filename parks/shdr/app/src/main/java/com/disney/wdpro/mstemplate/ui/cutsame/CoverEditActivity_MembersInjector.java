package com.disney.wdpro.mstemplate.ui.cutsame;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CoverEditActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;

    public CoverEditActivity_MembersInjector(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static MembersInjector create(Provider<ACPUtils> provider) {
        return new CoverEditActivity_MembersInjector(provider);
    }

    public static void injectAcpUtils(CoverEditActivity coverEditActivity, ACPUtils aCPUtils) {
        coverEditActivity.acpUtils = aCPUtils;
    }

    public void injectMembers(CoverEditActivity coverEditActivity) {
        injectAcpUtils(coverEditActivity, this.acpUtilsProvider.get());
    }
}
