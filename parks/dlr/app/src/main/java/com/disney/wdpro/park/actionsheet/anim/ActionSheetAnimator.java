package com.disney.wdpro.park.actionsheet.anim;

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
import com.disney.wdpro.park.u6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n5.e;
import n5.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0007J.\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u000202012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020+\u0018\u000104J*\u00105\u001a\u00020+2\u0006\u0010.\u001a\u00020/2\u0006\u00106\u001a\u0002072\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020+\u0018\u000104H\u0002J:\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u0002072\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020+\u0018\u000104H\u0002J\u0010\u0010>\u001a\u00020+2\u0006\u0010:\u001a\u000202H\u0007J\u0010\u0010?\u001a\u00020+2\u0006\u0010:\u001a\u000202H\u0002J*\u0010@\u001a\u00020+2\u0006\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u000202012\f\u0010A\u001a\b\u0012\u0004\u0012\u00020+04J\u001a\u0010B\u001a\u00020C2\u0006\u0010:\u001a\u0002022\b\b\u0002\u0010D\u001a\u000207H\u0002J\u0016\u0010E\u001a\u00020+2\u0006\u0010.\u001a\u00020/2\u0006\u0010:\u001a\u000202R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR$\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR$\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR$\u0010\u001a\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001b\u0010\t\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR$\u0010\u001e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\rR$\u0010\"\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b#\u0010\t\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010\rR$\u0010&\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b'\u0010\t\u001a\u0004\b(\u0010\u000b\"\u0004\b)\u0010\r¨\u0006G"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "bottom", "", "getBottom$annotations", "()V", "getBottom", "()I", "setBottom", "(I)V", "moveUpTranslation", "getMoveUpTranslation$annotations", "getMoveUpTranslation", "setMoveUpTranslation", "buttonRadiusCirclePx", "getButtonRadiusCirclePx$annotations", "getButtonRadiusCirclePx", "setButtonRadiusCirclePx", "buttonRadiusRectanglePx", "getButtonRadiusRectanglePx$annotations", "getButtonRadiusRectanglePx", "setButtonRadiusRectanglePx", "buttonCircleDiameterPx", "getButtonCircleDiameterPx$annotations", "getButtonCircleDiameterPx", "setButtonCircleDiameterPx", "buttonHeightPx", "getButtonHeightPx$annotations", "getButtonHeightPx", "setButtonHeightPx", "buttonWidthPx", "getButtonWidthPx$annotations", "getButtonWidthPx", "setButtonWidthPx", "screenWidthPx", "getScreenWidthPx$annotations", "getScreenWidthPx", "setScreenWidthPx", "setNumberOfItems", "", "numberOfItems", "animateEntry", "button", "Landroid/widget/FrameLayout;", "items", "", "Landroid/view/View;", "endListener", "Lkotlin/Function0;", "morphActionSheetButton", "reverse", "", "resize", "Landroid/animation/ValueAnimator;", "view", "initialValue", "finalValue", "isWidth", "slideInBottom", "fadeInView", "animateExit", "listener", "fade", "Landroid/animation/ObjectAnimator;", "isFadeIn", "moveUp", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionSheetAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetAnimator.kt\ncom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1869#2,2:235\n1869#2,2:237\n*S KotlinDebug\n*F\n+ 1 ActionSheetAnimator.kt\ncom/disney/wdpro/park/actionsheet/anim/ActionSheetAnimator\n*L\n89#1:235,2\n194#1:237,2\n*E\n"})
public final class ActionSheetAnimator {
    public static final long BUTTON_MORPHING_DURATION = 300;
    public static final long BUTTON_TEXT_START_DELAY = 100;
    public static final float DAMPING_RATIO = 0.6f;
    public static final float FINAL_POSITION_ZERO = 0.0f;
    public static final long MOVE_UP_DURATION = 200;
    public static final int MOVE_UP_TO_ITEM_PROPORTION = 3;
    public static final long SLIDE_OUT_DURATION = 300;
    public static final float STIFFNESS = 100.0f;
    private int bottom;
    private int buttonCircleDiameterPx;
    private int buttonHeightPx;
    private int buttonRadiusCirclePx;
    private int buttonRadiusRectanglePx;
    private int buttonWidthPx;

    @Nullable
    private final Context context;
    private int moveUpTranslation;
    private int screenWidthPx;
    public static final int $stable = 8;

