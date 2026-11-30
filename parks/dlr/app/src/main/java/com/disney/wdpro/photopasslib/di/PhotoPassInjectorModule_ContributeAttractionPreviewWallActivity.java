package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeAttractionPreviewWallActivity {

    public interface AttractionPreviewWallActivitySubcomponent extends dagger.android.b<AttractionPreviewWallActivity> {

        public interface Factory extends dagger.android.b.a<AttractionPreviewWallActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeAttractionPreviewWallActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AttractionPreviewWallActivitySubcomponent.Factory factory);
}
