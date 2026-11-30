package com.disney.cruise.disneycruise.feature.dmuster.map;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class MusterMapFragment_MembersInjector implements MembersInjector<MusterMapFragment> {
    public static void injectViewModelFactory(MusterMapFragment instance, DclViewModelFactory<MusterMapViewModel> viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
