package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.guest.GuestHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideGuestHolderFactory implements Factory<GuestHolder> {
    private final DIModule module;

    private DIModule_ProvideGuestHolderFactory(DIModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestHolder m351get() {
        return provideGuestHolder(this.module);
    }

    public static DIModule_ProvideGuestHolderFactory create(DIModule module) {
        return new DIModule_ProvideGuestHolderFactory(module);
    }

    public static GuestHolder provideGuestHolder(DIModule instance) {
        return (GuestHolder) Preconditions.checkNotNullFromProvides(instance.provideGuestHolder());
    }
}
