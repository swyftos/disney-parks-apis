package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "titleTextView", "Landroid/widget/TextView;", "confirmFadeIn", "Landroid/animation/ValueAnimator;", "onConfirmActionListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView$OnConfirmActionListener;", "init", "", "setOnConfirmActionListener", "onConfirmationViewListener", "show", "Companion", "OnConfirmActionListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallToActionView extends LinearLayout {
    private static final int NO_RESOURCE_FOUND = -1;
    private ValueAnimator confirmFadeIn;

    @Nullable
    private OnConfirmActionListener onConfirmActionListener;
    private TextView titleTextView;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/CallToActionView$OnConfirmActionListener;", "", "onPositiveButtonClicked", "", "onNegativeButtonClicked", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnConfirmActionListener {
        void onNegativeButtonClicked();

        void onPositiveButtonClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CallToActionView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.item_confirm_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.confirm_view_title_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById;
        TextView textView = (TextView) findViewById(R.id.confirm_button_yes);
        TextView textView2 = (TextView) findViewById(R.id.confirm_button_no);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linear_layout_buttons_container);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.CallToActionView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CallToActionView_callToActionTitle, -1);
            if (resourceId != -1) {
                TextView textView3 = this.titleTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                    textView3 = null;
                }
                textView3.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId, new String[0]));
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CallToActionView_callToActionYesTitle, -1);
            if (resourceId2 != -1) {
                String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId2, new String[0]);
                textView.setText(strResolveGlueTextFromRes);
                textView.setContentDescription(AccessibilityUtils.getContentPositionInSection(context, strResolveGlueTextFromRes, linearLayout.indexOfChild(textView), linearLayout.getChildCount() - 1, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.accessibility_button_suffix, new String[0])));
            }
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CallToActionView_callToActionNoTitle, -1);
            if (resourceId3 != -1) {
                String strResolveGlueTextFromRes2 = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId3, new String[0]);
                textView2.setText(strResolveGlueTextFromRes2);
                textView2.setContentDescription(AccessibilityUtils.getContentPositionInSection(context, strResolveGlueTextFromRes2, linearLayout.indexOfChild(textView2) + 1, linearLayout.getChildCount() - 1, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.accessibility_button_suffix, new String[0])));
            }
            typedArrayObtainStyledAttributes.recycle();
            ValueAnimator valueAnimatorFadeInAndVisibleAnimator$default = FriendUIViewUtils.fadeInAndVisibleAnimator$default(this, null, 2, null);
            valueAnimatorFadeInAndVisibleAnimator$default.setDuration(500L);
            valueAnimatorFadeInAndVisibleAnimator$default.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.CallToActionView$init$4$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    TextView textView4 = this.this$0.titleTextView;
                    TextView textView5 = null;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                        textView4 = null;
                    }
                    if (textView4.hasFocus()) {
                        return;
                    }
                    TextView textView6 = this.this$0.titleTextView;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
                    } else {
                        textView5 = textView6;
                    }
                    textView5.requestFocus();
                }
            });
            this.confirmFadeIn = valueAnimatorFadeInAndVisibleAnimator$default;
            final ValueAnimator valueAnimatorFadeOutAndGoneAnimator = FriendUIViewUtils.fadeOutAndGoneAnimator(this);
            valueAnimatorFadeOutAndGoneAnimator.setDuration(500L);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CallToActionView.init$lambda$5(valueAnimatorFadeOutAndGoneAnimator, this, view);
                }
            });
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CallToActionView.init$lambda$6(valueAnimatorFadeOutAndGoneAnimator, this, view);
                }
            });
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$5(ValueAnimator valueAnimator, CallToActionView callToActionView, View view) {
        valueAnimator.start();
        OnConfirmActionListener onConfirmActionListener = callToActionView.onConfirmActionListener;
        Intrinsics.checkNotNull(onConfirmActionListener);
        onConfirmActionListener.onPositiveButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$6(ValueAnimator valueAnimator, CallToActionView callToActionView, View view) {
        valueAnimator.start();
        OnConfirmActionListener onConfirmActionListener = callToActionView.onConfirmActionListener;
        Intrinsics.checkNotNull(onConfirmActionListener);
        onConfirmActionListener.onNegativeButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(CallToActionView callToActionView) {
        ValueAnimator valueAnimator = callToActionView.confirmFadeIn;
        if (valueAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmFadeIn");
            valueAnimator = null;
        }
        valueAnimator.start();
    }

    public final void setOnConfirmActionListener(@NotNull OnConfirmActionListener onConfirmationViewListener) {
        Intrinsics.checkNotNullParameter(onConfirmationViewListener, "onConfirmationViewListener");
        this.onConfirmActionListener = onConfirmationViewListener;
    }

    public final void show() {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.c
            @Override // java.lang.Runnable
            public final void run() {
                CallToActionView.show$lambda$0(this.a);
            }
        }, 500L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CallToActionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CallToActionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, attributeSet);
    }

    public /* synthetic */ CallToActionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
