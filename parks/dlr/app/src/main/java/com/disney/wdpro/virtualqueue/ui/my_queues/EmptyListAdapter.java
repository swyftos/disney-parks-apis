package com.disney.wdpro.virtualqueue.ui.my_queues;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.interfaces.PositionActions;
import com.disney.wdpro.virtualqueue.databinding.VqMyQueuesEmptyBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewType;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;", "actions", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewHolder;Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewType;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Companion", "EmptyListViewType", "EmptyListViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyListAdapter implements com.disney.wdpro.commons.adapter.c<EmptyListViewHolder, EmptyListViewType> {
    public static final int VIEW_TYPE = 10031;

    @NotNull
    private final PositionActions actions;

    @NotNull
    private final Context context;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesEmptyBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesEmptyBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqMyQueuesEmptyBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EmptyListViewHolder extends CreatePartyMainAdapter.CreatePartyViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqMyQueuesEmptyBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public EmptyListViewHolder(@NotNull VqMyQueuesEmptyBinding vqMyQueuesEmptyBinding) {
            Intrinsics.checkNotNullParameter(vqMyQueuesEmptyBinding, "binding");
            LinearLayout root = vqMyQueuesEmptyBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqMyQueuesEmptyBinding;
        }

        @NotNull
        public final VqMyQueuesEmptyBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0005\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/EmptyListAdapter$EmptyListViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/content/Context;", "context", "", "isMyQueuesPage", "<init>", "(Landroid/content/Context;Z)V", "", "getViewType", "()I", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Z", "()Z", "enableButton", "getEnableButton", "setEnableButton", "(Z)V", "hideButton", "getHideButton", "setHideButton", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EmptyListViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final Context context;
        private boolean enableButton;
        private boolean hideButton;
        private final boolean isMyQueuesPage;

        public EmptyListViewType(@NotNull Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.isMyQueuesPage = z;
            this.enableButton = true;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final boolean getEnableButton() {
            return this.enableButton;
        }

        public final boolean getHideButton() {
            return this.hideButton;
        }

        public int getViewType() {
            return 10031;
        }

        /* JADX INFO: renamed from: isMyQueuesPage, reason: from getter */
        public final boolean getIsMyQueuesPage() {
            return this.isMyQueuesPage;
        }

        public final void setEnableButton(boolean z) {
            this.enableButton = z;
        }

        public final void setHideButton(boolean z) {
            this.hideButton = z;
        }
    }

    public EmptyListAdapter(@NotNull PositionActions positionActions, @NotNull Context context, @NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(positionActions, "actions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = positionActions;
        this.context = context;
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(EmptyListAdapter emptyListAdapter, View view) {
        emptyListAdapter.actions.startJoinFlow(true);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public EmptyListViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqMyQueuesEmptyBinding vqMyQueuesEmptyBindingInflate = VqMyQueuesEmptyBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqMyQueuesEmptyBindingInflate, "inflate(...)");
        return new EmptyListViewHolder(vqMyQueuesEmptyBindingInflate);
    }

    public void onBindViewHolder(@NotNull EmptyListViewHolder holder, @NotNull EmptyListViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        VqMyQueuesEmptyBinding binding = holder.getBinding();
        binding.emptyDetail.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.MyLinesEmptyDetail, null, false, 6, null));
        binding.joinButton.setBackgroundResource(R.drawable.btn_hyperion_medium_secondary_selector);
        binding.joinButton.setTextColor(l4.h.e(((RecyclerView.g0) holder).itemView.getResources(), R.color.btn_hyperion_secondary_text_color_selector, (Resources.Theme) null));
        binding.joinButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmptyListAdapter.onBindViewHolder$lambda$0$0(this.a, view);
            }
        });
        binding.joinButton.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.MyLinesEmptyCta, null, false, 6, null));
        binding.joinButton.setEnabled(item.getEnableButton());
        binding.joinButton.setVisibility(item.getHideButton() ? 8 : 0);
        binding.bottomShadow.setVisibility((item.getHideButton() || !item.getIsMyQueuesPage()) ? 8 : 0);
    }
}
