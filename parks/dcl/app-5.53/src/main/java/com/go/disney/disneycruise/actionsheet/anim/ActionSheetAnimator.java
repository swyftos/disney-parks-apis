package com.go.disney.disneycruise.actionsheet.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionSheetAnimator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007J\u001c\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J(\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001aH\u0002J\u001a\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\"\u001a\u00020\u001aH\u0002J*\u0010#\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100%J\u001a\u0010&\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010(\u001a\u00020\u001aH\u0002J\u0016\u0010)\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0017R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "bottom", "", "moveUpTranslation", "buttonRadiusCirclePx", "buttonRadiusRectanglePx", "buttonCircleDiameterPx", "buttonHeightPx", "buttonWidthPx", "screenWidthPx", "setNumberOfItems", "", "numberOfItems", "animateEntry", "button", "Landroid/widget/FrameLayout;", OnBoardMetricsAnalyticsConstants.ITEMS, "", "Landroid/view/View;", "morphActionSheetButton", "reverse", "", "resize", "Landroid/animation/ValueAnimator;", "view", "initialValue", "finalValue", "isWidth", "slideInBottom", "fadeIn", "animateExit", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function0;", "fade", "Landroid/animation/ObjectAnimator;", "isFadeIn", "moveUp", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nActionSheetAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetAnimator.kt\ncom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1557#2:209\n1628#2,3:210\n1557#2:213\n1628#2,3:214\n*S KotlinDebug\n*F\n+ 1 ActionSheetAnimator.kt\ncom/go/disney/disneycruise/actionsheet/anim/ActionSheetAnimator\n*L\n77#1:209\n77#1:210,3\n168#1:213\n168#1:214,3\n*E\n"})
public final class ActionSheetAnimator {
    private static final float FINAL_POSITION_ZERO = 0.0f;
    private int bottom;
    private int buttonCircleDiameterPx;
    private int buttonHeightPx;
    private int buttonRadiusCirclePx;
    private int buttonRadiusRectanglePx;
    private int buttonWidthPx;
    private final Context context;
    private int moveUpTranslation;
    private int screenWidthPx;
    public static final int $stable = 8;
    private static final float DAMPING_RATIO = 0.6f;
    private static final float STIFFNESS = 100.0f;
    private static final long MOVE_UP_DURATION = 200;
    private static final long SLIDE_OUT_DURATION = 300;
    private static final long BUTTON_MORPHING_DURATION = 300;
    private static final long BUTTON_TEXT_START_DELAY = 100;
    private static final int MOVE_UP_TO_ITEM_PROPORTION = 3;

    public ActionSheetAnimator(Context context) {
        this.context = context;
    }

    public final void setNumberOfItems(int numberOfItems) {
        Resources resources;
        Context context = this.context;
        if (context != null && (resources = context.getResources()) != null) {
            int dimension = (int) resources.getDimension(R$dimen.action_sheet_item_height);
            int dimension2 = (int) resources.getDimension(R$dimen.margin_xsmall_line_divider);
            this.buttonHeightPx = (int) resources.getDimension(R$dimen.action_sheet_close_button_height);
            this.bottom = ((dimension2 + dimension) * numberOfItems) + this.buttonHeightPx + ((int) resources.getDimension(R.dimen.margin_normal));
            this.moveUpTranslation = dimension / MOVE_UP_TO_ITEM_PROPORTION;
            this.buttonRadiusCirclePx = (int) resources.getDimension(R$dimen.action_sheet_button_radius_circle);
            this.buttonRadiusRectanglePx = (int) resources.getDimension(R$dimen.action_sheet_button_radius_rectangle);
            this.buttonCircleDiameterPx = (int) resources.getDimension(R$dimen.action_sheet_close_button_diameter_circle);
        }
        Context context2 = this.context;
        if (context2 != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Activity activity = (Activity) context2;
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            this.screenWidthPx = i;
            this.buttonWidthPx = i - (((int) activity.getResources().getDimension(R.dimen.margin_medium)) * 2);
        }
    }

    public final void animateEntry(final FrameLayout button, final List<? extends View> items) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(items, OnBoardMetricsAnalyticsConstants.ITEMS);
        button.post(new Runnable() { // from class: com.go.disney.disneycruise.actionsheet.anim.ActionSheetAnimator$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                ActionSheetAnimator.animateEntry$lambda$3(this.f$0, button, items);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void animateEntry$lambda$3(ActionSheetAnimator actionSheetAnimator, FrameLayout frameLayout, List list) throws NoWhenBranchMatchedException {
        actionSheetAnimator.morphActionSheetButton(frameLayout, false);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            actionSheetAnimator.slideInBottom((View) it.next(), true);
            arrayList.add(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void morphActionSheetButton(final FrameLayout button, boolean reverse) throws NoWhenBranchMatchedException {
        View childAt = button.getChildAt(0);
        Intrinsics.checkNotNull(childAt);
        ObjectAnimator objectAnimatorFade = fade(childAt, !reverse);
        if (!reverse) {
            childAt.setAlpha(0.0f);
            objectAnimatorFade.setStartDelay(BUTTON_TEXT_START_DELAY);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(button.getBackground(), "cornerRadius", reverse ? this.buttonRadiusRectanglePx : this.buttonRadiusCirclePx, reverse ? this.buttonRadiusCirclePx : this.buttonRadiusRectanglePx);
        ValueAnimator valueAnimatorResize = resize(button, button.getWidth(), reverse ? this.buttonCircleDiameterPx : this.screenWidthPx, true);
        ValueAnimator valueAnimatorResize2 = resize(button, button.getHeight(), reverse ? this.buttonCircleDiameterPx : this.buttonHeightPx, false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(BUTTON_MORPHING_DURATION);
        animatorSet.playTogether(objectAnimatorFade, objectAnimatorOfFloat, valueAnimatorResize, valueAnimatorResize2);
        if (!reverse) {
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.actionsheet.anim.ActionSheetAnimator.morphActionSheetButton.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ActionSheetAnimator actionSheetAnimator = ActionSheetAnimator.this;
                    FrameLayout frameLayout = button;
                    actionSheetAnimator.resize(frameLayout, frameLayout.getWidth(), ActionSheetAnimator.this.buttonWidthPx, true).start();
                }
            });
        }
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator resize(final View view, int initialValue, int finalValue, final boolean isWidth) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(initialValue, finalValue);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.go.disney.disneycruise.actionsheet.anim.ActionSheetAnimator$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ActionSheetAnimator.resize$lambda$4(view, isWidth, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resize$lambda$4(View view, boolean z, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (z) {
            layoutParams.width = iIntValue;
        } else {
            layoutParams.height = iIntValue;
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void slideInBottom(View view, boolean fadeIn) throws NoWhenBranchMatchedException {
        view.setY(this.bottom);
        view.setVisibility(0);
        SpringAnimation springAnimation = new SpringAnimation(view, DynamicAnimation.TRANSLATION_Y, FINAL_POSITION_ZERO);
        springAnimation.getSpring().setDampingRatio(DAMPING_RATIO);
        springAnimation.getSpring().setStiffness(STIFFNESS);
        springAnimation.start();
        if (fadeIn) {
            view.setAlpha(0.0f);
            ObjectAnimator objectAnimatorFade = fade(view, fadeIn);
            objectAnimatorFade.setDuration(SLIDE_OUT_DURATION);
            objectAnimatorFade.start();
        }
    }

    public final void animateExit(final FrameLayout button, final List<? extends View> items, final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(items, OnBoardMetricsAnalyticsConstants.ITEMS);
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        button.post(new Runnable() { // from class: com.go.disney.disneycruise.actionsheet.anim.ActionSheetAnimator$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                ActionSheetAnimator.animateExit$lambda$6(this.f$0, button, items, listener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void animateExit$lambda$6(ActionSheetAnimator actionSheetAnimator, FrameLayout frameLayout, List list, final Function0 function0) throws NoWhenBranchMatchedException {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        actionSheetAnimator.morphActionSheetButton(frameLayout, true);
        List<View> list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (View view : list2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.Y, actionSheetAnimator.bottom);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat);
            arrayList2.add(Boolean.valueOf(arrayList.add(actionSheetAnimator.fade(view, false))));
        }
        animatorSet.setDuration(SLIDE_OUT_DURATION);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.actionsheet.anim.ActionSheetAnimator$animateExit$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                function0.invoke();
            }
        });
        animatorSet.start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ObjectAnimator fade(View view, boolean isFadeIn) throws NoWhenBranchMatchedException {
        float f;
        if (isFadeIn) {
            f = 1.0f;
        } else {
            if (isFadeIn) {
                throw new NoWhenBranchMatchedException();
            }
            f = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        return objectAnimatorOfFloat;
    }

    public final void moveUp(FrameLayout button, View view) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, -this.moveUpTranslation);
        ValueAnimator valueAnimatorResize = resize(button, button.getWidth(), this.screenWidthPx, true);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(MOVE_UP_DURATION);
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorResize);
        animatorSet.start();
    }
}
