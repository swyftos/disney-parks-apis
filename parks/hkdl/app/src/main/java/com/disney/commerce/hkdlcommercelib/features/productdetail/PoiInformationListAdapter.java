package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommercePackageItemsBinding;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter$ViewHolder;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onClickItem", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter$ViewHolder;I)V", "getItemCount", "()I", "Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationContainerDisplayModel;", "value", "poiInformationContainerDisplayModelList", "Ljava/util/List;", "getPoiInformationContainerDisplayModelList", "()Ljava/util/List;", "setPoiInformationContainerDisplayModelList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPoiInformationListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiInformationListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,65:1\n257#2,2:66\n257#2,2:68\n*S KotlinDebug\n*F\n+ 1 PoiInformationListAdapter.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter\n*L\n37#1:66,2\n41#1:68,2\n*E\n"})
public final class PoiInformationListAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private final Function1<String, Unit> onClickItem;
    private List<PoiInformationContainerDisplayModel> poiInformationContainerDisplayModelList;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemsBinding;", "binding", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemsBinding;)V", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemsBinding;", "getBinding", "()Lcom/disney/commerce/hkdlcommercelib/databinding/CommercePackageItemsBinding;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final CommercePackageItemsBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CommercePackageItemsBinding commercePackageItemsBinding) {
            super(commercePackageItemsBinding.getRoot());
            Intrinsics.checkNotNullParameter(commercePackageItemsBinding, "binding");
            this.binding = commercePackageItemsBinding;
        }

        public final CommercePackageItemsBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiInformationListAdapter(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onClickItem");
        this.onClickItem = function1;
        this.poiInformationContainerDisplayModelList = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(PoiInformationListAdapter poiInformationListAdapter, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        poiInformationListAdapter.onClickItem.invoke(str);
        return Unit.INSTANCE;
    }

    public int getItemCount() {
        return this.poiInformationContainerDisplayModelList.size();
    }

    public final List<PoiInformationContainerDisplayModel> getPoiInformationContainerDisplayModelList() {
        return this.poiInformationContainerDisplayModelList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setPoiInformationContainerDisplayModelList(List<PoiInformationContainerDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.poiInformationContainerDisplayModelList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PoiInformationContainerDisplayModel poiInformationContainerDisplayModel = this.poiInformationContainerDisplayModelList.get(position);
        CommercePackageItemsBinding binding = holder.getBinding();
        TextView textView = binding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
        textView.setVisibility(poiInformationContainerDisplayModel.getHeader() != null ? 0 : 8);
        binding.tvTitle.setText(poiInformationContainerDisplayModel.getHeader());
        binding.tvTitle.setContentDescription(poiInformationContainerDisplayModel.getHeaderContentDescription());
        RecyclerView recyclerView = binding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        List<PoiInformationDisplayModel> poiInformationDisplayModelList = poiInformationContainerDisplayModel.getPoiInformationDisplayModelList();
        recyclerView.setVisibility(poiInformationDisplayModelList == null || poiInformationDisplayModelList.isEmpty() ? 8 : 0);
        RecyclerView recyclerView2 = binding.recyclerView;
        PoiInformationItemAdapter poiInformationItemAdapter = new PoiInformationItemAdapter(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.b
            public final Object invoke(Object obj) {
                return PoiInformationListAdapter.onBindViewHolder$lambda$0$0(this.a, (String) obj);
            }
        });
        List<PoiInformationDisplayModel> poiInformationDisplayModelList2 = poiInformationContainerDisplayModel.getPoiInformationDisplayModelList();
        if (poiInformationDisplayModelList2 != null) {
            poiInformationItemAdapter.setPoiInformationDisplayModelList(poiInformationDisplayModelList2);
        }
        recyclerView2.setAdapter(poiInformationItemAdapter);
        RecyclerView recyclerView3 = binding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView3, "recyclerView");
        ViewKt.replaceItemDecorations(recyclerView3, new MarginDecoration(0, 0, binding.getRoot().getResources().getDimensionPixelSize(j70.d.margin_normal), 0, 11, null));
        binding.recyclerView.setContentDescription(poiInformationContainerDisplayModel.getSliderContentDescription());
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommercePackageItemsBinding commercePackageItemsBindingInflate = CommercePackageItemsBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(commercePackageItemsBindingInflate, "inflate(...)");
        return new ViewHolder(commercePackageItemsBindingInflate);
    }
}
