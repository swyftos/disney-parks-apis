package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.r0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ItinerarySubmenuPopupDialogBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.ui.peek_views.select_park.PeekViewSelectParkMainAdapter;
import com.disney.wdpro.recommender.ui.peek_views.select_park.SelectedReporter;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R0\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R0\u0010<\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u0006\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment;", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewModalFragment;", "<init>", "()V", "", "selectedParkId", "", "trackPageLoaded", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter;", "getAdapter", "()Lcom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter;", "setAdapter", "(Lcom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter;)V", "Ljava/util/Date;", "itineraryDate", "Ljava/util/Date;", "getItineraryDate", "()Ljava/util/Date;", "setItineraryDate", "(Ljava/util/Date;)V", "Lkotlin/Function1;", "clickListener", "Lkotlin/jvm/functions/Function1;", "getClickListener", "()Lkotlin/jvm/functions/Function1;", "setClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/recommender/ui/peek_views/select_park/SelectedReporter;", "selectedReporter", "getSelectedReporter", "setSelectedReporter", "Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PeekViewSelectParkFragment extends PeekViewModalFragment {

    @NotNull
    public static final String LAYOUT_ID = "layout_id";

    @NotNull
    public static final String SELECTED_DATE = "SELECTED_DATE_KEY";

    @NotNull
    public static final String SELECTED_PARK_ID = "selected_park_id";

    @NotNull
    public static final String TAG = "PeekViewSubMenu";

    @Nullable
    private PeekViewSelectParkMainAdapter adapter;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, PeekViewSelectParkFragment$binding$2.INSTANCE);

    @Nullable
    private Function1<? super String, Unit> clickListener;

    @Nullable
    private Date itineraryDate;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;

    @Nullable
    private Function1<? super SelectedReporter, Unit> selectedReporter;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PeekViewSelectParkFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment$Companion;", "", "<init>", "()V", "TAG", "", "LAYOUT_ID", "SELECTED_PARK_ID", "SELECTED_DATE", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment;", "layoutId", "", "selectedParkId", RecommenderConstants.SELECTED_DATE, "", "args", "Landroid/os/Bundle;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Landroid/os/Bundle;)Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PeekViewSelectParkFragment newInstance$default(Companion companion, Integer num, String str, Long l, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                l = null;
            }
            if ((i & 8) != 0) {
                bundle = null;
            }
            return companion.newInstance(num, str, l, bundle);
        }

        @NotNull
        public final PeekViewSelectParkFragment newInstance(@Nullable Integer layoutId, @Nullable String selectedParkId, @Nullable Long selectedDate, @Nullable Bundle args) {
            PeekViewSelectParkFragment peekViewSelectParkFragment = new PeekViewSelectParkFragment();
            if (args == null) {
                args = new Bundle();
            }
            if (layoutId != null) {
                args.putInt("layout_id", layoutId.intValue());
            }
            if (selectedParkId != null) {
                args.putString(PeekViewSelectParkFragment.SELECTED_PARK_ID, selectedParkId);
            }
            if (selectedDate != null) {
                args.putLong(PeekViewSelectParkFragment.SELECTED_DATE, selectedDate.longValue());
            }
            peekViewSelectParkFragment.setArguments(args);
            return peekViewSelectParkFragment;
        }

        private Companion() {
        }
    }

    private final ItinerarySubmenuPopupDialogBinding getBinding() {
        return (ItinerarySubmenuPopupDialogBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void trackPageLoaded(String selectedParkId) {
        r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        RecommenderEntryPoint recommenderEntryPoint = (oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue();
        if (recommenderEntryPoint == null || recommenderEntryPoint != RecommenderEntryPoint.Onboarding_ParkHopper) {
            return;
        }
        SelectParkAnalytics selectParkAnalytics = getSelectParkAnalytics();
        String simpleName = PeekViewSelectParkFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        if (selectedParkId == null) {
            selectedParkId = "";
        }
        selectParkAnalytics.trackSelectParkPeekLoaded(simpleName, selectedParkId);
    }

    @Nullable
    public final PeekViewSelectParkMainAdapter getAdapter() {
        return this.adapter;
    }

    @Nullable
    public final Function1<String, Unit> getClickListener() {
        return this.clickListener;
    }

    @Nullable
    public final Date getItineraryDate() {
        return this.itineraryDate;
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

    @Nullable
    public final Function1<SelectedReporter, Unit> getSelectedReporter() {
        return this.selectedReporter;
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

    @Override // com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        this.viewModel = (OldOnboardingViewModel) v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
        Bundle arguments = getArguments();
        return inflater.inflate(arguments != null ? arguments.getInt("layout_id") : R.layout.itinerary_submenu_popup_dialog, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment
    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.adapter = new PeekViewSelectParkMainAdapter(rVarRequireActivity, this.clickListener, this.selectedReporter);
        getBinding().lyContainer.setBackground(androidx.core.content.a.getDrawable(requireContext(), R.drawable.rounded_top_corners_white));
        getBinding().submenuContent.setItemAnimator(defaultItemAnimator);
        getBinding().submenuContent.setLayoutManager(linearLayoutManager);
        getBinding().submenuContent.setAdapter(this.adapter);
        getBinding().submenuContent.addItemDecoration(new androidx.recyclerview.widget.i(getContext(), 1));
        getBinding().popupDialogActivityTitle.setText(getThemer().getString(MerlinStringType.ParkTimeSelectNextParkCta));
        getBinding().popupDialogActivityTitle.requestFocus();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(SELECTED_PARK_ID, "") : null;
        Bundle arguments2 = getArguments();
        Date date = arguments2 != null ? new Date(arguments2.getLong(SELECTED_DATE)) : this.itineraryDate;
        PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter = this.adapter;
        if (peekViewSelectParkMainAdapter != null) {
            peekViewSelectParkMainAdapter.updateAvailableParks(date, string, false);
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSelectParkFragment.onViewCreated.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int measuredHeight = view.getMeasuredHeight();
                com.google.android.material.bottomsheet.a dialog = this.getDialog();
                com.google.android.material.bottomsheet.a aVar = dialog instanceof com.google.android.material.bottomsheet.a ? dialog : null;
                FrameLayout frameLayout = aVar != null ? (FrameLayout) aVar.findViewById(qa0.g.design_bottom_sheet) : null;
                if (frameLayout != null) {
                    BottomSheetBehavior.from(frameLayout).setPeekHeight(measuredHeight);
                    frameLayout.getParent().requestLayout();
                }
            }
        });
        trackPageLoaded(string);
    }

    public final void setAdapter(@Nullable PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter) {
        this.adapter = peekViewSelectParkMainAdapter;
    }

    public final void setClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.clickListener = function1;
    }

    public final void setItineraryDate(@Nullable Date date) {
        this.itineraryDate = date;
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
    }

    public final void setSelectedReporter(@Nullable Function1<? super SelectedReporter, Unit> function1) {
        this.selectedReporter = function1;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
