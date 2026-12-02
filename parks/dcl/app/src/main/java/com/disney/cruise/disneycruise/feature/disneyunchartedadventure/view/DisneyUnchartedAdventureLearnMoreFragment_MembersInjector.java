package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view;

import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DisneyUnchartedAdventureLearnMoreFragment_MembersInjector implements MembersInjector<DisneyUnchartedAdventureLearnMoreFragment> {
    public static void injectMoreViewModelFactory(DisneyUnchartedAdventureLearnMoreFragment instance, DclViewModelFactory<DisneyUnchartedLearnMoreViewModel> moreViewModelFactory) {
        instance.moreViewModelFactory = moreViewModelFactory;
    }
}
