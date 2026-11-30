package com.disney.wdpro.eservices_ui.key.mvp.model;

import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class MagicBandReminderModel_Factory implements e<MagicBandReminderModel> {
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;

    private MagicBandReminderModel_Factory(j<ResortConfigurationHelper> jVar) {
        this.resortConfigurationHelperProvider = jVar;
    }

    public static MagicBandReminderModel_Factory create(j<ResortConfigurationHelper> jVar) {
        return new MagicBandReminderModel_Factory(jVar);
    }

    public static MagicBandReminderModel newInstance(ResortConfigurationHelper resortConfigurationHelper) {
        return new MagicBandReminderModel(resortConfigurationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandReminderModel m78get() {
        return newInstance((ResortConfigurationHelper) this.resortConfigurationHelperProvider.get());
    }
}
