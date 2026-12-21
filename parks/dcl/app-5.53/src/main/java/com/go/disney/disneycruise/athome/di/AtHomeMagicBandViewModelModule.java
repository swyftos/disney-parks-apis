package com.go.disney.disneycruise.athome.di;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.MagicBandHalfStackViewModel;
import dagger.Binds;
import dagger.Module;
import javax.inject.Named;
import kotlin.Metadata;

/* JADX INFO: compiled from: AtHomeMagicBandViewModelModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH'¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/athome/di/AtHomeMagicBandViewModelModule;", "", "<init>", "()V", "bindViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "magicBandFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandViewModelFactory;", "bindAtHomeMagicBandGuideViewModel", "Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandGuideViewModel;", "bindMagicBandHalfStackViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/MagicBandHalfStackViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public abstract class AtHomeMagicBandViewModelModule {
    public static final int $stable = 0;

    @Binds
    public abstract ViewModel bindAtHomeMagicBandGuideViewModel(AtHomeMagicBandGuideViewModel viewModel);

    @Binds
    public abstract ViewModel bindMagicBandHalfStackViewModel(MagicBandHalfStackViewModel viewModel);

    @Binds
    @Named("AtHomeMagicBand")
    public abstract ViewModelProvider.Factory bindViewModelFactory(AtHomeMagicBandViewModelFactory magicBandFactory);
}
