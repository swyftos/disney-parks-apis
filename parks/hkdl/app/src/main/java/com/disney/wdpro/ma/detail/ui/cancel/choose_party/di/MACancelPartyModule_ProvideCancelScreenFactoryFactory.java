package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory.MAChoosePartyScreenFactory;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuestUiModel;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideCancelScreenFactoryFactory implements e<MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel>> {
    private final MACancelPartyModule module;
    private final j<MAStickySectionTitleViewTypeFactory> stickyTitleViewTypeFactoryProvider;

    private MACancelPartyModule_ProvideCancelScreenFactoryFactory(MACancelPartyModule mACancelPartyModule, j<MAStickySectionTitleViewTypeFactory> jVar) {
        this.module = mACancelPartyModule;
        this.stickyTitleViewTypeFactoryProvider = jVar;
    }

    public static MACancelPartyModule_ProvideCancelScreenFactoryFactory create(MACancelPartyModule mACancelPartyModule, j<MAStickySectionTitleViewTypeFactory> jVar) {
        return new MACancelPartyModule_ProvideCancelScreenFactoryFactory(mACancelPartyModule, jVar);
    }

    public static MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> provideCancelScreenFactory(MACancelPartyModule mACancelPartyModule, MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory) {
        return (MAChoosePartyScreenFactory) i.e(mACancelPartyModule.provideCancelScreenFactory(mAStickySectionTitleViewTypeFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> m42get() {
        return provideCancelScreenFactory(this.module, (MAStickySectionTitleViewTypeFactory) this.stickyTitleViewTypeFactoryProvider.get());
    }
}
