package com.disney.wdpro.support.dashboard.countdown;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.facility.flex.r;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCountdownCardItem;
import com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.views.CountdownClockView;
import com.disney.wdpro.support.views.FlipTickerView;
import com.disney.wdpro.support.views.HyperionButton;
import h70.g;
import h70.j;
import h70.l;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 `2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001`B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0012\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u001d\u0010\u001a\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010\u001fJ%\u0010(\u001a\u00020'2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010)J-\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020'2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002¢\u0006\u0004\b-\u0010\rJ\u0019\u00100\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\u000b*\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¢\u0006\u0004\b4\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u0010F\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010G\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010DR\u0016\u0010H\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u0016\u0010I\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010DR\u0016\u0010J\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010DR\u0016\u0010K\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010DR\u0016\u0010L\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010DR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\u0016\u0010Q\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010R\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010>R\u0014\u0010S\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010>R\u0014\u0010T\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010>R\u0014\u0010U\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010>R\u0014\u0010V\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lcom/disney/wdpro/support/dashboard/countdown/TemplateViewHolderCountdownShowcase;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardViewItem", "", "bindSetupPrimaryCta", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "bindSetupSecondaryCta", "bindSetupLabels", "", "dateTimeInMillis", "bindInitVoiceOverEnabled", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;Ljava/lang/Long;)V", "countDownTimer", "Lcom/disney/wdpro/support/util/b;", "accessibilityUtil", "bindInitCountdownTimer", "(JLcom/disney/wdpro/support/dashboard/CardViewItem;Lcom/disney/wdpro/support/util/b;J)V", "bindSetupAccessibility", "setTextCountdownColorHex", "view", "setOnFocusChangeListener", "(Landroid/view/View;)V", "setSecondaryCtaToEnd", "()V", "setSecondaryCtaToStart", "cardItem", "setCountdownAccessibility", "(JLcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;)V", "startCountdownAnimation", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;Lcom/disney/wdpro/support/util/b;)V", "hideTextsActionsViewsAndCountdown", "Landroid/view/animation/TranslateAnimation;", "translateToTopAndFadeInAnimation", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;Lcom/disney/wdpro/support/util/b;)Landroid/view/animation/TranslateAnimation;", "translateYAfterImageToBottom", "translateImageToBottomAnimation", "(Landroid/view/animation/TranslateAnimation;Lcom/disney/wdpro/support/dashboard/CardViewItem;Lcom/disney/wdpro/support/util/b;)V", "showSubtitleAndActionsButtons", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "setSecondaryCtaProperties", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "setUpAction", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/CTA;)V", "bind", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "countdownActionsView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/support/views/HyperionButton;", "primaryCTAButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "Landroid/widget/TextView;", "secondaryCTAButton", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/views/CountdownClockView;", "countdownClockView", "Lcom/disney/wdpro/support/views/CountdownClockView;", "Lcom/disney/wdpro/support/views/FlipTickerView;", "daysUnits", "Lcom/disney/wdpro/support/views/FlipTickerView;", "daysTens", "daysHundreds", "secondsUnits", "secondsTens", "minutesUnits", "minutesTens", "hoursUnits", "hoursTens", "Landroid/widget/ImageView;", "backgroundCountdownImage", "Landroid/widget/ImageView;", "beforeImage", "afterImage", "daysLabel", "hoursLabel", "minutesLabel", "secondsLabel", "viewContainerAccessibilityCountdown", "Landroid/view/View;", "viewContainerAccessibilityText", "", "isCountdownStarted", "Z", "countdownFinished", "Ljava/lang/Runnable;", "initRunnable", "Ljava/lang/Runnable;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderCountdownShowcase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderCountdownShowcase.kt\ncom/disney/wdpro/support/dashboard/countdown/TemplateViewHolderCountdownShowcase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,504:1\n1#2:505\n*E\n"})
public final class TemplateViewHolderCountdownShowcase extends TemplateViewHolderShowcase<ShowcaseBaseCountdownCardItem> {
    private static final float ALPHA_STATE_ACTIVE = 1.0f;
    private static final long FADE_IN_ANIMATION_DURATION = 600;
    private static final long FADE_OUT_ANIMATION_DURATION = 450;
    private static final float START_ANIMATION_ALPHA = 0.0f;
    private static final long TRANSLATE_Y_ANIMATION_DURATION = 800;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private ImageView afterImage;

