package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.linker.PhotoPassTicketsPassesFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributePhotoPassTicketsPassesFragment {

    public interface PhotoPassTicketsPassesFragmentSubcomponent extends dagger.android.b<PhotoPassTicketsPassesFragment> {

        public interface Factory extends dagger.android.b.a<PhotoPassTicketsPassesFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributePhotoPassTicketsPassesFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassTicketsPassesFragmentSubcomponent.Factory factory);
}
