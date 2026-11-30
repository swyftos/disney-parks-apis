package com.disney.id.android.dagger;

import com.disney.id.android.HeadlessListenerHolder;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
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
    public HeadlessListenerHolder m42get() {
        return provideHeadlessListenerHolder(this.module);
    }
}
