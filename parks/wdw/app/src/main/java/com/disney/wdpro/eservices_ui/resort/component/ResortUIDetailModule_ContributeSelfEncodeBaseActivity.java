package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeSelfEncodeBaseActivity {

    public interface SelfEncodeBaseActivitySubcomponent extends b<SelfEncodeBaseActivity> {

        public interface Factory extends b.a<SelfEncodeBaseActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeSelfEncodeBaseActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelfEncodeBaseActivitySubcomponent.Factory factory);
}
