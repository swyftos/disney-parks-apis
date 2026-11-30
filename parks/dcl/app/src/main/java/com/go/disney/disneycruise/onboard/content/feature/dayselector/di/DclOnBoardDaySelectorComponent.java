package com.go.disney.disneycruise.onboard.content.feature.dayselector.di;

import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorFragment;
import dagger.Subcomponent;

/* JADX INFO: loaded from: classes5.dex */
@Subcomponent
@DclOnBoardDaySelectorScope
public interface DclOnBoardDaySelectorComponent {
    void inject(DaySelectorFragment daySelectorFragment);

    DaySelectorRepository provideDaySelectorRepository();
}
