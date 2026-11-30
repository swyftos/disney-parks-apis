package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.databinding.FinderDetailShowTimeSectionBinding;
import com.disney.wdpro.facilityui.fragments.FinderReminderListener;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderReminder;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 -2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003-./B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J\u001c\u0010\u001d\u001a\u00020\u001a2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J4\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130%H\u0002J\u0016\u0010'\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130%H\u0002J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130%H\u0002J\u000e\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityShowTimeDelegateAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityShowTimeDelegateAdapter$FacilityShowTimeViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "time", "Lcom/disney/wdpro/commons/Time;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getTime", "()Lcom/disney/wdpro/commons/Time;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "expandCollapseModel", "Lcom/disney/wdpro/facilityui/model/FinderDetailShowTimeItem;", "finderReminderListener", "Lcom/disney/wdpro/facilityui/fragments/FinderReminderListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindStickyHeaderViewHolder", "", "holder", MapController.ITEM_LAYER_TAG, "onBindViewHolder", "finderDetailViewModel", "setShowEllipsisView", "moreShowTimeView", "Landroid/view/View;", "isExpand", "", "putAwayShowTimeList", "", "formatShowTimeList", "isShowArrowImageView", "buildPutAwayShowTimeList", "", "showTimes", "setReminderListener", "listener", "Companion", "FacilityShowTimeViewHolder", "FacilityShowTimeSubItemAdapter", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityShowTimeDelegateAdapter implements StickyHeaderDelegateAdapter<FacilityShowTimeViewHolder, FinderDetailViewModel> {
    private static final int DEFAULT_ITEM_POSITION = 1;
    private static final int NEXT_SHOW_TIME_ITEM_POSITION = 2;
    private static final int SHOW_TIME_LIST_MAX_SPAN_COUNT = 5;
    private final ACPUtils acpUtils;
    private FinderDetailShowTimeItem expandCollapseModel;
    private final FacilityUIManager facilityUIManager;
    private FinderReminderListener finderReminderListener;
    private final Time time;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityShowTimeDelegateAdapter$FacilityShowTimeSubItemAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/FinderDetailShowTimeItem;", "context", "Landroid/content/Context;", "layoutRes", "", "data", "", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityShowTimeDelegateAdapter;Landroid/content/Context;ILjava/util/List;)V", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityShowTimeSubItemAdapter extends FacilityBaseAdapter<FinderDetailShowTimeItem> {
        final /* synthetic */ FacilityShowTimeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityShowTimeSubItemAdapter(FacilityShowTimeDelegateAdapter facilityShowTimeDelegateAdapter, Context context, int i, List<FinderDetailShowTimeItem> data) {
            super(context, i, data);
            Intrinsics.checkNotNullParameter(data, "data");
            this.this$0 = facilityShowTimeDelegateAdapter;
            Intrinsics.checkNotNull(context);
        }

        @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
        public void convert(FacilityBaseHolder holderFacility, int position) {
            Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
            FinderDetailShowTimeItem finderDetailShowTimeItem = getData().get(position);
            View view = holderFacility.itemView;
            view.findViewById(R.id.dividingLineView).setVisibility(position == getItemCount() + (-1) ? 4 : 0);
            TextView textView = (TextView) view.findViewById(R.id.timeTextView);
            TextView textView2 = (TextView) view.findViewById(R.id.nextShowTimeTextView);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.nextShowTimeLayout);
            if (!finderDetailShowTimeItem.getIsNextShowTime()) {
                textView.setText(finderDetailShowTimeItem.getTimeText());
                textView.setVisibility(0);
                linearLayout.setVisibility(8);
            } else {
                textView.setVisibility(8);
                linearLayout.setVisibility(0);
                textView2.setText(finderDetailShowTimeItem.getTimeText());
                textView2.setTextColor(view.getContext().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityShowTimeDelegateAdapter$FacilityShowTimeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailShowTimeSectionBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/FacilityShowTimeDelegateAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailShowTimeSectionBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/FinderDetailShowTimeSectionBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FacilityShowTimeViewHolder extends RecyclerView.ViewHolder {
        private final FinderDetailShowTimeSectionBinding binding;
        final /* synthetic */ FacilityShowTimeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityShowTimeViewHolder(FacilityShowTimeDelegateAdapter facilityShowTimeDelegateAdapter, FinderDetailShowTimeSectionBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = facilityShowTimeDelegateAdapter;
            this.binding = binding;
        }

        public final FinderDetailShowTimeSectionBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public FacilityShowTimeDelegateAdapter(Time time, FacilityUIManager facilityUIManager, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.time = time;
        this.facilityUIManager = facilityUIManager;
        this.acpUtils = acpUtils;
    }

    private final List<FinderDetailShowTimeItem> buildPutAwayShowTimeList(List<? extends FinderDetailShowTimeItem> showTimes) {
        int i;
        if (showTimes.size() < 5) {
            Intrinsics.checkNotNull(showTimes, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem>");
            return TypeIntrinsics.asMutableList(showTimes);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        List<? extends FinderDetailShowTimeItem> list = showTimes;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (showTimes.get(i2).getIsNextShowTime()) {
                arrayList.add(showTimes.get(i2));
            }
            int size2 = arrayList.size();
            if (1 <= size2 && size2 < 4 && (i = i2 + 1) <= showTimes.size() - 1) {
                arrayList.add(showTimes.get(i));
            }
        }
        if (arrayList.size() <= 0) {
            int size3 = list.size();
            for (int i3 = 0; i3 < size3; i3++) {
                if (i3 < 5) {
                    arrayList.add(showTimes.get(i3));
                }
            }
        }
        return arrayList;
    }

    private final boolean isShowArrowImageView(List<? extends FinderDetailShowTimeItem> formatShowTimeList) {
        if (formatShowTimeList.size() > 5) {
            return true;
        }
        if (formatShowTimeList.size() != 5) {
            return false;
        }
        int size = formatShowTimeList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (formatShowTimeList.get(i).getIsNextShowTime()) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$5$lambda$4$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$5$lambda$4$lambda$1(int i) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$2(FacilityShowTimeDelegateAdapter facilityShowTimeDelegateAdapter, FinderDetailShowTimeSectionBinding finderDetailShowTimeSectionBinding, FacilityShowTimeSubItemAdapter facilityShowTimeSubItemAdapter, List list, List list2, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        FinderDetailShowTimeItem finderDetailShowTimeItem = facilityShowTimeDelegateAdapter.expandCollapseModel;
        FinderDetailShowTimeItem finderDetailShowTimeItem2 = null;
        if (finderDetailShowTimeItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
            finderDetailShowTimeItem = null;
        }
        if (finderDetailShowTimeItem.getIsExpandShowTimeView()) {
            FinderDetailShowTimeItem finderDetailShowTimeItem3 = facilityShowTimeDelegateAdapter.expandCollapseModel;
            if (finderDetailShowTimeItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
                finderDetailShowTimeItem3 = null;
            }
            finderDetailShowTimeItem3.setExpandShowTimeView(false);
            finderDetailShowTimeSectionBinding.arrowImageView.setRotation(0.0f);
            facilityShowTimeSubItemAdapter.setModels(list2);
        } else {
            FinderDetailShowTimeItem finderDetailShowTimeItem4 = facilityShowTimeDelegateAdapter.expandCollapseModel;
            if (finderDetailShowTimeItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
                finderDetailShowTimeItem4 = null;
            }
            finderDetailShowTimeItem4.setExpandShowTimeView(true);
            finderDetailShowTimeSectionBinding.arrowImageView.setRotation(180.0f);
            Intrinsics.checkNotNull(list);
            facilityShowTimeSubItemAdapter.setModels(list);
        }
        TextView moreShowTimeView = finderDetailShowTimeSectionBinding.moreShowTimeView;
        Intrinsics.checkNotNullExpressionValue(moreShowTimeView, "moreShowTimeView");
        FinderDetailShowTimeItem finderDetailShowTimeItem5 = facilityShowTimeDelegateAdapter.expandCollapseModel;
        if (finderDetailShowTimeItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
        } else {
            finderDetailShowTimeItem2 = finderDetailShowTimeItem5;
        }
        boolean isExpandShowTimeView = finderDetailShowTimeItem2.getIsExpandShowTimeView();
        Intrinsics.checkNotNull(list);
        facilityShowTimeDelegateAdapter.setShowEllipsisView(moreShowTimeView, isExpandShowTimeView, list2, list);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setShowEllipsisView(View moreShowTimeView, boolean isExpand, List<? extends FinderDetailShowTimeItem> putAwayShowTimeList, List<? extends FinderDetailShowTimeItem> formatShowTimeList) {
        boolean z;
        if (putAwayShowTimeList.size() != 4) {
            z = false;
            break;
        }
        int size = putAwayShowTimeList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            if (putAwayShowTimeList.get(i).getIsNextShowTime()) {
                z = true;
                if (i != putAwayShowTimeList.size() - 1) {
                    break;
                }
            }
            i++;
        }
        if (Intrinsics.areEqual(CollectionsKt.last((List) putAwayShowTimeList), CollectionsKt.last((List) formatShowTimeList))) {
            z = false;
        }
        moreShowTimeView.setVisibility((isExpand || !z) ? 4 : 0);
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    public final FacilityUIManager getFacilityUIManager() {
        return this.facilityUIManager;
    }

    public final Time getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(FacilityShowTimeViewHolder holder, FinderDetailViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(FacilityShowTimeViewHolder holder, final FinderDetailViewModel finderDetailViewModel) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(finderDetailViewModel, "finderDetailViewModel");
        View view = holder.itemView;
        this.expandCollapseModel = new FinderDetailShowTimeItem();
        List<Schedule> scheduleTypeForToday = finderDetailViewModel.getScheduleTypeForToday(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        Intrinsics.checkNotNullExpressionValue(scheduleTypeForToday, "getScheduleTypeForToday(...)");
        final List<FinderDetailShowTimeItem> listBuildShowTimeList = FinderAdapterUtils.buildShowTimeList(view.getContext(), this.time, scheduleTypeForToday, this.facilityUIManager.findFacetsByFacilityId(finderDetailViewModel.getFinderItem().getAlternativeId()));
        Intrinsics.checkNotNull(listBuildShowTimeList);
        final List<FinderDetailShowTimeItem> listBuildPutAwayShowTimeList = buildPutAwayShowTimeList(listBuildShowTimeList);
        final FinderDetailShowTimeSectionBinding binding = holder.getBinding();
        if (listBuildShowTimeList.isEmpty() || listBuildPutAwayShowTimeList.isEmpty()) {
            return;
        }
        TextView moreShowTimeView = binding.moreShowTimeView;
        Intrinsics.checkNotNullExpressionValue(moreShowTimeView, "moreShowTimeView");
        FinderDetailShowTimeItem finderDetailShowTimeItem = this.expandCollapseModel;
        FinderDetailShowTimeItem finderDetailShowTimeItem2 = null;
        if (finderDetailShowTimeItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
            finderDetailShowTimeItem = null;
        }
        setShowEllipsisView(moreShowTimeView, finderDetailShowTimeItem.getIsExpandShowTimeView(), listBuildPutAwayShowTimeList, listBuildShowTimeList);
        final FacilityShowTimeSubItemAdapter facilityShowTimeSubItemAdapter = new FacilityShowTimeSubItemAdapter(this, view.getContext(), R.layout.finder_detail_show_time_text_item, new ArrayList());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter$onBindViewHolder$1$1$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                FinderDetailShowTimeItem finderDetailShowTimeItem3 = this.this$0.expandCollapseModel;
                if (finderDetailShowTimeItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
                    finderDetailShowTimeItem3 = null;
                }
                return (finderDetailShowTimeItem3.getIsExpandShowTimeView() ? listBuildShowTimeList : listBuildPutAwayShowTimeList).get(position).getIsNextShowTime() ? 2 : 1;
            }
        });
        binding.recyclerView.setNestedScrollingEnabled(false);
        binding.recyclerView.setLayoutManager(gridLayoutManager);
        binding.recyclerView.setAdapter(facilityShowTimeSubItemAdapter);
        FinderDetailShowTimeItem finderDetailShowTimeItem3 = this.expandCollapseModel;
        if (finderDetailShowTimeItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandCollapseModel");
        } else {
            finderDetailShowTimeItem2 = finderDetailShowTimeItem3;
        }
        List<FinderDetailShowTimeItem> list = finderDetailShowTimeItem2.getIsExpandShowTimeView() ? listBuildShowTimeList : listBuildPutAwayShowTimeList;
        Intrinsics.checkNotNull(list);
        facilityShowTimeSubItemAdapter.setModels(list);
        facilityShowTimeSubItemAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FacilityShowTimeDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$0(((Integer) obj).intValue());
            }
        });
        facilityShowTimeSubItemAdapter.setOnItemLongClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FacilityShowTimeDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$1(((Integer) obj).intValue()));
            }
        });
        AppCompatImageView appCompatImageView = binding.arrowImageView;
        appCompatImageView.setVisibility(isShowArrowImageView(listBuildShowTimeList) ? 0 : 8);
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FacilityShowTimeDelegateAdapter.onBindViewHolder$lambda$5$lambda$4$lambda$3$lambda$2(this.f$0, binding, facilityShowTimeSubItemAdapter, listBuildShowTimeList, listBuildPutAwayShowTimeList, view2);
            }
        });
        final List<FinderDetailShowTimeItem> listBuildReminderTimeList = FinderAdapterUtils.buildReminderTimeList(listBuildShowTimeList);
        if (this.acpUtils.getFinderReminder() != null && this.acpUtils.getFinderReminder().getToggleOn() && FinderAdapterUtils.checkShowTimeValidity(scheduleTypeForToday)) {
            Intrinsics.checkNotNull(listBuildReminderTimeList);
            if (!listBuildReminderTimeList.isEmpty()) {
                binding.showReminder.setVisibility(0);
                binding.reminderIcon.setVisibility(0);
                MaterialTextView materialTextView = binding.showReminder;
                FinderReminder finderReminder = this.acpUtils.getFinderReminder();
                if (finderReminder == null || (text = finderReminder.getReminderName()) == null) {
                    text = view.getContext().getText(R.string.finder_detail_show_times);
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                }
                materialTextView.setText(text);
                Picasso.get().load(this.acpUtils.getFinderReminder().getReminderIcon()).placeholder(R.drawable.finder_reminder_icon).into(binding.reminderIcon);
                binding.showReminder.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter$onBindViewHolder$1$1$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1500L);
                    }

                    @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                    public void onDebouncedClick(View v) {
                        FinderReminderListener finderReminderListener = this.this$0.finderReminderListener;
                        if (finderReminderListener != null) {
                            finderReminderListener.openReminder(listBuildReminderTimeList, finderDetailViewModel.isShowDSPTimeSlot());
                        }
                    }
                });
                return;
            }
        }
        binding.showReminder.setVisibility(8);
        binding.reminderIcon.setVisibility(8);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public FacilityShowTimeViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FinderDetailShowTimeSectionBinding finderDetailShowTimeSectionBindingInflate = FinderDetailShowTimeSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailShowTimeSectionBindingInflate, "inflate(...)");
        return new FacilityShowTimeViewHolder(this, finderDetailShowTimeSectionBindingInflate);
    }

    public final void setReminderListener(FinderReminderListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.finderReminderListener = listener;
    }
}
