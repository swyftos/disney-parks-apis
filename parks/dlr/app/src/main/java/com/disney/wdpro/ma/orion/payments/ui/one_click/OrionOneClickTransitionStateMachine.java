package com.disney.wdpro.ma.orion.payments.ui.one_click;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsActivityEventsListenerFragment;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.payments.view.TextSwitcherExtKt;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 .2\u00020\u0001:\u0004+,-.BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010!\u001a\u00020\"J\u001e\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002J2\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R5\u0010\u0018\u001a)\u0012\u0004\u0012\u00020\u001a\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f0\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine;", MAAnalyticsSList.EMPTY, "parentScrollView", "Landroidx/core/widget/NestedScrollView;", "checkoutView", "Landroid/view/View;", "inlineLoader", "screenTitle", "Landroid/widget/TextSwitcher;", "screenTitleDivider", "legalTermsView", "Landroidx/recyclerview/widget/RecyclerView;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Landroidx/core/widget/NestedScrollView;Landroid/view/View;Landroid/view/View;Landroid/widget/TextSwitcher;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;Landroidx/fragment/app/FragmentManager;)V", "stateStack", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", "currentState", "getCurrentState", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", "possibleTransitions", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$Transition;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "nextState", MAAnalyticsSList.EMPTY, "executeTransitionToState", "onBackPressed", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsActivityEventsListenerFragment$BackResult;", "getTransition", "startHorizontalRevealAnimation", "reveal", "hide", "direction", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$AnimationDirection;", "animationEndAction", "Lkotlin/Function0;", "TransitionState", "Transition", "AnimationDirection", "Companion", "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOneClickTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickTransitionStateMachine.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,194:1\n257#2,2:195\n*S KotlinDebug\n*F\n+ 1 OrionOneClickTransitionStateMachine.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine\n*L\n61#1:195,2\n*E\n"})
public final class OrionOneClickTransitionStateMachine {
    private static final long CHECKOUT_REVEAL_ANIMATION_DURATION = 500;
    private static final long HORIZONTAL_REVEAL_ANIMATION_DURATION = 500;
    private static final int MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION = 2;

    @NotNull
    private final View checkoutView;

    @NotNull
    private final MACrossFadeAnimator crossFadeAnimator;

    @NotNull
    private final TransitionState currentState;

    @NotNull
    private final FragmentManager fragmentManager;

    @NotNull
    private final View inlineLoader;

    @NotNull
    private final RecyclerView legalTermsView;

    @NotNull
    private final NestedScrollView parentScrollView;

    @NotNull
    private final Map<Transition, Function1<TransitionState, Unit>> possibleTransitions;

    @NotNull
    private final TextSwitcher screenTitle;

    @NotNull
    private final View screenTitleDivider;

    @NotNull
    private final List<TransitionState> stateStack;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$AnimationDirection;", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;I)V", "LEFT_TO_RIGHT", "RIGHT_TO_LEFT", "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
    public enum AnimationDirection {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnimationDirection> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$Transition;", MAAnalyticsSList.EMPTY, "origin", "Lkotlin/reflect/KClass;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", "destination", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;)V", "getOrigin", "()Lkotlin/reflect/KClass;", "getDestination", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
    public static final /* data */ class Transition {

        @NotNull
        private final KClass<? extends TransitionState> destination;

        @NotNull
        private final KClass<? extends TransitionState> origin;

        public Transition(@NotNull KClass<? extends TransitionState> kClass, @NotNull KClass<? extends TransitionState> kClass2) {
            Intrinsics.checkNotNullParameter(kClass, "origin");
            Intrinsics.checkNotNullParameter(kClass2, "destination");
            this.origin = kClass;
            this.destination = kClass2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Transition copy$default(Transition transition, KClass kClass, KClass kClass2, int i, Object obj) {
            if ((i & 1) != 0) {
                kClass = transition.origin;
            }
            if ((i & OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION) != 0) {
                kClass2 = transition.destination;
            }
            return transition.copy(kClass, kClass2);
        }

        @NotNull
        public final KClass<? extends TransitionState> component1() {
            return this.origin;
        }

        @NotNull
        public final KClass<? extends TransitionState> component2() {
            return this.destination;
        }

        @NotNull
        public final Transition copy(@NotNull KClass<? extends TransitionState> origin, @NotNull KClass<? extends TransitionState> destination) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(destination, "destination");
            return new Transition(origin, destination);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Transition)) {
                return false;
            }
            Transition transition = (Transition) other;
            return Intrinsics.areEqual(this.origin, transition.origin) && Intrinsics.areEqual(this.destination, transition.destination);
        }

