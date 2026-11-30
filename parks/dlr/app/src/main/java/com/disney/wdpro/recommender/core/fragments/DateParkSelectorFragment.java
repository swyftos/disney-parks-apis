package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.RecommenderBlankDateException;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.DateAndParkAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerKt;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.DateParkSelectorFragmentBinding;
import com.disney.wdpro.recommender.services.model.DateParkEntitlement;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.EntitlementType;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;
import com.disney.wdpro.recommender.ui.interfaces.DatePickerActions;
import com.disney.wdpro.recommender.ui.interfaces.ParkSelectorActions;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u009e\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u009e\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0018\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001aH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\bJ%\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\bJ)\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010&\u001a\u0004\u0018\u00010\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J-\u00107\u001a\u0004\u0018\u0001062\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010\bJ!\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u000204H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010\bJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bE\u0010\u000eJ\u0017\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u0014H\u0016¢\u0006\u0004\bG\u0010;J\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u0010H\u0016¢\u0006\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010z\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R \u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\"\u001a\t\u0012\u0004\u0012\u00020!0\u008e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u0090\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0095\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0095\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0095\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0095\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0095\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/ParkSelectorActions;", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$TimeSliderInterface;", "<init>", "()V", "", "setupViews", "Ljava/util/Date;", "date", "updateFlow", "(Ljava/util/Date;)V", "selectParkDate", "", "dateChanged", "checkIfParkHeaderShouldChange", "(Ljava/util/Date;Z)V", "", "selectedParkId", RecommenderConstants.SELECTED_DATE, "hasDateSwitched", "initializeAndUpdateTimeSlider", "(Ljava/lang/String;Ljava/util/Date;Z)V", "", "Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "availableDateParkEntitlements", "Lkotlin/Pair;", "", "retrieveEntitlementSpecificStartAndEndTimesInMills", "(Ljava/util/Date;Ljava/lang/String;Ljava/util/List;)Lkotlin/Pair;", "Ln70/e;", "calendarList", "isSelectedDateInRange", "(Ljava/util/List;)Z", "setupViewObserving", "targetedSelectionDate", "processParkEntitlements", "(Ljava/util/Date;Ljava/util/List;)V", "trackSelectDatePark", "determinePreSelectionParkIdForDate", "(Ljava/util/Date;Ljava/util/List;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "onCurrentPageActivate", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onCurrentPageDeactivate", "onChosenDateChanged", "parkId", "updateSelectedPark", "isToggleSelected", "onToggleChange", "(Z)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/databinding/DateParkSelectorFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/DateParkSelectorFragmentBinding;", "binding", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "datePickerFragment", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "parkSelectorFragment", "Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "timeSliderFragment", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "getLiveConfigurations", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "dateAndParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "getDateAndParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "setDateAndParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;)V", "", "entitlementList", "Ljava/util/List;", DateParkSelectorFragment.SELECTED_PARK_DATE, "Ljava/util/Date;", "Ljava/lang/String;", "calendarDateSet", "Z", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "currentEntryPoint", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "_enabledToggleAnalytics", "_getPreselectionDate", "_setupComplete", "_timerSliderToggleSelected", "_hasDateChanged", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateParkSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,584:1\n295#2,2:585\n295#2,2:587\n295#2,2:589\n295#2,2:591\n295#2:593\n296#2:595\n1869#2,2:596\n774#2:598\n865#2,2:599\n1056#2:601\n1878#2,3:602\n1761#2,3:605\n1#3:594\n*S KotlinDebug\n*F\n+ 1 DateParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment\n*L\n153#1:585,2\n156#1:587,2\n159#1:589,2\n286#1:591,2\n332#1:593\n332#1:595\n372#1:596,2\n553#1:598\n553#1:599,2\n407#1:601\n421#1:602,3\n482#1:605,3\n*E\n"})
public final class DateParkSelectorFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions, DatePickerActions, ParkSelectorActions, TimeSliderFragment.TimeSliderInterface {

    @NotNull
    public static final String GET_PRESELECTION_DATE = "getPreselectionDate";

    @NotNull
    public static final String SELECTED_PARK_DATE = "selectedParkDate";
    private boolean _enabledToggleAnalytics;
    private boolean _hasDateChanged;
    private boolean _setupComplete;
    private boolean _timerSliderToggleSelected;
    private boolean calendarDateSet;

    @Nullable
    private RecommenderEntryPoint currentEntryPoint;

    @Inject
    public DateAndParkAnalytics dateAndParkAnalytics;

    @Nullable
    private DatePickerFragment datePickerFragment;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Nullable
    private ParkSelectorFragment parkSelectorFragment;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;
    private Date selectedParkDate;

