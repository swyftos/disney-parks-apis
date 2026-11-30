package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.textIconList.TextIconListFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesTextIconListFragment {

    public interface TextIconListFragmentSubcomponent extends b<TextIconListFragment> {

        public interface Factory extends b.a<TextIconListFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesTextIconListFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TextIconListFragmentSubcomponent.Factory factory);
}
