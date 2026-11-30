package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.SwapExperienceAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesActions;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesContainerActions;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ItinerarySubmenuSwapExperiencesPopupDialogBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.widget.AlternateItineraryItemsCarousel;
import com.disney.wdpro.recommender.ui.widget.CarouselPageIndicator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0001qB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010)\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J%\u0010.\u001a\u00020\u00072\u0016\u0010-\u001a\u0012\u0012\u0004\u0012\u00020!0+j\b\u0012\u0004\u0012\u00020!`,¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0014¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0007¢\u0006\u0004\b6\u0010\u0004R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0016\u0010 \u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010YR\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010ZR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010[R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010TR\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/SwapExperiencesModalFragment;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesContainerActions;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "loaderMessage", "showLoading", "(Ljava/lang/String;)V", "", "currentPage", "updateCounter", "(I)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY, "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "swapExperiencesActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickRecommenderItemActions", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "setupSwapExperiences", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "items", "displayAlternateItineraryItems", "(Ljava/util/ArrayList;)V", "headerMessage", "detailsMessage", "displayFailureMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "imageOrderString", "()Ljava/lang/String;", "inject", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "swapExperienceAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "getSwapExperienceAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "setSwapExperienceAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;)V", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "setBus", "(Lcom/squareup/otto/StickyEventBus;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "setViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "clickActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getClickActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "setClickActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarousel;", "experiencesCarousel", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarousel;", "Landroid/widget/TextView;", "swapCounter", "Landroid/widget/TextView;", "Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "swapCarouselPageIndicator", "Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "itineraryItemsSize", "I", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "loaderFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuSwapExperiencesPopupDialogBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuSwapExperiencesPopupDialogBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SwapExperiencesModalFragment extends com.google.android.material.bottomsheet.b implements SwapExperiencesContainerActions {

    @NotNull
    public static final String LAYOUT_ID = "layout_id";

    @NotNull
    public static final String TAG = "SwapExperiencesModal";

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, SwapExperiencesModalFragment$binding$2.INSTANCE);

    @Inject
    public StickyEventBus bus;

    @Nullable
    private RecommenderItemActions clickActions;
    private RecommenderItemActions clickRecommenderItemActions;
    private int currentPage;

    @Nullable
    private AlternateItineraryItemsCarousel experiencesCarousel;
    private ItineraryActions itineraryActions;
    private String itineraryId;
    private int itineraryItemsSize;

    @Nullable
    private LottieLoaderFragment loaderFragment;

    @Inject
    public RecommenderThemer recommenderThemer;
    private UIRecommenderItem selectedItem;

    @Nullable
    private CarouselPageIndicator swapCarouselPageIndicator;

    @Nullable
    private TextView swapCounter;

    @Inject
    public SwapExperienceAnalytics swapExperienceAnalytics;
    private SwapExperiencesActions swapExperiencesActions;

    @Nullable
    private OldOnboardingViewModel viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(SwapExperiencesModalFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuSwapExperiencesPopupDialogBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/peekviews/SwapExperiencesModalFragment$Companion;", "", "<init>", "()V", "TAG", "", "LAYOUT_ID", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/SwapExperiencesModalFragment;", "layoutId", "", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SwapExperiencesModalFragment newInstance$default(Companion companion, int i, Bundle bundle, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                bundle = null;
            }
            return companion.newInstance(i, bundle);
        }

        @NotNull
        public final SwapExperiencesModalFragment newInstance(int layoutId, @Nullable Bundle args) {
            SwapExperiencesModalFragment swapExperiencesModalFragment = new SwapExperiencesModalFragment();
            if (args == null) {
                args = new Bundle();
            }
            args.putInt("layout_id", layoutId);
            swapExperiencesModalFragment.setArguments(args);
            return swapExperiencesModalFragment;
        }

        private Companion() {
        }
    }

    private final ItinerarySubmenuSwapExperiencesPopupDialogBinding getBinding() {
        return (ItinerarySubmenuSwapExperiencesPopupDialogBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(SwapExperiencesModalFragment swapExperiencesModalFragment, View view) {
        String str = swapExperiencesModalFragment.itineraryId;
        UIRecommenderItem uIRecommenderItem = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY);
            str = null;
        }
        Pair pair = TuplesKt.to(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, str);
        UIRecommenderItem uIRecommenderItem2 = swapExperiencesModalFragment.selectedItem;
        if (uIRecommenderItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            uIRecommenderItem2 = null;
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{pair, TuplesKt.to(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY, uIRecommenderItem2)});
        SwapExperienceAnalytics swapExperienceAnalytics = swapExperiencesModalFragment.getSwapExperienceAnalytics();
        UIRecommenderItem uIRecommenderItem3 = swapExperiencesModalFragment.selectedItem;
        if (uIRecommenderItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
        } else {
            uIRecommenderItem = uIRecommenderItem3;
        }
        swapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperienceFailResponse("ChangeExp_FailTryAgain", uIRecommenderItem);
        RecommenderItemActions recommenderItemActions = swapExperiencesModalFragment.clickActions;
        if (recommenderItemActions != null) {
            recommenderItemActions.displaySwapExperienceDialog(mapHashMapOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(SwapExperiencesModalFragment swapExperiencesModalFragment, View view) {
        SwapExperienceAnalytics swapExperienceAnalytics = swapExperiencesModalFragment.getSwapExperienceAnalytics();
        UIRecommenderItem uIRecommenderItem = swapExperiencesModalFragment.selectedItem;
        if (uIRecommenderItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            uIRecommenderItem = null;
        }
        swapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperienceFailResponse("ChangeExp_FailGoBack", uIRecommenderItem);
        swapExperiencesModalFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(SwapExperiencesModalFragment swapExperiencesModalFragment) {
        Window window;
        View decorView;
        Dialog dialog = swapExperiencesModalFragment.getDialog();
        View viewFindViewById = (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewById(qa0.g.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setFocusable(true);
            viewFindViewById.setImportantForAccessibility(1);
            com.disney.wdpro.support.util.b.C(viewFindViewById, new String[]{swapExperiencesModalFragment.getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, swapExperiencesModalFragment.getRecommenderThemer().getString(MerlinStringType.CommonClose))))});
        }
    }

    public final void displayAlternateItineraryItems(@NotNull ArrayList<UIRecommenderItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
        if (lottieLoaderFragment != null) {
            lottieLoaderFragment.hideLoading();
        }
        getBinding().checkAvailabilityContainer.setVisibility(4);
        getBinding().failureContainer.setVisibility(8);
        getBinding().swapExperiencesCounter.setVisibility(0);
        this.itineraryItemsSize = items.size();
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().swapExperiencesHeaderTitle.getText().toString()), TuplesKt.to(RecommenderThemerConstants.COUNT, String.valueOf(this.itineraryItemsSize))});
        TextView textView = getBinding().swapExperiencesHeaderTitle;
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.SwapExperienceAccessibilityHeader;
        textView.setContentDescription(recommenderThemer.getString(merlinStringType, mapMapOf));
        getBinding().swapExperiencesCarousel.populateCarousel(items);
        updateCounter(1);
        getBinding().swapExperiencesHeaderContainer.setVisibility(0);
        getBinding().swapExperiencesCarousel.setVisibility(0);
        getBinding().swapExperiencesHeaderTitle.requestFocus();
        getBinding().swapExperiencesHeaderTitle.sendAccessibilityEvent(8);
        getBinding().swapExperiencesDetailsContainer.setContentDescription(getRecommenderThemer().getString(merlinStringType, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().swapExperiencesDetails.getText().toString()), TuplesKt.to(RecommenderThemerConstants.COUNT, String.valueOf(this.itineraryItemsSize))})));
    }

    public final void displayFailureMessage(@NotNull String headerMessage, @NotNull String detailsMessage) {
        Intrinsics.checkNotNullParameter(headerMessage, "headerMessage");
        Intrinsics.checkNotNullParameter(detailsMessage, "detailsMessage");
        SwapExperienceAnalytics swapExperienceAnalytics = getSwapExperienceAnalytics();
        UIRecommenderItem uIRecommenderItem = this.selectedItem;
        if (uIRecommenderItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
            uIRecommenderItem = null;
        }
        swapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperienceFail(uIRecommenderItem);
        LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
        if (lottieLoaderFragment != null) {
            lottieLoaderFragment.hideLoading();
        }
        getBinding().checkAvailabilityContainer.setVisibility(4);
        getBinding().swapExperiencesHeaderContainer.setVisibility(4);
        getBinding().swapExperiencesCarousel.setVisibility(4);
        getBinding().failureHeader.setText(headerMessage);
        getBinding().failureDetails.setText(detailsMessage);
        com.disney.wdpro.support.util.b.C(getBinding().failureHeaderContainer, new String[]{headerMessage, detailsMessage});
        getBinding().failureContainer.setVisibility(0);
    }

    @NotNull
    public final StickyEventBus getBus() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @Nullable
    public final RecommenderItemActions getClickActions() {
        return this.clickActions;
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
    public final SwapExperienceAnalytics getSwapExperienceAnalytics() {
        SwapExperienceAnalytics swapExperienceAnalytics = this.swapExperienceAnalytics;
        if (swapExperienceAnalytics != null) {
            return swapExperienceAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swapExperienceAnalytics");
        return null;
    }

    @Nullable
    public final OldOnboardingViewModel getViewModel() {
        return this.viewModel;
    }

    @NotNull
    public final String imageOrderString() {
        return this.currentPage + RecommenderConstants.COLON + this.itineraryItemsSize;
    }

    public final void inject() {
        com.disney.wdpro.commons.di.b application;
        r activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        if (application instanceof dagger.android.h) {
            dagger.android.support.a.b(this);
        } else if (application instanceof com.disney.wdpro.commons.di.b) {
            StickyEventBus stickyEventBus = application.A().getStickyEventBus();
            Intrinsics.checkNotNullExpressionValue(stickyEventBus, "getStickyEventBus(...)");
            setBus(stickyEventBus);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        setStyle(0, R.style.PeekViewDialogTheme);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        Bundle arguments = getArguments();
        return inflater.inflate(arguments != null ? arguments.getInt("layout_id") : R.layout.itinerary_submenu_swap_experiences_popup_dialog, container, false);
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RecommenderItemActions recommenderItemActions = this.clickRecommenderItemActions;
        if (recommenderItemActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickRecommenderItemActions");
            recommenderItemActions = null;
        }
        recommenderItemActions.swapExperiencesDestroyed();
        super/*androidx.fragment.app.l*/.onDismiss(dialog);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.google.android.material.bottomsheet.a dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetBehavior bottomSheetBehaviorI = dialog.i();
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorI, "getBehavior(...)");
        bottomSheetBehaviorI.setPeekHeight(getResources().getDisplayMetrics().heightPixels);
        com.google.android.material.bottomsheet.a dialog2 = getDialog();
        Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        dialog2.m(true);
        Bundle bundle = new Bundle();
        bundle.putString(LottieLoaderFragment.ARG_LOADING_MESSAGE, getRecommenderThemer().getString(MerlinStringType.SwapExperienceTransitionDescription));
        bundle.putBoolean(LottieLoaderFragment.ARG_SHOW_WHITE_BACKGROUND, false);
        LottieLoaderFragment lottieLoaderFragmentNewInstance = LottieLoaderFragment.INSTANCE.newInstance(bundle);
        this.loaderFragment = lottieLoaderFragmentNewInstance;
        ItineraryActions itineraryActions = null;
        if (lottieLoaderFragmentNewInstance != null) {
            SwapExperienceAnalytics swapExperienceAnalytics = getSwapExperienceAnalytics();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            UIRecommenderItem uIRecommenderItem = this.selectedItem;
            if (uIRecommenderItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException(RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
                uIRecommenderItem = null;
            }
            swapExperienceAnalytics.trackItineraryLoadingSwapExperiencesScreen(simpleName, uIRecommenderItem);
            getChildFragmentManager().r().b(R.id.swap_loader, lottieLoaderFragmentNewInstance).k();
        }
        getBinding().swapExperiencesHeaderTitle.setText(getRecommenderThemer().getString(MerlinStringType.SwapExperienceScreenTitle));
        getBinding().swapExperiencesDetails.setText(getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapDescription));
        getBinding().tryAgainButton.setText(getRecommenderThemer().getString(MerlinStringType.SwapExperienceTryAgainCta));
        getBinding().goBackButton.setText(getRecommenderThemer().getString(MerlinStringType.SwapExperienceGoBackCta));
        getBinding().swapExperiencesHeaderTitle.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().swapExperiencesHeaderTitle.getText().toString()))));
        getBinding().tryAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SwapExperiencesModalFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
        getBinding().goBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SwapExperiencesModalFragment.onViewCreated$lambda$2(this.a, view2);
            }
        });
        AlternateItineraryItemsCarousel alternateItineraryItemsCarouselFindViewById = view.findViewById(R.id.swap_experiences_carousel);
        this.experiencesCarousel = alternateItineraryItemsCarouselFindViewById;
        this.swapCarouselPageIndicator = alternateItineraryItemsCarouselFindViewById != null ? alternateItineraryItemsCarouselFindViewById.getIndicator() : null;
        this.swapCounter = (TextView) view.findViewById(R.id.swap_experiences_counter);
        AlternateItineraryItemsCarousel alternateItineraryItemsCarousel = this.experiencesCarousel;
        if (alternateItineraryItemsCarousel != null) {
            SwapExperiencesActions swapExperiencesActions = this.swapExperiencesActions;
            if (swapExperiencesActions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("swapExperiencesActions");
                swapExperiencesActions = null;
            }
            RecommenderItemActions recommenderItemActions = this.clickRecommenderItemActions;
            if (recommenderItemActions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clickRecommenderItemActions");
                recommenderItemActions = null;
            }
            ItineraryActions itineraryActions2 = this.itineraryActions;
            if (itineraryActions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itineraryActions");
            } else {
                itineraryActions = itineraryActions2;
            }
            alternateItineraryItemsCarousel.setup(swapExperiencesActions, recommenderItemActions, this, itineraryActions);
        }
        getBinding().swapExperiencesHeaderContainer.setVisibility(4);
        getBinding().swapExperiencesCarousel.setVisibility(4);
        getBinding().checkAvailabilityContainer.setVisibility(0);
        getBinding().failureContainer.setVisibility(4);
        View view2 = getView();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.l
                @Override // java.lang.Runnable
                public final void run() {
                    SwapExperiencesModalFragment.onViewCreated$lambda$3(this.a);
                }
            });
        }
        ItinerarySubmenuSwapExperiencesPopupDialogBinding binding = getBinding();
        binding.swapExperiencesDetailsContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                view3.requestFocus();
            }
        });
        binding.swapExperiencesHeaderTitle.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.peekviews.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                view3.requestFocus();
            }
        });
    }

    public final void setBus(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public final void setClickActions(@Nullable RecommenderItemActions recommenderItemActions) {
        this.clickActions = recommenderItemActions;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setSwapExperienceAnalytics(@NotNull SwapExperienceAnalytics swapExperienceAnalytics) {
        Intrinsics.checkNotNullParameter(swapExperienceAnalytics, "<set-?>");
        this.swapExperienceAnalytics = swapExperienceAnalytics;
    }

    public final void setViewModel(@Nullable OldOnboardingViewModel oldOnboardingViewModel) {
        this.viewModel = oldOnboardingViewModel;
    }

    public final void setupSwapExperiences(@NotNull String itineraryId, @NotNull UIRecommenderItem selectedItem, @NotNull SwapExperiencesActions swapExperiencesActions, @NotNull RecommenderItemActions clickRecommenderItemActions, @NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(itineraryId, RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY);
        Intrinsics.checkNotNullParameter(selectedItem, RecommenderConstants.SWAP_EXPERIENCE_DETAIL_SELECTED_ITEM_KEY);
        Intrinsics.checkNotNullParameter(swapExperiencesActions, "swapExperiencesActions");
        Intrinsics.checkNotNullParameter(clickRecommenderItemActions, "clickRecommenderItemActions");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.itineraryId = itineraryId;
        this.selectedItem = selectedItem;
        this.swapExperiencesActions = swapExperiencesActions;
        this.clickRecommenderItemActions = clickRecommenderItemActions;
        this.itineraryActions = itineraryActions;
    }

    public final void showLoading(@NotNull String loaderMessage) {
        Intrinsics.checkNotNullParameter(loaderMessage, "loaderMessage");
        getBinding().swapExperiencesHeaderContainer.setVisibility(4);
        getBinding().swapExperiencesCarousel.setVisibility(4);
        getBinding().checkAvailabilityContainer.setVisibility(0);
        getBinding().failureContainer.setVisibility(4);
        LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
        if (lottieLoaderFragment != null) {
            LottieLoaderFragment.showLoading$default(lottieLoaderFragment, loaderMessage, false, 2, null);
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.SwapExperiencesContainerActions
    public void updateCounter(int currentPage) {
        this.currentPage = currentPage;
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.START, String.valueOf(currentPage)), TuplesKt.to(RecommenderThemerConstants.TOTAL, String.valueOf(this.itineraryItemsSize))});
        TextView textView = this.swapCounter;
        if (textView != null) {
            textView.setText(getRecommenderThemer().getString(MerlinStringType.SwapExperienceSwapIndexDescription, mapMapOf));
        }
        List items = getBinding().swapExperiencesCarousel.getItineraryItemsOptionsAdapter().getItems();
        if (items.isEmpty()) {
            return;
        }
        Object obj = items.get(currentPage - 1);
        UIRecommenderItem uIRecommenderItem = obj instanceof UIRecommenderItem ? (UIRecommenderItem) obj : null;
        if (uIRecommenderItem != null) {
            getSwapExperienceAnalytics().trackItinerarySwapExperienceChangeExperienceSwipe(currentPage, this.itineraryItemsSize, uIRecommenderItem);
        }
    }
}
