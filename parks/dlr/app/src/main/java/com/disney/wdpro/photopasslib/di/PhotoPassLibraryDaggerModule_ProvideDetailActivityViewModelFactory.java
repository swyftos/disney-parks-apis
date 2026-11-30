package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideDetailActivityViewModelFactory implements e<r1> {
    private final j<DetailActivityViewModel> detailActivityViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideDetailActivityViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<DetailActivityViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.detailActivityViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideDetailActivityViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<DetailActivityViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideDetailActivityViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 provideDetailActivityViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, DetailActivityViewModel detailActivityViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideDetailActivityViewModel(detailActivityViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m145get() {
        return provideDetailActivityViewModel(this.module, (DetailActivityViewModel) this.detailActivityViewModelProvider.get());
    }
}
