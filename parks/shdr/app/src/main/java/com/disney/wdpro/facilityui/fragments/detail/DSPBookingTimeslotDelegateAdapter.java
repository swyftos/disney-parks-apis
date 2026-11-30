package com.disney.wdpro.facilityui.fragments.detail;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.databinding.FinderDetailDspBookingTimeslotBinding;
import com.disney.wdpro.facilityui.model.DSPBookingTimeSlotInfo;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u001c\u0010\r\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u001c\u0010\u000f\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0002¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingTimeslotDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingTimeslotDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "finderDetailViewModel", "onBindStickyHeaderViewHolder", MapController.ITEM_LAYER_TAG, "setTimeSlotModule", "ViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DSPBookingTimeslotDelegateAdapter implements StickyHeaderDelegateAdapter<ViewHolder, FinderDetailViewModel> {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingTimeslotDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingTimeslotBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/DSPBookingTimeslotDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingTimeslotBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailDspBookingTimeslotBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailDspBookingTimeslotBinding binding;
        final /* synthetic */ DSPBookingTimeslotDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DSPBookingTimeslotDelegateAdapter dSPBookingTimeslotDelegateAdapter, FinderDetailDspBookingTimeslotBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = dSPBookingTimeslotDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailDspBookingTimeslotBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public DSPBookingTimeslotDelegateAdapter() {
    }

    private final void setTimeSlotModule(ViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        DSPBookingTimeSlotInfo dSPBookingTimeSLotInfo = finderDetailViewModel.getDSPBookingTimeSLotInfo();
        if (dSPBookingTimeSLotInfo != null) {
            if (dSPBookingTimeSLotInfo instanceof DSPBookingTimeSlotInfo.Available) {
                FinderDetailDspBookingTimeslotBinding binding = holder.getBinding();
                binding.timeWindow.setVisibility(0);
                binding.timeSlotLayout.setBackgroundResource(R.drawable.finder_detail_dsp_booking_active_timeslot_bg);
                DSPBookingTimeSlotInfo.Available available = (DSPBookingTimeSlotInfo.Available) dSPBookingTimeSLotInfo;
                binding.playTimeOrNotice.setText(available.getPlayTimeStr());
                binding.timeWindow.setText(available.getTimeWindow());
                return;
            }
            if (!(dSPBookingTimeSLotInfo instanceof DSPBookingTimeSlotInfo.NotAvailable)) {
                throw new NoWhenBranchMatchedException();
            }
            FinderDetailDspBookingTimeslotBinding binding2 = holder.getBinding();
            binding2.timeWindow.setVisibility(8);
            binding2.timeSlotLayout.setBackgroundResource(R.drawable.finder_detail_dsp_booking_inactive_timeslot_bg);
            binding2.playTimeOrNotice.setText(((DSPBookingTimeSlotInfo.NotAvailable) dSPBookingTimeSLotInfo).getNotAvailableStr());
        }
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
        setTimeSlotModule(holder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailDspBookingTimeslotBinding finderDetailDspBookingTimeslotBindingInflate = FinderDetailDspBookingTimeslotBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailDspBookingTimeslotBindingInflate, "inflate(...)");
        return new ViewHolder(this, finderDetailDspBookingTimeslotBindingInflate);
    }
}
