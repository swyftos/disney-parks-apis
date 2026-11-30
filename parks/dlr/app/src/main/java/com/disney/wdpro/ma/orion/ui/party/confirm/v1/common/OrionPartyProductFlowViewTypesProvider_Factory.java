package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyProductFlowViewTypesProvider_Factory implements e<OrionPartyProductFlowViewTypesProvider> {
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;

    private OrionPartyProductFlowViewTypesProvider_Factory(j<MADisplayMessageViewTypeFactory> jVar) {
        this.displayMessageFactoryProvider = jVar;
    }

    public static OrionPartyProductFlowViewTypesProvider_Factory create(j<MADisplayMessageViewTypeFactory> jVar) {
        return new OrionPartyProductFlowViewTypesProvider_Factory(jVar);
    }

    public static OrionPartyProductFlowViewTypesProvider newInstance(MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory) {
        return new OrionPartyProductFlowViewTypesProvider(mADisplayMessageViewTypeFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyProductFlowViewTypesProvider m678get() {
        return newInstance((MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get());
    }
}
