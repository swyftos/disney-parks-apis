package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.GuestPreferencesAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.PreferencesActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.ValidatePreferencesAttempt;
import com.disney.wdpro.recommender.databinding.FragmentPreferencesBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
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
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001jB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0006J\u0019\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u0006J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u00100R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010b¨\u0006k"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/PreferencesFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/PreferencesActions;", "<init>", "()V", "", "handleContinue", "updateText", "setupViewObserving", "", "title", RecommenderThemerConstants.DESCRIPTION, "", "isChecked", "", "getCardContentDescription", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/CharSequence;", "determinePartyMakeUp", "()Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCurrentPageActivate", "onCurrentPageDeactivate", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "retryPriorityExperienceSelection", "selected", "toggledHeight", "(Z)V", "toggledAccessibility", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/GuestPreferencesAnalytics;", "guestPreferencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/GuestPreferencesAnalytics;", "getGuestPreferencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/GuestPreferencesAnalytics;", "setGuestPreferencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/GuestPreferencesAnalytics;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/databinding/FragmentPreferencesBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentPreferencesBinding;", "binding", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "parkName", "Ljava/lang/String;", "", "searchDate", "J", "", RecommenderThemerConstants.PARTY_SIZE, "I", RecommenderThemerConstants.PARTY_MAKEUP, "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferencesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PreferencesFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,310:1\n1563#2:311\n1634#2,3:312\n295#2,2:315\n*S KotlinDebug\n*F\n+ 1 PreferencesFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PreferencesFragment\n*L\n283#1:311\n283#1:312,3\n137#1:315,2\n*E\n"})
public final class PreferencesFragment extends RecommenderBaseFragment implements ViewPageActions, ErrorBannerFragment.d, PreferencesActions {

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public GuestPreferencesAnalytics guestPreferencesAnalytics;

