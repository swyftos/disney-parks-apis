package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class EntitlementLinkingBindingModule_ContributeKEntitlementLinkingActivity {

    public interface KEntitlementLinkingActivitySubcomponent extends b<KEntitlementLinkingActivity> {

        public interface Factory extends b.a<KEntitlementLinkingActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EntitlementLinkingBindingModule_ContributeKEntitlementLinkingActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KEntitlementLinkingActivitySubcomponent.Factory factory);
}
