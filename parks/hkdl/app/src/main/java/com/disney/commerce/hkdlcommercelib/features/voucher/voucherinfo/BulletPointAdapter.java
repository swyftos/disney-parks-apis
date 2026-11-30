package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import h4.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0010\u0010\u0011RN\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/BulletPointAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/BulletPointAdapter$ViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/BulletPointAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", C4Constants.LogDomain.DEFAULT, "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/BulletPointAdapter$ViewHolder;I)V", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, "value", "itemList", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BulletPointAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<Pair<String, String>> itemList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/BulletPointAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/widget/TextView;", "view", "<init>", "(Landroid/widget/TextView;)V", "Landroid/widget/TextView;", "getView", "()Landroid/widget/TextView;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final TextView view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TextView textView) {
            super(textView);
            Intrinsics.checkNotNullParameter(textView, "view");
            this.view = textView;
        }

        public final TextView getView() {
            return this.view;
        }
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    public final List<Pair<String, String>> getItemList() {
        return this.itemList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setItemList(List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.itemList = list;
        notifyDataSetChanged();
    }

    @SuppressLint({"SetTextI18n"})
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Pair<String, String> pair = this.itemList.get(holder.getBindingAdapterPosition());
        TextView view = holder.getView();
        view.setImportantForAccessibility(1);
        view.setContentDescription((CharSequence) pair.getSecond());
        view.setText(" • " + pair.getFirst());
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TextView textView = new TextView(parent.getContext());
        textView.setTextSize(0, textView.getResources().getDimension(R.dimen.font_size_14));
        textView.setTypeface(h.h(textView.getContext(), R.font.twdc_font_roman));
        textView.setTextColor(textView.getContext().getColor(j70.c.hyperion_slate_900));
        ViewHolder viewHolder = new ViewHolder(textView);
        ((RecyclerView.f0) viewHolder).itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ((RecyclerView.f0) viewHolder).itemView.setPadding(0, 0, 0, parent.getContext().getResources().getDimensionPixelOffset(R.dimen.margin_small));
        return viewHolder;
    }
}
