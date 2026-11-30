package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.DatePickerErrorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.DatePickerAnalytics;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.fragments.DatePickerFragment;
import com.disney.wdpro.recommender.core.fragments.ExperiencesNotFoundMenuFragment;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.GetEligibleDatesAttempt;
import com.disney.wdpro.recommender.databinding.ItineraryCalendarPopupMenuBinding;
import com.disney.wdpro.recommender.services.model.DateRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.ui.interfaces.DatePickerActions;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 {2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001{B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0006J\u001d\u0010.\u001a\u00020\n2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010z¨\u0006|"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment;", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewModalFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment$ExperiencesNotFoundActions;", "<init>", "()V", "", "Lcom/disney/wdpro/recommender/services/model/DateRange;", "eligibleDates", "", "populateCalendar", "([Lcom/disney/wdpro/recommender/services/model/DateRange;)V", "setupOnboarding", "handleLinkEntitlements", "showLoading", "showCalendar", "showError", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "tag", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "Ljava/util/Date;", "date", "onChosenDateChanged", "(Ljava/util/Date;)V", "clickAffirmative", "clickNegative", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "datePickerActions", "setActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/DatePickerAnalytics;", "datePickerAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/DatePickerAnalytics;", "getDatePickerAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/DatePickerAnalytics;", "setDatePickerAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/DatePickerAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", RecommenderConstants.SELECTED_DATE, "Ljava/util/Date;", "", "dateInitialized", "Z", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getClickActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "setClickActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "getDatePickerActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "setDatePickerActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/databinding/ItineraryCalendarPopupMenuBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryCalendarPopupMenuBinding;", "binding", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "datePickerFragment", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment;", "experiencesNotFoundMenuFragment", "Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment;", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "loaderFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewDatePickerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewDatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n295#2,2:322\n295#2,2:324\n13805#3:326\n13806#3:328\n1#4:327\n*S KotlinDebug\n*F\n+ 1 PeekViewDatePickerFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment\n*L\n132#1:322,2\n138#1:324,2\n150#1:326\n150#1:328\n*E\n"})
public final class PeekViewDatePickerFragment extends PeekViewModalFragment implements ErrorBannerFragment.d, DatePickerActions, ExperiencesNotFoundMenuFragment.ExperiencesNotFoundActions {

    @NotNull
    public static final String CHOSEN_DATE = "chosen_date";

    @Inject
    public AnalyticsUtils analyticsUtils;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, PeekViewDatePickerFragment$binding$2.INSTANCE);

    @Nullable
    private RecommenderItemActions clickActions;
    private boolean dateInitialized;

    @Nullable
    private DatePickerActions datePickerActions;

    @Inject
    public DatePickerAnalytics datePickerAnalytics;

    @Nullable
    private DatePickerFragment datePickerFragment;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Nullable
    private ExperiencesNotFoundMenuFragment experiencesNotFoundMenuFragment;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Nullable
    private LottieLoaderFragment loaderFragment;

    @Inject
    public RecommenderThemer recommenderThemer;
    private Date selectedDate;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PeekViewDatePickerFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItineraryCalendarPopupMenuBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment$Companion;", "", "<init>", "()V", "CHOSEN_DATE", "", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment;", "chosenDate", "Ljava/util/Date;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PeekViewDatePickerFragment newInstance$default(Companion companion, Date date, int i, Object obj) {
            if ((i & 1) != 0) {
                date = null;
            }
            return companion.newInstance(date);
        }

        @NotNull
        public final PeekViewDatePickerFragment newInstance(@Nullable Date chosenDate) {
            PeekViewDatePickerFragment peekViewDatePickerFragment = new PeekViewDatePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(PeekViewDatePickerFragment.CHOSEN_DATE, chosenDate);
            peekViewDatePickerFragment.setArguments(bundle);
            return peekViewDatePickerFragment;
        }

        private Companion() {
        }
    }

    private final ItineraryCalendarPopupMenuBinding getBinding() {
        return (ItineraryCalendarPopupMenuBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLinkEntitlements() {
        Action.DeepLink deepLink = new Action.DeepLink(getRecommenderThemer().getString(MerlinStringType.ItineraryLinkEntitlementsDeepLink), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
        getItineraryAnalytics().trackFuturePlansSelect();
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(deepLink.getUrl()).k();
        com.disney.wdpro.commons.d dVarRequireActivity = requireActivity();
        com.disney.wdpro.commons.d dVar = dVarRequireActivity instanceof com.disney.wdpro.commons.d ? dVarRequireActivity : null;
        if (dVar != null) {
            dVar.setTitle("");
            dVar.navigate("", deepLinkNavigationEntryK);
        }
        getDatePickerAnalytics().trackLinkEntitlementsFromDatePicker();
    }

    private final void populateCalendar(DateRange[] eligibleDates) {
        r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str;
        List listSplit$default;
        r0<Long> r0VarSelectedDate$recommender_lib_release;
        Date dateApplyDefaultTimeZoneTo;
        Date dateApplyDefaultTimeZoneTo2;
        Date date;
        Date date2;
        if (eligibleDates == null) {
            DatePickerFragment datePickerFragment = this.datePickerFragment;
            if (datePickerFragment != null) {
                DatePickerFragment.createCalendar$default(datePickerFragment, null, null, 3, null);
            }
            showCalendar();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (DateRange dateRange : eligibleDates) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            String startDate = dateRange.getStartDate();
            if (startDate == null || (date2 = simpleDateFormat.parse(startDate)) == null) {
                dateApplyDefaultTimeZoneTo = null;
            } else {
                TimeZone timeZoneF = getTime().F();
                Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                dateApplyDefaultTimeZoneTo = DateTimeUtilsKt.applyDefaultTimeZoneTo(date2, timeZoneF);
            }
            String endDate = dateRange.getEndDate();
            if (endDate == null || (date = simpleDateFormat.parse(endDate)) == null) {
                dateApplyDefaultTimeZoneTo2 = null;
            } else {
                TimeZone timeZoneF2 = getTime().F();
                Intrinsics.checkNotNullExpressionValue(timeZoneF2, "getTimeZone(...)");
                dateApplyDefaultTimeZoneTo2 = DateTimeUtilsKt.applyDefaultTimeZoneTo(date, timeZoneF2);
            }
            Calendar calendarI = getTime().i();
            Calendar calendarI2 = getTime().i();
            if (dateApplyDefaultTimeZoneTo != null) {
                calendarI.setTime(dateApplyDefaultTimeZoneTo);
            }
            if (dateApplyDefaultTimeZoneTo2 != null) {
                calendarI2.setTime(dateApplyDefaultTimeZoneTo2);
            }
            arrayList.add(new n70.e(calendarI, calendarI2));
        }
        x time = getTime();
        x time2 = getTime();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Date dateJ = time.j(DateTimeUtilsKt.orTodayTrimedTime(time2, (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue()));
        if (dateJ == null && (dateJ = this.selectedDate) == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SELECTED_DATE);
            dateJ = null;
        }
        DatePickerFragment datePickerFragment2 = this.datePickerFragment;
        if (datePickerFragment2 != null) {
            datePickerFragment2.createCalendar(arrayList, dateJ);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel2 != null ? oldOnboardingViewModel2.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
        if (itineraryAnalyticsEntitlements$recommender_lib_release == null) {
            itineraryAnalyticsEntitlements$recommender_lib_release = "";
        }
        linkedHashMap.put("entitlements", itineraryAnalyticsEntitlements$recommender_lib_release);
        linkedHashMap.put("search.results", String.valueOf(eligibleDates.length));
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        String str2 = (oldOnboardingViewModel3 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel3.selectedParkId$recommender_lib_release()) == null || (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null || (listSplit$default = StringsKt.split$default(str, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default);
        if (str2 == null) {
            str2 = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str2);
        String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
        linkedHashMap.put("location", parkName != null ? parkName : "");
        linkedHashMap.put("search.date", getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(dateJ.getTime())));
        linkedHashMap.put("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(getTime(), dateJ)));
        DatePickerAnalytics datePickerAnalytics = getDatePickerAnalytics();
        String simpleName = PeekViewDatePickerFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        datePickerAnalytics.trackItineraryDatePickerPeekViewOpen(linkedHashMap, simpleName);
        LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
        if (lottieLoaderFragment != null) {
            lottieLoaderFragment.hideLoading();
        }
        showCalendar();
    }

    private final void setupOnboarding() {
        m0<Event<GetEligibleDatesAttempt>> getEligibleDatesAttempt;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (getEligibleDatesAttempt = oldOnboardingViewModel.getGetEligibleDatesAttempt()) == null) {
            return;
        }
        getEligibleDatesAttempt.observe(getViewLifecycleOwner(), new PeekViewDatePickerFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.a
            public final Object invoke(Object obj) {
                return PeekViewDatePickerFragment.setupOnboarding$lambda$0(this.a, (Event) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupOnboarding$lambda$0(PeekViewDatePickerFragment peekViewDatePickerFragment, Event event) {
        if (((GetEligibleDatesAttempt) event.peekContent()).getError() != null) {
            peekViewDatePickerFragment.showError();
        } else {
            m0<DateRange[]> dateRange = ((GetEligibleDatesAttempt) event.peekContent()).getDateRange();
            peekViewDatePickerFragment.populateCalendar(dateRange != null ? (DateRange[]) dateRange.getValue() : null);
        }
        return Unit.INSTANCE;
    }

    private final void showCalendar() {
        getBinding().calendarMainBody.setVisibility(0);
        getBinding().errorSegment.setVisibility(8);
        getBinding().loadingAnimation.setVisibility(8);
    }

    private final void showError() {
        getBinding().calendarMainBody.setVisibility(8);
        getBinding().errorSegment.setVisibility(0);
        getBinding().loadingAnimation.setVisibility(8);
    }

    private final void showLoading() {
        getBinding().calendarMainBody.setVisibility(8);
        getBinding().errorSegment.setVisibility(8);
        getBinding().loadingAnimation.setVisibility(0);
    }

    @Override // com.disney.wdpro.recommender.core.fragments.ExperiencesNotFoundMenuFragment.ExperiencesNotFoundActions
    public void clickAffirmative() {
        showLoading();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.getEligibleDates$recommender_lib_release();
        }
    }

    @Override // com.disney.wdpro.recommender.core.fragments.ExperiencesNotFoundMenuFragment.ExperiencesNotFoundActions
    public void clickNegative() {
        dismiss();
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        if (analyticsUtils != null) {
            return analyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    @Nullable
    public final RecommenderItemActions getClickActions() {
        return this.clickActions;
    }

    @Nullable
    public final DatePickerActions getDatePickerActions() {
        return this.datePickerActions;
    }

    @NotNull
    public final DatePickerAnalytics getDatePickerAnalytics() {
        DatePickerAnalytics datePickerAnalytics = this.datePickerAnalytics;
        if (datePickerAnalytics != null) {
            return datePickerAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("datePickerAnalytics");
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
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Object obj;
        Object next;
        super/*androidx.fragment.app.l*/.onActivityCreated(savedInstanceState);
        getBinding().popupDialogActivityTitle.setText(getRecommenderThemer().getString(MerlinStringType.DateParkSelectADate));
        getBinding().selectDateDetails.setText(getRecommenderThemer().getString(MerlinStringType.DateParkSelectADateDetails));
        getBinding().dateNotAvailable.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryDatePickerDateNotAvailableDescription));
        getBinding().linkEntitlementsDeepLink.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryDatePickerLinkEntitlementsLink));
        getBinding().linkEntitlementsDeepLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.handleLinkEntitlements();
            }
        });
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
        } while (!(((Fragment) next) instanceof ExperiencesNotFoundMenuFragment));
        ExperiencesNotFoundMenuFragment experiencesNotFoundMenuFragment = (ExperiencesNotFoundMenuFragment) next;
        this.experiencesNotFoundMenuFragment = experiencesNotFoundMenuFragment;
        if (experiencesNotFoundMenuFragment != null) {
            experiencesNotFoundMenuFragment.setActions(this);
        }
        List listE1 = getChildFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE1, "getFragments(...)");
        for (Object obj2 : listE1) {
            if (((Fragment) obj2) instanceof DatePickerFragment) {
                obj = obj2;
                break;
            }
        }
        DatePickerFragment datePickerFragment = (DatePickerFragment) obj;
        this.datePickerFragment = datePickerFragment;
        if (datePickerFragment != null) {
            datePickerFragment.setActions(this);
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.getEligibleDates$recommender_lib_release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    public void onChosenDateChanged(@NotNull Date date) {
        OldOnboardingViewModel oldOnboardingViewModel;
        OldOnboardingViewModel oldOnboardingViewModel2;
        String str;
        String str2;
        ItineraryParkHeaderData itineraryParkHeader;
        RecommenderItemActions recommenderItemActions;
        DatePickerActions datePickerActions;
        String parkName;
        r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str3;
        List listSplit$default;
        r0<Long> r0VarSelectedDate$recommender_lib_release;
        Intrinsics.checkNotNullParameter(date, "date");
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel3.selectedDate$recommender_lib_release()) == null) {
            oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null) {
                oldOnboardingViewModel.updateDate$recommender_lib_release(date);
            }
            this.dateInitialized = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            oldOnboardingViewModel2 = this.viewModel;
            str = "";
            if (oldOnboardingViewModel2 != null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null || (str3 = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null || (listSplit$default = StringsKt.split$default(str3, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) {
                str2 = "";
            }
            itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str2);
            if (itineraryParkHeader != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                str = parkName;
            }
            linkedHashMap.put("location", str);
            linkedHashMap.put("search.date", getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(date.getTime())));
            linkedHashMap.put("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(getTime(), date)));
            getDatePickerAnalytics().trackItineraryDatePickerPeekViewDateChosen(linkedHashMap);
            if (this.dateInitialized) {
                this.dateInitialized = false;
                recommenderItemActions = this.clickActions;
                if (recommenderItemActions != null) {
                    recommenderItemActions.dismissPeekView();
                }
                datePickerActions = this.datePickerActions;
                if (datePickerActions != null) {
                    datePickerActions.onChosenDateChanged(date);
                }
            }
        } else {
            Long l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
            long time = date.getTime();
            if (l == null || l.longValue() != time) {
                oldOnboardingViewModel = this.viewModel;
                if (oldOnboardingViewModel != null) {
                    oldOnboardingViewModel.updateDate$recommender_lib_release(date);
                }
                this.dateInitialized = true;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                RecommenderThemer recommenderThemer2 = getRecommenderThemer();
                oldOnboardingViewModel2 = this.viewModel;
                str = "";
                if (oldOnboardingViewModel2 != null) {
                    str2 = "";
                } else {
                    str2 = "";
                }
                itineraryParkHeader = recommenderThemer2.getItineraryParkHeader(str2);
                if (itineraryParkHeader != null) {
                    str = parkName;
                }
                linkedHashMap2.put("location", str);
                linkedHashMap2.put("search.date", getAnalyticsUtils().formatDate$recommender_lib_release(Long.valueOf(date.getTime())));
                linkedHashMap2.put("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(getTime(), date)));
                getDatePickerAnalytics().trackItineraryDatePickerPeekViewDateChosen(linkedHashMap2);
                if (this.dateInitialized) {
                    this.dateInitialized = false;
                    recommenderItemActions = this.clickActions;
                    if (recommenderItemActions != null) {
                        recommenderItemActions.dismissPeekView();
                    }
                    datePickerActions = this.datePickerActions;
                    if (datePickerActions != null) {
                        datePickerActions.onChosenDateChanged(date);
                    }
                }
            }
        }
        if (this.dateInitialized) {
            return;
        }
        this.dateInitialized = true;
    }

    @Override // com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Date time;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        Bundle arguments = getArguments();
        if ((arguments != null ? arguments.getSerializable(CHOSEN_DATE) : null) != null) {
            Bundle arguments2 = getArguments();
            Serializable serializable = arguments2 != null ? arguments2.getSerializable(CHOSEN_DATE) : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Date");
            time = (Date) serializable;
        } else {
            time = getTime().i().getTime();
            Intrinsics.checkNotNull(time);
        }
        this.selectedDate = time;
        this.viewModel = (OldOnboardingViewModel) v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
        View viewInflate = inflater.inflate(R.layout.itinerary_calendar_popup_menu, container, false);
        setupOnboarding();
        return viewInflate;
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    @Override // com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        showLoading();
        Bundle bundle = new Bundle();
        DatePickerErrorData datePickerErrorData = getRecommenderThemer().getDatePickerErrorData();
        bundle.putString(LottieLoaderFragment.ARG_LOADING_MESSAGE, datePickerErrorData != null ? datePickerErrorData.getLoadingLabel() : null);
        bundle.putBoolean(LottieLoaderFragment.ARG_SHOW_WHITE_BACKGROUND, true);
        bundle.putInt(LottieLoaderFragment.ARG_TEXT_COLOR, R.color.hyperion_slate_900);
        LottieLoaderFragment lottieLoaderFragmentNewInstance = LottieLoaderFragment.INSTANCE.newInstance(bundle);
        this.loaderFragment = lottieLoaderFragmentNewInstance;
        if (lottieLoaderFragmentNewInstance != null) {
            getChildFragmentManager().r().b(R.id.loading_animation, lottieLoaderFragmentNewInstance).k();
        }
    }

    public final void setActions(@NotNull RecommenderItemActions clickActions, @NotNull DatePickerActions datePickerActions) {
        Intrinsics.checkNotNullParameter(clickActions, "clickActions");
        Intrinsics.checkNotNullParameter(datePickerActions, "datePickerActions");
        this.clickActions = clickActions;
        this.datePickerActions = datePickerActions;
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setClickActions(@Nullable RecommenderItemActions recommenderItemActions) {
        this.clickActions = recommenderItemActions;
    }

    public final void setDatePickerActions(@Nullable DatePickerActions datePickerActions) {
        this.datePickerActions = datePickerActions;
    }

    public final void setDatePickerAnalytics(@NotNull DatePickerAnalytics datePickerAnalytics) {
        Intrinsics.checkNotNullParameter(datePickerAnalytics, "<set-?>");
        this.datePickerAnalytics = datePickerAnalytics;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
