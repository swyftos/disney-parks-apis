package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceProductInformationSummaryItemBinding;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.dpep_database.DpepDatabasePlugin;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter$ViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter$ViewHolder;", "holder", "position", C4Constants.LogDomain.DEFAULT, "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter$ViewHolder;I)V", "getItemCount", "()I", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;", "value", "summaryItemList", "Ljava/util/List;", "getSummaryItemList", "()Ljava/util/List;", "setSummaryItemList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductInformationSummaryItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,89:1\n257#2,2:90\n257#2,2:92\n257#2,2:94\n257#2,2:96\n257#2,2:98\n257#2,2:100\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter\n*L\n48#1:90,2\n56#1:92,2\n62#1:94,2\n68#1:96,2\n74#1:98,2\n80#1:100,2\n*E\n"})
public final class ProductInformationSummaryItemAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<ProductInformationSummaryItemDisplayModel> summaryItemList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductInformationSummaryItemBinding;", "binding", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductInformationSummaryItemBinding;)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductInformationSummaryItemBinding;", "getBinding", "()Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceProductInformationSummaryItemBinding;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final CommerceProductInformationSummaryItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommerceProductInformationSummaryItemBinding commerceProductInformationSummaryItemBinding) {
            super(commerceProductInformationSummaryItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(commerceProductInformationSummaryItemBinding, "binding");
            this.binding = commerceProductInformationSummaryItemBinding;
        }

        public final CommerceProductInformationSummaryItemBinding getBinding() {
            return this.binding;
        }
    }

    public int getItemCount() {
        return this.summaryItemList.size();
    }

    public final List<ProductInformationSummaryItemDisplayModel> getSummaryItemList() {
        return this.summaryItemList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setSummaryItemList(List<ProductInformationSummaryItemDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.summaryItemList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ProductInformationSummaryItemDisplayModel productInformationSummaryItemDisplayModel = this.summaryItemList.get(position);
        CommerceProductInformationSummaryItemBinding binding = holder.getBinding();
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(position)));
        CardView cardView = binding.imageContainer;
        Intrinsics.checkNotNullExpressionValue(cardView, "imageContainer");
        cardView.setVisibility(productInformationSummaryItemDisplayModel.getImageUrl() != null ? 0 : 8);
        String imageUrl = productInformationSummaryItemDisplayModel.getImageUrl();
        if (imageUrl != null) {
            ImageView imageView = binding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            v80.k.b(imageUrl, imageView, (Integer) null, 4, (Object) null);
        }
        binding.imageView.setContentDescription(ViewXKt.applyValue(AutomationID.GENERAL_CON_SHOW_TIME_CON_SHOW_ITEM_NUM_OF_ITEM_IMG_SHOW, mapMapOf));
        TextView textView = binding.header;
        Intrinsics.checkNotNullExpressionValue(textView, DpepDatabasePlugin.HEADER_PROPERTY);
        textView.setVisibility(productInformationSummaryItemDisplayModel.getHeader() != null ? 0 : 8);
        binding.header.setText(productInformationSummaryItemDisplayModel.getHeader());
        binding.header.setContentDescription(ViewXKt.applyValue(AutomationID.GENERAL_CON_SHOW_TIME_CON_SHOW_ITEM_NUM_OF_ITEM_LBL_AREA, mapMapOf));
        TextView textView2 = binding.title;
        Intrinsics.checkNotNullExpressionValue(textView2, "title");
        textView2.setVisibility(productInformationSummaryItemDisplayModel.getTitle() != null ? 0 : 8);
        binding.title.setText(productInformationSummaryItemDisplayModel.getTitle());
        binding.title.setContentDescription(ViewXKt.applyValue(AutomationID.GENERAL_CON_SHOW_TIME_CON_SHOW_ITEM_NUM_OF_ITEM_LBL_NAME, mapMapOf));
        TextView textView3 = binding.subtitle;
        Intrinsics.checkNotNullExpressionValue(textView3, "subtitle");
        textView3.setVisibility(productInformationSummaryItemDisplayModel.getSubtitle() != null ? 0 : 8);
        binding.subtitle.setText(productInformationSummaryItemDisplayModel.getSubtitle());
        binding.subtitle.setContentDescription(ViewXKt.applyValue(AutomationID.GENERAL_CON_SHOW_TIME_CON_SHOW_ITEM_NUM_OF_ITEM_LBL_DURATION, mapMapOf));
        TextView textView4 = binding.informationTitle;
        Intrinsics.checkNotNullExpressionValue(textView4, "informationTitle");
        textView4.setVisibility(productInformationSummaryItemDisplayModel.getInformationTitle() != null ? 0 : 8);
        binding.informationTitle.setText(productInformationSummaryItemDisplayModel.getInformationTitle());
        binding.informationTitle.setContentDescription(ViewXKt.applyValue(AutomationID.GENERAL_CON_SHOW_TIME_CON_SHOW_ITEM_NUM_OF_ITEM_LBL_TIMESLOT_TITLE, mapMapOf));
        TextView textView5 = binding.informationContent;
        Intrinsics.checkNotNullExpressionValue(textView5, "informationContent");
        textView5.setVisibility(productInformationSummaryItemDisplayModel.getInformationContent() != null ? 0 : 8);
        binding.informationContent.setText(productInformationSummaryItemDisplayModel.getInformationContent());
        binding.informationContent.setContentDescription(ViewXKt.applyValue(AutomationID.GENERAL_CON_SHOW_TIME_CON_SHOW_ITEM_NUM_OF_ITEM_LBL_TIMESLOTS, mapMapOf));
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommerceProductInformationSummaryItemBinding commerceProductInformationSummaryItemBindingInflate = CommerceProductInformationSummaryItemBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(commerceProductInformationSummaryItemBindingInflate, "inflate(...)");
        return new ViewHolder(commerceProductInformationSummaryItemBindingInflate);
    }
}
