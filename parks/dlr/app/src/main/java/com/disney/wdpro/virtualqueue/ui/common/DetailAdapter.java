package com.disney.wdpro.virtualqueue.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.databinding.VqCommonDetailBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;)V", "DetailViewItem", "DetailViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DetailAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<DetailViewHolder, DetailViewItem> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonDetailBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonDetailBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonDetailBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetailViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonDetailBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public DetailViewHolder(@NotNull VqCommonDetailBinding vqCommonDetailBinding) {
            Intrinsics.checkNotNullParameter(vqCommonDetailBinding, "binding");
            LinearLayout root = vqCommonDetailBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonDetailBinding;
        }

        @NotNull
        public final VqCommonDetailBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public DetailViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonDetailBinding vqCommonDetailBindingInflate = VqCommonDetailBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonDetailBindingInflate, "inflate(...)");
        return new DetailViewHolder(vqCommonDetailBindingInflate);
    }

    public void onBindViewHolder(@NotNull DetailViewHolder holder, @NotNull DetailViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        handleAccessibilityUpdate(item.getTitleAccessibilityString(), holder, item);
        VqCommonDetailBinding binding = holder.getBinding();
        binding.vqConflictHeaderText.setVisibility(!StringsKt.isBlank(item.getTitleString()) ? 0 : 8);
        binding.vqConflictHeaderText.setText(item.getTitleString());
        binding.vqConflictDetailText.setVisibility(!StringsKt.isBlank(item.getDetailString()) ? 0 : 8);
        binding.vqConflictDetailText.setText(item.getDetailString());
        binding.vqConflictHeaderTopLine.setVisibility(item.getShowTopLine() ? 0 : 8);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/DetailAdapter$DetailViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "viewType", "", "titleString", "", "detailString", "titleAccessibilityString", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleString", "()Ljava/lang/String;", "setTitleString", "(Ljava/lang/String;)V", "getDetailString", "getTitleAccessibilityString", "showTopLine", "", "getShowTopLine", "()Z", "setShowTopLine", "(Z)V", "getViewType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetailViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private final String detailString;
        private boolean showTopLine;

        @NotNull
        private final String titleAccessibilityString;

        @NotNull
        private String titleString;
        private final int viewType;

        public DetailViewItem(int i, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "titleString");
            Intrinsics.checkNotNullParameter(str2, "detailString");
            Intrinsics.checkNotNullParameter(str3, "titleAccessibilityString");
            this.viewType = i;
            this.titleString = str;
            this.detailString = str2;
            this.titleAccessibilityString = str3;
        }

        @NotNull
        public final String getDetailString() {
            return this.detailString;
        }

        public final boolean getShowTopLine() {
            return this.showTopLine;
        }

        @NotNull
        public final String getTitleAccessibilityString() {
            return this.titleAccessibilityString;
        }

        @NotNull
        public final String getTitleString() {
            return this.titleString;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return this.viewType;
        }

        public final void setShowTopLine(boolean z) {
            this.showTopLine = z;
        }

        public final void setTitleString(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.titleString = str;
        }

        public /* synthetic */ DetailViewItem(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3);
        }
    }
}
