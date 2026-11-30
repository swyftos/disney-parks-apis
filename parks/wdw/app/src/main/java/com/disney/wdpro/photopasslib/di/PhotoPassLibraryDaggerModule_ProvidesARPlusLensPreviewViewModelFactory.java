package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesARPlusLensPreviewViewModelFactory implements e<r1> {
    private final j<ARPlusLensPreviewViewModel> arPlusLensPreviewViewModelProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesARPlusLensPreviewViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusLensPreviewViewModel> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.arPlusLensPreviewViewModelProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesARPlusLensPreviewViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ARPlusLensPreviewViewModel> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesARPlusLensPreviewViewModelFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static r1 providesARPlusLensPreviewViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ARPlusLensPreviewViewModel aRPlusLensPreviewViewModel) {
        return (r1) i.e(photoPassLibraryDaggerModule.providesARPlusLensPreviewViewModel(aRPlusLensPreviewViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m177get() {
        return providesARPlusLensPreviewViewModel(this.module, (ARPlusLensPreviewViewModel) this.arPlusLensPreviewViewModelProvider.get());
    }
}
