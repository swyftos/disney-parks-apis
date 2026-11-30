package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di;

import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@Subcomponent(modules = {DclOnBoardDisneyPortMapModule.class})
@DclOnBoardDisneyPortMapScope
public interface DclOnBoardDisneyPortMapComponent {
    void inject(DisneyPortMapFragment disneyPortMapFragment);
}
