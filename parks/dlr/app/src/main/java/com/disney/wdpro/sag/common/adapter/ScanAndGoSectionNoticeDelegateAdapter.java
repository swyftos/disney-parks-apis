package com.disney.wdpro.sag.common.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.databinding.ItemScanngoPastOrderNoticeBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$StoreSectionItemViewHolder;", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$Model;", "<init>", "()V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$StoreSectionItemViewHolder;Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$Model;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$StoreSectionItemViewHolder;", "Companion", "Model", "StoreSectionItemViewHolder", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoSectionNoticeDelegateAdapter implements c<StoreSectionItemViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 4206;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "notice", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getNotice", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Model implements g {
        public static final int $stable = 0;

        @Nullable
        private final String notice;

        public Model(@Nullable String str) {
            this.notice = str;
        }

        @Nullable
        public final String getNotice() {
            return this.notice;
        }

        public int getViewType() {
            return 4206;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$StoreSectionItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/databinding/ItemScanngoPastOrderNoticeBinding;", "binding", "<init>", "(Lcom/disney/wdpro/sag/databinding/ItemScanngoPastOrderNoticeBinding;)V", "Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/sag/common/adapter/ScanAndGoSectionNoticeDelegateAdapter$Model;)V", "Lcom/disney/wdpro/sag/databinding/ItemScanngoPastOrderNoticeBinding;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class StoreSectionItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItemScanngoPastOrderNoticeBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreSectionItemViewHolder(@NotNull ItemScanngoPastOrderNoticeBinding itemScanngoPastOrderNoticeBinding) {
            super(itemScanngoPastOrderNoticeBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemScanngoPastOrderNoticeBinding, "binding");
            this.binding = itemScanngoPastOrderNoticeBinding;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            String notice = model.getNotice();
            if (notice == null || StringsKt.isBlank(notice)) {
                return;
            }
            this.binding.notice.setText(y.l(model.getNotice()));
        }
    }

    @Inject
    public ScanAndGoSectionNoticeDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public StoreSectionItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemScanngoPastOrderNoticeBinding itemScanngoPastOrderNoticeBindingInflate = ItemScanngoPastOrderNoticeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemScanngoPastOrderNoticeBindingInflate, "inflate(...)");
        return new StoreSectionItemViewHolder(itemScanngoPastOrderNoticeBindingInflate);
    }

    public void onBindViewHolder(@NotNull StoreSectionItemViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item);
    }
}
