package com.disney.wdpro.virtualqueue.ui.my_queues;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqMyQueuesPartyGuestBinding;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001f \u001e!B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001d¨\u0006\""}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;", VirtualQueueConstants.VQ_PAGE_TYPE, "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewHolder;Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewType;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Companion", "PartyGuestViewType", "PartyGuestViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyGuestAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyGuestAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class PartyGuestAdapter implements com.disney.wdpro.commons.adapter.c<PartyGuestViewHolder, PartyGuestViewType> {
    public static final int FULL_NAME_LENGTH = 10;
    public static final int VIEW_TYPE = 11001;

    @NotNull
    private final Context context;

    @NotNull
    private LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private n parkAppConfiguration;

    @NotNull
    private final VQPageType vqPageType;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$Factory;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;", VirtualQueueConstants.VQ_PAGE_TYPE, "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter;", "create", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/VQPageType;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private LinkedGuestUtils linkedGuestUtils;

        @NotNull
        private final n parkAppConfiguration;

        @Inject
        public Factory(@NotNull n nVar, @NotNull LinkedGuestUtils linkedGuestUtils) {
            Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            this.parkAppConfiguration = nVar;
            this.linkedGuestUtils = linkedGuestUtils;
        }

        @NotNull
        public final PartyGuestAdapter create(@NotNull Context context, @NotNull VirtualQueueThemer vqThemer, @NotNull VQPageType vqPageType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            Intrinsics.checkNotNullParameter(vqPageType, VirtualQueueConstants.VQ_PAGE_TYPE);
            return new PartyGuestAdapter(context, vqThemer, vqPageType, this.parkAppConfiguration, this.linkedGuestUtils);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesPartyGuestBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesPartyGuestBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesPartyGuestBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartyGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqMyQueuesPartyGuestBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public PartyGuestViewHolder(@NotNull VqMyQueuesPartyGuestBinding vqMyQueuesPartyGuestBinding) {
            Intrinsics.checkNotNullParameter(vqMyQueuesPartyGuestBinding, "binding");
            LinearLayout root = vqMyQueuesPartyGuestBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqMyQueuesPartyGuestBinding;
        }

        @NotNull
        public final VqMyQueuesPartyGuestBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/PartyGuestAdapter$PartyGuestViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guest", "", "numberOfItems", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;I)V", "getViewType", "()I", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "getGuest", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "I", "getNumberOfItems", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PartyGuestViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final LinkedGuest guest;
        private final int numberOfItems;

        public PartyGuestViewType(@NotNull LinkedGuest linkedGuest, int i) {
            Intrinsics.checkNotNullParameter(linkedGuest, "guest");
            this.guest = linkedGuest;
            this.numberOfItems = i;
        }

        @NotNull
        public final LinkedGuest getGuest() {
            return this.guest;
        }

        public final int getNumberOfItems() {
            return this.numberOfItems;
        }

        public int getViewType() {
            return 11001;
        }
    }

    @Inject
    public PartyGuestAdapter(@NotNull Context context, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull VQPageType vQPageType, @NotNull n nVar, @NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(vQPageType, VirtualQueueConstants.VQ_PAGE_TYPE);
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        this.context = context;
        this.vqThemer = virtualQueueThemer;
        this.vqPageType = vQPageType;
        this.parkAppConfiguration = nVar;
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PartyGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqMyQueuesPartyGuestBinding vqMyQueuesPartyGuestBindingInflate = VqMyQueuesPartyGuestBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqMyQueuesPartyGuestBindingInflate, "inflate(...)");
        return new PartyGuestViewHolder(vqMyQueuesPartyGuestBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull PartyGuestViewHolder holder, @NotNull PartyGuestViewType item) throws NoWhenBranchMatchedException {
        int i;
        String strDisplayName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.margin_normal);
        Resources resources = this.context.getResources();
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.WDW) && this.vqPageType != VQPageType.REVIEWDETAILS) {
            i = R.dimen.margin_xxlarge;
        } else {
            i = R.dimen.margin_normal;
        }
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i);
        int i2 = holder.getBindingAdapterPosition() == 0 ? dimensionPixelSize2 : dimensionPixelSize;
        if (holder.getBindingAdapterPosition() == item.getNumberOfItems() - 1) {
            dimensionPixelSize = dimensionPixelSize2;
        }
        ((RecyclerView.g0) holder).itemView.setPadding(i2, 0, dimensionPixelSize, 0);
        ((RecyclerView.g0) holder).itemView.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PositionGuestAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer)), TuplesKt.to("current", Integer.valueOf(holder.getBindingAdapterPosition() + 1)), TuplesKt.to("total", Integer.valueOf(item.getNumberOfItems()))}), null, false, 12, null));
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        LinkedGuest guest = item.getGuest();
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        LinkedGuestUtils.setGuestImage$default(linkedGuestUtils, guest, view, this.vqThemer, false, 8, null);
        VqMyQueuesPartyGuestBinding binding = holder.getBinding();
        if ((item.getGuest().getIsPrimaryGuest() ? binding : null) != null) {
            binding.guestName.setMaxLines(10);
            strDisplayName = this.linkedGuestUtils.displayNameFull(item.getGuest(), this.vqThemer);
        } else {
            strDisplayName = this.linkedGuestUtils.displayName(item.getGuest(), this.vqThemer);
        }
        binding.guestName.setText(strDisplayName);
        String strH = this.parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.WDW)) {
            binding.guestId.setVisibility(8);
        } else if (Intrinsics.areEqual(strH, VirtualQueueConstants.DLR)) {
            binding.guestId.setText(item.getGuest().guestIdLast4());
        }
    }
}
