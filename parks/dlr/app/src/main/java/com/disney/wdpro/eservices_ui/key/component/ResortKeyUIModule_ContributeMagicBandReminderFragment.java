package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.fragments.MagicBandReminderFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeMagicBandReminderFragment {

    public interface MagicBandReminderFragmentSubcomponent extends dagger.android.b<MagicBandReminderFragment> {

        public interface Factory extends dagger.android.b.a<MagicBandReminderFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeMagicBandReminderFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MagicBandReminderFragmentSubcomponent.Factory factory);
}
