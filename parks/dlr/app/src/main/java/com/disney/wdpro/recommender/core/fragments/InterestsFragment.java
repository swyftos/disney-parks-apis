package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.InterestCategoryData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.InterestsAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.InterestsActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.model.InterestCategory;
import com.disney.wdpro.recommender.core.model.PrePlanningType;
import com.disney.wdpro.recommender.core.model.PreferenceInterest;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentInterestsBinding;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.PerformanceUtils;
import com.disney.wdpro.recommender.services.model.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.ui.interests.InterestsAdapter;
import com.disney.wdpro.recommender.ui.interfaces.RecyclerViewItemClickListener;
import com.disney.wdpro.recommender.ui.interfaces.TabsMenuListener;
import com.disney.wdpro.recommender.ui.itemdecoration.VerticalSpaceItemDecoration;
import com.disney.wdpro.recommender.ui.scroll.MenuLinearSmoothScroller;
import com.disney.wdpro.recommender.ui.scroll.MenuOnScrollListener;
import com.disney.wdpro.recommender.ui.scroll.MenuOnThresholdDetectedListener;
import com.disney.wdpro.recommender.ui.scroll.MenuVisibilityChangeListener;
import com.disney.wdpro.recommender.ui.scroll.MenuVisibilityScrollListener;
import com.disney.wdpro.recommender.ui.scroll.MenuVisibilityThresholdCalculator;
import com.disney.wdpro.recommender.ui.tab.TabMenuModel;
import com.disney.wdpro.recommender.ui.tab.TabMenuState;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import com.disney.wdpro.recommender.ui.tab.TabsMenuViewAdapter;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000É\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0005*\u0001x\b\u0007\u0018\u0000 {2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001{B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\bJ\u001f\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\bJ\u0019\u00104\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b4\u0010\u0014J\u0019\u00105\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b5\u0010\u0014R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010_\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010i\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010v\u001a\u00020u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010y\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010z¨\u0006|"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/InterestsFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuCategoryChangeListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/InterestsActions;", "<init>", "()V", "", "setupMenuTabs", "", "categoryTabPosition", "scrollInterestsListToCategory", "(I)V", "loadInterests", "updateCTAState", "", "categoryName", "trackCategorySelectedAnalytics", "(Ljava/lang/String;)V", "trackInterestScreenLoaded", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCurrentPageActivate", "onResume", "onCurrentPageDeactivate", "categoryPosition", "onTabClicked", "(ILjava/lang/String;)V", "prevCategoryTabPosition", "newCategoryTabPosition", "onCategoryChange", "(II)V", "onSelectedItemsUpdated", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/InterestsAnalytics;", "interestsAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/InterestsAnalytics;", "getInterestsAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/InterestsAnalytics;", "setInterestsAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/InterestsAnalytics;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/databinding/FragmentInterestsBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentInterestsBinding;", "binding", "Lcom/disney/wdpro/recommender/ui/interests/InterestsAdapter;", "interestsAdapter", "Lcom/disney/wdpro/recommender/ui/interests/InterestsAdapter;", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "tabsMenu", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "getTabsMenu", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "setTabsMenu", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;)V", "Landroidx/recyclerview/widget/GridLayoutManager;", "mLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;", "linearSmoothScroller", "Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;", "getLinearSmoothScroller", "()Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;", "setLinearSmoothScroller", "(Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;)V", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener;", "thresholdDetectionListener", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "isV1", "Z", "com/disney/wdpro/recommender/core/fragments/InterestsFragment$menuRevealHideListener$1", "menuRevealHideListener", "Lcom/disney/wdpro/recommender/core/fragments/InterestsFragment$menuRevealHideListener$1;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterestsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestsFragment.kt\ncom/disney/wdpro/recommender/core/fragments/InterestsFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,560:1\n10468#2:561\n10890#2,2:562\n10892#2,3:571\n13216#2,3:592\n774#3:564\n865#3,2:565\n1563#3:567\n1634#3,3:568\n1869#3,2:574\n1563#3:576\n1634#3,3:577\n1869#3,2:580\n1563#3:582\n1634#3,3:583\n1869#3,2:586\n1563#3:588\n1634#3,3:589\n1374#3:595\n1460#3,5:596\n1573#3:601\n1604#3,4:602\n1563#3:606\n1634#3,3:607\n1563#3:610\n1634#3,3:611\n1563#3:614\n1634#3,3:615\n1374#3:618\n1460#3,5:619\n1878#3,3:624\n1#4:627\n*S KotlinDebug\n*F\n+ 1 InterestsFragment.kt\ncom/disney/wdpro/recommender/core/fragments/InterestsFragment\n*L\n286#1:561\n286#1:562,2\n286#1:571,3\n500#1:592,3\n288#1:564\n288#1:565,2\n290#1:567\n290#1:568,3\n328#1:574,2\n389#1:576\n389#1:577,3\n413#1:580,2\n448#1:582\n448#1:583,3\n463#1:586,2\n487#1:588\n487#1:589,3\n506#1:595\n506#1:596,5\n507#1:601\n507#1:602,4\n215#1:606\n215#1:607,3\n225#1:610\n225#1:611,3\n228#1:614\n228#1:615,3\n243#1:618\n243#1:619,5\n244#1:624,3\n*E\n"})
public final class InterestsFragment extends RecommenderBaseFragment implements ViewPageActions, TabsMenuListener, MenuOnThresholdDetectedListener.MenuCategoryChangeListener, ErrorBannerFragment.d, InterestsActions {
    public static final int MARGIN_PROGRESS_BOTTOM = 45;