        @NotNull
        public final KClass<? extends TransitionState> getDestination() {
            return this.destination;
        }

        @NotNull
        public final KClass<? extends TransitionState> getOrigin() {
            return this.origin;
        }

        public int hashCode() {
            return (this.origin.hashCode() * 31) + this.destination.hashCode();
        }

        @NotNull
        public String toString() {
            return "Transition(origin=" + this.origin + ", destination=" + this.destination + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", MAAnalyticsSList.EMPTY, "<init>", "()V", "InlineLoader", "Checkout", "TermsAndConditions", "FullScreenLoader", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$Checkout;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$FullScreenLoader;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$InlineLoader;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$TermsAndConditions;", "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
    public static abstract class TransitionState {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$Checkout;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
        public static final /* data */ class Checkout extends TransitionState {

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Checkout(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                this.title = textWithAccessibility;
            }

            public static /* synthetic */ Checkout copy$default(Checkout checkout, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = checkout.title;
                }
                return checkout.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            public final Checkout copy(@NotNull TextWithAccessibility title) {
                Intrinsics.checkNotNullParameter(title, "title");
                return new Checkout(title);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Checkout) && Intrinsics.areEqual(this.title, ((Checkout) other).title);
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return this.title.hashCode();
            }

            @NotNull
            public String toString() {
                return "Checkout(title=" + this.title + ")";
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$FullScreenLoader;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", "Landroidx/fragment/app/l;", "dialogFragment", MAAnalyticsSList.EMPTY, "loaderTag", "<init>", "(Landroidx/fragment/app/l;Ljava/lang/String;)V", "component1", "()Landroidx/fragment/app/l;", "component2", "()Ljava/lang/String;", "copy", "(Landroidx/fragment/app/l;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$FullScreenLoader;", "toString", MAAnalyticsSList.EMPTY, "hashCode", "()I", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Landroidx/fragment/app/l;", "getDialogFragment", "Ljava/lang/String;", "getLoaderTag", "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
        public static final /* data */ class FullScreenLoader extends TransitionState {

            @NotNull
            private final androidx.fragment.app.l dialogFragment;

            @NotNull
            private final String loaderTag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FullScreenLoader(@NotNull androidx.fragment.app.l lVar, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(lVar, "dialogFragment");
                Intrinsics.checkNotNullParameter(str, "loaderTag");
                this.dialogFragment = lVar;
                this.loaderTag = str;
            }

            public static /* synthetic */ FullScreenLoader copy$default(FullScreenLoader fullScreenLoader, androidx.fragment.app.l lVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    lVar = fullScreenLoader.dialogFragment;
                }
                if ((i & OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION) != 0) {
                    str = fullScreenLoader.loaderTag;
                }
                return fullScreenLoader.copy(lVar, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final androidx.fragment.app.l getDialogFragment() {
                return this.dialogFragment;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLoaderTag() {
                return this.loaderTag;
            }

            @NotNull
            public final FullScreenLoader copy(@NotNull androidx.fragment.app.l dialogFragment, @NotNull String loaderTag) {
                Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
                Intrinsics.checkNotNullParameter(loaderTag, "loaderTag");
                return new FullScreenLoader(dialogFragment, loaderTag);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FullScreenLoader)) {
                    return false;
                }
                FullScreenLoader fullScreenLoader = (FullScreenLoader) other;
                return Intrinsics.areEqual(this.dialogFragment, fullScreenLoader.dialogFragment) && Intrinsics.areEqual(this.loaderTag, fullScreenLoader.loaderTag);
            }

            @NotNull
            public final androidx.fragment.app.l getDialogFragment() {
                return this.dialogFragment;
            }

            @NotNull
            public final String getLoaderTag() {
                return this.loaderTag;
            }

            public int hashCode() {
                return (this.dialogFragment.hashCode() * 31) + this.loaderTag.hashCode();
            }

            @NotNull
            public String toString() {
                return "FullScreenLoader(dialogFragment=" + this.dialogFragment + ", loaderTag=" + this.loaderTag + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$InlineLoader;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", "<init>", "()V", "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
        public static final class InlineLoader extends TransitionState {

            @NotNull
            public static final InlineLoader INSTANCE = new InlineLoader();

            private InlineLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState$TermsAndConditions;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine$TransitionState;", OrionPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Location;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
        public static final /* data */ class TermsAndConditions extends TransitionState {

            @NotNull
            private final Location location;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TermsAndConditions(@NotNull Location location, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                this.location = location;
                this.title = textWithAccessibility;
            }

            public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, Location location, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    location = termsAndConditions.location;
                }
                if ((i & OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION) != 0) {
                    textWithAccessibility = termsAndConditions.title;
                }
                return termsAndConditions.copy(location, textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Location getLocation() {
                return this.location;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            public final TermsAndConditions copy(@NotNull Location location, @NotNull TextWithAccessibility title) {
                Intrinsics.checkNotNullParameter(location, OrionPaymentAnalyticsConstants.LOCATION_KEY);
                Intrinsics.checkNotNullParameter(title, "title");
                return new TermsAndConditions(location, title);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TermsAndConditions)) {
                    return false;
                }
                TermsAndConditions termsAndConditions = (TermsAndConditions) other;
                return this.location == termsAndConditions.location && Intrinsics.areEqual(this.title, termsAndConditions.title);
            }

            @NotNull
            public final Location getLocation() {
                return this.location;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (this.location.hashCode() * 31) + this.title.hashCode();
            }

            @NotNull
            public String toString() {
                return "TermsAndConditions(location=" + this.location + ", title=" + this.title + ")";
            }
        }

        public /* synthetic */ TransitionState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TransitionState() {
        }
    }

    @Metadata(k = 3, mv = {OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationDirection.values().length];
            try {
                iArr[AnimationDirection.LEFT_TO_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationDirection.RIGHT_TO_LEFT.ordinal()] = OrionOneClickTransitionStateMachine.MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionOneClickTransitionStateMachine(@NotNull NestedScrollView nestedScrollView, @NotNull View view, @NotNull View view2, @NotNull TextSwitcher textSwitcher, @NotNull View view3, @NotNull RecyclerView recyclerView, @NotNull MACrossFadeAnimator mACrossFadeAnimator, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "parentScrollView");
        Intrinsics.checkNotNullParameter(view, "checkoutView");
        Intrinsics.checkNotNullParameter(view2, "inlineLoader");
        Intrinsics.checkNotNullParameter(textSwitcher, "screenTitle");
        Intrinsics.checkNotNullParameter(view3, "screenTitleDivider");
        Intrinsics.checkNotNullParameter(recyclerView, "legalTermsView");
        Intrinsics.checkNotNullParameter(mACrossFadeAnimator, "crossFadeAnimator");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.parentScrollView = nestedScrollView;
        this.checkoutView = view;
        this.inlineLoader = view2;
        this.screenTitle = textSwitcher;
        this.screenTitleDivider = view3;
        this.legalTermsView = recyclerView;
        this.crossFadeAnimator = mACrossFadeAnimator;
        this.fragmentManager = fragmentManager;
        List<TransitionState> listMutableListOf = CollectionsKt.mutableListOf(new TransitionState[]{TransitionState.InlineLoader.INSTANCE});
        this.stateStack = listMutableListOf;
        this.currentState = (TransitionState) CollectionsKt.last(listMutableListOf);
        this.possibleTransitions = MapsKt.mapOf(new Pair[]{TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.InlineLoader.class), Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.k
            public final Object invoke(Object obj) {
                return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$0(this.a, (OrionOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class), Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.l
            public final Object invoke(Object obj) {
                return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$1(this.a, (OrionOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class), Reflection.getOrCreateKotlinClass(TransitionState.FullScreenLoader.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.m
            public final Object invoke(Object obj) {
                return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$2(this.a, (OrionOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class), Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.n
            public final Object invoke(Object obj) {
                return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$3(this.a, (OrionOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.FullScreenLoader.class), Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.o
            public final Object invoke(Object obj) {
                return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$4(this.a, (OrionOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class), Reflection.getOrCreateKotlinClass(TransitionState.FullScreenLoader.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.p
            public final Object invoke(Object obj) {
                return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$5(this.a, (OrionOneClickTransitionStateMachine.TransitionState) obj);
            }
        })});
        recyclerView.setTranslationX(recyclerView.getWidth());
        textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.fade_in);
        textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.fade_out);
    }

    private final Function1<TransitionState, Unit> getTransition(TransitionState nextState) {
        TransitionState transitionState = (TransitionState) CollectionsKt.lastOrNull(this.stateStack);
        if (transitionState == null) {
            return null;
        }
        return this.possibleTransitions.get(new Transition(Reflection.getOrCreateKotlinClass(transitionState.getClass()), Reflection.getOrCreateKotlinClass(nextState.getClass())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$0(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.Checkout checkout = transitionState instanceof TransitionState.Checkout ? (TransitionState.Checkout) transitionState : null;
        if (checkout != null) {
            orionOneClickTransitionStateMachine.screenTitle.setAlpha(0.0f);
            TextSwitcherExtKt.setTextAndContentDescription(orionOneClickTransitionStateMachine.screenTitle, checkout.getTitle());
            orionOneClickTransitionStateMachine.screenTitle.animate().setDuration(500L).alpha(1.0f).start();
            orionOneClickTransitionStateMachine.screenTitleDivider.setAlpha(0.0f);
            orionOneClickTransitionStateMachine.screenTitleDivider.setVisibility(0);
            orionOneClickTransitionStateMachine.screenTitleDivider.animate().setDuration(500L).alpha(1.0f).start();
            MACrossFadeAnimator.crossFade$default(orionOneClickTransitionStateMachine.crossFadeAnimator, orionOneClickTransitionStateMachine.checkoutView, orionOneClickTransitionStateMachine.inlineLoader, 0L, (Function0) null, 12, (Object) null);
            orionOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit possibleTransitions$lambda$1(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, TransitionState transitionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.TermsAndConditions termsAndConditions = transitionState instanceof TransitionState.TermsAndConditions ? (TransitionState.TermsAndConditions) transitionState : null;
        if (termsAndConditions != null) {
            TextSwitcherExtKt.setTextAndContentDescription(orionOneClickTransitionStateMachine.screenTitle, termsAndConditions.getTitle());
            orionOneClickTransitionStateMachine.legalTermsView.bringToFront();
            startHorizontalRevealAnimation$default(orionOneClickTransitionStateMachine, orionOneClickTransitionStateMachine.legalTermsView, orionOneClickTransitionStateMachine.checkoutView, AnimationDirection.LEFT_TO_RIGHT, null, 8, null);
            orionOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$2(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.FullScreenLoader fullScreenLoader = transitionState instanceof TransitionState.FullScreenLoader ? (TransitionState.FullScreenLoader) transitionState : null;
        if (fullScreenLoader != null) {
            fullScreenLoader.getDialogFragment().show(orionOneClickTransitionStateMachine.fragmentManager, fullScreenLoader.getLoaderTag());
            orionOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit possibleTransitions$lambda$3(final OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, TransitionState transitionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.Checkout checkout = transitionState instanceof TransitionState.Checkout ? (TransitionState.Checkout) transitionState : null;
        if (checkout != null) {
            TextSwitcherExtKt.setTextAndContentDescription(orionOneClickTransitionStateMachine.screenTitle, checkout.getTitle());
            orionOneClickTransitionStateMachine.startHorizontalRevealAnimation(orionOneClickTransitionStateMachine.checkoutView, orionOneClickTransitionStateMachine.legalTermsView, AnimationDirection.RIGHT_TO_LEFT, new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.j
                public final Object invoke() {
                    return OrionOneClickTransitionStateMachine.possibleTransitions$lambda$3$0$0(this.a);
                }
            });
            List<TransitionState> list = orionOneClickTransitionStateMachine.stateStack;
            list.remove(CollectionsKt.getLastIndex(list));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$3$0$0(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine) {
        orionOneClickTransitionStateMachine.checkoutView.bringToFront();
        orionOneClickTransitionStateMachine.parentScrollView.smoothScrollTo(0, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$4(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        Object objLastOrNull = CollectionsKt.lastOrNull(orionOneClickTransitionStateMachine.stateStack);
        TransitionState.FullScreenLoader fullScreenLoader = objLastOrNull instanceof TransitionState.FullScreenLoader ? (TransitionState.FullScreenLoader) objLastOrNull : null;
        if (fullScreenLoader != null) {
            orionOneClickTransitionStateMachine.fragmentManager.h1();
            orionOneClickTransitionStateMachine.stateStack.remove(fullScreenLoader);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$5(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.FullScreenLoader fullScreenLoader = transitionState instanceof TransitionState.FullScreenLoader ? (TransitionState.FullScreenLoader) transitionState : null;
        if (fullScreenLoader != null) {
            fullScreenLoader.getDialogFragment().show(orionOneClickTransitionStateMachine.fragmentManager, fullScreenLoader.getLoaderTag());
            orionOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void startHorizontalRevealAnimation(View reveal, View hide, AnimationDirection direction, final Function0<Unit> animationEndAction) throws NoWhenBranchMatchedException {
        Pair pair;
        Pair pair2;
        Float fValueOf = Float.valueOf(0.0f);
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[direction.ordinal()];
        if (i == 1) {
            pair = TuplesKt.to(Float.valueOf(reveal.getWidth()), fValueOf);
        } else {
            if (i != MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(Float.valueOf(-reveal.getWidth()), fValueOf);
        }
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        int i2 = iArr[direction.ordinal()];
        if (i2 == 1) {
            pair2 = TuplesKt.to(fValueOf, Float.valueOf(-hide.getWidth()));
        } else {
            if (i2 != MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION) {
                throw new NoWhenBranchMatchedException();
            }
            pair2 = TuplesKt.to(fValueOf, Float.valueOf(hide.getWidth()));
        }
        float fFloatValue3 = ((Number) pair2.component1()).floatValue();
        float fFloatValue4 = ((Number) pair2.component2()).floatValue();
        Property property = View.TRANSLATION_X;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(reveal, (Property<View, Float>) property, fFloatValue, fFloatValue2);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(hide, (Property<View, Float>) property, fFloatValue3, fFloatValue4);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(500L);
        animatorSet.setInterpolator(new LinearInterpolator());
        if (animationEndAction != null) {
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickTransitionStateMachine$startHorizontalRevealAnimation$1$animationListenerAdapter$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.removeAllListeners();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animatorSet.removeAllListeners();
                    animationEndAction.invoke();
                }
            });
        }
        animatorSet.start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void startHorizontalRevealAnimation$default(OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine, View view, View view2, AnimationDirection animationDirection, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 8) != 0) {
            function0 = null;
        }
        orionOneClickTransitionStateMachine.startHorizontalRevealAnimation(view, view2, animationDirection, function0);
    }

    public final void executeTransitionToState(@NotNull TransitionState nextState) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        Function1<TransitionState, Unit> transition = getTransition(nextState);
        if (transition == null) {
            throw new IllegalStateException("This transition is not allowed");
        }
        transition.invoke(nextState);
    }

    @NotNull
    public final TransitionState getCurrentState() {
        return this.currentState;
    }

    @NotNull
    public final OrionPaymentsActivityEventsListenerFragment.BackResult onBackPressed() {
        int size = this.stateStack.size();
        if (this.stateStack.size() <= MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION) {
            return OrionPaymentsActivityEventsListenerFragment.BackResult.NOT_CONSUMED;
        }
        executeTransitionToState(this.stateStack.get(size - MINIMUM_SIZE_TO_PERFORM_BACK_TRANSITION));
        return OrionPaymentsActivityEventsListenerFragment.BackResult.CONSUMED;
    }
}
