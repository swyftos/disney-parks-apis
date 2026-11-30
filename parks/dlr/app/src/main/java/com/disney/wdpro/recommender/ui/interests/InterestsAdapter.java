package com.disney.wdpro.recommender.ui.interests;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.cms.database.dto.model.InterestCategoryData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.InterestsActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.InterestCategory;
import com.disney.wdpro.recommender.core.model.PrePlanningType;
import com.disney.wdpro.recommender.core.model.PreferenceInterest;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.common.CategoryHeaderAdapter;
import com.disney.wdpro.recommender.ui.common.CategoryTabMenuAdapter;
import com.disney.wdpro.recommender.ui.common.CategoryTabSupportedSectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter;
import com.disney.wdpro.recommender.ui.experiences.UnavailableExperiencesItemAdapter;
import com.disney.wdpro.recommender.ui.interfaces.RecyclerViewItemClickListener;
import com.disney.wdpro.recommender.ui.interfaces.TabsMenuListener;
import com.disney.wdpro.recommender.ui.tab.TabMenuModel;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\"\u0010\u0018J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0013¢\u0006\u0004\b$\u0010\u001cJ\u0015\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0016H\u0007¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b+\u0010(J\u0015\u0010,\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b,\u0010(J\u0015\u0010-\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b-\u0010(J\u001d\u00100\u001a\u00020\u00162\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020%¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020%H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u00162\u0006\u00107\u001a\u0002062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u0002062\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020%H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00162\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010CR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010DR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010ER\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010OR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010V\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u00103\"\u0004\bY\u0010(R\"\u0010Z\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010W\u001a\u0004\b[\u00103\"\u0004\b\\\u0010(¨\u0006]"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interests/InterestsAdapter;", "Lcom/disney/wdpro/recommender/ui/common/MenuRecyclerViewAdapter;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "prePlanningType", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "tabMenuGridCategoryAdapterActions", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "menuClickListener", "Lcom/disney/wdpro/recommender/core/interfaces/InterestsActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/model/PrePlanningType;Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;Lcom/disney/wdpro/recommender/core/interfaces/InterestsActions;)V", "", "", "selectedInterestsOptionsList", "", "updateInterestsList", "(Ljava/util/List;)V", "", "", "getSelectedItems", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;", ScanAndGoApiPathConstants.PATH_ITEM, "onItemClicked", "(Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter$InterestsItemViewType;)V", "savedInterests", "initInterests", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestCategoryData;", "getCategories", "", "position", "categorySelected", "(I)V", "dataSetChanged", "()V", "itemChanged", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/interfaces/InterestsActions;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "selectedInterestsList", "Ljava/util/List;", "availableInterestsList", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;", "headers", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;", "categoriesTabMenuViewItem", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;", "currentPosition", "I", "getCurrentPosition", "setCurrentPosition", "tabsMenuAdapterPosition", "getTabsMenuAdapterPosition", "setTabsMenuAdapterPosition", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterestsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestsAdapter.kt\ncom/disney/wdpro/recommender/ui/interests/InterestsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n1869#2:247\n1869#2,2:248\n1870#2:250\n774#2:251\n865#2,2:252\n1563#2:254\n1634#2,3:255\n1869#2,2:258\n1056#2:260\n1869#2:261\n1878#2,2:262\n230#2,2:264\n1880#2:266\n1870#2:267\n1056#2:268\n1878#2,3:269\n*S KotlinDebug\n*F\n+ 1 InterestsAdapter.kt\ncom/disney/wdpro/recommender/ui/interests/InterestsAdapter\n*L\n93#1:247\n94#1:248,2\n93#1:250\n114#1:251\n114#1:252,2\n114#1:254\n114#1:255,3\n117#1:258,2\n140#1:260\n145#1:261\n156#1:262,2\n157#1:264,2\n156#1:266\n145#1:267\n179#1:268\n183#1:269,3\n*E\n"})
public final class InterestsAdapter extends MenuRecyclerViewAdapter implements InterestsItemAdapter.InterestsItemActions {
    public static final int $stable = 8;

    @NotNull
    private final InterestsActions actions;

    @NotNull
    private List<InterestsItemAdapter.InterestsItemViewType> availableInterestsList;
    private CategoryTabMenuAdapter.CategoryTabMenuViewType categoriesTabMenuViewItem;
    private int currentPosition;

    @Inject
    public FacilityManager facilityManager;

    @NotNull
    private List<CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType> headers;

    @NotNull
    private final PrePlanningType prePlanningType;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private List<InterestsItemAdapter.InterestsItemViewType> selectedInterestsList;
    private int tabsMenuAdapterPosition;

    @NotNull
    private final OldOnboardingViewModel viewModel;

