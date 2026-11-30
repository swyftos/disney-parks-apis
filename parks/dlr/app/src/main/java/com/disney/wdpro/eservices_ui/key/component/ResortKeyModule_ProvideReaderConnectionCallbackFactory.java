package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionCallback;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideReaderConnectionCallbackFactory implements e<ReaderConnectionCallback> {
    private final j<Context> contextProvider;
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideReaderConnectionCallbackFactory(ResortKeyModule resortKeyModule, j<Context> jVar) {
        this.module = resortKeyModule;
        this.contextProvider = jVar;
    }

    public static ResortKeyModule_ProvideReaderConnectionCallbackFactory create(ResortKeyModule resortKeyModule, j<Context> jVar) {
        return new ResortKeyModule_ProvideReaderConnectionCallbackFactory(resortKeyModule, jVar);
    }

    public static ReaderConnectionCallback provideReaderConnectionCallback(ResortKeyModule resortKeyModule, Context context) {
        return (ReaderConnectionCallback) i.e(resortKeyModule.provideReaderConnectionCallback(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReaderConnectionCallback m59get() {
        return provideReaderConnectionCallback(this.module, (Context) this.contextProvider.get());
    }
}
