package com.disney.wdpro.profile_ui.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.google.common.base.s;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010!\u001a\n  *\u0004\u0018\u00010\u001f0\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010!\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010$J)\u0010%\u001a\n  *\u0004\u0018\u00010\u001f0\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010\"J\u0017\u0010%\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010$J'\u0010+\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010\u001dJ\u001f\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0006H\u0007¢\u0006\u0004\b-\u0010\nJ\u001f\u00100\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006H\u0007¢\u0006\u0004\b0\u0010\nJ\u0017\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00102\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00104R\u0014\u00105\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u0002078\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00109¨\u0006;"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileUIViewUtils;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "resId", "", "setTextAppearance", "(Landroid/view/View;I)V", "Landroid/widget/TextView;", "textView", "", "text", "setText", "(Landroid/widget/TextView;Ljava/lang/String;)V", "setTextColor", "(Landroid/widget/TextView;I)V", "Landroid/widget/ImageView;", "imageView", "setImageDrawable", "(Landroid/widget/ImageView;I)V", "Landroid/view/Window;", "window", "setSoftInputStateHidden", "(Landroid/view/Window;)V", "setSoftInputStateVisible", "showKeyboard", "(Landroid/view/View;)V", "duration", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "getFadeOutAnimation", "(Landroid/view/View;I)Landroid/animation/ObjectAnimator;", "Landroid/view/animation/Animation;", "(I)Landroid/view/animation/Animation;", "getFadeInAnimation", "Lcom/disney/wdpro/support/accessibility/d;", "builder", "", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "fieldsWithErrors", "extractErrorMessages", "(Lcom/disney/wdpro/support/accessibility/d;Ljava/util/List;)Ljava/lang/String;", "animateExpand", "height", "endVisibility", "animateCollapse", "Landroid/animation/AnimatorListenerAdapter;", "getAnimatorListenerAdapter", "(Landroid/view/View;)Landroid/animation/AnimatorListenerAdapter;", "(Landroid/view/View;I)Landroid/animation/AnimatorListenerAdapter;", "EXTRA_RENDERED_VIEWS", "I", "", "FADEOUT_INVISIBLE", "F", "FADEOUT_VISIBLE", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileUIViewUtils {
    public static final int EXTRA_RENDERED_VIEWS = 2;
    public static final float FADEOUT_INVISIBLE = 0.0f;
    public static final float FADEOUT_VISIBLE = 1.0f;

    @NotNull
    public static final ProfileUIViewUtils INSTANCE = new ProfileUIViewUtils();

    private ProfileUIViewUtils() {
    }

    @JvmStatic
    public static final void animateCollapse(@NotNull View view, int endVisibility) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getVisibility() != endVisibility) {
            AnimatorSet animatorSetD = com.disney.wdpro.support.util.d.d(view);
            animatorSetD.addListener(INSTANCE.getAnimatorListenerAdapter(view, endVisibility));
            animatorSetD.start();
        }
    }

    @JvmStatic
    public static final void animateExpand(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AnimatorSet animatorSetE = com.disney.wdpro.support.util.d.e(view);
        animatorSetE.addListener(INSTANCE.getAnimatorListenerAdapter(view));
        animatorSetE.start();
    }

    @JvmStatic
    @NotNull
    public static final String extractErrorMessages(@NotNull com.disney.wdpro.support.accessibility.d builder, @Nullable List<? extends AbstractFloatLabelTextField> fieldsWithErrors) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        List<? extends AbstractFloatLabelTextField> list = fieldsWithErrors;
        if (list == null || list.isEmpty()) {
            return "";
        }
        for (AbstractFloatLabelTextField abstractFloatLabelTextField : fieldsWithErrors) {
            builder.k(R.string.accessibility_alert_prefix);
            builder.f(abstractFloatLabelTextField.getLastFiredErrorMessage());
        }
        String string = builder.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    private final AnimatorListenerAdapter getAnimatorListenerAdapter(View view) {
        return getAnimatorListenerAdapter(view, 0);
    }

    @JvmStatic
    public static final ObjectAnimator getFadeInAnimation(@Nullable View view, int duration) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(duration);
        return objectAnimatorOfFloat;
    }

    @JvmStatic
    public static final ObjectAnimator getFadeOutAnimation(@Nullable View view, int duration) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(duration);
        return objectAnimatorOfFloat;
    }

    @JvmStatic
    public static final void setImageDrawable(@NotNull ImageView imageView, int resId) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageDrawable(imageView.getContext().getResources().getDrawable(resId, imageView.getContext().getApplicationContext().getTheme()));
    }

    @JvmStatic
    public static final void setSoftInputStateHidden(@Nullable Window window) {
        if (window != null) {
            window.setSoftInputMode(2);
        }
    }

    @JvmStatic
    public static final void setSoftInputStateVisible(@Nullable Window window) {
        if (window != null) {
            window.setSoftInputMode(4);
        }
    }

    @JvmStatic
    public static final void setText(@NotNull TextView textView, @Nullable String text) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText(text);
        textView.setVisibility((text == null || text.length() == 0) ? 8 : 0);
    }

    @JvmStatic
    public static final void setTextAppearance(@NotNull View view, int resId) {
        Intrinsics.checkNotNullParameter(view, "view");
        s.p(view instanceof TextView, "The given View must be or inherit from TextView", new Object[0]);
        ((TextView) view).setTextAppearance(resId);
    }

    @JvmStatic
    public static final void setTextColor(@NotNull TextView view, int resId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextColor(androidx.core.content.a.getColor(view.getContext(), resId));
    }

    @JvmStatic
    public static final void showKeyboard(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInputFromWindow(view.getApplicationWindowToken(), 2, 0);
    }

    private final AnimatorListenerAdapter getAnimatorListenerAdapter(final View view, final int endVisibility) {
        return new AnimatorListenerAdapter() { // from class: com.disney.wdpro.profile_ui.utils.ProfileUIViewUtils.getAnimatorListenerAdapter.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                int visibility = view.getVisibility();
                int i = endVisibility;
                if (visibility != i) {
                    view.setVisibility(i);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                }
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final Animation getFadeInAnimation(int duration) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setDuration(duration);
        return alphaAnimation;
    }

    @JvmStatic
    @NotNull
    public static final Animation getFadeOutAnimation(int duration) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setDuration(duration);
        return alphaAnimation;
    }

    @JvmStatic
    public static final void animateExpand(@NotNull View view, int height) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (height <= 0) {
            animateExpand(view);
            return;
        }
        ValueAnimator valueAnimatorF = com.disney.wdpro.support.util.d.f(view, height);
        valueAnimatorF.addListener(INSTANCE.getAnimatorListenerAdapter(view));
        valueAnimatorF.start();
    }
}
