package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.domain.BleController;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyModule_ProvideBleControllerFactory implements e<BleController> {
    private final ResortKeyModule module;
    private final j<PreferencesUtils> preferencesUtilsProvider;

    private ResortKeyModule_ProvideBleControllerFactory(ResortKeyModule resortKeyModule, j<PreferencesUtils> jVar) {
        this.module = resortKeyModule;
        this.preferencesUtilsProvider = jVar;
    }

    public static ResortKeyModule_ProvideBleControllerFactory create(ResortKeyModule resortKeyModule, j<PreferencesUtils> jVar) {
        return new ResortKeyModule_ProvideBleControllerFactory(resortKeyModule, jVar);
    }

    public static BleController provideBleController(ResortKeyModule resortKeyModule, PreferencesUtils preferencesUtils) {
        return (BleController) i.e(resortKeyModule.provideBleController(preferencesUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BleController m58get() {
        return provideBleController(this.module, (PreferencesUtils) this.preferencesUtilsProvider.get());
    }
}
