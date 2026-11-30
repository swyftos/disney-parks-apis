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
import androidx.recyclerview.widget.RecyclerView;
import be.b0;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.RecommenderOngoingVirtualQueueCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.font.DisneyTypefaceSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 52\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010 \u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001bR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010'R\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderOngoingVirtualQueue;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "descriptionRegular", "descriptionBold", "Landroid/text/Spannable;", "createDescription", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/Spannable;", "Landroid/widget/TextView;", "textView", Constants.VALUE, "", "displayOrHide", "(Landroid/widget/TextView;Ljava/lang/String;)V", "cardViewItem", "bind", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "headerIconId", "Landroid/widget/TextView;", "header", CBSpecialEventsConstants.TITLE, "subtitle", "firstLineDescription", "secondLineDescription", "Landroid/widget/ImageView;", "titleImageView", "Landroid/widget/ImageView;", "bannerImageView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "placeholderBackground", "Landroidx/constraintlayout/widget/ConstraintLayout;", "gradientBackgroundBannerConstraintLayout", "Lcom/airbnb/lottie/LottieAnimationView;", "progressBarLottie", "Lcom/airbnb/lottie/LottieAnimationView;", SpecialEventCommerceConstants.DISCLAIMER, "Lcom/disney/wdpro/support/dashboard/ActionsView;", "actionViews", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "parentLayout", "topBlockLayout", "Landroidx/constraintlayout/widget/c;", "constraintSet", "Landroidx/constraintlayout/widget/c;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderRecommenderOngoingVirtualQueue extends ViewHolder<CardViewItem<RecommenderOngoingVirtualQueueCardItem>> {

    @NotNull
    public static final String GRADIENT_END_COLOR = "#202076";

    @NotNull
    public static final String GRADIENT_START_COLOR = "#2860DE";
    public static final int HEXADECIMAL_RADIX = 16;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private ActionsView actionViews;

    @NotNull
    private ImageView bannerImageView;

    @NotNull
    private final androidx.constraintlayout.widget.c constraintSet;

    @NotNull
    private TextView disclaimer;

    @NotNull
    private TextView firstLineDescription;

    @NotNull
    private ConstraintLayout gradientBackgroundBannerConstraintLayout;

    @NotNull
    private TextView header;

    @NotNull
    private TextView headerIconId;

    @NotNull
    private ConstraintLayout parentLayout;

    @NotNull
    private ConstraintLayout placeholderBackground;

    @NotNull
    private LottieAnimationView progressBarLottie;

    @NotNull
    private TextView secondLineDescription;

    @NotNull
    private TextView subtitle;

    @NotNull
    private TextView title;

    @NotNull
    private ImageView titleImageView;

    @NotNull
    private ConstraintLayout topBlockLayout;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderOngoingVirtualQueue(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g._headerIconId);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.headerIconId = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g._header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g._title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(h70.g._subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(h70.g._firstLineDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.firstLineDescription = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(h70.g._secondLineDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.secondLineDescription = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(h70.g._titleImage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.titleImageView = (ImageView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(h70.g.banner_image_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.bannerImageView = (ImageView) viewFindViewById8;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g._placeholder_gradient_background);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.placeholderBackground = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(h70.g._gradient_background);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.gradientBackgroundBannerConstraintLayout = constraintLayoutFindViewById2;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g._progressBar);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.progressBarLottie = lottieAnimationViewFindViewById;
        View viewFindViewById9 = view.findViewById(h70.g._disclaimer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.disclaimer = (TextView) viewFindViewById9;
        Object objFindViewById = view.findViewById(h70.g.ctas_action_view);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.actionViews = (ActionsView) objFindViewById;
        ConstraintLayout constraintLayoutFindViewById3 = view.findViewById(h70.g.parent_constraint_layout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.parentLayout = constraintLayoutFindViewById3;
        ConstraintLayout constraintLayoutFindViewById4 = view.findViewById(h70.g._top_block);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.topBlockLayout = constraintLayoutFindViewById4;
        this.constraintSet = new androidx.constraintlayout.widget.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(TemplateViewHolderRecommenderOngoingVirtualQueue templateViewHolderRecommenderOngoingVirtualQueue, be.j jVar) {
        templateViewHolderRecommenderOngoingVirtualQueue.progressBarLottie.setComposition(jVar);
        templateViewHolderRecommenderOngoingVirtualQueue.progressBarLottie.setBackgroundColor(0);
        templateViewHolderRecommenderOngoingVirtualQueue.progressBarLottie.u();
    }

    private final Spannable createDescription(String descriptionRegular, String descriptionBold) {
        SpannableString spannableString = new SpannableString(descriptionRegular + descriptionBold);
        Typeface typefaceH = l4.h.h(((RecyclerView.g0) this).itemView.getContext(), h70.f.twdc_font_heavy);
        if (typefaceH == null) {
            typefaceH = Typeface.DEFAULT;
        }
        Typeface typefaceH2 = l4.h.h(((RecyclerView.g0) this).itemView.getContext(), h70.f.twdc_font_light);
        if (typefaceH2 == null) {
            typefaceH2 = Typeface.DEFAULT;
        }
        spannableString.setSpan(new DisneyTypefaceSpan("", typefaceH2), 0, descriptionRegular.length(), 33);
        spannableString.setSpan(new DisneyTypefaceSpan("", typefaceH), descriptionRegular.length(), descriptionRegular.length() + descriptionBold.length(), 33);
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

    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<RecommenderOngoingVirtualQueueCardItem> cardViewItem) {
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
        } else if (com.disney.wdpro.facility.flex.r.b(headerIconId)) {
            Integer intOrNull = StringsKt.toIntOrNull(headerIconId, 16);
            if (intOrNull != null) {
                headerIconId = String.valueOf((char) intOrNull.intValue());
            } else {
                headerIconId = null;
            }
        }
        textView.setText(headerIconId);
        this.header.setText(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getHeader());
        this.title.setText(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getTitle());
        this.subtitle.setText(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSubtitle());
        com.bumptech.glide.b.u(((RecyclerView.g0) this).itemView).k(uri).D0(this.titleImageView);
        String imageBannerUrl = ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getImageBannerUrl();
        if (imageBannerUrl != null && imageBannerUrl.length() != 0) {
            com.bumptech.glide.b.u(((RecyclerView.g0) this).itemView).k(Uri.parse(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getImageBannerUrl())).F0(new com.bumptech.glide.request.h<Drawable>() { // from class: com.disney.wdpro.support.dashboard.recommender.TemplateViewHolderRecommenderOngoingVirtualQueue.bind.2
                public boolean onLoadFailed(zg.q e, Object model, ph.j<Drawable> target, boolean isFirstResource) {
                    return false;
                }

                public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, ph.j jVar, xg.a aVar, boolean z7) {
                    return onResourceReady((Drawable) obj, obj2, (ph.j<Drawable>) jVar, aVar, z7);
                }

                public boolean onResourceReady(Drawable resource, Object model, ph.j<Drawable> target, xg.a dataSource, boolean isFirstResource) {
                    TemplateViewHolderRecommenderOngoingVirtualQueue.this.placeholderBackground.setVisibility(8);
                    TemplateViewHolderRecommenderOngoingVirtualQueue.this.gradientBackgroundBannerConstraintLayout.setVisibility(0);
                    return false;
                }
            }).D0(this.bannerImageView);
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
        displayOrHide(this.disclaimer, ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getDisclaimer());
        if (z3) {
            this.constraintSet.p(this.parentLayout);
            this.constraintSet.t(h70.g._firstLineDescription, 3, h70.g._subtitle, 4, e0.d(12.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.t(h70.g._secondLineDescription, 3, h70.g._top_block, 4, e0.d(2.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.t(h70.g._progressBar, 3, h70.g._secondLineDescription, 4, e0.d(16.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.parentLayout);
        }
        if (z5) {
            this.firstLineDescription.setVisibility(8);
            this.constraintSet.p(this.parentLayout);
            this.constraintSet.t(h70.g._progressBar, 3, h70.g._secondLineDescription, 4, e0.d(16.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.parentLayout);
        }
        if (z6) {
            this.constraintSet.p(this.parentLayout);
            this.constraintSet.t(h70.g._firstLineDescription, 3, h70.g._subtitle, 4, e0.d(12.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.t(h70.g._progressBar, 3, h70.g._top_block, 4, e0.d(16.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.parentLayout);
        }
        if (z4) {
            this.firstLineDescription.setVisibility(8);
            this.constraintSet.p(this.parentLayout);
            this.constraintSet.t(h70.g._progressBar, 3, h70.g._top_block, 4, e0.d(22.0f, ((RecyclerView.g0) this).itemView.getContext()));
            this.constraintSet.i(this.parentLayout);
        }
        v.J(((RecyclerView.g0) this).itemView.getContext(), progressBarLottieURL).d(new b0() { // from class: com.disney.wdpro.support.dashboard.recommender.p
            public final void onResult(Object obj) {
                TemplateViewHolderRecommenderOngoingVirtualQueue.bind$lambda$1(this.a, (be.j) obj);
            }
        });
        ActionsView.setPrimaryButtonColor$default(this.actionViews, h70.c.recommender_multiline_font_color, 0, 2, null);
        this.actionViews.setSecondaryButtonColor(h70.c.disney_actionable_blue);
        ActionsView.setActions$default(this.actionViews, ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getPrimaryCTA(), ((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryCTA(), this.actionHandler, false, false, 24, null);
        this.actionViews.applySecondaryButtonStyle(((RecommenderOngoingVirtualQueueCardItem) cardViewItem.getCardItem()).getSecondaryButtonStyle());
    }
}
