package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di;

import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Subcomponent(modules = {DclOnBoardDisneyPortMapModule.class})
@DclOnBoardDisneyPortMapScope
public interface DclOnBoardDisneyPortMapComponent {
    void inject(DisneyPortMapFragment disneyPortMapFragment);
}
