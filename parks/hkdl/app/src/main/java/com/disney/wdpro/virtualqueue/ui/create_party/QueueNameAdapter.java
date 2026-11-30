package com.disney.wdpro.virtualqueue.ui.create_party;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.virtualqueue.databinding.VqCreatePartyQueueNameBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleAdapter;
import com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00132\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0003\u0014\u0015\u0013B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "<init>", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewHolder;Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Companion", "QueueNameViewItem", "QueueNameViewHolder", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class QueueNameAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<QueueNameViewHolder, QueueNameViewItem> {
    public static final int VIEW_TYPE = 10034;
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyQueueNameBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyQueueNameBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqCreatePartyQueueNameBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QueueNameViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;
        private final VqCreatePartyQueueNameBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public QueueNameViewHolder(VqCreatePartyQueueNameBinding vqCreatePartyQueueNameBinding) {
            Intrinsics.checkNotNullParameter(vqCreatePartyQueueNameBinding, "binding");
            LinearLayout root = vqCreatePartyQueueNameBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqCreatePartyQueueNameBinding;
        }

        public final VqCreatePartyQueueNameBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010*\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&¨\u0006+"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/create_party/QueueNameAdapter$QueueNameViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/AccessibleRecyclerViewItem;", "viewType", "", "<init>", "(I)V", "queueName", "", "getQueueName", "()Ljava/lang/String;", "setQueueName", "(Ljava/lang/String;)V", "heightRestrictions", "getHeightRestrictions", "setHeightRestrictions", "vqParkName", "getVqParkName", "setVqParkName", "vqParkLocatedAt", "getVqParkLocatedAt", "setVqParkLocatedAt", "vqSubParkName", "getVqSubParkName", "setVqSubParkName", "validOnDate", "getValidOnDate", "setValidOnDate", "howToEnterHeader", "getHowToEnterHeader", "setHowToEnterHeader", "howToEnterDescription", "getHowToEnterDescription", "setHowToEnterDescription", "showDivider", "", "getShowDivider", "()Z", "setShowDivider", "(Z)V", "hideVirtualQueueHeader", "getHideVirtualQueueHeader", "setHideVirtualQueueHeader", "getViewType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QueueNameViewItem extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;
        private boolean hideVirtualQueueHeader;
        private final int viewType;
        private String queueName = "";
        private String heightRestrictions = "";
        private String vqParkName = "";
        private String vqParkLocatedAt = "";
        private String vqSubParkName = "";
        private String validOnDate = "";
        private String howToEnterHeader = "";
        private String howToEnterDescription = "";
        private boolean showDivider = true;

        public QueueNameViewItem(int i) {
            this.viewType = i;
        }

        public final String getHeightRestrictions() {
            return this.heightRestrictions;
        }

        public final boolean getHideVirtualQueueHeader() {
            return this.hideVirtualQueueHeader;
        }

        public final String getHowToEnterDescription() {
            return this.howToEnterDescription;
        }

        public final String getHowToEnterHeader() {
            return this.howToEnterHeader;
        }

        public final String getQueueName() {
            return this.queueName;
        }

        public final boolean getShowDivider() {
            return this.showDivider;
        }

        public final String getValidOnDate() {
            return this.validOnDate;
        }

        @Override // com.disney.wdpro.virtualqueue.ui.common.AccessibleRecyclerViewItem
        public int getViewType() {
            return this.viewType;
        }

        public final String getVqParkLocatedAt() {
            return this.vqParkLocatedAt;
        }

        public final String getVqParkName() {
            return this.vqParkName;
        }

        public final String getVqSubParkName() {
            return this.vqSubParkName;
        }

        public final void setHeightRestrictions(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.heightRestrictions = str;
        }

        public final void setHideVirtualQueueHeader(boolean z) {
            this.hideVirtualQueueHeader = z;
        }

        public final void setHowToEnterDescription(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.howToEnterDescription = str;
        }

        public final void setHowToEnterHeader(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.howToEnterHeader = str;
        }

        public final void setQueueName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.queueName = str;
        }

        public final void setShowDivider(boolean z) {
            this.showDivider = z;
        }

        public final void setValidOnDate(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.validOnDate = str;
        }

        public final void setVqParkLocatedAt(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.vqParkLocatedAt = str;
        }

        public final void setVqParkName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.vqParkName = str;
        }

        public final void setVqSubParkName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.vqSubParkName = str;
        }
    }

    public QueueNameAdapter(VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        this.vqThemer = virtualQueueThemer;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, g gVar, List list) {
        super.onBindViewHolder(f0Var, gVar, list);
    }

    public QueueNameViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqCreatePartyQueueNameBinding vqCreatePartyQueueNameBindingInflate = VqCreatePartyQueueNameBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqCreatePartyQueueNameBindingInflate, "inflate(...)");
        return new QueueNameViewHolder(vqCreatePartyQueueNameBindingInflate);
    }

    public void onBindViewHolder(QueueNameViewHolder holder, QueueNameViewItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        VqCreatePartyQueueNameBinding binding = holder.getBinding();
        if (item.getHideVirtualQueueHeader()) {
            binding.virtualQ.setVisibility(8);
        } else {
            binding.virtualQ.setVisibility(0);
            binding.virtualQ.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.ReviewDetailsVQHeaderTitle, null, false, 6, null));
        }
        binding.queueName.setText(item.getQueueName());
        if (StringsKt.isBlank(item.getVqParkName())) {
            binding.queueParkTextView.setVisibility(8);
        } else {
            binding.queueParkTextView.setVisibility(0);
            binding.queueParkTextView.setText(item.getVqParkName());
        }
        if (StringsKt.isBlank(item.getVqSubParkName())) {
            binding.subParkContainer.setVisibility(8);
        } else {
            binding.subParkContainer.setVisibility(0);
            binding.queueSubParkTextView.setText(item.getVqSubParkName());
        }
        if (StringsKt.isBlank(item.getVqParkLocatedAt())) {
            binding.locatedAtTextView.setVisibility(8);
        } else {
            binding.locatedAtTextView.setVisibility(0);
            binding.locatedAtTextView.setText(item.getVqParkLocatedAt());
        }
        if (StringsKt.isBlank(item.getValidOnDate())) {
            binding.validOnText.setVisibility(8);
        } else {
            binding.validOnText.setVisibility(0);
            binding.validOnText.setText(item.getValidOnDate());
        }
        if (!StringsKt.isBlank(item.getHeightRestrictions())) {
            binding.heightRestrictions.setVisibility(0);
            binding.heightRestrictions.setText(item.getHeightRestrictions());
            binding.heightRestrictions.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.CreatePartyGuestMustBeAccessibility, MapsKt.mapOf(TuplesKt.to("heightRestriction", StringsKt.replace$default(item.getHeightRestrictions(), VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueInchesToReplaceAccessibility, null, false, 6, null), VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueInchesAccessibility, null, false, 6, null), false, 4, (Object) null))), null, false, 12, null));
        } else {
            binding.heightRestrictions.setVisibility(8);
        }
        if (!StringsKt.isBlank(item.getHowToEnterDescription())) {
            binding.howToEnter.setVisibility(0);
            binding.howToEnterTitle.setText(item.getHowToEnterHeader());
            binding.howToEnterDetail.setText(item.getHowToEnterDescription());
            binding.howToEnter.setContentDescription(item.getHowToEnterHeader() + " " + item.getHowToEnterDescription());
        } else {
            binding.howToEnter.setVisibility(8);
        }
        binding.queueName.setContentDescription(item.getQueueName());
        binding.bottomDivider.setVisibility(item.getShowDivider() ? 0 : 8);
    }
}
