package com.disney.wdpro.recommender.core.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.DateAndParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSelectParkFragment;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerKt;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ParkSelectorFragmentBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.ui.interfaces.ParkSelectorActions;
import com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter;
import com.disney.wdpro.recommender.ui.peek_views.select_park.PeekViewSelectParkMainAdapter;
import com.disney.wdpro.recommender.ui.peek_views.select_park.SelectedReporter;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.squareup.picasso.Callback;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010#J%\u0010%\u001a\u00020\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006j"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "hoursColor", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hoursMapper", "", "updateParkHours", "(Ljava/lang/String;Ljava/util/HashMap;)V", "showSelection", "hideSelection", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljava/util/Date;", "date", "selectedParkId", "", "updateSelectedPark", "(Ljava/util/Date;Ljava/lang/String;)Z", RecommenderConstants.SELECTED_DATE, "updateAvailableParks", "(Ljava/util/Date;Ljava/lang/String;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment;", "parkPeek", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment;", "Lcom/disney/wdpro/recommender/ui/interfaces/ParkSelectorActions;", "actions", "Lcom/disney/wdpro/recommender/ui/interfaces/ParkSelectorActions;", "getActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/ParkSelectorActions;", "setActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/ParkSelectorActions;)V", "Lcom/disney/wdpro/recommender/databinding/ParkSelectorFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ParkSelectorFragmentBinding;", "binding", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "dateAndParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "getDateAndParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "setDateAndParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "getLiveConfigurations", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,220:1\n295#2,2:221\n404#3:223\n*S KotlinDebug\n*F\n+ 1 ParkSelectorFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment\n*L\n122#1:221,2\n163#1:223\n*E\n"})
public final class ParkSelectorFragment extends RecommenderBaseFragment {

    @NotNull
    private static final String TAG_PEEK_VIEW_PARK_SELECTION = "PEEK_VIEW_PARK_SELECTION";

