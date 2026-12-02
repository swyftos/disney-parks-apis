package com.disney.cruise.disneycruise.feature.more.view;

import com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MoreScreenFragment_MembersInjector implements MembersInjector<MoreScreenFragment> {
    public static void injectMoreViewModelFactory(MoreScreenFragment instance, DclViewModelFactory<MoreScreenViewModel> moreViewModelFactory) {
        instance.moreViewModelFactory = moreViewModelFactory;
    }
}
