package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class EntitlementLinkingBindingModule_ContributeKEntitlementLinkingBaseFragment {

    public interface KEntitlementLinkingBaseFragmentSubcomponent extends b<KEntitlementLinkingBaseFragment> {

        public interface Factory extends b.a<KEntitlementLinkingBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EntitlementLinkingBindingModule_ContributeKEntitlementLinkingBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KEntitlementLinkingBaseFragmentSubcomponent.Factory factory);
}
