package com.disney.wdpro.ma.support.list_ui.adapter.factory;

import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MAPaddingFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MAStickyHeaderViewTypeFactory_Factory implements e<MAStickyHeaderViewTypeFactory> {
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<MAPaddingFactory> paddingFactoryProvider;

    private MAStickyHeaderViewTypeFactory_Factory(j<MAContainerConfigFactory> jVar, j<MAPaddingFactory> jVar2) {
        this.containerConfigFactoryProvider = jVar;
        this.paddingFactoryProvider = jVar2;
    }

    public static MAStickyHeaderViewTypeFactory_Factory create(j<MAContainerConfigFactory> jVar, j<MAPaddingFactory> jVar2) {
        return new MAStickyHeaderViewTypeFactory_Factory(jVar, jVar2);
    }

    public static MAStickyHeaderViewTypeFactory newInstance(MAContainerConfigFactory mAContainerConfigFactory, MAPaddingFactory mAPaddingFactory) {
        return new MAStickyHeaderViewTypeFactory(mAContainerConfigFactory, mAPaddingFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAStickyHeaderViewTypeFactory m17get() {
        return newInstance((MAContainerConfigFactory) this.containerConfigFactoryProvider.get(), (MAPaddingFactory) this.paddingFactoryProvider.get());
    }
}
