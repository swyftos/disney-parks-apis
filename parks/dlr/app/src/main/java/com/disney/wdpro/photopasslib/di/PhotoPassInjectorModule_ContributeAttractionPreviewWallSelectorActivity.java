package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeAttractionPreviewWallSelectorActivity {

    public interface AttractionPreviewWallPhotoSelectorActivitySubcomponent extends dagger.android.b<AttractionPreviewWallPhotoSelectorActivity> {

        public interface Factory extends dagger.android.b.a<AttractionPreviewWallPhotoSelectorActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeAttractionPreviewWallSelectorActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AttractionPreviewWallPhotoSelectorActivitySubcomponent.Factory factory);
}
