package com.disney.cruise.disneycruise.di;

import com.disney.wdpro.aligator.Navigator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclRoutingModule_ProvideNavigationListenerFactory implements Factory<Navigator.NavigationListener> {
    public static Navigator.NavigationListener provideNavigationListener(DclRoutingModule instance) {
        return (Navigator.NavigationListener) Preconditions.checkNotNullFromProvides(instance.provideNavigationListener());
    }
}
