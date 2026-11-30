package com.disney.wdpro.mmdp.changetheme.adapter;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.custom.selection.ThemeDeselectionListener;
import com.disney.wdpro.mmdp.changetheme.model.ThemeCardModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0017\u0018\u0019\u001a\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$DesignCategoryListViewHolder;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$DesignCategoryListViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$DesignCategoryListViewHolder;Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;)V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "selectionInformationObserver", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "getSelectionInformationObserver", "()Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "setSelectionInformationObserver", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;)V", "Companion", "SelectionInformationObserver", "Model", "DesignCategoryListViewHolder", "SelectionData", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class ThemeCategoryListDelegate implements c<DesignCategoryListViewHolder, Model> {
    public static final int VIEW_TYPE = 401;

    @Nullable
    private SelectionInformationObserver selectionInformationObserver;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u001c\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\n \u001d*\u0004\u0018\u00010 0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$DesignCategoryListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;", "Landroid/view/ViewGroup;", "parent", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "selectionInformationObserver", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;)V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "model", "", "bindModel", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;)V", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "theme", "onDesignSelected", "(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;)V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "getSelectionInformationObserver", "()Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter;", "horizontalDesignCategoryAdapter", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "horizontalLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "Landroidx/recyclerview/widget/RecyclerView;", "kotlin.jvm.PlatformType", "horizontalDesignList", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "categoryTitle", "Landroid/widget/TextView;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nThemeCategoryListDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThemeCategoryListDelegate.kt\ncom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$DesignCategoryListViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n295#2,2:82\n*S KotlinDebug\n*F\n+ 1 ThemeCategoryListDelegate.kt\ncom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$DesignCategoryListViewHolder\n*L\n58#1:82,2\n*E\n"})
    public static final class DesignCategoryListViewHolder extends RecyclerView.g0 implements HorizontalThemeCategoryAdapter.DesignSelectionListener {
        private final TextView categoryTitle;

        @NotNull
        private final HorizontalThemeCategoryAdapter horizontalDesignCategoryAdapter;
        private final RecyclerView horizontalDesignList;

        @NotNull
        private final LinearLayoutManager horizontalLayoutManager;

        @Nullable
        private Model model;

        @Nullable
        private final SelectionInformationObserver selectionInformationObserver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DesignCategoryListViewHolder(@NotNull ViewGroup viewGroup, @Nullable SelectionInformationObserver selectionInformationObserver) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_horizontal_design_list, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.selectionInformationObserver = selectionInformationObserver;
            HorizontalThemeCategoryAdapter horizontalThemeCategoryAdapter = new HorizontalThemeCategoryAdapter(this);
            this.horizontalDesignCategoryAdapter = horizontalThemeCategoryAdapter;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 0, false);
            this.horizontalLayoutManager = linearLayoutManager;
            RecyclerView recyclerViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.horizontalDesignList);
            this.horizontalDesignList = recyclerViewFindViewById;
            this.categoryTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.categoryTitle);
            recyclerViewFindViewById.setItemAnimator((RecyclerView.n) null);
            recyclerViewFindViewById.setAdapter(horizontalThemeCategoryAdapter);
            recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        }

        public final void bindModel(@NotNull Model model) {
            Object next;
            SelectionInformationObserver selectionInformationObserver;
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
            TextView textView = this.categoryTitle;
            Intrinsics.checkNotNull(textView, "null cannot be cast to non-null type android.widget.TextView");
            AccessibilityExtensionsKt.setTextWithContentDescriptionAsHeading(textView, model.getCategoryName());
            this.horizontalDesignCategoryAdapter.setItemsAndNotify(model.getListOfThemes());
            Iterator<T> it = model.getListOfThemes().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ThemeCardModel) next).getSelected());
            ThemeCardModel themeCardModel = (ThemeCardModel) next;
            if (themeCardModel == null || (selectionInformationObserver = this.selectionInformationObserver) == null) {
                return;
            }
            selectionInformationObserver.updateInitialSelectedTheme(new SelectionData(themeCardModel, model, this.horizontalDesignCategoryAdapter));
        }

        @Nullable
        public final SelectionInformationObserver getSelectionInformationObserver() {
            return this.selectionInformationObserver;
        }

        @Override // com.disney.wdpro.mmdp.changetheme.adapter.HorizontalThemeCategoryAdapter.DesignSelectionListener
        public void onDesignSelected(@NotNull ThemeCardModel theme) {
            SelectionInformationObserver selectionInformationObserver;
            Intrinsics.checkNotNullParameter(theme, "theme");
            Model model = this.model;
            if (model == null || (selectionInformationObserver = this.selectionInformationObserver) == null) {
                return;
            }
            selectionInformationObserver.onNewSelection(new SelectionData(theme, model, this.horizontalDesignCategoryAdapter));
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "categoryName", "", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "listOfThemes", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getCategoryName", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "Ljava/util/List;", "getListOfThemes", "()Ljava/util/List;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g {

        @NotNull
        private final MmdpAccessibilityText categoryName;

        @NotNull
        private final List<ThemeCardModel> listOfThemes;

        public Model(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull List<ThemeCardModel> list) {
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "categoryName");
            Intrinsics.checkNotNullParameter(list, "listOfThemes");
            this.categoryName = mmdpAccessibilityText;
            this.listOfThemes = list;
        }

        @NotNull
        public final MmdpAccessibilityText getCategoryName() {
            return this.categoryName;
        }

        @NotNull
        public final List<ThemeCardModel> getListOfThemes() {
            return this.listOfThemes;
        }

        public int getViewType() {
            return 401;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;", "", "selectedTheme", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "categoryModel", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "deselectionListener", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/ThemeDeselectionListener;", "<init>", "(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;Lcom/disney/wdpro/mmdp/changetheme/custom/selection/ThemeDeselectionListener;)V", "getSelectedTheme", "()Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "getCategoryModel", "()Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$Model;", "getDeselectionListener", "()Lcom/disney/wdpro/mmdp/changetheme/custom/selection/ThemeDeselectionListener;", "component1", "component2", "component3", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelectionData {

        @NotNull
        private final Model categoryModel;

        @NotNull
        private final ThemeDeselectionListener deselectionListener;

        @NotNull
        private final ThemeCardModel selectedTheme;

        public SelectionData(@NotNull ThemeCardModel themeCardModel, @NotNull Model model, @NotNull ThemeDeselectionListener themeDeselectionListener) {
            Intrinsics.checkNotNullParameter(themeCardModel, "selectedTheme");
            Intrinsics.checkNotNullParameter(model, "categoryModel");
            Intrinsics.checkNotNullParameter(themeDeselectionListener, "deselectionListener");
            this.selectedTheme = themeCardModel;
            this.categoryModel = model;
            this.deselectionListener = themeDeselectionListener;
        }

        public static /* synthetic */ SelectionData copy$default(SelectionData selectionData, ThemeCardModel themeCardModel, Model model, ThemeDeselectionListener themeDeselectionListener, int i, Object obj) {
            if ((i & 1) != 0) {
                themeCardModel = selectionData.selectedTheme;
            }
            if ((i & 2) != 0) {
                model = selectionData.categoryModel;
            }
            if ((i & 4) != 0) {
                themeDeselectionListener = selectionData.deselectionListener;
            }
            return selectionData.copy(themeCardModel, model, themeDeselectionListener);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ThemeCardModel getSelectedTheme() {
            return this.selectedTheme;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Model getCategoryModel() {
            return this.categoryModel;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ThemeDeselectionListener getDeselectionListener() {
            return this.deselectionListener;
        }

        @NotNull
        public final SelectionData copy(@NotNull ThemeCardModel selectedTheme, @NotNull Model categoryModel, @NotNull ThemeDeselectionListener deselectionListener) {
            Intrinsics.checkNotNullParameter(selectedTheme, "selectedTheme");
            Intrinsics.checkNotNullParameter(categoryModel, "categoryModel");
            Intrinsics.checkNotNullParameter(deselectionListener, "deselectionListener");
            return new SelectionData(selectedTheme, categoryModel, deselectionListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectionData)) {
                return false;
            }
            SelectionData selectionData = (SelectionData) other;
            return Intrinsics.areEqual(this.selectedTheme, selectionData.selectedTheme) && Intrinsics.areEqual(this.categoryModel, selectionData.categoryModel) && Intrinsics.areEqual(this.deselectionListener, selectionData.deselectionListener);
        }

        @NotNull
        public final Model getCategoryModel() {
            return this.categoryModel;
        }

        @NotNull
        public final ThemeDeselectionListener getDeselectionListener() {
            return this.deselectionListener;
        }

        @NotNull
        public final ThemeCardModel getSelectedTheme() {
            return this.selectedTheme;
        }

        public int hashCode() {
            return (((this.selectedTheme.hashCode() * 31) + this.categoryModel.hashCode()) * 31) + this.deselectionListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectionData(selectedTheme=" + this.selectedTheme + ", categoryModel=" + this.categoryModel + ", deselectionListener=" + this.deselectionListener + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "", "updateInitialSelectedTheme", "", "newData", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;", "onNewSelection", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface SelectionInformationObserver {
        void onNewSelection(@NotNull SelectionData newData);

        void updateInitialSelectedTheme(@NotNull SelectionData newData);
    }

    @Nullable
    public final SelectionInformationObserver getSelectionInformationObserver() {
        return this.selectionInformationObserver;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setSelectionInformationObserver(@Nullable SelectionInformationObserver selectionInformationObserver) {
        this.selectionInformationObserver = selectionInformationObserver;
    }

    @NotNull
    public DesignCategoryListViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DesignCategoryListViewHolder(parent, this.selectionInformationObserver);
    }

    public void onBindViewHolder(@NotNull DesignCategoryListViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bindModel(item);
    }
}
