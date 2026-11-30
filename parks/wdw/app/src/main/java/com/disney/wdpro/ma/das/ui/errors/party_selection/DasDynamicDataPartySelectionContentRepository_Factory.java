package com.disney.wdpro.ma.das.ui.errors.party_selection;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasDynamicDataPartySelectionContentRepository_Factory implements e<DasDynamicDataPartySelectionContentRepository> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;

    private DasDynamicDataPartySelectionContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar) {
        this.dynamicDataDaoProvider = jVar;
    }

    public static DasDynamicDataPartySelectionContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar) {
        return new DasDynamicDataPartySelectionContentRepository_Factory(jVar);
    }

    public static DasDynamicDataPartySelectionContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        return new DasDynamicDataPartySelectionContentRepository(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDynamicDataPartySelectionContentRepository m185get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get());
    }
}