    @NotNull
    private ImageView backgroundCountdownImage;

    @NotNull
    private ImageView beforeImage;

    @NotNull
    private ConstraintLayout countdownActionsView;

    @NotNull
    private CountdownClockView countdownClockView;
    private boolean countdownFinished;

    @NotNull
    private FlipTickerView daysHundreds;

    @NotNull
    private final TextView daysLabel;

    @NotNull
    private FlipTickerView daysTens;

    @NotNull
    private FlipTickerView daysUnits;

    @NotNull
    private final TextView hoursLabel;

    @NotNull
    private FlipTickerView hoursTens;

    @NotNull
    private FlipTickerView hoursUnits;

    @Nullable
    private Runnable initRunnable;
    private boolean isCountdownStarted;

    @NotNull
    private final TextView minutesLabel;

    @NotNull
    private FlipTickerView minutesTens;

    @NotNull
    private FlipTickerView minutesUnits;

    @NotNull
    private HyperionButton primaryCTAButton;

    @NotNull
    private TextView secondaryCTAButton;

    @NotNull
    private final TextView secondsLabel;

    @NotNull
    private FlipTickerView secondsTens;

    @NotNull
    private FlipTickerView secondsUnits;

    @NotNull
    private final View viewContainerAccessibilityCountdown;

