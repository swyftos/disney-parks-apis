package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dinecheckin.ext.ViewExtKt;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.CategoryHeaderItemBinding;
import com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001aB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", ScanAndGoApiPathConstants.PATH_ITEM, "", "getHeaderTitle", "(Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;)Ljava/lang/String;", "getSelectUpTo", "holder", "headerTitle", "selectUpTo", "", "setUpAccessibility", "(Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewHolder;Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewHolder;", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewHolder;Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "CategoryTabSupportedSectionHeaderViewType", "CategoryTabSupportedSectionHeaderViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoryTabSupportedSectionHeaderAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryTabSupportedSectionHeaderAdapter.kt\ncom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,90:1\n257#2,2:91\n*S KotlinDebug\n*F\n+ 1 CategoryTabSupportedSectionHeaderAdapter.kt\ncom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter\n*L\n48#1:91,2\n*E\n"})
public final class CategoryTabSupportedSectionHeaderAdapter implements com.disney.wdpro.commons.adapter.c<CategoryTabSupportedSectionHeaderViewHolder, CategoryTabSupportedSectionHeaderViewType> {
    public static final long CATEGORY_HEADER_TITLE_DELAY_MILLIS = 1000;
    public static final int CATEGORY_TAB_SUPPORTED_SECTION_HEADER_VIEW_TYPE = 10001;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CategoryTabSupportedSectionHeaderViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final CategoryHeaderItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CategoryTabSupportedSectionHeaderViewHolder(@NotNull CategoryHeaderItemBinding categoryHeaderItemBinding) {
            super(categoryHeaderItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(categoryHeaderItemBinding, "binding");
            this.binding = categoryHeaderItemBinding;
        }

        @NotNull
        public final CategoryHeaderItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/interfaces/CategoryTabInfo;", "", "header", "", "categoryTabPosition", "<init>", "(Ljava/lang/String;I)V", "getViewType", "()I", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "I", "getCategoryTabPosition", "setCategoryTabPosition", "(I)V", "selectionLimit", "getSelectionLimit", "setSelectionLimit", "", "announceAccessibility", "Z", "getAnnounceAccessibility$recommender_lib_release", "()Z", "setAnnounceAccessibility$recommender_lib_release", "(Z)V", "itemCount", "getItemCount", "setItemCount", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CategoryTabSupportedSectionHeaderViewType implements com.disney.wdpro.commons.adapter.g, CategoryTabInfo {
        public static final int $stable = 8;
        private boolean announceAccessibility;
        private int categoryTabPosition;

        @NotNull
        private final String header;
        private int itemCount;
        private int selectionLimit;

        public CategoryTabSupportedSectionHeaderViewType(@NotNull String str, int i) {
            Intrinsics.checkNotNullParameter(str, "header");
            this.header = str;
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

        @NotNull
        public final String getHeader() {
            return this.header;
        }

        public final int getItemCount() {
            return this.itemCount;
        }

        public final int getSelectionLimit() {
            return this.selectionLimit;
        }

        public int getViewType() {
            return CategoryTabSupportedSectionHeaderAdapter.CATEGORY_TAB_SUPPORTED_SECTION_HEADER_VIEW_TYPE;
        }

        public final void setAnnounceAccessibility$recommender_lib_release(boolean z) {
            this.announceAccessibility = z;
        }

        @Override // com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo
        public void setCategoryTabPosition(int i) {
            this.categoryTabPosition = i;
        }

        public final void setItemCount(int i) {
            this.itemCount = i;
        }

        public final void setSelectionLimit(int i) {
            this.selectionLimit = i;
        }
    }

    public CategoryTabSupportedSectionHeaderAdapter(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
    }

    private final String getHeaderTitle(CategoryTabSupportedSectionHeaderViewType item) {
        return this.recommenderThemer.getString(MerlinStringType.ExperiencesAccessibilityHeader, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", item.getHeader()), TuplesKt.to("total", Integer.valueOf(item.getItemCount()))}));
    }

    private final String getSelectUpTo(CategoryTabSupportedSectionHeaderViewType item) {
        return this.recommenderThemer.getString(MerlinStringType.ExperiencesHeaderCategoryLimit, MapsKt.mapOf(TuplesKt.to("limit", Integer.valueOf(item.getSelectionLimit()))));
    }

    private final void setUpAccessibility(CategoryTabSupportedSectionHeaderViewHolder holder, CategoryTabSupportedSectionHeaderViewType item, String headerTitle, String selectUpTo) {
        com.disney.wdpro.support.util.b.D(holder.getBinding().categoryHeaderTitle, headerTitle, Boolean.TRUE);
        com.disney.wdpro.support.util.b.C(holder.getBinding().categoryHeaderMessage, selectUpTo);
        if (item.getAnnounceAccessibility()) {
            item.setAnnounceAccessibility$recommender_lib_release(false);
            final TextView textView = holder.getBinding().categoryHeaderTitle;
            textView.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.ui.common.a
                @Override // java.lang.Runnable
                public final void run() {
                    CategoryTabSupportedSectionHeaderAdapter.setUpAccessibility$lambda$0$0(textView);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpAccessibility$lambda$0$0(TextView textView) {
        Intrinsics.checkNotNull(textView);
        ViewExtKt.sendAccessibilityFocus(textView);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CategoryTabSupportedSectionHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CategoryHeaderItemBinding categoryHeaderItemBindingInflate = CategoryHeaderItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(categoryHeaderItemBindingInflate, "inflate(...)");
        return new CategoryTabSupportedSectionHeaderViewHolder(categoryHeaderItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull CategoryTabSupportedSectionHeaderViewHolder holder, @NotNull CategoryTabSupportedSectionHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        CategoryHeaderItemBinding binding = holder.getBinding();
        String headerTitle = getHeaderTitle(item);
        String selectUpTo = getSelectUpTo(item);
        binding.categoryHeaderTitle.setText(item.getHeader());
        binding.categoryHeaderMessage.setText(selectUpTo);
        TextView textView = binding.categoryHeaderMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "categoryHeaderMessage");
        textView.setVisibility(item.getSelectionLimit() > 0 ? 0 : 8);
        setUpAccessibility(holder, item, headerTitle, selectUpTo);
    }
}
