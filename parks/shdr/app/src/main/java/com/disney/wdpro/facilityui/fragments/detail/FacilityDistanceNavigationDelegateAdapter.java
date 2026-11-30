package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderitemRowTitleLocationBinding;
import com.disney.wdpro.facilityui.fragments.FinderDetailTncPopupListener;
import com.disney.wdpro.facilityui.fragments.detail.cta.FindOnMapProviderImpl;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001+B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001c\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u001c\u0010\u001f\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u0002R\u00020\u00002\u0006\u0010 \u001a\u00020\u0003H\u0016J\u001c\u0010!\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u001c\u0010\"\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u0018\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u001c\u0010(\u001a\u00020\u001c2\n\u0010\u001d\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u000e\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDistanceNavigationDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDistanceNavigationDelegateAdapter$FacilityDistanceNavigationViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "findOnMapProviderImpl", "Lcom/disney/wdpro/facilityui/fragments/detail/cta/FindOnMapProviderImpl;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "finderShareViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/cta/FindOnMapProviderImpl;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;)V", "getFindOnMapProviderImpl", "()Lcom/disney/wdpro/facilityui/fragments/detail/cta/FindOnMapProviderImpl;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getFinderShareViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/FinderShareViewModel;", "finderDetailTncPopupListener", "Lcom/disney/wdpro/facilityui/fragments/FinderDetailTncPopupListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "finderDetailViewModel", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "setDistanceModule", "isShowDividerView", "analyticsMapNavigationEvent", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "isBestSellers", "", "updateDistance", "setTncpopupListener", "listener", "FacilityDistanceNavigationViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityDistanceNavigationDelegateAdapter implements StickyHeaderDelegateAdapter<FacilityDistanceNavigationViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final FacilityUIManager facilityUIManager;
    private final FindOnMapProviderImpl findOnMapProviderImpl;
    private FinderDetailTncPopupListener finderDetailTncPopupListener;
    private final FinderShareViewModel finderShareViewModel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDistanceNavigationDelegateAdapter$FacilityDistanceNavigationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderitemRowTitleLocationBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDistanceNavigationDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderitemRowTitleLocationBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderitemRowTitleLocationBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityDistanceNavigationViewHolder extends RecyclerView.ViewHolder {
        private final FinderitemRowTitleLocationBinding binding;
        final /* synthetic */ FacilityDistanceNavigationDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityDistanceNavigationViewHolder(FacilityDistanceNavigationDelegateAdapter facilityDistanceNavigationDelegateAdapter, FinderitemRowTitleLocationBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = facilityDistanceNavigationDelegateAdapter;
            this.binding = binding;
        }

        public final FinderitemRowTitleLocationBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public FacilityDistanceNavigationDelegateAdapter(FindOnMapProviderImpl findOnMapProviderImpl, AnalyticsHelper analyticsHelper, FacilityUIManager facilityUIManager, FinderShareViewModel finderShareViewModel) {
        Intrinsics.checkNotNullParameter(findOnMapProviderImpl, "findOnMapProviderImpl");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(finderShareViewModel, "finderShareViewModel");
        this.findOnMapProviderImpl = findOnMapProviderImpl;
        this.analyticsHelper = analyticsHelper;
        this.facilityUIManager = facilityUIManager;
        this.finderShareViewModel = finderShareViewModel;
    }

    private final void analyticsMapNavigationEvent(FinderItem finderItem, boolean isBestSellers) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type2));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent("map_navigation_click", entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_PAGE_TYPE, finderAnalyticsConstants.getFinderDetailPageType(isBestSellers)));
    }

    private final void isShowDividerView(FacilityDistanceNavigationViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        String strName = finderDetailViewModel.getFinderItem().getFacilityType().name();
        if (Intrinsics.areEqual("GUEST_SERVICES", strName) || Intrinsics.areEqual("RESTROOMS", strName) || Intrinsics.areEqual("PHOTO_PASS", strName)) {
            holder.getBinding().dividerView.setVisibility(0);
            holder.getBinding().dividerLine.setVisibility(8);
        } else if (finderDetailViewModel.isShowTimeSection(this.facilityUIManager) || finderDetailViewModel.isGeneralWaitTimeSection() || !(finderDetailViewModel.isShowDSPTimeSlot() || finderDetailViewModel.isShowPromotion())) {
            holder.getBinding().dividerView.setVisibility(8);
            holder.getBinding().dividerLine.setVisibility(0);
        } else {
            holder.getBinding().dividerView.setVisibility(8);
            holder.getBinding().dividerLine.setVisibility(8);
        }
    }

    private final void setDistanceModule(final FacilityDistanceNavigationViewHolder holder, final FinderDetailViewModel finderDetailViewModel) {
        MaterialTextView materialTextView = holder.getBinding().finderDetailLocationText;
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        materialTextView.setVisibility(FinderDistanceUtil.shouldShowDistance(finderItem, holder.itemView.getContext()) ? 0 : 8);
        updateDistance(holder, finderDetailViewModel);
        if (TextUtils.isEmpty(finderDetailViewModel.getLocationString())) {
            holder.getBinding().finderDetailTitleTypeText.setVisibility(8);
        } else {
            holder.getBinding().finderDetailTitleTypeText.setVisibility(0);
            holder.getBinding().finderDetailTitleTypeText.setText(finderDetailViewModel.getLocationString());
        }
        final List<CallToAction> cTAs = this.findOnMapProviderImpl.getCTAs(finderDetailViewModel);
        holder.getBinding().finderDetailNavigationText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDistanceNavigationDelegateAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityDistanceNavigationDelegateAdapter.setDistanceModule$lambda$1(holder, cTAs, this, finderDetailViewModel, view);
            }
        });
        isShowDividerView(holder, finderDetailViewModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setDistanceModule$lambda$1(FacilityDistanceNavigationViewHolder facilityDistanceNavigationViewHolder, List list, FacilityDistanceNavigationDelegateAdapter facilityDistanceNavigationDelegateAdapter, FinderDetailViewModel finderDetailViewModel, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (facilityDistanceNavigationViewHolder.itemView.getContext() instanceof CTASection.CTAListener) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                if (SharedPreferenceUtility.getBoolean(facilityDistanceNavigationViewHolder.itemView.getContext(), Utils.PRIVACY_POLICY, false)) {
                    Object context = facilityDistanceNavigationViewHolder.itemView.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.support.views.CTASection.CTAListener");
                    ((CTASection.CTAListener) context).onCallToActionClicked((CallToAction) list.get(0));
                    FinderItem finderItem = finderDetailViewModel.getFinderItem();
                    Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
                    facilityDistanceNavigationDelegateAdapter.analyticsMapNavigationEvent(finderItem, finderDetailViewModel.isBestSellers());
                } else {
                    FinderDetailTncPopupListener finderDetailTncPopupListener = facilityDistanceNavigationDelegateAdapter.finderDetailTncPopupListener;
                    if (finderDetailTncPopupListener != null) {
                        finderDetailTncPopupListener.showMapTncPopup((CallToAction) list.get(0));
                    }
                }
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void updateDistance(FacilityDistanceNavigationViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        MaterialTextView materialTextView = holder.getBinding().finderDetailLocationText;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Double lineDistance = finderDetailViewModel.getFinderItem().getLineDistance();
        Intrinsics.checkNotNullExpressionValue(lineDistance, "getLineDistance(...)");
        materialTextView.setText(FinderDistanceUtil.getFormatDistance(context, lineDistance.doubleValue()));
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final FacilityUIManager getFacilityUIManager() {
        return this.facilityUIManager;
    }

    public final FindOnMapProviderImpl getFindOnMapProviderImpl() {
        return this.findOnMapProviderImpl;
    }

    public final FinderShareViewModel getFinderShareViewModel() {
        return this.finderShareViewModel;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(FacilityDistanceNavigationViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityDistanceNavigationViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        setDistanceModule(holder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityDistanceNavigationViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderitemRowTitleLocationBinding finderitemRowTitleLocationBindingInflate = FinderitemRowTitleLocationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderitemRowTitleLocationBindingInflate, "inflate(...)");
        return new FacilityDistanceNavigationViewHolder(this, finderitemRowTitleLocationBindingInflate);
    }

    public final void setTncpopupListener(FinderDetailTncPopupListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.finderDetailTncPopupListener = listener;
    }
}
