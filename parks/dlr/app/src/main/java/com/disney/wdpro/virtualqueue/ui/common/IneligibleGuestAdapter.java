package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.databinding.VqCommonIneligibleGuestItemBinding;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004\u001c\u001d\u001b\u001eB!\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$LinkedGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$LinkedGuestViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$LinkedGuestViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Companion", "IneligibleGuestViewItem", "LinkedGuestViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IneligibleGuestAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<LinkedGuestViewHolder, IneligibleGuestViewItem> {
    public static final int VIEW_TYPE = 10036;

    @NotNull
    private final Context context;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;", "", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)V", "create", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter;", "context", "Landroid/content/Context;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final LinkedGuestUtils linkedGuestUtils;

        @Inject
        public Factory(@NotNull LinkedGuestUtils linkedGuestUtils) {
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            this.linkedGuestUtils = linkedGuestUtils;
        }

        @NotNull
        public final IneligibleGuestAdapter create(@NotNull Context context, @NotNull VirtualQueueThemer vqThemer) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            return new IneligibleGuestAdapter(context, vqThemer, this.linkedGuestUtils);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "guest", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "index", "", "sectionTotal", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;II)V", "getGuest", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "setGuest", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;)V", "getIndex", "()I", "setIndex", "(I)V", "getSectionTotal", "setSectionTotal", "detailString", "", "getDetailString", "()Ljava/lang/String;", "setDetailString", "(Ljava/lang/String;)V", "getViewType", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IneligibleGuestViewItem extends AccessibleRecyclerViewItem {

        @Nullable
        private String detailString;

        @NotNull
        private LinkedGuest guest;
        private int index;
        private int sectionTotal;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem$Companion;", "", "<init>", "()V", "sortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;", "Lkotlin/Comparator;", "getSortComparator", "()Ljava/util/Comparator;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int _get_sortComparator_$lambda$0(IneligibleGuestViewItem ineligibleGuestViewItem, IneligibleGuestViewItem ineligibleGuestViewItem2) {
                return LinkedGuestUtils.INSTANCE.getSortComparator().compare(ineligibleGuestViewItem.getGuest(), ineligibleGuestViewItem2.getGuest());
            }

            @NotNull
            public final Comparator<IneligibleGuestViewItem> getSortComparator() {
                return new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.common.g
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return IneligibleGuestAdapter.IneligibleGuestViewItem.Companion._get_sortComparator_$lambda$0((IneligibleGuestAdapter.IneligibleGuestViewItem) obj, (IneligibleGuestAdapter.IneligibleGuestViewItem) obj2);
                    }
                };
            }

            private Companion() {
            }
        }

        public IneligibleGuestViewItem(@NotNull LinkedGuest linkedGuest, int i, int i2) {
            Intrinsics.checkNotNullParameter(linkedGuest, "guest");
            this.guest = linkedGuest;
            this.index = i;
            this.sectionTotal = i2;
        }

        @Nullable
        public final String getDetailString() {
            return this.detailString;
        }

        @NotNull
        public final LinkedGuest getGuest() {
            return this.guest;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getSectionTotal() {
            return this.sectionTotal;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return 10036;
        }

        public final void setDetailString(@Nullable String str) {
            this.detailString = str;
        }

        public final void setGuest(@NotNull LinkedGuest linkedGuest) {
            Intrinsics.checkNotNullParameter(linkedGuest, "<set-?>");
            this.guest = linkedGuest;
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public final void setSectionTotal(int i) {
            this.sectionTotal = i;
        }

        public /* synthetic */ IneligibleGuestViewItem(LinkedGuest linkedGuest, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(linkedGuest, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$LinkedGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonIneligibleGuestItemBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonIneligibleGuestItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonIneligibleGuestItemBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LinkedGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonIneligibleGuestItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public LinkedGuestViewHolder(@NotNull VqCommonIneligibleGuestItemBinding vqCommonIneligibleGuestItemBinding) {
            Intrinsics.checkNotNullParameter(vqCommonIneligibleGuestItemBinding, "binding");
            ConstraintLayout root = vqCommonIneligibleGuestItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonIneligibleGuestItemBinding;
        }

        @NotNull
        public final VqCommonIneligibleGuestItemBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public IneligibleGuestAdapter(@NotNull Context context, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        this.context = context;
        this.vqThemer = virtualQueueThemer;
        this.linkedGuestUtils = linkedGuestUtils;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LinkedGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonIneligibleGuestItemBinding vqCommonIneligibleGuestItemBindingInflate = VqCommonIneligibleGuestItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonIneligibleGuestItemBindingInflate, "inflate(...)");
        return new LinkedGuestViewHolder(vqCommonIneligibleGuestItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull LinkedGuestViewHolder holder, @NotNull IneligibleGuestViewItem item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        VqCommonIneligibleGuestItemBinding binding = holder.getBinding();
        binding.guestName.setText(this.linkedGuestUtils.displayNameFull(item.getGuest(), this.vqThemer));
        String detailString = item.getDetailString();
        if (detailString != null) {
            binding.guestConflict.setVisibility(0);
            binding.guestConflict.setText(detailString);
        } else {
            binding.guestConflict.setVisibility(8);
        }
        String strDisplayNameFull = this.linkedGuestUtils.displayNameFull(item.getGuest(), this.vqThemer);
        String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestIneligibleAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("instance", Integer.valueOf(item.getIndex())), TuplesKt.to("total", Integer.valueOf(item.getSectionTotal()))}), null, false, 12, null);
        binding.guestNameContainer.setContentDescription(strDisplayNameFull + item.getDetailString() + string$default);
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        LinkedGuest guest = item.getGuest();
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        LinkedGuestUtils.setGuestImage$default(linkedGuestUtils, guest, view, this.vqThemer, false, 8, null);
    }
}