    public InterestsAdapter(@NotNull Context context, @NotNull PrePlanningType prePlanningType, @NotNull TabsMenuListener tabsMenuListener, @NotNull RecommenderThemer recommenderThemer, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull RecyclerViewItemClickListener recyclerViewItemClickListener, @NotNull InterestsActions interestsActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prePlanningType, "prePlanningType");
        Intrinsics.checkNotNullParameter(tabsMenuListener, "tabMenuGridCategoryAdapterActions");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recyclerViewItemClickListener, "menuClickListener");
        Intrinsics.checkNotNullParameter(interestsActions, "actions");
        this.prePlanningType = prePlanningType;
        this.recommenderThemer = recommenderThemer;
        this.viewModel = oldOnboardingViewModel;
        this.actions = interestsActions;
        this.selectedInterestsList = new ArrayList();
        this.availableInterestsList = new ArrayList();
        this.headers = new ArrayList();
        this.currentPosition = -1;
        this.tabsMenuAdapterPosition = -1;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        getDelegateAdapters().k(CategoryHeaderAdapter.CATEGORY_HEADER_VIEW_TYPE, new CategoryHeaderAdapter());
        getDelegateAdapters().k(UnavailableExperiencesItemAdapter.UNAVAILABLE_EXPERIENCES_ITEM_VIEW_TYPE, new UnavailableExperiencesItemAdapter(context, recommenderThemer));
        getDelegateAdapters().k(InterestsRecyclerViewHeaderAdapter.INTERESTS_RECYCLER_VIEW_HEADER_VIEW_TYPE, new InterestsRecyclerViewHeaderAdapter(recommenderThemer, oldOnboardingViewModel));
        getDelegateAdapters().k(CategoryTabSupportedSectionHeaderAdapter.CATEGORY_TAB_SUPPORTED_SECTION_HEADER_VIEW_TYPE, new CategoryTabSupportedSectionHeaderAdapter(recommenderThemer));
        getDelegateAdapters().k(InterestsItemAdapter.INTERESTS_ITEM_VIEW_TYPE, new InterestsItemAdapter(context, this, recyclerViewItemClickListener));
        getDelegateAdapters().k(CategoryTabMenuAdapter.CATEGORY_TAB_MENU_VIEW_TYPE, new CategoryTabMenuAdapter(tabsMenuListener));
    }

    private final void updateInterestsList(List<String> selectedInterestsOptionsList) {
        List<InterestCategory> listFilterNotNull;
        String displayName;
        InterestsItemAdapter.InterestsItemViewType interestsItemViewType;
        InterestCategoryData interestCategoryData;
        this.currentPosition = 0;
        getItems().clear();
        this.headers.clear();
        getItems().add(new InterestsRecyclerViewHeaderAdapter.InterestsRecyclerViewHeaderViewType(this.prePlanningType));
        this.tabsMenuAdapterPosition = getItems().size();
        List<g> items = getItems();
        CategoryTabMenuAdapter.CategoryTabMenuViewType categoryTabMenuViewType = this.categoriesTabMenuViewItem;
        if (categoryTabMenuViewType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesTabMenuViewItem");
            categoryTabMenuViewType = null;
        }
        items.add(categoryTabMenuViewType);
        List interestCategories = this.recommenderThemer.getInterestCategories();
        List listSortedWith = interestCategories != null ? CollectionsKt.sortedWith(interestCategories, new Comparator() { // from class: com.disney.wdpro.recommender.ui.interests.InterestsAdapter$updateInterestsList$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((InterestCategoryData) t).getPriority()), Integer.valueOf(((InterestCategoryData) t2).getPriority()));
            }
        }) : null;
        InterestCategory[] interestCategoryArr = (InterestCategory[]) this.viewModel.onboardingInterests$recommender_lib_release().getValue();
        if (interestCategoryArr == null || (listFilterNotNull = ArraysKt.filterNotNull(interestCategoryArr)) == null) {
            return;
        }
        int i = 0;
        for (InterestCategory interestCategory : listFilterNotNull) {
            if (listSortedWith == null || (interestCategoryData = (InterestCategoryData) CollectionsKt.getOrNull(listSortedWith, i)) == null || (displayName = interestCategoryData.getTitle()) == null) {
                displayName = interestCategory.getDisplayName();
            }
            CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType categoryTabSupportedSectionHeaderViewType = new CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType(displayName, i);
            categoryTabSupportedSectionHeaderViewType.setItemCount(interestCategory.getPreferences().size());
            getItems().add(categoryTabSupportedSectionHeaderViewType);
            this.headers.add(categoryTabSupportedSectionHeaderViewType);
            int i2 = 0;
            for (Object obj : interestCategory.getPreferences()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PreferenceInterest preferenceInterest = (PreferenceInterest) obj;
                Iterator<T> it = this.availableInterestsList.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    interestsItemViewType = (InterestsItemAdapter.InterestsItemViewType) it.next();
                } while (!Intrinsics.areEqual(interestsItemViewType.getMenuItemData().getOptionId(), preferenceInterest.getOptionId()));
                if (selectedInterestsOptionsList.contains(preferenceInterest.getOptionId())) {
                    interestsItemViewType.getMenuItemData().setSelected(true);
                    interestsItemViewType.setSelected(true);
                } else {
                    interestsItemViewType.getMenuItemData().setSelected(false);
                    interestsItemViewType.setSelected(false);
                }
                interestsItemViewType.setItemIndex(i2);
                interestsItemViewType.setTotalItems(interestCategory.getPreferences().size());
                interestsItemViewType.setSelectedItems(this.selectedInterestsList);
                getItems().add(interestsItemViewType);
                i2 = i3;
            }
            i++;
        }
    }

    public final void categorySelected(int position) {
        this.headers.get(position).setAnnounceAccessibility$recommender_lib_release(true);
        notifyItemChanged(getItems().indexOf(this.headers.get(position)));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @NotNull
    public final List<InterestCategoryData> getCategories() {
        List interestCategories = this.recommenderThemer.getInterestCategories();
        List listSortedWith = interestCategories != null ? CollectionsKt.sortedWith(interestCategories, new Comparator() { // from class: com.disney.wdpro.recommender.ui.interests.InterestsAdapter$getCategories$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((InterestCategoryData) t).getPriority()), Integer.valueOf(((InterestCategoryData) t2).getPriority()));
            }
        }) : null;
        ArrayList arrayList = new ArrayList();
        if (listSortedWith != null) {
            int i = 0;
            for (Object obj : listSortedWith) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add((InterestCategoryData) obj);
                i = i2;
            }
        }
        return arrayList;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    public int getItemCount() {
        return getItems().size();
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    public int getItemViewType(int position) {
        return getItems().get(position).getViewType();
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    @NotNull
    public List<Object> getSelectedItems() {
        ArrayList arrayListI = n1.i();
        Iterator<InterestsItemAdapter.InterestsItemViewType> it = this.selectedInterestsList.iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getMenuItemData());
        }
        Intrinsics.checkNotNull(arrayListI);
        return CollectionsKt.toMutableList(arrayListI);
    }

    public final int getTabsMenuAdapterPosition() {
        return this.tabsMenuAdapterPosition;
    }

    public final void initInterests(@NotNull List<String> savedInterests) {
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(savedInterests, "savedInterests");
        this.selectedInterestsList.clear();
        ArrayList arrayList = new ArrayList();
        this.availableInterestsList.clear();
        List interestsCategoryFilterOptions = getFacilityManager().getInterestsCategoryFilterOptions();
        InterestCategory[] interestCategoryArr = (InterestCategory[]) this.viewModel.onboardingInterests$recommender_lib_release().getValue();
        if (interestCategoryArr != null && (listFilterNotNull = ArraysKt.filterNotNull(interestCategoryArr)) != null) {
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                for (PreferenceInterest preferenceInterest : ((InterestCategory) it.next()).getPreferences()) {
                    InterestsItemAdapter.InterestsItemViewType interestsItemViewType = new InterestsItemAdapter.InterestsItemViewType(preferenceInterest, preferenceInterest.getSelected(), this.selectedInterestsList, interestsCategoryFilterOptions);
                    if (savedInterests.contains(preferenceInterest.getOptionId())) {
                        interestsItemViewType.getMenuItemData().setSelected(true);
                        interestsItemViewType.setSelected(true);
                        arrayList.add(interestsItemViewType);
                    }
                    this.availableInterestsList.add(interestsItemViewType);
                }
            }
        }
        if (arrayList.size() > 0) {
            this.selectedInterestsList = arrayList;
        }
        List<InterestsItemAdapter.InterestsItemViewType> list = this.selectedInterestsList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((InterestsItemAdapter.InterestsItemViewType) obj).getSelected()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((InterestsItemAdapter.InterestsItemViewType) it2.next()).getMenuItemData().getOptionId());
        }
        ArrayList arrayList4 = new ArrayList();
        for (InterestCategoryData interestCategoryData : getCategories()) {
            arrayList4.add(new TabMenuModel(interestCategoryData.getTabTitle(), interestCategoryData.getIcon().getSrc(), null, false, false, 28, null));
        }
        this.categoriesTabMenuViewItem = new CategoryTabMenuAdapter.CategoryTabMenuViewType(arrayList4, this.recommenderThemer);
        this.actions.onSelectedItemsUpdated();
        updateInterestsList(arrayList3);
        dataSetChanged();
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemMoved(int fromPosition, int toPosition) {
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        setRecyclerParent(recyclerView);
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = getItems().get(position);
        Object objE = getDelegateAdapters().e(gVar.getViewType());
        if (objE != null) {
            ((c) objE).onBindViewHolder(holder, gVar);
        }
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = getDelegateAdapters().e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    @Override // com.disney.wdpro.recommender.ui.interests.InterestsItemAdapter.InterestsItemActions
    public void onItemClicked(@NotNull InterestsItemAdapter.InterestsItemViewType item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        if (this.selectedInterestsList.contains(item) && !item.getSelected()) {
            this.selectedInterestsList.remove(item);
        } else {
            if (this.selectedInterestsList.contains(item) || !item.getSelected()) {
                return;
            }
            this.selectedInterestsList.add(item);
        }
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setTabsMenuAdapterPosition(int i) {
        this.tabsMenuAdapterPosition = i;
    }
}
