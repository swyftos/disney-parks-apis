package com.disney.wdpro.virtualqueue.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.databinding.VqCommonAnonymousPartySizeBinding;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 \u00172\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004\u0018\u0019\u001a\u0017B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "holder", "item", "", "setAccessibilityContentForButtons", "(Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewHolder;", "onBindViewHolder", "Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Companion", "AnonymousPartySizeActions", "AnonymousPartySizeViewItem", "AnonymousPartySizeViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class AnonymousPartySizeAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<AnonymousPartySizeViewHolder, AnonymousPartySizeViewItem> {

    @NotNull
    public static final String PARTY_SIZE = "partySize";
    public static final int VIEW_TYPE = 10006;

    @NotNull
    private final AnonymousPartySizeActions actions;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeActions;", "", "updatePartySize", "", AnonymousPartySizeAdapter.PARTY_SIZE, "", "updateClosedQueueMessage", "minus", "Landroid/widget/TextView;", "plus", "warningLayout", "Landroid/widget/LinearLayout;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AnonymousPartySizeActions {
        void updateClosedQueueMessage(@NotNull TextView minus, @NotNull TextView plus, @NotNull LinearLayout warningLayout);

        void updatePartySize(int partySize);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonAnonymousPartySizeBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonAnonymousPartySizeBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonAnonymousPartySizeBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousPartySizeViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonAnonymousPartySizeBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public AnonymousPartySizeViewHolder(@NotNull VqCommonAnonymousPartySizeBinding vqCommonAnonymousPartySizeBinding) {
            Intrinsics.checkNotNullParameter(vqCommonAnonymousPartySizeBinding, "binding");
            LinearLayout root = vqCommonAnonymousPartySizeBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonAnonymousPartySizeBinding;
        }

        @NotNull
        public final VqCommonAnonymousPartySizeBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/AnonymousPartySizeAdapter$AnonymousPartySizeViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "viewType", "", "minPartySize", "initialPartySize", "instructionText", "", "promptText", "<init>", "(IIILjava/lang/String;Ljava/lang/String;)V", "getMinPartySize", "()I", "getInstructionText", "()Ljava/lang/String;", "getPromptText", AnonymousPartySizeAdapter.PARTY_SIZE, "getPartySize", "setPartySize", "(I)V", "maxPartySize", "getMaxPartySize", "setMaxPartySize", "warningText", "getWarningText", "setWarningText", "(Ljava/lang/String;)V", "queueName", "getQueueName", "setQueueName", "getViewType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousPartySizeViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;

        @NotNull
        private final String instructionText;
        private int maxPartySize;
        private final int minPartySize;
        private int partySize;

        @NotNull
        private final String promptText;

        @NotNull
        private String queueName;
        private final int viewType;

        @NotNull
        private String warningText;

        public AnonymousPartySizeViewItem(int i, int i2, int i3, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "instructionText");
            Intrinsics.checkNotNullParameter(str2, "promptText");
            this.viewType = i;
            this.minPartySize = i2;
            this.instructionText = str;
            this.promptText = str2;
            this.partySize = i3;
            this.warningText = "";
            this.queueName = "";
        }

        @NotNull
        public final String getInstructionText() {
            return this.instructionText;
        }

        public final int getMaxPartySize() {
            return this.maxPartySize;
        }

        public final int getMinPartySize() {
            return this.minPartySize;
        }

        public final int getPartySize() {
            return this.partySize;
        }

        @NotNull
        public final String getPromptText() {
            return this.promptText;
        }

        @NotNull
        public final String getQueueName() {
            return this.queueName;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return this.viewType;
        }

        @NotNull
        public final String getWarningText() {
            return this.warningText;
        }

        public final void setMaxPartySize(int i) {
            this.maxPartySize = i;
        }

        public final void setPartySize(int i) {
            this.partySize = i;
        }

        public final void setQueueName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.queueName = str;
        }

        public final void setWarningText(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.warningText = str;
        }
    }

    public AnonymousPartySizeAdapter(@NotNull AnonymousPartySizeActions anonymousPartySizeActions, @NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(anonymousPartySizeActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.actions = anonymousPartySizeActions;
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(AnonymousPartySizeViewItem anonymousPartySizeViewItem, AnonymousPartySizeAdapter anonymousPartySizeAdapter, VqCommonAnonymousPartySizeBinding vqCommonAnonymousPartySizeBinding, AnonymousPartySizeViewHolder anonymousPartySizeViewHolder, View view) {
        if (anonymousPartySizeViewItem.getPartySize() < anonymousPartySizeViewItem.getMaxPartySize()) {
            anonymousPartySizeViewItem.setPartySize(anonymousPartySizeViewItem.getPartySize() + 1);
            anonymousPartySizeAdapter.actions.updatePartySize(anonymousPartySizeViewItem.getPartySize());
            vqCommonAnonymousPartySizeBinding.totalGuestsMinusIcon.setEnabled(true);
            vqCommonAnonymousPartySizeBinding.totalGuestsText.setText(String.valueOf(anonymousPartySizeViewItem.getPartySize()));
            anonymousPartySizeAdapter.setAccessibilityContentForButtons(anonymousPartySizeViewHolder, anonymousPartySizeViewItem);
            if (anonymousPartySizeViewItem.getPartySize() == anonymousPartySizeViewItem.getMaxPartySize()) {
                vqCommonAnonymousPartySizeBinding.totalGuestsPlusIcon.setEnabled(false);
                if (StringsKt.isBlank(anonymousPartySizeViewItem.getWarningText())) {
                    return;
                }
                vqCommonAnonymousPartySizeBinding.totalGuestsWarningContainer.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$1(AnonymousPartySizeViewItem anonymousPartySizeViewItem, AnonymousPartySizeAdapter anonymousPartySizeAdapter, VqCommonAnonymousPartySizeBinding vqCommonAnonymousPartySizeBinding, AnonymousPartySizeViewHolder anonymousPartySizeViewHolder, View view) {
        if (anonymousPartySizeViewItem.getPartySize() > anonymousPartySizeViewItem.getMinPartySize()) {
            anonymousPartySizeViewItem.setPartySize(anonymousPartySizeViewItem.getPartySize() - 1);
            anonymousPartySizeAdapter.actions.updatePartySize(anonymousPartySizeViewItem.getPartySize());
            vqCommonAnonymousPartySizeBinding.totalGuestsWarningContainer.setVisibility(8);
            vqCommonAnonymousPartySizeBinding.totalGuestsPlusIcon.setEnabled(true);
            vqCommonAnonymousPartySizeBinding.totalGuestsText.setText(String.valueOf(anonymousPartySizeViewItem.getPartySize()));
            anonymousPartySizeAdapter.setAccessibilityContentForButtons(anonymousPartySizeViewHolder, anonymousPartySizeViewItem);
            if (anonymousPartySizeViewItem.getPartySize() == anonymousPartySizeViewItem.getMinPartySize()) {
                vqCommonAnonymousPartySizeBinding.totalGuestsMinusIcon.setEnabled(false);
            }
            if (anonymousPartySizeViewItem.getPartySize() >= anonymousPartySizeViewItem.getMaxPartySize()) {
                vqCommonAnonymousPartySizeBinding.totalGuestsPlusIcon.setEnabled(false);
                if (StringsKt.isBlank(anonymousPartySizeViewItem.getWarningText())) {
                    return;
                }
                vqCommonAnonymousPartySizeBinding.totalGuestsWarningContainer.setVisibility(0);
            }
        }
    }

    private final void setAccessibilityContentForButtons(AnonymousPartySizeViewHolder holder, AnonymousPartySizeViewItem item) {
        VqCommonAnonymousPartySizeBinding binding = holder.getBinding();
        binding.totalGuestsPlusIcon.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyIncreaseGuest, MapsKt.mapOf(TuplesKt.to(PARTY_SIZE, String.valueOf(item.getPartySize()))), null, false, 12, null));
        binding.totalGuestsMinusIcon.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyDecreaseGuest, MapsKt.mapOf(TuplesKt.to(PARTY_SIZE, String.valueOf(item.getPartySize()))), null, false, 12, null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public AnonymousPartySizeViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonAnonymousPartySizeBinding vqCommonAnonymousPartySizeBindingInflate = VqCommonAnonymousPartySizeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonAnonymousPartySizeBindingInflate, "inflate(...)");
        return new AnonymousPartySizeViewHolder(vqCommonAnonymousPartySizeBindingInflate);
    }

    public void onBindViewHolder(@NotNull final AnonymousPartySizeViewHolder holder, @NotNull final AnonymousPartySizeViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final VqCommonAnonymousPartySizeBinding binding = holder.getBinding();
        binding.txtAnonQueueName.setVisibility(!StringsKt.isBlank(item.getQueueName()) ? 0 : 8);
        binding.txtAnonQueueName.setText(item.getQueueName());
        binding.instructionalText.setText(item.getInstructionText());
        binding.totalGuestsHeader.setText(item.getPromptText());
        binding.totalGuestsPlusIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CommonPlusIcon, null, 2, null));
        binding.totalGuestsMinusIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CommonMinusIcon, null, 2, null));
        binding.totalGuestsText.setText(String.valueOf(item.getPartySize()));
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(PARTY_SIZE, String.valueOf(item.getPartySize())));
        binding.totalGuestsMinusIcon.setEnabled(item.getPartySize() > item.getMinPartySize());
        binding.totalGuestsMinusIcon.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyDecreaseGuest, mapMapOf, null, false, 12, null));
        binding.totalGuestsPlusIcon.setEnabled(item.getPartySize() < item.getMaxPartySize());
        binding.totalGuestsPlusIcon.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyIncreaseGuest, mapMapOf, null, false, 12, null));
        binding.totalGuestsWarningIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CommonWarningIcon, null, 2, null));
        binding.totalGuestsWarningIcon.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, item.getWarningText())), null, false, 12, null));
        binding.totalGuestsWarningText.setText(item.getWarningText());
        if (item.getPartySize() >= item.getMaxPartySize() && !StringsKt.isBlank(item.getWarningText())) {
            binding.totalGuestsWarningContainer.setVisibility(0);
        } else {
            binding.totalGuestsWarningContainer.setVisibility(8);
        }
        binding.totalGuestsPlusIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.common.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnonymousPartySizeAdapter.onBindViewHolder$lambda$0$0(item, this, binding, holder, view);
            }
        });
        binding.totalGuestsMinusIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.common.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnonymousPartySizeAdapter.onBindViewHolder$lambda$0$1(item, this, binding, holder, view);
            }
        });
        this.actions.updatePartySize(item.getPartySize());
        AnonymousPartySizeActions anonymousPartySizeActions = this.actions;
        VqCommonAnonymousPartySizeBinding binding2 = holder.getBinding();
        TextView textView = binding2 != null ? binding2.totalGuestsMinusIcon : null;
        Intrinsics.checkNotNull(textView);
        VqCommonAnonymousPartySizeBinding binding3 = holder.getBinding();
        TextView textView2 = binding3 != null ? binding3.totalGuestsPlusIcon : null;
        Intrinsics.checkNotNull(textView2);
        VqCommonAnonymousPartySizeBinding binding4 = holder.getBinding();
        LinearLayout linearLayout = binding4 != null ? binding4.totalGuestsWarningContainer : null;
        Intrinsics.checkNotNull(linearLayout);
        anonymousPartySizeActions.updateClosedQueueMessage(textView, textView2, linearLayout);
    }
}
