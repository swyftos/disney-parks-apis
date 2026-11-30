package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener;
import com.disney.wdpro.facilityui.fragments.detail.adapter.FacilityPromotionListAdapter;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.model.FacilityAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.PremierAccessInfo;
import com.disney.wdpro.facilityui.model.Premium;
import com.disney.wdpro.facilityui.model.ProcessedData;
import com.disney.wdpro.facilityui.model.Promotion;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.InventoryManagementUtils;
import com.disney.wdpro.facilityui.util.InventoryUtils;
import com.disney.wdpro.park.tangram.support.RouterUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.PremierAccessSetting;
import com.disney.wdpro.support.dataservice.ACPEnvironment;
import com.google.common.base.Predicate;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.function.ToIntFunction;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class PromotionDelegateAdapter implements DelegateAdapter<PromotionViewHolder, FinderDetailViewModel> {
    private ACPEnvironment acpEnvironment;
    protected final AnalyticsHelper analyticsHelper;
    private Context context;
    protected final PromotionNavigationEntry entry;
    private FacilityEnvironment environment;
    private FacilityDAO facilityDAO;
    protected final FacilityNavigationEntriesProvider facilityNavigationEntriesProvider;
    private FacilityTypeContainer facilityTypeContainer;
    private FinderDetailNavigatorListener listener;
    private PromotionLoadListener loadListener;
    private List<ProcessedData> processedDataList = new ArrayList();
    private PremierAccessSetting setting;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$model$ProcessedData$ProcessedDataType;

        static {
            int[] iArr = new int[ProcessedData.ProcessedDataType.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$model$ProcessedData$ProcessedDataType = iArr;
            try {
                iArr[ProcessedData.ProcessedDataType.ThemeParkContent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$model$ProcessedData$ProcessedDataType[ProcessedData.ProcessedDataType.DPAContent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface PromotionLoadListener {
        void loaded(List<ProcessedData> list);
    }

    public interface PromotionNavigationEntry {
        NavigationEntry getNavigationEntry(List<Premium> list, String str);
    }

    public class PromotionViewHolder extends RecyclerView.ViewHolder {
        private final TextView allText;
        private final TextView dpaHintText;
        private final ImageView dpaIcon;
        private final TextView dpaTitleText;
        private final RecyclerView recyclerView;

        public PromotionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.finder_detail_promotion_service_item, viewGroup, false));
            this.dpaIcon = (ImageView) this.itemView.findViewById(R.id.dpaIcon);
            this.dpaTitleText = (TextView) this.itemView.findViewById(R.id.dpaTitleText);
            this.dpaHintText = (TextView) this.itemView.findViewById(R.id.dpaHintText);
            this.allText = (TextView) this.itemView.findViewById(R.id.allText);
            this.recyclerView = (RecyclerView) this.itemView.findViewById(R.id.recyclerView);
            PromotionDelegateAdapter.this.listener = (FinderDetailNavigatorListener) this.itemView.getContext();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-41Tagjh-sqkWzt4mkd7tkX--Tk, reason: not valid java name */
    public static /* synthetic */ int m2083$r8$lambda$41TagjhsqkWzt4mkd7tkXTk(PromotionDelegateAdapter promotionDelegateAdapter, Premium premium, Premium premium2) {
        promotionDelegateAdapter.getClass();
        InventoryManagementUtils.Companion companion = InventoryManagementUtils.INSTANCE;
        return ComparisonChain.start().compareTrueFirst(promotionDelegateAdapter.isAvailable(premium), promotionDelegateAdapter.isAvailable(premium2)).compare(Float.valueOf(companion.getComparePrice(premium)), Float.valueOf(companion.getComparePrice(premium2)), Ordering.natural().nullsFirst()).result();
    }

    public static /* synthetic */ void $r8$lambda$0jSxQPJzkpgGDav5xI43QVRX1CQ(PromotionDelegateAdapter promotionDelegateAdapter, PremierAccessInfo premierAccessInfo, View view) {
        promotionDelegateAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (premierAccessInfo != null && !TextUtils.isEmpty(premierAccessInfo.getFulllink())) {
            promotionDelegateAdapter.navigator(promotionDelegateAdapter.getDPAPreArrivalH5Url("", ""));
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ Unit $r8$lambda$uWXbMmD0fmJhNOydJwBbzUHtgfc(PromotionDelegateAdapter promotionDelegateAdapter, List list, FinderDetailViewModel finderDetailViewModel, Integer num) {
        promotionDelegateAdapter.getClass();
        Premium premium = (Premium) ((List) ((ProcessedData) list.get(num.intValue())).getData()).get(0);
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$facilityui$model$ProcessedData$ProcessedDataType[((ProcessedData) list.get(num.intValue())).getDataType().ordinal()];
        if (i == 1) {
            promotionDelegateAdapter.listener.navigator(promotionDelegateAdapter.facilityNavigationEntriesProvider.getDeepLinkNavigationEntry(promotionDelegateAdapter.buildThemeParkDeeplinkUrl(premium.getProductTypeId(), premium.getCategoryId())));
            return null;
        }
        if (i != 2) {
            return null;
        }
        promotionDelegateAdapter.navigator(promotionDelegateAdapter.getDPAPreArrivalH5Url(!TextUtils.isEmpty(premium.getProductTypeId()) ? premium.getProductTypeId() : "", TextUtils.isEmpty(premium.getPlu()) ? "" : premium.getPlu()));
        promotionDelegateAdapter.analyticsDPAEvent(finderDetailViewModel.getFinderItem(), premium);
        return null;
    }

    public static /* synthetic */ boolean $r8$lambda$xvkUWgrwW5WQ4pvfYij5ZBjOxVM(Premium premium, Premium premium2) {
        return !TextUtils.isEmpty(premium2.getGroupTag()) && premium2.getGroupTag().equalsIgnoreCase(premium.getGroupTag());
    }

    @Inject
    public PromotionDelegateAdapter(Context context, FacilityDAO facilityDAO, FacilityTypeContainer facilityTypeContainer, PromotionNavigationEntry promotionNavigationEntry, FacilityEnvironment facilityEnvironment, ACPUtils aCPUtils, AnalyticsHelper analyticsHelper, ACPEnvironment aCPEnvironment, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        this.context = context;
        this.facilityDAO = facilityDAO;
        this.facilityTypeContainer = facilityTypeContainer;
        this.entry = promotionNavigationEntry;
        this.environment = facilityEnvironment;
        this.analyticsHelper = analyticsHelper;
        this.setting = aCPUtils.getPremierAccessSetting();
        this.acpEnvironment = aCPEnvironment;
        this.facilityNavigationEntriesProvider = facilityNavigationEntriesProvider;
    }

    private void addEffectDPAContent(ProcessedData.ProcessedDataType processedDataType, List<Premium> list) {
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return;
        }
        ProcessedData processedData = new ProcessedData(processedDataType, list);
        List<ProcessedData> list2 = this.processedDataList;
        if (list2 == null || list2.contains(processedData)) {
            return;
        }
        this.processedDataList.add(processedData);
    }

    private void analyticsDPAEvent(FinderItem finderItem, Premium premium) {
        if (finderItem == null) {
            return;
        }
        String text = (premium == null || premium.getDescription() == null || premium.getDescription().getTitle() == null || TextUtils.isEmpty(premium.getDescription().getTitle().getText())) ? "" : premium.getDescription().getTitle().getText();
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_GET_DPA_CLICK_EVENT, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(finderItem.getFacilityType().name(), FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId()))), Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId())), Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(finderItem.getFacilityType().name())), Maps.immutableEntry("product_code", premium.getPlu()), Maps.immutableEntry("product_category", premium.getProductTypeId()), Maps.immutableEntry("product_name", text));
    }

    private List<ProcessedData> buildProcessedData(Promotion promotion) {
        this.processedDataList.clear();
        if (promotion != null && promotion.getDisneyPremierAccess() != null) {
            int iIntValue = promotion.getDisneyPremierAccess().getDisplayNumber().intValue();
            List<Premium> fastPassList = promotion.getDisneyPremierAccess().getFastPassList();
            if (fastPassList != null && fastPassList.size() > 0) {
                HashMap mapNewHashMap = Maps.newHashMap();
                for (Premium premium : fastPassList) {
                    if (premium.getMinPrice() != null && Float.valueOf(premium.getMinPrice()).floatValue() > 0.0f) {
                        if (TextUtils.isEmpty(premium.getGroupTag())) {
                            addEffectDPAContent(ProcessedData.ProcessedDataType.DPAContent, Lists.newArrayList(premium));
                        } else if (mapNewHashMap.get(premium.getGroupTag()) == null) {
                            mapNewHashMap.put(premium.getGroupTag(), premium);
                            addEffectDPAContent(ProcessedData.ProcessedDataType.DPAContent, sortPromotionFastPass(fastPassList, premium));
                        }
                    }
                }
            }
            List<Premium> themeParkList = promotion.getDisneyPremierAccess().getThemeParkList();
            if (themeParkList != null && themeParkList.size() > 0) {
                for (Premium premium2 : themeParkList) {
                    if (premium2.getPrice() != null && Float.valueOf(premium2.getPrice()).floatValue() > 0.0f) {
                        addEffectDPAContent(ProcessedData.ProcessedDataType.ThemeParkContent, Lists.newArrayList(premium2));
                    }
                }
            }
            this.processedDataList.sort(Comparator.comparingInt(new ToIntFunction() { // from class: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$$ExternalSyntheticLambda0
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((ProcessedData) obj).getDataType().ordinal();
                }
            }));
            if (this.processedDataList.size() > 0 && iIntValue <= this.processedDataList.size()) {
                this.processedDataList = this.processedDataList.subList(0, iIntValue);
            }
        }
        return this.processedDataList;
    }

    private String buildThemeParkDeeplinkUrl(String str, String str2) {
        return RouterUtil.HYBRID_TYPE + this.environment.getThemeParkContentUrl() + str + "/" + str2 + "/booth";
    }

    private String getDPAPreArrivalH5Url(String str, String str2) {
        String str3 = this.environment.getCentralDomain() + "/commerce/dpa?from=finder_detail";
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + "&productid=" + str + "&plu=" + str2;
    }

    private void initRecyclerView(PromotionViewHolder promotionViewHolder, final FinderDetailViewModel finderDetailViewModel) {
        promotionViewHolder.recyclerView.setNestedScrollingEnabled(false);
        if (finderDetailViewModel == null || finderDetailViewModel.getFinderDetailModel() == null || finderDetailViewModel.getFinderDetailModel().getPromotion() == null) {
            return;
        }
        final List<ProcessedData> listBuildProcessedData = buildProcessedData(finderDetailViewModel.getFinderDetailModel().getPromotion());
        FacilityPromotionListAdapter facilityPromotionListAdapter = new FacilityPromotionListAdapter(this.context, R.layout.finder_detail_promotion_service_list_item, listBuildProcessedData);
        promotionViewHolder.recyclerView.setAdapter(facilityPromotionListAdapter);
        facilityPromotionListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.TRUE;
            }
        });
        facilityPromotionListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PromotionDelegateAdapter.$r8$lambda$uWXbMmD0fmJhNOydJwBbzUHtgfc(this.f$0, listBuildProcessedData, finderDetailViewModel, (Integer) obj);
            }
        });
        PromotionLoadListener promotionLoadListener = this.loadListener;
        if (promotionLoadListener != null) {
            promotionLoadListener.loaded(listBuildProcessedData);
        }
    }

    private boolean isAvailable(Premium premium) {
        return premium.getAvailableCount() > InventoryUtils.INSTANCE.getInventoryBuff(this.setting, premium);
    }

    private void navigator(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("wdpr-shdr://tabbar")) {
            this.listener.navigator(this.facilityNavigationEntriesProvider.getDeepLinkNavigationEntry(FinderUtils.INSTANCE.decodeDeepLink(str)));
        } else if (str.equals("wdpr-shdr://dpa")) {
            this.listener.navigator(this.facilityNavigationEntriesProvider.getPremiumNavigationEntry());
        } else {
            this.listener.navigator(this.facilityNavigationEntriesProvider.getHybridWebViewNavigationEntry(str));
        }
        this.analyticsHelper.trackAction(FacilityAnalyticsConstants.ANALYTICS_SEE_ALL_DPA, Maps.immutableEntry("link.category", FacilityAnalyticsConstants.ANALYTICS_FINDER_DETAIL), Maps.immutableEntry("view.type", FacilityAnalyticsConstants.ANALYTICS_DETAIL));
    }

    private List<Premium> sortPromotionFastPass(List<Premium> list, final Premium premium) {
        return FluentIterable.from(list).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return PromotionDelegateAdapter.$r8$lambda$xvkUWgrwW5WQ4pvfYij5ZBjOxVM(premium, (Premium) obj);
            }
        }).toSortedList(new Comparator() { // from class: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PromotionDelegateAdapter.m2083$r8$lambda$41TagjhsqkWzt4mkd7tkXTk(this.f$0, (Premium) obj, (Premium) obj2);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(PromotionViewHolder promotionViewHolder, FinderDetailViewModel finderDetailViewModel) {
        final PremierAccessInfo premierAccessInfo = finderDetailViewModel.getPremierAccessInfo();
        if (premierAccessInfo != null) {
            if (!TextUtils.isEmpty(premierAccessInfo.getTitle())) {
                promotionViewHolder.dpaTitleText.setText(premierAccessInfo.getTitle());
            }
            if (!TextUtils.isEmpty(premierAccessInfo.getIcon())) {
                Glide.with(this.context).load(premierAccessInfo.getIcon()).into(promotionViewHolder.dpaIcon);
            }
            if (!TextUtils.isEmpty(premierAccessInfo.getSubTitle())) {
                promotionViewHolder.dpaHintText.setText(premierAccessInfo.getSubTitle());
            }
        }
        promotionViewHolder.allText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PromotionDelegateAdapter.$r8$lambda$0jSxQPJzkpgGDav5xI43QVRX1CQ(this.f$0, premierAccessInfo, view);
            }
        });
        initRecyclerView(promotionViewHolder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public PromotionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PromotionViewHolder(viewGroup);
    }

    public void setLoadListener(PromotionLoadListener promotionLoadListener) {
        this.loadListener = promotionLoadListener;
    }
}
