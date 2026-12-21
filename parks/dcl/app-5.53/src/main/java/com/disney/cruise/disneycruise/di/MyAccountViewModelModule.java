package com.disney.cruise.disneycruise.di;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.viewmodels.MyAccountViewModel;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: MyAccountViewModelModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/di/MyAccountViewModelModule;", "", "<init>", "()V", "bindViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryMyAccount", "Lcom/disney/cruise/disneycruise/di/MyAccountViewModelFactory;", "bindMyAccountViewModel", "Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/disney/cruise/disneycruise/viewmodels/MyAccountViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public abstract class MyAccountViewModelModule {
    @Binds
    public abstract ViewModel bindMyAccountViewModel(MyAccountViewModel viewModel);

    @Binds
    public abstract ViewModelProvider.Factory bindViewModelFactory(MyAccountViewModelFactory factoryMyAccount);
}
