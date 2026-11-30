package com.disney.wdpro.recommender.ui.experiences;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.DisplayableFacetData;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperienceCategoryData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.MustDoActions;
import com.disney.wdpro.recommender.core.model.ExperienceAnalyticsCategory;
import com.disney.wdpro.recommender.core.model.ExperienceAnalyticsItem;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import com.disney.wdpro.recommender.core.model.PrePlanningType;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.model.PreferenceExperience;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.FacilityExtensionKt;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.common.CategoryHeaderAdapter;
import com.disney.wdpro.recommender.ui.common.CategoryTabMenuAdapter;
import com.disney.wdpro.recommender.ui.common.CategoryTabSupportedSectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter;
import com.disney.wdpro.recommender.ui.interfaces.RecyclerViewItemClickListener;
import com.disney.wdpro.recommender.ui.interfaces.TabsMenuListener;
import com.disney.wdpro.recommender.ui.tab.TabMenuModel;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.collect.n1;
import com.newrelic.agent.android.NewRelic;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u0002:\u0002\u008c\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010&\u001a\b\u0012\u0004\u0012\u00020%0#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020!2\u0006\u0010,\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000/H\u0016¢\u0006\u0004\b1\u00102J\u001d\u00106\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020)¢\u0006\u0004\b6\u00107J\u0013\u00109\u001a\b\u0012\u0004\u0012\u0002080#¢\u0006\u0004\b9\u00102J\u0015\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010#¢\u0006\u0004\b;\u00102J\u0013\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170#¢\u0006\u0004\b<\u00102J\u0015\u0010=\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b=\u0010\u001eJ\u000f\u0010>\u001a\u00020\u001cH\u0007¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b@\u0010\u001eJ\u0015\u0010A\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bA\u0010\u001eJ\u0015\u0010B\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bB\u0010\u001eJ\u001d\u0010E\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001a¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u001aH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020K2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010R\u001a\u00020K2\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u001aH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u001c2\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020\u001aH\u0016¢\u0006\u0004\bY\u0010JJ\u0017\u0010Z\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\\R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010]R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010^R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010_R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010`R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010aR(\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bc\u0010d\u0012\u0004\bi\u0010?\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001f0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001f0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010rR\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00020t0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u001c\u0010w\u001a\b\u0012\u0004\u0012\u00020v0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010rR\u0016\u0010y\u001a\u00020x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010{\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010~\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010rR\u001e\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010rR\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020!0#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010rR'\u0010\u0083\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010H\"\u0005\b\u0086\u0001\u0010\u001eR'\u0010\u0087\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0087\u0001\u0010\u0084\u0001\u001a\u0005\b\u0088\u0001\u0010H\"\u0005\b\u0089\u0001\u0010\u001eR\u0019\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170#8F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u00102¨\u0006\u008d\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/MustDoAdapter;", "Lcom/disney/wdpro/recommender/ui/common/MenuRecyclerViewAdapter;", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "prePlanningType", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "tabMenuGridCategoryAdapterActions", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "entryPoint", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "menuClickListener", "Lcom/disney/wdpro/recommender/core/interfaces/MustDoActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/model/PrePlanningType;Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;Lcom/disney/wdpro/recommender/core/interfaces/MustDoActions;)V", "Lcom/disney/wdpro/facility/model/Facility;", "experience", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperienceCategoryData;", "getCategoryData", "(Lcom/disney/wdpro/facility/model/Facility;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperienceCategoryData;", "", "position", "", "updateList", "(I)V", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;", ScanAndGoApiPathConstants.PATH_ITEM, "", "entityType", "", "entityTypes", "Lcom/disney/wdpro/recommender/core/model/SList1$ItinerarySListType;", "getSListTypes", "(Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "facilityId", "", "containsEntityType", "(Ljava/lang/String;Ljava/lang/String;)Z", ServicesConstants.NAME, "getSortedName", "(Ljava/lang/String;)Ljava/lang/String;", "", "", "getSelectedItems", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;", "experiences", "useServerSelectionIfEmpty", "initExperiences", "(Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;Z)V", "Lcom/disney/wdpro/recommender/core/model/ExperienceAnalyticsCategory;", "getAnalyticsCategories", "Lcom/disney/wdpro/recommender/core/model/PreferenceExperience;", "getAvailableExperiences", "getCategories", "categorySelected", "dataSetChanged", "()V", "itemChanged", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "itemAdapterPosition", "getCategoryTabPositionByAdapterPosition", "experienceSelectionUpdated", "(Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter$ExperiencesItemViewType;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/model/PrePlanningType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Lcom/disney/wdpro/recommender/core/interfaces/MustDoActions;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lyn/l;", "facilityRepository", "Lyn/l;", "getFacilityRepository", "()Lyn/l;", "setFacilityRepository", "(Lyn/l;)V", "selectedItemsList", "Ljava/util/List;", "availableExperiencesList", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;", "headers", "Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter$UnavailableExperiencesItemViewType;", "unavailableExperiencesList", "Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter$SelectedExperiencesHeaderViewType;", "yourSelectionsHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter$SelectedExperiencesHeaderViewType;", "unavailableExperiencesHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabSupportedSectionHeaderAdapter$CategoryTabSupportedSectionHeaderViewType;", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;", "categoriesTabMenuViewItem", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;", "_availableCategories", "currentExperiencesList", "charactersToExclude", "currentPosition", "I", "getCurrentPosition", "setCurrentPosition", "tabsMenuAdapterPosition", "getTabsMenuAdapterPosition", "setTabsMenuAdapterPosition", "getAvailableCategories", "availableCategories", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMustDoAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MustDoAdapter.kt\ncom/disney/wdpro/recommender/ui/experiences/MustDoAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,589:1\n1878#2,2:590\n295#2,2:592\n1880#2:594\n1869#2,2:595\n1869#2,2:597\n295#2:599\n1761#2,3:600\n296#2:603\n1056#2:604\n1878#2,2:605\n1011#2,2:607\n1869#2,2:609\n774#2:611\n865#2:612\n1761#2,3:613\n866#2:616\n774#2:617\n865#2,2:618\n774#2:620\n865#2,2:621\n774#2:623\n865#2,2:624\n774#2:626\n865#2,2:627\n1011#2,2:629\n774#2:631\n865#2:632\n295#2,2:633\n866#2:635\n1878#2,3:636\n1880#2:639\n774#2:640\n865#2:641\n295#2,2:642\n866#2:644\n1011#2,2:645\n1878#2,3:647\n1056#2:650\n1869#2:651\n1011#2,2:652\n1869#2,2:654\n1563#2:656\n1634#2,3:657\n774#2:660\n865#2,2:661\n774#2:663\n865#2,2:664\n774#2:666\n865#2,2:667\n774#2:669\n865#2,2:670\n1011#2,2:672\n774#2:674\n865#2:675\n295#2,2:676\n866#2:678\n1563#2:679\n1634#2,3:680\n774#2:683\n865#2:684\n295#2,2:685\n866#2:687\n1011#2,2:688\n1563#2:690\n1634#2,3:691\n1870#2:694\n774#2:695\n865#2,2:696\n1056#2:698\n1878#2,2:699\n774#2:701\n865#2:702\n1761#2,3:703\n866#2:706\n774#2:707\n865#2,2:708\n774#2:710\n865#2,2:711\n774#2:713\n865#2,2:714\n774#2:716\n865#2,2:717\n1563#2:719\n1634#2,3:720\n774#2:723\n865#2,2:724\n774#2:726\n865#2:727\n295#2,2:728\n866#2:730\n1880#2:731\n1869#2:732\n295#2,2:733\n1870#2:735\n1869#2:736\n295#2,2:737\n1870#2:739\n1869#2,2:740\n1869#2,2:742\n1011#2,2:744\n*S KotlinDebug\n*F\n+ 1 MustDoAdapter.kt\ncom/disney/wdpro/recommender/ui/experiences/MustDoAdapter\n*L\n152#1:590,2\n153#1:592,2\n152#1:594\n183#1:595,2\n188#1:597,2\n202#1:599\n202#1:600,3\n202#1:603\n219#1:604\n222#1:605,2\n226#1:607,2\n227#1:609,2\n234#1:611\n234#1:612\n234#1:613,3\n234#1:616\n238#1:617\n238#1:618,2\n242#1:620\n242#1:621,2\n246#1:623\n246#1:624,2\n248#1:626\n248#1:627,2\n252#1:629,2\n253#1:631\n253#1:632\n253#1:633,2\n253#1:635\n254#1:636,3\n222#1:639\n274#1:640\n274#1:641\n274#1:642,2\n274#1:644\n276#1:645,2\n277#1:647,3\n289#1:650\n294#1:651\n297#1:652,2\n298#1:654,2\n299#1:656\n299#1:657,3\n318#1:660\n318#1:661,2\n321#1:663\n321#1:664,2\n325#1:666\n325#1:667,2\n327#1:669\n327#1:670,2\n331#1:672,2\n332#1:674\n332#1:675\n332#1:676,2\n332#1:678\n334#1:679\n334#1:680,3\n355#1:683\n355#1:684\n355#1:685,2\n355#1:687\n357#1:688,2\n358#1:690\n358#1:691,3\n294#1:694\n379#1:695\n379#1:696,2\n385#1:698\n389#1:699,2\n397#1:701\n397#1:702\n397#1:703,3\n397#1:706\n401#1:707\n401#1:708,2\n405#1:710\n405#1:711,2\n409#1:713\n409#1:714,2\n411#1:716\n411#1:717,2\n414#1:719\n414#1:720,3\n416#1:723\n416#1:724,2\n421#1:726\n421#1:727\n421#1:728,2\n421#1:730\n389#1:731\n445#1:732\n446#1:733,2\n445#1:735\n462#1:736\n463#1:737,2\n462#1:739\n529#1:740,2\n532#1:742,2\n582#1:744,2\n*E\n"})
public final class MustDoAdapter extends MenuRecyclerViewAdapter implements ExperiencesItemAdapter.ExperiencesItemActions {

