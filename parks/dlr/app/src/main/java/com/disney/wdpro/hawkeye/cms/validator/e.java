package com.disney.wdpro.hawkeye.cms.validator;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.j;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class e implements tk0.e<d> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<yr.a, HawkeyeValidatorContent>> mapperProvider;

    private e(j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<yr.a, HawkeyeValidatorContent>> jVar2) {
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static e a(j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<yr.a, HawkeyeValidatorContent>> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<yr.a, HawkeyeValidatorContent> modelMapper) {
        return new d(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
