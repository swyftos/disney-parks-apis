package com.disney.wdpro.facilityui.fragments;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.databinding.FragmentFacilityTypeSelectorBinding;
import com.disney.wdpro.facilityui.fragments.finders.FacilityTypeSelector;
import com.disney.wdpro.facilityui.fragments.finders.adapters.FacilityCategoryAdapter;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.widget.LineDividerItemDecoration;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J&\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010!\u001a\u00020\u0014H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u0014H\u0002J\u0006\u0010$\u001a\u00020\u0014J\b\u0010%\u001a\u00020\u0014H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J\b\u0010'\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/FacilityTypeSelectorFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "adapter", "Lcom/disney/wdpro/facilityui/fragments/finders/adapters/FacilityCategoryAdapter;", "currentItemPos", "", "carouselItems", "", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "getCarouselItems", "()Ljava/util/List;", "setCarouselItems", "(Ljava/util/List;)V", "facilityTypeSelector", "Lcom/disney/wdpro/facilityui/fragments/finders/FacilityTypeSelector;", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentFacilityTypeSelectorBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setupUI", "setCategoryListHeight", "attachUIEvents", "dismissCategorySelector", "collapseFacilityList", "exitActivityWithHeaderAnimation", "expandFacilityList", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityTypeSelectorFragment extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final float EXPAND_OVERSHOOT_INTERPOLATOR_TENSION = 1.5f;
    public static final String FACILITY_TYPE_SELECTOR = "CurrentCategory";
    public static final String ITEMS_ARGS = "items";
    public static final int MAX_CATEGORIES_ITEMS_DISPLAY = 12;
    private FacilityCategoryAdapter adapter;
    private List<FacilityCategoryDTO> carouselItems = new ArrayList();
    private int currentItemPos;
    private FacilityTypeSelector facilityTypeSelector;
    private FragmentFacilityTypeSelectorBinding viewBinding;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/FacilityTypeSelectorFragment$Companion;", "", "<init>", "()V", "MAX_CATEGORIES_ITEMS_DISPLAY", "", "EXPAND_OVERSHOOT_INTERPOLATOR_TENSION", "", "FACILITY_TYPE_SELECTOR", "", "ITEMS_ARGS", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/FacilityTypeSelectorFragment;", "facilityTypeSelector", "Lcom/disney/wdpro/facilityui/fragments/finders/FacilityTypeSelector;", "carouselItems", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FacilityTypeSelectorFragment newInstance(FacilityTypeSelector facilityTypeSelector, ArrayList<FacilityCategoryDTO> carouselItems) {
            Intrinsics.checkNotNullParameter(facilityTypeSelector, "facilityTypeSelector");
            Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
            FacilityTypeSelectorFragment facilityTypeSelectorFragment = new FacilityTypeSelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(FacilityTypeSelectorFragment.FACILITY_TYPE_SELECTOR, facilityTypeSelector);
            bundle.putSerializable(FacilityTypeSelectorFragment.ITEMS_ARGS, carouselItems);
            facilityTypeSelectorFragment.setArguments(bundle);
            return facilityTypeSelectorFragment;
        }
    }

    private final void attachUIEvents() {
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.viewBinding;
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding2 = null;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        fragmentFacilityTypeSelectorBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityTypeSelectorFragment.attachUIEvents$lambda$2(this.f$0, view);
            }
        });
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding3 = this.viewBinding;
        if (fragmentFacilityTypeSelectorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFacilityTypeSelectorBinding2 = fragmentFacilityTypeSelectorBinding3;
        }
        fragmentFacilityTypeSelectorBinding2.filterDismissLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return FacilityTypeSelectorFragment.attachUIEvents$lambda$3(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void attachUIEvents$lambda$2(FacilityTypeSelectorFragment facilityTypeSelectorFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        facilityTypeSelectorFragment.dismissCategorySelector();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachUIEvents$lambda$3(FacilityTypeSelectorFragment facilityTypeSelectorFragment, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(motionEvent, "<unused var>");
        facilityTypeSelectorFragment.dismissCategorySelector();
        return false;
    }

    private final void collapseFacilityList() {
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(getResources().getInteger(R.integer.baymax_category_list_collapse_duration));
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.viewBinding;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        TransitionManager.beginDelayedTransition(fragmentFacilityTypeSelectorBinding.listSelectorContainer, changeBounds);
        ViewGroup.LayoutParams layoutParams = fragmentFacilityTypeSelectorBinding.listSelectorContainer.getLayoutParams();
        layoutParams.height = (int) getResources().getDimension(R.dimen.baymax_category_selector_initial_height);
        fragmentFacilityTypeSelectorBinding.listSelectorContainer.setLayoutParams(layoutParams);
    }

    private final void exitActivityWithHeaderAnimation() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.menu_bar_fade_out);
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.viewBinding;
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding2 = null;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        fragmentFacilityTypeSelectorBinding.menuBarContainer.startAnimation(animationLoadAnimation);
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding3 = this.viewBinding;
        if (fragmentFacilityTypeSelectorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFacilityTypeSelectorBinding2 = fragmentFacilityTypeSelectorBinding3;
        }
        fragmentFacilityTypeSelectorBinding2.filterDismissLayout.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.category_selector_background_fade_out));
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment.exitActivityWithHeaderAnimation.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation end) {
                FacilityTypeSelectorFragment.this.dismiss();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation repeat) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation start) {
            }
        });
    }

    private final void expandFacilityList() {
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.viewBinding;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        fragmentFacilityTypeSelectorBinding.listSelectorContainer.post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                FacilityTypeSelectorFragment.expandFacilityList$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void expandFacilityList$lambda$5(final FacilityTypeSelectorFragment facilityTypeSelectorFragment) {
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setInterpolator(new OvershootInterpolator(1.5f));
        changeBounds.setDuration(facilityTypeSelectorFragment.getResources().getInteger(R.integer.baymax_category_list_expand_duration));
        changeBounds.addListener(new Transition.TransitionListener() { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment$expandFacilityList$1$1
            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
                AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(this.this$0.getContext());
                FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.this$0.viewBinding;
                if (fragmentFacilityTypeSelectorBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    fragmentFacilityTypeSelectorBinding = null;
                }
                accessibilityUtil.sendPostForFocus(fragmentFacilityTypeSelectorBinding.closeButton);
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition) {
                Intrinsics.checkNotNullParameter(transition, "transition");
            }
        });
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = facilityTypeSelectorFragment.viewBinding;
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding2 = null;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        TransitionManager.beginDelayedTransition(fragmentFacilityTypeSelectorBinding.listSelectorContainer, changeBounds);
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding3 = facilityTypeSelectorFragment.viewBinding;
        if (fragmentFacilityTypeSelectorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding3 = null;
        }
        ViewGroup.LayoutParams layoutParams = fragmentFacilityTypeSelectorBinding3.listSelectorContainer.getLayoutParams();
        layoutParams.height = -2;
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding4 = facilityTypeSelectorFragment.viewBinding;
        if (fragmentFacilityTypeSelectorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFacilityTypeSelectorBinding2 = fragmentFacilityTypeSelectorBinding4;
        }
        fragmentFacilityTypeSelectorBinding2.listSelectorContainer.setLayoutParams(layoutParams);
    }

    private final void setCategoryListHeight() {
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.viewBinding;
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding2 = null;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = fragmentFacilityTypeSelectorBinding.facilityTypeList.getLayoutParams();
        FacilityCategoryAdapter facilityCategoryAdapter = this.adapter;
        if (facilityCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            facilityCategoryAdapter = null;
        }
        int itemCount = 12;
        if (facilityCategoryAdapter.getItemCount() <= 12) {
            FacilityCategoryAdapter facilityCategoryAdapter2 = this.adapter;
            if (facilityCategoryAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                facilityCategoryAdapter2 = null;
            }
            itemCount = facilityCategoryAdapter2.getItemCount();
        }
        layoutParams.height = itemCount * getResources().getDimensionPixelSize(R.dimen.facility_type_item_height);
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding3 = this.viewBinding;
        if (fragmentFacilityTypeSelectorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentFacilityTypeSelectorBinding2 = fragmentFacilityTypeSelectorBinding3;
        }
        fragmentFacilityTypeSelectorBinding2.facilityTypeList.setLayoutParams(layoutParams);
    }

    private final void setupUI() {
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBinding = this.viewBinding;
        FacilityCategoryAdapter facilityCategoryAdapter = null;
        if (fragmentFacilityTypeSelectorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBinding = null;
        }
        TextView textView = fragmentFacilityTypeSelectorBinding.categorySelectHeader;
        CharSequence text = textView.getText();
        textView.setContentDescription(((Object) text) + getString(com.disney.wdpro.support.R.string.accessibility_label_separator) + getString(com.disney.wdpro.support.R.string.accessibility_heading_suffix));
        fragmentFacilityTypeSelectorBinding.categorySelectHeader.setTypeface(DisneyFonts.getAvenirHeavyTypeface(getActivity()), 1);
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        int i = R.layout.facility_type_layout;
        List listEmptyList = CollectionsKt.emptyList();
        Intrinsics.checkNotNull(listEmptyList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facility.dto.FacilityCategoryDTO>");
        FacilityCategoryAdapter facilityCategoryAdapter2 = new FacilityCategoryAdapter(activity, i, TypeIntrinsics.asMutableList(listEmptyList));
        this.adapter = facilityCategoryAdapter2;
        fragmentFacilityTypeSelectorBinding.facilityTypeList.setAdapter(facilityCategoryAdapter2);
        fragmentFacilityTypeSelectorBinding.facilityTypeList.setHasFixedSize(true);
        fragmentFacilityTypeSelectorBinding.facilityTypeList.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        fragmentFacilityTypeSelectorBinding.facilityTypeList.addItemDecoration(new LineDividerItemDecoration(getActivity()));
        FacilityCategoryAdapter facilityCategoryAdapter3 = this.adapter;
        if (facilityCategoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            facilityCategoryAdapter = facilityCategoryAdapter3;
        }
        facilityCategoryAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FacilityTypeSelectorFragment.setupUI$lambda$1$lambda$0(this.f$0, ((Integer) obj).intValue());
            }
        });
        fragmentFacilityTypeSelectorBinding.facilityTypeList.scrollToPosition(this.currentItemPos);
        setCategoryListHeight();
        expandFacilityList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupUI$lambda$1$lambda$0(FacilityTypeSelectorFragment facilityTypeSelectorFragment, int i) {
        FacilityTypeSelector facilityTypeSelector = facilityTypeSelectorFragment.facilityTypeSelector;
        if (facilityTypeSelector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityTypeSelector");
            facilityTypeSelector = null;
        }
        facilityTypeSelector.onFacilityTypeSelectorSelected(facilityTypeSelectorFragment.carouselItems.get(i));
        facilityTypeSelectorFragment.dismissCategorySelector();
        return Unit.INSTANCE;
    }

    public final void dismissCategorySelector() {
        collapseFacilityList();
        exitActivityWithHeaderAnimation();
    }

    public final List<FacilityCategoryDTO> getCarouselItems() {
        return this.carouselItems;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(2, R.style.CategorySelectorDialogTheme);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return new Dialog(requireActivity(), getTheme()) { // from class: com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment.onCreateDialog.1
            @Override // android.app.Dialog
            public void onBackPressed() {
                FacilityTypeSelectorFragment.this.dismissCategorySelector();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentFacilityTypeSelectorBinding fragmentFacilityTypeSelectorBindingInflate = FragmentFacilityTypeSelectorBinding.inflate(inflater);
        this.viewBinding = fragmentFacilityTypeSelectorBindingInflate;
        if (fragmentFacilityTypeSelectorBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentFacilityTypeSelectorBindingInflate = null;
        }
        RelativeLayout root = fragmentFacilityTypeSelectorBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(FACILITY_TYPE_SELECTOR) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.finders.FacilityTypeSelector");
        this.facilityTypeSelector = (FacilityTypeSelector) serializable;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(ITEMS_ARGS) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.facility.dto.FacilityCategoryDTO>");
        this.carouselItems = TypeIntrinsics.asMutableList(serializable2);
        setupUI();
        attachUIEvents();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public final void setCarouselItems(List<FacilityCategoryDTO> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.carouselItems = list;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
