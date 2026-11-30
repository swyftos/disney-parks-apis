package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailDspTimeSlotLayoutBinding;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.Inventory;
import com.disney.wdpro.facilityui.model.StandbyPassInfo;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0019\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u001c\u0010\u0015\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J(\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailDSPTimeSlotDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailDSPTimeSlotDelegateAdapter$FacilityDSPViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "facilityNavigationEntriesProvider", "Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getFacilityNavigationEntriesProvider", "()Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindStickyHeaderViewHolder", "", "holder", "type", "onBindViewHolder", "finderDetailViewModel", "initDSPButton", "receiveStatusText", "Landroid/widget/TextView;", "text", "", "isShowBackground", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "analyticsStandBypassEvent", "getDescriptionListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDescriptionDelegateAdapter$DescriptionWebClickListener;", "context", "Landroid/content/Context;", "FacilityDSPViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityDetailDSPTimeSlotDelegateAdapter implements StickyHeaderDelegateAdapter<FacilityDSPViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final FacilityNavigationEntriesProvider facilityNavigationEntriesProvider;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailDSPTimeSlotDelegateAdapter$FacilityDSPViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspTimeSlotLayoutBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityDetailDSPTimeSlotDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspTimeSlotLayoutBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspTimeSlotLayoutBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityDSPViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailDspTimeSlotLayoutBinding binding;
        final /* synthetic */ FacilityDetailDSPTimeSlotDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityDSPViewHolder(FacilityDetailDSPTimeSlotDelegateAdapter facilityDetailDSPTimeSlotDelegateAdapter, FinderDetailDspTimeSlotLayoutBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = facilityDetailDSPTimeSlotDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailDspTimeSlotLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public FacilityDetailDSPTimeSlotDelegateAdapter(FacilityNavigationEntriesProvider facilityNavigationEntriesProvider, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(facilityNavigationEntriesProvider, "facilityNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.facilityNavigationEntriesProvider = facilityNavigationEntriesProvider;
        this.analyticsHelper = analyticsHelper;
    }

    private final void analyticsStandBypassEvent(FinderItem finderItem) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String strName = finderItem.getFacilityType().name();
        Intrinsics.checkNotNullExpressionValue(strName, "name(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(strName, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2));
        String strName2 = finderItem.getFacilityType().name();
        Intrinsics.checkNotNullExpressionValue(strName2, "name(...)");
        analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_DETAIL_TO_STANDBYPASS_EVENT, entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(strName2)));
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

    private final void initDSPButton(final TextView receiveStatusText, String text, boolean isShowBackground, final FinderItem finderItem) {
        receiveStatusText.setVisibility(0);
        receiveStatusText.setText(text);
        if (isShowBackground) {
            receiveStatusText.setBackgroundResource(R.drawable.finder_detail_dsp_status_bg);
            receiveStatusText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityDetailDSPTimeSlotDelegateAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FacilityDetailDSPTimeSlotDelegateAdapter.initDSPButton$lambda$1(this.f$0, receiveStatusText, finderItem, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initDSPButton$lambda$1(FacilityDetailDSPTimeSlotDelegateAdapter facilityDetailDSPTimeSlotDelegateAdapter, TextView textView, FinderItem finderItem, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FacilityDescriptionDelegateAdapter.DescriptionWebClickListener descriptionListener = facilityDetailDSPTimeSlotDelegateAdapter.getDescriptionListener(context);
        if (descriptionListener != null) {
            descriptionListener.onDescriptionClicked(facilityDetailDSPTimeSlotDelegateAdapter.facilityNavigationEntriesProvider.getStandbyPassNavigationEntry());
        }
        facilityDetailDSPTimeSlotDelegateAdapter.analyticsStandBypassEvent(finderItem);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final FacilityNavigationEntriesProvider getFacilityNavigationEntriesProvider() {
        return this.facilityNavigationEntriesProvider;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(FacilityDSPViewHolder holder, FinderDetailViewModel type) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(type, "type");
        onBindViewHolder(holder, type);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityDSPViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        Context context;
        int i;
        String icon;
        String title;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Inventory nextAvailableInventory = finderDetailViewModel.getNextAvailableInventory();
        StandbyPassInfo standbyPassInfo = finderDetailViewModel.getStandbyPassInfo();
        FinderDetailDspTimeSlotLayoutBinding binding = holder.getBinding();
        if (standbyPassInfo != null && (title = standbyPassInfo.getTitle()) != null && (!StringsKt.isBlank(title))) {
            binding.titleText.setText(standbyPassInfo.getTitle());
        }
        if (standbyPassInfo != null && (icon = standbyPassInfo.getIcon()) != null && (!StringsKt.isBlank(icon))) {
            Glide.with(binding.getRoot().getContext()).load(standbyPassInfo.getIcon()).into(binding.dspIconImageView);
        }
        binding.waitingTimeText.setText(holder.itemView.getContext().getString(R.string.finder_detail_dsp_label, standbyPassInfo.getSubTitle(), PropertyUtil.getDSPTimeSlot(finderItem.getId(), holder.itemView.getContext())));
        binding.receiveStatusText.setVisibility(8);
        int dSPHiddenType = PropertyUtil.getDSPHiddenType(finderItem, holder.itemView.getContext());
        if (1 == dSPHiddenType) {
            MaterialTextView receiveStatusText = binding.receiveStatusText;
            Intrinsics.checkNotNullExpressionValue(receiveStatusText, "receiveStatusText");
            String string = binding.getRoot().getContext().getString(R.string.finder_detail_dsp_receive_wait_card_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Intrinsics.checkNotNull(finderItem);
            initDSPButton(receiveStatusText, string, true, finderItem);
            return;
        }
        if (2 != dSPHiddenType || nextAvailableInventory == null) {
            return;
        }
        MaterialTextView receiveStatusText2 = binding.receiveStatusText;
        Intrinsics.checkNotNullExpressionValue(receiveStatusText2, "receiveStatusText");
        if (nextAvailableInventory.isAvailable()) {
            context = binding.getRoot().getContext();
            i = R.string.finder_detail_dsp_receive_wait_card_text;
        } else {
            context = binding.getRoot().getContext();
            i = R.string.finder_detail_dsp_finished_wait_card_text;
        }
        String string2 = context.getString(i);
        Intrinsics.checkNotNull(string2);
        boolean zIsAvailable = nextAvailableInventory.isAvailable();
        Intrinsics.checkNotNull(finderItem);
        initDSPButton(receiveStatusText2, string2, zIsAvailable, finderItem);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityDSPViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailDspTimeSlotLayoutBinding finderDetailDspTimeSlotLayoutBindingInflate = FinderDetailDspTimeSlotLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailDspTimeSlotLayoutBindingInflate, "inflate(...)");
        return new FacilityDSPViewHolder(this, finderDetailDspTimeSlotLayoutBindingInflate);
    }
}