    @Nullable
    private VistaRadialLoader inlineLoader;

    @Nullable
    private InterestsAdapter interestsAdapter;

    @Inject
    public InterestsAnalytics interestsAnalytics;
    private boolean isV1;

    @Nullable
    private MenuLinearSmoothScroller linearSmoothScroller;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Nullable
    private GridLayoutManager mLayoutManager;

    @Nullable
    private TabMenuView tabsMenu;

    @Nullable
    private MenuOnThresholdDetectedListener thresholdDetectionListener;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(InterestsFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentInterestsBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, InterestsFragment$binding$2.INSTANCE);

    @NotNull
    private final InterestsFragment$menuRevealHideListener$1 menuRevealHideListener = new MenuVisibilityChangeListener() { // from class: com.disney.wdpro.recommender.core.fragments.InterestsFragment$menuRevealHideListener$1
        public void hideMenu() {
            List categories;
            InterestsAdapter interestsAdapter = this.this$0.interestsAdapter;
            if (((interestsAdapter == null || (categories = interestsAdapter.getCategories()) == null) ? 0 : categories.size()) > 1) {
                TabMenuView tabsMenu = this.this$0.getTabsMenu();
                if (tabsMenu != null) {
                    tabsMenu.hideTabs();
                }
                this.this$0.getBinding().tabMenuGradient.setVisibility(4);
            }
        }

        public void showMenu() {
            List categories;
            InterestsAdapter interestsAdapter = this.this$0.interestsAdapter;
            if (((interestsAdapter == null || (categories = interestsAdapter.getCategories()) == null) ? 0 : categories.size()) > 1) {
                TabMenuView tabsMenu = this.this$0.getTabsMenu();
                if (tabsMenu != null) {
                    tabsMenu.setTabGridWidth(0);
                }
                TabMenuView tabsMenu2 = this.this$0.getTabsMenu();
                if (tabsMenu2 != null) {
                    tabsMenu2.revealTabs();
                }
                TabMenuView tabsMenu3 = this.this$0.getTabsMenu();
                if (tabsMenu3 != null) {
                    tabsMenu3.requestLayout();
                }
                this.this$0.getBinding().tabMenuGradient.setVisibility(0);
            }
        }
    };

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/InterestsFragment$Companion;", "", "<init>", "()V", "MARGIN_PROGRESS_BOTTOM", "", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/InterestsFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterestsFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final InterestsFragment newInstance(@Nullable Bundle args) {
            InterestsFragment interestsFragment = new InterestsFragment();
            interestsFragment.setArguments(args);
            return interestsFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentInterestsBinding getBinding() {
        return (FragmentInterestsBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void loadInterests() {
        Collection collectionEmptyList;
        androidx.lifecycle.r0<InterestCategory[]> r0VarOnboardingInterests$recommender_lib_release;
        InterestCategory[] interestCategoryArr;
        androidx.lifecycle.r0<Set<String>> r0VarSelectedOnboardingInterests$recommender_lib_release;
        int size = 0;
        getBinding().selectionGroup.setVisibility(0);
        getBinding().continueButton.setAlpha(1.0f);
        getBinding().continueButton.setEnabled(true);
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarSelectedOnboardingInterests$recommender_lib_release = oldOnboardingViewModel.selectedOnboardingInterests$recommender_lib_release()) == null || (collectionEmptyList = (Set) r0VarSelectedOnboardingInterests$recommender_lib_release.getValue()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        Collection collection = collectionEmptyList;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarOnboardingInterests$recommender_lib_release = oldOnboardingViewModel2.onboardingInterests$recommender_lib_release()) != null && (interestCategoryArr = (InterestCategory[]) r0VarOnboardingInterests$recommender_lib_release.getValue()) != null) {
            Iterator it = ArraysKt.filterNotNull(interestCategoryArr).iterator();
            while (it.hasNext()) {
                size += ((InterestCategory) it.next()).getPreferences().size();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_NUM_INTERESTS, Integer.valueOf(size));
        PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        RecyclerView recyclerView = getBinding().rvContent;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvContent");
        performanceUtils.logLoadTime(oVar, RecommenderConstants.INTERESTS_SCREEN, recyclerView, linkedHashMap);
        InterestsAdapter interestsAdapter = this.interestsAdapter;
        if (interestsAdapter != null) {
            interestsAdapter.initInterests(CollectionsKt.toList(collection));
        }
        updateCTAState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(InterestsFragment interestsFragment) {
        FragmentPreplanningBinding binding;
        TextView textView;
        InterestsAnalytics interestsAnalytics = interestsFragment.getInterestsAnalytics();
        String simpleName = InterestsFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        interestsAnalytics.trackLoadingInterests(simpleName);
        interestsFragment.loadInterests();
        interestsFragment.setupMenuTabs();
        interestsFragment.updateCTAState();
        interestsFragment.trackInterestScreenLoaded();
        PrePlanningFragment prePlanningFragment = interestsFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && (binding = prePlanningFragment.getBinding()) != null && (textView = binding.fragmentNameDisplay) != null) {
            RecommenderAccessibilityUtils.INSTANCE.requestAccessibilityFocus(textView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onViewCreated$lambda$1(InterestsFragment interestsFragment, View view) throws NoWhenBranchMatchedException {
        Set<String> set;
        Collection collectionEmptyList;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        List listFilterNotNull;
        ItineraryParkHeaderData itineraryParkHeader;
        String parkName;
        List selectedItems;
        OldOnboardingViewModel oldOnboardingViewModel;
        List selectedItems2;
        InterestsAdapter interestsAdapter = interestsFragment.interestsAdapter;
        if (interestsAdapter == null || (selectedItems2 = interestsAdapter.getSelectedItems()) == null) {
            set = null;
        } else {
            List list = selectedItems2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.PreferenceInterest");
                arrayList.add(((PreferenceInterest) obj).getOptionId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        if (set != null && (oldOnboardingViewModel = interestsFragment.viewModel) != null) {
            oldOnboardingViewModel.onboardingInterestsSelected$recommender_lib_release(set);
        }
        InterestsAdapter interestsAdapter2 = interestsFragment.interestsAdapter;
        if (interestsAdapter2 == null || (selectedItems = interestsAdapter2.getSelectedItems()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            List list2 = selectedItems;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (Object obj2 : list2) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.PreferenceInterest");
                collectionEmptyList.add((PreferenceInterest) obj2);
            }
        }
        Collection collection = collectionEmptyList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((PreferenceInterest) it.next()).getOptionId());
        }
        if (collectionEmptyList.isEmpty()) {
            interestsFragment.getBinding().selectionGroup.setVisibility(8);
            InterestsAnalytics interestsAnalytics = interestsFragment.getInterestsAnalytics();
            com.disney.wdpro.commons.x time = interestsFragment.getTime();
            OldOnboardingViewModel oldOnboardingViewModel2 = interestsFragment.viewModel;
            interestsAnalytics.trackSelectInterestsSkip(DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel2 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue()));
        } else {
            OldOnboardingViewModel oldOnboardingViewModel3 = interestsFragment.viewModel;
            if (oldOnboardingViewModel3 != null) {
                String str = (String) oldOnboardingViewModel3.selectedParkId$recommender_lib_release().getValue();
                String str2 = "";
                if (str != null && (itineraryParkHeader = interestsFragment.getRecommenderThemer().getItineraryParkHeader((String) StringsKt.split$default(str, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0))) != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                    str2 = parkName;
                }
                ArrayList arrayList3 = new ArrayList();
                InterestCategory[] interestCategoryArr = (InterestCategory[]) oldOnboardingViewModel3.onboardingInterests$recommender_lib_release().getValue();
                if (interestCategoryArr != null && (listFilterNotNull = ArraysKt.filterNotNull(interestCategoryArr)) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = listFilterNotNull.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt.addAll(arrayList4, ((InterestCategory) it2.next()).getPreferences());
                    }
                    int i = 0;
                    for (Object obj3 : arrayList4) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        PreferenceInterest preferenceInterest = (PreferenceInterest) obj3;
                        if (arrayList2.contains(preferenceInterest.getOptionId())) {
                            arrayList3.add(new SList1.Builder().order(Integer.valueOf(i)).type(preferenceInterest.getDisplayName()).section(preferenceInterest.getCategoryName()).build());
                        }
                        i = i2;
                    }
                }
                interestsFragment.getInterestsAnalytics().trackSelectInterestsContinue(DateTimeUtilsKt.orTodayTrimedTime(interestsFragment.getTime(), (Long) oldOnboardingViewModel3.selectedDate$recommender_lib_release().getValue()), str2, CollectionsKt.joinToString$default(arrayList3, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.f1
                    public final Object invoke(Object obj4) {
                        return InterestsFragment.onViewCreated$lambda$1$4$3((SList1) obj4);
                    }
                }, 30, (Object) null));
            }
        }
        interestsFragment.getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
        interestsFragment.getBinding().continueButton.setEnabled(false);
        interestsFragment.getBinding().spinnerAnimationView.setVisibility(0);
        VistaRadialLoader vistaRadialLoader = interestsFragment.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader2 = interestsFragment.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        interestsFragment.getBinding().continueLoaderText.setText(interestsFragment.getRecommenderThemer().getString(MerlinStringType.ExperiencesSaveDescription));
        PrePlanningFragment prePlanningFragment = interestsFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onViewCreated$lambda$1$4$3(SList1 sList1) {
        Intrinsics.checkNotNullParameter(sList1, "sList1");
        return sList1.toString();
    }

    private final void scrollInterestsListToCategory(int categoryTabPosition) {
        InterestsAdapter interestsAdapter = this.interestsAdapter;
        Integer numValueOf = interestsAdapter != null ? Integer.valueOf(interestsAdapter.getAdapterPositionByCategoryTabPosition(categoryTabPosition)) : null;
        if (categoryTabPosition == -1 || this.linearSmoothScroller == null) {
            return;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            MenuLinearSmoothScroller menuLinearSmoothScroller = this.linearSmoothScroller;
            if (menuLinearSmoothScroller != null) {
                menuLinearSmoothScroller.setTargetPosition(iIntValue);
            }
        }
        GridLayoutManager gridLayoutManager = this.mLayoutManager;
        if (gridLayoutManager != null) {
            gridLayoutManager.startSmoothScroll(this.linearSmoothScroller);
        }
    }

    private final void setupMenuTabs() {
        TabMenuView tabMenuView;
        TabsMenuViewAdapter tabsMenuViewAdapter;
        List<InterestCategoryData> categories;
        ArrayList arrayList = new ArrayList();
        InterestsAdapter interestsAdapter = this.interestsAdapter;
        if (interestsAdapter != null && (categories = interestsAdapter.getCategories()) != null) {
            for (InterestCategoryData interestCategoryData : categories) {
                arrayList.add(new TabMenuModel(interestCategoryData.getTabTitle(), interestCategoryData.getIcon().getSrc(), (TabMenuState) null, false, false, 28, (DefaultConstructorMarker) null));
            }
        }
        TabMenuView tabMenuView2 = this.tabsMenu;
        if (tabMenuView2 != null && (tabsMenuViewAdapter = tabMenuView2.getTabsMenuViewAdapter()) != null) {
            tabsMenuViewAdapter.setRecommenderThemer(getRecommenderThemer());
        }
        TabMenuView tabMenuView3 = this.tabsMenu;
        if (tabMenuView3 != null) {
            tabMenuView3.setItems(arrayList);
        }
        TabMenuView tabMenuView4 = this.tabsMenu;
        if (tabMenuView4 != null) {
            tabMenuView4.selectCategoryByPosition(0);
        }
        TabMenuView tabMenuView5 = this.tabsMenu;
        if (tabMenuView5 == null || tabMenuView5.getVisibility() != 0 || (tabMenuView = this.tabsMenu) == null) {
            return;
        }
        tabMenuView.setTabGridWidth(0);
    }

    private final void trackCategorySelectedAnalytics(String categoryName) {
        Object second;
        int i;
        androidx.lifecycle.r0<InterestCategory[]> r0VarOnboardingInterests$recommender_lib_release;
        InterestCategory[] interestCategoryArr;
        List listFilterNotNull;
        ItineraryParkHeaderData itineraryParkHeader;
        String parkName;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
            String str = "";
            int size = 0;
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
                int iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
                i = iIntValue;
            } else {
                second = "";
                i = 0;
            }
            String str2 = (String) oldOnboardingViewModel.selectedParkId$recommender_lib_release().getValue();
            if (str2 != null && (itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader((String) StringsKt.split$default(str2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0))) != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                str = parkName;
            }
            String str3 = str;
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null && (r0VarOnboardingInterests$recommender_lib_release = oldOnboardingViewModel2.onboardingInterests$recommender_lib_release()) != null && (interestCategoryArr = (InterestCategory[]) r0VarOnboardingInterests$recommender_lib_release.getValue()) != null && (listFilterNotNull = ArraysKt.filterNotNull(interestCategoryArr)) != null) {
                Iterator it2 = listFilterNotNull.iterator();
                while (it2.hasNext()) {
                    size += ((InterestCategory) it2.next()).getPreferences().size();
                }
            }
            getInterestsAnalytics().trackSelectInterestsCategorySelected(i, (String) second, DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue()), str3, size, categoryName);
        }
    }

    private final void trackInterestScreenLoaded() {
        Object second;
        int i;
        Integer numValueOf;
        ArrayList arrayList;
        List listFilterNotNull;
        List<PreferenceInterest> preferences;
        ItineraryParkHeaderData itineraryParkHeader;
        String parkName;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
            String str = "";
            if (list != null) {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList2);
                int iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
                i = iIntValue;
            } else {
                second = "";
                i = 0;
            }
            String str2 = (String) oldOnboardingViewModel.selectedParkId$recommender_lib_release().getValue();
            if (str2 != null && (itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader((String) StringsKt.split$default(str2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0))) != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                str = parkName;
            }
            String str3 = str;
            InterestCategory[] interestCategoryArr = (InterestCategory[]) oldOnboardingViewModel.onboardingInterests$recommender_lib_release().getValue();
            if (interestCategoryArr != null) {
                numValueOf = 0;
                int length = interestCategoryArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    InterestCategory interestCategory = interestCategoryArr[i2];
                    numValueOf = Integer.valueOf(numValueOf.intValue() + ((interestCategory == null || (preferences = interestCategory.getPreferences()) == null) ? 0 : preferences.size()));
                }
            } else {
                numValueOf = null;
            }
            InterestCategory[] interestCategoryArr2 = (InterestCategory[]) oldOnboardingViewModel.onboardingInterests$recommender_lib_release().getValue();
            if (interestCategoryArr2 == null || (listFilterNotNull = ArraysKt.filterNotNull(interestCategoryArr2)) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = listFilterNotNull.iterator();
                while (it2.hasNext()) {
                    CollectionsKt.addAll(arrayList3, ((InterestCategory) it2.next()).getPreferences());
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                int i3 = 0;
                for (Object obj : arrayList3) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PreferenceInterest preferenceInterest = (PreferenceInterest) obj;
                    arrayList4.add(new SList1.Builder().order(Integer.valueOf(i3)).type(preferenceInterest.getDisplayName()).section(preferenceInterest.getCategoryName()).build());
                    i3 = i4;
                }
                arrayList = arrayList4;
            }
            String strJoinToString$default = arrayList != null ? CollectionsKt.joinToString$default(arrayList, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.d1
                public final Object invoke(Object obj2) {
                    return InterestsFragment.trackInterestScreenLoaded$lambda$0$5((SList1) obj2);
                }
            }, 30, (Object) null) : null;
            InterestsAnalytics interestsAnalytics = getInterestsAnalytics();
            String simpleName = InterestsFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            interestsAnalytics.trackSelectInterestsScreenLoad(simpleName, i, (String) second, DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue()), str3, numValueOf != null ? numValueOf.intValue() : 0, strJoinToString$default, oldOnboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence trackInterestScreenLoaded$lambda$0$5(SList1 sList1) {
        Intrinsics.checkNotNullParameter(sList1, "sList1");
        return sList1.toString();
    }

    private final void updateCTAState() {
        InterestsAdapter interestsAdapter;
        List selectedItems;
        List selectedItems2;
        InterestsAdapter interestsAdapter2 = this.interestsAdapter;
        if (interestsAdapter2 == null || (selectedItems2 = interestsAdapter2.getSelectedItems()) == null || !selectedItems2.isEmpty()) {
            getBinding().continueButton.setBackgroundResource(R.drawable.btn_gradient_selector);
            getBinding().continueButton.setTextColor(-1);
            getBinding().continueButton.setEnabled(true);
        } else {
            getBinding().continueButton.setBackgroundResource(R.drawable.btn_recommender_blue_selector);
            getBinding().continueButton.setTextColor(l4.h.d(getResources(), R.color.recommender_btn_blue, (Resources.Theme) null));
        }
        Button button = getBinding().continueButton;
        InterestsAdapter interestsAdapter3 = this.interestsAdapter;
        button.setText(((interestsAdapter3 != null ? interestsAdapter3.getSelectedItems() : null) == null || (interestsAdapter = this.interestsAdapter) == null || (selectedItems = interestsAdapter.getSelectedItems()) == null || !(selectedItems.isEmpty() ^ true)) ? getRecommenderThemer().getString(MerlinStringType.InterestsSkipCta) : getRecommenderThemer().getString(MerlinStringType.InterestsContinueCta));
    }

    @NotNull
    public final InterestsAnalytics getInterestsAnalytics() {
        InterestsAnalytics interestsAnalytics = this.interestsAnalytics;
        if (interestsAnalytics != null) {
            return interestsAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("interestsAnalytics");
        return null;
    }

    @Nullable
    public final MenuLinearSmoothScroller getLinearSmoothScroller() {
        return this.linearSmoothScroller;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    @Nullable
    public final TabMenuView getTabsMenu() {
        return this.tabsMenu;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public void onCategoryChange(int prevCategoryTabPosition, int newCategoryTabPosition) {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.changeSelectedCategory(newCategoryTabPosition);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_interests, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.c1
            public final Object invoke() {
                return InterestsFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        OldOnboardingViewModel oldOnboardingViewModel;
        getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
        getBinding().continueButton.setEnabled(false);
        getBinding().spinnerAnimationView.setVisibility(0);
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        getBinding().continueLoaderText.setText(getRecommenderThemer().getString(MerlinStringType.ExperiencesSaveDescription));
        if (getEntryPoint(this.viewModel) != RecommenderEntryPoint.Preferences || (oldOnboardingViewModel = this.viewModel) == null) {
            return;
        }
        oldOnboardingViewModel.priorityExperiencesSelection$recommender_lib_release(false);
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        getBinding().tabMenuList.setVisibility(4);
        getBinding().rvContent.smoothScrollToPosition(0);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.InterestsActions
    public void onSelectedItemsUpdated() {
        Set<String> set;
        OldOnboardingViewModel oldOnboardingViewModel;
        List selectedItems;
        InterestsAdapter interestsAdapter = this.interestsAdapter;
        if (interestsAdapter == null || (selectedItems = interestsAdapter.getSelectedItems()) == null) {
            set = null;
        } else {
            List list = selectedItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.PreferenceInterest");
                arrayList.add(((PreferenceInterest) obj).getOptionId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        if (set != null && (oldOnboardingViewModel = this.viewModel) != null) {
            oldOnboardingViewModel.onboardingInterestsSelected$recommender_lib_release(set);
        }
        updateCTAState();
    }

    public void onTabClicked(int categoryPosition, @NotNull String categoryName) {
        TabsMenuViewAdapter tabsMenuViewAdapter;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        TabMenuView tabMenuView = this.tabsMenu;
        Integer numValueOf = (tabMenuView == null || (tabsMenuViewAdapter = tabMenuView.getTabsMenuViewAdapter()) == null) ? null : Integer.valueOf(tabsMenuViewAdapter.getSelectedItemPosition());
        if (numValueOf != null && numValueOf.intValue() == categoryPosition) {
            return;
        }
        InterestsAdapter interestsAdapter = this.interestsAdapter;
        if (interestsAdapter != null) {
            interestsAdapter.categorySelected(categoryPosition);
        }
        scrollInterestsListToCategory(categoryPosition);
        trackCategorySelectedAnalytics(categoryName);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Collection collectionEmptyList;
        androidx.lifecycle.r0<InterestCategory[]> r0VarOnboardingInterests$recommender_lib_release;
        InterestCategory[] interestCategoryArr;
        Collection collectionEmptyList2;
        List<PreferenceInterest> preferences;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecommenderEntryPoint entryPoint = getEntryPoint(this.viewModel);
        PrePlanningType prePlanningType = PrePlanningType.INTERESTS;
        this.isV1 = false;
        TabMenuView tabMenuView = getBinding().tabMenuList;
        this.tabsMenu = tabMenuView;
        if (tabMenuView != null) {
            tabMenuView.setTabsMenuListener(this);
        }
        TabMenuView tabMenuView2 = this.tabsMenu;
        if (tabMenuView2 != null && (viewTreeObserver = tabMenuView2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.core.fragments.InterestsFragment.onViewCreated.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    TabMenuView tabsMenu = InterestsFragment.this.getTabsMenu();
                    Intrinsics.checkNotNull(tabsMenu);
                    if (tabsMenu.getMeasuredHeight() > 0) {
                        TabMenuView tabsMenu2 = InterestsFragment.this.getTabsMenu();
                        if (tabsMenu2 != null && (viewTreeObserver2 = tabsMenu2.getViewTreeObserver()) != null) {
                            viewTreeObserver2.removeOnGlobalLayoutListener(this);
                        }
                        InterestsFragment interestsFragment = InterestsFragment.this;
                        TabMenuView tabsMenu3 = InterestsFragment.this.getTabsMenu();
                        Intrinsics.checkNotNull(tabsMenu3);
                        int measuredHeight = tabsMenu3.getMeasuredHeight();
                        Context contextRequireContext = InterestsFragment.this.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        interestsFragment.setLinearSmoothScroller(new MenuLinearSmoothScroller(measuredHeight, contextRequireContext));
                    }
                }
            });
        }
        Context context = getContext();
        if (context != null && entryPoint == RecommenderEntryPoint.Preferences) {
            ViewGroup.LayoutParams layoutParams = getBinding().interestsCardview.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) (45 * context.getResources().getDisplayMetrics().density);
            getBinding().interestsCardview.setLayoutParams(marginLayoutParams);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Intrinsics.checkNotNull(oldOnboardingViewModel);
        this.interestsAdapter = new InterestsAdapter(contextRequireContext, prePlanningType, this, recommenderThemer, oldOnboardingViewModel, new RecyclerViewItemClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.InterestsFragment.onViewCreated.3
            public void onMenuItemCLick(View view2, com.disney.wdpro.commons.adapter.g viewType) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                viewType.getViewType();
                InterestsFragment.this.onSelectedItemsUpdated();
            }

            public void onTooManyItemsSelected(View view2, com.disney.wdpro.commons.adapter.g viewType) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                InterestsFragment interestsFragment = InterestsFragment.this;
                interestsFragment.showErrorBanner(interestsFragment.getRecommenderThemer().getString(MerlinStringType.InterestsMaxLimitErrorDescription), InterestsFragment.this.getRecommenderThemer().getString(MerlinStringType.InterestsMaxLimitErrorHeader), null, false, false);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
            public void onTooManyItemsSelected(View view2, com.disney.wdpro.commons.adapter.g viewType, MerlinStringType errorDescription, Map<String, ? extends Object> replacementDescription, MerlinStringType errorTitle, Map<String, ? extends Object> replacementTitle) throws NotImplementedError {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
                Intrinsics.checkNotNullParameter(replacementDescription, "replacementDescription");
                Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
                Intrinsics.checkNotNullParameter(replacementTitle, "replacementTitle");
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }
        }, this);
        this.mLayoutManager = new GridLayoutManager(getActivity(), 2, 1, false);
        GridLayoutManager.d dVar = new GridLayoutManager.d() { // from class: com.disney.wdpro.recommender.core.fragments.InterestsFragment$onViewCreated$lookup$1
            public int getSpanSize(int position) {
                InterestsAdapter interestsAdapter = this.this$0.interestsAdapter;
                if (interestsAdapter == null) {
                    return 1;
                }
                int itemViewType = interestsAdapter.getItemViewType(position);
                return (itemViewType == 1005 || itemViewType == 10001 || itemViewType == 10091) ? 2 : 1;
            }
        };
        GridLayoutManager gridLayoutManager = this.mLayoutManager;
        if (gridLayoutManager != null) {
            gridLayoutManager.J(dVar);
        }
        getBinding().rvContent.setLayoutManager(this.mLayoutManager);
        InterestsAdapter interestsAdapter = this.interestsAdapter;
        Intrinsics.checkNotNull(interestsAdapter);
        this.thresholdDetectionListener = new MenuOnThresholdDetectedListener(interestsAdapter, this, 2, (MenuOnThresholdDetectedListener.MenuValidCategoryListener) null, 8, (DefaultConstructorMarker) null);
        RecyclerView recyclerView = getBinding().rvContent;
        GridLayoutManager gridLayoutManager2 = this.mLayoutManager;
        Intrinsics.checkNotNull(gridLayoutManager2);
        MenuOnThresholdDetectedListener menuOnThresholdDetectedListener = this.thresholdDetectionListener;
        Intrinsics.checkNotNull(menuOnThresholdDetectedListener);
        recyclerView.addOnScrollListener(new MenuOnScrollListener(gridLayoutManager2, menuOnThresholdDetectedListener));
        getBinding().rvContent.addOnScrollListener(new MenuVisibilityScrollListener(new MenuVisibilityThresholdCalculator() { // from class: com.disney.wdpro.recommender.core.fragments.InterestsFragment.onViewCreated.4
            public int calculateVisibilityThreshold() {
                InterestsAdapter interestsAdapter2 = InterestsFragment.this.interestsAdapter;
                if (interestsAdapter2 != null) {
                    return interestsAdapter2.getTabsMenuAdapterPosition();
                }
                return -1;
            }
        }, this.menuRevealHideListener));
        getBinding().rvContent.setAdapter(this.interestsAdapter);
        getBinding().rvContent.addItemDecoration(new VerticalSpaceItemDecoration(getResources().getDimensionPixelSize(R.dimen.margin_small)));
        getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader = getBinding().loader;
        this.inlineLoader = vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderInterestsLoader", Reflection.getOrCreateKotlinClass(InterestsFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.PARTIAL, MapsKt.emptyMap()));
        }
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.e1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                InterestsFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarOnboardingInterests$recommender_lib_release = oldOnboardingViewModel2.onboardingInterests$recommender_lib_release()) == null || (interestCategoryArr = (InterestCategory[]) r0VarOnboardingInterests$recommender_lib_release.getValue()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            collectionEmptyList = new ArrayList();
            for (InterestCategory interestCategory : interestCategoryArr) {
                if (interestCategory == null || (preferences = interestCategory.getPreferences()) == null) {
                    collectionEmptyList2 = CollectionsKt.emptyList();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : preferences) {
                        if (((PreferenceInterest) obj).getSelected()) {
                            arrayList.add(obj);
                        }
                    }
                    collectionEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        collectionEmptyList2.add(((PreferenceInterest) it.next()).getOptionId());
                    }
                }
                CollectionsKt.addAll(collectionEmptyList, collectionEmptyList2);
            }
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null) {
            oldOnboardingViewModel3.onboardingInterestsSelected$recommender_lib_release(CollectionsKt.toSet(collectionEmptyList));
        }
        loadInterests();
        setupMenuTabs();
        updateCTAState();
    }

    public final void setInterestsAnalytics(@NotNull InterestsAnalytics interestsAnalytics) {
        Intrinsics.checkNotNullParameter(interestsAnalytics, "<set-?>");
        this.interestsAnalytics = interestsAnalytics;
    }

    public final void setLinearSmoothScroller(@Nullable MenuLinearSmoothScroller menuLinearSmoothScroller) {
        this.linearSmoothScroller = menuLinearSmoothScroller;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setTabsMenu(@Nullable TabMenuView tabMenuView) {
        this.tabsMenu = tabMenuView;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
