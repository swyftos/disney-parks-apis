package com.disney.wdpro.support.dashboard.recommender;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.RecommenderOngoingVirtualQueueCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.font.DisneyTypefaceSpan;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderRecommenderOngoingVirtualQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 +2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001+B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J\u001a\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010&H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u000b*\u0004\u0018\u00010\u00140\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u000b*\u0004\u0018\u00010\u00140\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u000b*\u0004\u0018\u00010\u00140\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u000b*\u0004\u0018\u00010\u001a0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n \u000b*\u0004\u0018\u00010\u00140\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderOngoingVirtualQueue;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "actionViews", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "kotlin.jvm.PlatformType", "bannerImageView", "Landroid/widget/ImageView;", "constraintSet", "Landroidx/constraintlayout/widget/ConstraintSet;", "disclaimer", "Landroid/widget/TextView;", "firstLineDescription", "gradientBackgroundBannerConstraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "header", "headerIconId", "parentLayout", "placeholderBackground", "progressBarLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "secondLineDescription", "subtitle", "title", "titleImageView", "topBlockLayout", "bind", "", "cardViewItem", "createDescription", "Landroid/text/Spannable;", "descriptionRegular", "", "descriptionBold", "displayOrHide", "textView", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderRecommenderOngoingVirtualQueue extends ViewHolder<CardViewItem<RecommenderOngoingVirtualQueueCardItem>> {
    public static final String GRADIENT_END_COLOR = "#202076";
    public static final String GRADIENT_START_COLOR = "#2860DE";
    public static final int HEXADECIMAL_RADIX = 16;
    private final ActionHandler actionHandler;
    private ActionsView actionViews;
    private ImageView bannerImageView;
    private final ConstraintSet constraintSet;
    private TextView disclaimer;
    private TextView firstLineDescription;
    private ConstraintLayout gradientBackgroundBannerConstraintLayout;
    private TextView header;
    private TextView headerIconId;
    private ConstraintLayout parentLayout;
    private ConstraintLayout placeholderBackground;
    private LottieAnimationView progressBarLottie;
    private TextView secondLineDescription;
    private TextView subtitle;
    private TextView title;
    private ImageView titleImageView;
    private ConstraintLayout topBlockLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderOngoingVirtualQueue(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.headerIconId = (TextView) view.findViewById(R.id._headerIconId);
        this.header = (TextView) view.findViewById(R.id._header);
        this.title = (TextView) view.findViewById(R.id._title);
        this.subtitle = (TextView) view.findViewById(R.id._subtitle);
        this.firstLineDescription = (TextView) view.findViewById(R.id._firstLineDescription);
        this.secondLineDescription = (TextView) view.findViewById(R.id._secondLineDescription);
        this.titleImageView = (ImageView) view.findViewById(R.id._titleImage);
        this.bannerImageView = (ImageView) view.findViewById(R.id.banner_image_view);
        this.placeholderBackground = view.findViewById(R.id._placeholder_gradient_background);
        this.gradientBackgroundBannerConstraintLayout = view.findViewById(R.id._gradient_background);
        this.progressBarLottie = view.findViewById(R.id._progressBar);
        this.disclaimer = (TextView) view.findViewById(R.id._disclaimer);
        this.actionViews = (ActionsView) view.findViewById(R.id.ctas_action_view);
        this.parentLayout = view.findViewById(R.id.parent_constraint_layout);
        this.topBlockLayout = view.findViewById(R.id._top_block);
        this.constraintSet = new ConstraintSet();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<RecommenderOngoingVirtualQueueCardItem> cardViewItem) {
        String firstLineBoldDescription;
        String secondLineBoldDescription;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        String firstLineDescription = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineDescription();
        boolean z = (firstLineDescription == null || firstLineDescription.length() == 0) && ((firstLineBoldDescription = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineBoldDescription()) == null || firstLineBoldDescription.length() == 0);
        String secondLineDescription = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineDescription();
        boolean z2 = (secondLineDescription == null || secondLineDescription.length() == 0) && ((secondLineBoldDescription = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineBoldDescription()) == null || secondLineBoldDescription.length() == 0);
        boolean z3 = (z || z2) ? false : true;
        boolean z4 = z && z2;
        boolean z5 = z && !z2;
        boolean z6 = !z && z2;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(GRADIENT_START_COLOR), Color.parseColor(GRADIENT_END_COLOR)});
        String titleImageUrl = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getTitleImageUrl();
        if (titleImageUrl == null) {
            titleImageUrl = "";
        }
        Uri uri = Uri.parse(titleImageUrl);
        String progressBarLottieURL = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getProgressBarLottieURL();
        this.placeholderBackground.setVisibility(0);
        this.gradientBackgroundBannerConstraintLayout.setVisibility(8);
        this.placeholderBackground.setBackground(gradientDrawable);
        TextView textView = this.headerIconId;
        String headerIconId = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeaderIconId();
        if (headerIconId == null) {
            headerIconId = null;
        } else if (ImageUtils.isIconHex(headerIconId)) {
            Integer intOrNull = StringsKt.toIntOrNull(headerIconId, 16);
            if (intOrNull != null) {
                headerIconId = Character.valueOf((char) intOrNull.intValue()).toString();
            } else {
                headerIconId = null;
            }
        }
        textView.setText(headerIconId);
        this.header.setText(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeader());
        this.title.setText(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getTitle());
        this.subtitle.setText(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSubtitle());
        Glide.with(((RecyclerView.ViewHolder) this).itemView).load(uri).into(this.titleImageView);
        String imageBannerUrl = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getImageBannerUrl();
        if (imageBannerUrl != null && imageBannerUrl.length() != 0) {
            Glide.with(((RecyclerView.ViewHolder) this).itemView).load(Uri.parse(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getImageBannerUrl())).listener(new RequestListener<Drawable>() { // from class: com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderOngoingVirtualQueue.bind.2
                public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                    return false;
                }

                public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z7) {
                    return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, dataSource, z7);
                }

                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                    TemplateViewHolderRecommenderOngoingVirtualQueue.this.placeholderBackground.setVisibility(8);
                    TemplateViewHolderRecommenderOngoingVirtualQueue.this.gradientBackgroundBannerConstraintLayout.setVisibility(0);
                    return false;
                }
            }).into(this.bannerImageView);
        }
        TextView textView2 = this.firstLineDescription;
        String firstLineDescription2 = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineDescription();
        if (firstLineDescription2 == null) {
            firstLineDescription2 = "";
        }
        String firstLineBoldDescription2 = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getFirstLineBoldDescription();
        if (firstLineBoldDescription2 == null) {
            firstLineBoldDescription2 = "";
        }
        textView2.setText(createDescription(firstLineDescription2, firstLineBoldDescription2));
        this.firstLineDescription.setVisibility(0);
        TextView textView3 = this.secondLineDescription;
        String secondLineDescription2 = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineDescription();
        if (secondLineDescription2 == null) {
            secondLineDescription2 = "";
        }
        String secondLineBoldDescription2 = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondLineBoldDescription();
        textView3.setText(createDescription(secondLineDescription2, secondLineBoldDescription2 != null ? secondLineBoldDescription2 : ""));
        TextView textView4 = this.disclaimer;
        Intrinsics.checkNotNullExpressionValue(textView4, "disclaimer");
        displayOrHide(textView4, ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getDisclaimer());
        if (z3) {
            this.constraintSet.clone(this.parentLayout);
            this.constraintSet.connect(R.id._firstLineDescription, 3, R.id._subtitle, 4, ViewUtil.convertDpToPixel(12.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.connect(R.id._secondLineDescription, 3, R.id._top_block, 4, ViewUtil.convertDpToPixel(2.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.connect(R.id._progressBar, 3, R.id._secondLineDescription, 4, ViewUtil.convertDpToPixel(16.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.parentLayout);
        }
        if (z5) {
            this.firstLineDescription.setVisibility(8);
            this.constraintSet.clone(this.parentLayout);
            this.constraintSet.connect(R.id._progressBar, 3, R.id._secondLineDescription, 4, ViewUtil.convertDpToPixel(16.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.parentLayout);
        }
        if (z6) {
            this.constraintSet.clone(this.parentLayout);
            this.constraintSet.connect(R.id._firstLineDescription, 3, R.id._subtitle, 4, ViewUtil.convertDpToPixel(12.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.connect(R.id._progressBar, 3, R.id._top_block, 4, ViewUtil.convertDpToPixel(16.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.parentLayout);
        }
        if (z4) {
            this.firstLineDescription.setVisibility(8);
            this.constraintSet.clone(this.parentLayout);
            this.constraintSet.connect(R.id._progressBar, 3, R.id._top_block, 4, ViewUtil.convertDpToPixel(22.0f, ((RecyclerView.ViewHolder) this).itemView.getContext()));
            this.constraintSet.applyTo(this.parentLayout);
        }
        LottieCompositionFactory.fromUrl(((RecyclerView.ViewHolder) this).itemView.getContext(), progressBarLottieURL).addListener(new LottieListener() { // from class: com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderOngoingVirtualQueue$$ExternalSyntheticLambda0
            public final void onResult(Object obj) {
                TemplateViewHolderRecommenderOngoingVirtualQueue.bind$lambda$1(this.f$0, (LottieComposition) obj);
            }
        });
        ActionsView actionsView = this.actionViews;
        Intrinsics.checkNotNullExpressionValue(actionsView, "actionViews");
        ActionsView.setPrimaryButtonColor$default(actionsView, R.color.recommender_multiline_font_color, 0, 2, null);
        this.actionViews.setSecondaryButtonColor(R.color.disney_actionable_blue);
        ActionsView actionsView2 = this.actionViews;
        Intrinsics.checkNotNullExpressionValue(actionsView2, "actionViews");
        ActionsView.setActions$default(actionsView2, ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getPrimaryCTA(), ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryCTA(), this.actionHandler, false, false, 24, null);
        this.actionViews.applySecondaryButtonStyle(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryButtonStyle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(TemplateViewHolderRecommenderOngoingVirtualQueue templateViewHolderRecommenderOngoingVirtualQueue, LottieComposition lottieComposition) {
        Intrinsics.checkNotNullParameter(templateViewHolderRecommenderOngoingVirtualQueue, "this$0");
        templateViewHolderRecommenderOngoingVirtualQueue.progressBarLottie.setComposition(lottieComposition);
        templateViewHolderRecommenderOngoingVirtualQueue.progressBarLottie.setBackgroundColor(0);
        templateViewHolderRecommenderOngoingVirtualQueue.progressBarLottie.playAnimation();
    }

    private final Spannable createDescription(String descriptionRegular, String descriptionBold) {
        SpannableString spannableString = new SpannableString(descriptionRegular + descriptionBold);
        Typeface font = ResourcesCompat.getFont(((RecyclerView.ViewHolder) this).itemView.getContext(), R.font.avenir_85_heavy_latin_1);
        if (font == null) {
            font = Typeface.DEFAULT;
        }
        Typeface font2 = ResourcesCompat.getFont(((RecyclerView.ViewHolder) this).itemView.getContext(), R.font.avenir_45_book_latin_1);
        if (font2 == null) {
            font2 = Typeface.DEFAULT;
        }
        spannableString.setSpan(new DisneyTypefaceSpan("", font2), 0, descriptionRegular.length(), 33);
        spannableString.setSpan(new DisneyTypefaceSpan("", font), descriptionRegular.length(), descriptionRegular.length() + descriptionBold.length(), 33);
        return spannableString;
    }

    private final void displayOrHide(TextView textView, String value) {
        int i;
        if (value == null) {
            i = 8;
        } else {
            textView.setText(value);
            i = 0;
        }
        textView.setVisibility(i);
    }
}
