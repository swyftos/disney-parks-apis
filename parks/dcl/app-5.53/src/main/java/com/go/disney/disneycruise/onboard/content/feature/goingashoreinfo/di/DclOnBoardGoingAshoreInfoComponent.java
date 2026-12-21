package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreArticleDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardGoingAshoreInfoScope
@Subcomponent(modules = {DclOnBoardGoingAshoreInfoModule.class})
public interface DclOnBoardGoingAshoreInfoComponent {
    void inject(GoingAshoreArticleDetailsFragment goingAshoreArticleDetailsFragment);

    void inject(GoingAshoreFragment goingAshoreFragment);
}
