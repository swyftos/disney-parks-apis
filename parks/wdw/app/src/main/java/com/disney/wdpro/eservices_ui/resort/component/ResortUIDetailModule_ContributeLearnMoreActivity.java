package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.ui.activities.LearnMoreActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeLearnMoreActivity {

    public interface LearnMoreActivitySubcomponent extends b<LearnMoreActivity> {

        public interface Factory extends b.a<LearnMoreActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeLearnMoreActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(LearnMoreActivitySubcomponent.Factory factory);
}
