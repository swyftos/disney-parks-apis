package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.databinding.VqCommonGuestSelectItemBinding;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuestType;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \"2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0005#$%\"&B9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006'"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$LinkedGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "", "isTripsEnabled", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Z)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$LinkedGuestViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$LinkedGuestViewHolder;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Z", "Companion", "SelectLinkedGuestActions", "SelectLinkedGuestViewItem", "LinkedGuestViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectLinkedGuestAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<LinkedGuestViewHolder, SelectLinkedGuestViewItem> {
    public static final int VIEW_TYPE = 10001;

    @NotNull
    private final SelectLinkedGuestActions actions;

    @NotNull
    private final Context context;
    private final boolean isTripsEnabled;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "tripsFeatureFlag", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter;", "create", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final LinkedGuestUtils linkedGuestUtils;

        @NotNull
        private final com.disney.wdpro.commons.n parkAppConfiguration;

        @NotNull
        private final VQTripsFeatureFlag tripsFeatureFlag;

        @Inject
        public Factory(@NotNull com.disney.wdpro.commons.n nVar, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull VQTripsFeatureFlag vQTripsFeatureFlag) {
            Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            Intrinsics.checkNotNullParameter(vQTripsFeatureFlag, "tripsFeatureFlag");
            this.parkAppConfiguration = nVar;
            this.linkedGuestUtils = linkedGuestUtils;
            this.tripsFeatureFlag = vQTripsFeatureFlag;
        }

        @NotNull
        public final SelectLinkedGuestAdapter create(@NotNull Context context, @NotNull SelectLinkedGuestActions actions, @NotNull VirtualQueueThemer vqThemer) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            return new SelectLinkedGuestAdapter(context, actions, vqThemer, this.parkAppConfiguration, this.linkedGuestUtils, this.tripsFeatureFlag.isTripsCreatePartyEnabled());
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$LinkedGuestViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCommonGuestSelectItemBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCommonGuestSelectItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCommonGuestSelectItemBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LinkedGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqCommonGuestSelectItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public LinkedGuestViewHolder(@NotNull VqCommonGuestSelectItemBinding vqCommonGuestSelectItemBinding) {
            Intrinsics.checkNotNullParameter(vqCommonGuestSelectItemBinding, "binding");
            ConstraintLayout root = vqCommonGuestSelectItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCommonGuestSelectItemBinding;
        }

        @NotNull
        public final VqCommonGuestSelectItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "", "guestSelectionUpdated", "", "item", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "hasReachedMaxParty", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SelectLinkedGuestActions {
        void guestSelectionUpdated(@NotNull SelectLinkedGuestViewItem item);

        boolean hasReachedMaxParty();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u001f\u001a\u00020\u0005H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019¨\u0006!"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "guest", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "index", "", "sectionTotal", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;II)V", "getGuest", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "setGuest", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;)V", "getIndex", "()I", "setIndex", "(I)V", "getSectionTotal", "setSectionTotal", "value", "", "selected", "getSelected", "()Z", "setSelected", "(Z)V", "preventChanges", "getPreventChanges$annotations", "()V", "getPreventChanges", "setPreventChanges", "getViewType", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectLinkedGuestViewItem extends AccessibleRecyclerViewItem {

        @NotNull
        private LinkedGuest guest;
        private int index;
        private boolean preventChanges;
        private int sectionTotal;
        private boolean selected;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem$Companion;", "", "<init>", "()V", "sortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "Lkotlin/Comparator;", "getSortComparator", "()Ljava/util/Comparator;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int _get_sortComparator_$lambda$0(SelectLinkedGuestViewItem selectLinkedGuestViewItem, SelectLinkedGuestViewItem selectLinkedGuestViewItem2) {
                return LinkedGuestUtils.INSTANCE.getSortComparator().compare(selectLinkedGuestViewItem.getGuest(), selectLinkedGuestViewItem2.getGuest());
            }

            @NotNull
            public final Comparator<SelectLinkedGuestViewItem> getSortComparator() {
                return new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.common.p
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.Companion._get_sortComparator_$lambda$0((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj, (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj2);
                    }
                };
            }

            private Companion() {
            }
        }

        public SelectLinkedGuestViewItem(@NotNull LinkedGuest linkedGuest, int i, int i2) {
            Intrinsics.checkNotNullParameter(linkedGuest, "guest");
            this.guest = linkedGuest;
            this.index = i;
            this.sectionTotal = i2;
            this.selected = true;
        }

        public static /* synthetic */ void getPreventChanges$annotations() {
        }

        @NotNull
        public final LinkedGuest getGuest() {
            return this.guest;
        }

        public final int getIndex() {
            return this.index;
        }

        public final boolean getPreventChanges() {
            return this.preventChanges;
        }

        public final int getSectionTotal() {
            return this.sectionTotal;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return 10001;
        }

        public final void setGuest(@NotNull LinkedGuest linkedGuest) {
            Intrinsics.checkNotNullParameter(linkedGuest, "<set-?>");
            this.guest = linkedGuest;
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public final void setPreventChanges(boolean z) {
            this.preventChanges = z;
        }

        public final void setSectionTotal(int i) {
            this.sectionTotal = i;
        }

        public final void setSelected(boolean z) {
            if (this.preventChanges || this.selected == z) {
                return;
            }
            this.selected = z;
            this.preventChanges = true;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.preventChanges = false;
                }
            }, 300L);
        }
    }

    public SelectLinkedGuestAdapter(@NotNull Context context, @NotNull SelectLinkedGuestActions selectLinkedGuestActions, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull com.disney.wdpro.commons.n nVar, @NotNull LinkedGuestUtils linkedGuestUtils, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectLinkedGuestActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        this.context = context;
        this.actions = selectLinkedGuestActions;
        this.vqThemer = virtualQueueThemer;
        this.parkAppConfiguration = nVar;
        this.linkedGuestUtils = linkedGuestUtils;
        this.isTripsEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(SelectLinkedGuestAdapter selectLinkedGuestAdapter, SelectLinkedGuestViewItem selectLinkedGuestViewItem, VqCommonGuestSelectItemBinding vqCommonGuestSelectItemBinding, View view) {
        if (selectLinkedGuestAdapter.actions.hasReachedMaxParty() && !selectLinkedGuestViewItem.getSelected()) {
            vqCommonGuestSelectItemBinding.guestCheckBox.setEnabled(false);
        } else {
            if (selectLinkedGuestViewItem.getPreventChanges()) {
                return;
            }
            CheckBox checkBox = vqCommonGuestSelectItemBinding.guestCheckBox;
            checkBox.setChecked(!checkBox.isChecked());
            selectLinkedGuestViewItem.setSelected(vqCommonGuestSelectItemBinding.guestCheckBox.isChecked());
            selectLinkedGuestAdapter.actions.guestSelectionUpdated(selectLinkedGuestViewItem);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LinkedGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCommonGuestSelectItemBinding vqCommonGuestSelectItemBindingInflate = VqCommonGuestSelectItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCommonGuestSelectItemBindingInflate, "inflate(...)");
        return new LinkedGuestViewHolder(vqCommonGuestSelectItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull LinkedGuestViewHolder holder, @NotNull final SelectLinkedGuestViewItem item) throws NoWhenBranchMatchedException {
        int i;
        String strAccessibilityName;
        String string$default;
        String string$default2;
        String string$default3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z = this.actions.hasReachedMaxParty() && !item.getSelected();
        final VqCommonGuestSelectItemBinding binding = holder.getBinding();
        binding.guestName.setText(this.linkedGuestUtils.displayNameFull(item.getGuest(), this.vqThemer));
        binding.guestCheckBox.setButtonDrawable(R.drawable.vq_checkbox);
        binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.common.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectLinkedGuestAdapter.onBindViewHolder$lambda$0$0(this.a, item, binding, view);
            }
        });
        binding.guestCheckBox.setEnabled(!z);
        if (this.isTripsEnabled && z) {
            i = R.color.vq_hyperion_cool_gray_700;
        } else {
            i = R.color.vq_hyperion_slate_900;
        }
        binding.guestName.setTextColor(this.context.getColor(i));
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), VirtualQueueConstants.DLR)) {
            if (item.getGuest().getType() == LinkedGuestType.TICKET) {
                strAccessibilityName = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.TicketFor, null, false, 6, null) + VirtualQueueConstants.SPACE + this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer);
            } else {
                strAccessibilityName = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.PassFor, null, false, 6, null) + VirtualQueueConstants.SPACE + this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer);
            }
        } else {
            strAccessibilityName = this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer);
        }
        if (item.getSelected()) {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestCheckedAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", strAccessibilityName), TuplesKt.to("instance", Integer.valueOf(item.getIndex())), TuplesKt.to("total", Integer.valueOf(item.getSectionTotal()))}), null, false, 12, null);
        } else {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestUncheckedAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", strAccessibilityName), TuplesKt.to("instance", Integer.valueOf(item.getIndex())), TuplesKt.to("total", Integer.valueOf(item.getSectionTotal()))}), null, false, 12, null);
        }
        if (this.isTripsEnabled) {
            string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestTripVQRowAccessibilityFormat, null, false, 6, null);
        } else {
            string$default2 = "";
        }
        if (!StringsKt.isBlank(string$default2)) {
            if (item.getSelected()) {
                string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartySelectedAccessibility, null, false, 6, null);
            } else {
                string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyUnselectedAccessibility, null, false, 6, null);
            }
            string$default = VirtualQueueThemer.INSTANCE.replaceTokens(string$default2, MapsKt.mapOf(new Pair[]{TuplesKt.to("instance", Integer.valueOf(item.getIndex())), TuplesKt.to("total", Integer.valueOf(item.getSectionTotal())), TuplesKt.to("name", strAccessibilityName), TuplesKt.to("state", string$default3)}));
        }
        handleAccessibilityUpdate(string$default, holder, item);
        binding.guestCheckBox.setChecked(item.getSelected());
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        LinkedGuest guest = item.getGuest();
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        LinkedGuestUtils.setGuestImage$default(linkedGuestUtils, guest, view, this.vqThemer, false, 8, null);
        if (this.isTripsEnabled) {
            float f = z ? 0.5f : 1.0f;
            holder.getBinding().guestIcon.setAlpha(f);
            holder.getBinding().guestPeptasiaIcon.setAlpha(f);
        }
    }

    public /* synthetic */ SelectLinkedGuestAdapter(Context context, SelectLinkedGuestActions selectLinkedGuestActions, VirtualQueueThemer virtualQueueThemer, com.disney.wdpro.commons.n nVar, LinkedGuestUtils linkedGuestUtils, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, selectLinkedGuestActions, virtualQueueThemer, nVar, linkedGuestUtils, (i & 32) != 0 ? false : z);
    }
}
