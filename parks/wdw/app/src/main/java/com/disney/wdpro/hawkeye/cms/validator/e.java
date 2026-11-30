package com.disney.wdpro.hawkeye.cms.validator;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.j;
import ms.l;

/* JADX INFO: loaded from: classes33.dex */
public final class e implements jm0.e<d> {
    private final j<MagicAccessDynamicData<l>> dynamicDataProvider;
    private final j<ModelMapper<ms.a, HawkeyeValidatorContent>> mapperProvider;

    private e(j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<ms.a, HawkeyeValidatorContent>> jVar2) {
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static e a(j<MagicAccessDynamicData<l>> jVar, j<ModelMapper<ms.a, HawkeyeValidatorContent>> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(MagicAccessDynamicData<l> magicAccessDynamicData, ModelMapper<ms.a, HawkeyeValidatorContent> modelMapper) {
        return new d(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
