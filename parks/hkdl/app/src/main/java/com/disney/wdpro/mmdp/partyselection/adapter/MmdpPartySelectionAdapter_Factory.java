package com.disney.wdpro.mmdp.partyselection.adapter;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionAdapter_Factory implements dl0.e<MmdpPartySelectionAdapter> {
    private final dl0.j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> delegateAdapterMapProvider;

    private MmdpPartySelectionAdapter_Factory(dl0.j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> jVar) {
        this.delegateAdapterMapProvider = jVar;
    }

    public static MmdpPartySelectionAdapter_Factory create(dl0.j<Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>>> jVar) {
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
