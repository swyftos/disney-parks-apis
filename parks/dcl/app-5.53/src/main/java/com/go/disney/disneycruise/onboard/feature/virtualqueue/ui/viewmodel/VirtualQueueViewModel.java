package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.PartySelectRM;
import com.go.disney.disneycruise.common.adapter.VirtualQueueRM;
import com.go.disney.disneycruise.common.model.CardCounterModel;
import com.go.disney.disneycruise.common.model.CardCounterViewState;
import com.go.disney.disneycruise.common.model.CardTitleSubtitle;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleViewState;
import com.go.disney.disneycruise.common.model.PartySelectModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.common.model.VirtualQueueActive;
import com.go.disney.disneycruise.common.model.VirtualQueueCardViewState;
import com.go.disney.disneycruise.common.model.VirtualQueueClosed;
import com.go.disney.disneycruise.common.model.VirtualQueueInQueue;
import com.go.disney.disneycruise.common.model.VirtualQueueInQueueYourTurn;
import com.go.disney.disneycruise.common.model.VirtualQueueJoinQueueLoading;
import com.go.disney.disneycruise.common.model.VirtualQueueLeaveQueueLoading;
import com.go.disney.disneycruise.common.model.VirtualQueueUpcoming;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.model.VirtualQueueErrorModel;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.PositionDetails;
import com.go.disney.disneycruise.onboard.model.StateInfo;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.util.GradientUtils;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualQueueViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\"\u001a\u00020#J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019J\u0010\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0\u0019J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+J\u001e\u0010,\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+2\u0006\u0010'\u001a\u00020\u001cJ\u001e\u0010-\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+2\u0006\u0010'\u001a\u00020\u001cJ\u0010\u0010.\u001a\u00020/2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000101H\u0002J\u0012\u00103\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000101H\u0002J\u0010\u00104\u001a\u0002052\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u00106\u001a\u0002072\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u00108\u001a\u0002092\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010:\u001a\u0002092\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010=\u001a\u00020>2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010?\u001a\u00020@2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010A\u001a\u00020B2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010C\u001a\u00020D2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u001c\u0010G\u001a\u00020#2\u0006\u00102\u001a\u0002012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010IH\u0007J\u000e\u0010J\u001a\u00020#2\u0006\u00102\u001a\u000201J\u000e\u0010K\u001a\u00020#2\u0006\u0010L\u001a\u000201J\u000e\u0010M\u001a\u00020#2\u0006\u0010L\u001a\u000201J\u0010\u0010N\u001a\u00020#2\u0006\u0010L\u001a\u000201H\u0002J\u000e\u0010O\u001a\u00020#2\u0006\u00102\u001a\u000201J9\u0010P\u001a\u00020#2\u0006\u0010Q\u001a\u0002012\n\b\u0002\u0010R\u001a\u0004\u0018\u0001012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010T\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010W\u001a\u00020#2\u0006\u0010'\u001a\u00020\u001cJ\u0010\u0010X\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u000101J\u000e\u0010Y\u001a\u00020#2\u0006\u00102\u001a\u000201J\u0018\u0010`\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010a\u001a\u00020\u0014J\u0010\u0010b\u001a\u00020\u00142\b\u00102\u001a\u0004\u0018\u000101J\u0006\u0010c\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0 ¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001c0 ¢\u0006\b\n\u0000\u001a\u0004\b_\u0010]¨\u0006d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueViewModel;", "Landroidx/lifecycle/ViewModel;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "virtualQueueFeatureSettings", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;", "refreshSchedulerLiveData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "virtualQueueAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;", "virtualQueueCardIntroAnimationCache", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;Lcom/go/disney/disneycruise/navigation/DclRouter;Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;)V", "featureToggleLiveData", "Landroidx/lifecycle/MediatorLiveData;", "", "selectedPartySize", "", "Ljava/lang/Integer;", "virtualQueues", "Landroidx/lifecycle/LiveData;", "", "Lcom/go/disney/disneycruise/common/adapter/VirtualQueueRM;", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "getVirtualQueues", "()Landroidx/lifecycle/LiveData;", "navigationStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "onDataRefresh", "", "getFeatureToggleLiveData", "getNavigationStateLiveData", "getVirtualQueueRM", "virtualQueue", "getPartySelectorHeaderRMs", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lkotlin/collections/ArrayList;", "getPartySelectContentsRMs", "getPartySelectFooterRMs", "getVirtualQueueCardViewState", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "getViewTicketPath", "", "queueName", "getLearnMorePath", "getVirtualQueueClosed", "Lcom/go/disney/disneycruise/common/model/VirtualQueueClosed;", "getVirtualQueueActive", "Lcom/go/disney/disneycruise/common/model/VirtualQueueActive;", "getCardHeaderViewState", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "getCardBodyViewState", "getVirtualQueueInQueueState", "Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueue;", "getCardCounterViewState", "Lcom/go/disney/disneycruise/common/model/CardCounterViewState;", "getVirtualQueueInQueueYourTurnState", "Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueueYourTurn;", "getVirtualQueueJoinQueueState", "Lcom/go/disney/disneycruise/common/model/VirtualQueueJoinQueueLoading;", "getVirtualQueueLeaveQueueState", "Lcom/go/disney/disneycruise/common/model/VirtualQueueLeaveQueueLoading;", "getVirtualQueueUpcoming", "Lcom/go/disney/disneycruise/common/model/VirtualQueueUpcoming;", "joinQueue", "partySelectRequestBody", "Lcom/go/disney/disneycruise/onboard/model/PartySelectRequestBody;", "leaveQueue", "actionLearnMore", "path", "actionViewTicket", "postNavigationEntry", "getQueueStatus", "trackAction", "actionName", "assetId", "positionNumber", "entityType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "trackActionCancelPartySelector", "trackDebarkationQueueJoined", "trackActionGuestSelection", "trackActionJoinQueue", "serviceErrorListener", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/model/VirtualQueueErrorModel;", "getServiceErrorListener", "()Landroidx/lifecycle/MutableLiveData;", "onQueueJoinedListener", "getOnQueueJoinedListener", "setIntroAnimationPlayed", "isPlayed", "isIntroAnimationPlayed", "resetOnQueueJoinedListener", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nVirtualQueueViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n1#2:584\n1557#3:585\n1628#3,3:586\n*S KotlinDebug\n*F\n+ 1 VirtualQueueViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueViewModel\n*L\n78#1:585\n78#1:586,3\n*E\n"})
public final class VirtualQueueViewModel extends ViewModel {
    private final DclRouter dclRouter;
    private final MediatorLiveData<Boolean> featureToggleLiveData;
    private final MutableLiveData<NavigationEntry<?>> navigationStateLiveData;
    private final MutableLiveData<VirtualQueue> onQueueJoinedListener;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final ResourceProvider resourceProvider;
    private Integer selectedPartySize;
    private final MutableLiveData<VirtualQueueErrorModel> serviceErrorListener;
    private final VirtualQueueAnalytics virtualQueueAnalytics;
    private final VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache;
    private final VirtualQueueFeatureSettings virtualQueueFeatureSettings;
    private final VirtualQueueRepository virtualQueueRepository;
    private final LiveData<List<VirtualQueueRM<VirtualQueue>>> virtualQueues;

