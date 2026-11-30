package com.disney.wdpro.mmdp.partyselection.adapter;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionAdapter_Factory implements tk0.e<MmdpPartySelectionAdapter> {
    private final tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> delegateAdapterMapProvider;

    private MmdpPartySelectionAdapter_Factory(tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> jVar) {
        this.delegateAdapterMapProvider = jVar;
    }

    public static MmdpPartySelectionAdapter_Factory create(tk0.j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> jVar) {
        return new MmdpPartySelectionAdapter_Factory(jVar);
    }

    public static MmdpPartySelectionAdapter newInstance(Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        return new MmdpPartySelectionAdapter(map);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionAdapter m257get() {
        return newInstance((Map) this.delegateAdapterMapProvider.get());
    }
}
