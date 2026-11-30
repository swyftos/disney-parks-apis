package com.disney.wdpro.virtualqueue.ui.conflict;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqConflictGuestBinding;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleAdapter;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004\u001f !\"B/\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/commons/n;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewHolder;Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewItem;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/commons/n;", "ConflictGuestActions", "ConflictGuestViewItem", "ConflictGuestViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictGuestAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<ConflictGuestViewHolder, ConflictGuestViewItem> {
    public static final int $stable = 8;

    @NotNull
    private final ConflictGuestActions actions;

    @NotNull
    private final Context context;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestActions;", "", "removeGuestFromParty", "", "guestViewItem", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewItem;", "isAccessibilityEnabled", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ConflictGuestActions {
        boolean isAccessibilityEnabled();

        void removeGuestFromParty(@NotNull ConflictGuestViewItem guestViewItem);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqConflictGuestBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqConflictGuestBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqConflictGuestBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConflictGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqConflictGuestBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public ConflictGuestViewHolder(@NotNull VqConflictGuestBinding vqConflictGuestBinding) {
            Intrinsics.checkNotNullParameter(vqConflictGuestBinding, "binding");
            LinearLayout root = vqConflictGuestBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqConflictGuestBinding;
        }

        @NotNull
        public final VqConflictGuestBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "guest", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "getGuest", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "setGuest", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;)V", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "isInConflict", "", "()Z", "setInConflict", "(Z)V", "getViewType", "", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConflictGuestViewItem extends AccessibleRecyclerViewItem {
        public static final int VIEW_TYPE = 10014;

        @NotNull
        private LinkedGuest guest;
        private boolean isInConflict;

        @NotNull
        private final Queue queue;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewItem$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "sortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestViewItem;", "Lkotlin/Comparator;", "getSortComparator", "()Ljava/util/Comparator;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int _get_sortComparator_$lambda$0(ConflictGuestViewItem conflictGuestViewItem, ConflictGuestViewItem conflictGuestViewItem2) {
                return LinkedGuestUtils.INSTANCE.getSortComparator().compare(conflictGuestViewItem.getGuest(), conflictGuestViewItem2.getGuest());
            }

            @NotNull
            public final Comparator<ConflictGuestViewItem> getSortComparator() {
                return new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.conflict.c
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ConflictGuestAdapter.ConflictGuestViewItem.Companion._get_sortComparator_$lambda$0((ConflictGuestAdapter.ConflictGuestViewItem) obj, (ConflictGuestAdapter.ConflictGuestViewItem) obj2);
                    }
                };
            }

            private Companion() {
            }
        }

        public ConflictGuestViewItem(@NotNull LinkedGuest linkedGuest, @NotNull Queue queue) {
            Intrinsics.checkNotNullParameter(linkedGuest, "guest");
            Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
            this.guest = linkedGuest;
            this.queue = queue;
        }

        @NotNull
        public final LinkedGuest getGuest() {
            return this.guest;
        }

        @NotNull
        public final Queue getQueue() {
            return this.queue;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return 10014;
        }

        /* JADX INFO: renamed from: isInConflict, reason: from getter */
        public final boolean getIsInConflict() {
            return this.isInConflict;
        }

        public final void setGuest(@NotNull LinkedGuest linkedGuest) {
            Intrinsics.checkNotNullParameter(linkedGuest, "<set-?>");
            this.guest = linkedGuest;
        }

        public final void setInConflict(boolean z) {
            this.isInConflict = z;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$Factory;", "", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/commons/n;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter;", "create", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$ConflictGuestActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/commons/n;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final LinkedGuestUtils linkedGuestUtils;

        @NotNull
        private final n parkAppConfiguration;

        @Inject
        public Factory(@NotNull LinkedGuestUtils linkedGuestUtils, @NotNull n nVar) {
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
            this.linkedGuestUtils = linkedGuestUtils;
            this.parkAppConfiguration = nVar;
        }

        @NotNull
        public final ConflictGuestAdapter create(@NotNull Context context, @NotNull ConflictGuestActions actions, @NotNull VirtualQueueThemer vqThemer) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            return new ConflictGuestAdapter(context, actions, vqThemer, this.linkedGuestUtils, this.parkAppConfiguration);
        }
    }

    public ConflictGuestAdapter(@NotNull Context context, @NotNull ConflictGuestActions conflictGuestActions, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conflictGuestActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.context = context;
        this.actions = conflictGuestActions;
        this.vqThemer = virtualQueueThemer;
        this.linkedGuestUtils = linkedGuestUtils;
        this.parkAppConfiguration = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(ConflictGuestAdapter conflictGuestAdapter, ConflictGuestViewItem conflictGuestViewItem, View view) {
        conflictGuestAdapter.actions.removeGuestFromParty(conflictGuestViewItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$1(ConflictGuestAdapter conflictGuestAdapter, VqConflictGuestBinding vqConflictGuestBinding, View view) {
        if (conflictGuestAdapter.actions.isAccessibilityEnabled()) {
            vqConflictGuestBinding.removeButton.callOnClick();
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ConflictGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqConflictGuestBinding vqConflictGuestBindingInflate = VqConflictGuestBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqConflictGuestBindingInflate, "inflate(...)");
        return new ConflictGuestViewHolder(vqConflictGuestBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ConflictGuestViewHolder holder, @NotNull final ConflictGuestViewItem item) throws NoWhenBranchMatchedException {
        String strDisplayNameFull;
        String strAccessibilityName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final VqConflictGuestBinding binding = holder.getBinding();
        boolean z = item.getQueue().getGuestIdMode() == QueueGuestIdMode.ANONYMOUS;
        TextView textView = binding.guestName;
        if (z) {
            strDisplayNameFull = this.linkedGuestUtils.displayName(item.getGuest(), this.vqThemer);
        } else {
            strDisplayNameFull = this.linkedGuestUtils.displayNameFull(item.getGuest(), this.vqThemer);
        }
        textView.setText(strDisplayNameFull);
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        LinkedGuest guest = item.getGuest();
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        linkedGuestUtils.setGuestImage(guest, view, this.vqThemer, z);
        binding.removeButton.setVisibility((item.getIsInConflict() && item.getQueue().getGuestIdMode() == QueueGuestIdMode.IDENTIFIED) ? 0 : 8);
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.WDW)) {
            binding.guestIconCheckmark.setVisibility(item.getIsInConflict() ? 8 : 0);
        }
        binding.removeButton.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NsfRemoveCta, null, false, 6, null));
        binding.removeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.conflict.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConflictGuestAdapter.onBindViewHolder$lambda$0$0(this.a, item, view2);
            }
        });
        if (item.getIsInConflict()) {
            strAccessibilityName = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NsfRemoveCtaAccessibility, MapsKt.mapOf(TuplesKt.to("name", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer))), null, false, 12, null);
        } else {
            strAccessibilityName = this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer);
        }
        handleAccessibilityUpdate(strAccessibilityName, holder, item);
        if (item.getIsInConflict()) {
            binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.conflict.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ConflictGuestAdapter.onBindViewHolder$lambda$0$1(this.a, binding, view2);
                }
            });
        } else {
            binding.getRoot().setClickable(false);
        }
    }
}
