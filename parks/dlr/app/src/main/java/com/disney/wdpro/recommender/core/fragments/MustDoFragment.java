package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperienceCategoryData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.MustDoActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.event.PriorityExperiencesSelectionV3Event;
import com.disney.wdpro.recommender.core.model.ExperienceAnalyticsCategory;
import com.disney.wdpro.recommender.core.model.ExperienceAnalyticsItem;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import com.disney.wdpro.recommender.core.model.PrePlanningType;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.model.PreferenceExperience;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentMustDosBinding;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.PerformanceUtils;
import com.disney.wdpro.recommender.services.model.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.services.model.V3OnboardingErrorStates;
import com.disney.wdpro.recommender.ui.experiences.MustDoAdapter;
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
import com.squareup.otto.Subscribe;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0002°\u0001\b\u0007\u0018\u0000 ³\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002³\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\tJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\tJ\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J-\u00103\u001a\u0004\u0018\u0001022\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u0002022\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0010H\u0016¢\u0006\u0004\b8\u0010\tJ\u000f\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b9\u0010\tJ\u000f\u0010:\u001a\u00020\u0010H\u0016¢\u0006\u0004\b:\u0010\tJ\u001f\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b>\u0010\u0017J\u000f\u0010?\u001a\u00020\u0010H\u0016¢\u0006\u0004\b?\u0010\tJ\u001f\u0010B\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u0014H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0010H\u0016¢\u0006\u0004\bD\u0010\tJ'\u0010I\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\u00142\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u000eH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00102\u0006\u0010L\u001a\u00020KH\u0007¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\u00102\b\u0010O\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bP\u0010$J\r\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bQ\u0010\tJ\u0019\u0010R\u001a\u00020\u00102\b\u0010O\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bR\u0010$R\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b[\u0010\\\u0012\u0004\ba\u0010\t\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0086\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R,\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010¥\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¤\u0001R!\u0010¨\u0001\u001a\n\u0012\u0005\u0012\u00030§\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R!\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030§\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010©\u0001R!\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010©\u0001R!\u0010\u00ad\u0001\u001a\u00020\u000b8B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010\u009f\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010±\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001¨\u0006´\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/MustDoFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuCategoryChangeListener;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$MenuValidCategoryListener;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/MustDoActions;", "<init>", "()V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "", "getParkNameOrEmpty", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Ljava/lang/String;", "", "isSkippingSelections", "", "processContinueButtonAnalytics", "(Z)V", "setupMenuTabs", "", "categoryTabPosition", "scrollMustDosToCategory", "(I)V", "useServerSelectionIfEmpty", "loadPriorityExperiences", "updateText", "setupViewObserving", "updateSuccessful", "handlePriorityExperienceSuccess", "selectedTabPosition", "getTabNameForAnalyticsByPosition", "(I)Ljava/lang/String;", "trackExperiencesLoad", "categoryName", "trackFavoriteExperiencesCategoryVisible", "(Ljava/lang/String;)V", "trackFavoriteExperiencesCategorySelected", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onCurrentPageActivate", "onCurrentPageDeactivate", "categoryPosition", "onTabClicked", "(ILjava/lang/String;)V", "onValidCategory", "onInvalidCategory", "prevCategoryTabPosition", "newCategoryTabPosition", "onCategoryChange", "(II)V", "onSelectedItemsUpdated", "itemIndex", "Lcom/disney/wdpro/facility/model/Facility;", "experienceItem", "selected", "trackItemSelected", "(ILcom/disney/wdpro/facility/model/Facility;Z)V", "Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "event", "onPriorityExperiencesSelectionV3Event", "(Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;)V", "tag", "onErrorBannerDismiss", "retryContinueButton", "onErrorBannerRetry", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "experiencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "getExperiencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "setExperiencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/databinding/FragmentMustDosBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentMustDosBinding;", "binding", "Lcom/disney/wdpro/recommender/ui/experiences/MustDoAdapter;", "mustDoAdapter", "Lcom/disney/wdpro/recommender/ui/experiences/MustDoAdapter;", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "tabsMenu", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "getTabsMenu", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "setTabsMenu", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;", "linearSmoothScroller", "Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;", "getLinearSmoothScroller", "()Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;", "setLinearSmoothScroller", "(Lcom/disney/wdpro/recommender/ui/scroll/MenuLinearSmoothScroller;)V", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener;", "thresholdDetectionListener", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener;", "currentAnalyticsCategoryName", "Ljava/lang/String;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "isV1", "Z", "isFirstAdded", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "selectedGuests", "Ljava/util/List;", "unselectedGuests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "ineligibleGuests", "parkId", "getParkId", "()Ljava/lang/String;", "com/disney/wdpro/recommender/core/fragments/MustDoFragment$menuRevealHideListener$1", "menuRevealHideListener", "Lcom/disney/wdpro/recommender/core/fragments/MustDoFragment$menuRevealHideListener$1;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMustDoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MustDoFragment.kt\ncom/disney/wdpro/recommender/core/fragments/MustDoFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,755:1\n1#2:756\n1563#3:757\n1634#3,3:758\n1869#3,2:761\n1869#3,2:763\n1563#3:765\n1634#3,3:766\n1869#3:769\n295#3,2:770\n1870#3:772\n1563#3:773\n1634#3,3:774\n1563#3:777\n1634#3,3:778\n1563#3:781\n1634#3,3:782\n1563#3:785\n1634#3,3:786\n774#3:789\n865#3,2:790\n774#3:792\n865#3,2:793\n*S KotlinDebug\n*F\n+ 1 MustDoFragment.kt\ncom/disney/wdpro/recommender/core/fragments/MustDoFragment\n*L\n331#1:757\n331#1:758,3\n338#1:761,2\n387#1:763,2\n462#1:765\n462#1:766,3\n492#1:769\n493#1:770,2\n492#1:772\n508#1:773\n508#1:774,3\n637#1:777\n637#1:778,3\n666#1:781\n666#1:782,3\n263#1:785\n263#1:786,3\n569#1:789\n569#1:790,2\n570#1:792\n570#1:793,2\n*E\n"})
public final class MustDoFragment extends RecommenderBaseFragment implements ViewPageActions, TabsMenuListener, MenuOnThresholdDetectedListener.MenuCategoryChangeListener, MenuOnThresholdDetectedListener.MenuValidCategoryListener, ErrorBannerFragment.d, MustDoActions {

