package com.disney.wdpro.ma.orion.ui.hub;

import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;
import java.util.Set;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultHubFactory_Factory implements tk0.e<OrionDefaultHubFactory> {
    private final j<Set<OrionHubTabSource>> tabSourcesProvider;

    private OrionDefaultHubFactory_Factory(j<Set<OrionHubTabSource>> jVar) {
        this.tabSourcesProvider = jVar;
    }

    public static OrionDefaultHubFactory_Factory create(j<Set<OrionHubTabSource>> jVar) {
        return new OrionDefaultHubFactory_Factory(jVar);
    }

    public static OrionDefaultHubFactory newInstance(Set<OrionHubTabSource> set) {
        return new OrionDefaultHubFactory(set);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultHubFactory m430get() {
        return newInstance((Set) this.tabSourcesProvider.get());
    }
}
