package com.disney.wdpro.facilityui.fragments;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facility.model.ReserveEntriesModel;
import com.disney.wdpro.facilityui.databinding.ActivityEntryItemLayoutBinding;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/ActivityEntryItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/facilityui/fragments/ActivityEntryItemAdapter$ActivityEntryItemAViewHolder;", "models", "", "Lcom/disney/wdpro/facility/model/ReserveEntriesModel;", "isEnglishEnvironment", "", "<init>", "(Ljava/util/List;Z)V", "clickListener", "Lcom/disney/wdpro/facilityui/fragments/ActivityEntryItemAdapter$OnItemClickListener;", "setOnItemClickListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "OnItemClickListener", "ActivityEntryItemAViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivityEntryItemAdapter extends RecyclerView.Adapter {
    private OnItemClickListener clickListener;
    private final boolean isEnglishEnvironment;
    private final List<ReserveEntriesModel> models;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/ActivityEntryItemAdapter$ActivityEntryItemAViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/facilityui/databinding/ActivityEntryItemLayoutBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/databinding/ActivityEntryItemLayoutBinding;)V", "getBinding", "()Lcom/disney/wdpro/facilityui/databinding/ActivityEntryItemLayoutBinding;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActivityEntryItemAViewHolder extends RecyclerView.ViewHolder {
        private final ActivityEntryItemLayoutBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActivityEntryItemAViewHolder(ActivityEntryItemLayoutBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final ActivityEntryItemLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/ActivityEntryItemAdapter$OnItemClickListener;", "", "itemClick", "", "itemModel", "Lcom/disney/wdpro/facility/model/ReserveEntriesModel;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnItemClickListener {
        void itemClick(ReserveEntriesModel itemModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityEntryItemAdapter(List<? extends ReserveEntriesModel> models, boolean z) {
        Intrinsics.checkNotNullParameter(models, "models");
        this.models = models;
        this.isEnglishEnvironment = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$0(ActivityEntryItemAdapter activityEntryItemAdapter, ReserveEntriesModel reserveEntriesModel, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnItemClickListener onItemClickListener = activityEntryItemAdapter.clickListener;
        if (onItemClickListener != null) {
            onItemClickListener.itemClick(reserveEntriesModel);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.models.isEmpty()) {
            return 0;
        }
        return this.models.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((ActivityEntryItemAViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(ActivityEntryItemAViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ReserveEntriesModel reserveEntriesModel = this.models.get(position);
        ActivityEntryItemLayoutBinding binding = holder.getBinding();
        binding.titleTextView.setText(this.isEnglishEnvironment ? reserveEntriesModel.getTitleEn() : reserveEntriesModel.getTitleZh());
        Glide.with(binding.leftImageView.getContext()).load(reserveEntriesModel.getThumbnailUrl()).into(binding.leftImageView);
        int i = position + 1;
        binding.endDividingLineView.setVisibility((getItemCount() == 1 || (getItemCount() - i == 0) || i % 2 == 0) ? 4 : 0);
        binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.ActivityEntryItemAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityEntryItemAdapter.onBindViewHolder$lambda$0(this.f$0, reserveEntriesModel, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ActivityEntryItemAViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ActivityEntryItemLayoutBinding activityEntryItemLayoutBindingInflate = ActivityEntryItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(activityEntryItemLayoutBindingInflate, "inflate(...)");
        return new ActivityEntryItemAViewHolder(activityEntryItemLayoutBindingInflate);
    }

    public final void setOnItemClickListener(OnItemClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
    }
}
