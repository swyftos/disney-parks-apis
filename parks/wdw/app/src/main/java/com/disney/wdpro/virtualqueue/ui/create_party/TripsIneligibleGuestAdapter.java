package com.disney.wdpro.virtualqueue.ui.create_party;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqTripsIneligibleGuestItemBinding;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleAdapter;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0002\u001b\u001cB\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$TripsIneligibleGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$TripsIneligibleGuestViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$TripsIneligibleGuestViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$IneligibleGuestViewItem;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "TripsIneligibleGuestViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripsIneligibleGuestAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<TripsIneligibleGuestViewHolder, IneligibleGuestAdapter.IneligibleGuestViewItem> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$Factory;", "", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)V", "create", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter;", "context", "Landroid/content/Context;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public final TripsIneligibleGuestAdapter create(@NotNull Context context, @NotNull VirtualQueueThemer vqThemer) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            return new TripsIneligibleGuestAdapter(context, vqThemer, this.linkedGuestUtils);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsIneligibleGuestAdapter$TripsIneligibleGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqTripsIneligibleGuestItemBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqTripsIneligibleGuestItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqTripsIneligibleGuestItemBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TripsIneligibleGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqTripsIneligibleGuestItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public TripsIneligibleGuestViewHolder(@NotNull VqTripsIneligibleGuestItemBinding vqTripsIneligibleGuestItemBinding) {
            Intrinsics.checkNotNullParameter(vqTripsIneligibleGuestItemBinding, "binding");
            ConstraintLayout root = vqTripsIneligibleGuestItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqTripsIneligibleGuestItemBinding;
        }

        @NotNull
        public final VqTripsIneligibleGuestItemBinding getBinding() {
            return this.binding;
        }
    }

    public TripsIneligibleGuestAdapter(@NotNull Context context, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull LinkedGuestUtils linkedGuestUtils) {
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

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public TripsIneligibleGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqTripsIneligibleGuestItemBinding vqTripsIneligibleGuestItemBindingInflate = VqTripsIneligibleGuestItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqTripsIneligibleGuestItemBindingInflate, "inflate(...)");
        return new TripsIneligibleGuestViewHolder(vqTripsIneligibleGuestItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull TripsIneligibleGuestViewHolder holder, @NotNull IneligibleGuestAdapter.IneligibleGuestViewItem item) throws NoWhenBranchMatchedException {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        VqTripsIneligibleGuestItemBinding binding = holder.getBinding();
        binding.guestName.setText(this.linkedGuestUtils.displayNameFull(item.getGuest(), this.vqThemer));
        String detailString = item.getDetailString();
        if (detailString != null) {
            binding.guestConflict.setVisibility(0);
            binding.guestConflict.setText(detailString);
        } else {
            binding.guestConflict.setVisibility(8);
        }
        binding.guestCheckBox.setButtonDrawable(R.drawable.vq_checkbox);
        binding.guestCheckBox.setEnabled(false);
        binding.guestCheckBox.setChecked(false);
        String strAccessibilityName = this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer);
        String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestTripVQRowAccessibilityFormat, null, false, 6, null);
        if (!StringsKt.isBlank(string$default)) {
            String string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyDisabledAccessibility, null, false, 6, null);
            StringBuilder sb = new StringBuilder();
            sb.append(strAccessibilityName);
            String detailString2 = item.getDetailString();
            if (detailString2 != null && detailString2.length() != 0) {
                sb.append(VirtualQueueConstants.COMMA);
                sb.append(VirtualQueueConstants.SPACE);
                sb.append(item.getDetailString());
            }
            string = VirtualQueueThemer.INSTANCE.replaceTokens(string$default, MapsKt.mapOf(new Pair[]{TuplesKt.to("instance", Integer.valueOf(item.getIndex())), TuplesKt.to("total", Integer.valueOf(item.getSectionTotal())), TuplesKt.to("name", sb.toString()), TuplesKt.to("state", string$default2)}));
        } else {
            String string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestIneligibleAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("instance", Integer.valueOf(item.getIndex())), TuplesKt.to("total", Integer.valueOf(item.getSectionTotal()))}), null, false, 12, null);
            String string$default4 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonVirtualQueueDimmedCheckboxAccessibility, null, false, 6, null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strAccessibilityName);
            String detailString3 = item.getDetailString();
            if (detailString3 != null && detailString3.length() != 0) {
                sb2.append(VirtualQueueConstants.COMMA);
                sb2.append(VirtualQueueConstants.SPACE);
                sb2.append(item.getDetailString());
            }
            sb2.append(VirtualQueueConstants.COMMA);
            sb2.append(VirtualQueueConstants.SPACE);
            sb2.append(string$default4);
            sb2.append(VirtualQueueConstants.COMMA);
            sb2.append(VirtualQueueConstants.SPACE);
            sb2.append(string$default3);
            string = sb2.toString();
        }
        handleAccessibilityUpdate(string, holder, item);
        binding.guestNameContainer.setImportantForAccessibility(4);
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        LinkedGuest guest = item.getGuest();
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        LinkedGuestUtils.setGuestImage$default(linkedGuestUtils, guest, view, this.vqThemer, false, 8, null);
        holder.getBinding().guestIcon.setAlpha(0.5f);
    }
}
