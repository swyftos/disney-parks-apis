package com.disney.cruise.disneycruise.di;

import com.disney.wdpro.aligator.Navigator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclRoutingModule_ProvideNavigationListenerFactory implements Factory<Navigator.NavigationListener> {
    public static Navigator.NavigationListener provideNavigationListener(DclRoutingModule instance) {
        return (Navigator.NavigationListener) Preconditions.checkNotNullFromProvides(instance.provideNavigationListener());
    }
}
