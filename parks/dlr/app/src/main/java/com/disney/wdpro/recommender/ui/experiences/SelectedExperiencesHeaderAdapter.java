package com.disney.wdpro.recommender.ui.experiences;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.databinding.SelectedExperiencesHeaderItemBinding;
import com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo;
import com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter;", "Lcom/disney/wdpro/recommender/ui/sticky_headers/ViewTypeStickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter$SelectedExperiencesHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter$SelectedExperiencesHeaderViewType;", "context", "Landroid/content/Context;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "setUpAccessibility", "onBindStickyHeaderViewHolder", "type", "SelectedExperiencesHeaderViewType", "SelectedExperiencesHeaderViewHolder", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SelectedExperiencesHeaderAdapter implements ViewTypeStickyHeaderDelegateAdapter<SelectedExperiencesHeaderViewHolder, SelectedExperiencesHeaderViewType> {
    public static final long POST_DELAYED_1000_MS = 1000;
    public static final long POST_DELAYED_500_MS = 500;
    public static final int SELECTED_EXPERIENCES_HEADER_VIEW_TYPE = 1015;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter$SelectedExperiencesHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/SelectedExperiencesHeaderItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/SelectedExperiencesHeaderItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/SelectedExperiencesHeaderItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/SelectedExperiencesHeaderItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectedExperiencesHeaderViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final SelectedExperiencesHeaderItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedExperiencesHeaderViewHolder(@NotNull SelectedExperiencesHeaderItemBinding selectedExperiencesHeaderItemBinding) {
            super(selectedExperiencesHeaderItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(selectedExperiencesHeaderItemBinding, "binding");
            this.binding = selectedExperiencesHeaderItemBinding;
        }

        @NotNull
        public final SelectedExperiencesHeaderItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter$SelectedExperiencesHeaderViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/interfaces/CategoryTabInfo;", "", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;", "selectedItems", "", "categoryTabPosition", "<init>", "(Ljava/util/List;I)V", "getViewType", "()I", "Ljava/util/List;", "getSelectedItems", "()Ljava/util/List;", "setSelectedItems", "(Ljava/util/List;)V", "I", "getCategoryTabPosition", "setCategoryTabPosition", "(I)V", "", "announceAccessibility", "Z", "getAnnounceAccessibility$recommender_lib_release", "()Z", "setAnnounceAccessibility$recommender_lib_release", "(Z)V", "itemLimit", "getItemLimit", "setItemLimit", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectedExperiencesHeaderViewType implements g, CategoryTabInfo {
        public static final int $stable = 8;
        private boolean announceAccessibility;
        private int categoryTabPosition;
        private int itemLimit;

        @NotNull
        private List<ExperiencesItemAdapter.ExperiencesItemViewType> selectedItems;

        public SelectedExperiencesHeaderViewType(@NotNull List<ExperiencesItemAdapter.ExperiencesItemViewType> list, int i) {
            Intrinsics.checkNotNullParameter(list, "selectedItems");
            this.selectedItems = list;
            this.categoryTabPosition = i;
        }

        /* JADX INFO: renamed from: getAnnounceAccessibility$recommender_lib_release, reason: from getter */
        public final boolean getAnnounceAccessibility() {
            return this.announceAccessibility;
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo
        public int getCategoryTabPosition() {
            return this.categoryTabPosition;
        }

        public final int getItemLimit() {
            return this.itemLimit;
        }

        @NotNull
        public final List<ExperiencesItemAdapter.ExperiencesItemViewType> getSelectedItems() {
            return this.selectedItems;
        }

        public int getViewType() {
            return SelectedExperiencesHeaderAdapter.SELECTED_EXPERIENCES_HEADER_VIEW_TYPE;
        }

        public final void setAnnounceAccessibility$recommender_lib_release(boolean z) {
            this.announceAccessibility = z;
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo
        public void setCategoryTabPosition(int i) {
            this.categoryTabPosition = i;
        }

        public final void setItemLimit(int i) {
            this.itemLimit = i;
        }

        public final void setSelectedItems(@NotNull List<ExperiencesItemAdapter.ExperiencesItemViewType> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.selectedItems = list;
        }
    }

    public SelectedExperiencesHeaderAdapter(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final void setUpAccessibility(final SelectedExperiencesHeaderViewHolder holder, SelectedExperiencesHeaderViewType item) {
        if (item.getAnnounceAccessibility()) {
            item.setAnnounceAccessibility$recommender_lib_release(false);
            LinearLayout root = holder.getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewUtils.postDelayed(root, 500L, new Function0() { // from class: com.disney.wdpro.recommender.ui.experiences.b
                public final Object invoke() {
                    return SelectedExperiencesHeaderAdapter.setUpAccessibility$lambda$0(holder);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpAccessibility$lambda$0(final SelectedExperiencesHeaderViewHolder selectedExperiencesHeaderViewHolder) {
        selectedExperiencesHeaderViewHolder.getBinding().selectedExperiencesHeaderTitle.sendAccessibilityEvent(8);
        LinearLayout root = selectedExperiencesHeaderViewHolder.getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewUtils.postDelayed(root, 1000L, new Function0() { // from class: com.disney.wdpro.recommender.ui.experiences.c
            public final Object invoke() {
                return SelectedExperiencesHeaderAdapter.setUpAccessibility$lambda$0$0(selectedExperiencesHeaderViewHolder);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpAccessibility$lambda$0$0(SelectedExperiencesHeaderViewHolder selectedExperiencesHeaderViewHolder) {
        selectedExperiencesHeaderViewHolder.getBinding().selectedExperiencesHeaderTitle.setContentDescription(selectedExperiencesHeaderViewHolder.getBinding().selectedExperiencesHeaderTitle.getText());
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(@Nullable SelectedExperiencesHeaderViewHolder holder, @Nullable SelectedExperiencesHeaderViewType type) {
        if (holder == null || type == null) {
            return;
        }
        onBindViewHolder(holder, type);
    }

    @Override // com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    @NotNull
    public SelectedExperiencesHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SelectedExperiencesHeaderItemBinding selectedExperiencesHeaderItemBindingInflate = SelectedExperiencesHeaderItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(selectedExperiencesHeaderItemBindingInflate, "inflate(...)");
        return new SelectedExperiencesHeaderViewHolder(selectedExperiencesHeaderItemBindingInflate);
    }

    @Override // com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter
    public void onBindViewHolder(@NotNull SelectedExperiencesHeaderViewHolder holder, @NotNull SelectedExperiencesHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.getBinding().selectedExperiencesHeaderTitle.setText(this.recommenderThemer.getString(MerlinStringType.ExperiencesSelectionsHeader, MapsKt.mapOf(TuplesKt.to("numSelections", String.valueOf(item.getSelectedItems().size())))));
        setUpAccessibility(holder, item);
        holder.getBinding().selectionsDescription.setText(this.recommenderThemer.getString(item.getSelectedItems().size() == 0 ? MerlinStringType.ExperiencesSelectionsDescription : MerlinStringType.ExperiencesSelectionsDescriptionSelected, MapsKt.mapOf(TuplesKt.to("numExperiences", String.valueOf(item.getItemLimit())))));
    }
}
