package com.go.disney.disneycruise.onboard.folio.di;

import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioNewRelicHandler;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabFragment;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment;
import com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragment;
import com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioHomeScreenViewModel;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclOnBoardFolioComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardFolioScope
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclOnBoardFolioModule.class, DclOnBoardFolioViewModelModule.class})
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0011H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u001aH&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\"H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006#À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/di/DclOnBoardFolioComponent;", "", "inject", "", "folioActivity", "Lcom/go/disney/disneycruise/onboard/folio/ui/FolioActivity;", "folioTabFragment", "Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabFragment;", "folioOverviewFragment", "Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewFragment;", "recentPurchasesFragment", "Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragment;", "transactionDetailsFragment", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragment;", "provideViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "provideFolioRecentPurchasesFragmentViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragmentViewModel;", "provideFolioOverviewViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewViewModel;", "provideRecentPurchasesFragmentViewModel", "provideTransactionDetailsFragmentViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragmentViewModel;", "provideFolioRepository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "provideOnboardFolioDataBase", "Lcom/go/disney/disneycruise/onboard/folio/data/local/OnboardFolioDataBase;", "provideFolioHomeScreenViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioHomeScreenViewModel;", "provideFolioNewRelicHandler", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioNewRelicHandler;", "provideRemoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "provideFolioDigitalReceiptsFeatureSettings", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioDigitalReceiptsFeatureSettings;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclOnBoardFolioComponent {
    void inject(FolioActivity folioActivity);

    void inject(FolioTabFragment folioTabFragment);

    void inject(FolioOverviewFragment folioOverviewFragment);

    void inject(RecentPurchasesFragment recentPurchasesFragment);

    void inject(TransactionDetailsFragment transactionDetailsFragment);

    FolioDigitalReceiptsFeatureSettings provideFolioDigitalReceiptsFeatureSettings();

    FolioHomeScreenViewModel provideFolioHomeScreenViewModel();

    FolioNewRelicHandler provideFolioNewRelicHandler();

    FolioOverviewViewModel provideFolioOverviewViewModel();

    RecentPurchasesFragmentViewModel provideFolioRecentPurchasesFragmentViewModel();

    FolioRepository provideFolioRepository();

    OnboardFolioDataBase provideOnboardFolioDataBase();

    RecentPurchasesFragmentViewModel provideRecentPurchasesFragmentViewModel();

    RemoteConfig provideRemoteConfig();

    TransactionDetailsFragmentViewModel provideTransactionDetailsFragmentViewModel();

    ViewModelProvider.Factory provideViewModelFactory();
}