    @NotNull
    private static final String ENTITY_TYPE_SUFFIX = "entityType=";
    private static final int ITEM_LIMIT_DEFAULT = 10;

    @NotNull
    private List<ExperienceCategoryData> _availableCategories;

    @NotNull
    private final MustDoActions actions;

    @NotNull
    private List<ExperiencesItemAdapter.ExperiencesItemViewType> availableExperiencesList;
    private CategoryTabMenuAdapter.CategoryTabMenuViewType categoriesTabMenuViewItem;

    @NotNull
    private final List<String> charactersToExclude;

    @NotNull
    private final Context context;

    @NotNull
    private List<ExperiencesItemAdapter.ExperiencesItemViewType> currentExperiencesList;
    private int currentPosition;

    @NotNull
    private final RecommenderEntryPoint entryPoint;

    @Inject
    public l facilityRepository;

    @NotNull
    private List<CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType> headers;

    @NotNull
    private final PrePlanningType prePlanningType;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private List<ExperiencesItemAdapter.ExperiencesItemViewType> selectedItemsList;

    @Inject
    public SharedPreferences sharedPreferences;
    private int tabsMenuAdapterPosition;

    @NotNull
    private CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType unavailableExperiencesHeaderViewItem;

    @NotNull
    private List<UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType> unavailableExperiencesList;

    @NotNull
    private final OldOnboardingViewModel viewModel;

