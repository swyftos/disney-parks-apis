package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class EntitlementLinkingBindingModule_ContributeKEntitlementLinkingConfirmFragment {

    public interface KEntitlementLinkingConfirmFragmentSubcomponent extends b<KEntitlementLinkingConfirmFragment> {

        public interface Factory extends b.a<KEntitlementLinkingConfirmFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EntitlementLinkingBindingModule_ContributeKEntitlementLinkingConfirmFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KEntitlementLinkingConfirmFragmentSubcomponent.Factory factory);
}
