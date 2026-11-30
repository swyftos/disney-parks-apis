package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.CellTemplateDetailTodoListItemBinding;
import com.disney.wdpro.myplanrevamp.model.SectionItems;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u0019B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0013H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/TemplateDetailTodoListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/myplanrevamp/model/SectionItems;", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "clickListener", "Lcom/disney/wdpro/myplanrevamp/adapters/TemplateDetailTodoListAdapter$OnClickLister;", "setOnClickListener", "", "listener", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "OnClickLister", "TemplateDetailTodoListHolder", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateDetailTodoListAdapter extends RecyclerView.Adapter {
    private OnClickLister clickListener;
    private Context context;
    private final List<SectionItems> items;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/TemplateDetailTodoListAdapter$OnClickLister;", "", "onItemClick", "", "facilityId", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnClickLister {
        void onItemClick(String facilityId);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/TemplateDetailTodoListAdapter$TemplateDetailTodoListHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/CellTemplateDetailTodoListItemBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/TemplateDetailTodoListAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/CellTemplateDetailTodoListItemBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/CellTemplateDetailTodoListItemBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/myplanrevamp/model/SectionItems;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class TemplateDetailTodoListHolder extends RecyclerView.ViewHolder {
        private final CellTemplateDetailTodoListItemBinding binding;
        final /* synthetic */ TemplateDetailTodoListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TemplateDetailTodoListHolder(TemplateDetailTodoListAdapter templateDetailTodoListAdapter, CellTemplateDetailTodoListItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = templateDetailTodoListAdapter;
            this.binding = itemBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(TemplateDetailTodoListAdapter templateDetailTodoListAdapter, SectionItems sectionItems) {
            OnClickLister onClickLister = templateDetailTodoListAdapter.clickListener;
            if (onClickLister != null) {
                String facilityId = sectionItems.getFacilityId();
                Intrinsics.checkNotNull(facilityId);
                onClickLister.onItemClick(facilityId);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(TemplateDetailTodoListHolder templateDetailTodoListHolder, SectionItems sectionItems) {
            try {
                templateDetailTodoListHolder.binding.reminderTv.setText(ViewUtils.INSTANCE.buildHtmlDescription(sectionItems.getReminder()));
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
        }

        public final void bind(final SectionItems item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            LinearLayout root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final TemplateDetailTodoListAdapter templateDetailTodoListAdapter = this.this$0;
            ViewExtensionKt.setDebouncedOnClickListener$default(root, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.adapters.TemplateDetailTodoListAdapter$TemplateDetailTodoListHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return TemplateDetailTodoListAdapter.TemplateDetailTodoListHolder.bind$lambda$0(templateDetailTodoListAdapter, item);
                }
            }, 1, null);
            if (this.this$0.items.size() == 1) {
                this.binding.upLine.setVisibility(4);
                this.binding.downLine.setVisibility(4);
            } else if (position == 0) {
                this.binding.upLine.setVisibility(4);
            } else if (position == this.this$0.items.size() - 1) {
                this.binding.downLine.setVisibility(4);
            } else {
                this.binding.upLine.setVisibility(0);
                this.binding.downLine.setVisibility(0);
            }
            this.binding.indexTv.setText(String.valueOf(position + 1));
            this.binding.nameTv.setText(item.getFacilityName());
            Glide.with(this.this$0.context).load(item.getFacilityImage()).placeholder(R.drawable.default_todo_list_icon).error(com.disney.wdpro.support.R.drawable.image_mulan_placeholder_error).into(this.binding.imageIv);
            MaterialTextView materialTextView = this.binding.tagTv;
            String facilityTag = item.getFacilityTag();
            materialTextView.setVisibility((facilityTag == null || facilityTag.length() == 0) ? 8 : 0);
            this.binding.tagTv.setText(item.getFacilityTag());
            String reminder = item.getReminder();
            if (reminder == null || reminder.length() == 0) {
                this.binding.reminderFl.setVisibility(8);
                return;
            }
            this.binding.reminderFl.setVisibility(0);
            this.binding.reminderTv.post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.adapters.TemplateDetailTodoListAdapter$TemplateDetailTodoListHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateDetailTodoListAdapter.TemplateDetailTodoListHolder.bind$lambda$1(this.f$0, item);
                }
            });
            if (TextUtils.isEmpty(item.getReminderBackgroundImage())) {
                this.binding.reminderBgIv.setVisibility(8);
            } else {
                this.binding.reminderBgIv.setVisibility(0);
                Intrinsics.checkNotNull(Glide.with(this.this$0.context).load(item.getReminderBackgroundImage()).into(this.binding.reminderBgIv));
            }
        }

        public final CellTemplateDetailTodoListItemBinding getBinding() {
            return this.binding;
        }
    }

    public TemplateDetailTodoListAdapter(Context context, List<SectionItems> items) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof TemplateDetailTodoListHolder) {
            ((TemplateDetailTodoListHolder) holder).bind(this.items.get(position), position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CellTemplateDetailTodoListItemBinding cellTemplateDetailTodoListItemBindingInflate = CellTemplateDetailTodoListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(cellTemplateDetailTodoListItemBindingInflate, "inflate(...)");
        return new TemplateDetailTodoListHolder(this, cellTemplateDetailTodoListItemBindingInflate);
    }

    public final void setOnClickListener(OnClickLister listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListener = listener;
    }
}
