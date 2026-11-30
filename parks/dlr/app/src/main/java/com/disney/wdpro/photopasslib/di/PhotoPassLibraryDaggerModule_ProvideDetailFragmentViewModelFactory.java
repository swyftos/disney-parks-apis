package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.gallery.detail.ui.DetailFragmentViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideDetailFragmentViewModelFactory implements e<r1> {
    private final j<DetailFragmentViewModel> detailFragmentViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideDetailFragmentViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<DetailFragmentViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.detailFragmentViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvideDetailFragmentViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<DetailFragmentViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvideDetailFragmentViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 provideDetailFragmentViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, DetailFragmentViewModel detailFragmentViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideDetailFragmentViewModel(detailFragmentViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m146get() {
        return provideDetailFragmentViewModel(this.module, (DetailFragmentViewModel) this.detailFragmentViewModelProvider.get());
    }
}
