package com.disney.wdpro.virtualqueue.ui.select_queue;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.virtualqueue.databinding.VqSelectQueueCategoryHeaderBinding;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleAdapter;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u001c\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/sticky_headers/ViewTypeStickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$CategoryHeaderViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$SelectQueueCategoryHeaderViewItem;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "onBindStickyHeaderViewHolder", "type", "SelectQueueCategoryHeaderViewItem", "CategoryHeaderViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SelectQueueCategoryHeaderAdapter extends AccessibleAdapter implements ViewTypeStickyHeaderDelegateAdapter<CategoryHeaderViewHolder, SelectQueueCategoryHeaderViewItem> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$CategoryHeaderViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueCategoryHeaderBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueCategoryHeaderBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueCategoryHeaderBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CategoryHeaderViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqSelectQueueCategoryHeaderBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public CategoryHeaderViewHolder(@NotNull VqSelectQueueCategoryHeaderBinding vqSelectQueueCategoryHeaderBinding) {
            Intrinsics.checkNotNullParameter(vqSelectQueueCategoryHeaderBinding, "binding");
            LinearLayout root = vqSelectQueueCategoryHeaderBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqSelectQueueCategoryHeaderBinding;
        }

        @NotNull
        public final VqSelectQueueCategoryHeaderBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$SelectQueueCategoryHeaderViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "viewType", "", "headerString", "", "<init>", "(ILjava/lang/String;)V", "getHeaderString$virtual_queue_lib_release", "()Ljava/lang/String;", "setHeaderString$virtual_queue_lib_release", "(Ljava/lang/String;)V", "hideHeaderText", "", "getHideHeaderText", "()Z", "setHideHeaderText", "(Z)V", "getViewType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectQueueCategoryHeaderViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private String headerString;
        private boolean hideHeaderText;
        private final int viewType;

        public SelectQueueCategoryHeaderViewItem(int i, @NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "headerString");
            this.viewType = i;
            this.headerString = str;
        }

        @NotNull
        /* JADX INFO: renamed from: getHeaderString$virtual_queue_lib_release, reason: from getter */
        public final String getHeaderString() {
            return this.headerString;
        }

        public final boolean getHideHeaderText() {
            return this.hideHeaderText;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return this.viewType;
        }

        public final void setHeaderString$virtual_queue_lib_release(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.headerString = str;
        }

        public final void setHideHeaderText(boolean z) {
            this.hideHeaderText = z;
        }
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(@Nullable CategoryHeaderViewHolder holder, @Nullable SelectQueueCategoryHeaderViewItem type) {
        if (holder == null || type == null) {
            return;
        }
        onBindViewHolder(holder, type);
        holder.setAnimate(false);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    @NotNull
    public CategoryHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqSelectQueueCategoryHeaderBinding vqSelectQueueCategoryHeaderBindingInflate = VqSelectQueueCategoryHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqSelectQueueCategoryHeaderBindingInflate, "inflate(...)");
        return new CategoryHeaderViewHolder(vqSelectQueueCategoryHeaderBindingInflate);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindViewHolder(@NotNull CategoryHeaderViewHolder holder, @NotNull SelectQueueCategoryHeaderViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        VqSelectQueueCategoryHeaderBinding binding = holder.getBinding();
        binding.titleText.setText(item.getHeaderString());
        binding.titleText.setVisibility(item.getHideHeaderText() ? 4 : 0);
        holder.setAnimate(true);
        handleAccessibilityUpdate(item.getHeaderString(), holder, item);
        binding.categoryHeader.setImportantForAccessibility(item.getHideHeaderText() ? 2 : 1);
    }
}
