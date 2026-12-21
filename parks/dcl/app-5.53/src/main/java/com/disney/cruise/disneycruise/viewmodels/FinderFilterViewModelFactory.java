package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinderFilterViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/FinderFilterViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "application", "Landroid/app/Application;", "finderRepository", "Lcom/disney/cruise/disneycruise/repositories/FinderRepository;", "<init>", "(Landroid/app/Application;Lcom/disney/cruise/disneycruise/repositories/FinderRepository;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FinderFilterViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final FinderRepository finderRepository;

    public FinderFilterViewModelFactory(Application application, FinderRepository finderRepository) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(finderRepository, "finderRepository");
        this.application = application;
        this.finderRepository = finderRepository;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(FinderFilterViewModel.class)) {
            return new FinderFilterViewModel(this.application, this.finderRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
