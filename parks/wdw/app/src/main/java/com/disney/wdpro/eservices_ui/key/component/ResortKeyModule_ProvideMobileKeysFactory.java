package com.disney.wdpro.eservices_ui.key.component;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortKeyModule_ProvideMobileKeysFactory implements e<MobileKeys> {
    private final j<MobileKeysApi> mobileKeysApiProvider;
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideMobileKeysFactory(ResortKeyModule resortKeyModule, j<MobileKeysApi> jVar) {
        this.module = resortKeyModule;
        this.mobileKeysApiProvider = jVar;
    }

    public static ResortKeyModule_ProvideMobileKeysFactory create(ResortKeyModule resortKeyModule, j<MobileKeysApi> jVar) {
        return new ResortKeyModule_ProvideMobileKeysFactory(resortKeyModule, jVar);
    }

    public static MobileKeys provideMobileKeys(ResortKeyModule resortKeyModule, MobileKeysApi mobileKeysApi) {
        return (MobileKeys) i.e(resortKeyModule.provideMobileKeys(mobileKeysApi));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileKeys m62get() {
        return provideMobileKeys(this.module, (MobileKeysApi) this.mobileKeysApiProvider.get());
    }
}
