package com.disney.wdpro.ma.orion.ui.dead_end.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentRepositoryV2;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndViewModelV2_Factory implements e<OrionDeadEndViewModelV2> {
    private final j<OrionCommonScreenContentRepositoryV2> contentRepositoryProvider;
    private final j<o> crashHelperProvider;

    private OrionDeadEndViewModelV2_Factory(j<OrionCommonScreenContentRepositoryV2> jVar, j<o> jVar2) {
        this.contentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionDeadEndViewModelV2_Factory create(j<OrionCommonScreenContentRepositoryV2> jVar, j<o> jVar2) {
        return new OrionDeadEndViewModelV2_Factory(jVar, jVar2);
    }

    public static OrionDeadEndViewModelV2 newInstance(OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2, o oVar) {
        return new OrionDeadEndViewModelV2(orionCommonScreenContentRepositoryV2, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeadEndViewModelV2 m187get() {
        return newInstance((OrionCommonScreenContentRepositoryV2) this.contentRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
