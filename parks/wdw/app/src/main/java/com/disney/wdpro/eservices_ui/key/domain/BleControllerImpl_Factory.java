package com.disney.wdpro.eservices_ui.key.domain;

import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class BleControllerImpl_Factory implements e<BleControllerImpl> {
    private final j<PreferencesUtils> preferencesUtilsProvider;

    private BleControllerImpl_Factory(j<PreferencesUtils> jVar) {
        this.preferencesUtilsProvider = jVar;
    }

    public static BleControllerImpl_Factory create(j<PreferencesUtils> jVar) {
        return new BleControllerImpl_Factory(jVar);
    }

    public static BleControllerImpl newInstance(PreferencesUtils preferencesUtils) {
        return new BleControllerImpl(preferencesUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BleControllerImpl m75get() {
        return newInstance((PreferencesUtils) this.preferencesUtilsProvider.get());
    }
}