    @NotNull
    private final View viewContainerAccessibilityText;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderCountdownShowcase(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(g.countdown_clock_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.countdownClockView = (CountdownClockView) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(g.container_action_views);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.countdownActionsView = constraintLayoutFindViewById;
        View viewFindViewById2 = view.findViewById(g.view_container_accessibility_countdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.viewContainerAccessibilityCountdown = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(g.view_container_accessibility_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.viewContainerAccessibilityText = viewFindViewById3;
        setTxvwTitle((TextView) view.findViewById(g.tmp_txvw_title));
        setTxvwSubtitle((TextView) view.findViewById(g.tmp_txvw_subtitle));
        setActionsView((ActionsView) view.findViewById(g.tmpshowcase_vw_actions));
        View viewFindViewById4 = view.findViewById(g.days_units);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.daysUnits = (FlipTickerView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(g.days_tens);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.daysTens = (FlipTickerView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(g.days_hundreds);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.daysHundreds = (FlipTickerView) viewFindViewById6;
        Object objFindViewById = view.findViewById(g.primary_cta_button);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.primaryCTAButton = (HyperionButton) objFindViewById;
        View viewFindViewById7 = view.findViewById(g.secondary_cta_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.secondaryCTAButton = (TextView) viewFindViewById7;
        View viewFindViewById8 = this.countdownClockView.findViewById(g.days_text_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.daysLabel = (TextView) viewFindViewById8;
        View viewFindViewById9 = this.countdownClockView.findViewById(g.hours_text_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.hoursLabel = (TextView) viewFindViewById9;
        View viewFindViewById10 = this.countdownClockView.findViewById(g.minutes_text_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.minutesLabel = (TextView) viewFindViewById10;
        View viewFindViewById11 = this.countdownClockView.findViewById(g.seconds_text_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.secondsLabel = (TextView) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(g.blue_sky_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.backgroundCountdownImage = (ImageView) viewFindViewById12;
        View viewFindViewById13 = view.findViewById(g.before_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.beforeImage = (ImageView) viewFindViewById13;
        View viewFindViewById14 = view.findViewById(g.after_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.afterImage = (ImageView) viewFindViewById14;
        View viewFindViewById15 = view.findViewById(g.seconds_units);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.secondsUnits = (FlipTickerView) viewFindViewById15;
        View viewFindViewById16 = view.findViewById(g.seconds_tens);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.secondsTens = (FlipTickerView) viewFindViewById16;
        View viewFindViewById17 = view.findViewById(g.minutes_units);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.minutesUnits = (FlipTickerView) viewFindViewById17;
        View viewFindViewById18 = view.findViewById(g.minutes_tens);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.minutesTens = (FlipTickerView) viewFindViewById18;
        View viewFindViewById19 = view.findViewById(g.hours_units);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.hoursUnits = (FlipTickerView) viewFindViewById19;
        View viewFindViewById20 = view.findViewById(g.hours_tens);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.hoursTens = (FlipTickerView) viewFindViewById20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase, CardViewItem cardViewItem) {
        String imageRef;
        String imageRef2;
        String imageRef3;
        templateViewHolderCountdownShowcase.countdownFinished = false;
        Long eventStartDate = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getEventStartDate();
        com.disney.wdpro.facility.flex.b bVarR = com.disney.wdpro.facility.flex.b.r(((RecyclerView.g0) templateViewHolderCountdownShowcase).itemView.getContext());
        ((RecyclerView.g0) templateViewHolderCountdownShowcase).itemView.setImportantForAccessibility(2);
        if (bVarR.w()) {
            templateViewHolderCountdownShowcase.bindInitVoiceOverEnabled(cardViewItem, eventStartDate);
        }
        templateViewHolderCountdownShowcase.bindSetupPrimaryCta(cardViewItem);
        templateViewHolderCountdownShowcase.bindSetupSecondaryCta(cardViewItem);
        if (!templateViewHolderCountdownShowcase.countdownFinished) {
            templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.primaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta());
            templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.secondaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSecondaryCta());
        }
        templateViewHolderCountdownShowcase.bindSetupLabels(cardViewItem);
        templateViewHolderCountdownShowcase.setTextCountdownColorHex(cardViewItem);
        ImageDefinition imageDefinition = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getImageDefinition();
        if (imageDefinition != null && (imageRef3 = imageDefinition.getImageRef()) != null) {
            Context context = ((RecyclerView.g0) templateViewHolderCountdownShowcase).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            r.k(context, imageRef3, templateViewHolderCountdownShowcase.backgroundCountdownImage, null, null, false, null, 120, null);
        }
        ImageDefinition beforeImage = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImage();
        if (beforeImage != null && (imageRef2 = beforeImage.getImageRef()) != null) {
            Context context2 = ((RecyclerView.g0) templateViewHolderCountdownShowcase).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            r.k(context2, imageRef2, templateViewHolderCountdownShowcase.beforeImage, null, null, false, null, 120, null);
        }
        ImageDefinition afterImage = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterImage();
        if (afterImage != null && (imageRef = afterImage.getImageRef()) != null) {
            Context context3 = ((RecyclerView.g0) templateViewHolderCountdownShowcase).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            r.k(context3, imageRef, templateViewHolderCountdownShowcase.afterImage, null, null, false, null, 120, null);
            templateViewHolderCountdownShowcase.afterImage.setAlpha(0.0f);
        }
        if (eventStartDate != null) {
            long jLongValue = eventStartDate.longValue();
            if (!templateViewHolderCountdownShowcase.isCountdownStarted) {
                Intrinsics.checkNotNull(bVarR);
                templateViewHolderCountdownShowcase.bindInitCountdownTimer(jLongValue, cardViewItem, bVarR, eventStartDate.longValue());
            }
        }
        templateViewHolderCountdownShowcase.isCountdownStarted = true;
        if (bVarR.w()) {
            templateViewHolderCountdownShowcase.bindSetupAccessibility(cardViewItem);
        }
    }

    private final void bindInitCountdownTimer(long countDownTimer, final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, final com.disney.wdpro.facility.flex.b accessibilityUtil, final long dateTimeInMillis) {
        this.countdownClockView.j(countDownTimer, new CountdownClockView.d() { // from class: com.disney.wdpro.support.dashboard.countdown.c
            @Override // com.disney.wdpro.support.views.CountdownClockView.d
            public final void a() {
                TemplateViewHolderCountdownShowcase.bindInitCountdownTimer$lambda$0(this.a, cardViewItem, accessibilityUtil);
            }
        }, new CountdownClockView.b() { // from class: com.disney.wdpro.support.dashboard.countdown.d
            @Override // com.disney.wdpro.support.views.CountdownClockView.b
            public final void a() {
                TemplateViewHolderCountdownShowcase.bindInitCountdownTimer$lambda$1(accessibilityUtil, this, dateTimeInMillis, cardViewItem);
            }
        }, false, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getDigits());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindInitCountdownTimer$lambda$0(TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase, CardViewItem cardViewItem, com.disney.wdpro.facility.flex.b bVar) {
        Text text;
        Text text2;
        Text text3;
        if (!templateViewHolderCountdownShowcase.countdownFinished) {
            templateViewHolderCountdownShowcase.startCountdownAnimation(cardViewItem, bVar);
        }
        templateViewHolderCountdownShowcase.countdownFinished = true;
        CTA afterPrimaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
        String text4 = null;
        String text5 = (afterPrimaryCta == null || (text3 = afterPrimaryCta.getText()) == null) ? null : text3.getText();
        if (text5 == null || StringsKt.isBlank(text5)) {
            templateViewHolderCountdownShowcase.primaryCTAButton.setVisibility(8);
        } else {
            templateViewHolderCountdownShowcase.primaryCTAButton.setVisibility(0);
            AppCompatButton appCompatButton = templateViewHolderCountdownShowcase.primaryCTAButton;
            CTA afterPrimaryCta2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
            appCompatButton.setText((afterPrimaryCta2 == null || (text2 = afterPrimaryCta2.getText()) == null) ? null : text2.getText());
            CTA afterPrimaryCta3 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
            if (afterPrimaryCta3 != null) {
                templateViewHolderCountdownShowcase.primaryCTAButton.setButtonProperties(afterPrimaryCta3);
            }
        }
        CTA afterSecondaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta();
        if (afterSecondaryCta != null && (text = afterSecondaryCta.getText()) != null) {
            text4 = text.getText();
        }
        if (text4 == null || StringsKt.isBlank(text4)) {
            templateViewHolderCountdownShowcase.secondaryCTAButton.setVisibility(8);
        } else {
            templateViewHolderCountdownShowcase.secondaryCTAButton.setVisibility(0);
            templateViewHolderCountdownShowcase.setSecondaryCtaProperties(((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta());
            templateViewHolderCountdownShowcase.setSecondaryCtaToEnd();
        }
        templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.primaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta());
        templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.secondaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta());
        templateViewHolderCountdownShowcase.setOnFocusChangeListener(templateViewHolderCountdownShowcase.afterImage);
        templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.afterImage, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterModuleCta());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindInitCountdownTimer$lambda$1(com.disney.wdpro.facility.flex.b bVar, TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase, long j, CardViewItem cardViewItem) {
        if (bVar.w()) {
            templateViewHolderCountdownShowcase.setCountdownAccessibility(j, (ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem());
        }
    }

    private final void bindInitVoiceOverEnabled(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, Long dateTimeInMillis) {
        if (((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility() != null) {
            ImageView imageView = this.beforeImage;
            Text beforeImageAccessibility = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility();
            com.disney.wdpro.facility.flex.b.z(imageView, beforeImageAccessibility != null ? beforeImageAccessibility.getText() : null);
        }
        if (dateTimeInMillis != null) {
            this.viewContainerAccessibilityCountdown.requestFocus();
            this.viewContainerAccessibilityCountdown.sendAccessibilityEvent(8);
        }
        this.viewContainerAccessibilityText.requestFocus();
        this.viewContainerAccessibilityText.sendAccessibilityEvent(8);
        View view = this.viewContainerAccessibilityText;
        Text title = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getTitle();
        String accessibilityText = title != null ? title.getAccessibilityText() : null;
        Text subtitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSubtitle();
        com.disney.wdpro.facility.flex.b.z(view, accessibilityText, subtitle != null ? subtitle.getAccessibilityText() : null);
    }

    private final void bindSetupAccessibility(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        if (((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility() != null) {
            ImageView imageView = this.beforeImage;
            Text beforeImageAccessibility = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility();
            com.disney.wdpro.facility.flex.b.z(imageView, beforeImageAccessibility != null ? beforeImageAccessibility.getText() : null);
        }
        this.viewContainerAccessibilityText.requestFocus();
        this.viewContainerAccessibilityText.sendAccessibilityEvent(8);
        View view = this.viewContainerAccessibilityText;
        Text title = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getTitle();
        String accessibilityText = title != null ? title.getAccessibilityText() : null;
        Text subtitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSubtitle();
        com.disney.wdpro.facility.flex.b.z(view, accessibilityText, subtitle != null ? subtitle.getAccessibilityText() : null);
    }

    private final void bindSetupLabels(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Text days = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getDays();
        String text = days != null ? days.getText() : null;
        if (text != null && text.length() != 0) {
            Text hours = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getHours();
            String text2 = hours != null ? hours.getText() : null;
            if (text2 != null && text2.length() != 0) {
                Text minutes = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getMinutes();
                String text3 = minutes != null ? minutes.getText() : null;
                if (text3 != null && text3.length() != 0) {
                    Text seconds = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSeconds();
                    String text4 = seconds != null ? seconds.getText() : null;
                    if (text4 != null && text4.length() != 0) {
                        TextView textView = this.daysLabel;
                        Text days2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getDays();
                        textView.setText(days2 != null ? days2.getText() : null);
                        TextView textView2 = this.hoursLabel;
                        Text hours2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getHours();
                        textView2.setText(hours2 != null ? hours2.getText() : null);
                        TextView textView3 = this.minutesLabel;
                        Text minutes2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getMinutes();
                        textView3.setText(minutes2 != null ? minutes2.getText() : null);
                        TextView textView4 = this.secondsLabel;
                        Text seconds2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSeconds();
                        textView4.setText(seconds2 != null ? seconds2.getText() : null);
                        return;
                    }
                }
            }
        }
        this.daysLabel.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getText(l.countdown_clock_days));
        this.hoursLabel.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getText(l.countdown_clock_hours));
        this.minutesLabel.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getText(l.countdown_clock_mins));
        this.secondsLabel.setText(((RecyclerView.g0) this).itemView.getContext().getResources().getText(l.countdown_clock_secs));
    }

    private final void bindSetupPrimaryCta(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Text text;
        Text text2;
        CTA primaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta();
        CharSequence text3 = null;
        String text4 = (primaryCta == null || (text2 = primaryCta.getText()) == null) ? null : text2.getText();
        if (text4 == null || StringsKt.isBlank(text4)) {
            this.primaryCTAButton.setVisibility(8);
            setSecondaryCtaToStart();
            return;
        }
        this.primaryCTAButton.setVisibility(0);
        AppCompatButton appCompatButton = this.primaryCTAButton;
        CTA primaryCta2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta();
        if (primaryCta2 != null && (text = primaryCta2.getText()) != null) {
            text3 = text.getText();
        }
        appCompatButton.setText(text3);
        CTA primaryCta3 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta();
        if (primaryCta3 != null) {
            this.primaryCTAButton.setButtonProperties(primaryCta3);
        }
    }

    private final void bindSetupSecondaryCta(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Text text;
        CTA secondaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSecondaryCta();
        String text2 = (secondaryCta == null || (text = secondaryCta.getText()) == null) ? null : text.getText();
        if (text2 == null || StringsKt.isBlank(text2)) {
            this.secondaryCTAButton.setVisibility(8);
        } else {
            this.secondaryCTAButton.setVisibility(0);
            setSecondaryCtaProperties(((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSecondaryCta());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideTextsActionsViewsAndCountdown() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setDuration(FADE_OUT_ANIMATION_DURATION);
        TextView txvwTitle = getTxvwTitle();
        if (txvwTitle != null) {
            txvwTitle.setAnimation(alphaAnimation);
        }
        TextView txvwSubtitle = getTxvwSubtitle();
        if (txvwSubtitle != null) {
            txvwSubtitle.setAnimation(alphaAnimation);
        }
        this.countdownClockView.setAnimation(alphaAnimation);
        this.countdownActionsView.setAnimation(alphaAnimation);
        TextView txvwTitle2 = getTxvwTitle();
        if (txvwTitle2 != null) {
            txvwTitle2.setVisibility(4);
        }
        TextView txvwSubtitle2 = getTxvwSubtitle();
        if (txvwSubtitle2 != null) {
            txvwSubtitle2.setVisibility(4);
        }
        this.countdownClockView.setVisibility(8);
        this.countdownActionsView.setVisibility(8);
        this.beforeImage.setVisibility(8);
    }

    private final void setCountdownAccessibility(long dateTimeInMillis, ShowcaseBaseCountdownCardItem cardItem) {
        String accessibilityText;
        String accessibilityText2;
        String accessibilityText3;
        String accessibilityText4;
        long jCurrentTimeMillis = dateTimeInMillis - System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int days = (int) timeUnit.toDays(jCurrentTimeMillis);
        int hours = (int) (timeUnit.toHours(jCurrentTimeMillis) - TimeUnit.DAYS.toHours(timeUnit.toDays(jCurrentTimeMillis)));
        int minutes = (int) (timeUnit.toMinutes(jCurrentTimeMillis) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(jCurrentTimeMillis)));
        int seconds = (int) (timeUnit.toSeconds(jCurrentTimeMillis) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(jCurrentTimeMillis)));
        String quantityString = ((RecyclerView.g0) this).itemView.getContext().getResources().getQuantityString(j.days_number, days, Integer.valueOf(days));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String quantityString2 = ((RecyclerView.g0) this).itemView.getContext().getResources().getQuantityString(j.hours_number, hours, Integer.valueOf(hours));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
        String quantityString3 = ((RecyclerView.g0) this).itemView.getContext().getResources().getQuantityString(j.minutes_number, minutes, Integer.valueOf(minutes));
        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
        String quantityString4 = ((RecyclerView.g0) this).itemView.getContext().getResources().getQuantityString(j.seconds_number, seconds, Integer.valueOf(seconds));
        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
        Text days2 = cardItem.getDays();
        if (days2 != null && (accessibilityText4 = days2.getAccessibilityText()) != null) {
            String str = days + SpecialEventCommerceConstants.WHITESPACE + accessibilityText4;
            if (str != null) {
                quantityString = str;
            }
        }
        Text hours2 = cardItem.getHours();
        if (hours2 != null && (accessibilityText3 = hours2.getAccessibilityText()) != null) {
            String str2 = hours + SpecialEventCommerceConstants.WHITESPACE + accessibilityText3;
            if (str2 != null) {
                quantityString2 = str2;
            }
        }
        Text minutes2 = cardItem.getMinutes();
        if (minutes2 != null && (accessibilityText2 = minutes2.getAccessibilityText()) != null) {
            String str3 = minutes + SpecialEventCommerceConstants.WHITESPACE + accessibilityText2;
            if (str3 != null) {
                quantityString3 = str3;
            }
        }
        Text seconds2 = cardItem.getSeconds();
        if (seconds2 != null && (accessibilityText = seconds2.getAccessibilityText()) != null) {
            String str4 = seconds + SpecialEventCommerceConstants.WHITESPACE + accessibilityText;
            if (str4 != null) {
                quantityString4 = str4;
            }
        }
        String string = ((RecyclerView.g0) this).itemView.getContext().getResources().getString(l.accessibility_countdown_clock);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        com.disney.wdpro.facility.flex.b.z(this.viewContainerAccessibilityCountdown, m.e(string, new Object[]{quantityString, quantityString2, quantityString3, quantityString4}));
    }

    private final void setOnFocusChangeListener(View view) {
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.dashboard.countdown.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                TemplateViewHolderCountdownShowcase.setOnFocusChangeListener$lambda$0(view2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnFocusChangeListener$lambda$0(View view, boolean z) {
        if (z) {
            view.performClick();
        }
    }

    private final void setSecondaryCtaProperties(CTA cta) {
        if (cta != null) {
            int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[]{R.attr.state_enabled}};
            int iB = e0.b(((RecyclerView.g0) this).itemView.getContext(), cta.getDefaultColorHex(), h70.c.black);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{e0.b(((RecyclerView.g0) this).itemView.getContext(), cta.getDisabledColorHex(), h70.c.gray), e0.b(((RecyclerView.g0) this).itemView.getContext(), cta.getActiveColorHex(), h70.c.black), iB});
            TextView textView = this.secondaryCTAButton;
            textView.setText(cta.getText().getText());
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(l.accessibility_dashboard_button);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String accessibilityText = cta.getText().getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = cta.getText().getText();
            }
            textView.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{m.e(string, new Object[]{accessibilityText}), cta.getAccessibleHint()}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            textView.setTextColor(colorStateList);
            textView.setEnabled(cta.getEnabled());
            i.g(textView, colorStateList);
        }
    }

    private final void setSecondaryCtaToEnd() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        ConstraintLayout constraintLayout = this.countdownActionsView;
        cVar.p(constraintLayout);
        cVar.n(g.container_secondary_cta, 6);
        cVar.i(constraintLayout);
    }

    private final void setSecondaryCtaToStart() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        ConstraintLayout constraintLayout = this.countdownActionsView;
        cVar.p(constraintLayout);
        cVar.t(g.container_secondary_cta, 6, g.container_primary_cta, 6, 0);
        cVar.i(constraintLayout);
    }

    private final void setTextCountdownColorHex(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        TextView txvwTitle = getTxvwTitle();
        if (txvwTitle != null) {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Text title = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getTitle();
            txvwTitle.setTextColor(e0.b(context, title != null ? title.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
        }
        TextView txvwSubtitle = getTxvwSubtitle();
        if (txvwSubtitle != null) {
            Context context2 = ((RecyclerView.g0) this).itemView.getContext();
            Text subtitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSubtitle();
            txvwSubtitle.setTextColor(e0.b(context2, subtitle != null ? subtitle.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
        }
        TextView textView = this.daysLabel;
        Context context3 = ((RecyclerView.g0) this).itemView.getContext();
        Text days = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getDays();
        textView.setTextColor(e0.b(context3, days != null ? days.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
        TextView textView2 = this.hoursLabel;
        Context context4 = ((RecyclerView.g0) this).itemView.getContext();
        Text hours = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getHours();
        textView2.setTextColor(e0.b(context4, hours != null ? hours.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
        TextView textView3 = this.minutesLabel;
        Context context5 = ((RecyclerView.g0) this).itemView.getContext();
        Text minutes = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getMinutes();
        textView3.setTextColor(e0.b(context5, minutes != null ? minutes.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
        TextView textView4 = this.secondsLabel;
        Context context6 = ((RecyclerView.g0) this).itemView.getContext();
        Text seconds = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSeconds();
        textView4.setTextColor(e0.b(context6, seconds != null ? seconds.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
    }

    private final void setUpAction(View view, CTA cta) {
        if (cta != null) {
            setupAction(view, cta, this.actionHandler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSubtitleAndActionsButtons(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Text text;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setDuration(FADE_IN_ANIMATION_DURATION);
        TextView txvwSubtitle = getTxvwSubtitle();
        if (txvwSubtitle != null) {
            txvwSubtitle.setAnimation(alphaAnimation);
        }
        this.countdownActionsView.setAnimation(alphaAnimation);
        TextView txvwSubtitle2 = getTxvwSubtitle();
        CharSequence text2 = null;
        if (txvwSubtitle2 != null) {
            Text afterTitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterTitle();
            txvwSubtitle2.setText(afterTitle != null ? afterTitle.getText() : null);
        }
        TextView txvwSubtitle3 = getTxvwSubtitle();
        if (txvwSubtitle3 != null) {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Text afterTitle2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterTitle();
            txvwSubtitle3.setTextColor(e0.b(context, afterTitle2 != null ? afterTitle2.getTextColorHex() : null, h70.c.countdown_ticker_default_text_color));
        }
        AppCompatButton appCompatButton = this.primaryCTAButton;
        CTA afterPrimaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
        if (afterPrimaryCta != null && (text = afterPrimaryCta.getText()) != null) {
            text2 = text.getText();
        }
        appCompatButton.setText(text2);
        CTA afterPrimaryCta2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
        if (afterPrimaryCta2 != null) {
            this.primaryCTAButton.setButtonProperties(afterPrimaryCta2);
        }
        setSecondaryCtaProperties(((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta());
        TextView txvwSubtitle4 = getTxvwSubtitle();
        if (txvwSubtitle4 != null) {
            txvwSubtitle4.setVisibility(0);
        }
        this.countdownActionsView.setVisibility(0);
        CharSequence text3 = this.primaryCTAButton.getText();
        if (text3 == null || StringsKt.isBlank(text3)) {
            setSecondaryCtaToStart();
        } else {
            setSecondaryCtaToEnd();
        }
    }

    private final void startCountdownAnimation(final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, final com.disney.wdpro.facility.flex.b accessibilityUtil) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(((RecyclerView.g0) this).itemView.getContext(), h70.a.move_up_before_image);
        final Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(((RecyclerView.g0) this).itemView.getContext(), h70.a.move_countdown);
        this.beforeImage.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase.startCountdownAnimation.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                TemplateViewHolderCountdownShowcase.this.countdownClockView.startAnimation(animationLoadAnimation2);
                TemplateViewHolderCountdownShowcase.this.afterImage.setAnimation(TemplateViewHolderCountdownShowcase.this.translateToTopAndFadeInAnimation(cardViewItem, accessibilityUtil));
                TemplateViewHolderCountdownShowcase.this.hideTextsActionsViewsAndCountdown();
            }
        });
    }

    private final void translateImageToBottomAnimation(TranslateAnimation translateYAfterImageToBottom, final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, final com.disney.wdpro.facility.flex.b accessibilityUtil) {
        translateYAfterImageToBottom.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase.translateImageToBottomAnimation.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, TemplateViewHolderCountdownShowcase.this.backgroundCountdownImage.getHeight(), 0.0f);
                translateAnimation.setFillAfter(true);
                translateAnimation.setInterpolator(new AccelerateInterpolator());
                translateAnimation.setDuration(TemplateViewHolderCountdownShowcase.TRANSLATE_Y_ANIMATION_DURATION);
                final TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase = TemplateViewHolderCountdownShowcase.this;
                final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem2 = cardViewItem;
                final com.disney.wdpro.facility.flex.b bVar = accessibilityUtil;
                translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase$translateImageToBottomAnimation$1$onAnimationEnd$1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation2) {
                        templateViewHolderCountdownShowcase.showSubtitleAndActionsButtons(cardViewItem2);
                        if (bVar.w()) {
                            templateViewHolderCountdownShowcase.viewContainerAccessibilityText.requestFocus();
                            templateViewHolderCountdownShowcase.viewContainerAccessibilityText.sendAccessibilityEvent(8);
                            View view = templateViewHolderCountdownShowcase.viewContainerAccessibilityText;
                            Text afterTitle = ((ShowcaseBaseCountdownCardItem) cardViewItem2.getCardItem()).getAfterTitle();
                            com.disney.wdpro.facility.flex.b.z(view, afterTitle != null ? afterTitle.getAccessibilityText() : null);
                            ImageView imageView = templateViewHolderCountdownShowcase.afterImage;
                            Text afterImageAccessibility = ((ShowcaseBaseCountdownCardItem) cardViewItem2.getCardItem()).getAfterImageAccessibility();
                            com.disney.wdpro.facility.flex.b.z(imageView, afterImageAccessibility != null ? afterImageAccessibility.getText() : null);
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation2) {
                        templateViewHolderCountdownShowcase.afterImage.setVisibility(0);
                        templateViewHolderCountdownShowcase.afterImage.setAlpha(1.0f);
                    }
                });
                TemplateViewHolderCountdownShowcase.this.afterImage.setAnimation(translateAnimation);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation translateToTopAndFadeInAnimation(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, com.disney.wdpro.facility.flex.b accessibilityUtil) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, this.backgroundCountdownImage.getHeight());
        translateAnimation.setFillAfter(true);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setDuration(TRANSLATE_Y_ANIMATION_DURATION);
        translateImageToBottomAnimation(translateAnimation, cardViewItem, accessibilityUtil);
        return translateAnimation;
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        if (this.initRunnable == null) {
            this.initRunnable = new Runnable() { // from class: com.disney.wdpro.support.dashboard.countdown.a
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateViewHolderCountdownShowcase.bind$lambda$0(this.a, cardViewItem);
                }
            };
        }
        ((RecyclerView.g0) this).itemView.post(this.initRunnable);
    }
}
