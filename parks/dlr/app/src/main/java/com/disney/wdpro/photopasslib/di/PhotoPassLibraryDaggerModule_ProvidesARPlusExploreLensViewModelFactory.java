package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensViewModel;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesARPlusExploreLensViewModelFactory implements e<r1> {
    private final j<ARPlusExploreLensViewModel> arPlusExploreLensViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesARPlusExploreLensViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusExploreLensViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.arPlusExploreLensViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesARPlusExploreLensViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusExploreLensViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesARPlusExploreLensViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 providesARPlusExploreLensViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusExploreLensViewModel aRPlusExploreLensViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.providesARPlusExploreLensViewModel(aRPlusExploreLensViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m175get() {
        return providesARPlusExploreLensViewModel(this.module, (ARPlusExploreLensViewModel) this.arPlusExploreLensViewModelProvider.get());
    }
}
