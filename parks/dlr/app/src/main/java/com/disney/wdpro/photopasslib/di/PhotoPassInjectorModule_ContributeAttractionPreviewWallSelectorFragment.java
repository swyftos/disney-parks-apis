package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeAttractionPreviewWallSelectorFragment {

    public interface AttractionPreviewWallPhotoSelectorFragmentSubcomponent extends dagger.android.b<AttractionPreviewWallPhotoSelectorFragment> {

        public interface Factory extends dagger.android.b.a<AttractionPreviewWallPhotoSelectorFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeAttractionPreviewWallSelectorFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AttractionPreviewWallPhotoSelectorFragmentSubcomponent.Factory factory);
}
