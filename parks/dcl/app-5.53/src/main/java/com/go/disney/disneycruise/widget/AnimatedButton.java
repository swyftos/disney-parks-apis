package com.go.disney.disneycruise.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$font;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimatedButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u000203J\u0010\u0010)\u001a\u0002002\b\u00104\u001a\u0004\u0018\u00010\"J\b\u00105\u001a\u000200H\u0002J\b\u00106\u001a\u000207H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/widget/AnimatedButton;", "Landroid/widget/Button;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "pushInScaleX", "", "pushInScaleY", "popOutScaleX", "popOutScaleY", "bounceInterpolator", "Lcom/go/disney/disneycruise/widget/BounceInterpolator;", "getBounceInterpolator", "()Lcom/go/disney/disneycruise/widget/BounceInterpolator;", "bounceInterpolator$delegate", "Lkotlin/Lazy;", "iconFont", "Landroid/graphics/Typeface;", "getIconFont", "()Landroid/graphics/Typeface;", "iconFont$delegate", "initialTypeface", "initialTextColor", "colorList", "Landroid/content/res/ColorStateList;", "getColorList", "()Landroid/content/res/ColorStateList;", "colorList$delegate", "iconCode", "", "iconColor", "value", "", "title", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "amplitude", "frequency", "animatorSet", "Landroid/animation/AnimatorSet;", "resetState", "", "setOnAnimationCompletedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "newTitle", "startAnimation", "performClick", "", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AnimatedButton extends Button {
    private float amplitude;
    private final AnimatorSet animatorSet;

    /* JADX INFO: renamed from: bounceInterpolator$delegate, reason: from kotlin metadata */
    private final Lazy bounceInterpolator;

    /* JADX INFO: renamed from: colorList$delegate, reason: from kotlin metadata */
    private final Lazy colorList;
    private float frequency;
    private String iconCode;
    private int iconColor;

    /* JADX INFO: renamed from: iconFont$delegate, reason: from kotlin metadata */
    private final Lazy iconFont;
    private int initialTextColor;
    private Typeface initialTypeface;
    private final float popOutScaleX;
    private final float popOutScaleY;
    private final float pushInScaleX;
    private final float pushInScaleY;
    private CharSequence title;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AnimatedButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatedButton(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pushInScaleX = 0.9f;
        this.pushInScaleY = 0.9f;
        this.popOutScaleX = 1.0f;
        this.popOutScaleY = 1.0f;
        this.bounceInterpolator = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.AnimatedButton$$ExternalSyntheticLambda0
            public final Object invoke() {
                return AnimatedButton.bounceInterpolator_delegate$lambda$0(this.f$0);
            }
        });
        this.iconFont = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.AnimatedButton$$ExternalSyntheticLambda1
            public final Object invoke() {
                return AnimatedButton.iconFont_delegate$lambda$1(context);
            }
        });
        Typeface typeface = getTypeface();
        Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
        this.initialTypeface = typeface;
        this.initialTextColor = getCurrentTextColor();
        this.colorList = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.widget.AnimatedButton$$ExternalSyntheticLambda2
            public final Object invoke() {
                return AnimatedButton.colorList_delegate$lambda$2(context);
            }
        });
        this.title = "";
        this.animatorSet = new AnimatorSet();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.AnimatedButton, 0, 0);
        try {
            this.iconCode = typedArrayObtainStyledAttributes.getString(R$styleable.AnimatedButton_iconCode);
            this.iconColor = typedArrayObtainStyledAttributes.getColor(R$styleable.AnimatedButton_iconColor, this.initialTextColor);
            CharSequence string = typedArrayObtainStyledAttributes.getString(R$styleable.AnimatedButton_title);
            if (string == null) {
                string = getText();
            }
            setTitle(string);
            this.amplitude = typedArrayObtainStyledAttributes.getFloat(R$styleable.AnimatedButton_amplitude, 0.5f);
            this.frequency = typedArrayObtainStyledAttributes.getFloat(R$styleable.AnimatedButton_frequency, 0.5f);
            typedArrayObtainStyledAttributes.recycle();
            resetState();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BounceInterpolator bounceInterpolator_delegate$lambda$0(AnimatedButton animatedButton) {
        return new BounceInterpolator(animatedButton.amplitude, animatedButton.frequency);
    }

    private final BounceInterpolator getBounceInterpolator() {
        return (BounceInterpolator) this.bounceInterpolator.getValue();
    }

    private final Typeface getIconFont() {
        return (Typeface) this.iconFont.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface iconFont_delegate$lambda$1(Context context) {
        return ResourcesCompat.getFont(context, R$font.peptasia);
    }

    private final ColorStateList getColorList() {
        return (ColorStateList) this.colorList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorStateList colorList_delegate$lambda$2(Context context) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}}, new int[]{ContextCompat.getColor(context, R$color.polaris_active_teal), ContextCompat.getColor(context, R$color.polaris_inactive_teal)});
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final void setTitle(CharSequence charSequence) {
        this.title = charSequence;
        setText(charSequence);
    }

    public final void resetState() {
        setTypeface(this.initialTypeface);
        setTextColor(getColorList());
        setText(this.title);
    }

    public final void setOnAnimationCompletedListener(final View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<AnimatedButton, Float>) View.SCALE_X, this.pushInScaleX, this.popOutScaleX);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<AnimatedButton, Float>) View.SCALE_Y, this.pushInScaleY, this.popOutScaleY);
        this.animatorSet.setDuration(400L);
        this.animatorSet.setInterpolator(getBounceInterpolator());
        this.animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.widget.AnimatedButton.setOnAnimationCompletedListener.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                listener.onClick(this);
            }
        });
    }

    public final void setTitle(String newTitle) {
        setTitle((CharSequence) newTitle);
    }

    private final void startAnimation() {
        setTypeface(getIconFont());
        setText(this.iconCode);
        setTextColor(this.iconColor);
        this.animatorSet.start();
    }

    @Override // android.view.View
    public boolean performClick() {
        startAnimation();
        return super.performClick();
    }
}
