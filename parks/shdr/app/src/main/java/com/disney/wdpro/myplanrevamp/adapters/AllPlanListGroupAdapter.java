package com.disney.wdpro.myplanrevamp.adapters;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.myplanrevamp.databinding.AllPlanGroupFootLayoutBinding;
import com.disney.wdpro.myplanrevamp.databinding.AllPlanGroupHeaderLayoutBinding;
import com.disney.wdpro.myplanrevamp.databinding.AllPlanGroupItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.GroupPlans;
import com.disney.wdpro.myplanrevamp.model.Plans;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004!\"#$B=\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018H\u0016J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0018H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "groupPlans", "", "Lcom/disney/wdpro/myplanrevamp/model/GroupPlans;", "leftDecoration", "", "rightDecoration", "linkIcon", "disclaimerFirstLine", "disclaimerSecondLine", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onItemClick", "Lkotlin/Function1;", "Lcom/disney/wdpro/myplanrevamp/model/Plans;", "", "displayList", "", "", "setOnItemClickListener", "listener", "getItemCount", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemViewType", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onBindViewHolder", "holder", "Companion", "GroupHeaderViewHolder", "GroupItemViewHolder", "GroupFootViewHolder", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AllPlanListGroupAdapter extends RecyclerView.Adapter {
    public static final int TYPE_FOOT_ITEM = 2;
    public static final int TYPE_GROUP_HEADER = 0;
    public static final int TYPE_GROUP_ITEM = 1;
    private final String disclaimerFirstLine;
    private final String disclaimerSecondLine;
    private List<Object> displayList;
    private final List<GroupPlans> groupPlans;
    private final String leftDecoration;
    private final String linkIcon;
    private Function1 onItemClick;
    private final String rightDecoration;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter$GroupFootViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupFootLayoutBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupFootLayoutBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupFootLayoutBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "disclaimerFirstLine", "", "disclaimerSecondLine", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class GroupFootViewHolder extends RecyclerView.ViewHolder {
        private final AllPlanGroupFootLayoutBinding binding;
        final /* synthetic */ AllPlanListGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupFootViewHolder(AllPlanListGroupAdapter allPlanListGroupAdapter, AllPlanGroupFootLayoutBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = allPlanListGroupAdapter;
            this.binding = itemBinding;
        }

        public final void bind(String disclaimerFirstLine, String disclaimerSecondLine) {
            Intrinsics.checkNotNullParameter(disclaimerFirstLine, "disclaimerFirstLine");
            Intrinsics.checkNotNullParameter(disclaimerSecondLine, "disclaimerSecondLine");
            this.binding.hasListFirstTipTv.setText(disclaimerFirstLine);
            this.binding.hasListSecondTipTv.setText(disclaimerSecondLine);
        }

        public final AllPlanGroupFootLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter$GroupHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupHeaderLayoutBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupHeaderLayoutBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupHeaderLayoutBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "groupTitle", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class GroupHeaderViewHolder extends RecyclerView.ViewHolder {
        private final AllPlanGroupHeaderLayoutBinding binding;
        final /* synthetic */ AllPlanListGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupHeaderViewHolder(AllPlanListGroupAdapter allPlanListGroupAdapter, AllPlanGroupHeaderLayoutBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = allPlanListGroupAdapter;
            this.binding = itemBinding;
        }

        public final void bind(String groupTitle) {
            Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
            if (!TextUtils.isEmpty(this.this$0.leftDecoration)) {
                Glide.with(this.binding.getRoot().getContext()).load(this.this$0.leftDecoration).into(this.binding.leftDecorationIv);
            }
            if (!TextUtils.isEmpty(this.this$0.rightDecoration)) {
                Glide.with(this.binding.getRoot().getContext()).load(this.this$0.rightDecoration).into(this.binding.rightDecorationIv);
            }
            this.binding.groupTitleTv.setText(groupTitle);
        }

        public final AllPlanGroupHeaderLayoutBinding getBinding() {
            return this.binding;
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter$GroupItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupItemLayoutBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/AllPlanListGroupAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupItemLayoutBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/AllPlanGroupItemLayoutBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "plan", "Lcom/disney/wdpro/myplanrevamp/model/Plans;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class GroupItemViewHolder extends RecyclerView.ViewHolder {
        private final AllPlanGroupItemLayoutBinding binding;
        final /* synthetic */ AllPlanListGroupAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupItemViewHolder(AllPlanListGroupAdapter allPlanListGroupAdapter, AllPlanGroupItemLayoutBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = allPlanListGroupAdapter;
            this.binding = itemBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$0(AllPlanListGroupAdapter allPlanListGroupAdapter, Plans plans, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Function1 function1 = allPlanListGroupAdapter.onItemClick;
            if (function1 != null) {
                function1.invoke(plans);
            }
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        public final void bind(final Plans plan) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            LinearLayout root = this.binding.getRoot();
            final AllPlanListGroupAdapter allPlanListGroupAdapter = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.AllPlanListGroupAdapter$GroupItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllPlanListGroupAdapter.GroupItemViewHolder.bind$lambda$0(allPlanListGroupAdapter, plan, view);
                }
            });
            this.binding.planDateTv.setText(plan.getPlanDateText());
            if (TextUtils.isEmpty(plan.getItemQuantityDescription())) {
                this.binding.verticalLineTv.setVisibility(8);
                this.binding.itemQuantityDescriptionTv.setVisibility(8);
            } else {
                this.binding.verticalLineTv.setVisibility(0);
                this.binding.itemQuantityDescriptionTv.setVisibility(0);
                this.binding.itemQuantityDescriptionTv.setText(plan.getItemQuantityDescription());
            }
            this.binding.planNameTv.setText(plan.getPlanName());
            if (TextUtils.isEmpty(this.this$0.linkIcon)) {
                return;
            }
            Glide.with(this.binding.getRoot().getContext()).load(this.this$0.linkIcon).into(this.binding.rightArrowIv);
        }

        public final AllPlanGroupItemLayoutBinding getBinding() {
            return this.binding;
        }
    }

    public AllPlanListGroupAdapter(List<GroupPlans> groupPlans, String leftDecoration, String rightDecoration, String linkIcon, String disclaimerFirstLine, String disclaimerSecondLine) {
        Intrinsics.checkNotNullParameter(groupPlans, "groupPlans");
        Intrinsics.checkNotNullParameter(leftDecoration, "leftDecoration");
        Intrinsics.checkNotNullParameter(rightDecoration, "rightDecoration");
        Intrinsics.checkNotNullParameter(linkIcon, "linkIcon");
        Intrinsics.checkNotNullParameter(disclaimerFirstLine, "disclaimerFirstLine");
        Intrinsics.checkNotNullParameter(disclaimerSecondLine, "disclaimerSecondLine");
        this.groupPlans = groupPlans;
        this.leftDecoration = leftDecoration;
        this.rightDecoration = rightDecoration;
        this.linkIcon = linkIcon;
        this.disclaimerFirstLine = disclaimerFirstLine;
        this.disclaimerSecondLine = disclaimerSecondLine;
        ArrayList arrayList = new ArrayList();
        for (GroupPlans groupPlans2 : groupPlans) {
            String groupTitle = groupPlans2.getGroupTitle();
            Intrinsics.checkNotNull(groupTitle);
            arrayList.add(groupTitle);
            List<Plans> plans = groupPlans2.getPlans();
            Intrinsics.checkNotNull(plans);
            arrayList.addAll(plans);
        }
        this.displayList = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.displayList.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == this.displayList.size()) {
            return 2;
        }
        Object obj = this.displayList.get(position);
        if (obj instanceof String) {
            return 0;
        }
        if (obj instanceof Plans) {
            return 1;
        }
        throw new IllegalArgumentException("Unknown viewType");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof GroupHeaderViewHolder) {
            Object obj = this.displayList.get(position);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            ((GroupHeaderViewHolder) holder).bind((String) obj);
        } else if (holder instanceof GroupItemViewHolder) {
            Object obj2 = this.displayList.get(position);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.model.Plans");
            ((GroupItemViewHolder) holder).bind((Plans) obj2);
        } else if (holder instanceof GroupFootViewHolder) {
            ((GroupFootViewHolder) holder).bind(this.disclaimerFirstLine, this.disclaimerSecondLine);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            AllPlanGroupHeaderLayoutBinding allPlanGroupHeaderLayoutBindingInflate = AllPlanGroupHeaderLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(allPlanGroupHeaderLayoutBindingInflate, "inflate(...)");
            return new GroupHeaderViewHolder(this, allPlanGroupHeaderLayoutBindingInflate);
        }
        if (viewType == 1) {
            AllPlanGroupItemLayoutBinding allPlanGroupItemLayoutBindingInflate = AllPlanGroupItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(allPlanGroupItemLayoutBindingInflate, "inflate(...)");
            return new GroupItemViewHolder(this, allPlanGroupItemLayoutBindingInflate);
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("Unknown holder");
        }
        AllPlanGroupFootLayoutBinding allPlanGroupFootLayoutBindingInflate = AllPlanGroupFootLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(allPlanGroupFootLayoutBindingInflate, "inflate(...)");
        return new GroupFootViewHolder(this, allPlanGroupFootLayoutBindingInflate);
    }

    public final void setOnItemClickListener(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClick = listener;
    }
}
