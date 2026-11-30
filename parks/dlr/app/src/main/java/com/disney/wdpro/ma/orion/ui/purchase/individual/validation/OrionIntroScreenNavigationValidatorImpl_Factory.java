package com.disney.wdpro.ma.orion.ui.purchase.individual.validation;

import android.content.SharedPreferences;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIntroScreenNavigationValidatorImpl_Factory implements e<OrionIntroScreenNavigationValidatorImpl> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private OrionIntroScreenNavigationValidatorImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<SharedPreferences> jVar2) {
        this.dynamicDataProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static OrionIntroScreenNavigationValidatorImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<SharedPreferences> jVar2) {
        return new OrionIntroScreenNavigationValidatorImpl_Factory(jVar, jVar2);
    }

    public static OrionIntroScreenNavigationValidatorImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, SharedPreferences sharedPreferences) {
        return new OrionIntroScreenNavigationValidatorImpl(magicAccessDynamicData, sharedPreferences);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIntroScreenNavigationValidatorImpl m782get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get());
    }
}
