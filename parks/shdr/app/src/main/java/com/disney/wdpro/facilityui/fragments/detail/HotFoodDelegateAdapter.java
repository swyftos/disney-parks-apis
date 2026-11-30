package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailHorizontalListItemBinding;
import com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.DishImage;
import com.disney.wdpro.facilityui.model.DishInfo;
import com.disney.wdpro.facilityui.model.DishMenu;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.CenterLayoutManager;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.views.FinderDetailSubTitleView;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.activities.DisneyLoadPdfActivity;
import com.disney.wdpro.support.models.LoadPdfModel;
import com.disney.wdpro.support.models.LoadPdfType;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u000289B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u001c\u0010\u001d\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0015H\u0016J$\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\"\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010.\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0002J\u0012\u00101\u001a\u0004\u0018\u0001022\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%H\u0002J\"\u00104\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%2\b\u00105\u001a\u0004\u0018\u0001002\u0006\u00106\u001a\u000200H\u0002J\u0010\u00107\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/HotFoodDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/BaseHotListDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/HotFoodDelegateAdapter$HotMerchandiseViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "navigationEntriesProvider", "Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "listener", "Lcom/disney/wdpro/facilityui/fragments/FinderDetailNavigatorListener;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dataSize", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "viewModel", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "setHotListSmoothScrollToPosition", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "buildBannerDataBeanList", "", "Lcom/disney/wdpro/media_player_lib/banner/bean/BannerDataBean;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "dishMenus", "", "Lcom/disney/wdpro/facilityui/model/DishMenu;", "handelViewMenuClickEvent", "context", "Landroid/content/Context;", "subTitleView", "Lcom/disney/wdpro/facilityui/views/FinderDetailSubTitleView;", "navigatorToLoadPdfActivity", "pdfUrl", "", "getDescriptionListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "analyticsInitCurrentModuleViewEvent", "analyticsOnItemClickEvent", "productName", "clickedFacilityId", "analyticsMenuClickEvent", "HotMerchandiseViewHolder", "FacilityHotFoodSubListAdapter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HotFoodDelegateAdapter implements BaseHotListDelegateAdapter<HotMerchandiseViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private int dataSize;
    private final FacilityUIManager facilityUIManager;
    private FinderDetailNavigatorListener listener;
    private final FacilityNavigationEntriesProvider navigationEntriesProvider;
    private RecyclerView recyclerView;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/HotFoodDelegateAdapter$FacilityHotFoodSubListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/DishMenu;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/HotFoodDelegateAdapter;Landroid/content/Context;ILjava/util/List;)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityHotFoodSubListAdapter extends FacilityBaseAdapter<DishMenu> {
        final /* synthetic */ HotFoodDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityHotFoodSubListAdapter(HotFoodDelegateAdapter hotFoodDelegateAdapter, Context context, int i, List<DishMenu> data) {
            super(context, i, data);
            Intrinsics.checkNotNullParameter(data, "data");
            this.this$0 = hotFoodDelegateAdapter;
            Intrinsics.checkNotNull(context);
        }

        @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
        public void convert(FacilityBaseHolder holderFacility, int position) {
            Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
            DishMenu dishMenu = getData().get(position);
            View view = holderFacility.itemView;
            view.findViewById(R.id.leftDividerLineView).setVisibility(position == 0 ? 0 : 8);
            ((TextView) view.findViewById(R.id.titleTextView)).setText(dishMenu.getTitle());
            List<DishImage> image = dishMenu.getImage();
            if (image == null || !(!image.isEmpty())) {
                return;
            }
            RoundedCornerImageView cornerRadius = ((RoundedCornerImageView) view.findViewById(R.id.imageView)).setCornerRadius(8);
            RequestManager requestManagerWith = Glide.with(view.getContext());
            List<DishImage> image2 = dishMenu.getImage();
            Intrinsics.checkNotNull(image2);
            requestManagerWith.load(image2.get(0).getUrl()).into(cornerRadius);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/HotFoodDelegateAdapter$HotMerchandiseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/HotFoodDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class HotMerchandiseViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailHorizontalListItemBinding binding;
        final /* synthetic */ HotFoodDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotMerchandiseViewHolder(HotFoodDelegateAdapter hotFoodDelegateAdapter, FinderDetailHorizontalListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = hotFoodDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailHorizontalListItemBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public HotFoodDelegateAdapter(FacilityNavigationEntriesProvider navigationEntriesProvider, FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(navigationEntriesProvider, "navigationEntriesProvider");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.navigationEntriesProvider = navigationEntriesProvider;
        this.facilityUIManager = facilityUIManager;
        this.analyticsHelper = analyticsHelper;
        this.dataSize = -1;
    }

    private final void analyticsInitCurrentModuleViewEvent(FinderItem finderItem) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME_VALUE_HOT_FOOD);
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_MODULE_HOT_FOOD_VIEW, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())));
    }

    private final void analyticsMenuClickEvent(FinderItem finderItem) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        analyticsHelper.trackEvent("cta_click", entryImmutableEntry, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id))), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry("cta_name", FinderAnalyticsConstants.FINDER_DETAIL_VIEW_MENU_CTA_NAME_VALUE));
    }

    private final void analyticsOnItemClickEvent(FinderItem finderItem, String productName, String clickedFacilityId) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME_VALUE_MORE);
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_MODULE_HOT_FOOD_CLICK, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_CLICKED_FACILITY_ID, FacilityAnalyticsHelperUtilsKt.splitFacilityId(clickedFacilityId)), Maps.immutableEntry("product_name", productName));
    }

    private final List<BannerDataBean> buildBannerDataBeanList(FinderItem finderItem, List<DishMenu> dishMenus) {
        ArrayList arrayList = new ArrayList();
        for (DishMenu dishMenu : dishMenus) {
            String title = dishMenu.getTitle();
            List<DishImage> image = dishMenu.getImage();
            Intrinsics.checkNotNull(image);
            String url = image.get(0).getUrl();
            List<DishImage> image2 = dishMenu.getImage();
            Intrinsics.checkNotNull(image2);
            FinderItem finderItem2 = finderItem;
            BannerDataBean bannerDataBeanBuildBannerDataBean = FinderAdapterUtils.buildBannerDataBean(finderItem2, url, BannerMediaType.IMAGE, title, url, image2.get(0).getUrl());
            Intrinsics.checkNotNull(bannerDataBeanBuildBannerDataBean);
            arrayList.add(bannerDataBeanBuildBannerDataBean);
            finderItem = finderItem2;
        }
        return arrayList;
    }

    private final FacilityDescriptionDelegateAdapter.DescriptionWebClickListener getDescriptionListener(Context context) {
        boolean z = context instanceof FacilityDescriptionDelegateAdapter.DescriptionWebClickListener;
        Object baseContext = context;
        if (!z && (context instanceof ContextWrapper)) {
            baseContext = context;
            baseContext = ((ContextWrapper) context).getBaseContext();
        }
        baseContext = context;
        return (FacilityDescriptionDelegateAdapter.DescriptionWebClickListener) baseContext;
    }

    private final void handelViewMenuClickEvent(final Context context, FinderDetailSubTitleView subTitleView, final FinderItem finderItem) {
        if (TextUtils.isEmpty(finderItem.getFeaturedDishesUrl())) {
            return;
        }
        if (subTitleView != null) {
            String string = subTitleView.getContext().getString(R.string.finder_dining_hot_food_look_menu_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            subTitleView.setRightText(string);
        }
        if (subTitleView != null) {
            subTitleView.setRightImageResource(R.drawable.finder_detail_more_icon);
        }
        if (subTitleView != null) {
            subTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.HotFoodDelegateAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotFoodDelegateAdapter.handelViewMenuClickEvent$lambda$6(this.f$0, context, finderItem, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handelViewMenuClickEvent$lambda$6(HotFoodDelegateAdapter hotFoodDelegateAdapter, Context context, FinderItem finderItem, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        String featuredDishesUrl = finderItem.getFeaturedDishesUrl();
        Intrinsics.checkNotNullExpressionValue(featuredDishesUrl, "getFeaturedDishesUrl(...)");
        hotFoodDelegateAdapter.navigatorToLoadPdfActivity(context, featuredDishesUrl);
        hotFoodDelegateAdapter.analyticsMenuClickEvent(finderItem);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void navigatorToLoadPdfActivity(Context context, String pdfUrl) {
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(DisneyLoadPdfActivity.INSTANCE.createIntent(context, new LoadPdfModel(LoadPdfType.linkUrl, "", pdfUrl, null, null, null, null, null))).withAnimations(new SlidingFromRightAnimation())).build();
        FacilityDescriptionDelegateAdapter.DescriptionWebClickListener descriptionListener = getDescriptionListener(context);
        if (descriptionListener != null) {
            descriptionListener.onDescriptionClicked(intentNavigationEntryBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$1(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$2(HotFoodDelegateAdapter hotFoodDelegateAdapter, FinderDetailViewModel finderDetailViewModel, List list, FacilityHotFoodSubListAdapter facilityHotFoodSubListAdapter, int i) {
        FacilityUIManager facilityUIManager = hotFoodDelegateAdapter.facilityUIManager;
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        facilityUIManager.sendFinderDetailHotListItemClickEvent(hotFoodDelegateAdapter.buildBannerDataBeanList(finderItem, list), BaseHotListDelegateAdapter.HotListTag.HOT_FOOD_TAG, i);
        String router = facilityHotFoodSubListAdapter.getData().get(i).getRouter();
        if (router == null) {
            router = "";
        }
        FinderItem finderItem2 = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem2, "getFinderItem(...)");
        hotFoodDelegateAdapter.analyticsOnItemClickEvent(finderItem2, facilityHotFoodSubListAdapter.getData().get(i).getTitle(), router);
        return Unit.INSTANCE;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final FacilityNavigationEntriesProvider getNavigationEntriesProvider() {
        return this.navigationEntriesProvider;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(HotMerchandiseViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(HotMerchandiseViewHolder holder, final FinderDetailViewModel viewModel) {
        DishInfo dishInfo;
        List<DishMenu> menu;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        FinderItem finderItem = viewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        analyticsInitCurrentModuleViewEvent(finderItem);
        Object context = holder.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener");
        this.listener = (FinderDetailNavigatorListener) context;
        this.recyclerView = holder.getBinding().recyclerView;
        FinderDetailModel finderDetailModel = viewModel.getFinderDetailModel();
        Integer numValueOf = (finderDetailModel == null || (dishInfo = finderDetailModel.getDishInfo()) == null || (menu = dishInfo.getMenu()) == null) ? null : Integer.valueOf(menu.size());
        Intrinsics.checkNotNull(numValueOf);
        this.dataSize = numValueOf.intValue();
        Context context2 = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FinderDetailSubTitleView finderDetailSubTitleView = holder.getBinding().titleBar;
        FinderItem finderItem2 = viewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem2, "getFinderItem(...)");
        handelViewMenuClickEvent(context2, finderDetailSubTitleView, finderItem2);
        DishInfo dishInfo2 = viewModel.getFinderDetailModel().getDishInfo();
        FinderDetailHorizontalListItemBinding binding = holder.getBinding();
        String title = dishInfo2.getTitle();
        if (title != null) {
            binding.titleBar.setTitleText(title);
        }
        List<DishMenu> menu2 = dishInfo2.getMenu();
        if (menu2 != null) {
            binding.recyclerView.setNestedScrollingEnabled(false);
            binding.recyclerView.setLayoutManager(new CenterLayoutManager(binding.getRoot().getContext(), 0, false));
            Intrinsics.checkNotNull(menu2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.DishMenu>");
            final List listAsMutableList = TypeIntrinsics.asMutableList(menu2);
            final FacilityHotFoodSubListAdapter facilityHotFoodSubListAdapter = new FacilityHotFoodSubListAdapter(this, binding.getRoot().getContext(), R.layout.hot_merchandise_item_layout, listAsMutableList);
            facilityHotFoodSubListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.HotFoodDelegateAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(HotFoodDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$1(((Integer) obj).intValue()));
                }
            });
            facilityHotFoodSubListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.HotFoodDelegateAdapter$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotFoodDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$2(this.f$0, viewModel, listAsMutableList, facilityHotFoodSubListAdapter, ((Integer) obj).intValue());
                }
            });
            binding.recyclerView.setAdapter(facilityHotFoodSubListAdapter);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public HotMerchandiseViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailHorizontalListItemBinding finderDetailHorizontalListItemBindingInflate = FinderDetailHorizontalListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailHorizontalListItemBindingInflate, "inflate(...)");
        return new HotMerchandiseViewHolder(this, finderDetailHorizontalListItemBindingInflate);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.BaseHotListDelegateAdapter
    public void setHotListSmoothScrollToPosition(int position) {
        RecyclerView recyclerView;
        if (position == -1 || position >= this.dataSize || (recyclerView = this.recyclerView) == null) {
            return;
        }
        recyclerView.smoothScrollToPosition(position);
    }
}
