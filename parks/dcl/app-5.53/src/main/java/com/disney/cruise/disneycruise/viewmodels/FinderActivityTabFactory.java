package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderActivityTabFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;
    private final Filter filter;
    private final FinderRepository finderRepository;

    public FinderActivityTabFactory(Application application, Filter filter, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, FinderRepository finderRepository) {
        this.application = application;
        this.filter = filter;
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
        this.finderRepository = finderRepository;
    }

    public FinderActivityTabViewModel create(Class modelClass) {
        return new FinderActivityTabViewModel(this.application, this.filter, this.dclOnBoardAnalyticsHelper, this.finderRepository);
    }
}
