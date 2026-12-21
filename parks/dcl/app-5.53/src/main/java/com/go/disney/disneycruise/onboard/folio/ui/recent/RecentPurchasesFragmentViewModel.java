package com.go.disney.disneycruise.onboard.folio.ui.recent;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.folio.utils.FolioUtils;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.Modals;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentPurchasesFragmentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0010\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00110\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00110\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragmentViewModel;", "Landroidx/lifecycle/ViewModel;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "folioRepository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "folioAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;)V", "folioMediatorLiveData", "Landroidx/lifecycle/MediatorLiveData;", "", "folioContent", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "recentOrders", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "mRecyclerViewTypes", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "makeAnAppointmentContentAlert", "Lcom/go/disney/disneycruise/common/model/ContentAlert;", "getMakeAnAppointmentContentAlert", "()Lcom/go/disney/disneycruise/common/model/ContentAlert;", "recyclerViewTypes", "getRecyclerViewTypes", "()Landroidx/lifecycle/LiveData;", "trackScheduleAppointmentYesAction", "", "trackScheduleAppointmentNoAction", "trackTapScheduleAppointmentAction", "trackTapAddGratuityItemAction", "descriptionTitle", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RecentPurchasesFragmentViewModel extends ViewModel {
    private final FolioAnalytics folioAnalytics;
    private final LiveData<FolioContent> folioContent;
    private final MediatorLiveData<Object> folioMediatorLiveData;
    private final FolioRepository folioRepository;
    private final MutableLiveData<List<RecyclerViewType>> mRecyclerViewTypes;
    private final LiveData<List<Order>> recentOrders;
    private final LiveData<List<RecyclerViewType>> recyclerViewTypes;
    private final ResourceProvider resourceProvider;

    @Inject
    public RecentPurchasesFragmentViewModel(ResourceProvider resourceProvider, FolioRepository folioRepository, FolioAnalytics folioAnalytics) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(folioAnalytics, "folioAnalytics");
        this.resourceProvider = resourceProvider;
        this.folioRepository = folioRepository;
        this.folioAnalytics = folioAnalytics;
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        this.folioMediatorLiveData = mediatorLiveData;
        LiveData<FolioContent> content = folioRepository.getContent();
        this.folioContent = content;
        LiveData<List<Order>> recentOrders = folioRepository.getRecentOrders();
        this.recentOrders = recentOrders;
        this.mRecyclerViewTypes = new MutableLiveData<>();
        this.recyclerViewTypes = Transformations.switchMap(mediatorLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RecentPurchasesFragmentViewModel.recyclerViewTypes$lambda$0(this.f$0, obj);
            }
        });
        mediatorLiveData.addSource(content, new RecentPurchasesFragmentViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return RecentPurchasesFragmentViewModel._init_$lambda$1(this.f$0, (FolioContent) obj);
            }
        }));
        mediatorLiveData.addSource(recentOrders, new RecentPurchasesFragmentViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragmentViewModel$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return RecentPurchasesFragmentViewModel._init_$lambda$2(this.f$0, (List) obj);
            }
        }));
    }

    public final ContentAlert getMakeAnAppointmentContentAlert() {
        Modals modals;
        FolioContent folioContent = (FolioContent) this.folioContent.getValue();
        if (folioContent == null || (modals = folioContent.getModals()) == null) {
            return null;
        }
        return modals.getMakeAppointment();
    }

    public final LiveData<List<RecyclerViewType>> getRecyclerViewTypes() {
        return this.recyclerViewTypes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData recyclerViewTypes$lambda$0(RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel, Object obj) {
        recentPurchasesFragmentViewModel.mRecyclerViewTypes.setValue(FolioUtils.INSTANCE.buildRecentPurchasesFragmentRMs((List) recentPurchasesFragmentViewModel.recentOrders.getValue(), (FolioContent) recentPurchasesFragmentViewModel.folioContent.getValue(), recentPurchasesFragmentViewModel.resourceProvider));
        return recentPurchasesFragmentViewModel.mRecyclerViewTypes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel, FolioContent folioContent) {
        recentPurchasesFragmentViewModel.folioMediatorLiveData.setValue(folioContent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel, List list) {
        recentPurchasesFragmentViewModel.folioMediatorLiveData.setValue(list);
        return Unit.INSTANCE;
    }

    public final void trackScheduleAppointmentYesAction() {
        this.folioAnalytics.trackScheduleAppointmentYesAction();
    }

    public final void trackScheduleAppointmentNoAction() {
        this.folioAnalytics.trackScheduleAppointmentNoAction();
    }

    public final void trackTapScheduleAppointmentAction() {
        this.folioAnalytics.trackTapScheduleAppointmentAction();
    }

    public final void trackTapAddGratuityItemAction(String descriptionTitle) {
        this.folioAnalytics.trackTapAddGratuityItemAction(descriptionTitle);
    }
}
