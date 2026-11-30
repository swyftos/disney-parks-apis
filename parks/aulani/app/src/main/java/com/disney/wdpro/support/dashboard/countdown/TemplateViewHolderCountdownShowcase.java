package com.disney.wdpro.support.dashboard.countdown;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCountdownCardItem;
import com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.CountdownClockView;
import com.disney.wdpro.support.views.FlipTickerView;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderCountdownShowcase.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001IB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0016J.\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020-H\u0002J%\u00101\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*2\b\u00100\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0002\u00102J\u0016\u00103\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0002J\u0016\u00104\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0002J\u0016\u00105\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0002J\u0016\u00106\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0002J\b\u00107\u001a\u00020(H\u0002J\u0018\u00108\u001a\u00020(2\u0006\u00100\u001a\u00020-2\u0006\u00109\u001a\u00020\u0002H\u0002J\u0010\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u0004H\u0002J\u0012\u0010<\u001a\u00020(2\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\b\u0010?\u001a\u00020(H\u0002J\b\u0010@\u001a\u00020(H\u0002J\u0016\u0010A\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0002J\u0016\u0010B\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0002J\u001e\u0010C\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010.\u001a\u00020/H\u0002J&\u0010D\u001a\u00020(2\u0006\u0010E\u001a\u00020F2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010.\u001a\u00020/H\u0002J\u001e\u0010G\u001a\u00020F2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010.\u001a\u00020/H\u0002J\u0016\u0010H\u001a\u00020(*\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010>H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/disney/wdpro/support/dashboard/countdown/TemplateViewHolderCountdownShowcase;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "afterImage", "Landroid/widget/ImageView;", "backgroundCountdownImage", "beforeImage", "countdownActionsView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "countdownClockView", "Lcom/disney/wdpro/support/views/CountdownClockView;", "countdownFinished", "", "daysHundreds", "Lcom/disney/wdpro/support/views/FlipTickerView;", "daysLabel", "Landroid/widget/TextView;", "daysTens", "daysUnits", "hoursLabel", "hoursTens", "hoursUnits", "initRunnable", "Ljava/lang/Runnable;", "isCountdownStarted", "minutesLabel", "minutesTens", "minutesUnits", "primaryCTAButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "secondaryCTAButton", "secondsLabel", "secondsTens", "secondsUnits", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "bindInitCountdownTimer", "countDownTimer", "", "accessibilityUtil", "Lcom/disney/wdpro/support/util/AccessibilityUtil;", "dateTimeInMillis", "bindInitVoiceOverEnabled", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;Ljava/lang/Long;)V", "bindSetupAccessibility", "bindSetupLabels", "bindSetupPrimaryCta", "bindSetupSecondaryCta", "hideTextsActionsViewsAndCountdown", "setCountdownAccessibility", "cardItem", "setOnFocusChangeListener", "view", "setSecondaryCtaProperties", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "setSecondaryCtaToEnd", "setSecondaryCtaToStart", "setTextCountdownColorHex", "showSubtitleAndActionsButtons", "startCountdownAnimation", "translateImageToBottomAnimation", "translateYAfterImageToBottom", "Landroid/view/animation/TranslateAnimation;", "translateToTopAndFadeInAnimation", "setUpAction", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderCountdownShowcase extends TemplateViewHolderShowcase<ShowcaseBaseCountdownCardItem> {
    private static final float ALPHA_STATE_ACTIVE = 1.0f;
    private static final long FADE_IN_ANIMATION_DURATION = 600;
    private static final long FADE_OUT_ANIMATION_DURATION = 450;
    private static final float START_ANIMATION_ALPHA = 0.0f;
    private static final long TRANSLATE_Y_ANIMATION_DURATION = 800;
    private final ActionHandler actionHandler;
    private ImageView afterImage;
    private ImageView backgroundCountdownImage;
    private ImageView beforeImage;
    private ConstraintLayout countdownActionsView;
    private CountdownClockView countdownClockView;
    private boolean countdownFinished;
    private FlipTickerView daysHundreds;
    private final TextView daysLabel;
    private FlipTickerView daysTens;
    private FlipTickerView daysUnits;
    private final TextView hoursLabel;
    private FlipTickerView hoursTens;
    private FlipTickerView hoursUnits;
    private Runnable initRunnable;
    private boolean isCountdownStarted;
    private final TextView minutesLabel;
    private FlipTickerView minutesTens;
    private FlipTickerView minutesUnits;
    private HyperionButton primaryCTAButton;
    private TextView secondaryCTAButton;
    private final TextView secondsLabel;
    private FlipTickerView secondsTens;
    private FlipTickerView secondsUnits;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderCountdownShowcase(View view, ActionHandler actionHandler) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        CountdownClockView countdownClockView = (CountdownClockView) view.findViewById(R.id.countdown_clock_view);
        Intrinsics.checkNotNullExpressionValue(countdownClockView, "itemView.countdown_clock_view");
        this.countdownClockView = countdownClockView;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.container_action_views);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "itemView.container_action_views");
        this.countdownActionsView = constraintLayoutFindViewById;
        setTxvwTitle((TextView) view.findViewById(R.id.tmp_txvw_title));
        setTxvwSubtitle((TextView) view.findViewById(R.id.tmp_txvw_subtitle));
        setActionsView((ActionsView) view.findViewById(R.id.tmpshowcase_vw_actions));
        FlipTickerView flipTickerView = (FlipTickerView) view.findViewById(R.id.days_units);
        Intrinsics.checkNotNullExpressionValue(flipTickerView, "itemView.days_units");
        this.daysUnits = flipTickerView;
        FlipTickerView flipTickerView2 = (FlipTickerView) view.findViewById(R.id.days_tens);
        Intrinsics.checkNotNullExpressionValue(flipTickerView2, "itemView.days_tens");
        this.daysTens = flipTickerView2;
        FlipTickerView flipTickerView3 = (FlipTickerView) view.findViewById(R.id.days_hundreds);
        Intrinsics.checkNotNullExpressionValue(flipTickerView3, "itemView.days_hundreds");
        this.daysHundreds = flipTickerView3;
        HyperionButton hyperionButton = (HyperionButton) view.findViewById(R.id.primary_cta_button);
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "itemView.primary_cta_button");
        this.primaryCTAButton = hyperionButton;
        TextView textView = (TextView) view.findViewById(R.id.secondary_cta_button);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.secondary_cta_button");
        this.secondaryCTAButton = textView;
        TextView textView2 = (TextView) ((CountdownClockView) view.findViewById(R.id.countdown_clock_view)).findViewById(R.id.days_text_label);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.countdown_clock_view.days_text_label");
        this.daysLabel = textView2;
        TextView textView3 = (TextView) ((CountdownClockView) view.findViewById(R.id.countdown_clock_view)).findViewById(R.id.hours_text_label);
        Intrinsics.checkNotNullExpressionValue(textView3, "itemView.countdown_clock_view.hours_text_label");
        this.hoursLabel = textView3;
        TextView textView4 = (TextView) ((CountdownClockView) view.findViewById(R.id.countdown_clock_view)).findViewById(R.id.minutes_text_label);
        Intrinsics.checkNotNullExpressionValue(textView4, "itemView.countdown_clock_view.minutes_text_label");
        this.minutesLabel = textView4;
        TextView textView5 = (TextView) ((CountdownClockView) view.findViewById(R.id.countdown_clock_view)).findViewById(R.id.seconds_text_label);
        Intrinsics.checkNotNullExpressionValue(textView5, "itemView.countdown_clock_view.seconds_text_label");
        this.secondsLabel = textView5;
        ImageView imageView = (ImageView) view.findViewById(R.id.blue_sky_bg);
        Intrinsics.checkNotNullExpressionValue(imageView, "itemView.blue_sky_bg");
        this.backgroundCountdownImage = imageView;
        ImageView imageView2 = (ImageView) view.findViewById(R.id.before_image);
        Intrinsics.checkNotNullExpressionValue(imageView2, "itemView.before_image");
        this.beforeImage = imageView2;
        ImageView imageView3 = (ImageView) view.findViewById(R.id.after_image);
        Intrinsics.checkNotNullExpressionValue(imageView3, "itemView.after_image");
        this.afterImage = imageView3;
        FlipTickerView flipTickerView4 = (FlipTickerView) view.findViewById(R.id.seconds_units);
        Intrinsics.checkNotNullExpressionValue(flipTickerView4, "itemView.seconds_units");
        this.secondsUnits = flipTickerView4;
        FlipTickerView flipTickerView5 = (FlipTickerView) view.findViewById(R.id.seconds_tens);
        Intrinsics.checkNotNullExpressionValue(flipTickerView5, "itemView.seconds_tens");
        this.secondsTens = flipTickerView5;
        FlipTickerView flipTickerView6 = (FlipTickerView) view.findViewById(R.id.minutes_units);
        Intrinsics.checkNotNullExpressionValue(flipTickerView6, "itemView.minutes_units");
        this.minutesUnits = flipTickerView6;
        FlipTickerView flipTickerView7 = (FlipTickerView) view.findViewById(R.id.minutes_tens);
        Intrinsics.checkNotNullExpressionValue(flipTickerView7, "itemView.minutes_tens");
        this.minutesTens = flipTickerView7;
        FlipTickerView flipTickerView8 = (FlipTickerView) view.findViewById(R.id.hours_units);
        Intrinsics.checkNotNullExpressionValue(flipTickerView8, "itemView.hours_units");
        this.hoursUnits = flipTickerView8;
        FlipTickerView flipTickerView9 = (FlipTickerView) view.findViewById(R.id.hours_tens);
        Intrinsics.checkNotNullExpressionValue(flipTickerView9, "itemView.hours_tens");
        this.hoursTens = flipTickerView9;
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        if (this.initRunnable == null) {
            this.initRunnable = new Runnable() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateViewHolderCountdownShowcase.bind$lambda$4(this.f$0, cardViewItem);
                }
            };
        }
        ((RecyclerView.ViewHolder) this).itemView.post(this.initRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4(TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase, CardViewItem cardViewItem) {
        String imageRef;
        String imageRef2;
        String imageRef3;
        Intrinsics.checkNotNullParameter(templateViewHolderCountdownShowcase, "this$0");
        Intrinsics.checkNotNullParameter(cardViewItem, "$cardViewItem");
        templateViewHolderCountdownShowcase.countdownFinished = false;
        Long eventStartDate = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getEventStartDate();
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.getContext());
        ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.setImportantForAccessibility(2);
        if (accessibilityUtil.isVoiceOverEnabled()) {
            templateViewHolderCountdownShowcase.bindInitVoiceOverEnabled(cardViewItem, eventStartDate);
        }
        templateViewHolderCountdownShowcase.bindSetupPrimaryCta(cardViewItem);
        templateViewHolderCountdownShowcase.bindSetupSecondaryCta(cardViewItem);
        if (!templateViewHolderCountdownShowcase.countdownFinished) {
            templateViewHolderCountdownShowcase.setUpAction((View) templateViewHolderCountdownShowcase.primaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta());
            templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.secondaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSecondaryCta());
        }
        templateViewHolderCountdownShowcase.bindSetupLabels(cardViewItem);
        templateViewHolderCountdownShowcase.setTextCountdownColorHex(cardViewItem);
        ImageDefinition imageDefinition = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getImageDefinition();
        if (imageDefinition != null && (imageRef3 = imageDefinition.getImageRef()) != null) {
            Context context = ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
            ImageUtils.loadImage$default(context, imageRef3, templateViewHolderCountdownShowcase.backgroundCountdownImage, (Integer) null, (Drawable) null, false, (Bitmap) null, 120, (Object) null);
        }
        ImageDefinition beforeImage = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImage();
        if (beforeImage != null && (imageRef2 = beforeImage.getImageRef()) != null) {
            Context context2 = ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
            ImageUtils.loadImage$default(context2, imageRef2, templateViewHolderCountdownShowcase.beforeImage, (Integer) null, (Drawable) null, false, (Bitmap) null, 120, (Object) null);
        }
        ImageDefinition afterImage = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterImage();
        if (afterImage != null && (imageRef = afterImage.getImageRef()) != null) {
            Context context3 = ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "itemView.context");
            ImageUtils.loadImage$default(context3, imageRef, templateViewHolderCountdownShowcase.afterImage, (Integer) null, (Drawable) null, false, (Bitmap) null, 120, (Object) null);
            templateViewHolderCountdownShowcase.afterImage.setAlpha(0.0f);
        }
        if (eventStartDate != null) {
            long jLongValue = eventStartDate.longValue();
            if (!templateViewHolderCountdownShowcase.isCountdownStarted) {
                Intrinsics.checkNotNullExpressionValue(accessibilityUtil, "accessibilityUtil");
                templateViewHolderCountdownShowcase.bindInitCountdownTimer(jLongValue, cardViewItem, accessibilityUtil, eventStartDate.longValue());
            }
        }
        templateViewHolderCountdownShowcase.isCountdownStarted = true;
        if (accessibilityUtil.isVoiceOverEnabled()) {
            templateViewHolderCountdownShowcase.bindSetupAccessibility(cardViewItem);
        }
    }

    private final void bindSetupPrimaryCta(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Text text;
        Text text2;
        CTA primaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta();
        String text3 = null;
        String text4 = (primaryCta == null || (text2 = primaryCta.getText()) == null) ? null : text2.getText();
        if (text4 != null && !StringsKt.isBlank(text4)) {
            this.primaryCTAButton.setVisibility(0);
            HyperionButton hyperionButton = this.primaryCTAButton;
            CTA primaryCta2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta();
            if (primaryCta2 != null && (text = primaryCta2.getText()) != null) {
                text3 = text.getText();
            }
            hyperionButton.setText(text3);
            CTA primaryCta3 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getPrimaryCta();
            if (primaryCta3 != null) {
                this.primaryCTAButton.setButtonProperties(primaryCta3);
                return;
            }
            return;
        }
        this.primaryCTAButton.setVisibility(8);
        setSecondaryCtaToStart();
    }

    private final void bindSetupSecondaryCta(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        Text text;
        CTA secondaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSecondaryCta();
        String text2 = (secondaryCta == null || (text = secondaryCta.getText()) == null) ? null : text.getText();
        if (text2 != null && !StringsKt.isBlank(text2)) {
            this.secondaryCTAButton.setVisibility(0);
            setSecondaryCtaProperties(((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSecondaryCta());
        } else {
            this.secondaryCTAButton.setVisibility(8);
        }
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
        this.daysLabel.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getText(R.string.countdown_clock_days));
        this.hoursLabel.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getText(R.string.countdown_clock_hours));
        this.minutesLabel.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getText(R.string.countdown_clock_mins));
        this.secondsLabel.setText(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getText(R.string.countdown_clock_secs));
    }

    private final void bindInitVoiceOverEnabled(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, Long dateTimeInMillis) {
        if (((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility() != null) {
            ImageView imageView = this.beforeImage;
            String[] strArr = new String[1];
            Text beforeImageAccessibility = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility();
            strArr[0] = beforeImageAccessibility != null ? beforeImageAccessibility.getText() : null;
            AccessibilityUtil.setCompositeViewContentDescription(imageView, strArr);
        }
        if (dateTimeInMillis != null) {
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_countdown).requestFocus();
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_countdown).sendAccessibilityEvent(8);
        }
        ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_text).requestFocus();
        ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_text).sendAccessibilityEvent(8);
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_text);
        String[] strArr2 = new String[2];
        Text title = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getTitle();
        strArr2[0] = title != null ? title.getAccessibilityText() : null;
        Text subtitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSubtitle();
        strArr2[1] = subtitle != null ? subtitle.getAccessibilityText() : null;
        AccessibilityUtil.setCompositeViewContentDescription(viewFindViewById, strArr2);
    }

    private final void bindInitCountdownTimer(long countDownTimer, final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, final AccessibilityUtil accessibilityUtil, final long dateTimeInMillis) {
        this.countdownClockView.init(countDownTimer, new CountdownClockView.CountdownTimerListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.support.views.CountdownClockView.CountdownTimerListener
            public final void countdownFinished() {
                TemplateViewHolderCountdownShowcase.bindInitCountdownTimer$lambda$7(this.f$0, cardViewItem, accessibilityUtil);
            }
        }, new CountdownClockView.AccessibilityCountdownTimerListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase$$ExternalSyntheticLambda3
            @Override // com.disney.wdpro.support.views.CountdownClockView.AccessibilityCountdownTimerListener
            public final void countdownUpdated() {
                TemplateViewHolderCountdownShowcase.bindInitCountdownTimer$lambda$8(accessibilityUtil, this, dateTimeInMillis, cardViewItem);
            }
        }, false, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getDigits());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindInitCountdownTimer$lambda$7(TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase, CardViewItem cardViewItem, AccessibilityUtil accessibilityUtil) {
        Text text;
        Text text2;
        Text text3;
        Intrinsics.checkNotNullParameter(templateViewHolderCountdownShowcase, "this$0");
        Intrinsics.checkNotNullParameter(cardViewItem, "$cardViewItem");
        Intrinsics.checkNotNullParameter(accessibilityUtil, "$accessibilityUtil");
        if (!templateViewHolderCountdownShowcase.countdownFinished) {
            templateViewHolderCountdownShowcase.startCountdownAnimation(cardViewItem, accessibilityUtil);
        }
        templateViewHolderCountdownShowcase.countdownFinished = true;
        CTA afterPrimaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
        String text4 = null;
        String text5 = (afterPrimaryCta == null || (text3 = afterPrimaryCta.getText()) == null) ? null : text3.getText();
        if (text5 != null && !StringsKt.isBlank(text5)) {
            templateViewHolderCountdownShowcase.primaryCTAButton.setVisibility(0);
            HyperionButton hyperionButton = templateViewHolderCountdownShowcase.primaryCTAButton;
            CTA afterPrimaryCta2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
            hyperionButton.setText((afterPrimaryCta2 == null || (text2 = afterPrimaryCta2.getText()) == null) ? null : text2.getText());
            CTA afterPrimaryCta3 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
            if (afterPrimaryCta3 != null) {
                templateViewHolderCountdownShowcase.primaryCTAButton.setButtonProperties(afterPrimaryCta3);
            }
        } else {
            templateViewHolderCountdownShowcase.primaryCTAButton.setVisibility(8);
        }
        CTA afterSecondaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta();
        if (afterSecondaryCta != null && (text = afterSecondaryCta.getText()) != null) {
            text4 = text.getText();
        }
        String str = text4;
        if (str != null && !StringsKt.isBlank(str)) {
            templateViewHolderCountdownShowcase.secondaryCTAButton.setVisibility(0);
            templateViewHolderCountdownShowcase.setSecondaryCtaProperties(((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta());
            templateViewHolderCountdownShowcase.setSecondaryCtaToEnd();
        } else {
            templateViewHolderCountdownShowcase.secondaryCTAButton.setVisibility(8);
        }
        templateViewHolderCountdownShowcase.setUpAction((View) templateViewHolderCountdownShowcase.primaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta());
        templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.secondaryCTAButton, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterSecondaryCta());
        templateViewHolderCountdownShowcase.setOnFocusChangeListener(templateViewHolderCountdownShowcase.afterImage);
        templateViewHolderCountdownShowcase.setUpAction(templateViewHolderCountdownShowcase.afterImage, ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterModuleCta());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindInitCountdownTimer$lambda$8(AccessibilityUtil accessibilityUtil, TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase, long j, CardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(accessibilityUtil, "$accessibilityUtil");
        Intrinsics.checkNotNullParameter(templateViewHolderCountdownShowcase, "this$0");
        Intrinsics.checkNotNullParameter(cardViewItem, "$cardViewItem");
        if (accessibilityUtil.isVoiceOverEnabled()) {
            templateViewHolderCountdownShowcase.setCountdownAccessibility(j, (ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem());
        }
    }

    private final void bindSetupAccessibility(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        if (((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility() != null) {
            ImageView imageView = this.beforeImage;
            String[] strArr = new String[1];
            Text beforeImageAccessibility = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getBeforeImageAccessibility();
            strArr[0] = beforeImageAccessibility != null ? beforeImageAccessibility.getText() : null;
            AccessibilityUtil.setCompositeViewContentDescription(imageView, strArr);
        }
        ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_text).requestFocus();
        ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_text).sendAccessibilityEvent(8);
        View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_text);
        String[] strArr2 = new String[2];
        Text title = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getTitle();
        strArr2[0] = title != null ? title.getAccessibilityText() : null;
        Text subtitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSubtitle();
        strArr2[1] = subtitle != null ? subtitle.getAccessibilityText() : null;
        AccessibilityUtil.setCompositeViewContentDescription(viewFindViewById, strArr2);
    }

    private final void setTextCountdownColorHex(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem) {
        TextView txvwTitle = getTxvwTitle();
        if (txvwTitle != null) {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Text title = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getTitle();
            txvwTitle.setTextColor(ViewUtil.computeEffectiveColor(context, title != null ? title.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
        }
        TextView txvwSubtitle = getTxvwSubtitle();
        if (txvwSubtitle != null) {
            Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Text subtitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSubtitle();
            txvwSubtitle.setTextColor(ViewUtil.computeEffectiveColor(context2, subtitle != null ? subtitle.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
        }
        TextView textView = this.daysLabel;
        Context context3 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Text days = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getDays();
        textView.setTextColor(ViewUtil.computeEffectiveColor(context3, days != null ? days.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
        TextView textView2 = this.hoursLabel;
        Context context4 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Text hours = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getHours();
        textView2.setTextColor(ViewUtil.computeEffectiveColor(context4, hours != null ? hours.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
        TextView textView3 = this.minutesLabel;
        Context context5 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Text minutes = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getMinutes();
        textView3.setTextColor(ViewUtil.computeEffectiveColor(context5, minutes != null ? minutes.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
        TextView textView4 = this.secondsLabel;
        Context context6 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Text seconds = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getSeconds();
        textView4.setTextColor(ViewUtil.computeEffectiveColor(context6, seconds != null ? seconds.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
    }

    private final void setOnFocusChangeListener(View view) {
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                TemplateViewHolderCountdownShowcase.setOnFocusChangeListener$lambda$9(view2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnFocusChangeListener$lambda$9(View view, boolean z) {
        if (z) {
            view.performClick();
        }
    }

    private final void setSecondaryCtaToEnd() {
        ConstraintSet constraintSet = new ConstraintSet();
        ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.container_action_views);
        constraintSet.clone(constraintLayoutFindViewById);
        constraintSet.clear(R.id.container_secondary_cta, 6);
        constraintSet.applyTo(constraintLayoutFindViewById);
    }

    private final void setSecondaryCtaToStart() {
        ConstraintSet constraintSet = new ConstraintSet();
        ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.container_action_views);
        constraintSet.clone(constraintLayoutFindViewById);
        constraintSet.connect(R.id.container_secondary_cta, 6, R.id.container_primary_cta, 6, 0);
        constraintSet.applyTo(constraintLayoutFindViewById);
    }

    private final void setCountdownAccessibility(long dateTimeInMillis, ShowcaseBaseCountdownCardItem cardItem) {
        String accessibilityText;
        String str;
        String accessibilityText2;
        String str2;
        String accessibilityText3;
        String str3;
        String accessibilityText4;
        String str4;
        long jCurrentTimeMillis = dateTimeInMillis - System.currentTimeMillis();
        int days = (int) TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis);
        int hours = (int) (TimeUnit.MILLISECONDS.toHours(jCurrentTimeMillis) - TimeUnit.DAYS.toHours(TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis)));
        int minutes = (int) (TimeUnit.MILLISECONDS.toMinutes(jCurrentTimeMillis) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(jCurrentTimeMillis)));
        int seconds = (int) (TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(jCurrentTimeMillis)));
        String quantityString = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R.plurals.days_number, days, Integer.valueOf(days));
        Intrinsics.checkNotNullExpressionValue(quantityString, "itemView.context.resourc…ls.days_number, day, day)");
        String quantityString2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R.plurals.hours_number, hours, Integer.valueOf(hours));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "itemView.context.resourc…hours_number, hour, hour)");
        String quantityString3 = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R.plurals.minutes_number, minutes, Integer.valueOf(minutes));
        Intrinsics.checkNotNullExpressionValue(quantityString3, "itemView.context.resourc…s_number, minute, minute)");
        String quantityString4 = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getQuantityString(R.plurals.seconds_number, seconds, Integer.valueOf(seconds));
        Intrinsics.checkNotNullExpressionValue(quantityString4, "itemView.context.resourc…s_number, second, second)");
        Text days2 = cardItem.getDays();
        if (days2 != null && (accessibilityText4 = days2.getAccessibilityText()) != null && (str4 = days + ' ' + accessibilityText4) != null) {
            quantityString = str4;
        }
        Text hours2 = cardItem.getHours();
        if (hours2 != null && (accessibilityText3 = hours2.getAccessibilityText()) != null && (str3 = days + ' ' + accessibilityText3) != null) {
            quantityString2 = str3;
        }
        Text minutes2 = cardItem.getMinutes();
        if (minutes2 != null && (accessibilityText2 = minutes2.getAccessibilityText()) != null && (str2 = days + ' ' + accessibilityText2) != null) {
            quantityString3 = str2;
        }
        Text seconds2 = cardItem.getSeconds();
        if (seconds2 != null && (accessibilityText = seconds2.getAccessibilityText()) != null && (str = days + ' ' + accessibilityText) != null) {
            quantityString4 = str;
        }
        String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R.string.accessibility_countdown_clock, quantityString, quantityString2, quantityString3, quantityString4);
        Intrinsics.checkNotNullExpressionValue(string, "itemView.context.resourc…ption, secondDescription)");
        AccessibilityUtil.setCompositeViewContentDescription(((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_container_accessibility_countdown), string);
    }

    private final void startCountdownAnimation(final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, final AccessibilityUtil accessibilityUtil) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(((RecyclerView.ViewHolder) this).itemView.getContext(), R.anim.move_up_before_image);
        final Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(((RecyclerView.ViewHolder) this).itemView.getContext(), R.anim.move_countdown);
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
        AlphaAnimation alphaAnimation2 = alphaAnimation;
        this.countdownClockView.setAnimation(alphaAnimation2);
        this.countdownActionsView.setAnimation(alphaAnimation2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final TranslateAnimation translateToTopAndFadeInAnimation(CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, AccessibilityUtil accessibilityUtil) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, this.backgroundCountdownImage.getHeight());
        translateAnimation.setFillAfter(true);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        translateAnimation.setDuration(TRANSLATE_Y_ANIMATION_DURATION);
        translateImageToBottomAnimation(translateAnimation, cardViewItem, accessibilityUtil);
        return translateAnimation;
    }

    private final void translateImageToBottomAnimation(TranslateAnimation translateYAfterImageToBottom, final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem, final AccessibilityUtil accessibilityUtil) {
        translateYAfterImageToBottom.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase.translateImageToBottomAnimation.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, TemplateViewHolderCountdownShowcase.this.backgroundCountdownImage.getHeight(), 0.0f);
                translateAnimation.setFillAfter(true);
                translateAnimation.setInterpolator(new AccelerateInterpolator());
                translateAnimation.setDuration(TemplateViewHolderCountdownShowcase.TRANSLATE_Y_ANIMATION_DURATION);
                final TemplateViewHolderCountdownShowcase templateViewHolderCountdownShowcase = TemplateViewHolderCountdownShowcase.this;
                final CardViewItem<ShowcaseBaseCountdownCardItem> cardViewItem2 = cardViewItem;
                final AccessibilityUtil accessibilityUtil2 = accessibilityUtil;
                translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.dashboard.countdown.TemplateViewHolderCountdownShowcase$translateImageToBottomAnimation$1$onAnimationEnd$1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation2) {
                        templateViewHolderCountdownShowcase.showSubtitleAndActionsButtons(cardViewItem2);
                        if (accessibilityUtil2.isVoiceOverEnabled()) {
                            ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.findViewById(R.id.view_container_accessibility_text).requestFocus();
                            ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.findViewById(R.id.view_container_accessibility_text).sendAccessibilityEvent(8);
                            View viewFindViewById = ((RecyclerView.ViewHolder) templateViewHolderCountdownShowcase).itemView.findViewById(R.id.view_container_accessibility_text);
                            String[] strArr = new String[1];
                            Text afterTitle = ((ShowcaseBaseCountdownCardItem) cardViewItem2.getCardItem()).getAfterTitle();
                            strArr[0] = afterTitle != null ? afterTitle.getAccessibilityText() : null;
                            AccessibilityUtil.setCompositeViewContentDescription(viewFindViewById, strArr);
                            ImageView imageView = templateViewHolderCountdownShowcase.afterImage;
                            String[] strArr2 = new String[1];
                            Text afterImageAccessibility = ((ShowcaseBaseCountdownCardItem) cardViewItem2.getCardItem()).getAfterImageAccessibility();
                            strArr2[0] = afterImageAccessibility != null ? afterImageAccessibility.getText() : null;
                            AccessibilityUtil.setCompositeViewContentDescription(imageView, strArr2);
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation2) {
                        templateViewHolderCountdownShowcase.afterImage.setVisibility(0);
                        templateViewHolderCountdownShowcase.afterImage.setAlpha(1.0f);
                    }
                });
                TemplateViewHolderCountdownShowcase.this.afterImage.setAnimation(translateAnimation);
            }
        });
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
        String text2 = null;
        if (txvwSubtitle2 != null) {
            Text afterTitle = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterTitle();
            txvwSubtitle2.setText(afterTitle != null ? afterTitle.getText() : null);
        }
        TextView txvwSubtitle3 = getTxvwSubtitle();
        if (txvwSubtitle3 != null) {
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Text afterTitle2 = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterTitle();
            txvwSubtitle3.setTextColor(ViewUtil.computeEffectiveColor(context, afterTitle2 != null ? afterTitle2.getTextColorHex() : null, R.color.countdown_ticker_default_text_color));
        }
        HyperionButton hyperionButton = this.primaryCTAButton;
        CTA afterPrimaryCta = ((ShowcaseBaseCountdownCardItem) cardViewItem.getCardItem()).getAfterPrimaryCta();
        if (afterPrimaryCta != null && (text = afterPrimaryCta.getText()) != null) {
            text2 = text.getText();
        }
        hyperionButton.setText(text2);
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
        if (text3 != null && !StringsKt.isBlank(text3)) {
            setSecondaryCtaToEnd();
        } else {
            setSecondaryCtaToStart();
        }
    }

    private final void setSecondaryCtaProperties(CTA cta) {
        if (cta != null) {
            int[][] iArr = {new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}};
            int iComputeEffectiveColor = ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), cta.getDefaultColorHex(), R.color.black);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), cta.getDisabledColorHex(), R.color.gray), ViewUtil.computeEffectiveColor(((RecyclerView.ViewHolder) this).itemView.getContext(), cta.getActiveColorHex(), R.color.black), iComputeEffectiveColor});
            TextView textView = this.secondaryCTAButton;
            textView.setText(cta.getText().getText());
            int i = R.string.accessibility_dashboard_button;
            String[] strArr = new String[2];
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            String accessibilityText = cta.getText().getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = cta.getText().getText();
            }
            strArr[0] = context.getString(i, accessibilityText);
            strArr[1] = cta.getAccessibleHint();
            textView.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(strArr), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            textView.setTextColor(colorStateList);
            textView.setEnabled(cta.getEnabled());
            TextViewCompat.setCompoundDrawableTintList(textView, colorStateList);
        }
    }

    private final void setUpAction(View view, CTA cta) {
        if (cta != null) {
            setupAction(view, cta, this.actionHandler);
        }
    }
}
