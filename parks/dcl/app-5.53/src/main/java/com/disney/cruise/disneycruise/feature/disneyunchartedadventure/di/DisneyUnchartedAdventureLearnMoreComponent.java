package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DisneyUnchartedAdventureLearnMoreModule.class})
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/di/DisneyUnchartedAdventureLearnMoreComponent;", "", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/view/DisneyUnchartedAdventureLearnMoreFragment;", "disneyUnchartedAdventureLearnMoreFragment", "", "inject", "(Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/view/DisneyUnchartedAdventureLearnMoreFragment;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DisneyUnchartedAdventureLearnMoreComponent {
    void inject(DisneyUnchartedAdventureLearnMoreFragment disneyUnchartedAdventureLearnMoreFragment);
}
