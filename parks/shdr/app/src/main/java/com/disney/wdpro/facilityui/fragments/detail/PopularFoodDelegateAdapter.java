package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailHorizontalListItemBinding;
import com.disney.wdpro.facilityui.fragments.detail.constant.FacilityDisplayInType;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.views.FinderDetailSubTitleView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002$%B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u001c\u0010\u0011\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J(\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010!\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/PopularFoodDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/PopularFoodDelegateAdapter$HotMerchandiseViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "viewModel", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "navigatorToFinderDetailActivity", "context", "Landroid/content/Context;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "displayInType", "Lcom/disney/wdpro/facilityui/fragments/detail/constant/FacilityDisplayInType;", "dummyType", "", "buildFinderDetailIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getDescriptionListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "analyticsInitCurrentModuleViewEvent", "analyticsOnItemClickEvent", "productName", "clickedFacilityId", "HotMerchandiseViewHolder", "PopularFoodSubListAdapter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PopularFoodDelegateAdapter implements StickyHeaderDelegateAdapter<HotMerchandiseViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final FacilityUIManager facilityUIManager;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/PopularFoodDelegateAdapter$HotMerchandiseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/PopularFoodDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailHorizontalListItemBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class HotMerchandiseViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailHorizontalListItemBinding binding;
        final /* synthetic */ PopularFoodDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotMerchandiseViewHolder(PopularFoodDelegateAdapter popularFoodDelegateAdapter, FinderDetailHorizontalListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = popularFoodDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailHorizontalListItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/PopularFoodDelegateAdapter$PopularFoodSubListAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/PopularFoodDelegateAdapter;Landroid/content/Context;ILjava/util/List;)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class PopularFoodSubListAdapter extends FacilityBaseAdapter<FinderItem> {
        final /* synthetic */ PopularFoodDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PopularFoodSubListAdapter(PopularFoodDelegateAdapter popularFoodDelegateAdapter, Context context, int i, List<FinderItem> data) {
            super(context, i, data);
            Intrinsics.checkNotNullParameter(data, "data");
            this.this$0 = popularFoodDelegateAdapter;
            Intrinsics.checkNotNull(context);
        }

        @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
        public void convert(FacilityBaseHolder holderFacility, int position) {
            Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
            FinderItem finderItem = getData().get(position);
            ((TextView) holderFacility.itemView.findViewById(R.id.titleTextView)).setText(finderItem.getName());
            holderFacility.itemView.findViewById(R.id.leftDividerLineView).setVisibility(position == 0 ? 0 : 8);
            if (TextUtils.isEmpty(finderItem.getLargeImageUrl())) {
                return;
            }
            RoundedCornerImageView roundedCornerImageView = (RoundedCornerImageView) holderFacility.itemView.findViewById(R.id.imageView);
            roundedCornerImageView.setCornerRadius(8);
            Glide.with(holderFacility.itemView.getContext()).load(finderItem.getLargeImageUrl()).into(roundedCornerImageView);
        }
    }

    @Inject
    public PopularFoodDelegateAdapter(FacilityUIManager facilityUIManager, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.facilityUIManager = facilityUIManager;
        this.analyticsHelper = analyticsHelper;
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
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME_VALUE_MORE);
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_MODULE_MORE_VIEW, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())));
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
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_CLICK_EVENT, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_CLICKED_FACILITY_ID, FacilityAnalyticsHelperUtilsKt.splitFacilityId(clickedFacilityId)), Maps.immutableEntry("product_name", productName));
    }

    private final IntentNavigationEntry buildFinderDetailIntentNavigationEntry(Context context, FinderItem finderItem, FacilityDisplayInType displayInType, String dummyType) {
        if (FacilityDisplayInType.HOT_PAGE != displayInType) {
            dummyType = null;
        }
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(context, finderItem, dummyType, FinderAnalyticsConstants.NAVIGATION_NEARBY_TO_FINDER_DETAIL, FinderAnalyticsConstants.NAVIGATION_PROMO_TO_FINDER_DETAIL, false)).withAnimations(new SlidingFromRightAnimation())).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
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

    private final void navigatorToFinderDetailActivity(Context context, FinderItem finderItem, FacilityDisplayInType displayInType, String dummyType) {
        FacilityDescriptionDelegateAdapter.DescriptionWebClickListener descriptionListener = getDescriptionListener(context);
        if (descriptionListener != null) {
            descriptionListener.onDescriptionClicked(buildFinderDetailIntentNavigationEntry(context, finderItem, displayInType, dummyType));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$2$lambda$0(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2$lambda$1(PopularFoodDelegateAdapter popularFoodDelegateAdapter, FinderDetailHorizontalListItemBinding finderDetailHorizontalListItemBinding, List list, FinderDetailViewModel finderDetailViewModel, int i) {
        Context context = finderDetailHorizontalListItemBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FinderItem finderItem = (FinderItem) list.get(i);
        FacilityDisplayInType facilityDisplayInType = finderDetailViewModel.getFacilityDisplayInType();
        Intrinsics.checkNotNullExpressionValue(facilityDisplayInType, "getFacilityDisplayInType(...)");
        String categoryKey = finderDetailViewModel.getCategoryKey();
        Intrinsics.checkNotNullExpressionValue(categoryKey, "getCategoryKey(...)");
        popularFoodDelegateAdapter.navigatorToFinderDetailActivity(context, finderItem, facilityDisplayInType, categoryKey);
        FinderItem finderItem2 = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem2, "getFinderItem(...)");
        String name = ((FinderItem) list.get(i)).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String id = ((FinderItem) list.get(i)).getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        popularFoodDelegateAdapter.analyticsOnItemClickEvent(finderItem2, name, id);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(HotMerchandiseViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(HotMerchandiseViewHolder holder, final FinderDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        FinderItem finderItem = viewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        analyticsInitCurrentModuleViewEvent(finderItem);
        final List<FinderItem> listBuildHotFoodFacilityList = viewModel.buildHotFoodFacilityList(this.facilityUIManager, viewModel.getCategoryKey());
        Intrinsics.checkNotNullExpressionValue(listBuildHotFoodFacilityList, "buildHotFoodFacilityList(...)");
        final FinderDetailHorizontalListItemBinding binding = holder.getBinding();
        FinderDetailSubTitleView finderDetailSubTitleView = binding.titleBar;
        String string = binding.getRoot().getContext().getString(R.string.finder_detail_hot_food_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        finderDetailSubTitleView.setTitleText(string);
        binding.recyclerView.setNestedScrollingEnabled(false);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(binding.getRoot().getContext(), 0, false));
        PopularFoodSubListAdapter popularFoodSubListAdapter = new PopularFoodSubListAdapter(this, binding.getRoot().getContext(), R.layout.hot_merchandise_item_layout, listBuildHotFoodFacilityList);
        popularFoodSubListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.PopularFoodDelegateAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PopularFoodDelegateAdapter.onBindViewHolder$lambda$2$lambda$0(((Integer) obj).intValue()));
            }
        });
        popularFoodSubListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.PopularFoodDelegateAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PopularFoodDelegateAdapter.onBindViewHolder$lambda$2$lambda$1(this.f$0, binding, listBuildHotFoodFacilityList, viewModel, ((Integer) obj).intValue());
            }
        });
        binding.recyclerView.setAdapter(popularFoodSubListAdapter);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public HotMerchandiseViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailHorizontalListItemBinding finderDetailHorizontalListItemBindingInflate = FinderDetailHorizontalListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailHorizontalListItemBindingInflate, "inflate(...)");
        return new HotMerchandiseViewHolder(this, finderDetailHorizontalListItemBindingInflate);
    }
}
