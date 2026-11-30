package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.bases.AnimatedNavHostFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesAnimatedNavHostFragment {

    public interface AnimatedNavHostFragmentSubcomponent extends b<AnimatedNavHostFragment> {

        public interface Factory extends b.a<AnimatedNavHostFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesAnimatedNavHostFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AnimatedNavHostFragmentSubcomponent.Factory factory);
}
