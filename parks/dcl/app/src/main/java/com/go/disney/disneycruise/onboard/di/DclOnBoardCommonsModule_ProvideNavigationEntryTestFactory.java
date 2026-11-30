package com.go.disney.disneycruise.onboard.di;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideNavigationEntryTestFactory implements Factory<Function1<Uri, NavigationEntry<?>>> {
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideNavigationEntryTestFactory(DclOnBoardCommonsModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public Function1<Uri, NavigationEntry<?>> get() {
        return provideNavigationEntryTest(this.module);
    }

    public static DclOnBoardCommonsModule_ProvideNavigationEntryTestFactory create(DclOnBoardCommonsModule module) {
        return new DclOnBoardCommonsModule_ProvideNavigationEntryTestFactory(module);
    }

    public static Function1<Uri, NavigationEntry<?>> provideNavigationEntryTest(DclOnBoardCommonsModule instance) {
        return (Function1) Preconditions.checkNotNullFromProvides(instance.provideNavigationEntryTest());
    }
}
