package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommercePackageItemBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter$ViewHolder;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onClickItem", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter$ViewHolder;I)V", "getItemCount", "()I", "Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationDisplayModel;", "value", "poiInformationDisplayModelList", "Ljava/util/List;", "getPoiInformationDisplayModelList", "()Ljava/util/List;", "setPoiInformationDisplayModelList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPoiInformationItemAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiInformationItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,56:1\n257#2,2:57\n*S KotlinDebug\n*F\n+ 1 PoiInformationItemAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter\n*L\n47#1:57,2\n*E\n"})
public final class PoiInformationItemAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private final Function1<String, Unit> onClickItem;
    private List<PoiInformationDisplayModel> poiInformationDisplayModelList;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemBinding;", "binding", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemBinding;)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemBinding;", "getBinding", "()Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemBinding;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final CommercePackageItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommercePackageItemBinding commercePackageItemBinding) {
            super(commercePackageItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(commercePackageItemBinding, "binding");
            this.binding = commercePackageItemBinding;
        }

        public final CommercePackageItemBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiInformationItemAdapter(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onClickItem");
        this.onClickItem = function1;
        this.poiInformationDisplayModelList = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(PoiInformationItemAdapter poiInformationItemAdapter, PoiInformationDisplayModel poiInformationDisplayModel, View view) {
        poiInformationItemAdapter.onClickItem.invoke(poiInformationDisplayModel.getId());
    }

    public int getItemCount() {
        return this.poiInformationDisplayModelList.size();
    }

    public final List<PoiInformationDisplayModel> getPoiInformationDisplayModelList() {
        return this.poiInformationDisplayModelList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setPoiInformationDisplayModelList(List<PoiInformationDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.poiInformationDisplayModelList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final PoiInformationDisplayModel poiInformationDisplayModel = this.poiInformationDisplayModelList.get(position);
        CommercePackageItemBinding binding = holder.getBinding();
        binding.container.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PoiInformationItemAdapter.onBindViewHolder$lambda$0$0(this.a, poiInformationDisplayModel, view);
            }
        });
        String strValueOf = String.valueOf(poiInformationDisplayModel.getImageUrl());
        ImageView imageView = binding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        v80.k.b(strValueOf, imageView, (Integer) null, 4, (Object) null);
        binding.imageView.setContentDescription(poiInformationDisplayModel.getImageViewContentDescription());
        binding.tvLocation.setText(poiInformationDisplayModel.getTitle());
        binding.tvLocation.setContentDescription(poiInformationDisplayModel.getTvLocationTextViewContentDescription());
        binding.tvTitle.setText(poiInformationDisplayModel.getName());
        binding.tvTitle.setContentDescription(poiInformationDisplayModel.getTvTitleTextViewContentDescription());
        TextView textView = binding.tvDurations;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDurations");
        textView.setVisibility(poiInformationDisplayModel.getSubtitle() != null ? 0 : 8);
        binding.tvDurations.setText(poiInformationDisplayModel.getSubtitle());
        binding.tvDurations.setContentDescription(poiInformationDisplayModel.getTvDurationsTextViewContentDescription());
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommercePackageItemBinding commercePackageItemBindingInflate = CommercePackageItemBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(commercePackageItemBindingInflate, "inflate(...)");
        return new ViewHolder(commercePackageItemBindingInflate);
    }
}
