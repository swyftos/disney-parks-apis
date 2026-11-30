package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.LightBoxNavigator;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvidesLightBoxNavigatorFactory implements e<LightBoxNavigator> {
    private final j<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final HKDLProfileUIModule module;

    private HKDLProfileUIModule_ProvidesLightBoxNavigatorFactory(HKDLProfileUIModule hKDLProfileUIModule, j<LightBoxSessionManager> jVar) {
        this.module = hKDLProfileUIModule;
        this.lightBoxSessionManagerProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvidesLightBoxNavigatorFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<LightBoxSessionManager> jVar) {
        return new HKDLProfileUIModule_ProvidesLightBoxNavigatorFactory(hKDLProfileUIModule, jVar);
    }

    public static LightBoxNavigator providesLightBoxNavigator(HKDLProfileUIModule hKDLProfileUIModule, LightBoxSessionManager lightBoxSessionManager) {
        return (LightBoxNavigator) i.e(hKDLProfileUIModule.providesLightBoxNavigator(lightBoxSessionManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LightBoxNavigator m35get() {
        return providesLightBoxNavigator(this.module, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
    }
}
