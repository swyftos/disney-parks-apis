package com.disney.id.android.dagger;

import com.disney.id.android.HeadlessListenerHolder;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideHeadlessListenerHolderFactory implements e<HeadlessListenerHolder> {
    private final OneIDModule module;

    public OneIDModule_ProvideHeadlessListenerHolderFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideHeadlessListenerHolderFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideHeadlessListenerHolderFactory(oneIDModule);
    }

    public static HeadlessListenerHolder provideHeadlessListenerHolder(OneIDModule oneIDModule) {
        return (HeadlessListenerHolder) i.e(oneIDModule.provideHeadlessListenerHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeadlessListenerHolder m149get() {
        return provideHeadlessListenerHolder(this.module);
    }
}
