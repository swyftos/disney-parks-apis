package com.disney.wdpro.photopasslib.vpw;

import androidx.lifecycle.u1;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassVPWConfirmationDialog_MembersInjector implements im0.b<PhotoPassVPWConfirmationDialog> {
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private PhotoPassVPWConfirmationDialog_MembersInjector(jm0.j<u1.c> jVar) {
        this.viewModelFactoryProvider = jVar;
    }

    public static im0.b<PhotoPassVPWConfirmationDialog> create(jm0.j<u1.c> jVar) {
        return new PhotoPassVPWConfirmationDialog_MembersInjector(jVar);
    }

    public static void injectViewModelFactory(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog, u1.c cVar) {
        photoPassVPWConfirmationDialog.viewModelFactory = cVar;
    }

    public void injectMembers(PhotoPassVPWConfirmationDialog photoPassVPWConfirmationDialog) {
        injectViewModelFactory(photoPassVPWConfirmationDialog, (u1.c) this.viewModelFactoryProvider.get());
    }
}
