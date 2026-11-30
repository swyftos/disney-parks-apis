package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.databinding.FragmentSelfEncodeHalfStackBinding;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.InsterstitialModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.InsterstitialStateModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.InterstitialImageModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.InterstitialStatesModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseFragment;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeStates;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 I2\u00020\u0001:\u0001IB\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u001a\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0015J\u0017\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b0\u00101J+\u00107\u001a\u0002062\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u0001042\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010:R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010;R\u0016\u0010<\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010@R\u0016\u0010B\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010C\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u0010F\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010G\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010DR\u0016\u0010H\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010D¨\u0006J"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeHalfStackFragment;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseFragment;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", MMEConstants.ML_MODEL, "", "mediaImageUrl", "bandType", "Lkotlin/Function0;", "", "onDismissCallback", "onClickCallback", "onClickLinkedCallback", "onCloseHalfStack", "onAssignMBToAGuest", "onClickScanMBToUnlockDoor", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentSelfEncodeHalfStackBinding;", "modelConfig", "(Lcom/disney/wdpro/eservices_ui/databinding/FragmentSelfEncodeHalfStackBinding;)V", "startAnimationByType", "()V", "configAnimations", "Landroid/view/animation/Animation;", "background", "card", "animateCard", "(Landroid/view/animation/Animation;Landroid/view/animation/Animation;)V", "animateToExpanded", "animateToDown", "animateToCollapsed", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Linked;", "state", "onLinkedSuccess", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Linked;)V", "loadObservers", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "handleState", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "factory", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/InsterstitialModel;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function0;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentSelfEncodeHalfStackBinding;", "Landroidx/constraintlayout/widget/c;", "collapsedConstraint", "Landroidx/constraintlayout/widget/c;", "expandedConstraint", "downConstraint", "slideIn", "Landroid/view/animation/Animation;", "fadeIn", "fadeOut", "slideOut", "close", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfEncodeHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeHalfStackFragment.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeHalfStackFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,232:1\n1#2:233\n13826#3,2:234\n*S KotlinDebug\n*F\n+ 1 SelfEncodeHalfStackFragment.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeHalfStackFragment\n*L\n159#1:234,2\n*E\n"})
public final class SelfEncodeHalfStackFragment extends SelfEncodeBaseFragment {

    @NotNull
    public static final String WILDCARD_NAME = "{guest_name}";

    @Nullable
    private final String bandType;
    private FragmentSelfEncodeHalfStackBinding binding;
    private Animation close;
    private androidx.constraintlayout.widget.c collapsedConstraint;
    private androidx.constraintlayout.widget.c downConstraint;
    private androidx.constraintlayout.widget.c expandedConstraint;
    private Animation fadeIn;
    private Animation fadeOut;

    @Nullable
    private final String mediaImageUrl;

    @NotNull
    private final InsterstitialModel model;

    @NotNull
    private final Function0<Unit> onAssignMBToAGuest;

    @NotNull
    private final Function0<Unit> onClickCallback;

    @NotNull
    private final Function0<Unit> onClickLinkedCallback;

    @NotNull
    private final Function0<Unit> onClickScanMBToUnlockDoor;

    @NotNull
    private final Function0<Unit> onCloseHalfStack;

    @NotNull
    private final Function0<Unit> onDismissCallback;
    private Animation slideIn;
    private Animation slideOut;

