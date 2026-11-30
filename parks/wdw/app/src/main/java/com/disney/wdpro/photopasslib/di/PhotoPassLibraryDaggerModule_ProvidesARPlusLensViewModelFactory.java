package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesARPlusLensViewModelFactory implements e<r1> {
    private final j<ARPlusLensViewModel> arPlusLensViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesARPlusLensViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusLensViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.arPlusLensViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesARPlusLensViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusLensViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesARPlusLensViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 providesARPlusLensViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusLensViewModel aRPlusLensViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.providesARPlusLensViewModel(aRPlusLensViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m178get() {
        return providesARPlusLensViewModel(this.module, (ARPlusLensViewModel) this.arPlusLensViewModelProvider.get());
    }
}