    @JvmOverloads
    public final void joinQueue(String str) {
        Intrinsics.checkNotNullParameter(str, "queueName");
        joinQueue$default(this, str, null, 2, null);
    }

    public VirtualQueueViewModel(ResourceProvider resourceProvider, VirtualQueueFeatureSettings virtualQueueFeatureSettings, RefreshSchedulerLiveData refreshSchedulerLiveData, VirtualQueueRepository virtualQueueRepository, DclRouter dclRouter, VirtualQueueAnalytics virtualQueueAnalytics, VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(virtualQueueFeatureSettings, "virtualQueueFeatureSettings");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(dclRouter, "dclRouter");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(virtualQueueCardIntroAnimationCache, "virtualQueueCardIntroAnimationCache");
        this.resourceProvider = resourceProvider;
        this.virtualQueueFeatureSettings = virtualQueueFeatureSettings;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.virtualQueueRepository = virtualQueueRepository;
        this.dclRouter = dclRouter;
        this.virtualQueueAnalytics = virtualQueueAnalytics;
        this.virtualQueueCardIntroAnimationCache = virtualQueueCardIntroAnimationCache;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.featureToggleLiveData = mediatorLiveData;
        this.virtualQueues = Transformations.map(virtualQueueRepository.getAllVirtualQueues(), new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return VirtualQueueViewModel.virtualQueues$lambda$1(this.f$0, (List) obj);
            }
        });
        this.navigationStateLiveData = new MutableLiveData<>();
        mediatorLiveData.postValue(Boolean.valueOf(virtualQueueFeatureSettings.isVirtualQueueEnabled()));
        mediatorLiveData.addSource(refreshSchedulerLiveData, new VirtualQueueViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return VirtualQueueViewModel._init_$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
        this.serviceErrorListener = virtualQueueRepository.getServiceErrorListener();
        this.onQueueJoinedListener = virtualQueueRepository.getOnQueueJoinedListener();
    }

    public final LiveData<List<VirtualQueueRM<VirtualQueue>>> getVirtualQueues() {
        return this.virtualQueues;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List virtualQueues$lambda$1(VirtualQueueViewModel virtualQueueViewModel, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        List<VirtualQueue> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (VirtualQueue virtualQueue : list2) {
            if (Intrinsics.areEqual("JOIN_QUEUE", virtualQueue.getState())) {
                virtualQueueViewModel.setIntroAnimationPlayed(virtualQueue.getQueueName(), false);
            }
            arrayList.add(virtualQueueViewModel.getVirtualQueueRM(virtualQueue));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(VirtualQueueViewModel virtualQueueViewModel, Boolean bool) {
        virtualQueueViewModel.featureToggleLiveData.postValue(Boolean.valueOf(virtualQueueViewModel.virtualQueueFeatureSettings.isVirtualQueueEnabled()));
        return Unit.INSTANCE;
    }

    public final void onDataRefresh() {
        this.refreshSchedulerLiveData.refreshNow();
    }

    public final LiveData<Boolean> getFeatureToggleLiveData() {
        return this.featureToggleLiveData;
    }

    public final LiveData<NavigationEntry<?>> getNavigationStateLiveData() {
        return this.navigationStateLiveData;
    }

    private final VirtualQueueRM<VirtualQueue> getVirtualQueueRM(VirtualQueue virtualQueue) {
        return new VirtualQueueRM<>(getVirtualQueueCardViewState(virtualQueue), virtualQueue, getLearnMorePath(virtualQueue.getQueueName()), getViewTicketPath(virtualQueue.getQueueName()));
    }

    public final ArrayList<RecyclerViewType> getPartySelectorHeaderRMs() {
        return CollectionsKt.arrayListOf(new RecyclerViewType[]{new HeaderHalfStackItem(ResourceProvider.getString$default(this.resourceProvider, R$string.add_party_title, null, 2, null), null, 2, null)});
    }

    public final ArrayList<RecyclerViewType> getPartySelectContentsRMs(VirtualQueue virtualQueue) {
        Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
        ListItemDividerRM listItemDividerRM = new ListItemDividerRM(true, Integer.valueOf(R$color.snowball_grey_chrome), null, null, null, 28, null);
        ResourceProvider resourceProvider = this.resourceProvider;
        int i = R$string.party_select_view_label;
        Integer maxPartySize = virtualQueue.getMaxPartySize();
        String string = resourceProvider.getString(i, Integer.valueOf(maxPartySize != null ? maxPartySize.intValue() : 0));
        Integer maxPartySize2 = virtualQueue.getMaxPartySize();
        return CollectionsKt.arrayListOf(new RecyclerViewType[]{listItemDividerRM, new PartySelectRM(new PartySelectModel(string, virtualQueue.getMaxPartySize() != null ? 1 : 0, maxPartySize2 != null ? maxPartySize2.intValue() : 0, null, null, this.resourceProvider.getString(R$string.accessibility_party_select_step_up, 1), this.resourceProvider.getString(R$string.accessibility_party_select_step_down, 1), 24, null)), new ListItemDividerRM(true, Integer.valueOf(R$color.snowball_grey_chrome), null, null, null, 28, null)});
    }

    public final ArrayList<RecyclerViewType> getPartySelectFooterRMs(VirtualQueue virtualQueue) {
        Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
        return CollectionsKt.arrayListOf(new RecyclerViewType[]{new BlankSpaceDelegate.Dimension(Integer.valueOf(R.dimen.margin_normal), null, 2, null), new ButtonsLayoutViewRM(CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.add_party_cancel, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, Integer.valueOf(R.dimen.margin_normal), Integer.valueOf(R.dimen.margin_medium), virtualQueue, null, null, 1592, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.add_party_done, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), false, null, null, Integer.valueOf(com.disney.wdpro.profile_ui.R.dimen.no_margin), Integer.valueOf(R.dimen.margin_normal), virtualQueue, null, null, 1592, null)})), new BlankSpaceDelegate.Dimension(Integer.valueOf(R.dimen.margin_normal), null, 2, null)});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
    
        if (r13.equals("CLOSED") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d9, code lost:
    
        if (r13.equals("QUEUE_FULL") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e0, code lost:
    
        return r6.getVirtualQueueClosed(r14);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final VirtualQueueCardViewState getVirtualQueueCardViewState(VirtualQueue virtualQueue) {
        VirtualQueueViewModel virtualQueueViewModel;
        Integer positionNumber;
        Integer positionNumber2;
        int iIntValue = 0;
        if (Intrinsics.areEqual(virtualQueue.getState(), "JOIN_QUEUE") || Intrinsics.areEqual(virtualQueue.getState(), "LEAVE_QUEUE")) {
            virtualQueueViewModel = this;
        } else {
            VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
            String queueName = virtualQueue.getQueueName();
            if (queueName == null) {
                queueName = "";
            }
            String str = companion.getQueueName(queueName) + VirtualQueueAnalytics.CARD;
            String state = virtualQueue.getState();
            String str2 = state != null ? state : "";
            PositionDetails positionDetails = virtualQueue.getPositionDetails();
            String assetId = companion.getAssetId(str2, (positionDetails == null || (positionNumber2 = positionDetails.getPositionNumber()) == null) ? 0 : positionNumber2.intValue());
            PositionDetails positionDetails2 = virtualQueue.getPositionDetails();
            virtualQueueViewModel = this;
            trackAction$default(virtualQueueViewModel, str, assetId, positionDetails2 != null ? positionDetails2.getPositionNumber() : null, null, 8, null);
        }
        String state2 = virtualQueue.getState();
        if (state2 != null) {
            switch (state2.hashCode()) {
                case -1858952931:
                    break;
                case -1032957540:
                    if (state2.equals("JOIN_QUEUE")) {
                        return virtualQueueViewModel.getVirtualQueueJoinQueueState(virtualQueue);
                    }
                    break;
                case 1679121751:
                    if (state2.equals("IN_QUEUE")) {
                        PositionDetails positionDetails3 = virtualQueue.getPositionDetails();
                        if (positionDetails3 != null && (positionNumber = positionDetails3.getPositionNumber()) != null) {
                            iIntValue = positionNumber.intValue();
                        }
                        return iIntValue > 0 ? virtualQueueViewModel.getVirtualQueueInQueueState(virtualQueue) : virtualQueueViewModel.getVirtualQueueInQueueYourTurnState(virtualQueue);
                    }
                    break;
                case 1925346054:
                    if (state2.equals("ACTIVE")) {
                        return virtualQueueViewModel.getVirtualQueueActive(virtualQueue);
                    }
                    break;
                case 1990776172:
                    break;
                case 2089318684:
                    if (state2.equals("UPCOMING")) {
                        return virtualQueueViewModel.getVirtualQueueUpcoming(virtualQueue);
                    }
                    break;
            }
        }
        return virtualQueueViewModel.getVirtualQueueLeaveQueueState(virtualQueue);
    }

    private final String getViewTicketPath(String queueName) {
        return "dcl://virtual_queue/view_ticket?name=" + queueName;
    }

    private final String getLearnMorePath(String queueName) {
        return "dcl://virtual_queue/learn_more?name=" + queueName;
    }

    private final VirtualQueueClosed getVirtualQueueClosed(VirtualQueue virtualQueue) {
        return new VirtualQueueClosed(getCardHeaderViewState(virtualQueue), getCardBodyViewState(virtualQueue), CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.learn_more, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.join_queue, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), false, null, null, null, null, null, null, null, 2032, null)}));
    }

    private final VirtualQueueActive getVirtualQueueActive(VirtualQueue virtualQueue) {
        return new VirtualQueueActive(getCardHeaderViewState(virtualQueue), getCardBodyViewState(virtualQueue), CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.learn_more, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.join_queue, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), false, null, null, null, null, null, null, null, 2040, null)}));
    }

    private final CardTitleSubtitleViewState getCardHeaderViewState(VirtualQueue virtualQueue) {
        String startTimeLabel;
        String startTime;
        String endTimeLabel;
        String endTime;
        String gradientId;
        StateInfo stateInfo = virtualQueue.getStateInfo();
        String title = stateInfo != null ? stateInfo.getTitle() : null;
        StateInfo stateInfo2 = virtualQueue.getStateInfo();
        String location = stateInfo2 != null ? stateInfo2.getLocation() : null;
        ResourceProvider resourceProvider = this.resourceProvider;
        int i = R$string.virtual_queue_ashore_time_aboard_time;
        StateInfo stateInfo3 = virtualQueue.getStateInfo();
        String str = "";
        if (stateInfo3 == null || (startTimeLabel = stateInfo3.getStartTimeLabel()) == null) {
            startTimeLabel = "";
        }
        StateInfo stateInfo4 = virtualQueue.getStateInfo();
        if (stateInfo4 == null || (startTime = stateInfo4.getStartTime()) == null) {
            startTime = "";
        }
        StateInfo stateInfo5 = virtualQueue.getStateInfo();
        if (stateInfo5 == null || (endTimeLabel = stateInfo5.getEndTimeLabel()) == null) {
            endTimeLabel = "";
        }
        StateInfo stateInfo6 = virtualQueue.getStateInfo();
        if (stateInfo6 == null || (endTime = stateInfo6.getEndTime()) == null) {
            endTime = "";
        }
        String string = resourceProvider.getString(i, startTimeLabel, startTime, endTimeLabel, endTime);
        GradientUtils gradientUtils = GradientUtils.INSTANCE;
        StateInfo stateInfo7 = virtualQueue.getStateInfo();
        if (stateInfo7 != null && (gradientId = stateInfo7.getGradientId()) != null) {
            str = gradientId;
        }
        return new CardTitleSubtitle(title, location, string, Integer.valueOf(gradientUtils.getGradientBgForCard(str)), true, true);
    }

    private final CardTitleSubtitleViewState getCardBodyViewState(VirtualQueue virtualQueue) {
        StateInfo stateInfo = virtualQueue.getStateInfo();
        String description1 = stateInfo != null ? stateInfo.getDescription1() : null;
        StateInfo stateInfo2 = virtualQueue.getStateInfo();
        return new CardTitleSubtitle(description1, stateInfo2 != null ? stateInfo2.getDescription2() : null, null, null, false, false, 60, null);
    }

    private final VirtualQueueInQueue getVirtualQueueInQueueState(VirtualQueue virtualQueue) {
        CardTitleSubtitleViewState cardHeaderViewState = getCardHeaderViewState(virtualQueue);
        CardCounterViewState cardCounterViewState = getCardCounterViewState(virtualQueue);
        String string$default = ResourceProvider.getString$default(this.resourceProvider, R$string.learn_more, null, 2, null);
        RoundedButtonTheme roundedButtonTheme = RoundedButtonTheme.PRIMARY;
        return new VirtualQueueInQueue(cardHeaderViewState, cardCounterViewState, CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(string$default, roundedButtonTheme, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.leave_queue, null, 2, null), roundedButtonTheme, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null)}));
    }

    private final CardCounterViewState getCardCounterViewState(VirtualQueue virtualQueue) {
        String gradientId;
        Integer positionNumber;
        PositionDetails positionDetails = virtualQueue.getPositionDetails();
        int iIntValue = (positionDetails == null || (positionNumber = positionDetails.getPositionNumber()) == null) ? 0 : positionNumber.intValue();
        StateInfo stateInfo = virtualQueue.getStateInfo();
        String description1 = stateInfo != null ? stateInfo.getDescription1() : null;
        StateInfo stateInfo2 = virtualQueue.getStateInfo();
        String description2 = stateInfo2 != null ? stateInfo2.getDescription2() : null;
        GradientUtils gradientUtils = GradientUtils.INSTANCE;
        StateInfo stateInfo3 = virtualQueue.getStateInfo();
        if (stateInfo3 == null || (gradientId = stateInfo3.getGradientId()) == null) {
            gradientId = "";
        }
        return new CardCounterModel(iIntValue, description1, description2, null, null, Integer.valueOf(gradientUtils.getGradientBgForCard(gradientId)), true, 24, null);
    }

    private final VirtualQueueInQueueYourTurn getVirtualQueueInQueueYourTurnState(VirtualQueue virtualQueue) {
        return new VirtualQueueInQueueYourTurn(getCardHeaderViewState(virtualQueue), getCardCounterViewState(virtualQueue), CollectionsKt.listOf(new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.view_ticket, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null)));
    }

    private final VirtualQueueJoinQueueLoading getVirtualQueueJoinQueueState(VirtualQueue virtualQueue) {
        return new VirtualQueueJoinQueueLoading(getCardHeaderViewState(virtualQueue), CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.learn_more, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.join_queue, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), false, null, null, null, null, null, null, null, 2032, null)}));
    }

    private final VirtualQueueLeaveQueueLoading getVirtualQueueLeaveQueueState(VirtualQueue virtualQueue) {
        CardTitleSubtitleViewState cardHeaderViewState = getCardHeaderViewState(virtualQueue);
        String string$default = ResourceProvider.getString$default(this.resourceProvider, com.disney.wdpro.profile_ui.R.string.learn_more, null, 2, null);
        RoundedButtonTheme roundedButtonTheme = RoundedButtonTheme.PRIMARY;
        return new VirtualQueueLeaveQueueLoading(cardHeaderViewState, CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(string$default, roundedButtonTheme, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.leave_queue, null, 2, null), roundedButtonTheme, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null)}));
    }

    private final VirtualQueueUpcoming getVirtualQueueUpcoming(VirtualQueue virtualQueue) {
        return new VirtualQueueUpcoming(getCardHeaderViewState(virtualQueue), getCardBodyViewState(virtualQueue), CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.learn_more, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, null, null, null, null, null, 2040, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.join_queue, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), false, null, null, null, null, null, null, null, 2032, null)}));
    }

    public static /* synthetic */ void joinQueue$default(VirtualQueueViewModel virtualQueueViewModel, String str, PartySelectRequestBody partySelectRequestBody, int i, Object obj) {
        if ((i & 2) != 0) {
            partySelectRequestBody = null;
        }
        virtualQueueViewModel.joinQueue(str, partySelectRequestBody);
    }

    @JvmOverloads
    public final void joinQueue(String queueName, PartySelectRequestBody partySelectRequestBody) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.selectedPartySize = partySelectRequestBody != null ? Integer.valueOf(partySelectRequestBody.getGuestQuantity()) : null;
        this.virtualQueueRepository.joinQueue(queueName, partySelectRequestBody);
    }

    public final void leaveQueue(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.virtualQueueRepository.leaveQueue(queueName);
        trackAction$default(this, AnalyticsConstants.LEAVE + VirtualQueueAnalytics.INSTANCE.getQueueName(queueName), null, null, null, 14, null);
    }

    public final void actionLearnMore(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        postNavigationEntry(path);
        trackAction$default(this, "LearnMore" + VirtualQueueAnalytics.INSTANCE.getQueueNameFromPath(path), null, null, null, 14, null);
    }

    public final void actionViewTicket(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        postNavigationEntry(path);
        trackAction$default(this, AnalyticsConstants.SEE_TICKET_ACTION, null, null, VirtualQueueAnalytics.INSTANCE.getQueueNameFromPath(path), 6, null);
    }

    private final void postNavigationEntry(String path) {
        MutableLiveData<NavigationEntry<?>> mutableLiveData = this.navigationStateLiveData;
        DclRouter dclRouter = this.dclRouter;
        Uri uri = Uri.parse(path);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        mutableLiveData.postValue(dclRouter.getNavigationEntry(uri));
    }

    public final void getQueueStatus(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        VirtualQueueRepository.getQueueStatus$default(this.virtualQueueRepository, queueName, null, 2, null);
    }

    static /* synthetic */ void trackAction$default(VirtualQueueViewModel virtualQueueViewModel, String str, String str2, Integer num, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        virtualQueueViewModel.trackAction(str, str2, num, str3);
    }

    private final void trackAction(String actionName, String assetId, Integer positionNumber, String entityType) {
        VirtualQueueAnalytics.trackAction$default(this.virtualQueueAnalytics, actionName, AnalyticsConstants.QUEUE_CARD_LINK_CATEGORY, assetId, positionNumber, null, entityType, 16, null);
    }

    public final void trackActionCancelPartySelector(VirtualQueue virtualQueue) {
        String queueName;
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        if (virtualQueue == null || (queueName = virtualQueue.getQueueName()) == null) {
            queueName = "";
        }
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, companion.getQueueName(queueName) + AnalyticsConstants.CANCEL, AnalyticsConstants.QUEUE_CARD_LINK_CATEGORY, null, null, null, null, 60, null);
    }

    public final void trackDebarkationQueueJoined(VirtualQueue virtualQueue) {
        Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        String queueName = virtualQueue.getQueueName();
        if (queueName == null) {
            queueName = "";
        }
        String str = companion.getQueueName(queueName) + AnalyticsConstants.JOINED;
        PositionDetails positionDetails = virtualQueue.getPositionDetails();
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, str, AnalyticsConstants.QUEUE_CARD_LINK_CATEGORY, null, positionDetails != null ? positionDetails.getPositionNumber() : null, this.selectedPartySize, null, 36, null);
    }

    public final void trackActionGuestSelection(String queueName) {
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        if (queueName == null) {
            queueName = "";
        }
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, companion.getQueueName(queueName) + AnalyticsConstants.GUEST_SELECTION, AnalyticsConstants.QUEUE_CARD_LINK_CATEGORY, null, null, null, null, 60, null);
    }

    public final void trackActionJoinQueue(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        trackAction$default(this, AnalyticsConstants.JOIN + VirtualQueueAnalytics.INSTANCE.getQueueName(queueName), null, null, null, 14, null);
    }

    public final MutableLiveData<VirtualQueueErrorModel> getServiceErrorListener() {
        return this.serviceErrorListener;
    }

    public final MutableLiveData<VirtualQueue> getOnQueueJoinedListener() {
        return this.onQueueJoinedListener;
    }

    public final void setIntroAnimationPlayed(String queueName, boolean isPlayed) {
        if (queueName != null) {
            this.virtualQueueCardIntroAnimationCache.setCardAnimated(queueName, isPlayed);
        }
    }

    public final boolean isIntroAnimationPlayed(String queueName) {
        if (queueName != null) {
            return this.virtualQueueCardIntroAnimationCache.isCardAnimated(queueName);
        }
        return false;
    }

    public final void resetOnQueueJoinedListener() {
        this.virtualQueueRepository.resetOnQueueJoinedListener();
    }
}
