package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.CommonCtaRM;
import com.go.disney.disneycruise.common.adapter.CommonDescriptionViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLoaderViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewRM;
import com.go.disney.disneycruise.common.adapter.CommonPleaseNoteRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.ListItemWithOrdinalViewRM;
import com.go.disney.disneycruise.common.adapter.MoreInfoViewRM;
import com.go.disney.disneycruise.common.adapter.PartySelectRM;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import com.go.disney.disneycruise.common.model.CommonPleaseNote;
import com.go.disney.disneycruise.common.model.ListItemOrdinalDescriptionWithTheme;
import com.go.disney.disneycruise.common.model.MoreInfoItem;
import com.go.disney.disneycruise.common.model.PartySelectModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.model.VirtualQueueErrorModel;
import com.go.disney.disneycruise.onboard.model.Description;
import com.go.disney.disneycruise.onboard.model.FooterSection;
import com.go.disney.disneycruise.onboard.model.Hero;
import com.go.disney.disneycruise.onboard.model.MoreInfo;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.PositionDetails;
import com.go.disney.disneycruise.onboard.model.StateInfo;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualQueueLearnMoreViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010+\u001a\u00020)J\u001a\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u0016H\u0002J\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u001e0/j\b\u0012\u0004\u0012\u00020\u001e`0J \u00101\u001a\u0012\u0012\u0004\u0012\u00020\u001e0/j\b\u0012\u0004\u0012\u00020\u001e`02\u0006\u0010-\u001a\u00020\u0016H\u0007J\u001e\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u001e0/j\b\u0012\u0004\u0012\u00020\u001e`02\u0006\u0010-\u001a\u00020\u0016J!\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u000b2\n\b\u0003\u00106\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u00107J\u001c\u00108\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00109\u001a\u0004\u0018\u00010:J\u0010\u0010;\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010<\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0016J\u0006\u0010=\u001a\u00020)J\u0010\u0010>\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010?\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0006\u0010@\u001a\u00020)J\u0006\u0010A\u001a\u00020)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR \u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010$R \u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010$¨\u0006B"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModel;", "Landroidx/lifecycle/ViewModel;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "virtualQueueAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;)V", "lastState", "", "selectedPartySize", "", "Ljava/lang/Integer;", "queueNameMutableLiveData", "Landroidx/lifecycle/MutableLiveData;", "serviceErrorListener", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/model/VirtualQueueErrorModel;", "getServiceErrorListener", "()Landroidx/lifecycle/MutableLiveData;", "onQueueJoinedListener", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "getOnQueueJoinedListener", "virtualQueueLiveData", "Landroidx/lifecycle/LiveData;", "getVirtualQueueLiveData", "()Landroidx/lifecycle/LiveData;", "learnMoreRMs", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "getLearnMoreRMs", "triggerPartySelect", "", "getTriggerPartySelect", "setTriggerPartySelect", "(Landroidx/lifecycle/MutableLiveData;)V", "leaveQueueListener", "getLeaveQueueListener", "setLeaveQueueListener", "setQueueName", "", "queueName", "trackState", "buildRMs", "virtualQueue", "getPartySelectorHeaderRMs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getPartySelectContentsRMs", "getPartySelectFooterRMs", "getPleaseNoteItem", "Lcom/go/disney/disneycruise/common/model/ListItemOrdinalDescriptionWithTheme;", "description", "marginBottom", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/go/disney/disneycruise/common/model/ListItemOrdinalDescriptionWithTheme;", "joinQueue", "partySelectRequestBody", "Lcom/go/disney/disneycruise/onboard/model/PartySelectRequestBody;", "leaveQueue", "trackDebarkationQueueJoined", "trackActionCancelPartySelector", "trackActionGuestSelection", "trackActionJoinQueue", "resetErrorListener", "resetOnQueueJoinedListener", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nVirtualQueueLearnMoreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueLearnMoreViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,362:1\n1872#2,3:363\n1557#2:366\n1628#2,3:367\n*S KotlinDebug\n*F\n+ 1 VirtualQueueLearnMoreViewModel.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModel\n*L\n131#1:363,3\n152#1:366\n152#1:367,3\n*E\n"})
public final class VirtualQueueLearnMoreViewModel extends ViewModel {
    private String lastState;
    private final LiveData<List<RecyclerViewType>> learnMoreRMs;
    private MutableLiveData<VirtualQueue> leaveQueueListener;
    private final MutableLiveData<VirtualQueue> onQueueJoinedListener;
    private final MutableLiveData<String> queueNameMutableLiveData;
    private final ResourceProvider resourceProvider;
    private Integer selectedPartySize;
    private final MutableLiveData<VirtualQueueErrorModel> serviceErrorListener;
    private MutableLiveData<Boolean> triggerPartySelect;
    private final VirtualQueueAnalytics virtualQueueAnalytics;
    private final LiveData<VirtualQueue> virtualQueueLiveData;
    private final VirtualQueueRepository virtualQueueRepository;

    public VirtualQueueLearnMoreViewModel(VirtualQueueRepository virtualQueueRepository, ResourceProvider resourceProvider, VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        this.virtualQueueRepository = virtualQueueRepository;
        this.resourceProvider = resourceProvider;
        this.virtualQueueAnalytics = virtualQueueAnalytics;
        this.lastState = "";
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.queueNameMutableLiveData = mutableLiveData;
        this.serviceErrorListener = virtualQueueRepository.getServiceErrorListener();
        this.onQueueJoinedListener = virtualQueueRepository.getOnQueueJoinedListener();
        LiveData<VirtualQueue> liveDataSwitchMap = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return VirtualQueueLearnMoreViewModel.virtualQueueLiveData$lambda$0(this.f$0, (String) obj);
            }
        });
        this.virtualQueueLiveData = liveDataSwitchMap;
        this.learnMoreRMs = Transformations.map(liveDataSwitchMap, new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return VirtualQueueLearnMoreViewModel.learnMoreRMs$lambda$1(this.f$0, (VirtualQueue) obj);
            }
        });
        this.triggerPartySelect = new MutableLiveData<>();
        this.leaveQueueListener = new MutableLiveData<>();
    }

    public final MutableLiveData<VirtualQueueErrorModel> getServiceErrorListener() {
        return this.serviceErrorListener;
    }

    public final MutableLiveData<VirtualQueue> getOnQueueJoinedListener() {
        return this.onQueueJoinedListener;
    }

    public final LiveData<VirtualQueue> getVirtualQueueLiveData() {
        return this.virtualQueueLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData virtualQueueLiveData$lambda$0(VirtualQueueLearnMoreViewModel virtualQueueLearnMoreViewModel, String str) {
        VirtualQueueRepository virtualQueueRepository = virtualQueueLearnMoreViewModel.virtualQueueRepository;
        Intrinsics.checkNotNull(str);
        return virtualQueueRepository.getVirtualQueue(str);
    }

    public final LiveData<List<RecyclerViewType>> getLearnMoreRMs() {
        return this.learnMoreRMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List learnMoreRMs$lambda$1(VirtualQueueLearnMoreViewModel virtualQueueLearnMoreViewModel, VirtualQueue virtualQueue) {
        Intrinsics.checkNotNullParameter(virtualQueue, "it");
        List<RecyclerViewType> listBuildRMs = virtualQueueLearnMoreViewModel.buildRMs(virtualQueue);
        return listBuildRMs == null ? CollectionsKt.emptyList() : listBuildRMs;
    }

    public final MutableLiveData<Boolean> getTriggerPartySelect() {
        return this.triggerPartySelect;
    }

    public final void setTriggerPartySelect(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.triggerPartySelect = mutableLiveData;
    }

    public final MutableLiveData<VirtualQueue> getLeaveQueueListener() {
        return this.leaveQueueListener;
    }

    public final void setLeaveQueueListener(MutableLiveData<VirtualQueue> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.leaveQueueListener = mutableLiveData;
    }

    public final void setQueueName(String queueName) {
        this.queueNameMutableLiveData.setValue(queueName);
    }

    public final void trackState() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("entity.type", AnalyticsConstants.QUEUE_CARD_LINK_CATEGORY);
        String str = (String) this.queueNameMutableLiveData.getValue();
        if (str == null) {
            str = "";
        }
        this.virtualQueueAnalytics.trackState(VirtualQueueAnalytics.INSTANCE.getTrackState(str, AnalyticsConstants.LEARN_MORE_STATE), linkedHashMap);
    }

    private final List<RecyclerViewType> buildRMs(final VirtualQueue virtualQueue) {
        List listEmptyList;
        String description2;
        FooterSection footerSection;
        List<Description> descriptions;
        FooterSection footerSection2;
        String title;
        List<Description> descriptions2;
        Hero hero;
        Hero hero2;
        if (virtualQueue == null || Intrinsics.areEqual(this.lastState, virtualQueue.getState())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        MoreInfo moreInfo = virtualQueue.getMoreInfo();
        String accessibilityDescription = (moreInfo == null || (hero2 = moreInfo.getHero()) == null) ? null : hero2.getAccessibilityDescription();
        MoreInfo moreInfo2 = virtualQueue.getMoreInfo();
        arrayList.add(new CommonLottieViewRM(null, accessibilityDescription, true, (moreInfo2 == null || (hero = moreInfo2.getHero()) == null) ? null : hero.getMediaPath(), R$drawable.ship_placeholder_4_by_3, null, 33, null));
        arrayList.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_large), null, 2, null));
        MoreInfo moreInfo3 = virtualQueue.getMoreInfo();
        String title2 = moreInfo3 != null ? moreInfo3.getTitle() : null;
        MoreInfo moreInfo4 = virtualQueue.getMoreInfo();
        CardTitleSubtitleWithTextAppearance cardTitleSubtitleWithTextAppearance = new CardTitleSubtitleWithTextAppearance(title2, moreInfo4 != null ? moreInfo4.getSubtitle() : null, null, Integer.valueOf(R$style.Polaris_TextAvenir_S_4_N), Integer.valueOf(R$style.Polaris_TextAvenir_B_3_N), null, false, Integer.valueOf(this.resourceProvider.getDimensionPixelSize(R$dimen.margin_small)), null, null, null, null, null, true, true, null, null, null, null, null, null, null, null, null, 16752484, null);
        ArrayList arrayList2 = new ArrayList();
        MoreInfo moreInfo5 = virtualQueue.getMoreInfo();
        if (moreInfo5 != null && (descriptions2 = moreInfo5.getDescriptions()) != null) {
            int i = 0;
            for (Object obj : descriptions2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList2.add(new ListItemWithOrdinalViewRM(new ListItemOrdinalDescriptionWithTheme(i2 + ".", ((Description) obj).getText(), null, null, Integer.valueOf(R$dimen.margin_small), Integer.valueOf(R$dimen.margin_small), Integer.valueOf(R$dimen.margin_small), null, null, 396, null)));
                i = i2;
            }
        }
        Unit unit = Unit.INSTANCE;
        arrayList.add(new MoreInfoViewRM(new MoreInfoItem(cardTitleSubtitleWithTextAppearance, new CommonPleaseNote(null, arrayList2, null, Integer.valueOf(R$color.white), Boolean.FALSE, Boolean.TRUE, Integer.valueOf(R$dimen.no_margin), null, 133, null))));
        arrayList.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_small), null, 2, null));
        MoreInfo moreInfo6 = virtualQueue.getMoreInfo();
        String str = (moreInfo6 == null || (footerSection2 = moreInfo6.getFooterSection()) == null || (title = footerSection2.getTitle()) == null) ? "" : title;
        MoreInfo moreInfo7 = virtualQueue.getMoreInfo();
        if (moreInfo7 == null || (footerSection = moreInfo7.getFooterSection()) == null || (descriptions = footerSection.getDescriptions()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<Description> list = descriptions;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String text = ((Description) it.next()).getText();
                if (text == null) {
                    text = "";
                }
                listEmptyList.add(new ListItemWithOrdinalViewRM(getPleaseNoteItem(text, Integer.valueOf(R$dimen.margin_small))));
            }
        }
        arrayList.add(new CommonPleaseNoteRM(new CommonPleaseNote(str, listEmptyList, null, null, null, null, null, null, 252, null), true));
        if (Intrinsics.areEqual("JOIN_QUEUE", virtualQueue.getState())) {
            arrayList.add(new CommonLoaderViewRM(ResourceProvider.getString$default(this.resourceProvider, R$string.join_queue, null, 2, null)));
        } else if (Intrinsics.areEqual("LEAVE_QUEUE", virtualQueue.getState())) {
            arrayList.add(new CommonLoaderViewRM(ResourceProvider.getString$default(this.resourceProvider, R$string.leaving_queue, null, 2, null)));
        } else {
            if (Intrinsics.areEqual("ACTIVE", virtualQueue.getState())) {
                arrayList.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_small), null, 2, null));
            } else {
                StateInfo stateInfo = virtualQueue.getStateInfo();
                arrayList.add(new CommonDescriptionViewRM((stateInfo == null || (description2 = stateInfo.getDescription2()) == null) ? "" : description2, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_N), null, null, null, 28, null));
            }
            if (Intrinsics.areEqual("IN_QUEUE", virtualQueue.getState())) {
                arrayList.add(new CommonCtaRM(ResourceProvider.getString$default(this.resourceProvider, R$string.leave_queue, null, 2, null), false, null, new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModel$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj2) {
                        return VirtualQueueLearnMoreViewModel.buildRMs$lambda$5(this.f$0, virtualQueue, (CommonCtaRM) obj2);
                    }
                }, 6, null));
            } else {
                arrayList.add(new CommonCtaRM(ResourceProvider.getString$default(this.resourceProvider, R$string.join_queue, null, 2, null), Intrinsics.areEqual("ACTIVE", virtualQueue.getState()), null, new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModel$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj2) {
                        return VirtualQueueLearnMoreViewModel.buildRMs$lambda$8(this.f$0, virtualQueue, (CommonCtaRM) obj2);
                    }
                }, 4, null));
            }
            arrayList.add(new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null));
        }
        String state = virtualQueue.getState();
        this.lastState = state != null ? state : "";
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRMs$lambda$5(VirtualQueueLearnMoreViewModel virtualQueueLearnMoreViewModel, VirtualQueue virtualQueue, CommonCtaRM commonCtaRM) {
        Intrinsics.checkNotNullParameter(commonCtaRM, "it");
        virtualQueueLearnMoreViewModel.leaveQueueListener.setValue(virtualQueue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRMs$lambda$8(VirtualQueueLearnMoreViewModel virtualQueueLearnMoreViewModel, VirtualQueue virtualQueue, CommonCtaRM commonCtaRM) {
        Intrinsics.checkNotNullParameter(commonCtaRM, "it");
        String queueName = virtualQueue.getQueueName();
        if (queueName == null) {
            queueName = "";
        }
        virtualQueueLearnMoreViewModel.trackActionJoinQueue(queueName);
        if (virtualQueue.getMaxPartySize() != null) {
            virtualQueueLearnMoreViewModel.triggerPartySelect.setValue(Boolean.TRUE);
        } else {
            joinQueue$default(virtualQueueLearnMoreViewModel, virtualQueue.getQueueName(), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public final ArrayList<RecyclerViewType> getPartySelectorHeaderRMs() {
        return CollectionsKt.arrayListOf(new RecyclerViewType[]{new HeaderHalfStackItem(ResourceProvider.getString$default(this.resourceProvider, R$string.add_party_title, null, 2, null), null, 2, null)});
    }

    @JvmOverloads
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
        return CollectionsKt.arrayListOf(new RecyclerViewType[]{new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null), new ButtonsLayoutViewRM(CollectionsKt.listOf(new RoundedButtonModel[]{new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.add_party_cancel, null, 2, null), RoundedButtonTheme.PRIMARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_P), false, null, null, Integer.valueOf(R$dimen.margin_normal), Integer.valueOf(R$dimen.margin_medium), virtualQueue, null, null, 1592, null), new RoundedButtonModel(ResourceProvider.getString$default(this.resourceProvider, R$string.add_party_done, null, 2, null), RoundedButtonTheme.SECONDARY, Integer.valueOf(R$style.Polaris_TextAvenir_B_3_W), false, null, null, Integer.valueOf(R$dimen.no_margin), Integer.valueOf(R$dimen.margin_normal), virtualQueue, null, null, 1592, null)})), new BlankSpaceDelegate.Dimension(Integer.valueOf(R$dimen.margin_normal), null, 2, null)});
    }

    static /* synthetic */ ListItemOrdinalDescriptionWithTheme getPleaseNoteItem$default(VirtualQueueLearnMoreViewModel virtualQueueLearnMoreViewModel, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return virtualQueueLearnMoreViewModel.getPleaseNoteItem(str, num);
    }

    private final ListItemOrdinalDescriptionWithTheme getPleaseNoteItem(String description, Integer marginBottom) {
        return new ListItemOrdinalDescriptionWithTheme(ResourceProvider.getString$default(this.resourceProvider, R$string.dashboard_bullet_point, null, 2, null), description, Integer.valueOf(R$style.Polaris_TextAvenir_B_1_N), null, Integer.valueOf(R$dimen.margin_small), Integer.valueOf(R$dimen.no_margin), marginBottom, null, null, 392, null);
    }

    public static /* synthetic */ void joinQueue$default(VirtualQueueLearnMoreViewModel virtualQueueLearnMoreViewModel, String str, PartySelectRequestBody partySelectRequestBody, int i, Object obj) {
        if ((i & 2) != 0) {
            partySelectRequestBody = null;
        }
        virtualQueueLearnMoreViewModel.joinQueue(str, partySelectRequestBody);
    }

    public final void joinQueue(String queueName, PartySelectRequestBody partySelectRequestBody) {
        this.selectedPartySize = partySelectRequestBody != null ? Integer.valueOf(partySelectRequestBody.getGuestQuantity()) : null;
        this.virtualQueueRepository.joinQueue(queueName, partySelectRequestBody);
    }

    public final void leaveQueue(String queueName) {
        this.virtualQueueRepository.leaveQueue(queueName);
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        if (queueName == null) {
            queueName = "";
        }
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, AnalyticsConstants.LEAVE + companion.getQueueName(queueName), "LearnMore", null, null, null, null, 60, null);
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
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, str, "LearnMore", null, positionDetails != null ? positionDetails.getPositionNumber() : null, this.selectedPartySize, null, 36, null);
    }

    public final void trackActionCancelPartySelector() {
        String queueName;
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        VirtualQueue virtualQueue = (VirtualQueue) this.virtualQueueLiveData.getValue();
        if (virtualQueue == null || (queueName = virtualQueue.getQueueName()) == null) {
            queueName = "";
        }
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, companion.getQueueName(queueName) + AnalyticsConstants.CANCEL, "LearnMore", null, null, null, null, 60, null);
    }

    public final void trackActionGuestSelection(String queueName) {
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        VirtualQueueAnalytics.Companion companion = VirtualQueueAnalytics.INSTANCE;
        if (queueName == null) {
            queueName = "";
        }
        VirtualQueueAnalytics.trackAction$default(virtualQueueAnalytics, companion.getQueueName(queueName) + AnalyticsConstants.GUEST_SELECTION, "LearnMore", null, null, null, null, 60, null);
    }

    private final void trackActionJoinQueue(String queueName) {
        VirtualQueueAnalytics.trackAction$default(this.virtualQueueAnalytics, AnalyticsConstants.JOIN + VirtualQueueAnalytics.INSTANCE.getQueueName(queueName), "LearnMore", null, null, null, null, 60, null);
    }

    public final void resetErrorListener() {
        this.serviceErrorListener.postValue((Object) null);
    }

    public final void resetOnQueueJoinedListener() {
        this.virtualQueueRepository.resetOnQueueJoinedListener();
    }
}
