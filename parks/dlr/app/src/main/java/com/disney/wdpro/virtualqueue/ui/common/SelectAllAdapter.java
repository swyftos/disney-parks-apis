package com.disney.wdpro.virtualqueue.ui.common;

import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAccessibilityUtil;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.databinding.VqCommonSelectAllBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004\u0017\u0018\u0019\u0016B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Companion", "SelectAllActions", "SelectAllViewType", "SelectAllViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectAllAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<SelectAllViewHolder, SelectAllViewType> {
    public static final int VIEW_TYPE = 10002;

    @NotNull
    private final SelectAllActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllActions;", "", "onSelectAllStateChange", "", "selected", "", "hasReachedMaxParty", "shouldEnableSelectAll", "actionType", "Lcom/disney/wdpro/virtualqueue/ui/common/QueueAction;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SelectAllActions {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static boolean shouldEnableSelectAll(@NotNull SelectAllActions selectAllActions) {
                return SelectAllActions.super.shouldEnableSelectAll();
            }
        }

        @NotNull
        QueueAction actionType();

        boolean hasReachedMaxParty();

        void onSelectAllStateChange(boolean selected);

        default boolean shouldEnableSelectAll() {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonSelectAllBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonSelectAllBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonSelectAllBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectAllViewHolder extends CreatePartyMainAdapter.CreatePartyViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonSelectAllBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectAllViewHolder(@NotNull VqCommonSelectAllBinding vqCommonSelectAllBinding) {
            Intrinsics.checkNotNullParameter(vqCommonSelectAllBinding, "binding");
            LinearLayout root = vqCommonSelectAllBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonSelectAllBinding;
        }

        @NotNull
        public final VqCommonSelectAllBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectAllAdapter$SelectAllViewType;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "<init>", "()V", "selected", "", "getSelected", "()Z", "setSelected", "(Z)V", "showTopLine", "getShowTopLine", "setShowTopLine", "lastClickTime", "", "getLastClickTime", "()J", "setLastClickTime", "(J)V", "getViewType", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectAllViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;
        private long lastClickTime;
        private boolean selected = true;
        private boolean showTopLine;

        public final long getLastClickTime() {
            return this.lastClickTime;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final boolean getShowTopLine() {
            return this.showTopLine;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return 10002;
        }

        public final void setLastClickTime(long j) {
            this.lastClickTime = j;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public final void setShowTopLine(boolean z) {
            this.showTopLine = z;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueueAction.values().length];
            try {
                iArr[QueueAction.JOIN_QUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueueAction.LEAVE_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SelectAllAdapter(@NotNull SelectAllActions selectAllActions, @NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(selectAllActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = selectAllActions;
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(SelectAllViewType selectAllViewType, VqCommonSelectAllBinding vqCommonSelectAllBinding, SelectAllAdapter selectAllAdapter, View view) {
        if (SystemClock.elapsedRealtime() - selectAllViewType.getLastClickTime() < 300) {
            return;
        }
        selectAllViewType.setLastClickTime(SystemClock.elapsedRealtime());
        if (vqCommonSelectAllBinding.checkBox.isEnabled()) {
            if (selectAllAdapter.actions.hasReachedMaxParty() && !vqCommonSelectAllBinding.checkBox.isChecked()) {
                vqCommonSelectAllBinding.checkBox.setEnabled(false);
                return;
            }
            vqCommonSelectAllBinding.checkBox.setEnabled(true);
            CheckBox checkBox = vqCommonSelectAllBinding.checkBox;
            checkBox.setChecked(true ^ checkBox.isChecked());
            selectAllAdapter.actions.onSelectAllStateChange(vqCommonSelectAllBinding.checkBox.isChecked());
            selectAllViewType.setSelected(vqCommonSelectAllBinding.checkBox.isChecked());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SelectAllViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonSelectAllBinding vqCommonSelectAllBindingInflate = VqCommonSelectAllBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonSelectAllBindingInflate, "inflate(...)");
        return new SelectAllViewHolder(vqCommonSelectAllBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull SelectAllViewHolder holder, @NotNull final SelectAllViewType item) throws NoWhenBranchMatchedException {
        String string$default;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final VqCommonSelectAllBinding binding = holder.getBinding();
        binding.textView.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonSelectAll, null, false, 6, null));
        binding.checkBox.setButtonDrawable(R.drawable.vq_checkbox);
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.common.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectAllAdapter.onBindViewHolder$lambda$0$0(item, binding, this, view);
            }
        });
        int i = WhenMappings.$EnumSwitchMapping$0[this.actions.actionType().ordinal()];
        if (i == 1) {
            binding.checkBox.setEnabled(this.actions.shouldEnableSelectAll());
        } else if (i == 2) {
            binding.checkBox.setEnabled(true);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        binding.checkBox.setChecked(item.getSelected());
        binding.topLine.setVisibility(item.getShowTopLine() ? 0 : 8);
        if (item.getSelected()) {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonCheckedAccessibility, MapsKt.mapOf(TuplesKt.to("name", binding.textView.getText())), null, false, 12, null);
        } else {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonUncheckedAccessibility, MapsKt.mapOf(TuplesKt.to("name", binding.textView.getText())), null, false, 12, null);
        }
        if (!binding.checkBox.isEnabled()) {
            String string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyDisabledAccessibility, null, false, 6, null);
            String string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CommonVirtualQueueDimmedCheckboxAccessibility, null, false, 6, null);
            if (StringsKt.isBlank(string$default2)) {
                string$default2 = string$default3;
            }
            string$default = string$default + TicketsAndPassesAccessibilityUtil.LABEL_SEPARATOR + string$default2;
        }
        handleAccessibilityUpdate(string$default, holder, item);
    }
}
