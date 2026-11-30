package com.disney.wdpro.ma.das.domain.repositories.eligibility.cache;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class FdsUserEligibilityCache_Factory implements e<FdsUserEligibilityCache> {
    private final j<MagicAccessDynamicData<FdsConfigDocument>> configDynamicDataProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<x> timeProvider;

    private FdsUserEligibilityCache_Factory(j<SharedPreferences> jVar, j<x> jVar2, j<MagicAccessDynamicData<FdsConfigDocument>> jVar3) {
        this.sharedPreferencesProvider = jVar;
        this.timeProvider = jVar2;
        this.configDynamicDataProvider = jVar3;
    }

    public static FdsUserEligibilityCache_Factory create(j<SharedPreferences> jVar, j<x> jVar2, j<MagicAccessDynamicData<FdsConfigDocument>> jVar3) {
        return new FdsUserEligibilityCache_Factory(jVar, jVar2, jVar3);
    }

    public static FdsUserEligibilityCache newInstance(SharedPreferences sharedPreferences, x xVar, MagicAccessDynamicData<FdsConfigDocument> magicAccessDynamicData) {
        return new FdsUserEligibilityCache(sharedPreferences, xVar, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsUserEligibilityCache m21get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (x) this.timeProvider.get(), (MagicAccessDynamicData) this.configDynamicDataProvider.get());
    }
}
