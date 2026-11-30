package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.EntitlementLinkingDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class EntitlementLinkingBindingModule_ContributeEntitlementLinkingDownFragment {

    public interface EntitlementLinkingDownFragmentSubcomponent extends b<EntitlementLinkingDownFragment> {

        public interface Factory extends b.a<EntitlementLinkingDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EntitlementLinkingBindingModule_ContributeEntitlementLinkingDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(EntitlementLinkingDownFragmentSubcomponent.Factory factory);
}
