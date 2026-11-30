package com.disney.wdpro.sag.common.custom;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.databinding.FooterScanCheckoutViewBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0013H\u0002J.\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#J)\u0010&\u001a\u00020\u00192!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00190(J)\u0010-\u001a\u00020\u00192!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00190(R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006/"}, d2 = {"Lcom/disney/wdpro/sag/common/custom/FooterScanCheckoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/FooterScanCheckoutViewBinding;", "valueAnimator", "Landroid/animation/ValueAnimator;", "getValueAnimator", "()Landroid/animation/ValueAnimator;", "setValueAnimator", "(Landroid/animation/ValueAnimator;)V", "previousToValue", "", "getPreviousToValue", "()F", "setPreviousToValue", "(F)V", "showOnlyButtonScan", "", "showBothButtonsScanAndCheckout", "announceScanItemsButton", "animateButtonConstraints", "toValue", "setData", "subTotal", "isCheckoutButtonEnabled", "", "subtotalLabel", "", "scanCTA", "btnCheckout", "setOnScanClickListener", "listener", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "view", "setOnCheckoutClickListener", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFooterScanCheckoutView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FooterScanCheckoutView.kt\ncom/disney/wdpro/sag/common/custom/FooterScanCheckoutView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,131:1\n29#2:132\n85#2,18:133\n39#2:151\n85#2,18:152\n*S KotlinDebug\n*F\n+ 1 FooterScanCheckoutView.kt\ncom/disney/wdpro/sag/common/custom/FooterScanCheckoutView\n*L\n89#1:132\n89#1:133,18\n94#1:151\n94#1:152,18\n*E\n"})
public final class FooterScanCheckoutView extends ConstraintLayout {
    private static final long SCAN_ITEMS_BUTTON_ACCESSIBILITY_DELAY = 600;
    private static final float VALUE_ANIMATION_ONLY_BUTTON_SCAN = 1.0f;

    @NotNull
    private FooterScanCheckoutViewBinding binding;
    private float previousToValue;

    @Nullable
    private ValueAnimator valueAnimator;
    public static final int $stable = 8;
    private static final float VALUE_ANIMATION_BOTH_BUTTONS_SCAN_CHECKOUT = 0.5f;

    @NotNull
    private static final ClosedFloatingPointRange<Float> deltaPercentageAnimationRange = RangesKt.rangeTo(0.0f, VALUE_ANIMATION_BOTH_BUTTONS_SCAN_CHECKOUT);
    private static final long ANIMATION_DURATION_IN_MILLIS = 800;

