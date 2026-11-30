package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter$ViewHolder;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onItemChange", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter$ViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxItemDisplayModel;", "value", "itemList", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherInfoCheckboxAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherInfoCheckboxAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,61:1\n257#2,2:62\n*S KotlinDebug\n*F\n+ 1 VoucherInfoCheckboxAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter\n*L\n58#1:62,2\n*E\n"})
public final class VoucherInfoCheckboxAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<VoucherInfoCheckboxItemDisplayModel> itemList;
    private final Function1<String, Unit> onItemChange;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherCheckboxItemView;", "view", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherCheckboxItemView;)V", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherCheckboxItemView;", "getView", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherCheckboxItemView;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final VoucherCheckboxItemView view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(VoucherCheckboxItemView voucherCheckboxItemView) {
            super(voucherCheckboxItemView);
            Intrinsics.checkNotNullParameter(voucherCheckboxItemView, "view");
            this.view = voucherCheckboxItemView;
        }

        public final VoucherCheckboxItemView getView() {
            return this.view;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoucherInfoCheckboxAdapter(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onItemChange");
        this.onItemChange = function1;
        this.itemList = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0$0(VoucherCheckboxItemView voucherCheckboxItemView, VoucherInfoCheckboxAdapter voucherInfoCheckboxAdapter, VoucherInfoCheckboxItemDisplayModel voucherInfoCheckboxItemDisplayModel, View view) {
        voucherCheckboxItemView.setChecked(!voucherCheckboxItemView.getIsChecked());
        voucherInfoCheckboxAdapter.onItemChange.invoke(voucherInfoCheckboxItemDisplayModel.getId());
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public final List<VoucherInfoCheckboxItemDisplayModel> getItemList() {
        return this.itemList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItemList(List<VoucherInfoCheckboxItemDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.itemList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final VoucherInfoCheckboxItemDisplayModel voucherInfoCheckboxItemDisplayModel = this.itemList.get(holder.getBindingAdapterPosition());
        final VoucherCheckboxItemView view = holder.getView();
        view.setChecked(voucherInfoCheckboxItemDisplayModel.getDefaultSelected());
        LinearLayout linearLayout = view.getBinding().container;
        linearLayout.setImportantForAccessibility(1);
        linearLayout.setContentDescription(voucherInfoCheckboxItemDisplayModel.getContainerContentDescription());
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VoucherInfoCheckboxAdapter.onBindViewHolder$lambda$0$0$0(view, this, voucherInfoCheckboxItemDisplayModel, view2);
            }
        });
        View view2 = view.getBinding().checkbox;
        view2.setImportantForAccessibility(1);
        view2.setContentDescription(voucherInfoCheckboxItemDisplayModel.getCheckboxContentDescription());
        TextView textView = view.getBinding().title;
        textView.setImportantForAccessibility(1);
        textView.setContentDescription(voucherInfoCheckboxItemDisplayModel.getTitleContentDescription());
        textView.setText(voucherInfoCheckboxItemDisplayModel.getTitle());
        TextView textView2 = view.getBinding().subtitle;
        textView2.setImportantForAccessibility(1);
        textView2.setContentDescription(voucherInfoCheckboxItemDisplayModel.getSubtitleContentDescription());
        textView2.setText(voucherInfoCheckboxItemDisplayModel.getSubtitle());
        View view3 = view.getBinding().divider;
        Intrinsics.checkNotNullExpressionValue(view3, "divider");
        view3.setVisibility(this.itemList.indexOf(voucherInfoCheckboxItemDisplayModel) != this.itemList.size() - 1 ? 0 : 8);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewHolder viewHolder = new ViewHolder(new VoucherCheckboxItemView(context, null, 0, 6, null));
        ((RecyclerView.f0) viewHolder).itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return viewHolder;
    }
}