    @NotNull
    private static final String ELIGIBLE = "Eligible";

    @NotNull
    private static final String INELIGIBLE = "Ineligible";

    @Nullable
    private String currentAnalyticsCategoryName;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public ExperiencesAnalytics experiencesAnalytics;

    @Nullable
    private VistaRadialLoader inlineLoader;
    private boolean isV1;

    @Nullable
    private MenuLinearSmoothScroller linearSmoothScroller;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Nullable
    private LinearLayoutManager mLayoutManager;

    @Nullable
    private MustDoAdapter mustDoAdapter;

    @Inject
    public SharedPreferences sharedPreferences;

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
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(MustDoFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentMustDosBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, MustDoFragment$binding$2.INSTANCE);
    private boolean isFirstAdded = true;

    @NotNull
    private List<? extends ILinkedGuest> selectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<? extends ILinkedGuest> unselectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<V3LinkedGuest> ineligibleGuests = CollectionsKt.emptyList();

    @NotNull
    private String parkId = "";

    @NotNull
    private final MustDoFragment$menuRevealHideListener$1 menuRevealHideListener = new MenuVisibilityChangeListener() { // from class: com.disney.wdpro.recommender.core.fragments.MustDoFragment$menuRevealHideListener$1
        public void hideMenu() {
            List availableCategories;
            MustDoAdapter mustDoAdapter = this.this$0.mustDoAdapter;
            if (((mustDoAdapter == null || (availableCategories = mustDoAdapter.getAvailableCategories()) == null) ? 0 : availableCategories.size()) > 1) {
                TabMenuView tabsMenu = this.this$0.getTabsMenu();
                if (tabsMenu != null) {
                    tabsMenu.hideTabs();
                }
                this.this$0.getBinding().tabMenuGradient.setVisibility(4);
            }
        }

        public void showMenu() {
            List availableCategories;
            MustDoAdapter mustDoAdapter = this.this$0.mustDoAdapter;
            if (((mustDoAdapter == null || (availableCategories = mustDoAdapter.getAvailableCategories()) == null) ? 0 : availableCategories.size()) > 1) {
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

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/MustDoFragment$Companion;", "", "<init>", "()V", "ELIGIBLE", "", "INELIGIBLE", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/MustDoFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MustDoFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final MustDoFragment newInstance(@Nullable Bundle args) {
            MustDoFragment mustDoFragment = new MustDoFragment();
            mustDoFragment.setArguments(args);
            return mustDoFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
                iArr[RecommenderEntryPoint.Onboarding_DayOf_Onboarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_ParkHopper.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderEntryPoint.Preferences.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentMustDosBinding getBinding() {
        return (FragmentMustDosBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final String getParkId() {
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str = this.parkId;
        String str2 = null;
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) != null) {
            str2 = (String) r0VarSelectedParkId$recommender_lib_release.getValue();
        }
        return str2 == null ? "" : str2;
    }

    private final String getParkNameOrEmpty(RecommenderThemer recommenderThemer) {
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(getParkId(), new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null));
        if (str == null) {
            str = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str);
        String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
        return parkName == null ? "" : parkName;
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    private final String getTabNameForAnalyticsByPosition(int selectedTabPosition) {
        List listEmptyList;
        TabsMenuViewAdapter tabsMenuViewAdapter;
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView == null || (tabsMenuViewAdapter = tabMenuView.getTabsMenuViewAdapter()) == null || (listEmptyList = tabsMenuViewAdapter.getItems$recommender_lib_release()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (selectedTabPosition < 0 || selectedTabPosition >= listEmptyList.size()) {
            return null;
        }
        return StringsKt.replace$default(((TabMenuModel) listEmptyList.get(selectedTabPosition)).getName(), RecommenderConstants.NEW_LINE, RecommenderConstants.SPACE, false, 4, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handlePriorityExperienceSuccess(boolean updateSuccessful) throws NoWhenBranchMatchedException {
        String str;
        RecommenderEntryPoint entryPoint;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarOperationalDate$recommender_lib_release;
        if (!updateSuccessful) {
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.setPrevErrorType(null);
            }
            getBinding().selectionGroup.setVisibility(4);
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
                return;
            }
            return;
        }
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(getParkId(), new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null));
        Calendar calendarI = getTime().i();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(getTime().F());
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarOperationalDate$recommender_lib_release = oldOnboardingViewModel.operationalDate$recommender_lib_release()) == null || (str = (String) r0VarOperationalDate$recommender_lib_release.getValue()) == null) {
            str = simpleDateFormat.format(calendarI.getTime());
        }
        Set<String> stringSet = Intrinsics.areEqual(str, getSharedPreferences().getString(RecommenderConstants.REC_ONBOARDING_DATE, null)) ? getSharedPreferences().getStringSet(RecommenderConstants.REC_ONBOARDING_PARKS, new LinkedHashSet()) : new LinkedHashSet<>();
        if (str2 != null && stringSet != null) {
            stringSet.add(str2);
        }
        getSharedPreferences().edit().putString(RecommenderConstants.REC_ONBOARDING_DATE, str).apply();
        getSharedPreferences().edit().putString(RecommenderConstants.REC_ONBOARDING_PARK, str2).apply();
        getSharedPreferences().edit().putStringSet(RecommenderConstants.REC_ONBOARDING_PARKS, stringSet).apply();
        getSharedPreferences().edit().remove(RecommenderConstants.SAVED_EXPERIENCES).apply();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel2.onboardingFlowEntryPoint$recommender_lib_release()) == null || (entryPoint = (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == null) {
            entryPoint = getEntryPoint(this.viewModel);
        }
        if (entryPoint == RecommenderEntryPoint.Preferences) {
            requireActivity().setResult(10);
            requireActivity().finish();
        } else {
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                PrePlanningFragment.onContinuePressed$default(prePlanningFragment2, false, 1, null);
            }
        }
    }

    private final void loadPriorityExperiences(boolean useServerSelectionIfEmpty) {
        androidx.lifecycle.r0<ParkExperiencesData> r0VarParkExperiences$recommender_lib_release;
        ParkExperiencesData parkExperiencesData;
        androidx.lifecycle.r0<PreferenceCategory> r0VarPriorityExperiences$recommender_lib_release;
        PreferenceCategory preferenceCategory;
        List<PreferenceExperience> preferences;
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
        if (oldOnboardingViewModel == null || (r0VarParkExperiences$recommender_lib_release = oldOnboardingViewModel.parkExperiences$recommender_lib_release()) == null || (parkExperiencesData = (ParkExperiencesData) r0VarParkExperiences$recommender_lib_release.getValue()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarPriorityExperiences$recommender_lib_release = oldOnboardingViewModel2.priorityExperiences$recommender_lib_release()) != null && (preferenceCategory = (PreferenceCategory) r0VarPriorityExperiences$recommender_lib_release.getValue()) != null && (preferences = preferenceCategory.getPreferences()) != null) {
            size = preferences.size();
        }
        linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_NUM_MUST_DOS, Integer.valueOf(size));
        PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        RecyclerView recyclerView = getBinding().rvContent;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvContent");
        PerformanceUtils.logLoadTime$default(performanceUtils, oVar, RecommenderConstants.MUST_DO_SCREEN, recyclerView, null, 8, null);
        MustDoAdapter mustDoAdapter = this.mustDoAdapter;
        if (mustDoAdapter != null) {
            mustDoAdapter.initExperiences(parkExperiencesData, useServerSelectionIfEmpty);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(MustDoFragment mustDoFragment) {
        FragmentPreplanningBinding binding;
        TextView textView;
        PrePlanningFragment prePlanningFragment = mustDoFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showFragmentTitle();
        }
        mustDoFragment.trackExperiencesLoad();
        mustDoFragment.currentAnalyticsCategoryName = null;
        mustDoFragment.loadPriorityExperiences(true);
        mustDoFragment.setupMenuTabs();
        PrePlanningFragment prePlanningFragment2 = mustDoFragment.getPrePlanningFragment();
        if (prePlanningFragment2 != null && (binding = prePlanningFragment2.getBinding()) != null && (textView = binding.fragmentNameDisplay) != null) {
            RecommenderAccessibilityUtils.INSTANCE.requestAccessibilityFocus(textView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onViewCreated$lambda$1(MustDoFragment mustDoFragment, RecommenderEntryPoint recommenderEntryPoint, View view) throws NoWhenBranchMatchedException {
        Set<String> set;
        PrePlanningFragment prePlanningFragment;
        PrePlanningFragment prePlanningFragment2;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel;
        List selectedItems;
        OldOnboardingViewModel oldOnboardingViewModel2;
        List selectedItems2;
        MustDoAdapter mustDoAdapter = mustDoFragment.mustDoAdapter;
        if (mustDoAdapter == null || (selectedItems2 = mustDoAdapter.getSelectedItems()) == null) {
            set = null;
        } else {
            List list = selectedItems2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facility.model.Facility");
                arrayList.add(((Facility) obj).getId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        if (set != null && (oldOnboardingViewModel2 = mustDoFragment.viewModel) != null) {
            oldOnboardingViewModel2.priorityExperiencesSelected$recommender_lib_release(set);
        }
        MustDoAdapter mustDoAdapter2 = mustDoFragment.mustDoAdapter;
        Integer numValueOf = (mustDoAdapter2 == null || (selectedItems = mustDoAdapter2.getSelectedItems()) == null) ? null : Integer.valueOf(selectedItems.size());
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 0) {
            mustDoFragment.processContinueButtonAnalytics(false);
        } else {
            mustDoFragment.getBinding().selectionGroup.setVisibility(8);
            mustDoFragment.processContinueButtonAnalytics(true);
        }
        mustDoFragment.getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
        mustDoFragment.getBinding().spinnerAnimationView.setVisibility(0);
        VistaRadialLoader vistaRadialLoader = mustDoFragment.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader2 = mustDoFragment.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        mustDoFragment.getBinding().continueLoaderText.setText(mustDoFragment.getRecommenderThemer().getString(MerlinStringType.ExperiencesSaveDescription));
        PrePlanningFragment prePlanningFragment3 = mustDoFragment.getPrePlanningFragment();
        if (prePlanningFragment3 == null || !prePlanningFragment3.isDownForMaintenance()) {
            int i = WhenMappings.$EnumSwitchMapping$0[recommenderEntryPoint.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                PrePlanningFragment prePlanningFragment4 = mustDoFragment.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    PrePlanningFragment.onContinuePressed$default(prePlanningFragment4, false, 1, null);
                    return;
                }
                return;
            }
            if (i != 4) {
                if (i == 5 && (oldOnboardingViewModel = mustDoFragment.viewModel) != null) {
                    oldOnboardingViewModel.priorityExperiencesSelection$recommender_lib_release(recommenderEntryPoint == RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded || recommenderEntryPoint == RecommenderEntryPoint.Onboarding_DayOf_Onboarded);
                    return;
                }
                return;
            }
            Set<String> set2 = set;
            if ((set2 == null || set2.isEmpty()) && (prePlanningFragment = mustDoFragment.getPrePlanningFragment()) != null) {
                prePlanningFragment.hideFragmentTitle();
            }
            try {
                DateTimeUtils dateTimeUtils = mustDoFragment.getDateTimeUtils();
                OldOnboardingViewModel oldOnboardingViewModel3 = mustDoFragment.viewModel;
                Long l = (oldOnboardingViewModel3 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel3.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue();
                Intrinsics.checkNotNull(l);
                if (dateTimeUtils.differenceBetweenDays(new Date(l.longValue()), mustDoFragment.getDateTimeUtils().serverTodayStart()) > 0 && (prePlanningFragment2 = mustDoFragment.getPrePlanningFragment()) != null) {
                    PrePlanningFragment.onContinuePressed$default(prePlanningFragment2, false, 1, null);
                }
                OldOnboardingViewModel oldOnboardingViewModel4 = mustDoFragment.viewModel;
                if (oldOnboardingViewModel4 != null) {
                    oldOnboardingViewModel4.priorityExperiencesSelection$recommender_lib_release(true);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception unused) {
                OldOnboardingViewModel oldOnboardingViewModel5 = mustDoFragment.viewModel;
                if (oldOnboardingViewModel5 != null) {
                    oldOnboardingViewModel5.priorityExperiencesSelection$recommender_lib_release(true);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    private final void processContinueButtonAnalytics(boolean isSkippingSelections) {
        Object second;
        int i;
        List<ExperienceAnalyticsCategory> listEmptyList;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        List analyticsCategories;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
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
            MustDoAdapter mustDoAdapter = this.mustDoAdapter;
            if (mustDoAdapter != null && (analyticsCategories = mustDoAdapter.getAnalyticsCategories()) != null) {
                Iterator it2 = analyticsCategories.iterator();
                while (it2.hasNext()) {
                    size += ((ExperienceAnalyticsCategory) it2.next()).getExperiences().size();
                }
            }
            int i2 = size;
            String parkNameOrEmpty = getParkNameOrEmpty(getRecommenderThemer());
            if (isSkippingSelections) {
                getExperiencesAnalytics().trackFavoriteExperiencesSkip(i, (String) second, DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue()), i2);
                return;
            }
            ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
            String str = (String) second;
            com.disney.wdpro.commons.x time = getTime();
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel2 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue());
            MustDoAdapter mustDoAdapter2 = this.mustDoAdapter;
            if (mustDoAdapter2 == null || (listEmptyList = mustDoAdapter2.getAnalyticsCategories()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            experiencesAnalytics.trackFavoriteExperiencesContinue(i, str, jOrTodayTrimedTime, listEmptyList, parkNameOrEmpty);
        }
    }

    private final void scrollMustDosToCategory(int categoryTabPosition) {
        MustDoAdapter mustDoAdapter = this.mustDoAdapter;
        Integer numValueOf = mustDoAdapter != null ? Integer.valueOf(mustDoAdapter.getAdapterPositionByCategoryTabPosition(categoryTabPosition)) : null;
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
        LinearLayoutManager linearLayoutManager = this.mLayoutManager;
        if (linearLayoutManager != null) {
            linearLayoutManager.startSmoothScroll(this.linearSmoothScroller);
        }
    }

    private final void setupMenuTabs() {
        TabMenuView tabMenuView;
        TabsMenuViewAdapter tabsMenuViewAdapter;
        List<ExperienceCategoryData> availableCategories;
        ArrayList arrayList = new ArrayList();
        MustDoAdapter mustDoAdapter = this.mustDoAdapter;
        if (mustDoAdapter != null && (availableCategories = mustDoAdapter.getAvailableCategories()) != null) {
            for (ExperienceCategoryData experienceCategoryData : availableCategories) {
                arrayList.add(new TabMenuModel(experienceCategoryData.getTabTitle(), experienceCategoryData.getIcon().getSrc(), (TabMenuState) null, false, false, 28, (DefaultConstructorMarker) null));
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

    private final void setupViewObserving() {
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarIneligibleLinkedGuests$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarIneligibleLinkedGuests$recommender_lib_release = oldOnboardingViewModel.ineligibleLinkedGuests$recommender_lib_release()) != null) {
            r0VarIneligibleLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new MustDoFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.k2
                public final Object invoke(Object obj) {
                    return MustDoFragment.setupViewObserving$lambda$0(this.a, (List) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel2.linkedGuests$recommender_lib_release()) == null) {
            return;
        }
        r0VarLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new MustDoFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.l2
            public final Object invoke(Object obj) {
                return MustDoFragment.setupViewObserving$lambda$1(this.a, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(MustDoFragment mustDoFragment, List list) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            mustDoFragment.ineligibleGuests = list;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$1(MustDoFragment mustDoFragment, List list) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            List list3 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                if (((ILinkedGuest) obj).getSelected()) {
                    arrayList.add(obj);
                }
            }
            mustDoFragment.selectedGuests = arrayList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!((ILinkedGuest) obj2).getSelected()) {
                    arrayList2.add(obj2);
                }
            }
            mustDoFragment.unselectedGuests = arrayList2;
        }
        return Unit.INSTANCE;
    }

    private final void trackExperiencesLoad() {
        int iIntValue;
        Object second;
        List<ExperienceAnalyticsCategory> listEmptyList;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
                iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
            } else {
                iIntValue = 0;
                second = "";
            }
            int i = iIntValue;
            String parkNameOrEmpty = getParkNameOrEmpty(getRecommenderThemer());
            ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue());
            MustDoAdapter mustDoAdapter = this.mustDoAdapter;
            if (mustDoAdapter == null || (listEmptyList = mustDoAdapter.getAnalyticsCategories()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<ExperienceAnalyticsCategory> list3 = listEmptyList;
            String simpleName = MustDoFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            boolean z = this.isV1;
            String str = (String) second;
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel2 != null ? oldOnboardingViewModel2.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
            experiencesAnalytics.trackFavoriteExperiencesLoad(jOrTodayTrimedTime, list3, simpleName, z, i, str, parkNameOrEmpty, itineraryAnalyticsEntitlements$recommender_lib_release == null ? "" : itineraryAnalyticsEntitlements$recommender_lib_release);
        }
    }

    private final void trackFavoriteExperiencesCategorySelected(String categoryName) {
        List listEmptyList;
        List<ExperienceAnalyticsCategory> listEmptyList2;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            String parkNameOrEmpty = getParkNameOrEmpty(getRecommenderThemer());
            Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(oldOnboardingViewModel.getCurrentGuestsForAnalytics$recommender_lib_release());
            int iIntValue = ((Number) partyInfo$recommender_lib_release.component1()).intValue();
            String str = (String) partyInfo$recommender_lib_release.component2();
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel2.linkedGuests$recommender_lib_release()) == null || (listEmptyList = (List) r0VarLinkedGuests$recommender_lib_release.getValue()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            String str2 = "Eligible" + RecommenderConstants.COLON + listEmptyList.size() + RecommenderConstants.COMMA + "Ineligible" + RecommenderConstants.COLON + this.ineligibleGuests.size();
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
            int size = CollectionsKt.plus(listEmptyList, this.ineligibleGuests).size();
            ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue());
            MustDoAdapter mustDoAdapter = this.mustDoAdapter;
            if (mustDoAdapter == null || (listEmptyList2 = mustDoAdapter.getAnalyticsCategories()) == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            experiencesAnalytics.trackFavoriteExperiencesCategorySelect(categoryName, jOrTodayTrimedTime, listEmptyList2, iIntValue, str, parkNameOrEmpty, size, str2);
        }
    }

    private final void trackFavoriteExperiencesCategoryVisible(String categoryName) {
        Object second;
        int iIntValue;
        List<ExperienceAnalyticsCategory> listEmptyList;
        if (Intrinsics.areEqual(categoryName, this.currentAnalyticsCategoryName)) {
            return;
        }
        this.currentAnalyticsCategoryName = categoryName;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
                iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
            } else {
                second = "";
                iIntValue = 0;
            }
            int i = iIntValue;
            String parkNameOrEmpty = getParkNameOrEmpty(getRecommenderThemer());
            ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
            long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(getTime(), (Long) oldOnboardingViewModel.selectedDate$recommender_lib_release().getValue());
            MustDoAdapter mustDoAdapter = this.mustDoAdapter;
            if (mustDoAdapter == null || (listEmptyList = mustDoAdapter.getAnalyticsCategories()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            experiencesAnalytics.trackFavoriteExperiencesCategoryVisible(categoryName, jOrTodayTrimedTime, listEmptyList, i, (String) second, parkNameOrEmpty);
        }
    }

    private final void updateText() {
        OldOnboardingViewModel oldOnboardingViewModel;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if ((oldOnboardingViewModel2 == null || !oldOnboardingViewModel2.isItineraryDayOf$recommender_lib_release()) && ((oldOnboardingViewModel = this.viewModel) == null || !oldOnboardingViewModel.isPreArrival$recommender_lib_release())) {
            getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.ExperiencesSaveCta));
        } else {
            getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonContinue));
        }
    }

    @NotNull
    public final DateTimeUtils getDateTimeUtils() {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        if (dateTimeUtils != null) {
            return dateTimeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    @NotNull
    public final ExperiencesAnalytics getExperiencesAnalytics() {
        ExperiencesAnalytics experiencesAnalytics = this.experiencesAnalytics;
        if (experiencesAnalytics != null) {
            return experiencesAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experiencesAnalytics");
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

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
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
        String tabNameForAnalyticsByPosition = getTabNameForAnalyticsByPosition(newCategoryTabPosition);
        if (tabNameForAnalyticsByPosition != null) {
            trackFavoriteExperiencesCategoryVisible(tabNameForAnalyticsByPosition);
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
        return inflater.inflate(R.layout.fragment_must_dos, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.i2
            public final Object invoke() {
                return MustDoFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        retryContinueButton();
    }

    public void onInvalidCategory() {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.selectCategoryByPosition(-1);
        }
        trackFavoriteExperiencesCategoryVisible(getRecommenderThemer().getString(MerlinStringType.ExperiencesUnavailableExperiencesHeader));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    @Subscribe
    public final void onPriorityExperiencesSelectionV3Event(@NotNull PriorityExperiencesSelectionV3Event event) throws NoWhenBranchMatchedException {
        V3OnboardingErrorStates v3OnboardingErrorStates;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = true;
        if (!event.isSuccess()) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel == null || !oldOnboardingViewModel.get_savingParty()) {
                Pair pair = (Pair) event.getPayload();
                if (!((pair == null || (v3OnboardingErrorStates = (V3OnboardingErrorStates) pair.getSecond()) == null) ? false : Intrinsics.areEqual(v3OnboardingErrorStates.getFailureToSavePreferences(), Boolean.FALSE))) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        handlePriorityExperienceSuccess(z);
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        getBinding().tabMenuList.setVisibility(4);
        getBinding().rvContent.smoothScrollToPosition(0);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.MustDoActions
    public void onSelectedItemsUpdated() {
        Set<String> set;
        List selectedItems;
        androidx.lifecycle.r0<Integer> r0VarMaxPriorityExperiences$recommender_lib_release;
        Integer num;
        List selectedItems2;
        OldOnboardingViewModel oldOnboardingViewModel;
        List selectedItems3;
        MustDoAdapter mustDoAdapter = this.mustDoAdapter;
        int iIntValue = 10;
        if (mustDoAdapter == null || (selectedItems3 = mustDoAdapter.getSelectedItems()) == null) {
            set = null;
        } else {
            List list = selectedItems3;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.facility.model.Facility");
                arrayList.add(((Facility) obj).getId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        if (set != null && (oldOnboardingViewModel = this.viewModel) != null) {
            oldOnboardingViewModel.priorityExperiencesSelected$recommender_lib_release(set);
        }
        MustDoAdapter mustDoAdapter2 = this.mustDoAdapter;
        int size = (mustDoAdapter2 == null || (selectedItems2 = mustDoAdapter2.getSelectedItems()) == null) ? 0 : selectedItems2.size();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarMaxPriorityExperiences$recommender_lib_release = oldOnboardingViewModel2.maxPriorityExperiences$recommender_lib_release()) != null && (num = (Integer) r0VarMaxPriorityExperiences$recommender_lib_release.getValue()) != null) {
            iIntValue = num.intValue();
        }
        if (size <= iIntValue) {
            MustDoAdapter mustDoAdapter3 = this.mustDoAdapter;
            if (mustDoAdapter3 == null || (selectedItems = mustDoAdapter3.getSelectedItems()) == null || !selectedItems.isEmpty()) {
                updateText();
                getBinding().continueButton.setBackgroundResource(R.drawable.btn_gradient_selector);
                getBinding().continueButton.setTextColor(-1);
                getBinding().continueButton.setEnabled(true);
            } else {
                getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.MustDoSkip));
                getBinding().continueButton.setBackground(l4.h.f(getResources(), R.drawable.btn_recommender_blue_selector, (Resources.Theme) null));
                getBinding().continueButton.setTextColor(l4.h.d(getResources(), R.color.recommender_btn_blue, (Resources.Theme) null));
            }
        }
    }

    public void onTabClicked(int categoryPosition, @NotNull String categoryName) {
        TabsMenuViewAdapter tabsMenuViewAdapter;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        TabMenuView tabMenuView = this.tabsMenu;
        Integer numValueOf = (tabMenuView == null || (tabsMenuViewAdapter = tabMenuView.getTabsMenuViewAdapter()) == null) ? null : Integer.valueOf(tabsMenuViewAdapter.getSelectedItemPosition());
        if (numValueOf != null && numValueOf.intValue() == categoryPosition) {
            return;
        }
        MustDoAdapter mustDoAdapter = this.mustDoAdapter;
        if (mustDoAdapter != null) {
            mustDoAdapter.categorySelected(categoryPosition);
        }
        scrollMustDosToCategory(categoryPosition);
        trackFavoriteExperiencesCategorySelected(categoryName);
    }

    public void onValidCategory(int categoryTabPosition) {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.changeSelectedCategory(categoryTabPosition);
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        PrePlanningType prePlanningType;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        getRecommenderThemer().refreshDocuments();
        final RecommenderEntryPoint entryPoint = getEntryPoint(this.viewModel);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("parkId") : null;
        if (string == null) {
            string = "";
        }
        this.parkId = string;
        this.isV1 = false;
        int i = WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            prePlanningType = PrePlanningType.MUST_DOS_V3;
        } else if (i != 5) {
            prePlanningType = PrePlanningType.MUST_DOS;
            this.isV1 = true;
        } else {
            prePlanningType = PrePlanningType.MUST_DOS_PREFERENCES;
        }
        PrePlanningType prePlanningType2 = prePlanningType;
        TabMenuView tabMenuView = getBinding().tabMenuList;
        this.tabsMenu = tabMenuView;
        if (tabMenuView != null) {
            tabMenuView.setTabsMenuListener(this);
        }
        TabMenuView tabMenuView2 = this.tabsMenu;
        if (tabMenuView2 != null && (viewTreeObserver = tabMenuView2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.core.fragments.MustDoFragment.onViewCreated.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    TabMenuView tabsMenu = MustDoFragment.this.getTabsMenu();
                    Intrinsics.checkNotNull(tabsMenu);
                    if (tabsMenu.getMeasuredHeight() > 0) {
                        TabMenuView tabsMenu2 = MustDoFragment.this.getTabsMenu();
                        if (tabsMenu2 != null && (viewTreeObserver2 = tabsMenu2.getViewTreeObserver()) != null) {
                            viewTreeObserver2.removeOnGlobalLayoutListener(this);
                        }
                        MustDoFragment mustDoFragment = MustDoFragment.this;
                        TabMenuView tabsMenu3 = MustDoFragment.this.getTabsMenu();
                        Intrinsics.checkNotNull(tabsMenu3);
                        int measuredHeight = tabsMenu3.getMeasuredHeight();
                        Context contextRequireContext = MustDoFragment.this.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        mustDoFragment.setLinearSmoothScroller(new MenuLinearSmoothScroller(measuredHeight, contextRequireContext));
                    }
                }
            });
        }
        Context context = getContext();
        if (context != null && entryPoint == RecommenderEntryPoint.Preferences) {
            ViewGroup.LayoutParams layoutParams = getBinding().mustDosCardview.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) (45 * context.getResources().getDisplayMetrics().density);
            getBinding().mustDosCardview.setLayoutParams(marginLayoutParams);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Intrinsics.checkNotNull(oldOnboardingViewModel);
        this.mustDoAdapter = new MustDoAdapter(contextRequireContext, prePlanningType2, this, recommenderThemer, oldOnboardingViewModel, entryPoint, new RecyclerViewItemClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.MustDoFragment.onViewCreated.3
            public void onMenuItemCLick(View view2, com.disney.wdpro.commons.adapter.g viewType) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                MustDoFragment.this.onSelectedItemsUpdated();
            }

            public void onTooManyItemsSelected(View view2, com.disney.wdpro.commons.adapter.g viewType) {
                androidx.lifecycle.r0<Integer> r0VarMaxPriorityExperiences$recommender_lib_release;
                Integer num;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                OldOnboardingViewModel oldOnboardingViewModel2 = MustDoFragment.this.viewModel;
                if (oldOnboardingViewModel2 == null || (r0VarMaxPriorityExperiences$recommender_lib_release = oldOnboardingViewModel2.maxPriorityExperiences$recommender_lib_release()) == null || (num = (Integer) r0VarMaxPriorityExperiences$recommender_lib_release.getValue()) == null) {
                    return;
                }
                MustDoFragment mustDoFragment = MustDoFragment.this;
                int iIntValue = num.intValue();
                RecommenderThemer recommenderThemer2 = mustDoFragment.getRecommenderThemer();
                mustDoFragment.showErrorBanner(recommenderThemer2.getString(MerlinStringType.ExperiencesMaxLimitErrorDescription), recommenderThemer2.getString(MerlinStringType.ExperiencesMaxLimitErrorHeader, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.NUM_EXPERIENCES, String.valueOf(iIntValue)))), null, false, false);
            }

            public void onTooManyItemsSelected(View view2, com.disney.wdpro.commons.adapter.g viewType, MerlinStringType errorDescription, Map<String, ? extends Object> replacementDescription, MerlinStringType errorTitle, Map<String, ? extends Object> replacementTitle) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                Intrinsics.checkNotNullParameter(errorDescription, "errorDescription");
                Intrinsics.checkNotNullParameter(replacementDescription, "replacementDescription");
                Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
                Intrinsics.checkNotNullParameter(replacementTitle, "replacementTitle");
                RecommenderThemer recommenderThemer2 = MustDoFragment.this.getRecommenderThemer();
                MustDoFragment.this.showErrorBanner(recommenderThemer2.getString(errorDescription, replacementDescription), recommenderThemer2.getString(errorTitle, replacementTitle), null, false, false);
            }
        }, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.mLayoutManager = linearLayoutManager;
        linearLayoutManager.setOrientation(1);
        getBinding().rvContent.setLayoutManager(this.mLayoutManager);
        MustDoAdapter mustDoAdapter = this.mustDoAdapter;
        Intrinsics.checkNotNull(mustDoAdapter);
        this.thresholdDetectionListener = new MenuOnThresholdDetectedListener(mustDoAdapter, this, 2, this);
        RecyclerView recyclerView = getBinding().rvContent;
        LinearLayoutManager linearLayoutManager2 = this.mLayoutManager;
        Intrinsics.checkNotNull(linearLayoutManager2);
        MenuOnThresholdDetectedListener menuOnThresholdDetectedListener = this.thresholdDetectionListener;
        Intrinsics.checkNotNull(menuOnThresholdDetectedListener);
        recyclerView.addOnScrollListener(new MenuOnScrollListener(linearLayoutManager2, menuOnThresholdDetectedListener));
        getBinding().rvContent.addOnScrollListener(new MenuVisibilityScrollListener(new MenuVisibilityThresholdCalculator() { // from class: com.disney.wdpro.recommender.core.fragments.MustDoFragment.onViewCreated.4
            public int calculateVisibilityThreshold() {
                MustDoAdapter mustDoAdapter2 = MustDoFragment.this.mustDoAdapter;
                if (mustDoAdapter2 != null) {
                    return mustDoAdapter2.getTabsMenuAdapterPosition();
                }
                return -1;
            }
        }, this.menuRevealHideListener));
        getBinding().rvContent.setAdapter(this.mustDoAdapter);
        getBinding().rvContent.addItemDecoration(new VerticalSpaceItemDecoration(getResources().getDimensionPixelSize(R.dimen.margin_small)));
        getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader = getBinding().loader;
        this.inlineLoader = vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderMustDoLoader", Reflection.getOrCreateKotlinClass(MustDoFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.PARTIAL, MapsKt.emptyMap()));
        }
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.j2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                MustDoFragment.onViewCreated$lambda$1(this.a, entryPoint, view2);
            }
        });
        loadPriorityExperiences(true);
        setupMenuTabs();
        updateText();
    }

    public final void retryContinueButton() {
        getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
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
        if (getEntryPoint(this.viewModel) == RecommenderEntryPoint.Preferences) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null) {
                oldOnboardingViewModel.priorityExperiencesSelection$recommender_lib_release(false);
                return;
            }
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null) {
            oldOnboardingViewModel2.priorityExperiencesSelection$recommender_lib_release(true);
        }
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setExperiencesAnalytics(@NotNull ExperiencesAnalytics experiencesAnalytics) {
        Intrinsics.checkNotNullParameter(experiencesAnalytics, "<set-?>");
        this.experiencesAnalytics = experiencesAnalytics;
    }

    public final void setLinearSmoothScroller(@Nullable MenuLinearSmoothScroller menuLinearSmoothScroller) {
        this.linearSmoothScroller = menuLinearSmoothScroller;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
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

    @Override // com.disney.wdpro.recommender.core.interfaces.MustDoActions
    public void trackItemSelected(int itemIndex, @NotNull Facility experienceItem, boolean selected) {
        String str;
        SList1 sList1;
        int i;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        List<ExperienceAnalyticsCategory> analyticsCategories;
        Object next;
        Intrinsics.checkNotNullParameter(experienceItem, "experienceItem");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            MustDoAdapter mustDoAdapter = this.mustDoAdapter;
            Object second = "";
            Long l = null;
            if (mustDoAdapter == null || (analyticsCategories = mustDoAdapter.getAnalyticsCategories()) == null) {
                str = "";
                sList1 = null;
            } else {
                String categoryName = "";
                SList1 sList = null;
                for (ExperienceAnalyticsCategory experienceAnalyticsCategory : analyticsCategories) {
                    Iterator<T> it = experienceAnalyticsCategory.getExperiences().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ExperienceAnalyticsItem) next).getExperienceItem().getId(), experienceItem.getId()));
                    objectRef.element = next;
                    ExperienceAnalyticsItem experienceAnalyticsItem = (ExperienceAnalyticsItem) next;
                    if (experienceAnalyticsItem == null || experienceAnalyticsCategory.getExperiences().indexOf(experienceAnalyticsItem) != itemIndex) {
                        experienceAnalyticsCategory.getExperiences().size();
                    } else {
                        categoryName = experienceAnalyticsCategory.getCategoryName();
                        sList = experienceAnalyticsItem.getSList();
                    }
                }
                str = categoryName;
                sList1 = sList;
            }
            List list = (List) oldOnboardingViewModel.guestsInParty$recommender_lib_release().getValue();
            if (list != null) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it2.next()));
                }
                Pair<Integer, String> partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList);
                int iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
                second = partyInfo$recommender_lib_release.getSecond();
                i = iIntValue;
            } else {
                i = 0;
            }
            String parkNameOrEmpty = getParkNameOrEmpty(getRecommenderThemer());
            ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
            com.disney.wdpro.commons.x time = getTime();
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) != null) {
                l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
            }
            experiencesAnalytics.trackMustDoSelectExperience(str, DateTimeUtilsKt.orTodayTrimedTime(time, l), experienceItem, selected, i, (String) second, parkNameOrEmpty, sList1, selected && this.isFirstAdded);
            if (selected && this.isFirstAdded) {
                this.isFirstAdded = false;
            }
        }
    }
}
