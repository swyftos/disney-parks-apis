package com.go.disney.disneycruise.onboard.folio.di;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclOnBoardFolioViewModelModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0015H'¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/di/DclOnBoardFolioViewModelModule;", "", "<init>", "()V", "bindViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryFolio", "Lcom/go/disney/disneycruise/onboard/folio/di/DclFolioViewModelFactory;", "bindFolioRecentPurchaseFragmentViewModel", "Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragmentViewModel;", "bindFolioOverviewViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewViewModel;", "bindTransactionDetailsFragmentViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragmentViewModel;", "bindFolioActivityViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioActivityViewModel;", "bindFolioTabViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabViewModel;", "bindFolioHomeScreenViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioHomeScreenViewModel;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public abstract class DclOnBoardFolioViewModelModule {
    @ViewModelMapKey(key = FolioActivityViewModel.class)
    @Binds
    public abstract ViewModel bindFolioActivityViewModel(FolioActivityViewModel viewModel);

    @ViewModelMapKey(key = FolioHomeScreenViewModel.class)
    @Binds
    public abstract ViewModel bindFolioHomeScreenViewModel(FolioHomeScreenViewModel viewModel);

    @ViewModelMapKey(key = FolioOverviewViewModel.class)
    @Binds
    public abstract ViewModel bindFolioOverviewViewModel(FolioOverviewViewModel viewModel);

    @ViewModelMapKey(key = RecentPurchasesFragmentViewModel.class)
    @Binds
    public abstract ViewModel bindFolioRecentPurchaseFragmentViewModel(RecentPurchasesFragmentViewModel viewModel);

    @ViewModelMapKey(key = FolioTabViewModel.class)
    @Binds
    public abstract ViewModel bindFolioTabViewModel(FolioTabViewModel viewModel);

    @ViewModelMapKey(key = TransactionDetailsFragmentViewModel.class)
    @Binds
    public abstract ViewModel bindTransactionDetailsFragmentViewModel(TransactionDetailsFragmentViewModel viewModel);

    @Binds
    public abstract ViewModelProvider.Factory bindViewModelFactory(DclFolioViewModelFactory factoryFolio);
}