    @Nullable
    private ParkSelectorActions actions;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, ParkSelectorFragment$binding$2.INSTANCE);

    @Inject
    public DateAndParkAnalytics dateAndParkAnalytics;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Nullable
    private PeekViewSelectParkFragment parkPeek;

    @Inject
    public PicassoUtils picassoUtils;

    @Nullable
    private Date selectedDate;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ParkSelectorFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ParkSelectorFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment$Companion;", "", "<init>", "()V", "TAG_PEEK_VIEW_PARK_SELECTION", "", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ParkSelectorFragment newInstance() {
            return new ParkSelectorFragment();
        }

        private Companion() {
        }
    }

    private final ParkSelectorFragmentBinding getBinding() {
        return (ParkSelectorFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void hideSelection() {
        PeekViewSelectParkFragment peekViewSelectParkFragment = this.parkPeek;
        if (peekViewSelectParkFragment != null) {
            androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
            Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
            n0VarR.u(peekViewSelectParkFragment).l();
            Function2<PeekViewModalFragment, Boolean, Unit> showingReporter = peekViewSelectParkFragment.getShowingReporter();
            if (showingReporter != null) {
                showingReporter.invoke(peekViewSelectParkFragment, Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0(ParkSelectorFragment parkSelectorFragment, View view) {
        parkSelectorFragment.showSelection();
        parkSelectorFragment.getDateAndParkAnalytics().trackChangeParkCTA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(ParkSelectorFragment parkSelectorFragment, View view) {
        parkSelectorFragment.showSelection();
        parkSelectorFragment.getDateAndParkAnalytics().trackSelectAParkCTA();
    }

    private final void showSelection() {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        if (this.parkPeek != null) {
            return;
        }
        PeekViewSelectParkFragment.Companion companion = PeekViewSelectParkFragment.INSTANCE;
        Integer numValueOf = Integer.valueOf(R.layout.itinerary_submenu_popup_dialog);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        Long l = null;
        String str = (oldOnboardingViewModel == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) == null) ? null : (String) r0VarSelectedParkId$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) != null) {
            l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
        }
        PeekViewSelectParkFragment peekViewSelectParkFragmentNewInstance$default = PeekViewSelectParkFragment.Companion.newInstance$default(companion, numValueOf, str, l, null, 8, null);
        this.parkPeek = peekViewSelectParkFragmentNewInstance$default;
        if (peekViewSelectParkFragmentNewInstance$default != null) {
            peekViewSelectParkFragmentNewInstance$default.setShowingReporter(new Function2() { // from class: com.disney.wdpro.recommender.core.fragments.n2
                public final Object invoke(Object obj, Object obj2) {
                    return ParkSelectorFragment.showSelection$lambda$0(this.a, (PeekViewModalFragment) obj, ((Boolean) obj2).booleanValue());
                }
            });
        }
        PeekViewSelectParkFragment peekViewSelectParkFragment = this.parkPeek;
        if (peekViewSelectParkFragment != null) {
            peekViewSelectParkFragment.setSelectedReporter(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.o2
                public final Object invoke(Object obj) {
                    return ParkSelectorFragment.showSelection$lambda$1(this.a, (SelectedReporter) obj);
                }
            });
        }
        PeekViewSelectParkFragment peekViewSelectParkFragment2 = this.parkPeek;
        if (peekViewSelectParkFragment2 != null) {
            androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
            Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
            n0VarR.f(peekViewSelectParkFragment2, TAG_PEEK_VIEW_PARK_SELECTION).l();
            Function2<PeekViewModalFragment, Boolean, Unit> showingReporter = peekViewSelectParkFragment2.getShowingReporter();
            if (showingReporter != null) {
                showingReporter.invoke(peekViewSelectParkFragment2, Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSelection$lambda$0(ParkSelectorFragment parkSelectorFragment, PeekViewModalFragment peekViewModalFragment, boolean z) {
        Intrinsics.checkNotNullParameter(peekViewModalFragment, "<unused var>");
        if (!z) {
            parkSelectorFragment.parkPeek = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit showSelection$lambda$1(ParkSelectorFragment parkSelectorFragment, SelectedReporter selectedReporter) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(selectedReporter, "reporter");
        parkSelectorFragment.updateSelectedPark(parkSelectorFragment.selectedDate, selectedReporter.getFacilityId());
        ParkSelectorActions parkSelectorActions = parkSelectorFragment.actions;
        if (parkSelectorActions != null) {
            parkSelectorActions.updateSelectedPark(selectedReporter.getFacilityId());
        }
        parkSelectorFragment.hideSelection();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void updateAvailableParks$default(ParkSelectorFragment parkSelectorFragment, Date date, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            date = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        parkSelectorFragment.updateAvailableParks(date, str);
    }

    private final void updateParkHours(String hoursColor, HashMap<String, String> hoursMapper) {
        getBinding().parkSelected.additionalHours.setBackgroundColor(Color.parseColor(hoursColor));
        String string = requireContext().getString(R.string.accessibility_time_separator);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = hoursMapper.get(RecommenderConstants.DISPLAY_HOURS_PARK_HOURS);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        getBinding().parkSelected.parkTime.setText(str2);
        getBinding().parkSelected.parkTime.setContentDescription(StringsKt.replace$default(str2, RecommenderConstants.HYPHEN, string, false, 4, (Object) null));
        String str3 = hoursMapper.get(RecommenderConstants.DISPLAY_HOURS_EXTRA_MAGIC_HOURS);
        if (str3 == null || StringsKt.isBlank(str3)) {
            getBinding().parkSelected.additionalHours.setVisibility(8);
            getBinding().parkSelected.extraMagicHoursText.setVisibility(8);
        } else {
            getBinding().parkSelected.additionalHours.setVisibility(0);
            getBinding().parkSelected.extraMagicHoursText.setVisibility(0);
            RecommenderThemer recommenderThemer = getRecommenderThemer();
            MerlinStringType merlinStringType = MerlinStringType.ParkTimeExtraMagicHoursDescription;
            String str4 = hoursMapper.get(RecommenderConstants.DISPLAY_HOURS_EXTRA_MAGIC_HOURS);
            Intrinsics.checkNotNull(str4);
            String string2 = recommenderThemer.getString(merlinStringType, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.FORMATTED_HOURS_DESCRIPTION, str4)));
            getBinding().parkSelected.extraMagicHoursText.setText(string2);
            getBinding().parkSelected.extraMagicHoursText.setContentDescription(StringsKt.replace$default(string2, RecommenderConstants.HYPHEN, string, false, 4, (Object) null));
        }
        getBinding().parkSelected.parkHopperHoursText.setVisibility(8);
    }

    @Nullable
    public final ParkSelectorActions getActions() {
        return this.actions;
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
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @Nullable
    public final Date getSelectedDate() {
        return this.selectedDate;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        String string = getRecommenderThemer().getString(MerlinStringType.ParkSelectorSelectPark);
        getBinding().parkNotSelected.nextParkLabel.setText(string);
        getBinding().parkNotSelected.nextParkLabel.setContentDescription(RecommenderThemerKt.withAccessibilityButton(string, getRecommenderThemer()));
        getBinding().parkNotSelected.nextParkIcon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.SelectParkNextParkIcon));
        String string2 = getRecommenderThemer().getString(MerlinStringType.ParkTimeChangeParkCta);
        getBinding().parkSelected.changeParkCta.setText(string2);
        getBinding().parkSelected.changeParkCta.setContentDescription(RecommenderThemerKt.withAccessibilityButton(string2, getRecommenderThemer()));
        getBinding().parkSelected.changeParkCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParkSelectorFragment.onActivityCreated$lambda$0(this.a, view);
            }
        });
        getBinding().parkNotSelected.selectNextParkCardview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.q2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParkSelectorFragment.onActivityCreated$lambda$1(this.a, view);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.park_selector_fragment, container, false);
        getRecommenderThemer().refreshDocuments();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(activity, getViewModelFactory()).a(OldOnboardingViewModel.class);
        }
        return viewInflate;
    }

    public void onResume() {
        getBinding().parkSelected.changeParkCta.requestFocus();
        super/*com.disney.wdpro.commons.f*/.onResume();
    }

    public final void setActions(@Nullable ParkSelectorActions parkSelectorActions) {
        this.actions = parkSelectorActions;
    }

    public final void setDateAndParkAnalytics(@NotNull DateAndParkAnalytics dateAndParkAnalytics) {
        Intrinsics.checkNotNullParameter(dateAndParkAnalytics, "<set-?>");
        this.dateAndParkAnalytics = dateAndParkAnalytics;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setLiveConfigurations(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "<set-?>");
        this.liveConfigurations = liveConfigurations;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setSelectedDate(@Nullable Date date) {
        this.selectedDate = date;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void updateAvailableParks(@Nullable Date selectedDate, @Nullable String selectedParkId) {
        PeekViewSelectParkMainAdapter adapter;
        this.selectedDate = selectedDate;
        PeekViewSelectParkFragment peekViewSelectParkFragment = this.parkPeek;
        if (peekViewSelectParkFragment == null || (adapter = peekViewSelectParkFragment.getAdapter()) == null) {
            return;
        }
        adapter.updateAvailableParks(selectedDate, selectedParkId, true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean updateSelectedPark(@Nullable Date date, @Nullable String selectedParkId) throws NoWhenBranchMatchedException {
        ParkHeaderData parkHeaderData;
        Object next;
        if (selectedParkId != null) {
            if (date == null) {
                date = getTime().w();
            }
            Date date2 = date;
            this.selectedDate = date2;
            FacilityManager facilityManager = getFacilityManager();
            Intrinsics.checkNotNull(date2);
            List<Schedule> parkHours = facilityManager.getParkHours(date2);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ParkTimeData.TIME_DISPLAY_FORMAT, getTime().r());
            simpleDateFormat.setTimeZone(getTime().F());
            List<ParkHeaderData> parkHeaders = getRecommenderThemer().getParkHeaders();
            if (parkHeaders != null) {
                Iterator<T> it = parkHeaders.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.contains$default(selectedParkId, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
                parkHeaderData = (ParkHeaderData) next;
            } else {
                parkHeaderData = null;
            }
            if (parkHeaderData != null) {
                HashMap<String, String> map = new HashMap<>();
                String strEnsureFacilityIdFormatThemePark = StringUtils.ensureFacilityIdFormatThemePark(parkHeaderData.getFacilityId());
                SelectParkAdapter.Companion companion = SelectParkAdapter.Companion;
                companion.updateParkHours(parkHours, strEnsureFacilityIdFormatThemePark, simpleDateFormat, map, Schedule.ScheduleType.OPERATING, RecommenderConstants.DISPLAY_HOURS_PARK_HOURS, getRecommenderThemer(), getLiveConfigurations(), date2, getTime());
                companion.updateParkHours(parkHours, strEnsureFacilityIdFormatThemePark, simpleDateFormat, map, Schedule.ScheduleType.EXTRA_MAGIC_HOURS, RecommenderConstants.DISPLAY_HOURS_EXTRA_MAGIC_HOURS, getRecommenderThemer(), getLiveConfigurations(), date2, getTime());
                getBinding().parkNotSelected.selectNextParkCardview.setVisibility(8);
                getBinding().parkSelected.selectParkContainer.setVisibility(0);
                getBinding().parkSelected.parkImage.setVisibility(0);
                PicassoUtils picassoUtils = getPicassoUtils();
                String imageUrl = getRecommenderThemer().getImageUrl(parkHeaderData.getLocationIcon());
                ImageView imageView = getBinding().parkSelected.parkImage;
                Intrinsics.checkNotNullExpressionValue(imageView, "parkImage");
                picassoUtils.loadCircularImage(imageUrl, imageView, (Callback) null);
                getBinding().parkSelected.parkName.setText(parkHeaderData.getParkName());
                updateParkHours(parkHeaderData.getHoursColor(), map);
                return true;
            }
        }
        getBinding().parkNotSelected.selectNextParkCardview.setVisibility(0);
        getBinding().parkSelected.selectParkContainer.setVisibility(4);
        return false;
    }
}