    @Nullable
    private String selectedParkId;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private TimeSliderFragment timeSliderFragment;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DateParkSelectorFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/DateParkSelectorFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, DateParkSelectorFragment$binding$2.INSTANCE);

    @NotNull
    private List<DateParkEntitlement> entitlementList = new ArrayList();

    @NotNull
    private final List<n70.e> calendarList = new ArrayList();
    private boolean _getPreselectionDate = true;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment;", "GET_PRESELECTION_DATE", "", "SELECTED_PARK_DATE", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DateParkSelectorFragment newInstance() {
            return new DateParkSelectorFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void checkIfParkHeaderShouldChange(Date selectParkDate, boolean dateChanged) throws NoWhenBranchMatchedException {
        String strDeterminePreSelectionParkIdForDate = determinePreSelectionParkIdForDate(selectParkDate, this.entitlementList);
        this.selectedParkId = strDeterminePreSelectionParkIdForDate;
        ParkSelectorFragment parkSelectorFragment = this.parkSelectorFragment;
        if (parkSelectorFragment != null) {
            parkSelectorFragment.updateSelectedPark(selectParkDate, strDeterminePreSelectionParkIdForDate);
        }
        this._hasDateChanged = dateChanged;
        initializeAndUpdateTimeSlider(this.selectedParkId, selectParkDate, dateChanged);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void checkIfParkHeaderShouldChange$default(DateParkSelectorFragment dateParkSelectorFragment, Date date, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0 && (date = dateParkSelectorFragment.selectedParkDate) == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
            date = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        dateParkSelectorFragment.checkIfParkHeaderShouldChange(date, z);
    }

    private final String determinePreSelectionParkIdForDate(Date targetedSelectionDate, List<DateParkEntitlement> availableDateParkEntitlements) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = availableDateParkEntitlements.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DateParkEntitlement dateParkEntitlement = (DateParkEntitlement) next;
            String startDate = dateParkEntitlement.getStartDate();
            Date serverDate$default = startDate != null ? IDateTimeUtils.parseServerDate$default(getDateTimeUtils(), startDate, (String) null, 2, (Object) null) : null;
            String endDate = dateParkEntitlement.getEndDate();
            Date serverDate$default2 = endDate != null ? IDateTimeUtils.parseServerDate$default(getDateTimeUtils(), endDate, (String) null, 2, (Object) null) : null;
            if (dateParkEntitlement.getEntitlementType() == EntitlementType.TICKET) {
                if (targetedSelectionDate != null && serverDate$default != null && serverDate$default2 != null && targetedSelectionDate.compareTo(serverDate$default) >= 0 && targetedSelectionDate.compareTo(serverDate$default2) <= 0) {
                    arrayList.add(next);
                }
            } else if (targetedSelectionDate != null && serverDate$default != null) {
                if (DateTimeUtilsKt.daysToDate(getDateTimeUtils().serverDayStart(serverDate$default), getDateTimeUtils().serverDayStart(targetedSelectionDate)) == 0) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.size() == 1) {
            return ((DateParkEntitlement) CollectionsKt.first(arrayList)).getParkId();
        }
        return null;
    }

    private final DateParkSelectorFragmentBinding getBinding() {
        return (DateParkSelectorFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x0123  */
    private final void initializeAndUpdateTimeSlider(String selectedParkId, Date selectedDate, boolean hasDateSwitched) {
        View view;
        View view2;
        Long lValueOf;
        Object next;
        Pair pair;
        Long l;
        Long l2;
        TimeSliderFragment timeSliderFragment;
        AdjustableTimeSlider timeSlider;
        Long lValueOf2;
        AdjustableTimeSlider timeSlider2;
        if (selectedParkId == null || StringsKt.isBlank(selectedParkId)) {
            TimeSliderFragment timeSliderFragment2 = this.timeSliderFragment;
            if (timeSliderFragment2 == null || (view = timeSliderFragment2.getView()) == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        Date time = selectedDate == null ? getTime().i().getTime() : selectedDate;
        List<ParkHeaderData> parkHeaders = getRecommenderThemer().getParkHeaders();
        if (parkHeaders != null) {
            Iterator<T> it = parkHeaders.iterator();
            do {
                lValueOf = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.contains$default(selectedParkId, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
            ParkHeaderData parkHeaderData = (ParkHeaderData) next;
            if (parkHeaderData != null) {
                FacilityManager facilityManager = getFacilityManager();
                Intrinsics.checkNotNull(time);
                HashMap parkStartAndEndTimesByFacilityAndScheduleType$default = FacilityManager.getParkStartAndEndTimesByFacilityAndScheduleType$default(facilityManager, time, StringUtils.ensureFacilityIdFormatThemePark(parkHeaderData.getFacilityId()), null, 4, null);
                if (parkStartAndEndTimesByFacilityAndScheduleType$default != null) {
                    Object obj = parkStartAndEndTimesByFacilityAndScheduleType$default.get("startDate");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                    Object obj2 = parkStartAndEndTimesByFacilityAndScheduleType$default.get(RecommenderConstants.END_DATE);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
                    pair = new Pair((Long) obj, (Long) obj2);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    Pair<Long, Long> pairRetrieveEntitlementSpecificStartAndEndTimesInMills = retrieveEntitlementSpecificStartAndEndTimesInMills(selectedDate, selectedParkId, this.entitlementList);
                    Long l3 = (Long) pairRetrieveEntitlementSpecificStartAndEndTimesInMills.getFirst();
                    long jLongValue = l3 != null ? l3.longValue() : ((Number) pair.getFirst()).longValue();
                    Long l4 = (Long) pairRetrieveEntitlementSpecificStartAndEndTimesInMills.getSecond();
                    long jLongValue2 = l4 != null ? l4.longValue() : ((Number) pair.getSecond()).longValue();
                    this._enabledToggleAnalytics = false;
                    if (hasDateSwitched || (timeSliderFragment = this.timeSliderFragment) == null || (timeSlider = timeSliderFragment.getTimeSlider()) == null || !timeSlider.getHasGuestChangedSlider()) {
                        l = null;
                        l2 = null;
                    } else {
                        TimeSliderFragment timeSliderFragment3 = this.timeSliderFragment;
                        Pair currentTimeSelectionsInMills = (timeSliderFragment3 == null || (timeSlider2 = timeSliderFragment3.getTimeSlider()) == null) ? null : timeSlider2.getCurrentTimeSelectionsInMills();
                        if (currentTimeSelectionsInMills != null) {
                            Long l5 = (Long) currentTimeSelectionsInMills.getFirst();
                            if (l5 != null) {
                                long jLongValue3 = l5.longValue();
                                if (1 > jLongValue || jLongValue >= jLongValue3) {
                                    lValueOf2 = null;
                                } else {
                                    lValueOf2 = Long.valueOf(jLongValue3);
                                }
                            } else {
                                lValueOf2 = null;
                            }
                            Long l6 = (Long) currentTimeSelectionsInMills.getSecond();
                            if (l6 != null) {
                                long jLongValue4 = l6.longValue();
                                if (1 <= jLongValue4 && jLongValue4 < jLongValue2) {
                                    lValueOf = Long.valueOf(jLongValue4);
                                }
                            }
                            l = lValueOf2;
                            l2 = lValueOf;
                        } else {
                            l = null;
                            l2 = null;
                        }
                    }
                    TimeSliderFragment timeSliderFragment4 = this.timeSliderFragment;
                    if (timeSliderFragment4 != null) {
                        timeSliderFragment4.initializeTimeSlider(jLongValue, jLongValue2, l, l2);
                    }
                    this._enabledToggleAnalytics = true;
                    if (hasDateSwitched) {
                        this._hasDateChanged = false;
                    }
                }
            }
        }
        TimeSliderFragment timeSliderFragment5 = this.timeSliderFragment;
        if (timeSliderFragment5 == null || (view2 = timeSliderFragment5.getView()) == null) {
            return;
        }
        view2.setVisibility(0);
    }

    static /* synthetic */ void initializeAndUpdateTimeSlider$default(DateParkSelectorFragment dateParkSelectorFragment, String str, Date date, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        dateParkSelectorFragment.initializeAndUpdateTimeSlider(str, date, z);
    }

    private final boolean isSelectedDateInRange(List<? extends n70.e> calendarList) {
        for (n70.e eVar : calendarList) {
            Calendar calendarB = eVar.b();
            Calendar calendarA = eVar.a();
            DateTimeUtils dateTimeUtils = getDateTimeUtils();
            Date date = this.selectedParkDate;
            if (date == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
                date = null;
            }
            Date dateServerDayStart = dateTimeUtils.serverDayStart(date);
            DateTimeUtils dateTimeUtils2 = getDateTimeUtils();
            Date time = calendarB.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            boolean zBefore = dateServerDayStart.before(dateTimeUtils2.serverDayStart(time));
            DateTimeUtils dateTimeUtils3 = getDateTimeUtils();
            Date time2 = calendarA.getTime();
            Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
            boolean zAfter = dateServerDayStart.after(dateTimeUtils3.serverDayStart(time2));
            if (!zBefore && !zAfter) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(DateParkSelectorFragment dateParkSelectorFragment) {
        androidx.lifecycle.r0<List<DateParkEntitlement>> r0VarAvailableDateParkEntitlements$recommender_lib_release;
        SelectParkAnalytics selectParkAnalytics = dateParkSelectorFragment.getSelectParkAnalytics();
        String simpleName = DateParkSelectorFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        selectParkAnalytics.trackLoadingPark(simpleName);
        OldOnboardingViewModel oldOnboardingViewModel = dateParkSelectorFragment.viewModel;
        List list = (oldOnboardingViewModel == null || (r0VarAvailableDateParkEntitlements$recommender_lib_release = oldOnboardingViewModel.availableDateParkEntitlements$recommender_lib_release()) == null) ? null : (List) r0VarAvailableDateParkEntitlements$recommender_lib_release.getValue();
        if (list == null || list.isEmpty()) {
            OldOnboardingViewModel oldOnboardingViewModel2 = dateParkSelectorFragment.viewModel;
            if (oldOnboardingViewModel2 != null) {
                oldOnboardingViewModel2.getDateAndPark$recommender_lib_release();
            }
            dateParkSelectorFragment.calendarDateSet = false;
        }
        dateParkSelectorFragment.getBinding().dateParkScrollview.smoothScrollTo(0, 0);
        dateParkSelectorFragment.trackSelectDatePark();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processParkEntitlements(Date targetedSelectionDate, List<DateParkEntitlement> availableDateParkEntitlements) throws NoWhenBranchMatchedException {
        String strDeterminePreSelectionParkIdForDate;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release2;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String str = (oldOnboardingViewModel == null || (r0VarSelectedParkId$recommender_lib_release2 = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) == null) ? null : (String) r0VarSelectedParkId$recommender_lib_release2.getValue();
        if (str == null || StringsKt.isBlank(str)) {
            strDeterminePreSelectionParkIdForDate = determinePreSelectionParkIdForDate(targetedSelectionDate, availableDateParkEntitlements);
        } else {
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            strDeterminePreSelectionParkIdForDate = (oldOnboardingViewModel2 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null) ? null : (String) r0VarSelectedParkId$recommender_lib_release.getValue();
        }
        this.selectedParkId = strDeterminePreSelectionParkIdForDate;
        DatePickerFragment datePickerFragment = this.datePickerFragment;
        if (datePickerFragment != null) {
            datePickerFragment.createCalendar(this.calendarList, targetedSelectionDate);
        }
        ParkSelectorFragment parkSelectorFragment = this.parkSelectorFragment;
        if (parkSelectorFragment != null && !parkSelectorFragment.updateSelectedPark(targetedSelectionDate, this.selectedParkId)) {
            checkIfParkHeaderShouldChange$default(this, targetedSelectionDate, false, 2, null);
        }
        if (!this.calendarDateSet) {
            this.calendarDateSet = true;
        }
        initializeAndUpdateTimeSlider(this.selectedParkId, targetedSelectionDate, this._hasDateChanged);
        if (this.selectedParkId == null || !isSelectedDateInRange(this.calendarList)) {
            return;
        }
        getBinding().continueButton.setEnabled(true);
    }

    private final Pair<Long, Long> retrieveEntitlementSpecificStartAndEndTimesInMills(Date selectedDate, String selectedParkId, List<DateParkEntitlement> availableDateParkEntitlements) {
        Object next;
        String startTime;
        Long lValueOf;
        Date dateApplyDefaultTimeZoneTo;
        boolean z;
        Date catching$default;
        Long lValueOf2 = null;
        if (selectedParkId == null || StringsKt.isBlank(selectedParkId)) {
            return new Pair<>((Object) null, (Object) null);
        }
        Iterator<T> it = availableDateParkEntitlements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            DateParkEntitlement dateParkEntitlement = (DateParkEntitlement) next;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", getTime().r());
            String startDate = dateParkEntitlement.getStartDate();
            if (startDate == null || (catching$default = DateTimeUtilsKt.parseCatching$default(simpleDateFormat, startDate, null, 2, null)) == null) {
                dateApplyDefaultTimeZoneTo = null;
            } else {
                TimeZone timeZoneF = getTime().F();
                Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                dateApplyDefaultTimeZoneTo = DateTimeUtilsKt.applyDefaultTimeZoneTo(catching$default, timeZoneF);
            }
            Calendar calendarI = getTime().i();
            if (dateApplyDefaultTimeZoneTo != null) {
                calendarI.setTime(dateApplyDefaultTimeZoneTo);
                DateTimeUtils dateTimeUtils = getDateTimeUtils();
                Date time = calendarI.getTime();
                Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                if (dateTimeUtils.differenceBetweenDays(selectedDate, time) == 0) {
                    z = true;
                }
                String parkId = dateParkEntitlement.getParkId();
                if (!z && parkId != null && !StringsKt.isBlank(parkId) && StringsKt.contains$default(selectedParkId, parkId, false, 2, (Object) null)) {
                    break;
                }
            }
            z = false;
            String parkId2 = dateParkEntitlement.getParkId();
            if (!z) {
            }
        }
        DateParkEntitlement dateParkEntitlement2 = (DateParkEntitlement) next;
        if (dateParkEntitlement2 == null) {
            return new Pair<>((Object) null, (Object) null);
        }
        String endTime = dateParkEntitlement2.getEndTime();
        if ((endTime == null || StringsKt.isBlank(endTime)) && ((startTime = dateParkEntitlement2.getStartTime()) == null || StringsKt.isBlank(startTime))) {
            ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(new RecommenderBlankDateException("End Time and Start Time are null or Blank in DateParkSelectorFragment"));
            return new Pair<>((Object) null, (Object) null);
        }
        String startTime2 = dateParkEntitlement2.getStartTime();
        if (startTime2 != null) {
            DateTimeUtils dateTimeUtils2 = getDateTimeUtils();
            String startDate2 = dateParkEntitlement2.getStartDate();
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            lValueOf = Long.valueOf(IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils2, startDate2, (String) null, startTime2, (String) null, oVar, 10, (Object) null).getTime());
        } else {
            lValueOf = null;
        }
        String endTime2 = dateParkEntitlement2.getEndTime();
        if (endTime2 != null) {
            DateTimeUtils dateTimeUtils3 = getDateTimeUtils();
            String startDate3 = dateParkEntitlement2.getStartDate();
            String startTime3 = dateParkEntitlement2.getStartTime();
            com.disney.wdpro.analytics.o oVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar2, "crashHelper");
            Date dateMakeDateFromDateAndTime$default = IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils3, startDate3, (String) null, startTime3, (String) null, oVar2, 10, (Object) null);
            DateTimeUtils dateTimeUtils4 = getDateTimeUtils();
            String endDate = dateParkEntitlement2.getEndDate();
            String endTime3 = dateParkEntitlement2.getEndTime();
            com.disney.wdpro.analytics.o oVar3 = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar3, "crashHelper");
            String strIncrementDate$default = IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils4, endDate, (String) null, endTime3, (String) null, oVar3, 10, (Object) null).before(dateMakeDateFromDateAndTime$default) ? IDateTimeUtils.incrementDate$default(getDateTimeUtils(), dateParkEntitlement2.getEndDate(), (String) null, 1, 2, (Object) null) : dateParkEntitlement2.getEndDate();
            DateTimeUtils dateTimeUtils5 = getDateTimeUtils();
            com.disney.wdpro.analytics.o oVar4 = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar4, "crashHelper");
            lValueOf2 = Long.valueOf(IDateTimeUtils.makeDateFromDateAndTime$default(dateTimeUtils5, strIncrementDate$default, (String) null, endTime2, (String) null, oVar4, 10, (Object) null).getTime());
        }
        return new Pair<>(lValueOf, lValueOf2);
    }

    private final void setupViewObserving() {
        androidx.lifecycle.r0<List<DateParkEntitlement>> r0VarAvailableDateParkEntitlements$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarAvailableDateParkEntitlements$recommender_lib_release = oldOnboardingViewModel.availableDateParkEntitlements$recommender_lib_release()) == null) {
            return;
        }
        r0VarAvailableDateParkEntitlements$recommender_lib_release.observe(getViewLifecycleOwner(), new DateParkSelectorFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.i
            public final Object invoke(Object obj) {
                return DateParkSelectorFragment.setupViewObserving$lambda$0(this.a, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.disney.wdpro.recommender.core.fragments.DateParkSelectorFragment] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Object, java.util.Date] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.Calendar] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.disney.wdpro.recommender.core.utils.DateTimeUtils] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Calendar] */
    public static final Unit setupViewObserving$lambda$0(final DateParkSelectorFragment dateParkSelectorFragment, List list) throws NoWhenBranchMatchedException {
        Date serverDate$default;
        ?? r7;
        boolean z;
        ?? r8;
        ?? ApplyDefaultTimeZoneTo;
        ?? ApplyDefaultTimeZoneTo2;
        SimpleDateFormat simpleDateFormat;
        String str;
        int i;
        String str2;
        ?? serverDate$default2;
        ?? r6;
        ?? r2;
        Calendar calendar;
        Date serverDate$default3;
        Date catching$default;
        Date catching$default2;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        DateParkEntitlement dateParkEntitlement;
        Date dateApplyDefaultTimeZoneTo;
        Date catching$default3;
        String passedInSelectedDate$recommender_lib_release;
        if (list != null) {
            ((DateParkSelectorFragment) dateParkSelectorFragment).entitlementList = TypeIntrinsics.asMutableList(list);
            final SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd", dateParkSelectorFragment.getTime().r());
            OldOnboardingViewModel oldOnboardingViewModel = ((DateParkSelectorFragment) dateParkSelectorFragment).viewModel;
            String str3 = SELECTED_PARK_DATE;
            int i2 = 2;
            String str4 = null;
            if (oldOnboardingViewModel == null || (passedInSelectedDate$recommender_lib_release = oldOnboardingViewModel.getPassedInSelectedDate$recommender_lib_release()) == null) {
                serverDate$default = ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate;
                if (serverDate$default == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
                    serverDate$default = null;
                }
            } else {
                ((DateParkSelectorFragment) dateParkSelectorFragment)._getPreselectionDate = false;
                serverDate$default = IDateTimeUtils.parseServerDate$default(dateParkSelectorFragment.getDateTimeUtils(), passedInSelectedDate$recommender_lib_release, (String) null, 2, (Object) null);
                if (serverDate$default == null) {
                    serverDate$default = ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate;
                    if (serverDate$default == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
                        serverDate$default = null;
                    }
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (((DateParkSelectorFragment) dateParkSelectorFragment)._getPreselectionDate) {
                serverDate$default = null;
            }
            objectRef.element = serverDate$default;
            String str5 = "getTimeZone(...)";
            if (serverDate$default == null && (dateParkEntitlement = (DateParkEntitlement) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.recommender.core.fragments.DateParkSelectorFragment$setupViewObserving$lambda$0$0$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Date dateApplyDefaultTimeZoneTo2;
                    Date catching$default4;
                    Date catching$default5;
                    String startDate = ((DateParkEntitlement) t).getStartDate();
                    Date dateApplyDefaultTimeZoneTo3 = null;
                    if (startDate == null || (catching$default5 = DateTimeUtilsKt.parseCatching$default(simpleDateFormat2, startDate, null, 2, null)) == null) {
                        dateApplyDefaultTimeZoneTo2 = null;
                    } else {
                        TimeZone timeZoneF = dateParkSelectorFragment.getTime().F();
                        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                        dateApplyDefaultTimeZoneTo2 = DateTimeUtilsKt.applyDefaultTimeZoneTo(catching$default5, timeZoneF);
                    }
                    String startDate2 = ((DateParkEntitlement) t2).getStartDate();
                    if (startDate2 != null && (catching$default4 = DateTimeUtilsKt.parseCatching$default(simpleDateFormat2, startDate2, null, 2, null)) != null) {
                        TimeZone timeZoneF2 = dateParkSelectorFragment.getTime().F();
                        Intrinsics.checkNotNullExpressionValue(timeZoneF2, "getTimeZone(...)");
                        dateApplyDefaultTimeZoneTo3 = DateTimeUtilsKt.applyDefaultTimeZoneTo(catching$default4, timeZoneF2);
                    }
                    return ComparisonsKt.compareValues(dateApplyDefaultTimeZoneTo2, dateApplyDefaultTimeZoneTo3);
                }
            }))) != null) {
                String startDate = dateParkEntitlement.getStartDate();
                if (startDate == null || (catching$default3 = DateTimeUtilsKt.parseCatching$default(simpleDateFormat2, startDate, null, 2, null)) == null) {
                    dateApplyDefaultTimeZoneTo = null;
                } else {
                    TimeZone timeZoneF = dateParkSelectorFragment.getTime().F();
                    Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                    dateApplyDefaultTimeZoneTo = DateTimeUtilsKt.applyDefaultTimeZoneTo(catching$default3, timeZoneF);
                }
                objectRef.element = dateApplyDefaultTimeZoneTo;
            }
            OldOnboardingViewModel oldOnboardingViewModel2 = ((DateParkSelectorFragment) dateParkSelectorFragment).viewModel;
            if (oldOnboardingViewModel2 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) != null && (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) != null) {
                Date dateJ = dateParkSelectorFragment.getTime().j(l.longValue());
                Intrinsics.checkNotNullExpressionValue(dateJ, "getDate(...)");
                ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate = dateJ;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            ?? r12 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DateParkEntitlement dateParkEntitlement2 = (DateParkEntitlement) obj;
                String startDate2 = dateParkEntitlement2.getStartDate();
                if (startDate2 == null || (catching$default2 = DateTimeUtilsKt.parseCatching$default(simpleDateFormat2, startDate2, str4, i2, str4)) == null) {
                    ApplyDefaultTimeZoneTo = str4;
                } else {
                    TimeZone timeZoneF2 = dateParkSelectorFragment.getTime().F();
                    Intrinsics.checkNotNullExpressionValue(timeZoneF2, str5);
                    ApplyDefaultTimeZoneTo = DateTimeUtilsKt.applyDefaultTimeZoneTo(catching$default2, timeZoneF2);
                }
                String endDate = dateParkEntitlement2.getEndDate();
                if (endDate == null || (catching$default = DateTimeUtilsKt.parseCatching$default(simpleDateFormat2, endDate, str4, i2, str4)) == null) {
                    ApplyDefaultTimeZoneTo2 = str4;
                } else {
                    TimeZone timeZoneF3 = dateParkSelectorFragment.getTime().F();
                    Intrinsics.checkNotNullExpressionValue(timeZoneF3, str5);
                    ApplyDefaultTimeZoneTo2 = DateTimeUtilsKt.applyDefaultTimeZoneTo(catching$default, timeZoneF3);
                }
                ?? I = dateParkSelectorFragment.getTime().i();
                ?? I2 = dateParkSelectorFragment.getTime().i();
                r12 = r12;
                if (ApplyDefaultTimeZoneTo != 0) {
                    if (i3 == 0) {
                        r12 = ApplyDefaultTimeZoneTo;
                    }
                    I.setTime(ApplyDefaultTimeZoneTo);
                    simpleDateFormat = simpleDateFormat2;
                    if (dateParkEntitlement2.getEntitlementType() == EntitlementType.PARK_PASS) {
                        arrayList.add(ApplyDefaultTimeZoneTo);
                    } else {
                        if (dateParkEntitlement2.getEntitlementType() == EntitlementType.TICKET) {
                            String parkId = dateParkEntitlement2.getParkId();
                            boolean z2 = parkId == null || parkId.length() == 0;
                            boolean z3 = list.size() == 1 && Intrinsics.areEqual(dateParkEntitlement2.getStartDate(), dateParkEntitlement2.getEndDate());
                            if (!z2 || z3) {
                                String startDate3 = dateParkEntitlement2.getStartDate();
                                if (startDate3 != null) {
                                    str2 = null;
                                    i = 2;
                                    serverDate$default2 = IDateTimeUtils.parseServerDate$default(dateParkSelectorFragment.getDateTimeUtils(), startDate3, (String) null, 2, (Object) null);
                                } else {
                                    str2 = null;
                                    i = 2;
                                    serverDate$default2 = 0;
                                }
                                String endDate2 = dateParkEntitlement2.getEndDate();
                                str = str5;
                                if (endDate2 != null) {
                                    serverDate$default3 = IDateTimeUtils.parseServerDate$default(dateParkSelectorFragment.getDateTimeUtils(), endDate2, str2, i, str2);
                                } else {
                                    r6 = str2;
                                }
                                if (r6 != 0 && serverDate$default2 != 0 && (!serverDate$default2.after(r6))) {
                                    if (serverDate$default2 != 0) {
                                        arrayList.add(serverDate$default2);
                                    }
                                    if (serverDate$default2 != 0) {
                                        calendar = DateTimeUtilsKt.toCalendar(serverDate$default2);
                                    } else {
                                        r2 = str2;
                                    }
                                    if (r2 != 0) {
                                        r2 = calendar;
                                        r2.add(5, 1);
                                    }
                                    if (r2 != 0) {
                                        r2.getTime();
                                    }
                                }
                            }
                        }
                        if (ApplyDefaultTimeZoneTo2 == 0) {
                            if (dateParkEntitlement2.getEntitlementType() == EntitlementType.PARK_PASS) {
                                I2.setTime(I.getTime());
                            } else {
                                I2.setTime(ApplyDefaultTimeZoneTo2);
                            }
                        }
                        ((DateParkSelectorFragment) dateParkSelectorFragment).calendarList.add(new n70.e((Calendar) I, (Calendar) I2));
                        str4 = str2;
                        i2 = i;
                        i3 = i4;
                        simpleDateFormat2 = simpleDateFormat;
                        str3 = str3;
                        str5 = str;
                        r12 = r12;
                    }
                } else {
                    simpleDateFormat = simpleDateFormat2;
                }
                str3 = str3;
                str = str5;
                str2 = null;
                i = 2;
                if (ApplyDefaultTimeZoneTo2 == 0) {
                    if (dateParkEntitlement2.getEntitlementType() == EntitlementType.PARK_PASS) {
                        I2.setTime(I.getTime());
                    } else {
                        I2.setTime(ApplyDefaultTimeZoneTo2);
                    }
                }
                ((DateParkSelectorFragment) dateParkSelectorFragment).calendarList.add(new n70.e((Calendar) I, (Calendar) I2));
                str4 = str2;
                i2 = i;
                i3 = i4;
                simpleDateFormat2 = simpleDateFormat;
                str3 = str3;
                str5 = str;
                r12 = r12;
            }
            String str6 = str3;
            String str7 = str4;
            if (objectRef.element == null || !arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Date date = (Date) it.next();
                    ?? dateTimeUtils = dateParkSelectorFragment.getDateTimeUtils();
                    Date date2 = ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate;
                    if (date2 == null) {
                        r7 = date2;
                        Intrinsics.throwUninitializedPropertyAccessException(str6);
                        r7 = str7;
                    }
                    r7 = date2;
                    if (dateTimeUtils.differenceBetweenDays(date, r7) == 0) {
                        z = true;
                        break;
                    }
                }
                if (r12 != 0 && !z && !arrayList.isEmpty()) {
                    ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate = (Date) CollectionsKt.first(arrayList);
                }
            } else {
                Object obj2 = objectRef.element;
                Intrinsics.checkNotNull(obj2);
                ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate = (Date) obj2;
            }
            Date date3 = ((DateParkSelectorFragment) dateParkSelectorFragment).selectedParkDate;
            if (date3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str6);
                r8 = str7;
            } else {
                r8 = date3;
            }
            dateParkSelectorFragment.processParkEntitlements(r8, list);
        } else {
            Date dateW = dateParkSelectorFragment.getTime().w();
            Date dateW2 = dateParkSelectorFragment.getTime().w();
            Calendar calendarI = dateParkSelectorFragment.getTime().i();
            Calendar calendarI2 = dateParkSelectorFragment.getTime().i();
            calendarI.setTime(dateW);
            calendarI2.setTime(dateW2);
            ((DateParkSelectorFragment) dateParkSelectorFragment).calendarList.add(new n70.e(calendarI, calendarI2));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setupViews() throws NoWhenBranchMatchedException {
        Object obj;
        Object next;
        Object next2;
        setupViewObserving();
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.k
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                DateParkSelectorFragment.setupViews$lambda$0(this.a, view);
            }
        });
        String string = getRecommenderThemer().getString(MerlinStringType.DateParkSelectADate);
        getBinding().selectDateTitle.setText(string);
        getBinding().selectDateTitle.setContentDescription(RecommenderThemerKt.withAccessibilityHeader(string, getRecommenderThemer()));
        getBinding().selectDateDetails.setText(getRecommenderThemer().getString(MerlinStringType.DateParkSelectADateDetails));
        String string2 = getRecommenderThemer().getString(MerlinStringType.ParkSelectorSelectPark);
        getBinding().selectParkTitle.setText(string2);
        getBinding().selectParkTitle.setContentDescription(RecommenderThemerKt.withAccessibilityHeader(string2, getRecommenderThemer()));
        getBinding().selectParkDetails.setText(getRecommenderThemer().getString(MerlinStringType.DateParkSelectAParkDetails));
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonContinue));
        getBinding().continueButton.setEnabled(false);
        List listE0 = getChildFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Fragment) next) instanceof DatePickerFragment));
        DatePickerFragment datePickerFragment = (DatePickerFragment) next;
        this.datePickerFragment = datePickerFragment;
        if (datePickerFragment != null) {
            datePickerFragment.setActions(this);
        }
        List listE1 = getChildFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE1, "getFragments(...)");
        Iterator it2 = listE1.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!(((Fragment) next2) instanceof ParkSelectorFragment));
        ParkSelectorFragment parkSelectorFragment = (ParkSelectorFragment) next2;
        this.parkSelectorFragment = parkSelectorFragment;
        if (parkSelectorFragment != null) {
            parkSelectorFragment.setActions(this);
        }
        List listE2 = getChildFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE2, "getFragments(...)");
        for (Object obj2 : listE2) {
            if (((Fragment) obj2) instanceof TimeSliderFragment) {
                obj = obj2;
                break;
            }
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.TimeSliderFragment");
        TimeSliderFragment timeSliderFragment = (TimeSliderFragment) obj;
        this.timeSliderFragment = timeSliderFragment;
        if (timeSliderFragment != null) {
            timeSliderFragment.setTimeSliderInterface(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setupViews$lambda$0(DateParkSelectorFragment dateParkSelectorFragment, View view) throws NoWhenBranchMatchedException {
        String parkName;
        AdjustableTimeSlider timeSlider;
        TimeSliderFragment timeSliderFragment = dateParkSelectorFragment.timeSliderFragment;
        Pair currentTimeSelectionsInMills = (timeSliderFragment == null || (timeSlider = timeSliderFragment.getTimeSlider()) == null) ? null : timeSlider.getCurrentTimeSelectionsInMills();
        String str = dateParkSelectorFragment.selectedParkId;
        if (str == null) {
            dateParkSelectorFragment.showErrorBanner(dateParkSelectorFragment.getRecommenderThemer().getString(MerlinStringType.DateParkMissingParkSelectionErrorMessage), dateParkSelectorFragment.getRecommenderThemer().getString(MerlinStringType.DateParkMissingParkSelectionErrorTitle), dateParkSelectorFragment, false, false);
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel = dateParkSelectorFragment.viewModel;
        if (oldOnboardingViewModel != null) {
            Date date = dateParkSelectorFragment.selectedParkDate;
            if (date == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
                date = null;
            }
            oldOnboardingViewModel.updateDateAndParkSelections$recommender_lib_release(date, str, currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getFirst() : null, currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getSecond() : null);
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = dateParkSelectorFragment.viewModel;
        if (oldOnboardingViewModel2 != null) {
            oldOnboardingViewModel2.resetLinkedGuests$recommender_lib_release();
        }
        Date date2 = dateParkSelectorFragment.selectedParkDate;
        if (date2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
            date2 = null;
        }
        dateParkSelectorFragment.updateFlow(date2);
        RecommenderThemer recommenderThemer = dateParkSelectorFragment.getRecommenderThemer();
        String str2 = dateParkSelectorFragment.selectedParkId;
        if (str2 == null) {
            str2 = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str2);
        if (itineraryParkHeader == null || (parkName = itineraryParkHeader.getParkName()) == null) {
            parkName = RecommenderConstants.NONE;
        }
        String str3 = parkName;
        DateAndParkAnalytics dateAndParkAnalytics = dateParkSelectorFragment.getDateAndParkAnalytics();
        Date date3 = dateParkSelectorFragment.selectedParkDate;
        if (date3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
            date3 = null;
        }
        dateAndParkAnalytics.trackSelectDateParkContinueCTA(str3, date3.getTime(), currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getFirst() : null, currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getSecond() : null);
        PrePlanningFragment prePlanningFragment = dateParkSelectorFragment.getPrePlanningFragment();
        if (prePlanningFragment != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment, false, 1, null);
        }
    }

    private final void trackSelectDatePark() {
        String parkName;
        AdjustableTimeSlider timeSlider;
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        String str = this.selectedParkId;
        if (str == null) {
            str = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str);
        if (itineraryParkHeader == null || (parkName = itineraryParkHeader.getParkName()) == null) {
            parkName = RecommenderConstants.NONE;
        }
        String str2 = parkName;
        DatePickerFragment datePickerFragment = this.datePickerFragment;
        int totalEntitlementDays = datePickerFragment != null ? datePickerFragment.getTotalEntitlementDays() : 0;
        TimeSliderFragment timeSliderFragment = this.timeSliderFragment;
        Pair currentTimeSelectionsInMills = (timeSliderFragment == null || (timeSlider = timeSliderFragment.getTimeSlider()) == null) ? null : timeSlider.getCurrentTimeSelectionsInMills();
        DateAndParkAnalytics dateAndParkAnalytics = getDateAndParkAnalytics();
        String simpleName = DateParkSelectorFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel != null ? oldOnboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
        if (itineraryAnalyticsEntitlements$recommender_lib_release == null) {
            itineraryAnalyticsEntitlements$recommender_lib_release = "";
        }
        Date date = this.selectedParkDate;
        if (date == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
            date = null;
        }
        long time = date.getTime();
        Long l = currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getFirst() : null;
        Long l2 = currentTimeSelectionsInMills != null ? (Long) currentTimeSelectionsInMills.getSecond() : null;
        TimeSliderFragment timeSliderFragment2 = this.timeSliderFragment;
        dateAndParkAnalytics.trackOnboardingSelectDateParkLoaded(simpleName, itineraryAnalyticsEntitlements$recommender_lib_release, totalEntitlementDays, totalEntitlementDays, str2, time, l, l2, timeSliderFragment2 != null ? Boolean.valueOf(timeSliderFragment2.isToggleSelected()) : null);
    }

    private final void updateFlow(Date date) {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        DateTimeUtilsKt.daysBetweenTodayAnd(getTime(), date);
        if (this.calendarDateSet) {
            RecommenderEntryPoint recommenderEntryPoint = RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded;
            if (this.currentEntryPoint == null) {
                OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
                this.currentEntryPoint = (oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue();
            }
            RecommenderEntryPoint recommenderEntryPoint2 = this.currentEntryPoint;
            if (recommenderEntryPoint2 == null || recommenderEntryPoint2 == recommenderEntryPoint) {
                return;
            }
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            int currentPage = prePlanningFragment != null ? prePlanningFragment.getCurrentPage() - 1 : 0;
            this._getPreselectionDate = false;
            getParentFragmentManager().G1(this);
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 == null || !prePlanningFragment2.switchOnboardingState(this, currentPage, recommenderEntryPoint)) {
                return;
            }
            this.currentEntryPoint = recommenderEntryPoint;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateSelectedPark$lambda$0(DateParkSelectorFragment dateParkSelectorFragment, String str) {
        String parkName;
        ItineraryParkHeaderData itineraryParkHeader = dateParkSelectorFragment.getRecommenderThemer().getItineraryParkHeader(str);
        if (itineraryParkHeader == null || (parkName = itineraryParkHeader.getParkName()) == null) {
            parkName = RecommenderConstants.NONE;
        }
        String str2 = dateParkSelectorFragment.selectedParkId;
        Date date = null;
        if (str2 == null || str2.length() == 0) {
            DateAndParkAnalytics dateAndParkAnalytics = dateParkSelectorFragment.getDateAndParkAnalytics();
            Date date2 = dateParkSelectorFragment.selectedParkDate;
            if (date2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
                date2 = null;
            }
            dateAndParkAnalytics.trackParkSelectionCTA(parkName, date2.getTime());
        } else {
            DateAndParkAnalytics dateAndParkAnalytics2 = dateParkSelectorFragment.getDateAndParkAnalytics();
            Date date3 = dateParkSelectorFragment.selectedParkDate;
            if (date3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
                date3 = null;
            }
            dateAndParkAnalytics2.trackChangeParkSelectionCTA(parkName, date3.getTime());
        }
        dateParkSelectorFragment.selectedParkId = str;
        Date date4 = dateParkSelectorFragment.selectedParkDate;
        if (date4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
        } else {
            date = date4;
        }
        dateParkSelectorFragment.initializeAndUpdateTimeSlider(str, date, dateParkSelectorFragment._hasDateChanged);
        String str3 = dateParkSelectorFragment.selectedParkId;
        if (str3 != null && str3.length() != 0 && dateParkSelectorFragment.isSelectedDateInRange(dateParkSelectorFragment.calendarList)) {
            dateParkSelectorFragment.getBinding().continueButton.setEnabled(true);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final DateAndParkAnalytics getDateAndParkAnalytics() {
        DateAndParkAnalytics dateAndParkAnalytics = this.dateAndParkAnalytics;
        if (dateAndParkAnalytics != null) {
            return dateAndParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateAndParkAnalytics");
        return null;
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
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final LiveConfigurations getLiveConfigurations() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    @NotNull
    public final SelectParkAnalytics getSelectParkAnalytics() {
        SelectParkAnalytics selectParkAnalytics = this.selectParkAnalytics;
        if (selectParkAnalytics != null) {
            return selectParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
        return null;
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
        String passedInSelectedDate$recommender_lib_release;
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
        Date time = getTime().i().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        this.selectedParkDate = time;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (passedInSelectedDate$recommender_lib_release = oldOnboardingViewModel.getPassedInSelectedDate$recommender_lib_release()) == null) {
            return;
        }
        this.selectedParkDate = IDateTimeUtils.parseServerDate$default(getDateTimeUtils(), passedInSelectedDate$recommender_lib_release, (String) null, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onChosenDateChanged(@NotNull Date date) throws NoWhenBranchMatchedException {
        Date date2;
        Intrinsics.checkNotNullParameter(date, "date");
        this.selectedParkId = null;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            date2 = date;
            OldOnboardingViewModel.updateDateAndParkSelections$recommender_lib_release$default(oldOnboardingViewModel, date2, "", null, null, 12, null);
        } else {
            date2 = date;
        }
        ParkSelectorFragment parkSelectorFragment = this.parkSelectorFragment;
        if (parkSelectorFragment != null) {
            ParkSelectorFragment.updateAvailableParks$default(parkSelectorFragment, date2, null, 2, null);
        }
        com.disney.wdpro.commons.x time = getTime();
        Date date3 = this.selectedParkDate;
        if (date3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
            date3 = null;
        }
        if (!time.K(date3, date2)) {
            this.selectedParkDate = date2;
            checkIfParkHeaderShouldChange$default(this, null, true, 1, null);
        }
        updateFlow(date2);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.date_park_selector_fragment, container, false);
        getRecommenderThemer().refreshDocuments();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(activity, getViewModelFactory()).a(OldOnboardingViewModel.class);
        }
        return viewInflate;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.l
            public final Object invoke() {
                return DateParkSelectorFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        this.calendarDateSet = false;
        this._enabledToggleAnalytics = false;
        this._getPreselectionDate = true;
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean(GET_PRESELECTION_DATE, this._getPreselectionDate);
        Date date = this.selectedParkDate;
        if (date == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SELECTED_PARK_DATE);
            date = null;
        }
        outState.putSerializable(SELECTED_PARK_DATE, date);
        super/*com.disney.wdpro.commons.f*/.onSaveInstanceState(outState);
    }

    @Override // com.disney.wdpro.recommender.core.fragments.TimeSliderFragment.TimeSliderInterface
    public void onToggleChange(boolean isToggleSelected) {
        this._timerSliderToggleSelected = isToggleSelected;
        if (this._enabledToggleAnalytics) {
            getDateAndParkAnalytics().trackTimeSliderToggle(isToggleSelected);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (savedInstanceState != null) {
            this._getPreselectionDate = savedInstanceState.getBoolean(GET_PRESELECTION_DATE, true);
            Serializable serializable = savedInstanceState.getSerializable(SELECTED_PARK_DATE);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Date");
            this.selectedParkDate = (Date) serializable;
        }
        setupViews();
    }

    public final void setDateAndParkAnalytics(@NotNull DateAndParkAnalytics dateAndParkAnalytics) {
        Intrinsics.checkNotNullParameter(dateAndParkAnalytics, "<set-?>");
        this.dateAndParkAnalytics = dateAndParkAnalytics;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setLiveConfigurations(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "<set-?>");
        this.liveConfigurations = liveConfigurations;
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public void updateSelectedPark(@NotNull final String parkId) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.j
            public final Object invoke() {
                return DateParkSelectorFragment.updateSelectedPark$lambda$0(this.a, parkId);
            }
        });
    }
}
