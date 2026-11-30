package com.disney.wdpro.support.dashboard.recommender;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.BigMediaPosition;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.DescriptionDef;
import com.disney.wdpro.support.dashboard.RecommendarCardFooter;
import com.disney.wdpro.support.dashboard.RecommenderActionView;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ImageUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002J\u0010\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010.\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0002J\u0018\u0010/\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00103\u001a\u00020&2\u0006\u0010!\u001a\u00020\nH\u0002J\u0006\u00104\u001a\u00020&J:\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\b2\b\u00108\u001a\u0004\u0018\u00010\b2\b\u00109\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020=H\u0002J-\u0010>\u001a\u00020=2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\b2\u0006\u0010<\u001a\u00020=H\u0002¢\u0006\u0002\u0010AJ\u0019\u0010B\u001a\u0004\u0018\u00010=2\b\u0010@\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0002\u0010CR\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\n \u000b*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u000b*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u000b*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u000b*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u000b*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001cX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020\u001cX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0016\u0010$\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "EMPTY", "", "backgroundImage", "Lcom/airbnb/lottie/LottieAnimationView;", "kotlin.jvm.PlatformType", "bottomMedia", "cardContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getCardContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "ctaActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "getCtaActions", "()Lcom/disney/wdpro/support/dashboard/ActionsView;", "description", "Landroid/widget/LinearLayout;", "footerContainer", "gradientBarView", "guideLineStart", "Landroidx/constraintlayout/widget/Guideline;", "header", "Landroid/widget/TextView;", "headerIcon", "subtitle", "getSubtitle", "()Landroid/widget/TextView;", "thumbnail", "title", "getTitle", "topMedia", "addFooterViews", "", "footerItemsList", "", "Lcom/disney/wdpro/support/dashboard/RecommendarCardFooter;", "bind", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "bindCtas", "bindFooterList", "bindGradientBarSection", "params", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "bindPlayAnimation", "clearAnimationFor", "clearLottieAnimationOnViewRecycled", "computeBackground", "Landroid/graphics/drawable/Drawable;", "gradientStartColor", "gradientEndColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "gradientOrientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "defaultColor", "", "computeEffectiveColor", "resColor", "hexColor", "(Ljava/lang/Integer;Ljava/lang/String;I)I", "parseColor", "(Ljava/lang/String;)Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TemplateViewHolderRecommenderCard extends RecyclerView.ViewHolder {
    private final String EMPTY;
    private final ActionHandler actionHandler;
    private final LottieAnimationView backgroundImage;
    private final LottieAnimationView bottomMedia;
    private final ConstraintLayout cardContent;
    private final ActionsView ctaActions;
    private final LinearLayout description;
    private final LinearLayout footerContainer;
    private final View gradientBarView;
    private final Guideline guideLineStart;
    private final TextView header;
    private final TextView headerIcon;
    private final TextView subtitle;
    private final LottieAnimationView thumbnail;
    private final TextView title;
    private final LottieAnimationView topMedia;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderCard(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.headerIcon = (TextView) view.findViewById(R.id.txt_header_icon);
        this.header = (TextView) view.findViewById(R.id.txt_header);
        TextView textView = (TextView) view.findViewById(R.id.txt_title);
        Intrinsics.checkNotNullExpressionValue(textView, "itemView.txt_title");
        this.title = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.txt_recommender_sub_card_subtitle);
        Intrinsics.checkNotNullExpressionValue(textView2, "itemView.txt_recommender_sub_card_subtitle");
        this.subtitle = textView2;
        this.thumbnail = view.findViewById(R.id.img_thumbnail);
        this.description = (LinearLayout) view.findViewById(R.id.txt_description);
        this.bottomMedia = view.findViewById(R.id.img_bottom_media);
        this.topMedia = view.findViewById(R.id.img_top_media);
        ActionsView actionsView = (ActionsView) view.findViewById(R.id.recommender_sub_card_actions);
        Intrinsics.checkNotNullExpressionValue(actionsView, "itemView.recommender_sub_card_actions");
        this.ctaActions = actionsView;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.card_content);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "itemView.card_content");
        this.cardContent = constraintLayoutFindViewById;
        this.backgroundImage = view.findViewById(R.id.subcard_background_image);
        this.footerContainer = (LinearLayout) view.findViewById(R.id.footer_container);
        this.gradientBarView = view.findViewById(R.id.card_gradient_bar);
        this.guideLineStart = view.findViewById(R.id.guideline_content_start);
        this.EMPTY = "";
    }

    protected final TextView getTitle() {
        return this.title;
    }

    protected final TextView getSubtitle() {
        return this.subtitle;
    }

    protected final ActionsView getCtaActions() {
        return this.ctaActions;
    }

    protected final ConstraintLayout getCardContent() {
        return this.cardContent;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
    public void bind(RecommenderCellCardItem cardViewItem) {
        String str;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        if (cardViewItem.getThumbnail() != null) {
            ConstraintLayout.LayoutParams layoutParams = this.thumbnail.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
            if (cardViewItem.getBigMediaPosition() != null && cardViewItem.getBigMediaPosition() == BigMediaPosition.TOP) {
                layoutParams2.topToBottom = this.topMedia.getId();
                layoutParams2.topToTop = -1;
            } else {
                layoutParams2.topToBottom = -1;
                layoutParams2.topToTop = this.cardContent.getId();
            }
        }
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        LottieAnimationView lottieAnimationView = this.thumbnail;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "thumbnail");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context, lottieAnimationView, cardViewItem.getThumbnail(), Integer.valueOf(R.drawable.card_placeholder), 0, false, 48, null);
        Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
        LottieAnimationView lottieAnimationView2 = this.backgroundImage;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "backgroundImage");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context2, lottieAnimationView2, cardViewItem.getBackgroundImage(), null, 0, true, 24, null);
        ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.outer_card_content).setBackground(computeBackground$default(this, cardViewItem.getBackgroundGradientStart(), cardViewItem.getBackgroundGradientEnd(), null, GradientDrawable.Orientation.TOP_BOTTOM, 0, 16, null));
        if (cardViewItem.getBackgroundImage() != null && cardViewItem.getThumbnail() == null) {
            this.thumbnail.setVisibility(4);
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.cardContent);
            constraintSet.connect(this.header.getId(), 7, R.id.guideline_content_end, 7, 0);
            constraintSet.applyTo(this.cardContent);
        }
        String headerIcon = cardViewItem.getHeaderIcon();
        if (headerIcon == null) {
            headerIcon = null;
        } else if (ImageUtils.isIconHex(headerIcon)) {
            Integer intOrNull = StringsKt.toIntOrNull(headerIcon, 16);
            if (intOrNull != null) {
                headerIcon = Character.valueOf((char) intOrNull.intValue()).toString();
            } else {
                headerIcon = null;
            }
        }
        TextView textView = this.headerIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "headerIcon");
        CommonExtensionsKt.setTextWithVisibilityToggle$default(textView, headerIcon, 0, 2, (Object) null);
        TextView textView2 = this.header;
        Intrinsics.checkNotNullExpressionValue(textView2, "header");
        CommonExtensionsKt.setTextWithVisibilityToggle$default(textView2, cardViewItem.getHeader(), 0, 2, (Object) null);
        CommonExtensionsKt.setTextWithVisibilityToggle$default(this.title, cardViewItem.getTitle(), 0, 2, (Object) null);
        CommonExtensionsKt.setTextWithVisibilityToggle$default(this.subtitle, cardViewItem.getSubtitle(), 0, 2, (Object) null);
        String str2 = this.EMPTY;
        List<DescriptionDef> description = cardViewItem.getDescription();
        if (description != null) {
            str = str2;
            for (DescriptionDef descriptionDef : description) {
                View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(R.layout.template_recommender_description_part, (ViewGroup) this.description, false);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.recommender_description_title);
                Intrinsics.checkNotNull(textView3, "null cannot be cast to non-null type android.widget.TextView");
                CommonExtensionsKt.setTextWithVisibilityToggle$default(textView3, descriptionDef.getTitle(), 0, 2, (Object) null);
                TextView textView4 = (TextView) viewInflate.findViewById(R.id.recommender_description_subtitle);
                Intrinsics.checkNotNull(textView4, "null cannot be cast to non-null type android.widget.TextView");
                CommonExtensionsKt.setTextWithVisibilityToggle$default(textView4, descriptionDef.getSubtitle(), 0, 2, (Object) null);
                String title = descriptionDef.getTitle();
                if (title == null) {
                    title = this.EMPTY;
                }
                String subtitle = descriptionDef.getSubtitle();
                if (subtitle == null) {
                    subtitle = this.EMPTY;
                }
                this.description.addView(viewInflate);
                str = subtitle;
                str2 = title;
            }
            this.description.setVisibility(0);
        } else {
            str = str2;
        }
        Context context3 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        int i = R.string.accessibility_dashboard_card;
        String header = cardViewItem.getHeader();
        if (header == null) {
            header = this.EMPTY;
        }
        String string = context3.getString(i, header, cardViewItem.getTitle(), cardViewItem.getSubtitle(), str2, str);
        Intrinsics.checkNotNullExpressionValue(string, "itemView.context.getStri… recommenderDescSubtitle)");
        AccessibilityUtil.addButtonSuffix(this.cardContent, string);
        if (cardViewItem.getBigMedia() != null) {
            LottieAnimationView lottieAnimationView3 = (cardViewItem.getBigMediaPosition() == null || cardViewItem.getBigMediaPosition() != BigMediaPosition.TOP) ? this.bottomMedia : this.topMedia;
            lottieAnimationView3.setVisibility(0);
            ViewGroup.LayoutParams layoutParams3 = lottieAnimationView3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            ((ConstraintLayout.LayoutParams) layoutParams4).dimensionRatio = "" + cardViewItem.getBigMediaRatio();
            lottieAnimationView3.setLayoutParams(layoutParams4);
            Context context4 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "itemView.context");
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "view");
            TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context4, lottieAnimationView3, cardViewItem.getBigMedia(), null, 0, false, 56, null);
        } else {
            this.topMedia.setVisibility(8);
            this.bottomMedia.setVisibility(8);
        }
        bindCtas(cardViewItem);
        bindFooterList(cardViewItem);
        CTA moduleCTA = cardViewItem.getModuleCTA();
        if (moduleCTA != null) {
            CommonExtensionsKt.setupAction$default(this.cardContent, moduleCTA, this.actionHandler, false, 0, 12, null);
        }
        bindPlayAnimation(cardViewItem);
        ViewGroup.LayoutParams layoutParams5 = this.guideLineStart.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        bindGradientBarSection(cardViewItem, (ConstraintLayout.LayoutParams) layoutParams5);
    }

    private final void bindCtas(RecommenderCellCardItem cardViewItem) {
        if (cardViewItem.getPrimaryCta() == null && cardViewItem.getSecondaryCta() == null) {
            this.ctaActions.setVisibility(8);
        } else {
            this.ctaActions.setVisibility(0);
            this.ctaActions.setActions(cardViewItem.getPrimaryCta(), cardViewItem.getSecondaryCta(), this.actionHandler, CommonExtensionsKt.isDeeplinkSame(cardViewItem.getPrimaryCta(), cardViewItem.getModuleCTA()), CommonExtensionsKt.isDeeplinkSame(cardViewItem.getSecondaryCta(), cardViewItem.getModuleCTA()));
        }
    }

    private final void bindFooterList(RecommenderCellCardItem cardViewItem) {
        if (cardViewItem.getFooterList() != null && !cardViewItem.getFooterList().isEmpty()) {
            addFooterViews(cardViewItem.getFooterList());
        } else {
            this.footerContainer.setVisibility(8);
        }
    }

    private final void bindPlayAnimation(RecommenderCellCardItem cardViewItem) {
        if (cardViewItem.getPlayAnimation()) {
            this.thumbnail.playAnimation();
            this.topMedia.playAnimation();
            this.bottomMedia.playAnimation();
            cardViewItem.setPlayAnimation(false);
            return;
        }
        if (!this.thumbnail.isAnimating()) {
            this.thumbnail.setProgress(1.0f);
        }
        if (!this.topMedia.isAnimating()) {
            this.thumbnail.setProgress(1.0f);
        }
        if (this.bottomMedia.isAnimating()) {
            return;
        }
        this.thumbnail.setProgress(1.0f);
    }

    private final void bindGradientBarSection(RecommenderCellCardItem cardViewItem, ConstraintLayout.LayoutParams params) {
        List<String> barGradientColors = cardViewItem.getBarGradientColors();
        if (barGradientColors != null && !barGradientColors.isEmpty()) {
            List<String> barGradientColors2 = cardViewItem.getBarGradientColors();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(barGradientColors2, 10));
            Iterator<T> it = barGradientColors2.iterator();
            while (it.hasNext()) {
                arrayList.add(parseColor((String) it.next()));
            }
            ArrayList arrayList2 = arrayList;
            int[] iArr = new int[arrayList2.size()];
            int i = 0;
            for (Object obj : arrayList2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    num.intValue();
                    iArr[i] = num.intValue();
                }
                i = i2;
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
            gradientDrawable.setCornerRadius(0.0f);
            this.gradientBarView.setBackground(gradientDrawable);
            this.gradientBarView.setVisibility(0);
            params.guideBegin = MathKt.roundToInt(((RecyclerView.ViewHolder) this).itemView.getResources().getDimension(R.dimen.margin_xlarge));
            this.guideLineStart.setLayoutParams((ViewGroup.LayoutParams) params);
            return;
        }
        this.gradientBarView.setVisibility(8);
        params.guideBegin = MathKt.roundToInt(((RecyclerView.ViewHolder) this).itemView.getResources().getDimension(R.dimen.margin_normal));
        this.guideLineStart.setLayoutParams((ViewGroup.LayoutParams) params);
    }

    public final void clearLottieAnimationOnViewRecycled() {
        LottieAnimationView lottieAnimationView = this.thumbnail;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "thumbnail");
        clearAnimationFor(lottieAnimationView);
        LottieAnimationView lottieAnimationView2 = this.bottomMedia;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "bottomMedia");
        clearAnimationFor(lottieAnimationView2);
        LottieAnimationView lottieAnimationView3 = this.topMedia;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "topMedia");
        clearAnimationFor(lottieAnimationView3);
    }

    private final void clearAnimationFor(LottieAnimationView thumbnail) {
        thumbnail.cancelAnimation();
        LottieDrawable drawable = thumbnail.getDrawable();
        if (drawable == null || !(drawable instanceof LottieDrawable)) {
            return;
        }
        drawable.clearComposition();
    }

    private final Integer parseColor(String hexColor) {
        int color;
        try {
            String str = hexColor;
            if (str != null && str.length() != 0 && hexColor.charAt(0) == '#') {
                color = Color.parseColor(String.valueOf(hexColor));
            } else {
                color = Color.parseColor("#" + hexColor);
            }
            return Integer.valueOf(color);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    static /* synthetic */ Drawable computeBackground$default(TemplateViewHolderRecommenderCard templateViewHolderRecommenderCard, String str, String str2, String str3, GradientDrawable.Orientation orientation, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeBackground");
        }
        if ((i2 & 8) != 0) {
            orientation = GradientDrawable.Orientation.TL_BR;
        }
        GradientDrawable.Orientation orientation2 = orientation;
        if ((i2 & 16) != 0) {
            i = R.color.white;
        }
        return templateViewHolderRecommenderCard.computeBackground(str, str2, str3, orientation2, i);
    }

    private final Drawable computeBackground(String gradientStartColor, String gradientEndColor, String backgroundColor, GradientDrawable.Orientation gradientOrientation, int defaultColor) {
        if (gradientStartColor != null && gradientEndColor != null) {
            int iComputeEffectiveColor$default = computeEffectiveColor$default(this, null, gradientStartColor, defaultColor, 1, null);
            int iComputeEffectiveColor$default2 = computeEffectiveColor$default(this, null, gradientEndColor, defaultColor, 1, null);
            if (iComputeEffectiveColor$default != iComputeEffectiveColor$default2) {
                return new GradientDrawable(gradientOrientation, new int[]{iComputeEffectiveColor$default, iComputeEffectiveColor$default2});
            }
            return new ColorDrawable(iComputeEffectiveColor$default);
        }
        return new ColorDrawable(computeEffectiveColor$default(this, null, backgroundColor, defaultColor, 1, null));
    }

    static /* synthetic */ int computeEffectiveColor$default(TemplateViewHolderRecommenderCard templateViewHolderRecommenderCard, Integer num, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeEffectiveColor");
        }
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return templateViewHolderRecommenderCard.computeEffectiveColor(num, str, i);
    }

    private final int computeEffectiveColor(Integer resColor, String hexColor, int defaultColor) {
        if (resColor != null) {
            return ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), resColor.intValue());
        }
        Integer numValueOf = null;
        if (hexColor != null) {
            try {
                numValueOf = Integer.valueOf(Color.parseColor("#" + hexColor));
            } catch (Exception unused) {
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), defaultColor);
    }

    private final void addFooterViews(List<RecommendarCardFooter> footerItemsList) {
        int i = 0;
        for (Object obj : footerItemsList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommendarCardFooter recommendarCardFooter = (RecommendarCardFooter) obj;
            View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext()).inflate(R.layout.template_recommendar_footer, (ViewGroup) this.footerContainer, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.txt_section_icon);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.txt_section_description);
            View viewFindViewById = viewInflate.findViewById(R.id.divider);
            RecommenderActionView recommenderActionView = (RecommenderActionView) viewInflate.findViewById(R.id.footer_cta);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.lin_footer_cta);
            if (recommendarCardFooter.getFooterDescription() != null) {
                Integer color = parseColor(recommendarCardFooter.getFooterBackgroundColor());
                if (color != null) {
                    this.footerContainer.setBackgroundColor(color.intValue());
                }
                Intrinsics.checkNotNullExpressionValue(textView2, "footerText");
                CommonExtensionsKt.setTextWithVisibilityToggle$default(textView2, recommendarCardFooter.getFooterDescription(), 0, 2, (Object) null);
                Intrinsics.checkNotNullExpressionValue(textView, "footerIcon");
                CommonExtensionsKt.setPeptasiaIcon(textView, recommendarCardFooter.getFooterDescriptionIcon(), recommendarCardFooter.getFooterDescriptionIconBackgroundColor(), recommendarCardFooter.getFooterDescriptionIconColor());
                if (recommendarCardFooter.getSecondaryCta() != null || recommendarCardFooter.getPrimaryCta() != null) {
                    recommenderActionView.setVisibility(0);
                    linearLayout.setVisibility(0);
                    Intrinsics.checkNotNullExpressionValue(recommenderActionView, "footerCTA");
                    ActionsView.setActions$default(recommenderActionView, recommendarCardFooter.getPrimaryCta(), recommendarCardFooter.getSecondaryCta(), this.actionHandler, false, false, 24, null);
                    if (recommendarCardFooter.getPrimaryCta() == null && recommendarCardFooter.getSecondaryCta() != null) {
                        recommenderActionView.removePaddingFromSecondaryAction();
                        View view = (ConstraintLayout) viewInflate.findViewById(R.id.footer_section);
                        Intrinsics.checkNotNullExpressionValue(view, "view.footer_section");
                        CommonExtensionsKt.setupAction$default(view, recommendarCardFooter.getSecondaryCta(), this.actionHandler, false, 0, 12, null);
                        recommenderActionView.disableSecondaryButtonClick();
                        recommenderActionView.makeSecondaryActionLeftAligned();
                    }
                } else {
                    linearLayout.setVisibility(8);
                }
                if (i == footerItemsList.size() - 1) {
                    viewFindViewById.setVisibility(4);
                }
                this.footerContainer.addView(viewInflate);
            }
            i = i2;
        }
    }
}
