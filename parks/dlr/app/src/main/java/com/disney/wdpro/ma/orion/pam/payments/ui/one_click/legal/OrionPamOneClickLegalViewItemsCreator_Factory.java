package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.legal;

import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickLegalViewItemsCreator_Factory implements e<OrionPamOneClickLegalViewItemsCreator> {
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;

    private OrionPamOneClickLegalViewItemsCreator_Factory(j<MAContainerConfigFactory> jVar) {
        this.containerConfigFactoryProvider = jVar;
    }

    public static OrionPamOneClickLegalViewItemsCreator_Factory create(j<MAContainerConfigFactory> jVar) {
        return new OrionPamOneClickLegalViewItemsCreator_Factory(jVar);
    }

    public static OrionPamOneClickLegalViewItemsCreator newInstance(MAContainerConfigFactory mAContainerConfigFactory) {
        return new OrionPamOneClickLegalViewItemsCreator(mAContainerConfigFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickLegalViewItemsCreator m172get() {
        return newInstance((MAContainerConfigFactory) this.containerConfigFactoryProvider.get());
    }
}
