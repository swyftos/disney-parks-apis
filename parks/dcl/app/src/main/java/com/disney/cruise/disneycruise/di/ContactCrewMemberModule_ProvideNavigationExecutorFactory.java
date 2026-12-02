package com.disney.cruise.disneycruise.di;

import com.disney.wdpro.commons.navigation.NavigationExecutor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ContactCrewMemberModule_ProvideNavigationExecutorFactory implements Factory<NavigationExecutor> {
    private final ContactCrewMemberModule module;

    private ContactCrewMemberModule_ProvideNavigationExecutorFactory(ContactCrewMemberModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public NavigationExecutor get() {
        return provideNavigationExecutor(this.module);
    }

    public static ContactCrewMemberModule_ProvideNavigationExecutorFactory create(ContactCrewMemberModule module) {
        return new ContactCrewMemberModule_ProvideNavigationExecutorFactory(module);
    }

    public static NavigationExecutor provideNavigationExecutor(ContactCrewMemberModule instance) {
        return (NavigationExecutor) Preconditions.checkNotNullFromProvides(instance.provideNavigationExecutor());
    }
}
