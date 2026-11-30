package com.disney.wdpro.ma.orion.ui.experiences.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.a;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import e80.c;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\r2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b \u0010\u001cJ3\u0010'\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b)\u0010\u001cR\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R$\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/views/OrionExperiencesPtrHeader;", "Landroid/widget/FrameLayout;", "Le80/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "()V", "", "textToAnnounce", "sendAnnouncementEvent", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ptrScreenContentStates", "setScreenContent", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshComplete", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "getLastUpdatedText", "()Ljava/lang/String;", "onUIRefreshPrepare", "onUIRefreshBegin", "", "isUnderTouch", "", OrionCommonAnalyticsConstants.KEY_STATUS, "Lcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;)V", "onUIReset", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "ptrLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Ljava/util/Map;", "Ljava/time/LocalDateTime;", "lastUpdate", "Ljava/time/LocalDateTime;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperiencesPtrHeader extends FrameLayout implements c {

    @NotNull
    private static final String PTR_LOADER_TAG = "OrionExperiencesPtrLoader";

    @Nullable
    private LocalDateTime lastUpdate;
    private TextView messageTextView;
    private VistaRadialLoader ptrLoader;

    @Nullable
    private Map<String, TextWithAccessibility> ptrScreenContentStates;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionExperiencesPtrHeader(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    private final void initView() {
        VistaRadialLoader vistaRadialLoader = null;
        View viewInflate = View.inflate(getContext(), R.layout.orion_tipboard_ptr_header, null);
        View viewFindViewById = viewInflate.findViewById(R.id.loaderTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.messageTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ptrLoader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        VistaRadialLoader vistaRadialLoader2 = (VistaRadialLoader) viewFindViewById2;
        this.ptrLoader = vistaRadialLoader2;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        vistaRadialLoader.i(new g((String) null, (i) null, h.SMALL, (f) null, d.LOTTIE, (Function0) null, (Function0) null, OppErrorCodes.SERVICES_ERROR_RETRYABLE, (DefaultConstructorMarker) null), new a(PTR_LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionExperiencesPtrHeader.class).getSimpleName(), t.c.MA, t.b.PARTIAL, (Map) null, 16, (DefaultConstructorMarker) null));
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2, 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAnnouncementEvent(String textToAnnounce) {
        Object systemService = getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(OrionExperiencesPtrHeader.class.getName());
            accessibilityEventObtain.setPackageName(getContext().getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    @NotNull
    public final String getLastUpdatedText() {
        TextWithAccessibility textWithAccessibility;
        String text;
        LocalTime localTime;
        LocalDate localDate;
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        DateTimeFormatter monthDayYearPattern = dateTimeFormatterPatterns.getMonthDayYearPattern();
        DateTimeFormatter hourMinsAMPMPattern = dateTimeFormatterPatterns.getHourMinsAMPMPattern();
        LocalDateTime localDateTime = this.lastUpdate;
        String str = null;
        String str2 = (localDateTime == null || (localDate = localDateTime.toLocalDate()) == null) ? null : localDate.format(monthDayYearPattern);
        LocalDateTime localDateTime2 = this.lastUpdate;
        if (localDateTime2 != null && (localTime = localDateTime2.toLocalTime()) != null) {
            str = localTime.format(hourMinsAMPMPattern);
        }
        Map<String, TextWithAccessibility> map = this.ptrScreenContentStates;
        if (map == null || (textWithAccessibility = map.get("STAND_BY")) == null || (text = textWithAccessibility.getText()) == null) {
            return "";
        }
        String strReplace$default = StringsKt.replace$default(text, "{Date}", OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + str2 + " at " + str, false, 4, (Object) null);
        return strReplace$default == null ? "" : strReplace$default;
    }

    public void onUIPositionChange(@Nullable PtrBaseContainer frame, boolean isUnderTouch, byte status, @Nullable com.disney.wdpro.support.widget.pull_to_refresh.indicator.a ptrIndicator) {
    }

    public void onUIRefreshBegin(@Nullable PtrBaseContainer frame) {
        TextView textView = this.messageTextView;
        VistaRadialLoader vistaRadialLoader = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            textView = null;
        }
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader$onUIRefreshBegin$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Map map = this.this$0.ptrScreenContentStates;
                TextView textView2 = null;
                TextWithAccessibility textWithAccessibility = map != null ? (TextWithAccessibility) map.get("REFRESHING") : null;
                TextView textView3 = this.this$0.messageTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                textView3.setText(textWithAccessibility != null ? textWithAccessibility.getText() : null);
                String accessibilityText = textWithAccessibility != null ? textWithAccessibility.getAccessibilityText() : null;
                OrionExperiencesPtrHeader orionExperiencesPtrHeader = this.this$0;
                if (accessibilityText == null || accessibilityText.length() <= 0) {
                    TextView textView4 = this.this$0.messageTextView;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    } else {
                        textView2 = textView4;
                    }
                    accessibilityText = textView2.getText().toString();
                }
                orionExperiencesPtrHeader.sendAnnouncementEvent(accessibilityText);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView2 = this.this$0.messageTextView;
                View view = null;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView2 = null;
                }
                textView2.setText("");
                VistaRadialLoader vistaRadialLoader2 = this.this$0.ptrLoader;
                if (vistaRadialLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    vistaRadialLoader2 = null;
                }
                vistaRadialLoader2.stop();
                View view2 = this.this$0.ptrLoader;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    view = view2;
                }
                view.setVisibility(4);
            }
        });
        VistaRadialLoader vistaRadialLoader2 = this.ptrLoader;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        ObjectAnimator objectAnimatorG2 = com.disney.wdpro.support.util.d.g(vistaRadialLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader$onUIRefreshBegin$progressAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view = this.this$0.ptrLoader;
                VistaRadialLoader vistaRadialLoader3 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    view = null;
                }
                view.setVisibility(0);
                VistaRadialLoader vistaRadialLoader4 = this.this$0.ptrLoader;
                if (vistaRadialLoader4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    vistaRadialLoader3 = vistaRadialLoader4;
                }
                vistaRadialLoader3.u();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorG, objectAnimatorG2);
        animatorSet.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        animatorSet.start();
    }

    public void onUIRefreshComplete(@Nullable PtrBaseContainer frame) {
        this.lastUpdate = LocalDateTime.now();
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        TextView textView = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        ObjectAnimator objectAnimatorH = com.disney.wdpro.support.util.d.h(vistaRadialLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader$onUIRefreshComplete$progressDisappearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                VistaRadialLoader vistaRadialLoader2 = this.this$0.ptrLoader;
                View view = null;
                if (vistaRadialLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    vistaRadialLoader2 = null;
                }
                vistaRadialLoader2.stop();
                View view2 = this.this$0.ptrLoader;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    view = view2;
                }
                view.setVisibility(4);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorH, "createFadeOutObjectAnimator(...)");
        TextView textView2 = this.messageTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            textView2 = null;
        }
        ObjectAnimator objectAnimatorH2 = com.disney.wdpro.support.util.d.h(textView2, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader$onUIRefreshComplete$textDisappearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView3 = this.this$0.messageTextView;
                View view = null;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                textView3.setText("");
                View view2 = this.this$0.ptrLoader;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    view = view2;
                }
                view.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorH2, "createFadeOutObjectAnimator(...)");
        objectAnimatorH2.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        TextView textView3 = this.messageTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        } else {
            textView = textView3;
        }
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader$onUIRefreshComplete$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView4 = this.this$0.messageTextView;
                TextView textView5 = null;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView4 = null;
                }
                textView4.setText(this.this$0.getLastUpdatedText());
                OrionExperiencesPtrHeader orionExperiencesPtrHeader = this.this$0;
                TextView textView6 = orionExperiencesPtrHeader.messageTextView;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                } else {
                    textView5 = textView6;
                }
                orionExperiencesPtrHeader.sendAnnouncementEvent(textView5.getText().toString());
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorG, "createFadeInObjectAnimator(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorH, objectAnimatorH2, objectAnimatorG);
        animatorSet.start();
    }

    public void onUIRefreshPrepare(@Nullable PtrBaseContainer frame) {
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        TextView textView = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
        View view = this.ptrLoader;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            view = null;
        }
        view.setVisibility(4);
        if (this.lastUpdate != null) {
            TextView textView2 = this.messageTextView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            } else {
                textView = textView2;
            }
            ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.ma.orion.ui.experiences.views.OrionExperiencesPtrHeader$onUIRefreshPrepare$textAppearAnimator$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    TextView textView3 = this.this$0.messageTextView;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                        textView3 = null;
                    }
                    textView3.setText(this.this$0.getLastUpdatedText());
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    TextView textView3 = this.this$0.messageTextView;
                    View view2 = null;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                        textView3 = null;
                    }
                    textView3.setText("");
                    View view3 = this.this$0.ptrLoader;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    } else {
                        view2 = view3;
                    }
                    view2.setVisibility(8);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorG);
            animatorSet.start();
        }
    }

    public void onUIReset(@Nullable PtrBaseContainer frame) {
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
    }

    public final void setScreenContent(@NotNull Map<String, TextWithAccessibility> ptrScreenContentStates) {
        Intrinsics.checkNotNullParameter(ptrScreenContentStates, "ptrScreenContentStates");
        this.ptrScreenContentStates = ptrScreenContentStates;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionExperiencesPtrHeader(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionExperiencesPtrHeader(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        initView();
    }
}
