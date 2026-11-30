package com.disney.hkdlprofile.di;

import cl0.b;
import com.disney.hkdlprofile.WebViewLifecyclePluginActivity;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class ProfileActivityBuilderModule_ContributesWebViewLifecyclePluginActivity {

    public interface WebViewLifecyclePluginActivitySubcomponent extends b<WebViewLifecyclePluginActivity> {

        public interface Factory extends b.a<WebViewLifecyclePluginActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileActivityBuilderModule_ContributesWebViewLifecyclePluginActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WebViewLifecyclePluginActivitySubcomponent.Factory factory);
}
