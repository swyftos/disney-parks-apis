package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesBaseNavHostActivity {

    public interface BaseNavHostActivitySubcomponent extends b<BaseNavHostActivity> {

        public interface Factory extends b.a<BaseNavHostActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesBaseNavHostActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseNavHostActivitySubcomponent.Factory factory);
}