    public SelfEncodeHalfStackFragment(@NotNull InsterstitialModel insterstitialModel, @Nullable String str, @Nullable String str2, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3, @NotNull Function0<Unit> function4, @NotNull Function0<Unit> function5) {
        Intrinsics.checkNotNullParameter(insterstitialModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(function0, "onDismissCallback");
        Intrinsics.checkNotNullParameter(function1, "onClickCallback");
        Intrinsics.checkNotNullParameter(function2, "onClickLinkedCallback");
        Intrinsics.checkNotNullParameter(function3, "onCloseHalfStack");
        Intrinsics.checkNotNullParameter(function4, "onAssignMBToAGuest");
        Intrinsics.checkNotNullParameter(function5, "onClickScanMBToUnlockDoor");
        this.model = insterstitialModel;
        this.mediaImageUrl = str;
        this.bandType = str2;
        this.onDismissCallback = function0;
        this.onClickCallback = function1;
        this.onClickLinkedCallback = function2;
        this.onCloseHalfStack = function3;
        this.onAssignMBToAGuest = function4;
        this.onClickScanMBToUnlockDoor = function5;
    }

    private final void animateCard(Animation background, Animation card) {
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding = this.binding;
        if (fragmentSelfEncodeHalfStackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSelfEncodeHalfStackBinding = null;
        }
        if (background != null) {
            fragmentSelfEncodeHalfStackBinding.selfLinkContent.startAnimation(background);
        }
        int[] referencedIds = fragmentSelfEncodeHalfStackBinding.selfLinkGroupCard.getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "getReferencedIds(...)");
        for (int i : referencedIds) {
            fragmentSelfEncodeHalfStackBinding.getRoot().findViewById(i).startAnimation(card);
        }
    }

