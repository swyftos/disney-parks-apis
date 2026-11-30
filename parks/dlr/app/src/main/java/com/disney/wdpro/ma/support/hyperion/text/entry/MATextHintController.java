package com.disney.wdpro.ma.support.hyperion.text.entry;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.disney.wdpro.ma.support.hyperion.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0003)*+B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0019H\u0002J\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0018\u0010$\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002J\u0006\u0010%\u001a\u00020\u000fJ\u000e\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController;", "", "textHintView", "Landroid/widget/TextView;", "<init>", "(Landroid/widget/TextView;)V", "collapsedTextSize", "", "expandedTextSize", "hintAnimationType", "Lkotlin/reflect/KFunction2;", "Lkotlin/ParameterName;", "name", "translateY", "finalTextSize", "", "hintAnimation", "Landroid/animation/AnimatorSet;", "setHintAppearance", "hintTextStyle", "", "setHintText", "hintText", "", "<set-?>", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;", "hintState", "getHintState", "()Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;", "setHintState", "(Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;)V", "hintState$delegate", "Lkotlin/properties/ReadWriteProperty;", "handleHintState", "state", "translateAndScaleWithoutAnimation", "translateAndScaleWithAnimation", "cancelHintAnimation", "setEnableHintAnimation", "enable", "", "HintState", "OnCancelHintAnimationAnimatorListener", "Companion", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMATextHintController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MATextHintController.kt\ncom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,125:1\n33#2,3:126\n*S KotlinDebug\n*F\n+ 1 MATextHintController.kt\ncom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController\n*L\n55#1:126,3\n*E\n"})
public final class MATextHintController {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MATextHintController.class, "hintState", "getHintState()Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;", 0))};
    private static final long HINT_ANIMATION_DURATION = 200;
    private static final float TRANSLATION_ORIGIN = 0.0f;
    private final float collapsedTextSize;
    private float expandedTextSize;

    @Nullable
    private AnimatorSet hintAnimation;

    @NotNull
    private KFunction<Unit> hintAnimationType;

    /* JADX INFO: renamed from: hintState$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty hintState;

    @NotNull
    private final TextView textHintView;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;", "", "<init>", "()V", "Collapsed", "Expanded", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState$Collapsed;", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState$Expanded;", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class HintState {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState$Collapsed;", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;", "editTextTop", "", "editTextPaddingTop", "<init>", "(FF)V", "getEditTextTop", "()F", "getEditTextPaddingTop", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Collapsed extends HintState {
            private final float editTextPaddingTop;
            private final float editTextTop;

            public Collapsed(float f, float f2) {
                super(null);
                this.editTextTop = f;
                this.editTextPaddingTop = f2;
            }

            public static /* synthetic */ Collapsed copy$default(Collapsed collapsed, float f, float f2, int i, Object obj) {
                if ((i & 1) != 0) {
                    f = collapsed.editTextTop;
                }
                if ((i & 2) != 0) {
                    f2 = collapsed.editTextPaddingTop;
                }
                return collapsed.copy(f, f2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final float getEditTextTop() {
                return this.editTextTop;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getEditTextPaddingTop() {
                return this.editTextPaddingTop;
            }

            @NotNull
            public final Collapsed copy(float editTextTop, float editTextPaddingTop) {
                return new Collapsed(editTextTop, editTextPaddingTop);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Collapsed)) {
                    return false;
                }
                Collapsed collapsed = (Collapsed) other;
                return Float.compare(this.editTextTop, collapsed.editTextTop) == 0 && Float.compare(this.editTextPaddingTop, collapsed.editTextPaddingTop) == 0;
            }

            public final float getEditTextPaddingTop() {
                return this.editTextPaddingTop;
            }

            public final float getEditTextTop() {
                return this.editTextTop;
            }

            public int hashCode() {
                return (Float.hashCode(this.editTextTop) * 31) + Float.hashCode(this.editTextPaddingTop);
            }

            @NotNull
            public String toString() {
                return "Collapsed(editTextTop=" + this.editTextTop + ", editTextPaddingTop=" + this.editTextPaddingTop + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState$Expanded;", "Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$HintState;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Expanded extends HintState {

            @NotNull
            public static final Expanded INSTANCE = new Expanded();

            private Expanded() {
                super(null);
            }
        }

        public /* synthetic */ HintState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private HintState() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController$OnCancelHintAnimationAnimatorListener;", "Landroid/animation/AnimatorListenerAdapter;", "finalTextSize", "", "finalTranslation", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/text/entry/MATextHintController;FF)V", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OnCancelHintAnimationAnimatorListener extends AnimatorListenerAdapter {
        private final float finalTextSize;
        private final float finalTranslation;

        public OnCancelHintAnimationAnimatorListener(float f, float f2) {
            this.finalTextSize = f;
            this.finalTranslation = f2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            MATextHintController.this.textHintView.setTextSize(0, this.finalTextSize);
            MATextHintController.this.textHintView.setTranslationY(this.finalTranslation);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.hyperion.text.entry.MATextHintController$setEnableHintAnimation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Float, Float, Unit> {
        AnonymousClass1(Object obj) {
            super(2, obj, MATextHintController.class, "translateAndScaleWithAnimation", "translateAndScaleWithAnimation(FF)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2) {
            ((MATextHintController) ((CallableReference) this).receiver).translateAndScaleWithAnimation(f, f2);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.hyperion.text.entry.MATextHintController$setEnableHintAnimation$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Float, Float, Unit> {
        AnonymousClass2(Object obj) {
            super(2, obj, MATextHintController.class, "translateAndScaleWithoutAnimation", "translateAndScaleWithoutAnimation(FF)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2) {
            ((MATextHintController) ((CallableReference) this).receiver).translateAndScaleWithoutAnimation(f, f2);
        }
    }

    public MATextHintController(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textHintView");
        this.textHintView = textView;
        this.collapsedTextSize = textView.getContext().getResources().getDimension(R.dimen.font_size_12);
        this.expandedTextSize = textView.getTextSize();
        this.hintAnimationType = new MATextHintController$hintAnimationType$1(this);
        Delegates delegates = Delegates.INSTANCE;
        final HintState.Expanded expanded = HintState.Expanded.INSTANCE;
        this.hintState = new ObservableProperty<HintState>(expanded) { // from class: com.disney.wdpro.ma.support.hyperion.text.entry.MATextHintController$special$$inlined$observable$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            protected void afterChange(KProperty<?> property, MATextHintController.HintState oldValue, MATextHintController.HintState newValue) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(property, "property");
                MATextHintController.HintState hintState = newValue;
                if (Intrinsics.areEqual(oldValue, hintState)) {
                    return;
                }
                this.handleHintState(hintState);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleHintState(HintState state) throws NoWhenBranchMatchedException {
        if (state instanceof HintState.Collapsed) {
            HintState.Collapsed collapsed = (HintState.Collapsed) state;
            this.hintAnimationType.invoke(Float.valueOf((((collapsed.getEditTextTop() + collapsed.getEditTextPaddingTop()) + this.textHintView.getPaddingBottom()) + this.textHintView.getTop()) - this.textHintView.getBottom()), Float.valueOf(this.collapsedTextSize));
        } else {
            if (!Intrinsics.areEqual(state, HintState.Expanded.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this.hintAnimationType.invoke(Float.valueOf(0.0f), Float.valueOf(this.expandedTextSize));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void translateAndScaleWithAnimation(float translateY, float finalTextSize) {
        TextView textView = this.textHintView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, textView.getTranslationY(), translateY);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.textHintView.getTextSize(), finalTextSize);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.ma.support.hyperion.text.entry.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MATextHintController.translateAndScaleWithAnimation$lambda$0$0(this.a, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(HINT_ANIMATION_DURATION);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.play(objectAnimatorOfFloat).with(valueAnimatorOfFloat);
        animatorSet.start();
        this.hintAnimation = animatorSet;
        animatorSet.removeAllListeners();
        AnimatorSet animatorSet2 = this.hintAnimation;
        if (animatorSet2 != null) {
            animatorSet2.addListener(new OnCancelHintAnimationAnimatorListener(finalTextSize, translateY));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void translateAndScaleWithAnimation$lambda$0$0(MATextHintController mATextHintController, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animation");
        TextView textView = mATextHintController.textHintView;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setTextSize(0, ((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void translateAndScaleWithoutAnimation(float translateY, float finalTextSize) {
        this.textHintView.setTranslationY(translateY);
        this.textHintView.setTextSize(finalTextSize);
    }

    public final void cancelHintAnimation() {
        AnimatorSet animatorSet = this.hintAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @NotNull
    public final HintState getHintState() {
        return (HintState) this.hintState.getValue(this, $$delegatedProperties[0]);
    }

    public final void setEnableHintAnimation(boolean enable) {
        this.hintAnimationType = enable ? new AnonymousClass1(this) : new AnonymousClass2(this);
    }

    public final void setHintAppearance(int hintTextStyle) {
        this.textHintView.setTextAppearance(hintTextStyle);
        this.expandedTextSize = this.textHintView.getTextSize();
    }

    public final void setHintState(@NotNull HintState hintState) {
        Intrinsics.checkNotNullParameter(hintState, "<set-?>");
        this.hintState.setValue(this, $$delegatedProperties[0], hintState);
    }

    public final void setHintText(@Nullable String hintText) {
        this.textHintView.setText(hintText);
        this.textHintView.setVisibility((hintText == null || hintText.length() == 0) ? 8 : 0);
    }
}
