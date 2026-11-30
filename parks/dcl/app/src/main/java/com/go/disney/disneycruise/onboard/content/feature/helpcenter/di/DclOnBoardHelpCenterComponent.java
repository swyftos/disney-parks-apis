package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterArticleDetailsFragment;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@Subcomponent(modules = {DclOnBoardHelpCenterModule.class})
@DclOnBoardHelpCenterScope
public interface DclOnBoardHelpCenterComponent {
    void inject(HelpCenterArticleDetailsFragment helpCenterArticleDetailsFragment);

    void inject(HelpCenterFragment helpCenterFragment);
}
