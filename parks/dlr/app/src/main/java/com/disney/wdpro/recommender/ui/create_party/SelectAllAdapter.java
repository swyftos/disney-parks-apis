package com.disney.wdpro.recommender.ui.create_party;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.databinding.CommonSelectAllBinding;
import com.disney.wdpro.recommender.ui.create_party.SelectAllAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00182\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004\u0019\u001a\u001b\u0018B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewHolder;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewType;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllActions;", "actions", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "<init>", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllActions;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "holder", "", "updateAccessibility", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewHolder;", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewHolder;Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewType;)V", "Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "SelectAllActions", "SelectAllViewType", "SelectAllViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SelectAllAdapter extends AccessibleAdapter implements c<SelectAllViewHolder, SelectAllViewType> {
    public static final int VIEW_TYPE = 10000;

    @NotNull
    private final SelectAllActions actions;

    @NotNull
    private final RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllActions;", "", "onSelectAllStateChange", "", "selected", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface SelectAllActions {
        void onSelectAllStateChange(boolean selected);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewHolder;", "Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter$CreatePartyViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/CommonSelectAllBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CommonSelectAllBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CommonSelectAllBinding;", "requestFocusAndAnnounceChange", "", "accessibilityCustomAnnouncement", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectAllViewHolder extends CreatePartyMainAdapter.CreatePartyViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final CommonSelectAllBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectAllViewHolder(@NotNull CommonSelectAllBinding commonSelectAllBinding) {
            Intrinsics.checkNotNullParameter(commonSelectAllBinding, "binding");
            CardView root = commonSelectAllBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = commonSelectAllBinding;
        }

        @NotNull
        public final CommonSelectAllBinding getBinding() {
            return this.binding;
        }

        public final void requestFocusAndAnnounceChange(@NotNull String accessibilityCustomAnnouncement) {
            Intrinsics.checkNotNullParameter(accessibilityCustomAnnouncement, "accessibilityCustomAnnouncement");
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewUtils.accessibilityFocus(view);
            ((RecyclerView.g0) this).itemView.announceForAccessibility(accessibilityCustomAnnouncement);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectAllAdapter$SelectAllViewType;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "<init>", "()V", "selected", "", "getSelected", "()Z", "setSelected", "(Z)V", "disabled", "getDisabled", "setDisabled", "getViewType", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectAllViewType extends AccessibleRecyclerViewItem {
        public static final int $stable = 8;
        private boolean disabled;
        private boolean selected = true;

        public final boolean getDisabled() {
            return this.disabled;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return SelectAllAdapter.VIEW_TYPE;
        }

        public final void setDisabled(boolean z) {
            this.disabled = z;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }
    }

    public SelectAllAdapter(@NotNull SelectAllActions selectAllActions, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(selectAllActions, "actions");
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        this.actions = selectAllActions;
        this.themer = recommenderThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(CommonSelectAllBinding commonSelectAllBinding, SelectAllAdapter selectAllAdapter, SelectAllViewType selectAllViewType, SelectAllViewHolder selectAllViewHolder, View view) {
        CheckBox checkBox = commonSelectAllBinding.checkBox;
        checkBox.setChecked(!checkBox.isChecked());
        selectAllAdapter.actions.onSelectAllStateChange(commonSelectAllBinding.checkBox.isChecked());
        selectAllViewType.setSelected(commonSelectAllBinding.checkBox.isChecked());
        selectAllAdapter.updateAccessibility(selectAllViewHolder);
    }

    private final void updateAccessibility(SelectAllViewHolder holder) {
        holder.getBinding().selectAllCardview.setContentDescription(this.themer.getString(MerlinStringType.CommonAccessibilityCheckbox, MapsKt.mapOf(new Pair[]{TuplesKt.to("checked", holder.getBinding().checkBox.isChecked() ? this.themer.getString(MerlinStringType.CommonAccessibilityChecked) : this.themer.getString(MerlinStringType.CommonAccessibilityUnchecked)), TuplesKt.to("text", holder.getBinding().textView.getText().toString())})));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SelectAllViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommonSelectAllBinding commonSelectAllBindingInflate = CommonSelectAllBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(commonSelectAllBindingInflate, "inflate(...)");
        return new SelectAllViewHolder(commonSelectAllBindingInflate);
    }

    public void onBindViewHolder(@NotNull final SelectAllViewHolder holder, @NotNull final SelectAllViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        final CommonSelectAllBinding binding = holder.getBinding();
        binding.textView.setText(this.themer.getString(MerlinStringType.CreatePartySelectAllDescription));
        binding.selectAllCardview.setOnClickListener(new View.OnClickListener() { // from class: q50.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectAllAdapter.onBindViewHolder$lambda$0$0(binding, this, item, holder, view);
            }
        });
        if (item.getDisabled()) {
            item.setSelected(false);
            binding.checkBox.setEnabled(false);
            binding.selectAllCardview.setEnabled(false);
        }
        binding.checkBox.setChecked(item.getSelected());
        updateAccessibility(holder);
    }
}
