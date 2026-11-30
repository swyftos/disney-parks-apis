package com.disney.wdpro.ma.orion.ui.before_we_get_started.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamBWGSModule_ProvideScreenNavigationHelperFactory implements e<ScreenNavigationHelper> {
    private final OrionPamBWGSModule module;

    private OrionPamBWGSModule_ProvideScreenNavigationHelperFactory(OrionPamBWGSModule orionPamBWGSModule) {
        this.module = orionPamBWGSModule;
    }

    public static OrionPamBWGSModule_ProvideScreenNavigationHelperFactory create(OrionPamBWGSModule orionPamBWGSModule) {
        return new OrionPamBWGSModule_ProvideScreenNavigationHelperFactory(orionPamBWGSModule);
    }

    public static ScreenNavigationHelper provideScreenNavigationHelper(OrionPamBWGSModule orionPamBWGSModule) {
        return (ScreenNavigationHelper) i.e(orionPamBWGSModule.provideScreenNavigationHelper());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m4get() {
        return provideScreenNavigationHelper(this.module);
    }
}
