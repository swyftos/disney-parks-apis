package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsActivityEventsListenerFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.CustomNestedScrollView;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.view.TextSwitcherExtKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0004)*+,BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001f\u001a\u00020 J\u001e\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J2\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010(H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\u0016\u001a)\u0012\u0004\u0012\u00020\u0018\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u001d0\u00190\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine;", "", "parentScrollView", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/CustomNestedScrollView;", "checkoutView", "Landroid/view/View;", "inlineLoader", "screenTitle", "Landroid/widget/TextSwitcher;", "screenTitleDivider", "legalTermsView", "Landroidx/recyclerview/widget/RecyclerView;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/CustomNestedScrollView;Landroid/view/View;Landroid/view/View;Landroid/widget/TextSwitcher;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;Landroidx/fragment/app/FragmentManager;)V", "stateStack", "", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", "currentState", "possibleTransitions", "", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$Transition;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "nextState", "", "executeTransitionToState", "onBackPressed", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsActivityEventsListenerFragment$BackResult;", "getTransition", "startHorizontalRevealAnimation", "reveal", "hide", "direction", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$AnimationDirection;", "animationEndAction", "Lkotlin/Function0;", "TransitionState", "Transition", "AnimationDirection", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickTransitionStateMachine.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,218:1\n257#2,2:219\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickTransitionStateMachine.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine\n*L\n63#1:219,2\n*E\n"})
public final class OrionPamOneClickTransitionStateMachine {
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

    @Nullable
    private final CustomNestedScrollView parentScrollView;

    @NotNull
    private final Map<Transition, Function1<TransitionState, Unit>> possibleTransitions;

    @NotNull
    private final TextSwitcher screenTitle;

    @NotNull
    private final View screenTitleDivider;

