package com.disney.wdpro.mmdp.changetheme.custom.selection;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate;
import com.disney.wdpro.mmdp.changetheme.model.ThemeCardModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001&B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010#R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010#R$\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionInformationObserver;", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignSelectionBehavior;", "selectionBehavior", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignDeSelectionBehavior;", "deselectionBehavior", "<init>", "(Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignSelectionBehavior;Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignDeSelectionBehavior;)V", "Landroidx/recyclerview/widget/RecyclerView;", "categoryRecyclerView", "Landroidx/recyclerview/widget/RecyclerView$q;", "categoryLayoutManager", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "categoryAdapter", "", "initDesignChoiceHandler", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$q;Lcom/disney/wdpro/commons/adapter/e;)V", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler$NewSelectionObserver;", "observer", "addSelectionObserver", "(Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler$NewSelectionObserver;)V", "clearObservers", "()V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;", "newData", "updateInitialSelectedTheme", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;)V", "onNewSelection", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignSelectionBehavior;", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignDeSelectionBehavior;", "", "selectionObservers", "Ljava/util/List;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "selection", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;", "NewSelectionObserver", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionBehaviors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionBehaviors.kt\ncom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1869#2,2:135\n*S KotlinDebug\n*F\n+ 1 SelectionBehaviors.kt\ncom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler\n*L\n64#1:135,2\n*E\n"})
public final class DesignChoiceChangeHandler implements ThemeCategoryListDelegate.SelectionInformationObserver {

    @Nullable
    private WeakReference<e<g>> categoryAdapter;

    @Nullable
    private WeakReference<RecyclerView.q> categoryLayoutManager;

    @Nullable
    private WeakReference<RecyclerView> categoryRecyclerView;

    @NotNull
    private final DesignDeSelectionBehavior deselectionBehavior;

    @Nullable
    private ThemeCategoryListDelegate.SelectionData selection;

    @NotNull
    private final DesignSelectionBehavior selectionBehavior;

    @NotNull
    private final List<NewSelectionObserver> selectionObservers;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignChoiceChangeHandler$NewSelectionObserver;", "", "onNewSelection", "", "theme", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface NewSelectionObserver {
        void onNewSelection(@NotNull ThemeCardModel theme);
    }

    @Inject
    public DesignChoiceChangeHandler(@NotNull DesignSelectionBehavior designSelectionBehavior, @NotNull DesignDeSelectionBehavior designDeSelectionBehavior) {
        Intrinsics.checkNotNullParameter(designSelectionBehavior, "selectionBehavior");
        Intrinsics.checkNotNullParameter(designDeSelectionBehavior, "deselectionBehavior");
        this.selectionBehavior = designSelectionBehavior;
        this.deselectionBehavior = designDeSelectionBehavior;
        this.selectionObservers = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNewSelection$lambda$1(DesignChoiceChangeHandler designChoiceChangeHandler) {
        designChoiceChangeHandler.deselectionBehavior.onDesignDeselected(designChoiceChangeHandler.selection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNewSelection$lambda$2(DesignChoiceChangeHandler designChoiceChangeHandler, ThemeCategoryListDelegate.SelectionData selectionData) {
        DesignSelectionBehavior designSelectionBehavior = designChoiceChangeHandler.selectionBehavior;
        WeakReference<RecyclerView> weakReference = designChoiceChangeHandler.categoryRecyclerView;
        RecyclerView recyclerView = weakReference != null ? weakReference.get() : null;
        WeakReference<RecyclerView.q> weakReference2 = designChoiceChangeHandler.categoryLayoutManager;
        RecyclerView.q qVar = weakReference2 != null ? weakReference2.get() : null;
        WeakReference<e<g>> weakReference3 = designChoiceChangeHandler.categoryAdapter;
        designSelectionBehavior.onDesignSelected(selectionData, recyclerView, qVar, weakReference3 != null ? weakReference3.get() : null);
        designChoiceChangeHandler.selection = selectionData;
    }

    public final void addSelectionObserver(@NotNull NewSelectionObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.selectionObservers.add(observer);
    }

    public final void clearObservers() {
        this.selectionObservers.clear();
    }

    public final void initDesignChoiceHandler(@NotNull RecyclerView categoryRecyclerView, @NotNull RecyclerView.q categoryLayoutManager, @NotNull e<g> categoryAdapter) {
        Intrinsics.checkNotNullParameter(categoryRecyclerView, "categoryRecyclerView");
        Intrinsics.checkNotNullParameter(categoryLayoutManager, "categoryLayoutManager");
        Intrinsics.checkNotNullParameter(categoryAdapter, "categoryAdapter");
        this.categoryRecyclerView = new WeakReference<>(categoryRecyclerView);
        this.categoryLayoutManager = new WeakReference<>(categoryLayoutManager);
        this.categoryAdapter = new WeakReference<>(categoryAdapter);
    }

    @Override // com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate.SelectionInformationObserver
    public void onNewSelection(@NotNull final ThemeCategoryListDelegate.SelectionData newData) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ThemeCardModel selectedTheme;
        Intrinsics.checkNotNullParameter(newData, "newData");
        ThemeCardModel selectedTheme2 = newData.getSelectedTheme();
        ThemeCategoryListDelegate.SelectionData selectionData = this.selection;
        if (Intrinsics.areEqual(selectedTheme2, selectionData != null ? selectionData.getSelectedTheme() : null)) {
            DesignSelectionBehavior designSelectionBehavior = this.selectionBehavior;
            WeakReference<RecyclerView> weakReference = this.categoryRecyclerView;
            RecyclerView recyclerView3 = weakReference != null ? weakReference.get() : null;
            WeakReference<RecyclerView.q> weakReference2 = this.categoryLayoutManager;
            RecyclerView.q qVar = weakReference2 != null ? weakReference2.get() : null;
            WeakReference<e<g>> weakReference3 = this.categoryAdapter;
            designSelectionBehavior.onDesignSelected(newData, recyclerView3, qVar, weakReference3 != null ? weakReference3.get() : null);
            return;
        }
        Iterator<T> it = this.selectionObservers.iterator();
        while (it.hasNext()) {
            ((NewSelectionObserver) it.next()).onNewSelection(newData.getSelectedTheme());
        }
        ThemeCategoryListDelegate.SelectionData selectionData2 = this.selection;
        if (selectionData2 == null) {
            this.selection = newData;
            return;
        }
        if (selectionData2 != null && (selectedTheme = selectionData2.getSelectedTheme()) != null) {
            selectedTheme.setSelected(false);
        }
        WeakReference<RecyclerView> weakReference4 = this.categoryRecyclerView;
        if (weakReference4 != null && (recyclerView2 = weakReference4.get()) != null) {
            recyclerView2.post(new Runnable() { // from class: com.disney.wdpro.mmdp.changetheme.custom.selection.a
                @Override // java.lang.Runnable
                public final void run() {
                    DesignChoiceChangeHandler.onNewSelection$lambda$1(this.a);
                }
            });
        }
        WeakReference<RecyclerView> weakReference5 = this.categoryRecyclerView;
        if (weakReference5 == null || (recyclerView = weakReference5.get()) == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.disney.wdpro.mmdp.changetheme.custom.selection.b
            @Override // java.lang.Runnable
            public final void run() {
                DesignChoiceChangeHandler.onNewSelection$lambda$2(this.a, newData);
            }
        });
    }

    @Override // com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate.SelectionInformationObserver
    public void updateInitialSelectedTheme(@NotNull ThemeCategoryListDelegate.SelectionData newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.selection = newData;
    }
}
