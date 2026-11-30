package com.disney.wdpro.facilityui.fragments.detail;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.databinding.FinderDetailShopsBusinessStatusSectionBinding;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.google.android.material.textview.MaterialTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u001c\u0010\u0019\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u001c\u0010\u001b\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J \u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u0010#\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/BusinessStatusDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/BusinessStatusDelegateAdapter$BusinessStatusViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "time", "Lcom/disney/wdpro/commons/Time;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "<init>", "(Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;)V", "getTime", "()Lcom/disney/wdpro/commons/Time;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getSchedulesAndWaitTimesWrapper", "()Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindStickyHeaderViewHolder", "", "holder", MapController.ITEM_LAYER_TAG, "onBindViewHolder", "finderDetailViewModel", "initBusinessPeriodTextView", "initBusinessStatusText", "businessStatusText", "Lcom/google/android/material/textview/MaterialTextView;", "isCloseStatus", "", "string", "", "initPriceTextView", "BusinessStatusViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BusinessStatusDelegateAdapter implements StickyHeaderDelegateAdapter<BusinessStatusViewHolder, FinderDetailViewModel> {
    private final FacilityStatusRule facilityStatusRule;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private final Time time;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/BusinessStatusDelegateAdapter$BusinessStatusViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailShopsBusinessStatusSectionBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/BusinessStatusDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailShopsBusinessStatusSectionBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailShopsBusinessStatusSectionBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class BusinessStatusViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailShopsBusinessStatusSectionBinding binding;
        final /* synthetic */ BusinessStatusDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BusinessStatusViewHolder(BusinessStatusDelegateAdapter businessStatusDelegateAdapter, FinderDetailShopsBusinessStatusSectionBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = businessStatusDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailShopsBusinessStatusSectionBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public BusinessStatusDelegateAdapter(Time time, FacilityStatusRule facilityStatusRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        this.time = time;
        this.facilityStatusRule = facilityStatusRule;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
    }

    private final void initBusinessPeriodTextView(BusinessStatusViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        String strJoinList;
        String string = this.facilityStatusRule.getDetailStatus(finderDetailViewModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), new SchedulesEvent(finderDetailViewModel.getFinderItem().getAlternativeId(), finderDetailViewModel.getFinderDetailModel().getScheduleList())).toString();
        if (!StringsKt.isBlank(string)) {
            holder.getBinding().businessStatusText.setText(string);
            holder.getBinding().businessStatusText.setTextColor(holder.itemView.getContext().getColor(R.color.shdr_mulan_red));
            return;
        }
        List<Schedule> scheduleTypeForToday = finderDetailViewModel.getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        if (DateTimeUtil.schedulesSpan24Hours(scheduleTypeForToday)) {
            strJoinList = holder.itemView.getContext().getString(com.disney.wdpro.facilityui.R.string.finder_detail_open_24_hours);
            MaterialTextView businessStatusText = holder.getBinding().businessStatusText;
            Intrinsics.checkNotNullExpressionValue(businessStatusText, "businessStatusText");
            String string2 = holder.itemView.getContext().getString(com.disney.wdpro.facilityui.R.string.finder_detail_business_status);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            initBusinessStatusText(businessStatusText, false, string2);
        } else {
            ArrayList arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Schedule> it = scheduleTypeForToday.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Schedule next = it.next();
                long startDate = next.getStartDate();
                long endDate = next.getEndDate();
                String date24Hour = DateTimeUtil.formatDate24Hour(holder.itemView.getContext(), this.time, startDate);
                if (startDate == endDate) {
                    arrayList.add(date24Hour);
                    if (jCurrentTimeMillis == startDate) {
                        MaterialTextView businessStatusText2 = holder.getBinding().businessStatusText;
                        Intrinsics.checkNotNullExpressionValue(businessStatusText2, "businessStatusText");
                        String string3 = holder.itemView.getContext().getString(com.disney.wdpro.facilityui.R.string.finder_detail_business_status);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        initBusinessStatusText(businessStatusText2, false, string3);
                    }
                } else {
                    Iterator<Schedule> it2 = it;
                    arrayList.add(holder.itemView.getContext().getString(com.disney.wdpro.facilityui.R.string.finder_detail_wait_time_format, date24Hour, DateTimeUtil.formatDate24Hour(holder.itemView.getContext(), this.time, endDate)));
                    if (startDate > jCurrentTimeMillis || jCurrentTimeMillis > endDate) {
                        MaterialTextView businessStatusText3 = holder.getBinding().businessStatusText;
                        Intrinsics.checkNotNullExpressionValue(businessStatusText3, "businessStatusText");
                        String string4 = holder.itemView.getContext().getString(com.disney.wdpro.facilityui.R.string.finder_detail_business_time_text);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        initBusinessStatusText(businessStatusText3, false, string4);
                    } else {
                        MaterialTextView businessStatusText4 = holder.getBinding().businessStatusText;
                        Intrinsics.checkNotNullExpressionValue(businessStatusText4, "businessStatusText");
                        String string5 = holder.itemView.getContext().getString(com.disney.wdpro.facilityui.R.string.finder_detail_business_status);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        initBusinessStatusText(businessStatusText4, false, string5);
                    }
                    z = true;
                    it = it2;
                }
            }
            strJoinList = z ? FinderAdapterUtils.joinList(arrayList, " ") : FinderAdapterUtils.joinListWithCommas(arrayList);
        }
        if (StringsKt.isBlank(strJoinList)) {
            holder.getBinding().businessPeriodText.setVisibility(8);
        } else {
            holder.getBinding().businessPeriodText.setText(strJoinList);
            holder.getBinding().businessPeriodText.setVisibility(0);
        }
        this.facilityStatusRule.getDetailStatus(finderDetailViewModel.getFinderItem(), this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), new SchedulesEvent(finderDetailViewModel.getFinderItem().getAlternativeId(), finderDetailViewModel.getFinderDetailModel().getScheduleList())).toString();
    }

    private final void initBusinessStatusText(MaterialTextView businessStatusText, boolean isCloseStatus, String string) {
        businessStatusText.setText(string);
        businessStatusText.setVisibility(0);
        if (isCloseStatus) {
            businessStatusText.setTextColor(businessStatusText.getContext().getColor(R.color.shdr_mulan_red));
        }
    }

    private final void initPriceTextView(BusinessStatusViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        if (TextUtils.isEmpty(finderDetailViewModel.getPricePerCapita())) {
            holder.getBinding().perCapitaCostText.setVisibility(8);
        } else {
            holder.getBinding().perCapitaCostText.setText(finderDetailViewModel.getPricePerCapita());
            holder.getBinding().perCapitaCostText.setVisibility(0);
        }
    }

    public final FacilityStatusRule getFacilityStatusRule() {
        return this.facilityStatusRule;
    }

    public final SchedulesAndWaitTimesWrapper getSchedulesAndWaitTimesWrapper() {
        return this.schedulesAndWaitTimesWrapper;
    }

    public final Time getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(BusinessStatusViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(BusinessStatusViewHolder holder, FinderDetailViewModel finderDetailViewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        if (finderDetailViewModel.shouldShowScheduleSection()) {
            initBusinessPeriodTextView(holder, finderDetailViewModel);
            holder.getBinding().businessLayout.setVisibility(0);
        } else {
            holder.getBinding().businessLayout.setVisibility(8);
        }
        initPriceTextView(holder, finderDetailViewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public BusinessStatusViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailShopsBusinessStatusSectionBinding finderDetailShopsBusinessStatusSectionBindingInflate = FinderDetailShopsBusinessStatusSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailShopsBusinessStatusSectionBindingInflate, "inflate(...)");
        return new BusinessStatusViewHolder(this, finderDetailShopsBusinessStatusSectionBindingInflate);
    }
}
