package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioFragment;
import dagger.Component;

/* JADX INFO: loaded from: classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardFolioModule.class})
@DclOnBoardFolioScope
public interface DclOnBoardLegacyFolioComponent {
    void inject(FolioFragment folioFragment);
}
