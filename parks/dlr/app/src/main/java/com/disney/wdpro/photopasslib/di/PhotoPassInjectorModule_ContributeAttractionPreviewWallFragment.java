package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeAttractionPreviewWallFragment {

    public interface AttractionPreviewWallFragmentSubcomponent extends dagger.android.b<AttractionPreviewWallFragment> {

        public interface Factory extends dagger.android.b.a<AttractionPreviewWallFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeAttractionPreviewWallFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AttractionPreviewWallFragmentSubcomponent.Factory factory);
}
