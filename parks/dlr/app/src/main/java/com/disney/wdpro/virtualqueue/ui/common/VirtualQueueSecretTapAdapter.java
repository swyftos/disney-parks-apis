package com.disney.wdpro.virtualqueue.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.databinding.VqCommonVirtualQueueTapBinding;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u001c\u001d\u001e\u001bB'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewItem;", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "actions", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewItem;)V", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "Companion", "VirtualQueueSecretTapViewItem", "VirtualQueueSecretTapViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueSecretTapAdapter implements com.disney.wdpro.commons.adapter.c<VirtualQueueSecretTapViewHolder, VirtualQueueSecretTapViewItem> {
    public static final int VIEW_TYPE = 10007;

    @NotNull
    private final PeekViewActions actions;

    @NotNull
    private final Fragment fragment;

    @NotNull
    private final VirtualQueueAnalytics virtualQueueAnalytics;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;", "", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "actions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "<init>", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;)V", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getActions", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "create", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter;", "fragment", "Landroidx/fragment/app/Fragment;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final PeekViewActions actions;

        @NotNull
        private final VirtualQueueAnalytics virtualQueueAnalytics;

        @NotNull
        private final VirtualQueueThemer vqThemer;

        @Inject
        public Factory(@NotNull VirtualQueueThemer virtualQueueThemer, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull PeekViewActions peekViewActions) {
            Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
            Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
            Intrinsics.checkNotNullParameter(peekViewActions, "actions");
            this.vqThemer = virtualQueueThemer;
            this.virtualQueueAnalytics = virtualQueueAnalytics;
            this.actions = peekViewActions;
        }

        @NotNull
        public final VirtualQueueSecretTapAdapter create(@NotNull Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return new VirtualQueueSecretTapAdapter(fragment, this.vqThemer, this.virtualQueueAnalytics, this.actions);
        }

        @NotNull
        public final PeekViewActions getActions() {
            return this.actions;
        }

        @NotNull
        public final VirtualQueueAnalytics getVirtualQueueAnalytics() {
            return this.virtualQueueAnalytics;
        }

        @NotNull
        public final VirtualQueueThemer getVqThemer() {
            return this.vqThemer;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonVirtualQueueTapBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonVirtualQueueTapBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonVirtualQueueTapBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VirtualQueueSecretTapViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonVirtualQueueTapBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public VirtualQueueSecretTapViewHolder(@NotNull VqCommonVirtualQueueTapBinding vqCommonVirtualQueueTapBinding) {
            Intrinsics.checkNotNullParameter(vqCommonVirtualQueueTapBinding, "binding");
            ConstraintLayout root = vqCommonVirtualQueueTapBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonVirtualQueueTapBinding;
        }

        @NotNull
        public final VqCommonVirtualQueueTapBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewItem;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "", "getViewType", "()I", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VirtualQueueSecretTapViewItem implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 0;

        public int getViewType() {
            return 10007;
        }
    }

    public VirtualQueueSecretTapAdapter(@NotNull Fragment fragment, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull PeekViewActions peekViewActions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "virtualQueueAnalytics");
        Intrinsics.checkNotNullParameter(peekViewActions, "actions");
        this.fragment = fragment;
        this.vqThemer = virtualQueueThemer;
        this.virtualQueueAnalytics = virtualQueueAnalytics;
        this.actions = peekViewActions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(VirtualQueueSecretTapAdapter virtualQueueSecretTapAdapter) {
        virtualQueueSecretTapAdapter.actions.triggerPeekView(virtualQueueSecretTapAdapter.fragment);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public VirtualQueueSecretTapViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonVirtualQueueTapBinding vqCommonVirtualQueueTapBindingInflate = VqCommonVirtualQueueTapBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonVirtualQueueTapBindingInflate, "inflate(...)");
        return new VirtualQueueSecretTapViewHolder(vqCommonVirtualQueueTapBindingInflate);
    }

    public void onBindViewHolder(@NotNull VirtualQueueSecretTapViewHolder holder, @NotNull VirtualQueueSecretTapViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        VqCommonVirtualQueueTapBinding binding = holder.getBinding();
        binding.virtualQueueTapIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.HowToVisitPlaceholderIcon, null, 2, null));
        binding.virtualQueueTapIcon.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonVirtualQueueAccessibility, null, false, 6, null));
        TextView textView = binding.virtualQueueTapIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "virtualQueueTapIcon");
        CommonExtensionsKt.setOnDebouncedClickListener$default(textView, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.ui.common.t
            public final Object invoke() {
                return VirtualQueueSecretTapAdapter.onBindViewHolder$lambda$0$0(this.a);
            }
        }, 1, null);
    }
}
