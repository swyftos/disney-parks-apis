package com.disney.wdpro.sag.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.ItemScanandgoSectionTitleBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$StoreSectionItemViewHolder;", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$StoreSectionItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$StoreSectionItemViewHolder;Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$Model;)V", "Companion", "Model", "StoreSectionItemViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoStoreSectionDelegateAdapter implements c<StoreSectionItemViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 4203;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "title", "", "children", "<init>", "(Ljava/lang/String;I)V", "getViewType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "I", "getChildren", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 0;
        private final int children;

        @NotNull
        private final String title;

        public Model(@NotNull String str, int i) {
            Intrinsics.checkNotNullParameter(str, "title");
            this.title = str;
            this.children = i;
        }

        public final int getChildren() {
            return this.children;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 4203;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$StoreSectionItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/databinding/ItemScanandgoSectionTitleBinding;", "binding", "<init>", "(Lcom/disney/wdpro/sag/databinding/ItemScanandgoSectionTitleBinding;)V", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/common/adapter/ScanAndGoStoreSectionDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/databinding/ItemScanandgoSectionTitleBinding;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreSectionItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItemScanandgoSectionTitleBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreSectionItemViewHolder(@NotNull ItemScanandgoSectionTitleBinding itemScanandgoSectionTitleBinding) {
            super(itemScanandgoSectionTitleBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemScanandgoSectionTitleBinding, "binding");
            this.binding = itemScanandgoSectionTitleBinding;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = this.binding.topDivider;
            Intrinsics.checkNotNullExpressionValue(view, "topDivider");
            ViewExtensionsKt.makeVisibleElseGone(view, getAdapterPosition() > 0);
            TextView textView = this.binding.sectionTitle;
            textView.setText(model.getTitle());
            textView.setContentDescription(textView.getResources().getQuantityString(R.plurals.scanngo_accessibility_store_list_section, model.getChildren(), model.getTitle(), Integer.valueOf(model.getChildren())));
        }
    }

    @Inject
    public ScanAndGoStoreSectionDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public StoreSectionItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemScanandgoSectionTitleBinding itemScanandgoSectionTitleBindingInflate = ItemScanandgoSectionTitleBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemScanandgoSectionTitleBindingInflate, "inflate(...)");
        return new StoreSectionItemViewHolder(itemScanandgoSectionTitleBindingInflate);
    }

    public void onBindViewHolder(@NotNull StoreSectionItemViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
