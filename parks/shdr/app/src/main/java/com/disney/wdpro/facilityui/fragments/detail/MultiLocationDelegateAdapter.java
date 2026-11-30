package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.activities.DetailMapType;
import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailMultiLocationItemLayoutBinding;
import com.disney.wdpro.facilityui.databinding.FinderDetailMultiLocationListLayoutBinding;
import com.disney.wdpro.facilityui.fragments.FinderDetailTncPopupListener;
import com.disney.wdpro.facilityui.fragments.detail.cta.FindOnMapProviderImpl;
import com.disney.wdpro.facilityui.model.FacilityMultiLocationModel;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u000234B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J&\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J \u0010\u001d\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J.\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010!\u001a\u00020\"H\u0002J.\u0010+\u001a\u00020,2\u0006\u0010!\u001a\u00020\"2\u0006\u0010-\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J&\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010!\u001a\u00020\"2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001bH\u0002J\"\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020$2\b\u00102\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/MultiLocationDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/MultiLocationDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "findOnMapProviderImpl", "Lcom/disney/wdpro/facilityui/fragments/detail/cta/FindOnMapProviderImpl;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/cta/FindOnMapProviderImpl;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "finderDetailTncPopupListener", "Lcom/disney/wdpro/facilityui/fragments/FinderDetailTncPopupListener;", "setTncpopupListener", "", "listener", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "viewHolder", "finderDetailViewModel", "onBindStickyHeaderViewHolder", "holder", "listViewBinding", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "multiLocationModels", "", "Lcom/disney/wdpro/facilityui/model/FacilityMultiLocationModel;", "locationLabelViewBinding", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailMultiLocationListLayoutBinding;", "navigatorToFinderDetailMapActivity", "context", "Landroid/content/Context;", "facilityId", "", "poiFacilityId", "relatedFacilities", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "getDescriptionListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "buildFinderDetailMapIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "ancestorFacilityId", "transformLocationModel", "analyticsCtaClickEvent", "finderItem", "catName", "locationName", "ViewHolder", "FacilityMultiLocationSubListAdapter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultiLocationDelegateAdapter implements StickyHeaderDelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final FindOnMapProviderImpl findOnMapProviderImpl;
    private FinderDetailTncPopupListener finderDetailTncPopupListener;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/MultiLocationDelegateAdapter$FacilityMultiLocationSubListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/FacilityMultiLocationModel;", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailMultiLocationItemLayoutBinding;", "context", "Landroid/content/Context;", "dataList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "brTagRegex", "Lkotlin/text/Regex;", "whitespaceRegex", "bindData", "", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class FacilityMultiLocationSubListAdapter extends ViewBindingBaseAdapter<FacilityMultiLocationModel, FinderDetailMultiLocationItemLayoutBinding> {
        private final Regex brTagRegex;
        private final Context context;
        private final List<FacilityMultiLocationModel> dataList;
        private final Regex whitespaceRegex;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.detail.MultiLocationDelegateAdapter$FacilityMultiLocationSubListAdapter$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(3, FinderDetailMultiLocationItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/facilityui/databinding/FinderDetailMultiLocationItemLayoutBinding;", 0);
            }

            public final FinderDetailMultiLocationItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return FinderDetailMultiLocationItemLayoutBinding.inflate(p0, viewGroup, z);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityMultiLocationSubListAdapter(Context context, List<FacilityMultiLocationModel> dataList) {
            super(context, AnonymousClass1.INSTANCE, dataList);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            this.context = context;
            this.dataList = dataList;
            this.brTagRegex = new Regex("(?i)<br\\s*/?>");
            this.whitespaceRegex = new Regex("\\s+");
        }

        @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
        public void bindData(FinderDetailMultiLocationItemLayoutBinding binding, FacilityMultiLocationModel item, int position) {
            String strReplace;
            String strReplace2;
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(item, "item");
            double distanceFromUser = FinderDistanceUtil.getDistanceFromUser(item.getLatLng());
            binding.distanceTv.setVisibility(FinderDistanceUtil.shouldShowDistance(this.context, distanceFromUser) ? 0 : 8);
            binding.locationIcon.setVisibility(FinderDistanceUtil.shouldShowDistance(this.context, distanceFromUser) ? 0 : 8);
            String locationName = item.getLocationName();
            binding.locationNameTv.setText((locationName == null || (strReplace = this.brTagRegex.replace(locationName, " ")) == null || (strReplace2 = this.whitespaceRegex.replace(strReplace, " ")) == null) ? null : StringsKt.trim(strReplace2).toString());
            binding.distanceTv.setText(FinderDistanceUtil.getFormatDistance(this.context, distanceFromUser));
            binding.dividerView.setVisibility((this.dataList.isEmpty() || position != this.dataList.size() + (-1)) ? 0 : 8);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/MultiLocationDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailMultiLocationListLayoutBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/databinding/FinderDetailMultiLocationListLayoutBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailMultiLocationListLayoutBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailMultiLocationListLayoutBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FinderDetailMultiLocationListLayoutBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final FinderDetailMultiLocationListLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public MultiLocationDelegateAdapter(FindOnMapProviderImpl findOnMapProviderImpl, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(findOnMapProviderImpl, "findOnMapProviderImpl");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.findOnMapProviderImpl = findOnMapProviderImpl;
        this.analyticsHelper = analyticsHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void analyticsCtaClickEvent(FinderItem finderItem, String catName, String locationName) {
        HashMap map = new HashMap();
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        map.put("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType()));
        if (locationName != null && locationName.length() != 0) {
            map.put(FinderAnalyticsConstants.FINDER_DETAIL_VIEW_NEARBY_FACILITY_ID, locationName);
        }
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        map.put("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        map.put("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2));
        map.put("cta_name", catName);
        this.analyticsHelper.trackEvent("cta_click", map);
    }

    private final IntentNavigationEntry buildFinderDetailMapIntentNavigationEntry(Context context, String ancestorFacilityId, String poiFacilityId, List<? extends FinderItem> relatedFacilities) {
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailMapActivity.INSTANCE.createIntent(context, ancestorFacilityId, poiFacilityId, relatedFacilities, DetailMapType.POI)).withAnimations(new SlidingFromRightAnimation())).build()).withAnimations(new SlidingFromRightAnimation())).build();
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

    private final void listViewBinding(final RecyclerView recyclerView, final FinderDetailViewModel finderDetailViewModel, List<FacilityMultiLocationModel> multiLocationModels) {
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FacilityMultiLocationSubListAdapter facilityMultiLocationSubListAdapter = new FacilityMultiLocationSubListAdapter(context, multiLocationModels);
        recyclerView.setAdapter(facilityMultiLocationSubListAdapter);
        facilityMultiLocationSubListAdapter.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<FacilityMultiLocationModel>() { // from class: com.disney.wdpro.facilityui.fragments.detail.MultiLocationDelegateAdapter.listViewBinding.1
            @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
            public void onItemClick(FacilityMultiLocationModel item, int position) {
                Intrinsics.checkNotNullParameter(item, "item");
                String poiFacilityId = item.getPoiFacilityId();
                if (poiFacilityId == null || poiFacilityId.length() == 0) {
                    return;
                }
                String id = finderDetailViewModel.getFinderItem().getId();
                List<FinderItem> relatedFacilities = finderDetailViewModel.getRelatedFacilities();
                MultiLocationDelegateAdapter multiLocationDelegateAdapter = this;
                Context context2 = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Intrinsics.checkNotNull(id);
                String poiFacilityId2 = item.getPoiFacilityId();
                Intrinsics.checkNotNull(relatedFacilities);
                multiLocationDelegateAdapter.navigatorToFinderDetailMapActivity(context2, id, poiFacilityId2, relatedFacilities);
                MultiLocationDelegateAdapter multiLocationDelegateAdapter2 = this;
                FinderItem finderItem = finderDetailViewModel.getFinderItem();
                Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
                multiLocationDelegateAdapter2.analyticsCtaClickEvent(finderItem, "location", item.getLocationName());
            }
        });
    }

    private final void locationLabelViewBinding(final ViewHolder holder, FinderDetailMultiLocationListLayoutBinding binding, final FinderDetailViewModel finderDetailViewModel) {
        if (finderDetailViewModel.getMultiLocationEntity() == null) {
            return;
        }
        binding.titleTv.setText(finderDetailViewModel.getMultiLocationEntity().getTitle());
        binding.locationLabelLayout.setVisibility(FinderDistanceUtil.isLocationPermissionGranted(holder.itemView.getContext()) ? 8 : 0);
        ConstraintLayout locationLabelLayout = binding.locationLabelLayout;
        Intrinsics.checkNotNullExpressionValue(locationLabelLayout, "locationLabelLayout");
        if (locationLabelLayout.getVisibility() == 0) {
            binding.labelNameTv.setText(finderDetailViewModel.getMultiLocationEntity().getReminder());
            binding.openLocationTv.setText(finderDetailViewModel.getMultiLocationEntity().getReminderButton());
        }
        binding.openLocationTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.MultiLocationDelegateAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiLocationDelegateAdapter.locationLabelViewBinding$lambda$2$lambda$1(this.f$0, finderDetailViewModel, holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void locationLabelViewBinding$lambda$2$lambda$1(MultiLocationDelegateAdapter multiLocationDelegateAdapter, FinderDetailViewModel finderDetailViewModel, ViewHolder viewHolder, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        List<CallToAction> cTAs = multiLocationDelegateAdapter.findOnMapProviderImpl.getCTAs(finderDetailViewModel, Boolean.TRUE);
        if (viewHolder.itemView.getContext() instanceof CTASection.CTAListener) {
            Intrinsics.checkNotNull(cTAs);
            if (!cTAs.isEmpty()) {
                FinderItem finderItem = finderDetailViewModel.getFinderItem();
                Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
                multiLocationDelegateAdapter.analyticsCtaClickEvent(finderItem, FinderAnalyticsConstants.FINDER_DETAIL_CTA_NAME_OPEN_LOCATION, null);
                if (SharedPreferenceUtility.getBoolean(viewHolder.itemView.getContext(), Utils.PRIVACY_POLICY, false)) {
                    Object context = viewHolder.itemView.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.support.views.CTASection.CTAListener");
                    ((CTASection.CTAListener) context).onCallToActionClicked(cTAs.get(0));
                } else {
                    FinderDetailTncPopupListener finderDetailTncPopupListener = multiLocationDelegateAdapter.finderDetailTncPopupListener;
                    if (finderDetailTncPopupListener != null) {
                        finderDetailTncPopupListener.showMapTncPopup(cTAs.get(0));
                    }
                }
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigatorToFinderDetailMapActivity(Context context, String facilityId, String poiFacilityId, List<? extends FinderItem> relatedFacilities) {
        FacilityDescriptionDelegateAdapter.DescriptionWebClickListener descriptionListener = getDescriptionListener(context);
        if (descriptionListener != null) {
            descriptionListener.onDescriptionClicked(buildFinderDetailMapIntentNavigationEntry(context, facilityId, poiFacilityId, relatedFacilities));
        }
    }

    private final List<FacilityMultiLocationModel> transformLocationModel(Context context, List<FinderItem> relatedFacilities) {
        List<FinderItem> listRelatedFacilitiesSort = FinderItemUtils.INSTANCE.relatedFacilitiesSort(context, relatedFacilities);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRelatedFacilitiesSort, 10));
        for (FinderItem finderItem : listRelatedFacilitiesSort) {
            arrayList.add(new FacilityMultiLocationModel(finderItem.getId(), finderItem.getName(), new LatLng(finderItem.getLatitude(), finderItem.getLongitude())));
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(ViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        onBindViewHolder(holder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder viewHolder, FinderDetailViewModel finderDetailViewModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        FinderDetailMultiLocationListLayoutBinding binding = viewHolder.getBinding();
        List<FinderItem> relatedFacilities = finderDetailViewModel.getRelatedFacilities();
        Context context = binding.recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<FacilityMultiLocationModel> listTransformLocationModel = transformLocationModel(context, relatedFacilities);
        locationLabelViewBinding(viewHolder, binding, finderDetailViewModel);
        RecyclerView recyclerView = binding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        listViewBinding(recyclerView, finderDetailViewModel, listTransformLocationModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailMultiLocationListLayoutBinding finderDetailMultiLocationListLayoutBindingInflate = FinderDetailMultiLocationListLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailMultiLocationListLayoutBindingInflate, "inflate(...)");
        return new ViewHolder(finderDetailMultiLocationListLayoutBindingInflate);
    }

    public final void setTncpopupListener(FinderDetailTncPopupListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.finderDetailTncPopupListener = listener;
    }
}
