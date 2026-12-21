package com.disney.cruise.disneycruise.feature.more.view;

import com.disney.cruise.disneycruise.feature.more.viewmodel.MoreScreenViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MoreScreenFragment_MembersInjector implements MembersInjector<MoreScreenFragment> {
    public static void injectMoreViewModelFactory(MoreScreenFragment instance, DclViewModelFactory<MoreScreenViewModel> moreViewModelFactory) {
        instance.moreViewModelFactory = moreViewModelFactory;
    }
}
