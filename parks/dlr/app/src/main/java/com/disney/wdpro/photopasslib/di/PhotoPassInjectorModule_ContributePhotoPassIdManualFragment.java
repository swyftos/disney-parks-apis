package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdManualEntryFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassIdManualFragment {

    public interface PhotoPassIdManualEntryFragmentSubcomponent extends dagger.android.b<PhotoPassIdManualEntryFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassIdManualEntryFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassIdManualFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassIdManualEntryFragmentSubcomponent.Factory factory);
}
