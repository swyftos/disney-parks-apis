package com.disney.wdpro.eservices_ui.key.component;

import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideReaderConnectionControllerFactory implements e<ReaderConnectionController> {
    private final j<MobileKeysApi> mobileKeysApiProvider;
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideReaderConnectionControllerFactory(ResortKeyModule resortKeyModule, j<MobileKeysApi> jVar) {
        this.module = resortKeyModule;
        this.mobileKeysApiProvider = jVar;
    }

    public static ResortKeyModule_ProvideReaderConnectionControllerFactory create(ResortKeyModule resortKeyModule, j<MobileKeysApi> jVar) {
        return new ResortKeyModule_ProvideReaderConnectionControllerFactory(resortKeyModule, jVar);
    }

    public static ReaderConnectionController provideReaderConnectionController(ResortKeyModule resortKeyModule, MobileKeysApi mobileKeysApi) {
        return (ReaderConnectionController) i.e(resortKeyModule.provideReaderConnectionController(mobileKeysApi));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReaderConnectionController m60get() {
        return provideReaderConnectionController(this.module, (MobileKeysApi) this.mobileKeysApiProvider.get());
    }
}
