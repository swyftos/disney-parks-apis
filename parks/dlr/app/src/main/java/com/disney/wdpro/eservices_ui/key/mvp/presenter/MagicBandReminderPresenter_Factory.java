package com.disney.wdpro.eservices_ui.key.mvp.presenter;

import com.disney.wdpro.eservices_ui.key.mvp.model.MagicBandReminderModel;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class MagicBandReminderPresenter_Factory implements tk0.e<MagicBandReminderPresenter> {
    private final j<MagicBandReminderModel> modelProvider;

    private MagicBandReminderPresenter_Factory(j<MagicBandReminderModel> jVar) {
        this.modelProvider = jVar;
    }

    public static MagicBandReminderPresenter_Factory create(j<MagicBandReminderModel> jVar) {
        return new MagicBandReminderPresenter_Factory(jVar);
    }

    public static MagicBandReminderPresenter newInstance(MagicBandReminderModel magicBandReminderModel) {
        return new MagicBandReminderPresenter(magicBandReminderModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandReminderPresenter m81get() {
        return newInstance((MagicBandReminderModel) this.modelProvider.get());
    }
}
