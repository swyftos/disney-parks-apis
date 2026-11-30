package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailDspBookingDistanceNavigationBinding;
import com.disney.wdpro.facilityui.fragments.detail.cta.FinderOnDSPBookingMapCTA;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.CallToAction;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.Maps;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u001c\u0010\u0015\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\u001c\u0010\u0017\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingDistanceNavigationDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingDistanceNavigationDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "trackerHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getTrackerHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "finderDetailViewModel", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "setDistanceModule", "ctaListener", "Lcom/disney/wdpro/support/views/CTASection$CTAListener;", "Landroid/content/Context;", "getCtaListener", "(Landroid/content/Context;)Lcom/disney/wdpro/support/views/CTASection$CTAListener;", "trackMapNavigationClick", "context", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "ViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DSPBookingDistanceNavigationDelegateAdapter implements StickyHeaderDelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private final FacilityUIManager facilityUIManager;
    private final AnalyticsHelper trackerHelper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingDistanceNavigationDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingDistanceNavigationBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingDistanceNavigationDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingDistanceNavigationBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingDistanceNavigationBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailDspBookingDistanceNavigationBinding binding;
        final /* synthetic */ DSPBookingDistanceNavigationDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DSPBookingDistanceNavigationDelegateAdapter dSPBookingDistanceNavigationDelegateAdapter, FinderDetailDspBookingDistanceNavigationBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = dSPBookingDistanceNavigationDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailDspBookingDistanceNavigationBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public DSPBookingDistanceNavigationDelegateAdapter(FacilityUIManager facilityUIManager, AnalyticsHelper trackerHelper) {
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(trackerHelper, "trackerHelper");
        this.facilityUIManager = facilityUIManager;
        this.trackerHelper = trackerHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_ctaListener_$lambda$2(CallToAction callToAction) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_ctaListener_$lambda$3(CallToAction callToAction) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final CTASection.CTAListener getCtaListener(Context context) {
        if (context instanceof CTASection.CTAListener) {
            return (CTASection.CTAListener) context;
        }
        if (!(context instanceof ContextThemeWrapper)) {
            return new CTASection.CTAListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.DSPBookingDistanceNavigationDelegateAdapter$$ExternalSyntheticLambda1
                @Override // com.disney.wdpro.support.views.CTASection.CTAListener
                public final void onCallToActionClicked(CallToAction callToAction) {
                    DSPBookingDistanceNavigationDelegateAdapter._get_ctaListener_$lambda$3(callToAction);
                }
            };
        }
        Object baseContext = ((ContextThemeWrapper) context).getBaseContext();
        CTASection.CTAListener cTAListener = baseContext instanceof CTASection.CTAListener ? (CTASection.CTAListener) baseContext : null;
        return cTAListener == null ? new CTASection.CTAListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.DSPBookingDistanceNavigationDelegateAdapter$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.views.CTASection.CTAListener
            public final void onCallToActionClicked(CallToAction callToAction) {
                DSPBookingDistanceNavigationDelegateAdapter._get_ctaListener_$lambda$2(callToAction);
            }
        } : cTAListener;
    }

    private final void setDistanceModule(final ViewHolder holder, final FinderDetailViewModel finderDetailViewModel) {
        MaterialTextView materialTextView = holder.getBinding().finderDetailLocationText;
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        materialTextView.setVisibility(FinderDistanceUtil.shouldShowDistance(finderItem, holder.itemView.getContext()) ? 0 : 8);
        MaterialTextView materialTextView2 = holder.getBinding().finderDetailLocationText;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Double lineDistance = finderDetailViewModel.getFinderItem().getLineDistance();
        Intrinsics.checkNotNullExpressionValue(lineDistance, "getLineDistance(...)");
        materialTextView2.setText(FinderDistanceUtil.getFormatDistance(context, lineDistance.doubleValue()));
        if (TextUtils.isEmpty(finderDetailViewModel.getLocationString())) {
            holder.getBinding().finderDetailTitleTypeText.setVisibility(8);
        } else {
            holder.getBinding().finderDetailTitleTypeText.setVisibility(0);
            holder.getBinding().finderDetailTitleTypeText.setText(finderDetailViewModel.getLocationString());
        }
        MaterialTextView finderDetailNavigationText = holder.getBinding().finderDetailNavigationText;
        Intrinsics.checkNotNullExpressionValue(finderDetailNavigationText, "finderDetailNavigationText");
        ViewExtensionKt.setDebouncedOnClickListener$default(finderDetailNavigationText, 0L, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.detail.DSPBookingDistanceNavigationDelegateAdapter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return DSPBookingDistanceNavigationDelegateAdapter.setDistanceModule$lambda$1(this.f$0, holder, finderDetailViewModel);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDistanceModule$lambda$1(DSPBookingDistanceNavigationDelegateAdapter dSPBookingDistanceNavigationDelegateAdapter, ViewHolder viewHolder, FinderDetailViewModel finderDetailViewModel) {
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CTASection.CTAListener ctaListener = dSPBookingDistanceNavigationDelegateAdapter.getCtaListener(context);
        Context context2 = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FinderDetailModel finderDetailModel = finderDetailViewModel.getFinderDetailModel();
        Intrinsics.checkNotNullExpressionValue(finderDetailModel, "getFinderDetailModel(...)");
        ctaListener.onCallToActionClicked(new FinderOnDSPBookingMapCTA(context2, finderDetailModel));
        Context context3 = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        dSPBookingDistanceNavigationDelegateAdapter.trackMapNavigationClick(context3, finderItem);
        return Unit.INSTANCE;
    }

    private final void trackMapNavigationClick(Context context, FinderItem finderItem) {
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String strSplitFacilityId = FacilityAnalyticsHelperUtilsKt.splitFacilityId(id);
        AnalyticsHelper analyticsHelper = this.trackerHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", "standby_pass");
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        analyticsHelper.trackEvent("map_navigation_click", entryImmutableEntry, Maps.immutableEntry("page_name", finderAnalyticsConstants.buildDSPDetailPageName(type, strSplitFacilityId)), Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(finderItem.getType().getType())), Maps.immutableEntry("facility_id", strSplitFacilityId));
    }

    public final FacilityUIManager getFacilityUIManager() {
        return this.facilityUIManager;
    }

    public final AnalyticsHelper getTrackerHelper() {
        return this.trackerHelper;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(ViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        setDistanceModule(holder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailDspBookingDistanceNavigationBinding finderDetailDspBookingDistanceNavigationBindingInflate = FinderDetailDspBookingDistanceNavigationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailDspBookingDistanceNavigationBindingInflate, "inflate(...)");
        return new ViewHolder(this, finderDetailDspBookingDistanceNavigationBindingInflate);
    }
}
