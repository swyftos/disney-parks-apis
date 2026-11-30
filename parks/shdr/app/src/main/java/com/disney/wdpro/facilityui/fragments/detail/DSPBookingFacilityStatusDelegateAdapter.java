package com.disney.wdpro.facilityui.fragments.detail;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.databinding.FinderDetailDspBookingFacilityStatusBinding;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u001c\u0010\u0011\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingFacilityStatusDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingFacilityStatusDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "<init>", "(Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "finderDetailViewModel", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "ViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DSPBookingFacilityStatusDelegateAdapter implements StickyHeaderDelegateAdapter<ViewHolder, FinderDetailViewModel> {
    private final FacilityStatusRule facilityStatusRule;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingFacilityStatusDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingFacilityStatusBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingFacilityStatusDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingFacilityStatusBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingFacilityStatusBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailDspBookingFacilityStatusBinding binding;
        final /* synthetic */ DSPBookingFacilityStatusDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DSPBookingFacilityStatusDelegateAdapter dSPBookingFacilityStatusDelegateAdapter, FinderDetailDspBookingFacilityStatusBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = dSPBookingFacilityStatusDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailDspBookingFacilityStatusBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public DSPBookingFacilityStatusDelegateAdapter(SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule) {
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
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
        SchedulesEvent schedulesEvent = new SchedulesEvent(finderDetailViewModel.getFinderItem().getAlternativeId(), finderDetailViewModel.getFinderDetailModel().getScheduleList());
        FinderDetailDspBookingFacilityStatusBinding binding = holder.getBinding();
        String string = this.facilityStatusRule.getDetailStatus(finderDetailViewModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), schedulesEvent).toString();
        System.out.println((Object) ("dsp log status: " + string));
        binding.statusLayout.setVisibility(TextUtils.isEmpty(string) ? 8 : 0);
        binding.statusText.setText(string);
        binding.statusText.setVisibility(TextUtils.isEmpty(string) ? 8 : 0);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailDspBookingFacilityStatusBinding finderDetailDspBookingFacilityStatusBindingInflate = FinderDetailDspBookingFacilityStatusBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailDspBookingFacilityStatusBindingInflate, "inflate(...)");
        return new ViewHolder(this, finderDetailDspBookingFacilityStatusBindingInflate);
    }
}