    @NotNull
    private static final LongRange durationAnimationRange = new LongRange(0, ANIMATION_DURATION_IN_MILLIS);

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$announceScanItemsButton$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$announceScanItemsButton$1", f = "FooterScanCheckoutView.kt", i = {}, l = {57, 58}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$announceScanItemsButton$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
        @DebugMetadata(c = "com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$announceScanItemsButton$1$1", f = "FooterScanCheckoutView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
        @SourceDebugExtension({"SMAP\nFooterScanCheckoutView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FooterScanCheckoutView.kt\ncom/disney/wdpro/sag/common/custom/FooterScanCheckoutView$announceScanItemsButton$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,131:1\n67#2,4:132\n37#2,2:136\n55#2:138\n72#2:139\n*S KotlinDebug\n*F\n+ 1 FooterScanCheckoutView.kt\ncom/disney/wdpro/sag/common/custom/FooterScanCheckoutView$announceScanItemsButton$1$1\n*L\n59#1:132,4\n59#1:136,2\n59#1:138\n59#1:139\n*E\n"})
        static final class C00051 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ FooterScanCheckoutView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00051(FooterScanCheckoutView footerScanCheckoutView, Continuation<? super C00051> continuation) {
                super(2, continuation);
                this.this$0 = footerScanCheckoutView;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00051(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                LinearLayout linearLayout = this.this$0.binding.buttonScanItems;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "buttonScanItems");
                final FooterScanCheckoutView footerScanCheckoutView = this.this$0;
                if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                    linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$announceScanItemsButton$1$1$invokeSuspend$$inlined$doOnLayout$1
                        @Override // android.view.View.OnLayoutChangeListener
                        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                            view.removeOnLayoutChangeListener(this);
                            ViewExtKt.e(view);
                            view.announceForAccessibility(footerScanCheckoutView.binding.textButtonScanItems.getText());
                        }
                    });
                } else {
                    ViewExtKt.e(linearLayout);
                    linearLayout.announceForAccessibility(footerScanCheckoutView.binding.textButtonScanItems.getText());
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FooterScanCheckoutView.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (kotlinx.coroutines.i.g(r6, r1, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (z0.b(FooterScanCheckoutView.SCAN_ITEMS_BUTTON_ACCESSIBILITY_DELAY, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            p2 p2VarC = g1.c();
            C00051 c00051 = new C00051(FooterScanCheckoutView.this, null);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FooterScanCheckoutView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void animateButtonConstraints(final float toValue) {
        ValueAnimator valueAnimator;
        ConstraintLayout.b layoutParams = this.binding.guidelineCheckoutScannerButtons.getLayoutParams();
        ConstraintLayout.b bVar = layoutParams instanceof ConstraintLayout.b ? layoutParams : null;
        float f = bVar != null ? bVar.c : VALUE_ANIMATION_BOTH_BUTTONS_SCAN_CHECKOUT;
        if (f == toValue) {
            return;
        }
        if (this.previousToValue == toValue && (valueAnimator = this.valueAnimator) != null && valueAnimator.isRunning()) {
            return;
        }
        this.previousToValue = toValue;
        float fAbs = Math.abs(toValue - f);
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.valueAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllListeners();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, toValue);
        this.valueAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(ScanAndGoUtilsKt.convertToLongRange(deltaPercentageAnimationRange, fAbs, durationAnimationRange));
        }
        ValueAnimator valueAnimator4 = this.valueAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator5 = this.valueAnimator;
        if (valueAnimator5 != null) {
            valueAnimator5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.sag.common.custom.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator6) {
                    FooterScanCheckoutView.animateButtonConstraints$lambda$0(this.a, valueAnimator6);
                }
            });
        }
        ValueAnimator valueAnimator6 = this.valueAnimator;
        if (valueAnimator6 != null) {
            valueAnimator6.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$animateButtonConstraints$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (toValue <= 0.5f) {
                        Button button = this.binding.buttonCheckout;
                        Intrinsics.checkNotNullExpressionValue(button, "buttonCheckout");
                        ViewExtensionsKt.makeVisible(button);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        ValueAnimator valueAnimator7 = this.valueAnimator;
        if (valueAnimator7 != null) {
            valueAnimator7.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.sag.common.custom.FooterScanCheckoutView$animateButtonConstraints$$inlined$doOnStart$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    Button button = this.this$0.binding.buttonCheckout;
                    Intrinsics.checkNotNullExpressionValue(button, "buttonCheckout");
                    ViewExtensionsKt.makeGone(button);
                }
            });
        }
        ValueAnimator valueAnimator8 = this.valueAnimator;
        if (valueAnimator8 != null) {
            valueAnimator8.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateButtonConstraints$lambda$0(FooterScanCheckoutView footerScanCheckoutView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Guideline guideline = footerScanCheckoutView.binding.guidelineCheckoutScannerButtons;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        guideline.setGuidelinePercent(((Float) animatedValue).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void announceScanItemsButton() {
        if (com.disney.wdpro.support.util.b.r(getContext()).t()) {
            i.d(q0.a(g1.a()), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    public final float getPreviousToValue() {
        return this.previousToValue;
    }

    @Nullable
    public final ValueAnimator getValueAnimator() {
        return this.valueAnimator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setData(float subTotal, boolean isCheckoutButtonEnabled, @NotNull String subtotalLabel, @NotNull String scanCTA, @NotNull String btnCheckout) {
        Intrinsics.checkNotNullParameter(subtotalLabel, "subtotalLabel");
        Intrinsics.checkNotNullParameter(scanCTA, "scanCTA");
        Intrinsics.checkNotNullParameter(btnCheckout, "btnCheckout");
        FooterScanCheckoutViewBinding footerScanCheckoutViewBinding = this.binding;
        footerScanCheckoutViewBinding.subTotalLabel.setText(subtotalLabel);
        footerScanCheckoutViewBinding.textButtonScanItems.setText(scanCTA);
        footerScanCheckoutViewBinding.buttonCheckout.setText(btnCheckout);
        footerScanCheckoutViewBinding.subTotalText.setText(getResources().getString(R.string.scanngo_subtotal_amount, Float.valueOf(subTotal)));
        footerScanCheckoutViewBinding.buttonCheckout.setEnabled(isCheckoutButtonEnabled);
        footerScanCheckoutViewBinding.accessibilitySubtotalView.setContentDescription(((Object) footerScanCheckoutViewBinding.subTotalLabel.getText()) + " " + ((Object) footerScanCheckoutViewBinding.subTotalText.getText()));
        footerScanCheckoutViewBinding.buttonScanItems.setContentDescription(footerScanCheckoutViewBinding.textButtonScanItems.getText());
        LinearLayout linearLayout = footerScanCheckoutViewBinding.buttonScanItems;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "buttonScanItems");
        ViewExtKt.u(linearLayout, ScanAndGoConstantsKt.BUTTON_ROLE, (String) null, 2, (Object) null);
    }

    public final void setOnCheckoutClickListener(@NotNull final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.buttonCheckout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.common.custom.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke(view);
            }
        });
    }

    public final void setOnScanClickListener(@NotNull final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.buttonScanItems.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.sag.common.custom.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke(view);
            }
        });
    }

    public final void setPreviousToValue(float f) {
        this.previousToValue = f;
    }

    public final void setValueAnimator(@Nullable ValueAnimator valueAnimator) {
        this.valueAnimator = valueAnimator;
    }

    public final void showBothButtonsScanAndCheckout() {
        animateButtonConstraints(VALUE_ANIMATION_BOTH_BUTTONS_SCAN_CHECKOUT);
    }

    public final void showOnlyButtonScan() {
        animateButtonConstraints(VALUE_ANIMATION_ONLY_BUTTON_SCAN);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FooterScanCheckoutView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FooterScanCheckoutView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.previousToValue = VALUE_ANIMATION_BOTH_BUTTONS_SCAN_CHECKOUT;
        FooterScanCheckoutViewBinding footerScanCheckoutViewBindingInflate = FooterScanCheckoutViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(footerScanCheckoutViewBindingInflate, "inflate(...)");
        this.binding = footerScanCheckoutViewBindingInflate;
    }

    public /* synthetic */ FooterScanCheckoutView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
