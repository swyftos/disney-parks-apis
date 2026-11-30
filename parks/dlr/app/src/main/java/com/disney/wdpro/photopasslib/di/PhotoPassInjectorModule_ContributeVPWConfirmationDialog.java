package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.vpw.PhotoPassVPWConfirmationDialog;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeVPWConfirmationDialog {

    public interface PhotoPassVPWConfirmationDialogSubcomponent extends dagger.android.b<PhotoPassVPWConfirmationDialog> {

        public interface Factory extends dagger.android.b.a<PhotoPassVPWConfirmationDialog> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeVPWConfirmationDialog() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PhotoPassVPWConfirmationDialogSubcomponent.Factory factory);
}
