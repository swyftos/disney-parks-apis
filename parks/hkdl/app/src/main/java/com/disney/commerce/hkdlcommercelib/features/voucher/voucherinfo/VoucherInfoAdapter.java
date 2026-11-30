package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceVoucherInfoItemBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B'\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R,\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R6\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoAdapter$ViewHolder;", "Lkotlin/Function1;", "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onItemChange", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoAdapter$ViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoItemDisplayModel;", "value", "itemList", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class VoucherInfoAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<VoucherInfoItemDisplayModel> itemList;
    private final Function1<Pair<String, String>, Unit> onItemChange;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemBinding;", "view", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemBinding;)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemBinding;", "getView", "()Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceVoucherInfoItemBinding;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final CommerceVoucherInfoItemBinding view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommerceVoucherInfoItemBinding commerceVoucherInfoItemBinding) {
            super(commerceVoucherInfoItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(commerceVoucherInfoItemBinding, "view");
            this.view = commerceVoucherInfoItemBinding;
        }

        public final CommerceVoucherInfoItemBinding getView() {
            return this.view;
        }
    }

    public VoucherInfoAdapter(Function1<? super Pair<String, String>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onItemChange");
        this.onItemChange = function1;
        this.itemList = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$1$0(VoucherInfoAdapter voucherInfoAdapter, VoucherInfoItemDisplayModel voucherInfoItemDisplayModel, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        voucherInfoAdapter.onItemChange.invoke(new Pair(voucherInfoItemDisplayModel.getId(), str));
        return Unit.INSTANCE;
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public final List<VoucherInfoItemDisplayModel> getItemList() {
        return this.itemList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItemList(List<VoucherInfoItemDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.itemList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final VoucherInfoItemDisplayModel voucherInfoItemDisplayModel = this.itemList.get(holder.getBindingAdapterPosition());
        CommerceVoucherInfoItemBinding view = holder.getView();
        LinearLayout linearLayout = view.voucherHeaderContainer;
        linearLayout.setImportantForAccessibility(1);
        linearLayout.setContentDescription(voucherInfoItemDisplayModel.getHeaderContentDescription());
        view.icon.setImageDrawable(ViewKt.getDrawableOrNull(view.getRoot().getContext(), voucherInfoItemDisplayModel.getIconRes()));
        view.title.setText(voucherInfoItemDisplayModel.getTitle());
        view.label.setText(voucherInfoItemDisplayModel.getLabel());
        RecyclerView recyclerView = view.checkboxRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getRoot().getContext()));
        VoucherInfoCheckboxAdapter voucherInfoCheckboxAdapter = new VoucherInfoCheckboxAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.a
            public final Object invoke(Object obj) {
                return VoucherInfoAdapter.onBindViewHolder$lambda$0$1$0(this.a, voucherInfoItemDisplayModel, (String) obj);
            }
        });
        voucherInfoCheckboxAdapter.setItemList(voucherInfoItemDisplayModel.getVoucherInfoCheckboxItemDisplayModelList());
        recyclerView.setAdapter(voucherInfoCheckboxAdapter);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommerceVoucherInfoItemBinding commerceVoucherInfoItemBindingInflate = CommerceVoucherInfoItemBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(commerceVoucherInfoItemBindingInflate, "inflate(...)");
        return new ViewHolder(commerceVoucherInfoItemBindingInflate);
    }
}
