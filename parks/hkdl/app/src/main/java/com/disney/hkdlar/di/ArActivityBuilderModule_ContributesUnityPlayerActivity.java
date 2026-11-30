package com.disney.hkdlar.di;

import cl0.b;
import com.unity3d.player.UnityPlayerActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class ArActivityBuilderModule_ContributesUnityPlayerActivity {

    public interface UnityPlayerActivitySubcomponent extends b<UnityPlayerActivity> {

        public interface Factory extends b.a<UnityPlayerActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ArActivityBuilderModule_ContributesUnityPlayerActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(UnityPlayerActivitySubcomponent.Factory factory);
}