    public ActionSheetAnimator(@Nullable Context context) {
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void animateEntry$default(ActionSheetAnimator actionSheetAnimator, FrameLayout frameLayout, List list, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        actionSheetAnimator.animateEntry(frameLayout, list, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void animateEntry$lambda$0(ActionSheetAnimator actionSheetAnimator, FrameLayout frameLayout, Function0 function0, List list) throws NoWhenBranchMatchedException {
        actionSheetAnimator.morphActionSheetButton(frameLayout, false, function0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            actionSheetAnimator.slideInBottom(view);
            actionSheetAnimator.fadeInView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void animateExit$lambda$0(ActionSheetAnimator actionSheetAnimator, FrameLayout frameLayout, List list, final Function0 function0) throws NoWhenBranchMatchedException {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        morphActionSheetButton$default(actionSheetAnimator, frameLayout, true, null, 4, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.Y, actionSheetAnimator.bottom);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat);
            arrayList.add(actionSheetAnimator.fade(view, false));
        }
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator$animateExit$1$2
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
            f = FINAL_POSITION_ZERO;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        return objectAnimatorOfFloat;
    }

    static /* synthetic */ ObjectAnimator fade$default(ActionSheetAnimator actionSheetAnimator, View view, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return actionSheetAnimator.fade(view, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fadeInView(View view) throws NoWhenBranchMatchedException {
        view.setAlpha(FINAL_POSITION_ZERO);
        ObjectAnimator objectAnimatorFade = fade(view, true);
        objectAnimatorFade.setDuration(300L);
        objectAnimatorFade.start();
    }

    public static /* synthetic */ void getBottom$annotations() {
    }

    public static /* synthetic */ void getButtonCircleDiameterPx$annotations() {
    }

    public static /* synthetic */ void getButtonHeightPx$annotations() {
    }

    public static /* synthetic */ void getButtonRadiusCirclePx$annotations() {
    }

    public static /* synthetic */ void getButtonRadiusRectanglePx$annotations() {
    }

    public static /* synthetic */ void getButtonWidthPx$annotations() {
    }

    public static /* synthetic */ void getMoveUpTranslation$annotations() {
    }

    public static /* synthetic */ void getScreenWidthPx$annotations() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void morphActionSheetButton(final FrameLayout button, boolean reverse, final Function0<Unit> endListener) throws NoWhenBranchMatchedException {
        View childAt = button.getChildAt(0);
        Intrinsics.checkNotNull(childAt);
        ObjectAnimator objectAnimatorFade = fade(childAt, !reverse);
        if (!reverse) {
            childAt.setAlpha(FINAL_POSITION_ZERO);
            objectAnimatorFade.setStartDelay(100L);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(button.getBackground(), "cornerRadius", reverse ? this.buttonRadiusRectanglePx : this.buttonRadiusCirclePx, reverse ? this.buttonRadiusCirclePx : this.buttonRadiusRectanglePx);
        ValueAnimator valueAnimatorResize$default = resize$default(this, button, button.getWidth(), reverse ? this.buttonCircleDiameterPx : this.screenWidthPx, true, null, 16, null);
        ValueAnimator valueAnimatorResize$default2 = resize$default(this, button, button.getHeight(), reverse ? this.buttonCircleDiameterPx : this.buttonHeightPx, false, null, 16, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.playTogether(objectAnimatorFade, objectAnimatorOfFloat, valueAnimatorResize$default, valueAnimatorResize$default2);
        if (!reverse) {
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator.morphActionSheetButton.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ActionSheetAnimator actionSheetAnimator = ActionSheetAnimator.this;
                    FrameLayout frameLayout = button;
                    actionSheetAnimator.resize(frameLayout, frameLayout.getWidth(), ActionSheetAnimator.this.getButtonWidthPx(), true, endListener).start();
                }
            });
        }
        animatorSet.start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void morphActionSheetButton$default(ActionSheetAnimator actionSheetAnimator, FrameLayout frameLayout, boolean z, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            function0 = null;
        }
        actionSheetAnimator.morphActionSheetButton(frameLayout, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator resize(final View view, int initialValue, int finalValue, final boolean isWidth, final Function0<Unit> endListener) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(initialValue, finalValue);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.park.actionsheet.anim.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ActionSheetAnimator.resize$lambda$0(view, isWidth, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator.resize.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function0 = endListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ValueAnimator resize$default(ActionSheetAnimator actionSheetAnimator, View view, int i, int i2, boolean z, Function0 function0, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            function0 = null;
        }
        return actionSheetAnimator.resize(view, i, i2, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resize$lambda$0(View view, boolean z, ValueAnimator valueAnimator) {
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

    public final void animateEntry(@NotNull final FrameLayout button, @NotNull final List<? extends View> items, @Nullable final Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(items, "items");
        button.post(new Runnable() { // from class: com.disney.wdpro.park.actionsheet.anim.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                ActionSheetAnimator.animateEntry$lambda$0(this.a, button, endListener, items);
            }
        });
    }

    public final void animateExit(@NotNull final FrameLayout button, @NotNull final List<? extends View> items, @NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(listener, "listener");
        button.post(new Runnable() { // from class: com.disney.wdpro.park.actionsheet.anim.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                ActionSheetAnimator.animateExit$lambda$0(this.a, button, items, listener);
            }
        });
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getButtonCircleDiameterPx() {
        return this.buttonCircleDiameterPx;
    }

    public final int getButtonHeightPx() {
        return this.buttonHeightPx;
    }

    public final int getButtonRadiusCirclePx() {
        return this.buttonRadiusCirclePx;
    }

    public final int getButtonRadiusRectanglePx() {
        return this.buttonRadiusRectanglePx;
    }

    public final int getButtonWidthPx() {
        return this.buttonWidthPx;
    }

    public final int getMoveUpTranslation() {
        return this.moveUpTranslation;
    }

    public final int getScreenWidthPx() {
        return this.screenWidthPx;
    }

    public final void moveUp(@NotNull FrameLayout button, @NotNull View view) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, -this.moveUpTranslation);
        ValueAnimator valueAnimatorResize$default = resize$default(this, button, button.getWidth(), this.screenWidthPx, true, null, 16, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorResize$default);
        animatorSet.start();
    }

    public final void setBottom(int i) {
        this.bottom = i;
    }

    public final void setButtonCircleDiameterPx(int i) {
        this.buttonCircleDiameterPx = i;
    }

    public final void setButtonHeightPx(int i) {
        this.buttonHeightPx = i;
    }

    public final void setButtonRadiusCirclePx(int i) {
        this.buttonRadiusCirclePx = i;
    }

    public final void setButtonRadiusRectanglePx(int i) {
        this.buttonRadiusRectanglePx = i;
    }

    public final void setButtonWidthPx(int i) {
        this.buttonWidthPx = i;
    }

    public final void setMoveUpTranslation(int i) {
        this.moveUpTranslation = i;
    }

    public final void setNumberOfItems(int numberOfItems) {
        Resources resources;
        Context context = this.context;
        if (context != null && (resources = context.getResources()) != null) {
            int dimensionPixelSize = resources.getDimensionPixelSize(u6.action_sheet_item_height);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(u6.margin_xsmall_line_divider);
            this.buttonHeightPx = resources.getDimensionPixelSize(u6.action_sheet_close_button_height);
            this.bottom = ((dimensionPixelSize2 + dimensionPixelSize) * numberOfItems) + this.buttonHeightPx + resources.getDimensionPixelSize(u6.margin_normal);
            this.moveUpTranslation = dimensionPixelSize / 3;
            this.buttonRadiusCirclePx = resources.getDimensionPixelSize(u6.action_sheet_button_radius_circle);
            this.buttonRadiusRectanglePx = resources.getDimensionPixelSize(u6.action_sheet_button_radius_rectangle);
            this.buttonCircleDiameterPx = resources.getDimensionPixelSize(u6.action_sheet_close_button_diameter_circle);
        }
        Context context2 = this.context;
        if (context2 != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Activity activity = (Activity) context2;
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            this.screenWidthPx = i;
            this.buttonWidthPx = i - (activity.getResources().getDimensionPixelSize(u6.margin_medium) * 2);
        }
    }

    public final void setScreenWidthPx(int i) {
        this.screenWidthPx = i;
    }

    public final void slideInBottom(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setY(this.bottom);
        view.setVisibility(0);
        i iVar = new i(view, e.o, FINAL_POSITION_ZERO);
        iVar.v().f(0.6f);
        iVar.v().h(100.0f);
        iVar.q();
    }
}
