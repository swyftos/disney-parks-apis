package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.ticketsandpasses.linking.ui.activities.EntitlementLinkingActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class EntitlementLinkingBindingModule_ContributeEntitlementLinkingActivity {

    public interface EntitlementLinkingActivitySubcomponent extends b<EntitlementLinkingActivity> {

        public interface Factory extends b.a<EntitlementLinkingActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EntitlementLinkingBindingModule_ContributeEntitlementLinkingActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(EntitlementLinkingActivitySubcomponent.Factory factory);
}