    @NotNull
    private final List<TransitionState> stateStack;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$AnimationDirection;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT_TO_RIGHT", "RIGHT_TO_LEFT", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AnimationDirection {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnimationDirection> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$Transition;", "", "origin", "Lkotlin/reflect/KClass;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", "destination", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;)V", "getOrigin", "()Lkotlin/reflect/KClass;", "getDestination", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Transition {
        public static final int $stable = 8;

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
            if ((i & 2) != 0) {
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", "", "<init>", "()V", "InlineLoader", "Checkout", "TermsAndConditions", "FullScreenLoader", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$Checkout;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$FullScreenLoader;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$InlineLoader;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$TermsAndConditions;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class TransitionState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$Checkout;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", ItineraryHybridActivity.TITlE_PARAM, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Checkout extends TransitionState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Checkout(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, ItineraryHybridActivity.TITlE_PARAM);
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
                Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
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

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$FullScreenLoader;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", "Landroidx/fragment/app/l;", "dialogFragment", "", "loaderTag", "<init>", "(Landroidx/fragment/app/l;Ljava/lang/String;)V", "component1", "()Landroidx/fragment/app/l;", "component2", "()Ljava/lang/String;", "copy", "(Landroidx/fragment/app/l;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$FullScreenLoader;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/fragment/app/l;", "getDialogFragment", "Ljava/lang/String;", "getLoaderTag", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FullScreenLoader extends TransitionState {
            public static final int $stable = 8;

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
                if ((i & 2) != 0) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$InlineLoader;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class InlineLoader extends TransitionState {
            public static final int $stable = 0;

            @NotNull
            public static final InlineLoader INSTANCE = new InlineLoader();

            private InlineLoader() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState$TermsAndConditions;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickTransitionStateMachine$TransitionState;", OrionPamPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", ItineraryHybridActivity.TITlE_PARAM, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TermsAndConditions extends TransitionState {
            public static final int $stable = 8;

            @NotNull
            private final Location location;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TermsAndConditions(@NotNull Location location, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                Intrinsics.checkNotNullParameter(textWithAccessibility, ItineraryHybridActivity.TITlE_PARAM);
                this.location = location;
                this.title = textWithAccessibility;
            }

            public static /* synthetic */ TermsAndConditions copy$default(TermsAndConditions termsAndConditions, Location location, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    location = termsAndConditions.location;
                }
                if ((i & 2) != 0) {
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
                Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
                Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationDirection.values().length];
            try {
                iArr[AnimationDirection.LEFT_TO_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationDirection.RIGHT_TO_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionPamOneClickTransitionStateMachine(@Nullable CustomNestedScrollView customNestedScrollView, @NotNull View view, @NotNull View view2, @NotNull TextSwitcher textSwitcher, @NotNull View view3, @NotNull RecyclerView recyclerView, @NotNull MACrossFadeAnimator mACrossFadeAnimator, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(view, "checkoutView");
        Intrinsics.checkNotNullParameter(view2, "inlineLoader");
        Intrinsics.checkNotNullParameter(textSwitcher, "screenTitle");
        Intrinsics.checkNotNullParameter(view3, "screenTitleDivider");
        Intrinsics.checkNotNullParameter(recyclerView, "legalTermsView");
        Intrinsics.checkNotNullParameter(mACrossFadeAnimator, "crossFadeAnimator");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.parentScrollView = customNestedScrollView;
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
        this.possibleTransitions = MapsKt.mapOf(new Pair[]{TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.InlineLoader.class), Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.i
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$0(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class), Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.j
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$1(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.InlineLoader.class), Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.k
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$2(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class), Reflection.getOrCreateKotlinClass(TransitionState.FullScreenLoader.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.l
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$3(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.TermsAndConditions.class), Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.m
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$4(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.FullScreenLoader.class), Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.n
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$5(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        }), TuplesKt.to(new Transition(Reflection.getOrCreateKotlinClass(TransitionState.Checkout.class), Reflection.getOrCreateKotlinClass(TransitionState.FullScreenLoader.class)), new Function1() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.o
            public final Object invoke(Object obj) {
                return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$6(this.a, (OrionPamOneClickTransitionStateMachine.TransitionState) obj);
            }
        })});
        recyclerView.setTranslationX(recyclerView.getWidth());
        textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.fade_in);
        textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.fade_out);
    }

    private final Function1<TransitionState, Unit> getTransition(TransitionState nextState) {
        Transition transition = CollectionsKt.last(this.stateStack).getClass() == nextState.getClass() ? new Transition(Reflection.getOrCreateKotlinClass(this.currentState.getClass()), Reflection.getOrCreateKotlinClass(nextState.getClass())) : new Transition(Reflection.getOrCreateKotlinClass(CollectionsKt.last(this.stateStack).getClass()), Reflection.getOrCreateKotlinClass(nextState.getClass()));
        transition.toString();
        if (this.possibleTransitions.containsKey(transition)) {
            transition.toString();
            return this.possibleTransitions.get(transition);
        }
        Objects.toString(this.currentState);
        nextState.toString();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$0(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.Checkout checkout = transitionState instanceof TransitionState.Checkout ? (TransitionState.Checkout) transitionState : null;
        if (checkout != null) {
            if (checkout.getTitle().getText().length() > 0) {
                orionPamOneClickTransitionStateMachine.screenTitle.setAlpha(0.0f);
                TextSwitcherExtKt.setTextAndContentDescription(orionPamOneClickTransitionStateMachine.screenTitle, checkout.getTitle());
                orionPamOneClickTransitionStateMachine.screenTitle.animate().setDuration(500L).alpha(1.0f).start();
                orionPamOneClickTransitionStateMachine.screenTitleDivider.setAlpha(0.0f);
                orionPamOneClickTransitionStateMachine.screenTitleDivider.setVisibility(0);
                orionPamOneClickTransitionStateMachine.screenTitleDivider.animate().setDuration(500L).alpha(1.0f).start();
            }
            MACrossFadeAnimator.crossFade$default(orionPamOneClickTransitionStateMachine.crossFadeAnimator, orionPamOneClickTransitionStateMachine.checkoutView, orionPamOneClickTransitionStateMachine.inlineLoader, 0L, (Function0) null, 12, (Object) null);
            orionPamOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit possibleTransitions$lambda$1(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.TermsAndConditions termsAndConditions = transitionState instanceof TransitionState.TermsAndConditions ? (TransitionState.TermsAndConditions) transitionState : null;
        if (termsAndConditions != null) {
            TextSwitcherExtKt.setTextAndContentDescription(orionPamOneClickTransitionStateMachine.screenTitle, termsAndConditions.getTitle());
            orionPamOneClickTransitionStateMachine.legalTermsView.bringToFront();
            startHorizontalRevealAnimation$default(orionPamOneClickTransitionStateMachine, orionPamOneClickTransitionStateMachine.legalTermsView, orionPamOneClickTransitionStateMachine.checkoutView, AnimationDirection.LEFT_TO_RIGHT, null, 8, null);
            orionPamOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit possibleTransitions$lambda$2(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.TermsAndConditions termsAndConditions = transitionState instanceof TransitionState.TermsAndConditions ? (TransitionState.TermsAndConditions) transitionState : null;
        if (termsAndConditions != null) {
            TextSwitcherExtKt.setTextAndContentDescription(orionPamOneClickTransitionStateMachine.screenTitle, termsAndConditions.getTitle());
            orionPamOneClickTransitionStateMachine.legalTermsView.bringToFront();
            startHorizontalRevealAnimation$default(orionPamOneClickTransitionStateMachine, orionPamOneClickTransitionStateMachine.legalTermsView, orionPamOneClickTransitionStateMachine.checkoutView, AnimationDirection.LEFT_TO_RIGHT, null, 8, null);
            orionPamOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$3(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.FullScreenLoader fullScreenLoader = transitionState instanceof TransitionState.FullScreenLoader ? (TransitionState.FullScreenLoader) transitionState : null;
        if (fullScreenLoader != null) {
            fullScreenLoader.getDialogFragment().show(orionPamOneClickTransitionStateMachine.fragmentManager, fullScreenLoader.getLoaderTag());
            orionPamOneClickTransitionStateMachine.stateStack.add(transitionState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit possibleTransitions$lambda$4(final OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.Checkout checkout = transitionState instanceof TransitionState.Checkout ? (TransitionState.Checkout) transitionState : null;
        if (checkout != null) {
            TextSwitcherExtKt.setTextAndContentDescription(orionPamOneClickTransitionStateMachine.screenTitle, checkout.getTitle());
            orionPamOneClickTransitionStateMachine.startHorizontalRevealAnimation(orionPamOneClickTransitionStateMachine.checkoutView, orionPamOneClickTransitionStateMachine.legalTermsView, AnimationDirection.RIGHT_TO_LEFT, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.p
                public final Object invoke() {
                    return OrionPamOneClickTransitionStateMachine.possibleTransitions$lambda$4$0$0(this.a);
                }
            });
            List<TransitionState> list = orionPamOneClickTransitionStateMachine.stateStack;
            list.remove(CollectionsKt.getLastIndex(list));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$4$0$0(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine) {
        orionPamOneClickTransitionStateMachine.checkoutView.bringToFront();
        CustomNestedScrollView customNestedScrollView = orionPamOneClickTransitionStateMachine.parentScrollView;
        if (customNestedScrollView != null) {
            customNestedScrollView.smoothScrollTo(0, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$5(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        Object objLastOrNull = CollectionsKt.lastOrNull(orionPamOneClickTransitionStateMachine.stateStack);
        TransitionState.FullScreenLoader fullScreenLoader = objLastOrNull instanceof TransitionState.FullScreenLoader ? (TransitionState.FullScreenLoader) objLastOrNull : null;
        if (fullScreenLoader != null) {
            orionPamOneClickTransitionStateMachine.fragmentManager.i1();
            orionPamOneClickTransitionStateMachine.stateStack.remove(fullScreenLoader);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit possibleTransitions$lambda$6(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, TransitionState transitionState) {
        Intrinsics.checkNotNullParameter(transitionState, "nextState");
        TransitionState.FullScreenLoader fullScreenLoader = transitionState instanceof TransitionState.FullScreenLoader ? (TransitionState.FullScreenLoader) transitionState : null;
        if (fullScreenLoader != null) {
            fullScreenLoader.getDialogFragment().show(orionPamOneClickTransitionStateMachine.fragmentManager, fullScreenLoader.getLoaderTag());
            orionPamOneClickTransitionStateMachine.stateStack.add(transitionState);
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
            if (i != 2) {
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
            if (i2 != 2) {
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
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickTransitionStateMachine$startHorizontalRevealAnimation$1$animationListenerAdapter$1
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
    static /* synthetic */ void startHorizontalRevealAnimation$default(OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine, View view, View view2, AnimationDirection animationDirection, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 8) != 0) {
            function0 = null;
        }
        orionPamOneClickTransitionStateMachine.startHorizontalRevealAnimation(view, view2, animationDirection, function0);
    }

    public final void executeTransitionToState(@NotNull TransitionState nextState) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        Objects.toString(nextState);
        Function1<TransitionState, Unit> transition = getTransition(nextState);
        if (transition == null) {
            throw new IllegalStateException("This transition is not allowed");
        }
        transition.invoke(nextState);
    }

    @NotNull
    public final OrionPamPaymentsActivityEventsListenerFragment.BackResult onBackPressed() {
        int size = this.stateStack.size();
        if (this.stateStack.size() <= 2) {
            return OrionPamPaymentsActivityEventsListenerFragment.BackResult.NOT_CONSUMED;
        }
        TransitionState transitionState = this.stateStack.get(size - 2);
        Objects.toString(transitionState);
        executeTransitionToState(transitionState);
        return OrionPamPaymentsActivityEventsListenerFragment.BackResult.CONSUMED;
    }
}
