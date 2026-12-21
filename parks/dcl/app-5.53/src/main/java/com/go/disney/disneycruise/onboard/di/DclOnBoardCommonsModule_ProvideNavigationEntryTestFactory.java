package com.go.disney.disneycruise.onboard.di;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideNavigationEntryTestFactory implements Factory<Function1<Uri, NavigationEntry<?>>> {
    private final DclOnBoardCommonsModule module;

    private DclOnBoardCommonsModule_ProvideNavigationEntryTestFactory(DclOnBoardCommonsModule module) {
        this.module = module;
    }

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
