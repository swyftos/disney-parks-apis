package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeActivity;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeSelfEncodeActivity {

    public interface SelfEncodeActivitySubcomponent extends b<SelfEncodeActivity> {

        public interface Factory extends b.a<SelfEncodeActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeSelfEncodeActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelfEncodeActivitySubcomponent.Factory factory);
}
