package com.disney.cruise.disneycruise.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.delegates.BlankSpaceDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.CruiseInfoCtaSectionDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DashboardImageLogoDA;
import com.disney.cruise.disneycruise.adapters.delegates.DashboardPurchaseDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PositionInLineDashboardDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.ProgressWheelDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.ProgressWheelViewRM;
import com.disney.cruise.disneycruise.adapters.delegates.SpaceFillerDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.SpotlightSectionDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.SubtitleSectionDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.TitleSectionDelegate;
import com.disney.cruise.disneycruise.model.DashboardCtaSection;
import com.disney.cruise.disneycruise.model.DashboardPurchaseHeader;
import com.disney.cruise.disneycruise.model.DashboardSubtitleItem;
import com.disney.cruise.disneycruise.model.DashboardTitleItem;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.model.SpaceFillerModel;
import com.disney.cruise.disneycruise.model.SpotlightsDashboardItem;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.common.adapter.BiteSizeRoundedCardDA;
import com.go.disney.disneycruise.common.adapter.BiteSizeRoundedCardRM;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.adapter.HeaderHomeSectionDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillCardDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewDA;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewRM;
import com.go.disney.disneycruise.common.adapter.RoundedCardWithCTADA;
import com.go.disney.disneycruise.common.adapter.RoundedCardWithCTARM;
import com.go.disney.disneycruise.common.adapter.TitleSectionBarDA;
import com.go.disney.disneycruise.common.adapter.VirtualQueueDA;
import com.go.disney.disneycruise.common.adapter.VirtualQueueRM;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.home.bookables.adapter.BookableSectionDelegate;
import com.go.disney.disneycruise.home.bookables.adapter.BookableTileDelegate;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightCardDelegate;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.view.SpotlightCardsCarousel;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.eservices.ui.view.RoomServiceCardView;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceCardItem;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter.RoomServiceSectionDelegate;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.Content;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.ContentAccessibility;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Strings;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DashboardAdapter extends PlanAdapter {
    private HeaderHomeSectionDA HeaderHomeSectionDA;
    private BookableSectionDelegate bookableSectionDelegate;
    private BlankSpaceDelegate.Dimension bookableSectionMarker;
    private HomeScreenContent.Bookables.Section bookablesSection;
    private final Context context;
    private DashboardCtaSection dashboardCtaSection;
    private DashboardImageLogoDA dashboardImageLogoDA;
    private CommonImageViewRM dashboardImageLogoRM;
    private DefaultItemAnimator defaultItemAnimator;
    private BlankSpaceDelegate.Dimension disneyUnchartedAdventureLogoMarker;
    private BlankSpaceDelegate.Dimension disneyUnchartedAdventureMarker;
    private boolean duaCardViewTrackSent;
    private SpaceFillerModel emptySpotlightSectionFiller;
    private HeaderHomeSectionDA.HeaderHomeSectionItem headerHomeSectionItem;
    private final OnInteractionListener listener;
    private BiteSizeRoundedCardDA magicBandCardDelegate;
    private BiteSizeRoundedCardRM magicBandCardRM;
    private BlankSpaceDelegate.Dimension magicBandMarker;
    private MusterDrillCardDA musterDrillCardDelegate;
    private BlankSpaceDelegate.Dimension musterDrillMarker;
    private BlankSpaceDelegate.Dimension musterDrillSpacer;
    private MusterStationDescriptionCardDA musterStationDescriptionCardDelegate;
    private DashboardSubtitleItem myPlansSubtitle;
    private BlankSpaceDelegate.Dimension planningDeskMarker;
    private ProgressWheelDelegate progressWheelDelegate;
    private ProgressWheelViewRM progressWheelViewRM;
    private DashboardPurchaseHeader purchaseHeader;
    private BlankSpaceDelegate.Dimension purchaseSectionMarker;
    private RecentPurchaseEntryViewDA recentPurchaseEntryViewDelegate;
    private boolean recentPurchaseTrackSent;
    private RecyclerView recyclerView;
    private RoomServiceSectionDelegate roomServiceSectionDelegate;
    private BlankSpaceDelegate.Dimension roomServiceSectionMarker;
    private RoundedCardWithCTADA roundedCardWithCTADA;
    private RoundedCardWithCTARM roundedCardWithCTARM;
    private ShipImageUtils shipImageUtils;
    private SpotlightSectionDelegate spotlightSectionDelegate;
    private BlankSpaceDelegate.Dimension spotlightSectionMarker;
    private boolean spotlightViewTrackSent;
    private VacationPlanningDesk vacationPlanningDesk;
    private VirtualQueueDA virtualQueueDelegate;
    private BlankSpaceDelegate.Dimension virtualQueueSectionMarker;

    public interface OnInteractionListener {
        void onDuaCardViewed();

        void onMyPlansSubtitleSectionViewed();

        void onRecentPurchaseSectionViewed();

        void onSpotlightSectionViewed(SpotlightItem spotlightItem);

        void onVirtualQueueCardViewed();
    }

    public DashboardAdapter(OnInteractionListener listener, Context context, Fragment fragment, String user, ShipImageUtils shipImageUtils, RemoteConfig remoteConfig) {
        super(context, true, remoteConfig);
        this.listener = listener;
        this.context = context;
        this.defaultItemAnimator = new DefaultItemAnimator();
        this.spotlightViewTrackSent = false;
        this.recentPurchaseTrackSent = false;
        this.shipImageUtils = shipImageUtils;
        Preconditions.checkArgument(fragment instanceof BookableTileDelegate.OnBookableTileClickListener);
        Preconditions.checkArgument(fragment instanceof SpotlightCardDelegate.OnSpotlightCardClickListener);
        Preconditions.checkArgument(fragment instanceof CruiseInfoCtaSectionDelegate.CTASectionListener);
        Preconditions.checkArgument(fragment instanceof SubtitleSectionDelegate.SubtitleClickListener);
        Preconditions.checkArgument(fragment instanceof PositionInLineDashboardDelegate.PositionInLineClickListener);
        Preconditions.checkArgument(fragment instanceof DashboardPurchaseDelegate.PurchaseClickListener);
        Preconditions.checkArgument(fragment instanceof RoomServiceCardView.OnInteractionListener);
        Preconditions.checkArgument(fragment instanceof VirtualQueueDA.ActionListener);
        TitleSectionDelegate titleSectionDelegate = new TitleSectionDelegate();
        SubtitleSectionDelegate subtitleSectionDelegate = new SubtitleSectionDelegate((SubtitleSectionDelegate.SubtitleClickListener) fragment);
        DashboardPurchaseDelegate dashboardPurchaseDelegate = new DashboardPurchaseDelegate((DashboardPurchaseDelegate.PurchaseClickListener) fragment);
        HeaderHomeSectionDA.HeaderHomeSectionItem headerHomeSectionItem = new HeaderHomeSectionDA.HeaderHomeSectionItem();
        this.headerHomeSectionItem = headerHomeSectionItem;
        ViewType viewType = ViewType.SHIP_ANIMATION_HEADER;
        headerHomeSectionItem.setViewType(viewType.ordinal());
        this.HeaderHomeSectionDA = new HeaderHomeSectionDA((HeaderHomeSectionDA.OnInteractionListener) fragment);
        this.headerHomeSectionItem.setFirstElementFocusable(true);
        this.dashboardCtaSection = new DashboardCtaSection();
        CruiseInfoCtaSectionDelegate cruiseInfoCtaSectionDelegate = new CruiseInfoCtaSectionDelegate((CruiseInfoCtaSectionDelegate.CTASectionListener) fragment);
        this.roomServiceSectionDelegate = new RoomServiceSectionDelegate((RoomServiceCardView.OnInteractionListener) fragment);
        this.bookableSectionDelegate = new BookableSectionDelegate((BookableTileDelegate.OnBookableTileClickListener) fragment);
        VirtualQueueDA virtualQueueDA = new VirtualQueueDA();
        this.virtualQueueDelegate = virtualQueueDA;
        virtualQueueDA.setActionListener((VirtualQueueDA.ActionListener) fragment);
        this.spotlightSectionDelegate = new SpotlightSectionDelegate((SpotlightCardsCarousel.OnInteractionListener) fragment);
        this.delegateAdapters.put(130, new TitleSectionBarDA());
        this.musterDrillCardDelegate = new MusterDrillCardDA((MusterDrillCardDA.OnMusterCardClickListener) fragment);
        DelegateClickEventListener delegateClickEventListener = (DelegateClickEventListener) fragment;
        this.musterStationDescriptionCardDelegate = new MusterStationDescriptionCardDA(delegateClickEventListener);
        this.magicBandCardDelegate = new BiteSizeRoundedCardDA(delegateClickEventListener);
        this.recentPurchaseEntryViewDelegate = new RecentPurchaseEntryViewDA((RecentPurchaseEntryViewDA.PurchaseEntryListener) fragment);
        this.roundedCardWithCTADA = new RoundedCardWithCTADA(delegateClickEventListener);
        this.dashboardImageLogoDA = new DashboardImageLogoDA();
        this.progressWheelDelegate = new ProgressWheelDelegate();
        this.delegateAdapters.put(111, this.virtualQueueDelegate);
        this.delegateAdapters.put(ViewType.EMPTY_SPACE.ordinal(), new BlankSpaceDelegate());
        this.delegateAdapters.put(viewType.ordinal(), this.HeaderHomeSectionDA);
        this.delegateAdapters.put(ViewType.DASHBOARD_TITLE_ITEM.ordinal(), titleSectionDelegate);
        this.delegateAdapters.put(ViewType.DASHBOARD_SUBTITLE_ITEM.ordinal(), subtitleSectionDelegate);
        this.delegateAdapters.put(ViewType.ROOM_SERVICE_ITEM.ordinal(), this.roomServiceSectionDelegate);
        this.delegateAdapters.put(ViewType.SPOTLIGHT_DASHBOARD_ITEM.ordinal(), this.spotlightSectionDelegate);
        this.delegateAdapters.put(ViewType.BOOKABLE_SECTION_DASHBOARD.ordinal(), this.bookableSectionDelegate);
        this.delegateAdapters.put(ViewType.CTA_SECTION_ITEM.ordinal(), cruiseInfoCtaSectionDelegate);
        this.delegateAdapters.put(ViewType.SPACE_FILLER.ordinal(), new SpaceFillerDelegate());
        this.delegateAdapters.put(ViewType.DASHBOARD_PURCHASE_HEADER.ordinal(), dashboardPurchaseDelegate);
        this.delegateAdapters.put(ViewType.POSITION_IN_LINE.ordinal(), new PositionInLineDashboardDelegate((PositionInLineDashboardDelegate.PositionInLineClickListener) fragment));
        this.delegateAdapters.put(132, this.musterDrillCardDelegate);
        this.delegateAdapters.put(135, this.musterStationDescriptionCardDelegate);
        this.delegateAdapters.put(134, this.recentPurchaseEntryViewDelegate);
        this.delegateAdapters.put(180, this.roundedCardWithCTADA);
        this.delegateAdapters.put(187, this.magicBandCardDelegate);
        this.delegateAdapters.put(125, this.dashboardImageLogoDA);
        this.delegateAdapters.put(189, this.progressWheelDelegate);
        buildDashboard(user);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @SuppressLint({"ResourceType"})
    private void buildDashboard(String str) {
        this.items.add((T) this.headerHomeSectionItem);
        this.items.add(this.dashboardCtaSection);
        BlankSpaceDelegate.Dimension dimension = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.roomServiceSectionMarker = dimension;
        this.items.add(dimension);
        BlankSpaceDelegate.Dimension dimension2 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.musterDrillSpacer = dimension2;
        this.items.add(dimension2);
        BlankSpaceDelegate.Dimension dimension3 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.musterDrillMarker = dimension3;
        this.items.add(dimension3);
        BlankSpaceDelegate.Dimension dimension4 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.virtualQueueSectionMarker = dimension4;
        this.items.add(dimension4);
        this.items.add(new DashboardTitleItem(this.context.getString(R$string.dashboard_my_plans)));
        DashboardSubtitleItem dashboardSubtitleItem = new DashboardSubtitleItem(this.context.getString(R$string.dashboard_see_all_plans));
        this.myPlansSubtitle = dashboardSubtitleItem;
        this.items.add(dashboardSubtitleItem);
        ProgressWheelViewRM progressWheelViewRM = new ProgressWheelViewRM();
        this.progressWheelViewRM = progressWheelViewRM;
        this.items.add(progressWheelViewRM);
        this.disneyUnchartedAdventureLogoMarker = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.disneyUnchartedAdventureMarker = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.items.add(this.disneyUnchartedAdventureLogoMarker);
        this.items.add(this.disneyUnchartedAdventureMarker);
        BlankSpaceDelegate.Dimension dimension5 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.bookableSectionMarker = dimension5;
        this.items.add(dimension5);
        BlankSpaceDelegate.Dimension dimension6 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.planningDeskMarker = dimension6;
        this.items.add(dimension6);
        BlankSpaceDelegate.Dimension dimension7 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.purchaseSectionMarker = dimension7;
        this.items.add(dimension7);
        this.items.add(new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen));
        BlankSpaceDelegate.Dimension dimension8 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.magicBandMarker = dimension8;
        this.items.add(dimension8);
        BlankSpaceDelegate.Dimension dimension9 = new BlankSpaceDelegate.Dimension(R$dimen.zero_dimen);
        this.spotlightSectionMarker = dimension9;
        this.items.add(dimension9);
        SpaceFillerModel spaceFillerModel = new SpaceFillerModel(0);
        this.emptySpotlightSectionFiller = spaceFillerModel;
        this.items.add(spaceFillerModel);
    }

    private int getPurchaseSectionPosition() {
        return this.items.indexOf(this.purchaseSectionMarker) + 1;
    }

    public void setPurchaseSection(FolioHomeScreenData folioHomeScreenData, List<RecyclerViewType> orders) {
        int purchaseSectionPosition = getPurchaseSectionPosition();
        clearPurchaseItem();
        addRecentPurchaseItem(purchaseSectionPosition, folioHomeScreenData, orders);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void addRecentPurchaseItem(int i, FolioHomeScreenData folioHomeScreenData, List<RecyclerViewType> list) {
        String str;
        String subTitle;
        String title;
        String subTitle2;
        String str2;
        String alt;
        String str3;
        if (list != null) {
            Content content = folioHomeScreenData.getContent();
            ContentAccessibility contentAccessibility = folioHomeScreenData.getContentAccessibility();
            ContentCTA ctaButton = folioHomeScreenData.getCtaButton();
            if (content == null) {
                str = "";
                subTitle = str;
            } else {
                String title2 = content.getTitle();
                subTitle = content.getSubTitle();
                str = title2;
            }
            if (contentAccessibility == null) {
                title = "";
                subTitle2 = title;
            } else {
                title = contentAccessibility.getTitle();
                subTitle2 = contentAccessibility.getSubTitle();
            }
            if (ctaButton == null) {
                str2 = "";
                alt = str2;
                str3 = alt;
            } else {
                String label = ctaButton.getLabel();
                String action = ctaButton.getAction();
                alt = ctaButton.getAlt();
                str3 = action;
                str2 = label;
            }
            this.purchaseHeader = new DashboardPurchaseHeader(str, str2, subTitle, this.context.getString(R.string.accessibility_label_comma_separate_heading, title), alt, subTitle2, str3);
            this.items.addAll(i, list);
            this.items.add(i, this.purchaseHeader);
            notifyItemRangeInserted(i, list.size() + 1);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void clearPurchaseItem() {
        int purchaseSectionPosition = getPurchaseSectionPosition();
        if (isRecentPurchaseItemExist()) {
            List<RecyclerViewType> recentPurchaseItems = getRecentPurchaseItems();
            this.items.removeAll(recentPurchaseItems);
            this.items.remove(purchaseSectionPosition);
            notifyItemRangeRemoved(purchaseSectionPosition, recentPurchaseItems.size() + 1);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setVirtualQueueSection(List<VirtualQueueRM<VirtualQueue>> list) {
        if (list == null || list.isEmpty()) {
            clearVirtualQueueSection();
            return;
        }
        int virtualQueueItemPosition = getVirtualQueueItemPosition();
        checkWhetherPositionChanged(virtualQueueItemPosition, list);
        if (isVirtualQueueItemExist()) {
            removeVirtualQueuesNotInList(list);
            Iterator<VirtualQueueRM<VirtualQueue>> it = list.iterator();
            while (it.hasNext()) {
                updateVirtualQueueItem(it.next(), virtualQueueItemPosition + 1);
            }
            return;
        }
        this.items.addAll(virtualQueueItemPosition, list);
        this.items.add(virtualQueueItemPosition, new DashboardTitleItem(this.context.getString(R$string.dashboard_item_header_virtual_queue), true));
        notifyItemRangeInserted(virtualQueueItemPosition, list.size() + 1);
    }

    private void checkWhetherPositionChanged(int position, List<VirtualQueueRM<VirtualQueue>> virtualQueueRMS) {
        if (virtualQueueRMS == null || virtualQueueRMS.size() <= 0) {
            return;
        }
        VirtualQueueRM virtualQueueRM = (RecyclerViewType) this.items.get(position + 1);
        if (virtualQueueRM instanceof VirtualQueueRM) {
            VirtualQueueRM virtualQueueRM2 = virtualQueueRM;
            if (virtualQueueRM2.getData() instanceof VirtualQueue) {
                if (((VirtualQueue) virtualQueueRMS.get(0).getData()).getSortOrder() != ((VirtualQueue) virtualQueueRM2.getData()).getSortOrder()) {
                    clearVirtualQueueSection();
                    setVirtualQueueSection(virtualQueueRMS);
                }
            }
        }
    }

    private void removeVirtualQueuesNotInList(List<VirtualQueueRM<VirtualQueue>> virtualQueueRMS) {
        List<RecyclerViewType> virtualQueueItems = getVirtualQueueItems();
        for (int i = 0; i < virtualQueueItems.size(); i++) {
            VirtualQueueRM virtualQueueRM = (RecyclerViewType) virtualQueueItems.get(i);
            boolean z = false;
            for (VirtualQueueRM<VirtualQueue> virtualQueueRM2 : virtualQueueRMS) {
                if (virtualQueueRM instanceof VirtualQueueRM) {
                    VirtualQueueRM virtualQueueRM3 = virtualQueueRM;
                    if ((virtualQueueRM3.getData() instanceof VirtualQueue) && Objects.equals(((VirtualQueue) virtualQueueRM3.getData()).getQueueName(), ((VirtualQueue) virtualQueueRM2.getData()).getQueueName())) {
                        z = true;
                    }
                }
            }
            if (!z) {
                removeViewTypeAndNotify(virtualQueueRM);
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void clearVirtualQueueSection() {
        if (isVirtualQueueItemExist()) {
            List<RecyclerViewType> virtualQueueItems = getVirtualQueueItems();
            this.items.removeAll(virtualQueueItems);
            int virtualQueueItemPosition = getVirtualQueueItemPosition();
            this.items.remove(virtualQueueItemPosition);
            notifyItemRangeRemoved(virtualQueueItemPosition, virtualQueueItems.size() + 1);
        }
    }

    private int getVirtualQueueItemPosition() {
        return this.items.indexOf(this.virtualQueueSectionMarker) + 1;
    }

    private boolean isVirtualQueueItemExist() {
        return !CollectionsUtils.isNullOrEmpty(getVirtualQueueItems());
    }

    private boolean isRecentPurchaseItemExist() {
        return !CollectionsUtils.isNullOrEmpty(getRecentPurchaseItems());
    }

    public static /* synthetic */ boolean $r8$lambda$5fpMXKzrWT9r95Cws6uxV3WSIKc(RecyclerViewType recyclerViewType) {
        return recyclerViewType instanceof VirtualQueueRM;
    }

    private List<RecyclerViewType> getVirtualQueueItems() {
        return FluentIterable.from(this.items).filter(new Predicate() { // from class: com.disney.cruise.disneycruise.adapters.DashboardAdapter$$ExternalSyntheticLambda1
            public final boolean apply(Object obj) {
                return DashboardAdapter.$r8$lambda$5fpMXKzrWT9r95Cws6uxV3WSIKc((RecyclerViewType) obj);
            }
        }).toList();
    }

    private boolean isDuaCardViewTrackSent() {
        return !CollectionsUtils.isNullOrEmpty(getDuaCardItems());
    }

    public static /* synthetic */ boolean $r8$lambda$87ZMVMYHDEGn1673_Ic2vdUNPvg(RecyclerViewType recyclerViewType) {
        return recyclerViewType instanceof RoundedCardWithCTARM;
    }

    private List<RecyclerViewType> getDuaCardItems() {
        return FluentIterable.from(this.items).filter(new Predicate() { // from class: com.disney.cruise.disneycruise.adapters.DashboardAdapter$$ExternalSyntheticLambda3
            public final boolean apply(Object obj) {
                return DashboardAdapter.$r8$lambda$87ZMVMYHDEGn1673_Ic2vdUNPvg((RecyclerViewType) obj);
            }
        }).toList();
    }

    /* JADX INFO: renamed from: $r8$lambda$eiCEf8BYuo7v68fOYX-qxzd-cpo, reason: not valid java name */
    public static /* synthetic */ boolean m540$r8$lambda$eiCEf8BYuo7v68fOYXqxzdcpo(RecyclerViewType recyclerViewType) {
        return recyclerViewType instanceof RecentPurchaseEntryViewRM;
    }

    private List<RecyclerViewType> getRecentPurchaseItems() {
        return FluentIterable.from(this.items).filter(new Predicate() { // from class: com.disney.cruise.disneycruise.adapters.DashboardAdapter$$ExternalSyntheticLambda2
            public final boolean apply(Object obj) {
                return DashboardAdapter.m540$r8$lambda$eiCEf8BYuo7v68fOYXqxzdcpo((RecyclerViewType) obj);
            }
        }).toList();
    }

    private void updateVirtualQueueItem(VirtualQueueRM<VirtualQueue> virtualQueueRM, int position) {
        Iterator<RecyclerViewType> it = getVirtualQueueItems().iterator();
        boolean z = false;
        while (it.hasNext()) {
            VirtualQueueRM virtualQueueRM2 = (RecyclerViewType) it.next();
            if (virtualQueueRM2 instanceof VirtualQueueRM) {
                VirtualQueueRM virtualQueueRM3 = virtualQueueRM2;
                if (Objects.equals(((VirtualQueue) virtualQueueRM3.getData()).getQueueName(), ((VirtualQueue) virtualQueueRM.getData()).getQueueName())) {
                    ((VirtualQueue) virtualQueueRM3.getData()).setLeaveQueueAlertMessage(((VirtualQueue) virtualQueueRM.getData()).getLeaveQueueAlertMessage());
                    if (Objects.equals(virtualQueueRM3.getVirtualQueueCardViewState(), virtualQueueRM.getVirtualQueueCardViewState())) {
                        virtualQueueRM3.setVirtualQueueCardViewState(virtualQueueRM.getVirtualQueueCardViewState());
                        virtualQueueRM3.updateData();
                    } else {
                        virtualQueueRM3.setVirtualQueueCardViewState(virtualQueueRM.getVirtualQueueCardViewState());
                        notifyItemChanged(position);
                    }
                    z = true;
                }
            }
            position++;
        }
        if (z) {
            return;
        }
        addViewTypeOnceAndNotify(position, virtualQueueRM);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setSpotlightSection(List<SpotlightItem> list) {
        clearSpotlightSection();
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return;
        }
        setSpaceFiller(0);
        this.items.add(getSpotlightFirstItemPosition(), new SpotlightsDashboardItem(list, this.shipImageUtils.getPlaceHolderImageIdForShip()));
        notifyItemInserted(getSpotlightFirstItemPosition());
    }

    public void setSpaceFiller(int spaceToFill) {
        this.emptySpotlightSectionFiller.setSize(spaceToFill);
        notifyItemChanged(this.items.indexOf(this.emptySpotlightSectionFiller));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setMyPlansSection(List<Plan> list) {
        if (getMyPlansItems().equals(list)) {
            return;
        }
        setItemAnimatorEnabled(true);
        clearMyPlansSection();
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return;
        }
        int i = 0;
        while (i < list.size()) {
            Plan plan = list.get(i);
            i++;
            plan.setDayActivityPosition(i);
            plan.setDayActivityCount(list.size());
        }
        clearLoadingMyPlans();
        this.items.addAll(getMyPlansFirstItemPosition(), list);
        notifyItemRangeInserted(getMyPlansFirstItemPosition(), list.size());
    }

    private int getProgressWheelDelegatePosition() {
        return this.items.indexOf(this.progressWheelViewRM);
    }

    private int getSpotlightFirstItemPosition() {
        return this.items.indexOf(this.spotlightSectionMarker) + 1;
    }

    private int getMyPlansFirstItemPosition() {
        return this.items.indexOf(this.myPlansSubtitle) + 1;
    }

    public void animateMyPlansSection(List<Plan> data) {
        setItemAnimatorEnabled(true);
        int myPlansFirstItemPosition = getMyPlansFirstItemPosition();
        if (!CollectionsUtils.isNullOrEmpty(data)) {
            Plan plan = data.get(0);
            if (data.size() == 2) {
                if (getMyPlansItemCount() == 2) {
                    Plan plan2 = (Plan) this.items.get(myPlansFirstItemPosition);
                    replaceItem(myPlansFirstItemPosition, updateContentDescription(plan, plan2.getDayActivityPosition(), plan2.getDayActivityCount()));
                    return;
                } else {
                    removeItem(myPlansFirstItemPosition);
                    return;
                }
            }
            if (getMyPlansItemCount() == 2) {
                int i = myPlansFirstItemPosition + 1;
                replaceItem(i, updateContentDescription((Plan) this.items.get(i), 1, 1));
                removeItem(myPlansFirstItemPosition);
                return;
            } else {
                Plan plan3 = (Plan) this.items.get(myPlansFirstItemPosition);
                replaceItem(myPlansFirstItemPosition, updateContentDescription(plan, plan3.getDayActivityPosition(), plan3.getDayActivityCount()));
                return;
            }
        }
        if (getMyPlansItemCount() == 1) {
            int i2 = myPlansFirstItemPosition + 1;
            if (this.items.get(i2) instanceof Plan) {
                replaceItem(i2, updateContentDescription((Plan) this.items.get(i2), 1, 1));
                removeItem(myPlansFirstItemPosition);
                return;
            }
        }
        clearMyPlansSection();
    }

    private int getBookableSectionMarkerPosition() {
        return this.items.indexOf(this.bookableSectionMarker);
    }

    private int getBookablesSectionFirstItemPosition() {
        return this.items.indexOf(this.bookablesSection);
    }

    public void setBookableSection(HomeScreenContent.Bookables bookables) {
        if (!isBookableVisible()) {
            showBookablesSection(bookables);
        } else {
            if (getBookablesItems().equals(bookables.getSections())) {
                return;
            }
            clearBookablesSection();
            showBookablesSection(bookables);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void showBookablesSection(HomeScreenContent.Bookables bookables) {
        int bookableSectionMarkerPosition = getBookableSectionMarkerPosition();
        List sections = bookables.getSections();
        if (CollectionsUtils.isNullOrEmpty(sections)) {
            return;
        }
        HomeScreenContent.Bookables.Section section = (HomeScreenContent.Bookables.Section) sections.get(0);
        this.bookablesSection = section;
        if (CollectionsUtils.isNullOrEmpty(section.getTiles())) {
            return;
        }
        if (Strings.isNullOrEmpty(this.bookablesSection.getDescription())) {
            this.bookablesSection = new HomeScreenContent.Bookables.Section(this.bookablesSection.getCode(), this.context.getString(R$string.bookable_dashboard_description), this.bookablesSection.getTiles(), this.bookablesSection.getTitle());
        }
        this.items.add(bookableSectionMarkerPosition, (T) this.bookablesSection);
        notifyItemInserted(bookableSectionMarkerPosition);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void clearBookablesSection() {
        int bookablesSectionFirstItemPosition = getBookablesSectionFirstItemPosition();
        if (bookablesSectionFirstItemPosition == -1 || !isBookableVisible()) {
            return;
        }
        List<RecyclerViewType> bookablesItems = getBookablesItems();
        this.items.removeAll(bookablesItems);
        notifyItemRangeRemoved(bookablesSectionFirstItemPosition, bookablesItems.size());
    }

    public static /* synthetic */ boolean $r8$lambda$UsHSpmcxReweCcbiskhdrqSMlF4(RecyclerViewType recyclerViewType) {
        return recyclerViewType instanceof HomeScreenContent.Bookables.Section;
    }

    private List<RecyclerViewType> getBookablesItems() {
        return FluentIterable.from(this.items).filter(new Predicate() { // from class: com.disney.cruise.disneycruise.adapters.DashboardAdapter$$ExternalSyntheticLambda0
            public final boolean apply(Object obj) {
                return DashboardAdapter.$r8$lambda$UsHSpmcxReweCcbiskhdrqSMlF4((RecyclerViewType) obj);
            }
        }).toList();
    }

    private boolean isBookableVisible() {
        return !CollectionsUtils.isNullOrEmpty(getBookablesItems());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showDisneyUnchartedAdventureItem(RecyclerViewType recyclerViewType) {
        int disneyUnchartedAdventurePosition = getDisneyUnchartedAdventurePosition();
        int disneyUnchartedAdventureLogoPosition = getDisneyUnchartedAdventureLogoPosition();
        if (recyclerViewType.getViewType() == 180) {
            this.roundedCardWithCTARM = (RoundedCardWithCTARM) recyclerViewType;
            CommonImageViewRM commonImageViewRM = new CommonImageViewRM((Integer) null, Integer.valueOf(R$drawable.disney_uncharted_adventure_logo), (Bitmap) null, (Drawable) null, (ImageView.ScaleType) null, (Integer) null, (Integer) null, Integer.valueOf(R.dimen.margin24), (Integer) null, (Integer) null, (String) null, (String) null, this.context.getString(R$string.disney_uncharted_adventure_logo_accessibility));
            this.dashboardImageLogoRM = commonImageViewRM;
            this.items.set(disneyUnchartedAdventureLogoPosition, (T) commonImageViewRM);
            this.items.set(disneyUnchartedAdventurePosition, (T) this.roundedCardWithCTARM);
        }
        notifyItemChanged(disneyUnchartedAdventureLogoPosition);
        notifyItemChanged(disneyUnchartedAdventurePosition);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showMagicBandItem(RecyclerViewType recyclerViewType) {
        int magicBandPosition = getMagicBandPosition();
        if (recyclerViewType.getViewType() == 187) {
            BiteSizeRoundedCardRM biteSizeRoundedCardRM = (BiteSizeRoundedCardRM) recyclerViewType;
            this.magicBandCardRM = biteSizeRoundedCardRM;
            this.items.set(magicBandPosition, (T) biteSizeRoundedCardRM);
        }
        this.items.set(magicBandPosition - 1, new DashboardTitleItem(this.context.getString(R$string.dashboard_disney_band_plus)));
        notifyItemChanged(magicBandPosition);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void removeDisneyUnchartedAdventureItem() {
        int disneyUnchartedAdventurePosition = getDisneyUnchartedAdventurePosition();
        int disneyUnchartedAdventureLogoPosition = getDisneyUnchartedAdventureLogoPosition();
        this.items.set(disneyUnchartedAdventureLogoPosition, this.disneyUnchartedAdventureLogoMarker);
        this.items.set(disneyUnchartedAdventurePosition, this.disneyUnchartedAdventureMarker);
        this.roundedCardWithCTARM = null;
        this.dashboardImageLogoRM = null;
        notifyItemChanged(disneyUnchartedAdventureLogoPosition);
        notifyItemChanged(disneyUnchartedAdventurePosition);
    }

    private int getDisneyUnchartedAdventurePosition() {
        List<T> list = this.items;
        BlankSpaceDelegate.Dimension dimension = this.roundedCardWithCTARM;
        if (dimension == null) {
            dimension = this.disneyUnchartedAdventureMarker;
        }
        return list.indexOf(dimension);
    }

    private int getMagicBandPosition() {
        List<T> list = this.items;
        BlankSpaceDelegate.Dimension dimension = this.magicBandCardRM;
        if (dimension == null) {
            dimension = this.magicBandMarker;
        }
        return list.indexOf(dimension);
    }

    private int getDisneyUnchartedAdventureLogoPosition() {
        List<T> list = this.items;
        BlankSpaceDelegate.Dimension dimension = this.dashboardImageLogoRM;
        if (dimension == null) {
            dimension = this.disneyUnchartedAdventureLogoMarker;
        }
        return list.indexOf(dimension);
    }

    public void trackSectionsByPosition(int firstVisibleItemPosition, int lastVisibleItemPosition) {
        if (lastVisibleItemPosition == -1) {
            lastVisibleItemPosition = firstVisibleItemPosition;
        }
        trackWhenMyPlanIsViewed(firstVisibleItemPosition, lastVisibleItemPosition);
        trackWhenSpotlightIsViewed(firstVisibleItemPosition, lastVisibleItemPosition);
        trackVirtualQueueCardIsViewed(firstVisibleItemPosition, lastVisibleItemPosition);
        trackWhenRecentPurchaseIsViewed(firstVisibleItemPosition, lastVisibleItemPosition);
        trackWhenDuaCardIsViewed(firstVisibleItemPosition, lastVisibleItemPosition);
    }

    private void trackWhenDuaCardIsViewed(int firstVisibleItemPosition, int lastVisibleItemPosition) {
        if (firstVisibleItemPosition == this.items.indexOf(this.roundedCardWithCTARM) || lastVisibleItemPosition == this.items.indexOf(this.roundedCardWithCTARM)) {
            trackDuaCardIsViewed();
        }
    }

    private void trackDuaCardIsViewed() {
        if (this.duaCardViewTrackSent || !isDuaCardViewTrackSent() || getDuaCardItems().isEmpty()) {
            return;
        }
        this.listener.onDuaCardViewed();
        this.duaCardViewTrackSent = true;
    }

    private void trackWhenRecentPurchaseIsViewed(int firstVisibleItemPosition, int lastVisibleItemPosition) {
        if (firstVisibleItemPosition == this.items.indexOf(this.purchaseSectionMarker) || lastVisibleItemPosition == this.items.indexOf(this.purchaseSectionMarker)) {
            trackRecentPurchaseIsViewed();
        } else {
            this.recentPurchaseTrackSent = false;
        }
    }

    private void trackRecentPurchaseIsViewed() {
        if (this.recentPurchaseTrackSent || !isRecentPurchaseItemExist() || getRecentPurchaseItems().isEmpty()) {
            return;
        }
        this.listener.onRecentPurchaseSectionViewed();
        this.recentPurchaseTrackSent = true;
    }

    private void trackVirtualQueueCardIsViewed(int firstVisibleItemPosition, int lastVisibleItemPosition) {
        if (currentItemIsPartOfVirtualQueueSection(firstVisibleItemPosition) || currentItemIsPartOfVirtualQueueSection(lastVisibleItemPosition)) {
            this.listener.onVirtualQueueCardViewed();
        }
    }

    private boolean currentItemIsPartOfVirtualQueueSection(int completelyVisibleItemPosition) {
        return this.items.size() > completelyVisibleItemPosition && completelyVisibleItemPosition >= 0 && (this.items.get(completelyVisibleItemPosition) instanceof VirtualQueueRM);
    }

    public VirtualQueueRM<?> getVirtualQueueRm(int position) {
        if (currentItemIsPartOfVirtualQueueSection(position)) {
            return (VirtualQueueRM) this.items.get(position);
        }
        return null;
    }

    private void trackWhenMyPlanIsViewed(int firstVisibleItemPosition, int lastVisibleItemPosition) {
        if (currentItemIsPartOfMyPlanSection(firstVisibleItemPosition) || currentItemIsPartOfMyPlanSection(lastVisibleItemPosition)) {
            this.listener.onMyPlansSubtitleSectionViewed();
        }
    }

    private void trackWhenSpotlightIsViewed(int firstVisibleItemPosition, int lastVisibleItemPosition) {
        if (firstVisibleItemPosition == this.items.indexOf(this.spotlightSectionMarker) || lastVisibleItemPosition == this.items.indexOf(this.spotlightSectionMarker)) {
            trackSpotlightSectionViewed();
        } else {
            this.spotlightViewTrackSent = false;
        }
    }

    private boolean currentItemIsPartOfMyPlanSection(int completelyVisibleItemPosition) {
        return this.items.get(completelyVisibleItemPosition) instanceof Plan;
    }

    private void trackSpotlightSectionViewed() {
        if (this.spotlightViewTrackSent) {
            return;
        }
        RecyclerViewType recyclerViewType = (RecyclerViewType) this.items.get(getSpotlightFirstItemPosition());
        if (recyclerViewType instanceof SpotlightsDashboardItem) {
            SpotlightsDashboardItem spotlightsDashboardItem = (SpotlightsDashboardItem) recyclerViewType;
            if (spotlightsDashboardItem.getSpotlightItemList().isEmpty()) {
                return;
            }
            this.listener.onSpotlightSectionViewed((SpotlightItem) spotlightsDashboardItem.getSpotlightItemList().get(0));
            this.spotlightViewTrackSent = true;
        }
    }

    private Plan updateContentDescription(Plan plan, int position, int count) {
        plan.setDayActivityPosition(position);
        plan.setDayActivityCount(count);
        return plan;
    }

    private int getPlanningDeskSectionPosition() {
        return this.items.indexOf(this.planningDeskMarker) + 1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showVacationPlanningDeskSection(VacationPlanningDesk vacationPlanningDesk) {
        VacationPlanningDesk vacationPlanningDesk2 = this.vacationPlanningDesk;
        if (vacationPlanningDesk2 != null) {
            int iIndexOf = this.items.indexOf(vacationPlanningDesk2);
            this.items.set(iIndexOf, (T) vacationPlanningDesk);
            setItemAnimatorEnabled(shouldEnableVacationPlanningItemAnimation(vacationPlanningDesk));
            this.vacationPlanningDesk = vacationPlanningDesk;
            vacationPlanningDesk.setViewType(ViewType.POSITION_IN_LINE.ordinal());
            notifyItemChanged(iIndexOf);
            return;
        }
        addPositionInLineItem(getPlanningDeskSectionPosition(), vacationPlanningDesk);
    }

    private boolean shouldEnableVacationPlanningItemAnimation(VacationPlanningDesk desk) {
        return this.vacationPlanningDesk.getGuestPositionInQueue() == -1 || this.vacationPlanningDesk.isLoading() || desk.getGuestPositionInQueue() == -1 || desk.isLoading();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void addPositionInLineItem(int i, VacationPlanningDesk vacationPlanningDesk) {
        this.vacationPlanningDesk = vacationPlanningDesk;
        vacationPlanningDesk.setViewType(ViewType.POSITION_IN_LINE.ordinal());
        this.items.add(i, (T) this.vacationPlanningDesk);
    }

    private int removePositionInLineItem() {
        VacationPlanningDesk vacationPlanningDesk = this.vacationPlanningDesk;
        if (vacationPlanningDesk == null) {
            return -1;
        }
        int iIndexOf = this.items.indexOf(vacationPlanningDesk);
        this.items.remove(iIndexOf);
        this.vacationPlanningDesk = null;
        return iIndexOf;
    }

    public void hideFutureCruiseSection() {
        setItemAnimatorEnabled(true);
        int iRemovePositionInLineItem = removePositionInLineItem();
        if (iRemovePositionInLineItem >= 0) {
            notifyItemRemoved(iRemovePositionInLineItem);
        }
    }

    public void hideFCPositionInLineSection() {
        VacationPlanningDesk vacationPlanningDesk = this.vacationPlanningDesk;
        if (vacationPlanningDesk != null) {
            if (vacationPlanningDesk.getState() == null) {
                hideFutureCruiseSection();
            } else if (this.vacationPlanningDesk.getGuestPositionInQueue() != -1) {
                int iIndexOf = this.items.indexOf(this.vacationPlanningDesk);
                this.vacationPlanningDesk.setGuestPositionInQueue(-1);
                setItemAnimatorEnabled(true);
                notifyItemChanged(iIndexOf);
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showLoadingMyPlans() {
        int myPlansFirstItemPosition = getMyPlansFirstItemPosition();
        if (getProgressWheelDelegatePosition() >= 0 || !getMyPlansItems().isEmpty()) {
            return;
        }
        this.items.add(myPlansFirstItemPosition, this.progressWheelViewRM);
        notifyItemInserted(myPlansFirstItemPosition);
    }

    public void clearLoadingMyPlans() {
        if (getProgressWheelDelegatePosition() > 0) {
            this.items.remove(getProgressWheelDelegatePosition());
            notifyItemRemoved(getMyPlansFirstItemPosition());
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void clearMyPlansSection() {
        List<RecyclerViewType> myPlansItems = getMyPlansItems();
        if (CollectionsUtils.isNullOrEmpty(myPlansItems)) {
            return;
        }
        this.items.removeAll(myPlansItems);
        notifyItemRangeRemoved(getMyPlansFirstItemPosition(), myPlansItems.size());
    }

    private void clearSpotlightSection() {
        if (getSpotlightItemCount() >= 1) {
            this.items.remove(getSpotlightFirstItemPosition());
            notifyItemRemoved(getSpotlightFirstItemPosition());
        }
    }

    public int getSpotlightItemCount() {
        ImmutableList list = FluentIterable.from(this.items).filter(new Predicate<RecyclerViewType>() { // from class: com.disney.cruise.disneycruise.adapters.DashboardAdapter.1
            public boolean apply(RecyclerViewType input) {
                return input instanceof SpotlightsDashboardItem;
            }
        }).toList();
        if (CollectionsUtils.isNullOrEmpty((Collection<?>) list)) {
            return 0;
        }
        return list.size();
    }

    private int getMyPlansItemCount() {
        List<RecyclerViewType> myPlansItems = getMyPlansItems();
        if (CollectionsUtils.isNullOrEmpty(myPlansItems)) {
            return 0;
        }
        return myPlansItems.size();
    }

    private List<RecyclerViewType> getMyPlansItems() {
        return FluentIterable.from(this.items).filter(new Predicate<RecyclerViewType>() { // from class: com.disney.cruise.disneycruise.adapters.DashboardAdapter.2
            public boolean apply(RecyclerViewType input) {
                return input instanceof Plan;
            }
        }).toList();
    }

    public void showFutureCruiseSectionCta() {
        this.dashboardCtaSection.setFutureCruiseEnabled(true);
        notifyItemChanged(this.items.indexOf(this.dashboardCtaSection));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void setRoomServiceSection() {
        RoomServiceCardItem roomServiceCardItem = new RoomServiceCardItem(this.context.getString(com.go.disney.disneycruise.onboard.eservices.R.string.mobile_ordering), this.context.getString(com.go.disney.disneycruise.onboard.eservices.R.string.mobile_ordering), this.context.getString(com.go.disney.disneycruise.onboard.eservices.R.string.mobile_ordering_description), this.context.getString(com.go.disney.disneycruise.onboard.eservices.R.string.place_order_button));
        int iIndexOf = this.items.indexOf(this.roomServiceSectionMarker);
        roomServiceCardItem.setViewType(ViewType.ROOM_SERVICE_ITEM.ordinal());
        this.items.add(iIndexOf, (T) roomServiceCardItem);
    }

    private void setItemAnimatorEnabled(boolean enabled) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            if (enabled && recyclerView.getItemAnimator() == null) {
                this.recyclerView.setItemAnimator(this.defaultItemAnimator);
            } else {
                if (enabled) {
                    return;
                }
                this.recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            }
        }
    }

    public void setCruiseInfoCtaSectionLabels(CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels) {
        this.dashboardCtaSection.setCruiseInfoSectionCtaLabels(cruiseInfoSectionCtaLabels);
        notifyItemChanged(this.items.indexOf(this.dashboardCtaSection));
    }

    public void setDisplayShipTime(Boolean enabled) {
        setItemAnimatorEnabled(false);
        this.headerHomeSectionItem.setDisplayShipTime(enabled.booleanValue());
        notifyItemChanged(this.items.indexOf(this.headerHomeSectionItem));
    }

    public void updateShipTime(String shipTime) {
        setItemAnimatorEnabled(false);
        this.headerHomeSectionItem.setShipTime(shipTime);
        notifyItemChanged(this.items.indexOf(this.headerHomeSectionItem));
    }

    public void updateShipTimeErrorState(Boolean errorState) {
        setItemAnimatorEnabled(false);
        this.headerHomeSectionItem.setShipTimeErrorState(errorState.booleanValue());
        notifyItemChanged(this.items.indexOf(this.headerHomeSectionItem));
    }

    public void updateChatIconCount(int messagesCount) {
        this.headerHomeSectionItem.setChatMessageCount(messagesCount);
        notifyItemChanged(this.items.indexOf(this.headerHomeSectionItem));
    }

    public void setSpotlightPosition(int position) {
        SpotlightSectionDelegate spotlightSectionDelegate = this.spotlightSectionDelegate;
        if (spotlightSectionDelegate != null) {
            spotlightSectionDelegate.setSpotLightPosition(position);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void showMusterDrillItem(RecyclerViewType recyclerViewType) {
        int musterItemPosition = getMusterItemPosition();
        if (recyclerViewType == null) {
            BlankSpaceDelegate.Dimension dimension = new BlankSpaceDelegate.Dimension(com.go.disney.disneycruise.athome.R.dimen.dimen_zero);
            this.musterDrillSpacer = dimension;
            this.items.set(musterItemPosition, dimension);
            this.items.set(musterItemPosition + 1, this.musterDrillMarker);
        } else {
            BlankSpaceDelegate.Dimension dimension2 = new BlankSpaceDelegate.Dimension(com.disney.cruise.disneycruise.R$dimen.padding15);
            this.musterDrillSpacer = dimension2;
            this.items.set(musterItemPosition, dimension2);
            this.items.set(musterItemPosition + 1, (T) recyclerViewType);
        }
        notifyItemChanged(musterItemPosition);
    }

    private int getMusterItemPosition() {
        return this.items.indexOf(this.musterDrillSpacer);
    }
}
