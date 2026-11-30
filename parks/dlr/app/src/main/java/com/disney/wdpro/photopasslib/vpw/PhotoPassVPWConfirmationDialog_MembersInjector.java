package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.u1;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassVPWConfirmationDialog_MembersInjector implements sk0.b<PhotoPassVPWConfirmationDialog> {
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private PhotoPassVPWConfirmationDialog_MembersInjector(tk0.j<u1.c> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static sk0.b<PhotoPassVPWConfirmationDialog> create(tk0.j<u1.c> jVar) {
        return new PhotoPassVPWConfirmationDialog_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog, u1.c cVar) {
        photoPassVPWConfirmationDialog.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog) {
        injectViewModelFactory(photoPassVPWConfirmationDialog, (u1.c) this.viewModelFactoryProvider.get());
    }
}
