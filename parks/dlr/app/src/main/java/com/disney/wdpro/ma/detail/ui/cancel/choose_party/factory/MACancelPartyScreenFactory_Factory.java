package com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory;

import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MACancelPartyScreenFactory_Factory implements e<MACancelPartyScreenFactory> {
    private final j<MAStickySectionTitleViewTypeFactory> stickyTitleFactoryProvider;

    private MACancelPartyScreenFactory_Factory(j<MAStickySectionTitleViewTypeFactory> jVar) {
        this.stickyTitleFactoryProvider = jVar;
    }

    public static MACancelPartyScreenFactory_Factory create(j<MAStickySectionTitleViewTypeFactory> jVar) {
        return new MACancelPartyScreenFactory_Factory(jVar);
    }

    public static MACancelPartyScreenFactory newInstance(MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory) {
        return new MACancelPartyScreenFactory(mAStickySectionTitleViewTypeFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MACancelPartyScreenFactory m46get() {
        return newInstance((MAStickySectionTitleViewTypeFactory) this.stickyTitleFactoryProvider.get());
    }
}
