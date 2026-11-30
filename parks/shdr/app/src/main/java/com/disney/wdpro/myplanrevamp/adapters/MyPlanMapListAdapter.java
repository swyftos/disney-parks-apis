package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.MyplanMapListCloseHourItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.MyplanMapListItemBinding;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanListUtil;
import com.disney.wdpro.myplanrevamp.utlis.ParkHoursUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&'B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0012\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013J\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rJ\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0016J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\rH\u0016J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0016J\u0018\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0011H\u0002J\u0010\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanMapListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "dragStarter", "Lkotlin/Function1;", "", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lkotlin/jvm/functions/Function1;)V", "defaultItemType", "", "closeHourItemType", "dataList", "", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "updateData", "", "moveItem", "fromPosition", "toPosition", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getItemCount", "getItemViewType", "handleFacilityItemViewBindData", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanMapListAdapter$FacilityItemViewHolder;", MapController.ITEM_LAYER_TAG, "handleCloseParkHourViewBindData", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListCloseHourItemBinding;", "CloseHourItemViewHolder", "FacilityItemViewHolder", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanMapListAdapter extends RecyclerView.Adapter {
    private final ACPUtils acpUtils;
    private final int closeHourItemType;
    private final Context context;
    private final List<PlanItem> dataList;
    private final int defaultItemType;
    private final Function1 dragStarter;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanMapListAdapter$CloseHourItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListCloseHourItemBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListCloseHourItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListCloseHourItemBinding;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CloseHourItemViewHolder extends RecyclerView.ViewHolder {
        private final MyplanMapListCloseHourItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CloseHourItemViewHolder(MyplanMapListCloseHourItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final MyplanMapListCloseHourItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanMapListAdapter$FacilityItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListItemBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListItemBinding;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FacilityItemViewHolder extends RecyclerView.ViewHolder {
        private final MyplanMapListItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityItemViewHolder(MyplanMapListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final MyplanMapListItemBinding getBinding() {
            return this.binding;
        }
    }

    public MyPlanMapListAdapter(Context context, ACPUtils acpUtils, Function1 dragStarter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(dragStarter, "dragStarter");
        this.context = context;
        this.acpUtils = acpUtils;
        this.dragStarter = dragStarter;
        this.closeHourItemType = 1;
        this.dataList = new ArrayList();
    }

    private final void handleCloseParkHourViewBindData(MyplanMapListCloseHourItemBinding binding) {
        String closePark;
        TextView textView = binding.closeHourTv;
        String closeParkHourTime = ParkHoursUtils.INSTANCE.getCloseParkHourTime(this.context);
        if (closeParkHourTime.length() == 0) {
            closeParkHourTime = this.context.getString(R.string.default_park_hours_display);
            Intrinsics.checkNotNullExpressionValue(closeParkHourTime, "getString(...)");
        }
        textView.setText(closeParkHourTime);
        TextView textView2 = binding.closeParkTv;
        MyPlanListPage myPlanListPage = this.acpUtils.getMyPlanListPage();
        if (myPlanListPage == null || (closePark = myPlanListPage.getClosePark()) == null) {
            closePark = null;
        } else if (closePark.length() == 0) {
            closePark = this.context.getString(R.string.default_park_hours_display);
            Intrinsics.checkNotNullExpressionValue(closePark, "getString(...)");
        }
        textView2.setText(closePark);
    }

    private final void handleFacilityItemViewBindData(final FacilityItemViewHolder holder, PlanItem item) {
        final MyplanMapListItemBinding binding = holder.getBinding();
        FinderItem finderItem = item.getFinderItem();
        if (finderItem != null) {
            MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
            TextView defaultPreviewTv = binding.defaultPreviewTv;
            Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
            CircleImageView previewIv = binding.previewIv;
            Intrinsics.checkNotNullExpressionValue(previewIv, "previewIv");
            myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, previewIv, finderItem);
            MaterialTextView materialTextView = binding.nameTv;
            String name = finderItem.getName();
            if (name == null) {
                name = "";
            }
            materialTextView.setText(name);
            int i = 8;
            if (StringsKt.equals(finderItem.getId(), MyPlanListUtil.VIRTUAL_MULTIPLE_AAP, true)) {
                MaterialTextView materialTextView2 = binding.descriptionTv;
                String description = finderItem.getDescription();
                if (description != null && description.length() != 0) {
                    i = 0;
                }
                materialTextView2.setVisibility(i);
                MaterialTextView materialTextView3 = binding.descriptionTv;
                String description2 = finderItem.getDescription();
                materialTextView3.setText(description2 != null ? description2 : "");
            } else {
                binding.descriptionTv.setVisibility(8);
            }
        }
        binding.indexLineView.setVisibility(0);
        binding.indexTv.setVisibility(0);
        binding.indexTv.setText(String.valueOf(item.getIndex()));
        binding.sortCardView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanMapListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return MyPlanMapListAdapter.handleFacilityItemViewBindData$lambda$1(binding, this, holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleFacilityItemViewBindData$lambda$1(MyplanMapListItemBinding myplanMapListItemBinding, MyPlanMapListAdapter myPlanMapListAdapter, FacilityItemViewHolder facilityItemViewHolder, View view) {
        myplanMapListItemBinding.indexLineView.setVisibility(8);
        myplanMapListItemBinding.indexTv.setVisibility(8);
        myPlanMapListAdapter.dragStarter.invoke(facilityItemViewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == getItemCount() + (-1) ? this.closeHourItemType : this.defaultItemType;
    }

    public final void moveItem(int fromPosition, int toPosition) {
        this.dataList.add(toPosition, this.dataList.remove(fromPosition));
        notifyItemMoved(fromPosition, toPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof FacilityItemViewHolder) {
            handleFacilityItemViewBindData((FacilityItemViewHolder) holder, this.dataList.get(position));
        } else if (holder instanceof CloseHourItemViewHolder) {
            handleCloseParkHourViewBindData(((CloseHourItemViewHolder) holder).getBinding());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == this.closeHourItemType) {
            MyplanMapListCloseHourItemBinding myplanMapListCloseHourItemBindingInflate = MyplanMapListCloseHourItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(myplanMapListCloseHourItemBindingInflate, "inflate(...)");
            return new CloseHourItemViewHolder(myplanMapListCloseHourItemBindingInflate);
        }
        MyplanMapListItemBinding myplanMapListItemBindingInflate = MyplanMapListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(myplanMapListItemBindingInflate, "inflate(...)");
        return new FacilityItemViewHolder(myplanMapListItemBindingInflate);
    }

    public final void updateData(List<PlanItem> dataList) {
        List<PlanItem> list = dataList;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.dataList.clear();
        this.dataList.addAll(list);
        notifyDataSetChanged();
    }
}
