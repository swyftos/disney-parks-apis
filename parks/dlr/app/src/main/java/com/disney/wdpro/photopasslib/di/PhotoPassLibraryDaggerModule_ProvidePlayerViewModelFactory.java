package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidePlayerViewModelFactory implements e<r1> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<PlayerViewModel> playerViewModelProvider;

    private PhotoPassLibraryDaggerModule_ProvidePlayerViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PlayerViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.playerViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidePlayerViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<PlayerViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidePlayerViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 providePlayerViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, PlayerViewModel playerViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.providePlayerViewModel(playerViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m169get() {
        return providePlayerViewModel(this.module, (PlayerViewModel) this.playerViewModelProvider.get());
    }
}