    private final void animateToCollapsed() {
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding = this.binding;
        androidx.constraintlayout.widget.c cVar = null;
        if (fragmentSelfEncodeHalfStackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSelfEncodeHalfStackBinding = null;
        }
        androidx.transition.s.a(fragmentSelfEncodeHalfStackBinding.getRoot());
        androidx.constraintlayout.widget.c cVar2 = this.collapsedConstraint;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsedConstraint");
        } else {
            cVar = cVar2;
        }
        cVar.i(fragmentSelfEncodeHalfStackBinding.getRoot());
    }

    private final void animateToDown() {
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding = this.binding;
        androidx.constraintlayout.widget.c cVar = null;
        if (fragmentSelfEncodeHalfStackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSelfEncodeHalfStackBinding = null;
        }
        androidx.transition.s.a(fragmentSelfEncodeHalfStackBinding.getRoot());
        androidx.constraintlayout.widget.c cVar2 = this.downConstraint;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downConstraint");
        } else {
            cVar = cVar2;
        }
        cVar.i(fragmentSelfEncodeHalfStackBinding.getRoot());
    }

    private final void animateToExpanded() {
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding = this.binding;
        androidx.constraintlayout.widget.c cVar = null;
        if (fragmentSelfEncodeHalfStackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSelfEncodeHalfStackBinding = null;
        }
        androidx.transition.s.a(fragmentSelfEncodeHalfStackBinding.getRoot());
        androidx.constraintlayout.widget.c cVar2 = this.expandedConstraint;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandedConstraint");
        } else {
            cVar = cVar2;
        }
        cVar.i(fragmentSelfEncodeHalfStackBinding.getRoot());
    }

    private final void configAnimations() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.self_encode_link_in);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
        this.slideIn = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(requireContext(), R.anim.fade_in);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation2, "loadAnimation(...)");
        this.fadeIn = animationLoadAnimation2;
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(requireContext(), R.anim.fade_out);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation3, "loadAnimation(...)");
        this.fadeOut = animationLoadAnimation3;
        Animation animationLoadAnimation4 = AnimationUtils.loadAnimation(requireContext(), R.anim.self_encode_link_out);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation4, "loadAnimation(...)");
        this.slideOut = animationLoadAnimation4;
        Animation animationLoadAnimation5 = AnimationUtils.loadAnimation(requireContext(), R.anim.self_encode_close_no_fade);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation5, "loadAnimation(...)");
        this.close = animationLoadAnimation5;
        Animation animation = this.fadeOut;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeOut");
            animation = null;
        }
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeHalfStackFragment.configAnimations.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
                if (SelfEncodeHalfStackFragment.this.isAdded()) {
                    SelfEncodeHalfStackFragment.this.getParentFragmentManager().i1();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
            }
        });
    }

    private final void handleState(SelfEncodeViewModel.State state) {
        if (state instanceof SelfEncodeViewModel.State.Linked) {
            onLinkedSuccess((SelfEncodeViewModel.State.Linked) state);
        }
    }

    private final void loadObservers() {
        ((SelfEncodeViewModel) getViewModel()).getSelfEncodeStatesLiveData().removeObservers(this);
        ((SelfEncodeViewModel) getViewModel()).getSelfEncodeStatesLiveData().observe(this, new SelfEncodeHalfStackFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.c0
            public final Object invoke(Object obj) {
                return SelfEncodeHalfStackFragment.loadObservers$lambda$0(this.a, (SelfEncodeViewModel.State) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(SelfEncodeHalfStackFragment selfEncodeHalfStackFragment, SelfEncodeViewModel.State state) {
        Intrinsics.checkNotNull(state);
        selfEncodeHalfStackFragment.handleState(state);
        return Unit.INSTANCE;
    }

    private final void modelConfig(FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding) {
        InsterstitialStateModel unlinkedBand;
        String url;
        InsterstitialModel insterstitialModel = this.model;
        TextView textView = fragmentSelfEncodeHalfStackBinding.selfLinkClose;
        textView.setText(insterstitialModel.getCloseButtonTitle());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeHalfStackFragment.modelConfig$lambda$0$0$0(this.a, view);
            }
        });
        fragmentSelfEncodeHalfStackBinding.selfLinkAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeHalfStackFragment.modelConfig$lambda$0$1(this.a, view);
            }
        });
        if (this.mediaImageUrl != null) {
            com.bumptech.glide.b.t(requireContext()).l(this.mediaImageUrl).Y(R.drawable.magic_band_default_image).O0(ih.d.h()).z0(fragmentSelfEncodeHalfStackBinding.selfLinkMbImage);
        }
        InterstitialImageModel avatarDefaultImage = insterstitialModel.getAvatarDefaultImage();
        if (avatarDefaultImage != null && (url = avatarDefaultImage.getUrl()) != null) {
            com.bumptech.glide.b.t(requireContext()).l(url).Y(R.drawable.default_avatar).O0(ih.d.h()).z0(fragmentSelfEncodeHalfStackBinding.selfLinkAvatarImage);
        }
        InterstitialStatesModel interstitialStates = insterstitialModel.getInterstitialStates();
        if (interstitialStates == null || (unlinkedBand = interstitialStates.getUnlinkedBand()) == null) {
            return;
        }
        fragmentSelfEncodeHalfStackBinding.selfLinkTitle.setText(unlinkedBand.getTitle());
        fragmentSelfEncodeHalfStackBinding.selfLinkDescription.setText(unlinkedBand.getDescription());
        fragmentSelfEncodeHalfStackBinding.selfLinkAction.setText(unlinkedBand.getPrimaryButtonTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void modelConfig$lambda$0$0$0(SelfEncodeHalfStackFragment selfEncodeHalfStackFragment, View view) {
        Animation animation = selfEncodeHalfStackFragment.close;
        Animation animation2 = null;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close");
            animation = null;
        }
        Animation animation3 = selfEncodeHalfStackFragment.slideOut;
        if (animation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slideOut");
        } else {
            animation2 = animation3;
        }
        selfEncodeHalfStackFragment.animateCard(animation, animation2);
        selfEncodeHalfStackFragment.onDismissCallback.invoke();
        selfEncodeHalfStackFragment.onCloseHalfStack.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void modelConfig$lambda$0$1(SelfEncodeHalfStackFragment selfEncodeHalfStackFragment, View view) {
        selfEncodeHalfStackFragment.onClickCallback.invoke();
        selfEncodeHalfStackFragment.startAnimationByType();
        selfEncodeHalfStackFragment.getView();
        selfEncodeHalfStackFragment.onAssignMBToAGuest.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(View view) {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    private final void onLinkedSuccess(SelfEncodeViewModel.State.Linked state) {
        InsterstitialStateModel linkedBand;
        String description;
        ((SelfEncodeViewModel) getViewModel()).trackState(SelfEncodeStates.SUCCESS_LINKING);
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding = this.binding;
        if (fragmentSelfEncodeHalfStackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSelfEncodeHalfStackBinding = null;
        }
        InterstitialStatesModel interstitialStates = this.model.getInterstitialStates();
        if (interstitialStates != null && (linkedBand = interstitialStates.getLinkedBand()) != null) {
            fragmentSelfEncodeHalfStackBinding.selfLinkTitle.setText(linkedBand.getTitle());
            TextView textView = fragmentSelfEncodeHalfStackBinding.selfLinkDescription;
            String displayName = state.getDisplayName();
            if (displayName == null) {
                description = linkedBand.getDescription();
            } else {
                String description2 = linkedBand.getDescription();
                description = description2 != null ? StringsKt.replace$default(description2, WILDCARD_NAME, displayName, false, 4, (Object) null) : null;
                if (description == null) {
                    description = linkedBand.getDescription();
                }
            }
            textView.setText(String.valueOf(description));
            fragmentSelfEncodeHalfStackBinding.selfLinkAction.setText(linkedBand.getPrimaryButtonTitle());
        }
        if (state.getAvatarUrl() != null) {
            com.bumptech.glide.b.t(requireContext()).l(state.getAvatarUrl()).Y(R.drawable.default_avatar).z0(fragmentSelfEncodeHalfStackBinding.selfLinkAvatarImage);
        }
        fragmentSelfEncodeHalfStackBinding.selfLinkAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeHalfStackFragment.onLinkedSuccess$lambda$0$2(this.a, view);
            }
        });
        animateToCollapsed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLinkedSuccess$lambda$0$2(SelfEncodeHalfStackFragment selfEncodeHalfStackFragment, View view) {
        Animation animation = selfEncodeHalfStackFragment.fadeOut;
        Animation animation2 = null;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeOut");
            animation = null;
        }
        Animation animation3 = selfEncodeHalfStackFragment.slideOut;
        if (animation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slideOut");
        } else {
            animation2 = animation3;
        }
        selfEncodeHalfStackFragment.animateCard(animation, animation2);
        selfEncodeHalfStackFragment.onClickScanMBToUnlockDoor.invoke();
        selfEncodeHalfStackFragment.onClickLinkedCallback.invoke();
    }

    private final void startAnimationByType() {
        if (Intrinsics.areEqual(this.bandType, SelfEncodeViewModel.MAGIC_BAND_2)) {
            animateToDown();
        } else {
            animateToExpanded();
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        getSelfEncodeComponent().inject(this);
        loadObservers();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        configAnimations();
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBindingInflate = FragmentSelfEncodeHalfStackBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentSelfEncodeHalfStackBindingInflate, "inflate(...)");
        modelConfig(fragmentSelfEncodeHalfStackBindingInflate);
        fragmentSelfEncodeHalfStackBindingInflate.selfLinkContent.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeHalfStackFragment.onCreateView$lambda$0$0(view);
            }
        });
        this.binding = fragmentSelfEncodeHalfStackBindingInflate;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding = this.binding;
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding2 = null;
        if (fragmentSelfEncodeHalfStackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSelfEncodeHalfStackBinding = null;
        }
        cVar.p(fragmentSelfEncodeHalfStackBinding.getRoot());
        this.collapsedConstraint = cVar;
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.o(requireContext(), R.layout.fragment_self_encode_half_stack_expanded);
        this.expandedConstraint = cVar2;
        androidx.constraintlayout.widget.c cVar3 = new androidx.constraintlayout.widget.c();
        cVar3.o(requireContext(), R.layout.fragment_self_encode_half_stack_down);
        this.downConstraint = cVar3;
        Animation animation = this.fadeIn;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeIn");
            animation = null;
        }
        Animation animation2 = this.slideIn;
        if (animation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slideIn");
            animation2 = null;
        }
        animateCard(animation, animation2);
        FragmentSelfEncodeHalfStackBinding fragmentSelfEncodeHalfStackBinding3 = this.binding;
        if (fragmentSelfEncodeHalfStackBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentSelfEncodeHalfStackBinding2 = fragmentSelfEncodeHalfStackBinding3;
        }
        ConstraintLayout root = fragmentSelfEncodeHalfStackBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public SelfEncodeViewModel m361getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (SelfEncodeViewModel) v1.f(requireActivity(), factory).a(SelfEncodeViewModel.class);
    }

    public /* synthetic */ SelfEncodeHalfStackFragment(InsterstitialModel insterstitialModel, String str, String str2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(insterstitialModel, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.e0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 16) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.f0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function1, (i & 32) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.g0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function2, (i & 64) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.h0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function3, (i & Gestures.TYPE_LONG_PRESS) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.i0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function4, (i & 256) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.z
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function5);
    }
}
