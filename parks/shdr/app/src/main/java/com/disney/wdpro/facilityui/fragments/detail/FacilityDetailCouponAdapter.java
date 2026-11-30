package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facility.dto.CouponDTO;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding;
import com.disney.wdpro.facilityui.fragments.detail.adapter.FacilityCouponListAdapter;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.views.FinderDetailSubTitleView;
import com.disney.wdpro.park.tangram.support.RouterUtil;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u001c\u0010\u001b\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u001c\u0010\u001c\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0002J$\u0010*\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u000fH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006."}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailCouponAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailCouponAdapter$FacilityCouponViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "facilityNavigationEntriesProvider", "Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getFacilityNavigationEntriesProvider", "()Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "couponSeeAllDeepLinkUrl", "", "getCouponSeeAllDeepLinkUrl", "()Ljava/lang/String;", "deeplinkHost", "getDeeplinkHost", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindStickyHeaderViewHolder", "", "holder", MapController.ITEM_LAYER_TAG, "onBindViewHolder", "showDividerLineView", "navigator", "context", "Landroid/content/Context;", "intentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getDescriptionListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "analyticsMapNavigationEvent", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "couponInfo", "Lcom/disney/wdpro/facility/dto/CouponDTO;", "analyticsInitCurrentModuleViewEvent", "analyticsMoreOnClickEvent", "productName", "clickedFacilityId", "FacilityCouponViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityDetailCouponAdapter implements StickyHeaderDelegateAdapter<FacilityCouponViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final String couponSeeAllDeepLinkUrl;
    private final String deeplinkHost;
    private final FacilityNavigationEntriesProvider facilityNavigationEntriesProvider;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailCouponAdapter$FacilityCouponViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailCouponItemLayoutBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailCouponAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailCouponItemLayoutBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailCouponItemLayoutBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityCouponViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailCouponItemLayoutBinding binding;
        final /* synthetic */ FacilityDetailCouponAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityCouponViewHolder(FacilityDetailCouponAdapter facilityDetailCouponAdapter, FinderDetailCouponItemLayoutBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = facilityDetailCouponAdapter;
            this.binding = binding;
        }

        public final FinderDetailCouponItemLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public FacilityDetailCouponAdapter(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(facilityNavigationEntriesProvider, "facilityNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.facilityNavigationEntriesProvider = facilityNavigationEntriesProvider;
        this.analyticsHelper = analyticsHelper;
        this.couponSeeAllDeepLinkUrl = "/commerce/";
        this.deeplinkHost = RouterUtil.HYBRID_TYPE;
    }

    private final void analyticsInitCurrentModuleViewEvent(FinderItem finderItem) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String strName = finderItem.getFacilityType().name();
        Intrinsics.checkNotNullExpressionValue(strName, "name(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(strName));
        String strName2 = finderItem.getFacilityType().name();
        Intrinsics.checkNotNullExpressionValue(strName2, "name(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(strName2, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME, FinderAnalyticsConstants.FINDER_DETAIL_MODULE_NAME_VALUE_MORE);
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        analyticsHelper.trackEvent("module_view", entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getFacilityType().name())));
    }

    private final void analyticsMapNavigationEvent(FinderItem finderItem, CouponDTO couponInfo) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2));
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_COUPON_EVENT, entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry("product_code", couponInfo.getProductTypeId()), Maps.immutableEntry("product_category", couponInfo.getCategoryId()), Maps.immutableEntry("product_name", couponInfo.getDescriptions().getMarketingTitle().getText()));
    }

    private final void analyticsMoreOnClickEvent(FinderItem finderItem, String productName, String clickedFacilityId) {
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
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_MODULE_CLICK_EVENT, entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2)), Maps.immutableEntry("entity_type", finderAnalyticsConstants.getTrackingEntityType(finderItem.getType().getType())), Maps.immutableEntry(FinderAnalyticsConstants.FINDER_DETAIL_CLICKED_FACILITY_ID, clickedFacilityId != null ? FacilityAnalyticsHelperUtilsKt.splitFacilityId(clickedFacilityId) : null), Maps.immutableEntry("product_name", productName));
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

    private final void navigator(Context context, IntentNavigationEntry intentNavigationEntry) {
        FacilityDescriptionDelegateAdapter.DescriptionWebClickListener descriptionListener = getDescriptionListener(context);
        if (descriptionListener != null) {
            descriptionListener.onDescriptionClicked(intentNavigationEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$2$lambda$0(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$2$lambda$1(List list, FacilityDetailCouponAdapter facilityDetailCouponAdapter, FacilityCouponViewHolder facilityCouponViewHolder, FinderDetailViewModel finderDetailViewModel, int i) {
        if (((CouponDTO) list.get(i)).getItemlink() != null && !TextUtils.isEmpty(((CouponDTO) list.get(i)).getItemlink())) {
            String str = facilityDetailCouponAdapter.deeplinkHost;
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            String itemlink = ((CouponDTO) list.get(i)).getItemlink();
            Intrinsics.checkNotNullExpressionValue(itemlink, "getItemlink(...)");
            String str2 = str + finderUtils.decodeDeepLink(itemlink);
            Context context = facilityCouponViewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            facilityDetailCouponAdapter.navigator(context, facilityDetailCouponAdapter.facilityNavigationEntriesProvider.getDeepLinkNavigationEntry(str2));
            FinderItem finderItem = finderDetailViewModel.getFinderItem();
            Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
            facilityDetailCouponAdapter.analyticsMapNavigationEvent(finderItem, (CouponDTO) list.get(i));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$4(FinderDetailViewModel finderDetailViewModel, FacilityDetailCouponAdapter facilityDetailCouponAdapter, FacilityCouponViewHolder facilityCouponViewHolder, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        String fullLink = finderDetailViewModel.getFinderDetailModel().getCouponInfo().getFullLink();
        if (!TextUtils.isEmpty(fullLink)) {
            Context context = facilityCouponViewHolder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FacilityNavigationEntriesProvider facilityNavigationEntriesProvider = facilityDetailCouponAdapter.facilityNavigationEntriesProvider;
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            Intrinsics.checkNotNull(fullLink);
            facilityDetailCouponAdapter.navigator(context, facilityNavigationEntriesProvider.getDeepLinkNavigationEntry(finderUtils.decodeDeepLink(fullLink)));
            FinderItem finderItem = finderDetailViewModel.getFinderItem();
            Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
            facilityDetailCouponAdapter.analyticsMoreOnClickEvent(finderItem, finderDetailViewModel.getFinderItem().getName(), finderDetailViewModel.getFinderItem().getId());
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (r3.equals("RESTROOMS") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (r3.equals("PHOTO_PASS") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r3.equals("GUEST_SERVICES") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        r4.getBinding().dividerLineView.setVisibility(8);
        r4.getBinding().bottomDividerLineView.setVisibility(0);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showDividerLineView(com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter.FacilityCouponViewHolder r4, com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel r5) {
        /*
            r3 = this;
            com.disney.wdpro.facilityui.model.FinderItem r3 = r5.getFinderItem()
            if (r3 == 0) goto L9b
            com.disney.wdpro.facilityui.model.FinderItem r3 = r5.getFinderItem()
            com.disney.wdpro.facilityui.model.FacilityType r3 = r3.getFacilityType()
            if (r3 != 0) goto L12
            goto L9b
        L12:
            com.disney.wdpro.facilityui.model.FinderItem r3 = r5.getFinderItem()
            com.disney.wdpro.facilityui.model.FacilityType r3 = r3.getFacilityType()
            java.lang.String r3 = r3.name()
            r0 = 0
            r1 = 8
            if (r3 == 0) goto L89
            int r2 = r3.hashCode()
            switch(r2) {
                case -580588795: goto L6c;
                case 6933022: goto L62;
                case 943821700: goto L58;
                case 2056967449: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L89
        L2b:
            java.lang.String r2 = "EVENTS"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L35
            goto L89
        L35:
            com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding r3 = r4.getBinding()
            android.view.View r3 = r3.dividerLineView
            boolean r2 = r5.isShowPromotion()
            if (r2 == 0) goto L43
            r2 = r1
            goto L44
        L43:
            r2 = r0
        L44:
            r3.setVisibility(r2)
            com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding r3 = r4.getBinding()
            android.view.View r3 = r3.bottomDividerLineView
            boolean r4 = r5.isShowDescriptionSection()
            if (r4 == 0) goto L54
            r0 = r1
        L54:
            r3.setVisibility(r0)
            return
        L58:
            java.lang.String r5 = "RESTROOMS"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L76
            goto L89
        L62:
            java.lang.String r5 = "PHOTO_PASS"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L89
            goto L76
        L6c:
            java.lang.String r5 = "GUEST_SERVICES"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L76
            goto L89
        L76:
            com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding r3 = r4.getBinding()
            android.view.View r3 = r3.dividerLineView
            r3.setVisibility(r1)
            com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding r3 = r4.getBinding()
            android.view.View r3 = r3.bottomDividerLineView
            r3.setVisibility(r0)
            return
        L89:
            com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding r3 = r4.getBinding()
            android.view.View r3 = r3.dividerLineView
            r3.setVisibility(r0)
            com.disney.wdpro.facilityui.databinding.FinderDetailCouponItemLayoutBinding r3 = r4.getBinding()
            android.view.View r3 = r3.bottomDividerLineView
            r3.setVisibility(r1)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter.showDividerLineView(com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter$FacilityCouponViewHolder, com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel):void");
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final String getCouponSeeAllDeepLinkUrl() {
        return this.couponSeeAllDeepLinkUrl;
    }

    public final String getDeeplinkHost() {
        return this.deeplinkHost;
    }

    public final FacilityNavigationEntriesProvider getFacilityNavigationEntriesProvider() {
        return this.facilityNavigationEntriesProvider;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(FacilityCouponViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        FinderItem finderItem = item.getFinderItem();
        Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
        analyticsInitCurrentModuleViewEvent(finderItem);
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(final FacilityCouponViewHolder holder, final FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getFinderDetailModel().getCouponInfo() != null && !CollectionsUtils.isNullOrEmpty(item.getFinderDetailModel().getCouponInfo().getFoodBeverageProduct())) {
            final ArrayList arrayList = new ArrayList();
            int displayNumber = item.getFinderDetailModel().getCouponInfo().getDisplayNumber() > 0 ? item.getFinderDetailModel().getCouponInfo().getDisplayNumber() : 5;
            List<CouponDTO> foodBeverageProduct = item.getFinderDetailModel().getCouponInfo().getFoodBeverageProduct();
            Intrinsics.checkNotNull(foodBeverageProduct);
            if (foodBeverageProduct.size() > displayNumber) {
                List<CouponDTO> foodBeverageProduct2 = item.getFinderDetailModel().getCouponInfo().getFoodBeverageProduct();
                Intrinsics.checkNotNull(foodBeverageProduct2);
                arrayList.addAll(CollectionsKt.take(foodBeverageProduct2, displayNumber));
            } else {
                List<CouponDTO> foodBeverageProduct3 = item.getFinderDetailModel().getCouponInfo().getFoodBeverageProduct();
                Intrinsics.checkNotNull(foodBeverageProduct3);
                arrayList.addAll(foodBeverageProduct3);
            }
            FacilityCouponListAdapter facilityCouponListAdapter = new FacilityCouponListAdapter(holder.itemView.getContext(), R.layout.finder_detail_coupon_list_item, arrayList);
            holder.getBinding().recyclerView.setAdapter(facilityCouponListAdapter);
            holder.getBinding().recyclerView.setNestedScrollingEnabled(false);
            facilityCouponListAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(FacilityDetailCouponAdapter.onBindViewHolder$lambda$2$lambda$0(((Integer) obj).intValue()));
                }
            });
            facilityCouponListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FacilityDetailCouponAdapter.onBindViewHolder$lambda$2$lambda$1(arrayList, this, holder, item, ((Integer) obj).intValue());
                }
            });
            String title = item.getFinderDetailModel().getCouponInfo().getTitle();
            if (title != null) {
                holder.getBinding().titleBar.setTitleText(title);
            }
            if (TextUtils.isEmpty(item.getFinderDetailModel().getCouponInfo().getFullLinkTitle()) || TextUtils.isEmpty(item.getFinderDetailModel().getCouponInfo().getFullLink())) {
                holder.getBinding().titleBar.getRightTextView().setVisibility(8);
            } else {
                holder.getBinding().titleBar.getRightTextView().setVisibility(0);
                FinderDetailSubTitleView finderDetailSubTitleView = holder.getBinding().titleBar;
                String fullLinkTitle = item.getFinderDetailModel().getCouponInfo().getFullLinkTitle();
                Intrinsics.checkNotNull(fullLinkTitle);
                finderDetailSubTitleView.setRightText(fullLinkTitle);
                holder.getBinding().titleBar.getRightTextView().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FacilityDetailCouponAdapter.onBindViewHolder$lambda$4(item, this, holder, view);
                    }
                });
            }
        }
        showDividerLineView(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityCouponViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailCouponItemLayoutBinding finderDetailCouponItemLayoutBindingInflate = FinderDetailCouponItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailCouponItemLayoutBindingInflate, "inflate(...)");
        return new FacilityCouponViewHolder(this, finderDetailCouponItemLayoutBindingInflate);
    }
}