    @Nullable
    private VistaRadialLoader inlineLoader;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;
    private int partySize;
    private long searchDate;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PreferencesFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentPreferencesBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, PreferencesFragment$binding$2.INSTANCE);

    @NotNull
    private String parkName = "";

    @NotNull
    private String partyMakeup = "";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/PreferencesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/PreferencesFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PreferencesFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final PreferencesFragment newInstance(@Nullable Bundle args) {
            PreferencesFragment preferencesFragment = new PreferencesFragment();
            preferencesFragment.setArguments(args);
            return preferencesFragment;
        }

        private Companion() {
        }
    }

    private final String determinePartyMakeUp() {
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
            return "";
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
        }
        String str = (String) getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList).getSecond();
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentPreferencesBinding getBinding() {
        return (FragmentPreferencesBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final CharSequence getCardContentDescription(String title, String description, boolean isChecked) {
        return title + ", " + description + ", " + getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, isChecked ? RecommenderConstants.ON : RecommenderConstants.OFF)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleContinue() throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Boolean> r0VarAccessibilityToggle$recommender_lib_release;
        Boolean bool;
        androidx.lifecycle.r0<Boolean> r0VarHeightToggle$recommender_lib_release;
        Boolean bool2;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.h3
                public final Object invoke() {
                    return PreferencesFragment.handleContinue$lambda$0(this.a);
                }
            });
            try {
                DateTimeUtils dateTimeUtils = getDateTimeUtils();
                OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
                Long l = (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue();
                Intrinsics.checkNotNull(l);
                if (dateTimeUtils.differenceBetweenDays(new Date(l.longValue()), getDateTimeUtils().serverTodayStart()) > 0) {
                    GuestPreferencesAnalytics guestPreferencesAnalytics = getGuestPreferencesAnalytics();
                    long j = this.searchDate;
                    String str = this.parkName;
                    OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                    boolean zBooleanValue = (oldOnboardingViewModel2 == null || (r0VarHeightToggle$recommender_lib_release = oldOnboardingViewModel2.heightToggle$recommender_lib_release()) == null || (bool2 = (Boolean) r0VarHeightToggle$recommender_lib_release.getValue()) == null) ? false : bool2.booleanValue();
                    OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
                    guestPreferencesAnalytics.trackPreferencesContinue(j, str, zBooleanValue, (oldOnboardingViewModel3 == null || (r0VarAccessibilityToggle$recommender_lib_release = oldOnboardingViewModel3.accessibilityToggle$recommender_lib_release()) == null || (bool = (Boolean) r0VarAccessibilityToggle$recommender_lib_release.getValue()) == null) ? false : bool.booleanValue());
                    PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
                    if (prePlanningFragment2 != null) {
                        prePlanningFragment2.hideLoader();
                    }
                    PrePlanningFragment prePlanningFragment3 = getPrePlanningFragment();
                    if (prePlanningFragment3 != null) {
                        PrePlanningFragment.onContinuePressed$default(prePlanningFragment3, false, 1, null);
                    }
                }
                OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
                if (oldOnboardingViewModel4 != null) {
                    oldOnboardingViewModel4.priorityExperiencesSelection$recommender_lib_release(true);
                }
            } catch (Exception unused) {
                OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
                if (oldOnboardingViewModel5 != null) {
                    oldOnboardingViewModel5.priorityExperiencesSelection$recommender_lib_release(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleContinue$lambda$0(PreferencesFragment preferencesFragment) {
        preferencesFragment.getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
        preferencesFragment.getBinding().continueButton.setEnabled(false);
        preferencesFragment.getBinding().spinnerAnimationView.setVisibility(0);
        VistaRadialLoader vistaRadialLoader = preferencesFragment.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader2 = preferencesFragment.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        TextView textView = preferencesFragment.getBinding().continueLoaderText;
        RecommenderThemer recommenderThemer = preferencesFragment.getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.PreferencesSaveLoaderText;
        textView.setText(recommenderThemer.getString(merlinStringType));
        preferencesFragment.getBinding().spinnerAnimationView.setContentDescription(preferencesFragment.getRecommenderThemer().getString(merlinStringType));
        if (com.disney.wdpro.support.util.b.r(preferencesFragment.requireContext()).t()) {
            androidx.lifecycle.e0 viewLifecycleOwner = preferencesFragment.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new PreferencesFragment$handleContinue$1$1(300L, preferencesFragment, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    public static final Unit onCurrentPageActivate$lambda$0(PreferencesFragment preferencesFragment) {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str;
        String parkName;
        Object next;
        androidx.lifecycle.r0<Boolean> r0VarAccessibilityToggle$recommender_lib_release;
        Boolean bool;
        androidx.lifecycle.r0<Boolean> r0VarHeightToggle$recommender_lib_release;
        Boolean bool2;
        preferencesFragment.getBinding().continueButton.setAlpha(1.0f);
        preferencesFragment.getBinding().continueButton.setEnabled(true);
        VistaRadialLoader vistaRadialLoader = preferencesFragment.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        preferencesFragment.getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader2 = preferencesFragment.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        OldOnboardingViewModel oldOnboardingViewModel = preferencesFragment.viewModel;
        if (oldOnboardingViewModel != null && (r0VarHeightToggle$recommender_lib_release = oldOnboardingViewModel.heightToggle$recommender_lib_release()) != null && (bool2 = (Boolean) r0VarHeightToggle$recommender_lib_release.getValue()) != null) {
            preferencesFragment.getBinding().heightSwitch.setChecked(bool2.booleanValue());
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = preferencesFragment.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarAccessibilityToggle$recommender_lib_release = oldOnboardingViewModel2.accessibilityToggle$recommender_lib_release()) != null && (bool = (Boolean) r0VarAccessibilityToggle$recommender_lib_release.getValue()) != null) {
            preferencesFragment.getBinding().accessibilitySwitch.setChecked(bool.booleanValue());
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = preferencesFragment.viewModel;
        int size = 0;
        if (oldOnboardingViewModel3 != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel3.selectedParkId$recommender_lib_release()) != null && (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) != null) {
            List<ParkHeaderData> parkHeaders = preferencesFragment.getRecommenderThemer().getParkHeaders();
            if (parkHeaders != null) {
                Iterator<T> it = parkHeaders.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.contains$default(str, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
                ParkHeaderData parkHeaderData = (ParkHeaderData) next;
                if (parkHeaderData == null || (parkName = parkHeaderData.getParkName()) == null) {
                    parkName = "";
                }
            } else {
                parkName = "";
            }
            preferencesFragment.parkName = parkName;
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = preferencesFragment.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel4.guestsInParty$recommender_lib_release()) != null && (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) != null) {
            size = list.size();
        }
        preferencesFragment.partySize = size;
        preferencesFragment.partyMakeup = preferencesFragment.determinePartyMakeUp();
        com.disney.wdpro.commons.x time = preferencesFragment.getTime();
        OldOnboardingViewModel oldOnboardingViewModel5 = preferencesFragment.viewModel;
        preferencesFragment.searchDate = DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel5 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel5.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue());
        OldOnboardingViewModel oldOnboardingViewModel6 = preferencesFragment.viewModel;
        String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel6 != null ? oldOnboardingViewModel6.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
        String str2 = itineraryAnalyticsEntitlements$recommender_lib_release == null ? "" : itineraryAnalyticsEntitlements$recommender_lib_release;
        GuestPreferencesAnalytics guestPreferencesAnalytics = preferencesFragment.getGuestPreferencesAnalytics();
        String simpleName = PreferencesFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        guestPreferencesAnalytics.trackLoadingPreferences(simpleName);
        GuestPreferencesAnalytics guestPreferencesAnalytics2 = preferencesFragment.getGuestPreferencesAnalytics();
        String simpleName2 = PreferencesFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        guestPreferencesAnalytics2.trackPreferencesLoaded(simpleName2, preferencesFragment.partySize, preferencesFragment.partyMakeup, preferencesFragment.searchDate, preferencesFragment.parkName, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageDeactivate$lambda$0(PreferencesFragment preferencesFragment) {
        preferencesFragment.getBinding().getRoot().setVisibility(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorBannerRetry$lambda$0(PreferencesFragment preferencesFragment) {
        preferencesFragment.getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
        preferencesFragment.getBinding().continueButton.setEnabled(false);
        preferencesFragment.getBinding().spinnerAnimationView.setVisibility(0);
        VistaRadialLoader vistaRadialLoader = preferencesFragment.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader2 = preferencesFragment.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        preferencesFragment.getBinding().continueLoaderText.setText(preferencesFragment.getRecommenderThemer().getString(MerlinStringType.ExperiencesSaveDescription));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(PreferencesFragment preferencesFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        preferencesFragment.toggledHeight(z);
        preferencesFragment.getBinding().heightContainerCardview.setContentDescription(preferencesFragment.getCardContentDescription(preferencesFragment.getBinding().preferencesHeightTitle.getText().toString(), preferencesFragment.getBinding().preferencesHeightDescription.getText().toString(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(PreferencesFragment preferencesFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        preferencesFragment.toggledAccessibility(z);
        preferencesFragment.getBinding().accessibilityContainerCardview.setContentDescription(preferencesFragment.getCardContentDescription(preferencesFragment.getBinding().preferencesAccessibilityTitle.getText().toString(), preferencesFragment.getBinding().preferencesAccessibilityDescription.getText().toString(), z));
    }

    private final void setupViewObserving() {
        androidx.lifecycle.m0<Event<ValidatePreferencesAttempt>> validatePreferencesAttempt;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (validatePreferencesAttempt = oldOnboardingViewModel.getValidatePreferencesAttempt()) == null) {
            return;
        }
        validatePreferencesAttempt.observe(getViewLifecycleOwner(), new PreferencesFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.j3
            public final Object invoke(Object obj) {
                return PreferencesFragment.setupViewObserving$lambda$0(this.a, (Event) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$0(PreferencesFragment preferencesFragment, Event event) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Boolean> r0VarAccessibilityToggle$recommender_lib_release;
        Boolean bool;
        androidx.lifecycle.r0<Boolean> r0VarHeightToggle$recommender_lib_release;
        Boolean bool2;
        if (((ValidatePreferencesAttempt) event.peekContent()).getError() != null) {
            PrePlanningFragment prePlanningFragment = preferencesFragment.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.hideLoader();
            }
            PrePlanningFragment prePlanningFragment2 = preferencesFragment.getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                PrePlanningFragment.fadeIn$default(prePlanningFragment2, null, 1, null);
            }
            preferencesFragment.getBinding().getRoot().setVisibility(4);
        } else {
            preferencesFragment.getBinding().getRoot().setVisibility(0);
            GuestPreferencesAnalytics guestPreferencesAnalytics = preferencesFragment.getGuestPreferencesAnalytics();
            long j = preferencesFragment.searchDate;
            String str = preferencesFragment.parkName;
            OldOnboardingViewModel oldOnboardingViewModel = preferencesFragment.viewModel;
            boolean zBooleanValue = (oldOnboardingViewModel == null || (r0VarHeightToggle$recommender_lib_release = oldOnboardingViewModel.heightToggle$recommender_lib_release()) == null || (bool2 = (Boolean) r0VarHeightToggle$recommender_lib_release.getValue()) == null) ? false : bool2.booleanValue();
            OldOnboardingViewModel oldOnboardingViewModel2 = preferencesFragment.viewModel;
            guestPreferencesAnalytics.trackPreferencesContinue(j, str, zBooleanValue, (oldOnboardingViewModel2 == null || (r0VarAccessibilityToggle$recommender_lib_release = oldOnboardingViewModel2.accessibilityToggle$recommender_lib_release()) == null || (bool = (Boolean) r0VarAccessibilityToggle$recommender_lib_release.getValue()) == null) ? false : bool.booleanValue());
            PrePlanningFragment prePlanningFragment3 = preferencesFragment.getPrePlanningFragment();
            if (prePlanningFragment3 != null) {
                prePlanningFragment3.hideLoader();
            }
            PrePlanningFragment prePlanningFragment4 = preferencesFragment.getPrePlanningFragment();
            if (prePlanningFragment4 != null) {
                PrePlanningFragment.onContinuePressed$default(prePlanningFragment4, false, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void updateText() {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || !oldOnboardingViewModel.isItineraryDayOf$recommender_lib_release()) {
            getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesContinueCta));
        } else {
            getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CommonContinue));
        }
        getBinding().preferencesHeightDescription.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesHeightDescription));
        getBinding().preferencesHeightTitle.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesHeightTitle));
        getBinding().preferencesPageDescription.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesPageDescription));
        TextView textView = getBinding().preferencesPageDescription;
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.CommonAccessibilityHeading;
        textView.setContentDescription(recommenderThemer.getString(merlinStringType, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().preferencesPageDescription.getText()))));
        getBinding().preferencesPageTitle.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesPageTitle));
        getBinding().preferencesPageTitle.setContentDescription(getRecommenderThemer().getString(merlinStringType, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().preferencesPageTitle.getText()))));
        getBinding().preferencesAccessibilityDescription.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesAccessibilityDescription));
        getBinding().preferencesAccessibilityTitle.setText(getRecommenderThemer().getString(MerlinStringType.PreferencesAccessibilityTitle));
        getBinding().heightContainerCardview.setContentDescription(getCardContentDescription(getBinding().preferencesHeightTitle.getText().toString(), getBinding().preferencesHeightDescription.getText().toString(), getBinding().heightSwitch.isChecked()));
        getBinding().accessibilityContainerCardview.setContentDescription(getCardContentDescription(getBinding().preferencesAccessibilityTitle.getText().toString(), getBinding().preferencesAccessibilityDescription.getText().toString(), getBinding().accessibilitySwitch.isChecked()));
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
    public final GuestPreferencesAnalytics getGuestPreferencesAnalytics() {
        GuestPreferencesAnalytics guestPreferencesAnalytics = this.guestPreferencesAnalytics;
        if (guestPreferencesAnalytics != null) {
            return guestPreferencesAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestPreferencesAnalytics");
        return null;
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

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_preferences, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.g3
            public final Object invoke() {
                return PreferencesFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.i3
            public final Object invoke() {
                return PreferencesFragment.onCurrentPageDeactivate$lambda$0(this.a);
            }
        });
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.c3
            public final Object invoke() {
                return PreferencesFragment.onErrorBannerRetry$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader = getBinding().loader;
        this.inlineLoader = vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderPreferencesLoader", Reflection.getOrCreateKotlinClass(PreferencesFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.PARTIAL, MapsKt.emptyMap()));
        }
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.d3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                this.a.handleContinue();
            }
        });
        getBinding().heightSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.recommender.core.fragments.e3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PreferencesFragment.onViewCreated$lambda$1(this.a, compoundButton, z);
            }
        });
        getBinding().accessibilitySwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.recommender.core.fragments.f3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PreferencesFragment.onViewCreated$lambda$2(this.a, compoundButton, z);
            }
        });
        updateText();
    }

    public final void retryPriorityExperienceSelection() {
        handleContinue();
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setGuestPreferencesAnalytics(@NotNull GuestPreferencesAnalytics guestPreferencesAnalytics) {
        Intrinsics.checkNotNullParameter(guestPreferencesAnalytics, "<set-?>");
        this.guestPreferencesAnalytics = guestPreferencesAnalytics;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.PreferencesActions
    public void toggledAccessibility(boolean selected) {
        androidx.lifecycle.r0<Boolean> r0VarAccessibilityToggle$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarAccessibilityToggle$recommender_lib_release = oldOnboardingViewModel.accessibilityToggle$recommender_lib_release()) != null) {
            r0VarAccessibilityToggle$recommender_lib_release.setValue(Boolean.valueOf(selected));
        }
        if (selected) {
            getGuestPreferencesAnalytics().trackPreferencesSelectShowAccessibility();
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.PreferencesActions
    public void toggledHeight(boolean selected) {
        androidx.lifecycle.r0<Boolean> r0VarHeightToggle$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarHeightToggle$recommender_lib_release = oldOnboardingViewModel.heightToggle$recommender_lib_release()) != null) {
            r0VarHeightToggle$recommender_lib_release.setValue(Boolean.valueOf(selected));
        }
        if (selected) {
            getGuestPreferencesAnalytics().trackPreferencesSelectHeightConsiderations();
        }
    }
}
