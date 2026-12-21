package com.go.disney.disneycruise.onboard.folio.ui.foliotab;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.model.folio.FolioConfig;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: FolioTabViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b J\u0006\u0010!\u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020\u001fJ\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\u001fJ\u0006\u0010&\u001a\u00020\u001fJ\u0006\u0010'\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\t0\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabViewModel;", "Landroidx/lifecycle/ViewModel;", "folioRepository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "folioAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;)V", "recentOrdersCount", "", "mSelectedTabIndex", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "selectedTabIndex", "Landroidx/lifecycle/LiveData;", "getSelectedTabIndex", "()Landroidx/lifecycle/LiveData;", "displayOpenOrders", "", "getDisplayOpenOrders", "userInteractedWithTabs", "getUserInteractedWithTabs", "()Z", "setUserInteractedWithTabs", "(Z)V", "userInteractedWithOpenTransaction", "getUserInteractedWithOpenTransaction", "setUserInteractedWithOpenTransaction", "hasCachedFolioData", "getHasCachedFolioData", "getRecentOrdersCount", "", "getRecentOrdersCount$dcl_onboard_folio_release", "trackActionIfNoOpenReceipts", "trackStateOverviewTab", "setSelectedTabIndex", "index", "trackTapOpenAction", "trackTapOverviewAction", "trackStateOpenTab", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioTabViewModel extends ViewModel {
    private final LiveData<Boolean> displayOpenOrders;
    private final FolioAnalytics folioAnalytics;
    private final FolioRepository folioRepository;
    private final LiveData<Boolean> hasCachedFolioData;
    private final MutableLiveData<Integer> mSelectedTabIndex;
    private int recentOrdersCount;
    private final LiveData<Integer> selectedTabIndex;
    private boolean userInteractedWithOpenTransaction;
    private boolean userInteractedWithTabs;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasCachedFolioData$lambda$1(FolioContent folioContent) {
        return folioContent != null;
    }

    @Inject
    public FolioTabViewModel(FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(folioAnalytics, "folioAnalytics");
        this.folioRepository = folioRepository;
        this.folioAnalytics = folioAnalytics;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>(0);
        this.mSelectedTabIndex = mutableLiveData;
        this.selectedTabIndex = mutableLiveData;
        this.displayOpenOrders = Transformations.map(folioRepository.getConfig(), new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FolioTabViewModel.displayOpenOrders$lambda$0((FolioConfig) obj));
            }
        });
        this.hasCachedFolioData = Transformations.map(folioRepository.getContent(), new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FolioTabViewModel.hasCachedFolioData$lambda$1((FolioContent) obj));
            }
        });
    }

    public final LiveData<Integer> getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    public final LiveData<Boolean> getDisplayOpenOrders() {
        return this.displayOpenOrders;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean displayOpenOrders$lambda$0(FolioConfig folioConfig) {
        Boolean orderMgmtSystemDisplayOpenOrders;
        if (folioConfig == null || (orderMgmtSystemDisplayOpenOrders = folioConfig.getOrderMgmtSystemDisplayOpenOrders()) == null) {
            return true;
        }
        return orderMgmtSystemDisplayOpenOrders.booleanValue();
    }

    public final boolean getUserInteractedWithTabs() {
        return this.userInteractedWithTabs;
    }

    public final void setUserInteractedWithTabs(boolean z) {
        this.userInteractedWithTabs = z;
    }

    public final boolean getUserInteractedWithOpenTransaction() {
        return this.userInteractedWithOpenTransaction;
    }

    public final void setUserInteractedWithOpenTransaction(boolean z) {
        this.userInteractedWithOpenTransaction = z;
    }

    public final LiveData<Boolean> getHasCachedFolioData() {
        return this.hasCachedFolioData;
    }

    public final void getRecentOrdersCount$dcl_onboard_folio_release() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new FolioTabViewModel$getRecentOrdersCount$1(this, null), 3, (Object) null);
    }

    public final void trackActionIfNoOpenReceipts() {
        if (this.recentOrdersCount == 0) {
            this.folioAnalytics.trackActionFolioErrorPage(AnalyticsConstants.CRUISE_FOLIO_NO_OPEN_RECEIPTS, AnalyticsConstants.CRUISE_FOLIO_ENTITY_TYPE);
        }
    }

    public final void trackStateOverviewTab() {
        this.folioAnalytics.trackStateOverviewTab();
    }

    public final void setSelectedTabIndex(int index) {
        this.mSelectedTabIndex.setValue(Integer.valueOf(index));
    }

    public final void trackTapOpenAction() {
        this.folioAnalytics.trackTapOpenAction();
    }

    public final void trackTapOverviewAction() {
        this.folioAnalytics.trackTapOverviewAction();
    }

    public final void trackStateOpenTab() {
        this.folioAnalytics.trackStateOpenTab();
    }
}
