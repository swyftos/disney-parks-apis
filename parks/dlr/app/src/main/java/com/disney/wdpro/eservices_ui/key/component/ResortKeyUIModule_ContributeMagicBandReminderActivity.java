package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.activities.MagicBandReminderActivity;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeMagicBandReminderActivity {

    public interface MagicBandReminderActivitySubcomponent extends dagger.android.b<MagicBandReminderActivity> {

        public interface Factory extends dagger.android.b.a<MagicBandReminderActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeMagicBandReminderActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MagicBandReminderActivitySubcomponent.Factory factory);
}
