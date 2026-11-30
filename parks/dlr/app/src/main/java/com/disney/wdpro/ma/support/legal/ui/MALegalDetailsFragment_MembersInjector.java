package com.disney.wdpro.ma.support.legal.ui;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import dagger.android.f;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MALegalDetailsFragment_MembersInjector implements sk0.b<MALegalDetailsFragment> {
    private final j<f<Object>> androidInjectorProvider;
    private final j<MAViewModelFactory<MALegalDetailsViewModel>> viewModelFactoryProvider;

    private MALegalDetailsFragment_MembersInjector(j<f<Object>> jVar, j<MAViewModelFactory<MALegalDetailsViewModel>> jVar2) {
        this.androidInjectorProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
    }

    public static sk0.b<MALegalDetailsFragment> create(j<f<Object>> jVar, j<MAViewModelFactory<MALegalDetailsViewModel>> jVar2) {
        return new MALegalDetailsFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectViewModelFactory(MALegalDetailsFragment mALegalDetailsFragment, MAViewModelFactory<MALegalDetailsViewModel> mAViewModelFactory) {
        mALegalDetailsFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(MALegalDetailsFragment mALegalDetailsFragment) {
        dagger.android.support.d.a(mALegalDetailsFragment, (f) this.androidInjectorProvider.get());
        injectViewModelFactory(mALegalDetailsFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
