package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.repositories.FinderRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
