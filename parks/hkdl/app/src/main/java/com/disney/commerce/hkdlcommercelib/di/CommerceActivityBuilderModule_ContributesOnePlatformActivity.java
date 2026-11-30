package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceActivityBuilderModule_ContributesOnePlatformActivity {

    public interface OnePlatformActivitySubcomponent extends b<OnePlatformActivity> {

        public interface Factory extends b.a<OnePlatformActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceActivityBuilderModule_ContributesOnePlatformActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(OnePlatformActivitySubcomponent.Factory factory);
}
