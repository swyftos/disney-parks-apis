package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.repositories.FinderRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderVenueTabFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final Filter filter;
    private final FinderRepository finderRepository;

    public FinderVenueTabFactory(Application application, Filter filter, FinderRepository finderRepository) {
        this.application = application;
        this.filter = filter;
        this.finderRepository = finderRepository;
    }

    public FinderVenueTabViewModel create(Class modelClass) {
        return new FinderVenueTabViewModel(this.application, this.filter, this.finderRepository);
    }
}
