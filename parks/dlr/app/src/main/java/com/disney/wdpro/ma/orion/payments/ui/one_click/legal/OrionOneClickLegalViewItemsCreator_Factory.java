package com.disney.wdpro.ma.orion.payments.ui.one_click.legal;

import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickLegalViewItemsCreator_Factory implements e<OrionOneClickLegalViewItemsCreator> {
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;

    private OrionOneClickLegalViewItemsCreator_Factory(j<MAContainerConfigFactory> jVar) {
        this.containerConfigFactoryProvider = jVar;
    }

    public static OrionOneClickLegalViewItemsCreator_Factory create(j<MAContainerConfigFactory> jVar) {
        return new OrionOneClickLegalViewItemsCreator_Factory(jVar);
    }

    public static OrionOneClickLegalViewItemsCreator newInstance(MAContainerConfigFactory mAContainerConfigFactory) {
        return new OrionOneClickLegalViewItemsCreator(mAContainerConfigFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickLegalViewItemsCreator m50get() {
        return newInstance((MAContainerConfigFactory) this.containerConfigFactoryProvider.get());
    }
}
