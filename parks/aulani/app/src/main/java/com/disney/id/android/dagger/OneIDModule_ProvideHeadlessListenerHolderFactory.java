package com.disney.id.android.dagger;

import com.disney.id.android.HeadlessListenerHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideHeadlessListenerHolderFactory implements Factory<HeadlessListenerHolder> {
    private final OneIDModule module;

    public OneIDModule_ProvideHeadlessListenerHolderFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeadlessListenerHolder m324get() {
        return provideHeadlessListenerHolder(this.module);
    }

    public static OneIDModule_ProvideHeadlessListenerHolderFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideHeadlessListenerHolderFactory(oneIDModule);
    }

    public static HeadlessListenerHolder provideHeadlessListenerHolder(OneIDModule oneIDModule) {
        return (HeadlessListenerHolder) Preconditions.checkNotNullFromProvides(oneIDModule.provideHeadlessListenerHolder());
    }
}
