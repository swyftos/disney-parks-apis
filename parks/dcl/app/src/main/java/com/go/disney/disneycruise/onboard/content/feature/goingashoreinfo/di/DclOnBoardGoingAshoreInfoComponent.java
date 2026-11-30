package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreArticleDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardGoingAshoreInfoScope
@Subcomponent(modules = {DclOnBoardGoingAshoreInfoModule.class})
public interface DclOnBoardGoingAshoreInfoComponent {
    void inject(GoingAshoreArticleDetailsFragment goingAshoreArticleDetailsFragment);

    void inject(GoingAshoreFragment goingAshoreFragment);
}
