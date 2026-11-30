package com.disney.wdpro.mstemplate.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004:\u00012B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0010H&¢\u0006\u0002\u0010\u001aJ\u001d\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0010H\u0016J\u001e\u0010#\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\u000e\u0010&\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0010J\u0013\u0010'\u001a\u00020(2\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0002\u0010)J\u0006\u0010*\u001a\u00020\u0011JL\u0010+\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-2\u001a\b\u0002\u0010.\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020(0\u000f2\u001a\b\u0002\u0010/\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020(0\u000fJ\u0015\u00100\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0002\u00101R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u00063"}, d2 = {"Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter;", "T", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter$BaseViewHolder;", "<init>", "()V", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "onItemClick", "Lkotlin/Function2;", "", "", "getOnItemClick", "()Lkotlin/jvm/functions/Function2;", "setOnItemClick", "(Lkotlin/jvm/functions/Function2;)V", ScanFragment.SERVICE_URL_ACTION_PARAM, "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "(Landroidx/viewbinding/ViewBinding;Ljava/lang/Object;I)V", "createBinding", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/viewbinding/ViewBinding;", "onCreateViewHolder", "viewType", "onBindViewHolder", "holder", "getItemCount", "removeItemAt", "removeItem", "", "(Ljava/lang/Object;)Z", "clearItems", "updateItemsDiff", "newItems", "", "areItemsTheSame", "areContentsTheSame", "getItem", "(I)Ljava/lang/Object;", "BaseViewHolder", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseViewBindingAdapter<T, VB extends ViewBinding> extends RecyclerView.Adapter {
    private List<T> items = new ArrayList();
    private Function2 onItemClick;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0004\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter$BaseViewHolder;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "<init>", "(Landroidx/viewbinding/ViewBinding;)V", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "Landroidx/viewbinding/ViewBinding;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BaseViewHolder<VB extends ViewBinding> extends RecyclerView.ViewHolder {
        private final VB binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseViewHolder(VB binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final VB getBinding() {
            return this.binding;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$0(BaseViewBindingAdapter baseViewBindingAdapter, Object obj, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Function2 function2 = baseViewBindingAdapter.onItemClick;
        if (function2 != null) {
            function2.invoke(obj, Integer.valueOf(i));
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void updateItemsDiff$default(BaseViewBindingAdapter baseViewBindingAdapter, List list, Function2 function2, Function2 function3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateItemsDiff");
        }
        if ((i & 2) != 0) {
            function2 = new Function2() { // from class: com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(Intrinsics.areEqual(obj2, obj3));
                }
            };
        }
        if ((i & 4) != 0) {
            function3 = new Function2() { // from class: com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(Intrinsics.areEqual(obj2, obj3));
                }
            };
        }
        baseViewBindingAdapter.updateItemsDiff(list, function2, function3);
    }

    public abstract void bind(VB binding, T item, int position);

    public final void clearItems() {
        int size = this.items.size();
        this.items.clear();
        notifyItemRangeRemoved(0, size);
    }

    public abstract VB createBinding(LayoutInflater inflater, ViewGroup parent);

    public final T getItem(int position) {
        if (position < 0 || position >= this.items.size()) {
            return null;
        }
        return this.items.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    public final List<T> getItems() {
        return this.items;
    }

    public final Function2 getOnItemClick() {
        return this.onItemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((BaseViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(BaseViewHolder<VB> holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final T t = this.items.get(position);
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseViewBindingAdapter.onBindViewHolder$lambda$0(this.f$0, t, position, view);
            }
        });
        bind(holder.getBinding(), t, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder<VB> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        return new BaseViewHolder<>(createBinding(layoutInflaterFrom, parent));
    }

    public final boolean removeItem(T item) {
        int iIndexOf = this.items.indexOf(item);
        if (iIndexOf < 0) {
            return false;
        }
        this.items.remove(iIndexOf);
        notifyItemRemoved(iIndexOf);
        return true;
    }

    public final void removeItemAt(int position) {
        if (position < 0 || position >= this.items.size()) {
            return;
        }
        this.items.remove(position);
        notifyItemRemoved(position);
    }

    public final void setItems(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setOnItemClick(Function2 function2) {
        this.onItemClick = function2;
    }

    public final void updateItemsDiff(final List<? extends T> newItems, final Function2 areItemsTheSame, final Function2 areContentsTheSame) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        Intrinsics.checkNotNullParameter(areItemsTheSame, "areItemsTheSame");
        Intrinsics.checkNotNullParameter(areContentsTheSame, "areContentsTheSame");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(this) { // from class: com.disney.wdpro.mstemplate.base.BaseViewBindingAdapter$updateItemsDiff$diffCallback$1
            final /* synthetic */ BaseViewBindingAdapter<T, VB> this$0;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                return ((Boolean) areContentsTheSame.invoke(this.this$0.getItems().get(oldItemPosition), newItems.get(newItemPosition))).booleanValue();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return ((Boolean) areItemsTheSame.invoke(this.this$0.getItems().get(oldItemPosition), newItems.get(newItemPosition))).booleanValue();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return newItems.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return this.this$0.getItems().size();
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.items.clear();
        this.items.addAll(newItems);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }
}