    @NotNull
    private SelectedExperiencesHeaderAdapter.SelectedExperiencesHeaderViewType yourSelectionsHeaderViewItem;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderEntryPoint.values().length];
            try {
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Preferences.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MustDoAdapter(@NotNull Context context, @NotNull PrePlanningType prePlanningType, @NotNull TabsMenuListener tabsMenuListener, @NotNull RecommenderThemer recommenderThemer, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull RecommenderEntryPoint recommenderEntryPoint, @NotNull RecyclerViewItemClickListener recyclerViewItemClickListener, @NotNull MustDoActions mustDoActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prePlanningType, "prePlanningType");
        Intrinsics.checkNotNullParameter(tabsMenuListener, "tabMenuGridCategoryAdapterActions");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recommenderEntryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(recyclerViewItemClickListener, "menuClickListener");
        Intrinsics.checkNotNullParameter(mustDoActions, "actions");
        this.context = context;
        this.prePlanningType = prePlanningType;
        this.recommenderThemer = recommenderThemer;
        this.viewModel = oldOnboardingViewModel;
        this.entryPoint = recommenderEntryPoint;
        this.actions = mustDoActions;
        this.selectedItemsList = new ArrayList();
        this.availableExperiencesList = new ArrayList();
        this.headers = new ArrayList();
        this.unavailableExperiencesList = new ArrayList();
        this.yourSelectionsHeaderViewItem = new SelectedExperiencesHeaderAdapter.SelectedExperiencesHeaderViewType(this.selectedItemsList, 0);
        this.unavailableExperiencesHeaderViewItem = new CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType(recommenderThemer.getString(MerlinStringType.ExperiencesUnavailableExperiencesHeader), 1);
        this._availableCategories = CollectionsKt.emptyList();
        this.currentExperiencesList = new ArrayList();
        this.charactersToExclude = CollectionsKt.listOf(new String[]{"`", "~", "!", "@", "#", "$", "%%", "^", "&", "*", "(", ")", "_", ScanAndGoConstantsKt.DASH_SEPARATOR, "[", "]", "{", "}", "\\", ScanAndGoConstantsKt.BAR_CHARACTER, "'", ", ", ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, ScanAndGoConstantsKt.PERIOD_CHARACTER, "/", "《", "》", "√", "\"", "'"});
        this.currentPosition = -1;
        this.tabsMenuAdapterPosition = -1;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        getDelegateAdapters().k(SelectedExperiencesHeaderAdapter.SELECTED_EXPERIENCES_HEADER_VIEW_TYPE, new SelectedExperiencesHeaderAdapter(context, recommenderThemer));
        getDelegateAdapters().k(CategoryHeaderAdapter.CATEGORY_HEADER_VIEW_TYPE, new CategoryHeaderAdapter());
        getDelegateAdapters().k(ExperiencesItemAdapter.EXPERIENCES_ITEM_VIEW_TYPE, new ExperiencesItemAdapter(context, recommenderThemer, this, recyclerViewItemClickListener));
        getDelegateAdapters().k(UnavailableExperiencesItemAdapter.UNAVAILABLE_EXPERIENCES_ITEM_VIEW_TYPE, new UnavailableExperiencesItemAdapter(context, recommenderThemer));
        getDelegateAdapters().k(ExperiencesRecyclerViewHeaderAdapter.EXPERIENCES_RECYCLER_VIEW_HEADER_VIEW_TYPE, new ExperiencesRecyclerViewHeaderAdapter(recommenderThemer, oldOnboardingViewModel));
        getDelegateAdapters().k(CategoryTabSupportedSectionHeaderAdapter.CATEGORY_TAB_SUPPORTED_SECTION_HEADER_VIEW_TYPE, new CategoryTabSupportedSectionHeaderAdapter(recommenderThemer));
        getDelegateAdapters().k(CategoryTabMenuAdapter.CATEGORY_TAB_MENU_VIEW_TYPE, new CategoryTabMenuAdapter(tabsMenuListener));
    }

    private final boolean containsEntityType(String facilityId, String entityType) {
        if (facilityId == null) {
            return false;
        }
        List listSplit$default = StringsKt.split$default(facilityId, new String[]{ENTITY_TYPE_SUFFIX}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            return false;
        }
        String lowerCase = ((String) listSplit$default.get(1)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, entityType);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:3:0x0008->B:27:?, LOOP_END, SYNTHETIC] */
    private final ExperienceCategoryData getCategoryData(Facility experience) {
        Object next;
        Iterator<T> it = this._availableCategories.iterator();
        while (it.hasNext()) {
            next = it.next();
            ExperienceCategoryData experienceCategoryData = (ExperienceCategoryData) next;
            List entityTypes = experienceCategoryData.getEntityTypes();
            if (entityTypes != null) {
                List list = entityTypes;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (Facility.FacilityDataType.findByType((String) it2.next()) == experience.getType()) {
                        }
                    }
                    if (Facility.FacilityDataType.findByType(experienceCategoryData.getEntityType()) == experience.getType()) {
                    }
                } else if (Facility.FacilityDataType.findByType(experienceCategoryData.getEntityType()) == experience.getType()) {
                }
            } else if (Facility.FacilityDataType.findByType(experienceCategoryData.getEntityType()) == experience.getType()) {
            }
            return (ExperienceCategoryData) next;
        }
        next = null;
        return (ExperienceCategoryData) next;
    }

    private final List<SList1.ItinerarySListType> getSListTypes(ExperiencesItemAdapter.ExperiencesItemViewType item, String entityType, List<String> entityTypes) {
        Object next;
        String analyticsTag;
        Object next2;
        String analyticsTag2;
        ArrayList arrayList = new ArrayList();
        if (entityType == null) {
            entityType = entityTypes != null ? (String) CollectionsKt.firstOrNull(entityTypes) : null;
        }
        if (entityType != null) {
            int iHashCode = entityType.hashCode();
            if (iHashCode != -1772467395) {
                if (iHashCode == 3566168 ? entityType.equals("tour") : !(iHashCode != 1169084262 || !entityType.equals("merchandisefacility"))) {
                    arrayList.add(SList1.ItinerarySListType.EEXP);
                    return arrayList;
                }
            } else if (entityType.equals("restaurant")) {
                arrayList.add(SList1.ItinerarySListType.TSR);
                List<DisplayableFacetData> displayableFacets = this.recommenderThemer.getDisplayableFacets();
                if (displayableFacets != null) {
                    for (DisplayableFacetData displayableFacetData : displayableFacets) {
                        List facets = item.getExperienceItem().getFacets();
                        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
                        Iterator it = facets.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((FacilityFacet) next).getFacetId(), displayableFacetData.getFacetId()));
                        if (((FacilityFacet) next) != null && (analyticsTag = displayableFacetData.getAnalyticsTag()) != null) {
                            arrayList.remove(SList1.ItinerarySListType.TSR);
                            SList1.ItinerarySListType itinerarySListTypeValueOf = SList1.ItinerarySListType.valueOf(analyticsTag);
                            if (!arrayList.contains(itinerarySListTypeValueOf)) {
                                arrayList.add(itinerarySListTypeValueOf);
                            }
                        }
                    }
                }
            }
            arrayList.add(SList1.ItinerarySListType.SB);
            List<DisplayableFacetData> displayableFacets2 = this.recommenderThemer.getDisplayableFacets();
            if (displayableFacets2 != null) {
                for (DisplayableFacetData displayableFacetData2 : displayableFacets2) {
                    List facets2 = item.getExperienceItem().getFacets();
                    Intrinsics.checkNotNullExpressionValue(facets2, "getFacets(...)");
                    Iterator it2 = facets2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.areEqual(((FacilityFacet) next2).getFacetId(), displayableFacetData2.getFacetId()));
                    if (((FacilityFacet) next2) != null && (analyticsTag2 = displayableFacetData2.getAnalyticsTag()) != null) {
                        arrayList.remove(SList1.ItinerarySListType.SB);
                        SList1.ItinerarySListType itinerarySListTypeValueOf2 = SList1.ItinerarySListType.valueOf(analyticsTag2);
                        if (!arrayList.contains(itinerarySListTypeValueOf2)) {
                            arrayList.add(itinerarySListTypeValueOf2);
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(item.getIsEaFlexable(), Boolean.TRUE)) {
                arrayList.add(SList1.ItinerarySListType.LL);
                return arrayList;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSortedName(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = this.context.getString(R.string.recommender_stop_words);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Iterator it = StringsKt.split$default(string, new String[]{ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            lowerCase = StringsKt.removePrefix(lowerCase, ((String) it.next()) + " ");
        }
        Iterator<T> it2 = this.charactersToExclude.iterator();
        String strReplace$default = lowerCase;
        while (it2.hasNext()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, (String) it2.next(), "", false, 4, (Object) null);
        }
        return strReplace$default;
    }

    private final void updateList(int position) {
        PreferenceExperience preferenceExperience;
        Object next;
        List preferences;
        ArrayList arrayList;
        ArrayList arrayList2;
        PreferenceExperience preferenceExperience2;
        Object next2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        List preferences2;
        Integer num = (Integer) this.viewModel.maxPriorityExperiences$recommender_lib_release().getValue();
        setItemLimit(num != null ? num.intValue() : 0);
        this.yourSelectionsHeaderViewItem.setItemLimit(getItemLimit());
        this.currentPosition = position;
        getItems().clear();
        this.headers.clear();
        this.currentExperiencesList.clear();
        getItems().add(new ExperiencesRecyclerViewHeaderAdapter.ExperiencesRecyclerViewHeaderViewType(this.prePlanningType));
        this.tabsMenuAdapterPosition = getItems().size();
        List<g> items = getItems();
        CategoryTabMenuAdapter.CategoryTabMenuViewType categoryTabMenuViewType = this.categoriesTabMenuViewItem;
        if (categoryTabMenuViewType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesTabMenuViewItem");
            categoryTabMenuViewType = null;
        }
        items.add(categoryTabMenuViewType);
        List experienceCategories = this.recommenderThemer.getExperienceCategories();
        List listSortedWith = experienceCategories != null ? CollectionsKt.sortedWith(experienceCategories, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$updateList$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ExperienceCategoryData) t).getPriority()), Integer.valueOf(((ExperienceCategoryData) t2).getPriority()));
            }
        }) : null;
        if (listSortedWith != null) {
            int i = 0;
            int i2 = 0;
            for (Object obj : listSortedWith) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ExperienceCategoryData experienceCategoryData = (ExperienceCategoryData) obj;
                if (experienceCategoryData.getContainsSelections()) {
                    getItems().add(this.yourSelectionsHeaderViewItem);
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list = this.selectedItemsList;
                    if (list.size() > 1) {
                        CollectionsKt.sortWith(list, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$updateList$lambda$1$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                MustDoAdapter mustDoAdapter = this.this$0;
                                String name = ((ExperiencesItemAdapter.ExperiencesItemViewType) t).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                String sortedName = mustDoAdapter.getSortedName(name);
                                MustDoAdapter mustDoAdapter2 = this.this$0;
                                String name2 = ((ExperiencesItemAdapter.ExperiencesItemViewType) t2).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                            }
                        });
                    }
                    Iterator<T> it = this.selectedItemsList.iterator();
                    while (it.hasNext()) {
                        ((ExperiencesItemAdapter.ExperiencesItemViewType) it.next()).setSelected(true);
                    }
                    getItems().addAll(this.selectedItemsList);
                    this.currentExperiencesList.addAll(this.selectedItemsList);
                } else {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    PreferenceCategory preferenceCategory = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
                    objectRef.element = (preferenceCategory == null || (preferences2 = preferenceCategory.getPreferences()) == null) ? null : CollectionsKt.toList(preferences2);
                    if (experienceCategoryData.getEntityTypes() != null) {
                        List entityTypes = experienceCategoryData.getEntityTypes();
                        if (entityTypes != null) {
                            List list2 = (List) objectRef.element;
                            if (list2 != null) {
                                arrayList5 = new ArrayList();
                                for (Object obj2 : list2) {
                                    PreferenceExperience preferenceExperience3 = (PreferenceExperience) obj2;
                                    List list3 = entityTypes;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it2 = list3.iterator();
                                        while (it2.hasNext()) {
                                            if (containsEntityType(preferenceExperience3.getFacilityId(), (String) it2.next())) {
                                                arrayList5.add(obj2);
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                arrayList5 = null;
                            }
                            objectRef.element = arrayList5;
                        }
                    } else {
                        String entityType = experienceCategoryData.getEntityType();
                        if (entityType != null) {
                            List list4 = (List) objectRef.element;
                            if (list4 != null) {
                                arrayList = new ArrayList();
                                for (Object obj3 : list4) {
                                    if (containsEntityType(((PreferenceExperience) obj3).getFacilityId(), entityType)) {
                                        arrayList.add(obj3);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            objectRef.element = arrayList;
                        }
                    }
                    String facetId = experienceCategoryData.getFacetId();
                    if (facetId != null) {
                        List list5 = (List) objectRef.element;
                        if (list5 != null) {
                            arrayList4 = new ArrayList();
                            for (Object obj4 : list5) {
                                String[] categories = ((PreferenceExperience) obj4).getCategories();
                                if (categories != null ? ArraysKt.contains(categories, facetId) : false) {
                                    arrayList4.add(obj4);
                                }
                            }
                        } else {
                            arrayList4 = null;
                        }
                        objectRef.element = arrayList4;
                    }
                    if (experienceCategoryData.getOnlyVirtualQueue()) {
                        List list6 = (List) objectRef.element;
                        if (list6 != null) {
                            arrayList3 = new ArrayList();
                            for (Object obj5 : list6) {
                                Boolean boolIsVQCapable = ((PreferenceExperience) obj5).isVQCapable();
                                if (boolIsVQCapable != null ? boolIsVQCapable.booleanValue() : false) {
                                    arrayList3.add(obj5);
                                }
                            }
                        } else {
                            arrayList3 = null;
                        }
                        objectRef.element = arrayList3;
                    } else if (!experienceCategoryData.getIncludeVirtualQueue()) {
                        List list7 = (List) objectRef.element;
                        if (list7 != null) {
                            arrayList2 = new ArrayList();
                            for (Object obj6 : list7) {
                                Boolean boolIsVQCapable2 = ((PreferenceExperience) obj6).isVQCapable();
                                if (!(boolIsVQCapable2 != null ? boolIsVQCapable2.booleanValue() : false)) {
                                    arrayList2.add(obj6);
                                }
                            }
                        } else {
                            arrayList2 = null;
                        }
                        objectRef.element = arrayList2;
                    }
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list8 = this.availableExperiencesList;
                    if (list8.size() > 1) {
                        CollectionsKt.sortWith(list8, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$updateList$lambda$1$$inlined$sortBy$2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                MustDoAdapter mustDoAdapter = this.this$0;
                                String name = ((ExperiencesItemAdapter.ExperiencesItemViewType) t).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                String sortedName = mustDoAdapter.getSortedName(name);
                                MustDoAdapter mustDoAdapter2 = this.this$0;
                                String name2 = ((ExperiencesItemAdapter.ExperiencesItemViewType) t2).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                            }
                        });
                    }
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list9 = this.availableExperiencesList;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj7 : list9) {
                        ExperiencesItemAdapter.ExperiencesItemViewType experiencesItemViewType = (ExperiencesItemAdapter.ExperiencesItemViewType) obj7;
                        List list10 = (List) objectRef.element;
                        if (list10 != null) {
                            Iterator it3 = list10.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                            } while (!Intrinsics.areEqual(((PreferenceExperience) next2).getFacilityId(), experiencesItemViewType.getExperienceItem().getId()));
                            preferenceExperience2 = (PreferenceExperience) next2;
                        } else {
                            preferenceExperience2 = null;
                        }
                        if (preferenceExperience2 != null) {
                            arrayList6.add(obj7);
                        }
                    }
                    int i4 = 0;
                    for (Object obj8 : arrayList6) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        ExperiencesItemAdapter.ExperiencesItemViewType experiencesItemViewType2 = (ExperiencesItemAdapter.ExperiencesItemViewType) obj8;
                        experiencesItemViewType2.setItemIndex(i4);
                        experiencesItemViewType2.setItemCount(arrayList6.size());
                        i4 = i5;
                    }
                    if (!arrayList6.isEmpty()) {
                        CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType categoryTabSupportedSectionHeaderViewType = new CategoryTabSupportedSectionHeaderAdapter.CategoryTabSupportedSectionHeaderViewType(experienceCategoryData.getTitle(), i2);
                        getItems().add(categoryTabSupportedSectionHeaderViewType);
                        this.headers.add(categoryTabSupportedSectionHeaderViewType);
                        getItems().addAll(arrayList6);
                        this.currentExperiencesList.addAll(arrayList6);
                        categoryTabSupportedSectionHeaderViewType.setItemCount(arrayList6.size());
                        categoryTabSupportedSectionHeaderViewType.setSelectionLimit(experienceCategoryData.getSelectionLimit());
                        i2++;
                    }
                }
                i = i3;
            }
        }
        PreferenceCategory preferenceCategory2 = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
        List list11 = (preferenceCategory2 == null || (preferences = preferenceCategory2.getPreferences()) == null) ? null : CollectionsKt.toList(preferences);
        List<UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType> list12 = this.unavailableExperiencesList;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj9 : list12) {
            UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType unavailableExperiencesItemViewType = (UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) obj9;
            if (list11 != null) {
                Iterator it4 = list11.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!Intrinsics.areEqual(((PreferenceExperience) next).getFacilityId(), unavailableExperiencesItemViewType.getExperienceItem().getId()));
                preferenceExperience = (PreferenceExperience) next;
            } else {
                preferenceExperience = null;
            }
            if (preferenceExperience != null) {
                arrayList7.add(obj9);
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList7);
        if (mutableList.isEmpty()) {
            return;
        }
        if (mutableList.size() > 1) {
            CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$updateList$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    MustDoAdapter mustDoAdapter = this.this$0;
                    String name = ((UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) t).getExperienceItem().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String sortedName = mustDoAdapter.getSortedName(name);
                    MustDoAdapter mustDoAdapter2 = this.this$0;
                    String name2 = ((UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) t2).getExperienceItem().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                }
            });
        }
        int i6 = 0;
        for (Object obj10 : mutableList) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType unavailableExperiencesItemViewType2 = (UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) obj10;
            unavailableExperiencesItemViewType2.setItemIndex(i6);
            unavailableExperiencesItemViewType2.setItemCount(mutableList.size());
            i6 = i7;
        }
        getItems().add(this.unavailableExperiencesHeaderViewItem);
        this.unavailableExperiencesHeaderViewItem.setItemCount(mutableList.size());
        getItems().addAll(mutableList);
    }

    static /* synthetic */ void updateList$default(MustDoAdapter mustDoAdapter, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        mustDoAdapter.updateList(i);
    }

    public final void categorySelected(int position) {
        try {
            this.headers.get(position).setAnnounceAccessibility$recommender_lib_release(true);
            notifyItemChanged(getItems().indexOf(this.headers.get(position)));
        } catch (Exception e) {
            Exception exc = new Exception("Error caused by missing dScribe data. Headers size:" + this.headers.size() + " === " + e);
            exc.toString();
            NewRelic.recordHandledException(exc);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.recommender.ui.experiences.ExperiencesItemAdapter.ExperiencesItemActions
    public void experienceSelectionUpdated(@NotNull ExperiencesItemAdapter.ExperiencesItemViewType item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        if (item.getSelected()) {
            this.selectedItemsList.add(item);
            List<ExperiencesItemAdapter.ExperiencesItemViewType> list = this.selectedItemsList;
            if (list.size() > 1) {
                CollectionsKt.sortWith(list, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$experienceSelectionUpdated$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        MustDoAdapter mustDoAdapter = this.this$0;
                        String name = ((ExperiencesItemAdapter.ExperiencesItemViewType) t).getExperienceItem().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        String sortedName = mustDoAdapter.getSortedName(name);
                        MustDoAdapter mustDoAdapter2 = this.this$0;
                        String name2 = ((ExperiencesItemAdapter.ExperiencesItemViewType) t2).getExperienceItem().getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                    }
                });
            }
        } else {
            this.selectedItemsList.remove(item);
        }
        this.actions.trackItemSelected(item.getItemIndex(), item.getExperienceItem(), item.getSelected());
    }

    @NotNull
    public final List<ExperienceAnalyticsCategory> getAnalyticsCategories() {
        ArrayList arrayList;
        PreferenceExperience preferenceExperience;
        Object next;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List preferences;
        PreferenceExperience preferenceExperience2;
        Object next2;
        List preferences2;
        List experienceCategories = this.recommenderThemer.getExperienceCategories();
        List<ExperienceCategoryData> listSortedWith = experienceCategories != null ? CollectionsKt.sortedWith(experienceCategories, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$getAnalyticsCategories$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ExperienceCategoryData) t).getPriority()), Integer.valueOf(((ExperienceCategoryData) t2).getPriority()));
            }
        }) : null;
        ArrayList arrayList5 = new ArrayList();
        if (listSortedWith != null) {
            int i = 0;
            for (ExperienceCategoryData experienceCategoryData : listSortedWith) {
                if (experienceCategoryData.getContainsSelections()) {
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list = this.selectedItemsList;
                    if (list.size() > 1) {
                        CollectionsKt.sortWith(list, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$getAnalyticsCategories$lambda$1$$inlined$sortBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                MustDoAdapter mustDoAdapter = this.this$0;
                                String name = ((ExperiencesItemAdapter.ExperiencesItemViewType) t).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                String sortedName = mustDoAdapter.getSortedName(name);
                                MustDoAdapter mustDoAdapter2 = this.this$0;
                                String name2 = ((ExperiencesItemAdapter.ExperiencesItemViewType) t2).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                            }
                        });
                    }
                    Iterator<T> it = this.selectedItemsList.iterator();
                    while (it.hasNext()) {
                        ((ExperiencesItemAdapter.ExperiencesItemViewType) it.next()).setSelected(true);
                    }
                    String title = experienceCategoryData.getTitle();
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list2 = this.selectedItemsList;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, ITEM_LIMIT_DEFAULT));
                    for (ExperiencesItemAdapter.ExperiencesItemViewType experiencesItemViewType : list2) {
                        i++;
                        arrayList6.add(new ExperienceAnalyticsItem(experiencesItemViewType.getExperienceItem(), experiencesItemViewType.getSelected(), experiencesItemViewType.getIsVQCapable(), experiencesItemViewType.getAvailable(), new SList1.Builder().order(Integer.valueOf(i)).itinerarySListTypes(getSListTypes(experiencesItemViewType, experienceCategoryData.getEntityType(), experienceCategoryData.getEntityTypes())).oneSourceId(FacilityExtensionKt.getOneSourceId(experiencesItemViewType.getExperienceItem())).section(experienceCategoryData.getTitle()).build()));
                    }
                    arrayList5.add(new ExperienceAnalyticsCategory(title, arrayList6));
                } else {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    PreferenceCategory preferenceCategory = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
                    objectRef.element = (preferenceCategory == null || (preferences = preferenceCategory.getPreferences()) == null) ? null : CollectionsKt.toList(preferences);
                    String entityType = experienceCategoryData.getEntityType();
                    if (entityType != null) {
                        List list3 = (List) objectRef.element;
                        if (list3 != null) {
                            arrayList4 = new ArrayList();
                            for (Object obj : list3) {
                                if (containsEntityType(((PreferenceExperience) obj).getFacilityId(), entityType)) {
                                    arrayList4.add(obj);
                                }
                            }
                        } else {
                            arrayList4 = null;
                        }
                        objectRef.element = arrayList4;
                    }
                    String facetId = experienceCategoryData.getFacetId();
                    if (facetId != null) {
                        List list4 = (List) objectRef.element;
                        if (list4 != null) {
                            arrayList3 = new ArrayList();
                            for (Object obj2 : list4) {
                                String[] categories = ((PreferenceExperience) obj2).getCategories();
                                if (categories != null ? ArraysKt.contains(categories, facetId) : false) {
                                    arrayList3.add(obj2);
                                }
                            }
                        } else {
                            arrayList3 = null;
                        }
                        objectRef.element = arrayList3;
                    }
                    if (experienceCategoryData.getOnlyVirtualQueue()) {
                        List list5 = (List) objectRef.element;
                        if (list5 != null) {
                            arrayList2 = new ArrayList();
                            for (Object obj3 : list5) {
                                Boolean boolIsVQCapable = ((PreferenceExperience) obj3).isVQCapable();
                                if (boolIsVQCapable != null ? boolIsVQCapable.booleanValue() : false) {
                                    arrayList2.add(obj3);
                                }
                            }
                        } else {
                            arrayList2 = null;
                        }
                        objectRef.element = arrayList2;
                    } else if (!experienceCategoryData.getIncludeVirtualQueue()) {
                        List list6 = (List) objectRef.element;
                        if (list6 != null) {
                            arrayList = new ArrayList();
                            for (Object obj4 : list6) {
                                Boolean boolIsVQCapable2 = ((PreferenceExperience) obj4).isVQCapable();
                                if (!(boolIsVQCapable2 != null ? boolIsVQCapable2.booleanValue() : false)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        objectRef.element = arrayList;
                    }
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list7 = this.availableExperiencesList;
                    if (list7.size() > 1) {
                        CollectionsKt.sortWith(list7, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$getAnalyticsCategories$lambda$1$$inlined$sortBy$2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                MustDoAdapter mustDoAdapter = this.this$0;
                                String name = ((ExperiencesItemAdapter.ExperiencesItemViewType) t).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                String sortedName = mustDoAdapter.getSortedName(name);
                                MustDoAdapter mustDoAdapter2 = this.this$0;
                                String name2 = ((ExperiencesItemAdapter.ExperiencesItemViewType) t2).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                            }
                        });
                    }
                    List<ExperiencesItemAdapter.ExperiencesItemViewType> list8 = this.availableExperiencesList;
                    ArrayList<ExperiencesItemAdapter.ExperiencesItemViewType> arrayList7 = new ArrayList();
                    for (Object obj5 : list8) {
                        ExperiencesItemAdapter.ExperiencesItemViewType experiencesItemViewType2 = (ExperiencesItemAdapter.ExperiencesItemViewType) obj5;
                        List list9 = (List) objectRef.element;
                        if (list9 != null) {
                            Iterator it2 = list9.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.areEqual(((PreferenceExperience) next).getFacilityId(), experiencesItemViewType2.getExperienceItem().getId()));
                            preferenceExperience = (PreferenceExperience) next;
                        } else {
                            preferenceExperience = null;
                        }
                        if (preferenceExperience != null) {
                            arrayList7.add(obj5);
                        }
                    }
                    if (!arrayList7.isEmpty()) {
                        String title2 = experienceCategoryData.getTitle();
                        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, ITEM_LIMIT_DEFAULT));
                        for (ExperiencesItemAdapter.ExperiencesItemViewType experiencesItemViewType3 : arrayList7) {
                            i++;
                            arrayList8.add(new ExperienceAnalyticsItem(experiencesItemViewType3.getExperienceItem(), experiencesItemViewType3.getSelected(), experiencesItemViewType3.getIsVQCapable(), experiencesItemViewType3.getAvailable(), new SList1.Builder().order(Integer.valueOf(i)).itinerarySListTypes(getSListTypes(experiencesItemViewType3, experienceCategoryData.getEntityType(), experienceCategoryData.getEntityTypes())).oneSourceId(FacilityExtensionKt.getOneSourceId(experiencesItemViewType3.getExperienceItem())).section(experienceCategoryData.getTitle()).build()));
                        }
                        arrayList5.add(new ExperienceAnalyticsCategory(title2, arrayList8));
                    }
                }
                PreferenceCategory preferenceCategory2 = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
                List list10 = (preferenceCategory2 == null || (preferences2 = preferenceCategory2.getPreferences()) == null) ? null : CollectionsKt.toList(preferences2);
                List<UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType> list11 = this.unavailableExperiencesList;
                ArrayList arrayList9 = new ArrayList();
                for (Object obj6 : list11) {
                    UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType unavailableExperiencesItemViewType = (UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) obj6;
                    if (list10 != null) {
                        Iterator it3 = list10.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (!Intrinsics.areEqual(((PreferenceExperience) next2).getFacilityId(), unavailableExperiencesItemViewType.getExperienceItem().getId()));
                        preferenceExperience2 = (PreferenceExperience) next2;
                    } else {
                        preferenceExperience2 = null;
                    }
                    if (preferenceExperience2 != null) {
                        arrayList9.add(obj6);
                    }
                }
                List mutableList = CollectionsKt.toMutableList(arrayList9);
                if (!mutableList.isEmpty()) {
                    if (mutableList.size() > 1) {
                        CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$getAnalyticsCategories$lambda$1$$inlined$sortBy$3
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                MustDoAdapter mustDoAdapter = this.this$0;
                                String name = ((UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) t).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                String sortedName = mustDoAdapter.getSortedName(name);
                                MustDoAdapter mustDoAdapter2 = this.this$0;
                                String name2 = ((UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType) t2).getExperienceItem().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                return ComparisonsKt.compareValues(sortedName, mustDoAdapter2.getSortedName(name2));
                            }
                        });
                    }
                    String string = this.recommenderThemer.getString(MerlinStringType.ExperiencesUnavailableExperiencesHeader);
                    List<UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType> list12 = mutableList;
                    ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, ITEM_LIMIT_DEFAULT));
                    for (UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType unavailableExperiencesItemViewType2 : list12) {
                        i++;
                        arrayList10.add(new ExperienceAnalyticsItem(unavailableExperiencesItemViewType2.getExperienceItem(), false, false, false, new SList1.Builder().order(Integer.valueOf(i)).oneSourceId(FacilityExtensionKt.getOneSourceId(unavailableExperiencesItemViewType2.getExperienceItem())).section(this.recommenderThemer.getString(MerlinStringType.ExperiencesUnavailableExperiencesHeader)).build()));
                    }
                    arrayList5.add(new ExperienceAnalyticsCategory(string, arrayList10));
                }
            }
        }
        return arrayList5;
    }

    @NotNull
    public final List<ExperienceCategoryData> getAvailableCategories() {
        return this._availableCategories;
    }

    @Nullable
    public final List<PreferenceExperience> getAvailableExperiences() {
        List preferences;
        PreferenceCategory preferenceCategory = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
        if (preferenceCategory == null || (preferences = preferenceCategory.getPreferences()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : preferences) {
            Boolean boolIsAvailable = ((PreferenceExperience) obj).isAvailable();
            if (boolIsAvailable != null ? boolIsAvailable.booleanValue() : false) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<ExperienceCategoryData> getCategories() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List listEmptyList;
        ArrayList arrayList3;
        ArrayList arrayList4;
        PreferenceExperience preferenceExperience;
        Object next;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        List preferences;
        List experienceCategories = this.recommenderThemer.getExperienceCategories();
        List listSortedWith = experienceCategories != null ? CollectionsKt.sortedWith(experienceCategories, new Comparator() { // from class: com.disney.wdpro.recommender.ui.experiences.MustDoAdapter$getCategories$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ExperienceCategoryData) t).getPriority()), Integer.valueOf(((ExperienceCategoryData) t2).getPriority()));
            }
        }) : null;
        ArrayList arrayList8 = new ArrayList();
        if (listSortedWith != null) {
            int i = 0;
            for (Object obj : listSortedWith) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ExperienceCategoryData experienceCategoryData = (ExperienceCategoryData) obj;
                if (experienceCategoryData.getContainsSelections()) {
                    arrayList8.add(experienceCategoryData);
                } else {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    PreferenceCategory preferenceCategory = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
                    objectRef.element = (preferenceCategory == null || (preferences = preferenceCategory.getPreferences()) == null) ? null : CollectionsKt.toList(preferences);
                    if (experienceCategoryData.getEntityTypes() != null) {
                        List entityTypes = experienceCategoryData.getEntityTypes();
                        if (entityTypes != null) {
                            List list = (List) objectRef.element;
                            if (list != null) {
                                arrayList7 = new ArrayList();
                                for (Object obj2 : list) {
                                    PreferenceExperience preferenceExperience2 = (PreferenceExperience) obj2;
                                    List list2 = entityTypes;
                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                        Iterator it = list2.iterator();
                                        while (it.hasNext()) {
                                            if (containsEntityType(preferenceExperience2.getFacilityId(), (String) it.next())) {
                                                arrayList7.add(obj2);
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                arrayList7 = null;
                            }
                            objectRef.element = arrayList7;
                        }
                    } else {
                        String entityType = experienceCategoryData.getEntityType();
                        if (entityType != null) {
                            List list3 = (List) objectRef.element;
                            if (list3 != null) {
                                arrayList = new ArrayList();
                                for (Object obj3 : list3) {
                                    if (containsEntityType(((PreferenceExperience) obj3).getFacilityId(), entityType)) {
                                        arrayList.add(obj3);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            objectRef.element = arrayList;
                        }
                    }
                    String facetId = experienceCategoryData.getFacetId();
                    if (facetId != null) {
                        List list4 = (List) objectRef.element;
                        if (list4 != null) {
                            arrayList6 = new ArrayList();
                            for (Object obj4 : list4) {
                                String[] categories = ((PreferenceExperience) obj4).getCategories();
                                if (categories != null ? ArraysKt.contains(categories, facetId) : false) {
                                    arrayList6.add(obj4);
                                }
                            }
                        } else {
                            arrayList6 = null;
                        }
                        objectRef.element = arrayList6;
                    }
                    if (experienceCategoryData.getOnlyVirtualQueue()) {
                        List list5 = (List) objectRef.element;
                        if (list5 != null) {
                            arrayList5 = new ArrayList();
                            for (Object obj5 : list5) {
                                Boolean boolIsVQCapable = ((PreferenceExperience) obj5).isVQCapable();
                                if (boolIsVQCapable != null ? boolIsVQCapable.booleanValue() : false) {
                                    arrayList5.add(obj5);
                                }
                            }
                        } else {
                            arrayList5 = null;
                        }
                        objectRef.element = arrayList5;
                    } else if (!experienceCategoryData.getIncludeVirtualQueue()) {
                        List list6 = (List) objectRef.element;
                        if (list6 != null) {
                            arrayList2 = new ArrayList();
                            for (Object obj6 : list6) {
                                Boolean boolIsVQCapable2 = ((PreferenceExperience) obj6).isVQCapable();
                                if (!(boolIsVQCapable2 != null ? boolIsVQCapable2.booleanValue() : false)) {
                                    arrayList2.add(obj6);
                                }
                            }
                        } else {
                            arrayList2 = null;
                        }
                        objectRef.element = arrayList2;
                    }
                    List list7 = (List) objectRef.element;
                    if (list7 != null) {
                        List list8 = list7;
                        listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, ITEM_LIMIT_DEFAULT));
                        Iterator it2 = list8.iterator();
                        while (it2.hasNext()) {
                            listEmptyList.add(((PreferenceExperience) it2.next()).getFacilityId());
                        }
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    Map mapG = getFacilityRepository().g(listEmptyList);
                    List list9 = (List) objectRef.element;
                    if (list9 != null) {
                        arrayList3 = new ArrayList();
                        for (Object obj7 : list9) {
                            if (mapG.containsKey(((PreferenceExperience) obj7).getFacilityId())) {
                                arrayList3.add(obj7);
                            }
                        }
                    } else {
                        arrayList3 = null;
                    }
                    objectRef.element = arrayList3;
                    List<PreferenceExperience> availableExperiences = getAvailableExperiences();
                    if (availableExperiences != null) {
                        arrayList4 = new ArrayList();
                        for (Object obj8 : availableExperiences) {
                            PreferenceExperience preferenceExperience3 = (PreferenceExperience) obj8;
                            List list10 = (List) objectRef.element;
                            if (list10 != null) {
                                Iterator it3 = list10.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                } while (!Intrinsics.areEqual(((PreferenceExperience) next).getFacilityId(), preferenceExperience3.getFacilityId()));
                                preferenceExperience = (PreferenceExperience) next;
                            } else {
                                preferenceExperience = null;
                            }
                            if (preferenceExperience != null) {
                                arrayList4.add(obj8);
                            }
                        }
                    } else {
                        arrayList4 = null;
                    }
                    if (arrayList4 != null && (arrayList4.isEmpty() ^ true)) {
                        arrayList8.add(experienceCategoryData);
                    }
                }
                i = i2;
            }
        }
        return arrayList8;
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter, com.disney.wdpro.recommender.ui.scroll.MenuOnThresholdDetectedListener.CategoryAdapterPosition
    public int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition) {
        g gVar = getItems().get(itemAdapterPosition);
        if (Intrinsics.areEqual(gVar, this.unavailableExperiencesHeaderViewItem) || gVar.getViewType() == 1019) {
            return -2;
        }
        return super.getCategoryTabPositionByAdapterPosition(itemAdapterPosition);
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    @NotNull
    public final l getFacilityRepository() {
        l lVar = this.facilityRepository;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityRepository");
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
        Iterator<ExperiencesItemAdapter.ExperiencesItemViewType> it = this.selectedItemsList.iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getExperienceItem());
        }
        Intrinsics.checkNotNull(arrayListI);
        return CollectionsKt.toMutableList(arrayListI);
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final int getTabsMenuAdapterPosition() {
        return this.tabsMenuAdapterPosition;
    }

    public final void initExperiences(@NotNull ParkExperiencesData experiences, boolean useServerSelectionIfEmpty) {
        List preferences;
        Object next;
        String title;
        Intrinsics.checkNotNullParameter(experiences, "experiences");
        Set<String> stringSet = getSharedPreferences().getStringSet("recommenderSavedExperiences", SetsKt.emptySet());
        ArrayList arrayList = new ArrayList();
        this.selectedItemsList.clear();
        ArrayList arrayList2 = new ArrayList();
        this.availableExperiencesList.clear();
        this.unavailableExperiencesList.clear();
        this.selectedItemsList.clear();
        Integer num = (Integer) this.viewModel.maxPriorityExperiences$recommender_lib_release().getValue();
        setItemLimit(num != null ? num.intValue() : ITEM_LIMIT_DEFAULT);
        this._availableCategories = getCategories();
        int i = WhenMappings.$EnumSwitchMapping$0[this.entryPoint.ordinal()];
        boolean z = i == 1 || i == 2 || i == 3;
        List list = (List) experiences.getAvailableExperiences().getValue();
        if (list != null) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Facility facility = (Facility) obj;
                PreferenceCategory preferenceCategory = (PreferenceCategory) this.viewModel.priorityExperiences$recommender_lib_release().getValue();
                if (preferenceCategory != null && (preferences = preferenceCategory.getPreferences()) != null) {
                    Iterator it = preferences.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((PreferenceExperience) next).getFacilityId(), facility.getId()));
                    PreferenceExperience preferenceExperience = (PreferenceExperience) next;
                    if (preferenceExperience != null) {
                        Boolean boolIsAvailable = preferenceExperience.isAvailable();
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolIsAvailable, bool)) {
                            ExperienceCategoryData categoryData = getCategoryData(facility);
                            Boolean boolIsEAFlexCapable = preferenceExperience.isEAFlexCapable();
                            int itemLimit = getItemLimit();
                            int selectionLimit = categoryData != null ? categoryData.getSelectionLimit() : 5;
                            if (categoryData == null || (title = categoryData.getTitle()) == null) {
                                title = "";
                            }
                            ExperiencesItemAdapter.ExperiencesItemViewType experiencesItemViewType = new ExperiencesItemAdapter.ExperiencesItemViewType(facility, boolIsEAFlexCapable, itemLimit, selectionLimit, title, this.selectedItemsList);
                            Boolean boolIsVQCapable = preferenceExperience.isVQCapable();
                            experiencesItemViewType.setVQCapable(boolIsVQCapable != null ? boolIsVQCapable.booleanValue() : false);
                            experiencesItemViewType.setShowHeight(z);
                            if (stringSet != null && stringSet.contains(facility.getId())) {
                                arrayList2.add(experiencesItemViewType);
                            } else if (preferenceExperience.getSelected()) {
                                arrayList.add(experiencesItemViewType);
                            }
                            this.availableExperiencesList.add(experiencesItemViewType);
                        } else {
                            this.unavailableExperiencesList.add(Intrinsics.areEqual(preferenceExperience.getUnderRefurbishment(), bool) ? new UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType(facility, this.recommenderThemer.getString(MerlinStringType.ExperiencesRefurbishmentDescription)) : new UnavailableExperiencesItemAdapter.UnavailableExperiencesItemViewType(facility, this.recommenderThemer.getString(MerlinStringType.ExperiencesClosedDescription)));
                        }
                    }
                }
                i2 = i3;
            }
        }
        if (arrayList2.isEmpty() && useServerSelectionIfEmpty) {
            this.selectedItemsList.addAll(arrayList);
        } else {
            this.selectedItemsList.addAll(arrayList2);
        }
        Iterator<T> it2 = this.selectedItemsList.iterator();
        while (it2.hasNext()) {
            ((ExperiencesItemAdapter.ExperiencesItemViewType) it2.next()).setSelected(true);
        }
        ArrayList arrayList3 = new ArrayList();
        for (ExperienceCategoryData experienceCategoryData : this._availableCategories) {
            arrayList3.add(new TabMenuModel(experienceCategoryData.getTabTitle(), experienceCategoryData.getIcon().getSrc(), null, false, false, 28, null));
        }
        this.categoriesTabMenuViewItem = new CategoryTabMenuAdapter.CategoryTabMenuViewType(arrayList3, this.recommenderThemer);
        this.actions.onSelectedItemsUpdated();
        updateList$default(this, 0, 1, null);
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
            ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
        }
    }

    @Override // com.disney.wdpro.recommender.ui.common.MenuRecyclerViewAdapter
    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = getDelegateAdapters().e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public final void setFacilityRepository(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.facilityRepository = lVar;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setTabsMenuAdapterPosition(int i) {
        this.tabsMenuAdapterPosition = i;
    }
}
