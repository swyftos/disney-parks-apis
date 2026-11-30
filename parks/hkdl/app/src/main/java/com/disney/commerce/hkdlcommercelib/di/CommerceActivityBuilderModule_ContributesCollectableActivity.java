package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceActivityBuilderModule_ContributesCollectableActivity {

    public interface CollectableActivitySubcomponent extends b<CollectableActivity> {

        public interface Factory extends b.a<CollectableActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceActivityBuilderModule_ContributesCollectableActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CollectableActivitySubcomponent.Factory factory);
}
