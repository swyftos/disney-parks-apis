package com.disney.wdpro.virtualqueue.ui.select_queue;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.virtualqueue.databinding.VqSelectQueueDisclaimerBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewItem;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "<init>", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewHolder;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewItem;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Companion", "SelectQueueDisclaimerViewItem", "SelectQueueDisclaimerViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectQueueDisclaimerAdapter implements com.disney.wdpro.commons.adapter.c<SelectQueueDisclaimerViewHolder, SelectQueueDisclaimerViewItem> {
    public static final int VIEW_TYPE = 13003;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueDisclaimerBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueDisclaimerBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueDisclaimerBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectQueueDisclaimerViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqSelectQueueDisclaimerBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectQueueDisclaimerViewHolder(@NotNull VqSelectQueueDisclaimerBinding vqSelectQueueDisclaimerBinding) {
            Intrinsics.checkNotNullParameter(vqSelectQueueDisclaimerBinding, "binding");
            FrameLayout root = vqSelectQueueDisclaimerBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqSelectQueueDisclaimerBinding;
        }

        @NotNull
        public final VqSelectQueueDisclaimerBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getViewType", "()I", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectQueueDisclaimerViewItem implements g {
        public static final int $stable = 8;

        @NotNull
        private final Context context;

        public SelectQueueDisclaimerViewItem(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public int getViewType() {
            return 13003;
        }
    }

    public SelectQueueDisclaimerAdapter(@NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.vqThemer = virtualQueueThemer;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SelectQueueDisclaimerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqSelectQueueDisclaimerBinding vqSelectQueueDisclaimerBindingInflate = VqSelectQueueDisclaimerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqSelectQueueDisclaimerBindingInflate, "inflate(...)");
        return new SelectQueueDisclaimerViewHolder(vqSelectQueueDisclaimerBindingInflate);
    }

    public void onBindViewHolder(@NotNull SelectQueueDisclaimerViewHolder holder, @NotNull SelectQueueDisclaimerViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getBinding().disclaimerText.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.HowToVisitDisclaimer, null, false, 6, null));
    }
}
