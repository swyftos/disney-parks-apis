package com.disney.id.android.dependencyinjection;

import com.disney.id.android.storage.SharedStorage;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSharedStorageFactory implements Factory<SharedStorage> {
    private final DIModule module;

    private DIModule_ProvideSharedStorageFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedStorage m370get() {
        return provideSharedStorage(this.module);
    }

    public static DIModule_ProvideSharedStorageFactory create(DIModule module) {
        return new DIModule_ProvideSharedStorageFactory(module);
    }

    public static SharedStorage provideSharedStorage(DIModule instance) {
        return (SharedStorage) Preconditions.checkNotNullFromProvides(instance.provideSharedStorage());
    }
}
