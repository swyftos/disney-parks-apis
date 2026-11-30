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
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.BigMediaPosition;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.DescriptionDef;
import com.disney.wdpro.support.dashboard.RecommendarCardFooter;
import com.disney.wdpro.support.dashboard.RecommenderActionView;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010#\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020\u00192\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\fJ\r\u0010.\u001a\u00020\n¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R\u001b\u0010<\u001a\u0002018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00105R\u001b\u0010?\u001a\u0002018DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u00105R\u001b\u0010\u0014\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00103\u001a\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00103\u001a\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00103\u001a\u0004\bI\u0010BR\u001b\u0010M\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bL\u0010BR\u001b\u0010R\u001a\u00020N8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bO\u00103\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u00103\u001a\u0004\bU\u0010VR\u001b\u0010Z\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u00103\u001a\u0004\bY\u0010BR\u001b\u0010]\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u00103\u001a\u0004\b\\\u0010FR\u001b\u0010a\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u00103\u001a\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u00103\u001a\u0004\bd\u0010eR\u001b\u0010i\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u00103\u001a\u0004\bh\u0010VR\u0014\u0010j\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\bl\u0010k¨\u0006m"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "cardViewItem", "", "bindCtas", "(Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;)V", "bindFooterList", "bindPlayAnimation", "Landroidx/constraintlayout/widget/ConstraintLayout$b;", "params", "bindGradientBarSection", "(Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;Landroidx/constraintlayout/widget/ConstraintLayout$b;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "thumbnail", "clearAnimationFor", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "", "hexColor", "", "parseColor", "(Ljava/lang/String;)Ljava/lang/Integer;", "gradientStartColor", "gradientEndColor", "backgroundColor", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "gradientOrientation", "defaultColor", "Landroid/graphics/drawable/Drawable;", "computeBackground", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/GradientDrawable$Orientation;I)Landroid/graphics/drawable/Drawable;", "resColor", "computeEffectiveColor", "(Ljava/lang/Integer;Ljava/lang/String;I)I", "", "Lcom/disney/wdpro/support/dashboard/RecommendarCardFooter;", "footerItemsList", "addFooterViews", "(Ljava/util/List;)V", "bind", "clearLottieAnimationOnViewRecycled", "()V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Landroid/widget/TextView;", "header$delegate", "Lkotlin/Lazy;", "getHeader", "()Landroid/widget/TextView;", "header", "headerIcon$delegate", "getHeaderIcon", "headerIcon", "title$delegate", "getTitle", CBSpecialEventsConstants.TITLE, "subtitle$delegate", "getSubtitle", "subtitle", "thumbnail$delegate", "getThumbnail", "()Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/LinearLayout;", "description$delegate", "getDescription", "()Landroid/widget/LinearLayout;", "description", "bottomMedia$delegate", "getBottomMedia", "bottomMedia", "topMedia$delegate", "getTopMedia", "topMedia", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "ctaActions$delegate", "getCtaActions", "()Lcom/disney/wdpro/support/dashboard/ActionsView;", "ctaActions", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cardContent$delegate", "getCardContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "cardContent", "backgroundImage$delegate", "getBackgroundImage", "backgroundImage", "footerContainer$delegate", "getFooterContainer", "footerContainer", "gradientBarView$delegate", "getGradientBarView", "()Landroid/view/View;", "gradientBarView", "Landroidx/constraintlayout/widget/Guideline;", "guideLineStart$delegate", "getGuideLineStart", "()Landroidx/constraintlayout/widget/Guideline;", "guideLineStart", "outerCardContent$delegate", "getOuterCardContent", "outerCardContent", "EMPTY", "Ljava/lang/String;", "COMMA", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateViewHolderVerticalModuleDashboardCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateViewHolderVerticalModuleDashboardCard.kt\ncom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,650:1\n1869#2,2:651\n1869#2,2:653\n1563#2:656\n1634#2,3:657\n1878#2,3:660\n1878#2,3:663\n1#3:655\n*S KotlinDebug\n*F\n+ 1 TemplateViewHolderVerticalModuleDashboardCard.kt\ncom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderRecommenderCard\n*L\n245#1:651,2\n256#1:653,2\n342#1:656\n342#1:657,3\n346#1:660,3\n419#1:663,3\n*E\n"})
public class TemplateViewHolderRecommenderCard extends RecyclerView.g0 {
    public static final int $stable = 8;

    @NotNull
    private final String COMMA;

    @NotNull
    private final String EMPTY;

    @NotNull
    private final ActionHandler actionHandler;

    /* JADX INFO: renamed from: backgroundImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy backgroundImage;

    /* JADX INFO: renamed from: bottomMedia$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bottomMedia;

    /* JADX INFO: renamed from: cardContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cardContent;

    /* JADX INFO: renamed from: ctaActions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ctaActions;

    /* JADX INFO: renamed from: description$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy description;

    /* JADX INFO: renamed from: footerContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy footerContainer;

    /* JADX INFO: renamed from: gradientBarView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy gradientBarView;

    /* JADX INFO: renamed from: guideLineStart$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy guideLineStart;

    /* JADX INFO: renamed from: header$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy header;

    /* JADX INFO: renamed from: headerIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy headerIcon;

    /* JADX INFO: renamed from: outerCardContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy outerCardContent;

    /* JADX INFO: renamed from: subtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy subtitle;

    /* JADX INFO: renamed from: thumbnail$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy thumbnail;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy title;

    /* JADX INFO: renamed from: topMedia$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy topMedia;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderRecommenderCard(@NotNull final View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.header = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.a
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.header_delegate$lambda$0(view);
            }
        });
        this.headerIcon = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.l
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.headerIcon_delegate$lambda$0(view);
            }
        });
        this.title = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.m
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.title_delegate$lambda$0(view);
            }
        });
        this.subtitle = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.n
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.subtitle_delegate$lambda$0(view);
            }
        });
        this.thumbnail = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.o
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.thumbnail_delegate$lambda$0(view);
            }
        });
        this.description = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.b
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.description_delegate$lambda$0(view);
            }
        });
        this.bottomMedia = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.c
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.bottomMedia_delegate$lambda$0(view);
            }
        });
        this.topMedia = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.d
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.topMedia_delegate$lambda$0(view);
            }
        });
        this.ctaActions = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.e
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.ctaActions_delegate$lambda$0(view);
            }
        });
        this.cardContent = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.f
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.cardContent_delegate$lambda$0(view);
            }
        });
        this.backgroundImage = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.g
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.backgroundImage_delegate$lambda$0(view);
            }
        });
        this.footerContainer = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.h
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.footerContainer_delegate$lambda$0(view);
            }
        });
        this.gradientBarView = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.i
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.gradientBarView_delegate$lambda$0(view);
            }
        });
        this.guideLineStart = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.j
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.guideLineStart_delegate$lambda$0(view);
            }
        });
        this.outerCardContent = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.support.dashboard.recommender.k
            public final Object invoke() {
                return TemplateViewHolderRecommenderCard.outerCardContent_delegate$lambda$0(view);
            }
        });
        this.EMPTY = "";
        this.COMMA = ",";
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, com.disney.wdpro.support.dashboard.ActionsView, com.disney.wdpro.support.dashboard.RecommenderActionView] */
    private final void addFooterViews(List<RecommendarCardFooter> footerItemsList) {
        int i = 0;
        for (Object obj : footerItemsList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommendarCardFooter recommendarCardFooter = (RecommendarCardFooter) obj;
            View viewInflate = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext()).inflate(h70.i.template_recommendar_footer, (ViewGroup) getFooterContainer(), false);
            View viewFindViewById = viewInflate.findViewById(h70.g.txt_section_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(h70.g.txt_section_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(h70.g.divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            Object objFindViewById = viewInflate.findViewById(h70.g.footer_cta);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            ?? r12 = (RecommenderActionView) objFindViewById;
            View viewFindViewById4 = viewInflate.findViewById(h70.g.lin_footer_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById4;
            ConstraintLayout constraintLayoutFindViewById = viewInflate.findViewById(h70.g.footer_section);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = constraintLayoutFindViewById;
            if (recommendarCardFooter.getFooterDescription() != null) {
                Integer color = parseColor(recommendarCardFooter.getFooterBackgroundColor());
                if (color != null) {
                    getFooterContainer().setBackgroundColor(color.intValue());
                }
                com.disney.wdpro.support.extensions.a.g(textView2, recommendarCardFooter.getFooterDescription(), 0, 2, null);
                com.disney.wdpro.support.extensions.a.b(textView, recommendarCardFooter.getFooterDescriptionIcon(), recommendarCardFooter.getFooterDescriptionIconBackgroundColor(), recommendarCardFooter.getFooterDescriptionIconColor());
                if (recommendarCardFooter.getSecondaryCta() == null && recommendarCardFooter.getPrimaryCta() == null) {
                    linearLayout.setVisibility(8);
                } else {
                    r12.setVisibility(0);
                    linearLayout.setVisibility(0);
                    ActionsView.setActions$default(r12, recommendarCardFooter.getPrimaryCta(), recommendarCardFooter.getSecondaryCta(), this.actionHandler, false, false, 24, null);
                    if (recommendarCardFooter.getPrimaryCta() == null && recommendarCardFooter.getSecondaryCta() != null) {
                        r12.removePaddingFromSecondaryAction();
                        com.disney.wdpro.support.extensions.a.i(constraintLayout, recommendarCardFooter.getSecondaryCta(), this.actionHandler, false, 0, 12, null);
                        r12.disableSecondaryButtonClick();
                        r12.makeSecondaryActionLeftAligned();
                    }
                }
                if (i == footerItemsList.size() - 1) {
                    viewFindViewById3.setVisibility(4);
                }
                getFooterContainer().addView(viewInflate);
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView backgroundImage_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.subcard_background_image);
    }

    private final void bindCtas(RecommenderCellCardItem cardViewItem) {
        if (cardViewItem.getPrimaryCta() == null && cardViewItem.getSecondaryCta() == null) {
            getCtaActions().setVisibility(8);
        } else {
            getCtaActions().setVisibility(0);
            getCtaActions().setActions(cardViewItem.getPrimaryCta(), cardViewItem.getSecondaryCta(), this.actionHandler, com.disney.wdpro.support.extensions.a.a(cardViewItem.getPrimaryCta(), cardViewItem.getModuleCTA()), com.disney.wdpro.support.extensions.a.a(cardViewItem.getSecondaryCta(), cardViewItem.getModuleCTA()));
        }
    }

    private final void bindFooterList(RecommenderCellCardItem cardViewItem) {
        if (cardViewItem.getFooterList() == null || cardViewItem.getFooterList().isEmpty()) {
            getFooterContainer().setVisibility(8);
        } else {
            addFooterViews(cardViewItem.getFooterList());
        }
    }

    private final void bindGradientBarSection(RecommenderCellCardItem cardViewItem, ConstraintLayout.b params) {
        List<String> barGradientColors = cardViewItem.getBarGradientColors();
        if (barGradientColors == null || barGradientColors.isEmpty()) {
            getGradientBarView().setVisibility(8);
            params.a = MathKt.roundToInt(((RecyclerView.g0) this).itemView.getResources().getDimension(h70.d.margin_normal));
            getGuideLineStart().setLayoutParams(params);
            return;
        }
        List<String> barGradientColors2 = cardViewItem.getBarGradientColors();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(barGradientColors2, 10));
        Iterator<T> it = barGradientColors2.iterator();
        while (it.hasNext()) {
            arrayList.add(parseColor((String) it.next()));
        }
        int[] iArr = new int[arrayList.size()];
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer num = (Integer) obj;
            if (num != null) {
                iArr[i] = num.intValue();
            }
            i = i2;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setCornerRadius(0.0f);
        getGradientBarView().setBackground(gradientDrawable);
        getGradientBarView().setVisibility(0);
        params.a = MathKt.roundToInt(((RecyclerView.g0) this).itemView.getResources().getDimension(h70.d.margin_xlarge));
        getGuideLineStart().setLayoutParams(params);
    }

    private final void bindPlayAnimation(RecommenderCellCardItem cardViewItem) {
        if (cardViewItem.getPlayAnimation()) {
            getThumbnail().u();
            getTopMedia().u();
            getBottomMedia().u();
            cardViewItem.setPlayAnimation(false);
            return;
        }
        if (!getThumbnail().s()) {
            getThumbnail().setProgress(1.0f);
        }
        if (!getTopMedia().s()) {
            getThumbnail().setProgress(1.0f);
        }
        if (getBottomMedia().s()) {
            return;
        }
        getThumbnail().setProgress(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView bottomMedia_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.img_bottom_media);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout cardContent_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.card_content);
    }

    private final void clearAnimationFor(LottieAnimationView thumbnail) {
        thumbnail.l();
        com.airbnb.lottie.p drawable = thumbnail.getDrawable();
        if (drawable == null || !(drawable instanceof com.airbnb.lottie.p)) {
            return;
        }
        drawable.x();
    }

    private final Drawable computeBackground(String gradientStartColor, String gradientEndColor, String backgroundColor, GradientDrawable.Orientation gradientOrientation, int defaultColor) {
        if (gradientStartColor == null || gradientEndColor == null) {
            return new ColorDrawable(computeEffectiveColor$default(this, null, backgroundColor, defaultColor, 1, null));
        }
        int iComputeEffectiveColor$default = computeEffectiveColor$default(this, null, gradientStartColor, defaultColor, 1, null);
        int iComputeEffectiveColor$default2 = computeEffectiveColor$default(this, null, gradientEndColor, defaultColor, 1, null);
        return iComputeEffectiveColor$default != iComputeEffectiveColor$default2 ? new GradientDrawable(gradientOrientation, new int[]{iComputeEffectiveColor$default, iComputeEffectiveColor$default2}) : new ColorDrawable(iComputeEffectiveColor$default);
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
            i = h70.c.white;
        }
        return templateViewHolderRecommenderCard.computeBackground(str, str2, str3, orientation2, i);
    }

    private final int computeEffectiveColor(Integer resColor, String hexColor, int defaultColor) {
        if (resColor != null) {
            return androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), resColor.intValue());
        }
        Integer numValueOf = null;
        if (hexColor != null) {
            try {
                numValueOf = Integer.valueOf(Color.parseColor("#" + hexColor));
            } catch (Exception unused) {
            }
        }
        return numValueOf != null ? numValueOf.intValue() : androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), defaultColor);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionsView ctaActions_delegate$lambda$0(View view) {
        return (ActionsView) view.findViewById(h70.g.recommender_sub_card_actions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout description_delegate$lambda$0(View view) {
        return (LinearLayout) view.findViewById(h70.g.txt_description);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout footerContainer_delegate$lambda$0(View view) {
        return (LinearLayout) view.findViewById(h70.g.footer_container);
    }

    private final LottieAnimationView getBackgroundImage() {
        Object value = this.backgroundImage.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    private final LottieAnimationView getBottomMedia() {
        Object value = this.bottomMedia.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    private final LinearLayout getDescription() {
        Object value = this.description.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final LinearLayout getFooterContainer() {
        Object value = this.footerContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final View getGradientBarView() {
        Object value = this.gradientBarView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final Guideline getGuideLineStart() {
        Object value = this.guideLineStart.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Guideline) value;
    }

    private final TextView getHeader() {
        Object value = this.header.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getHeaderIcon() {
        Object value = this.headerIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ConstraintLayout getOuterCardContent() {
        Object value = this.outerCardContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final LottieAnimationView getThumbnail() {
        Object value = this.thumbnail.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    private final LottieAnimationView getTopMedia() {
        Object value = this.topMedia.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View gradientBarView_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.card_gradient_bar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Guideline guideLineStart_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.guideline_content_start);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView headerIcon_delegate$lambda$0(View view) {
        return (TextView) view.findViewById(h70.g.txt_header_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView header_delegate$lambda$0(View view) {
        return (TextView) view.findViewById(h70.g.txt_header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout outerCardContent_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.outer_card_content);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: IllegalArgumentException -> 0x0031, TryCatch #0 {IllegalArgumentException -> 0x0031, blocks: (B:3:0x0002, B:6:0x0009, B:8:0x0012, B:10:0x002c, B:9:0x0017), top: B:14:0x0002 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0017, please report this as an issue */
    private final Integer parseColor(String hexColor) {
        int color;
        if (hexColor != null) {
            try {
                if (hexColor.length() != 0 && hexColor.charAt(0) == '#') {
                    color = Color.parseColor(hexColor);
                } else {
                    color = Color.parseColor("#" + hexColor);
                }
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else {
            color = Color.parseColor("#" + hexColor);
        }
        return Integer.valueOf(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView subtitle_delegate$lambda$0(View view) {
        return (TextView) view.findViewById(h70.g.txt_recommender_sub_card_subtitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView thumbnail_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.img_thumbnail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView title_delegate$lambda$0(View view) {
        return (TextView) view.findViewById(h70.g.txt_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView topMedia_delegate$lambda$0(View view) {
        return view.findViewById(h70.g.img_top_media);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00eb  */
    public void bind(@NotNull RecommenderCellCardItem cardViewItem) {
        String str;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        if (cardViewItem.getThumbnail() != null) {
            ConstraintLayout.b layoutParams = getThumbnail().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = layoutParams;
            if (cardViewItem.getBigMediaPosition() == null || cardViewItem.getBigMediaPosition() != BigMediaPosition.TOP) {
                bVar.j = -1;
                bVar.i = getCardContent().getId();
            } else {
                bVar.j = getTopMedia().getId();
                bVar.i = -1;
            }
        }
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context, getThumbnail(), cardViewItem.getThumbnail(), Integer.valueOf(h70.e.card_placeholder), 0, false, 48, null);
        Context context2 = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context2, getBackgroundImage(), cardViewItem.getBackgroundImage(), null, 0, true, 24, null);
        getOuterCardContent().setBackground(computeBackground$default(this, cardViewItem.getBackgroundGradientStart(), cardViewItem.getBackgroundGradientEnd(), null, GradientDrawable.Orientation.TOP_BOTTOM, 0, 16, null));
        if (cardViewItem.getBackgroundImage() != null && cardViewItem.getThumbnail() == null) {
            getThumbnail().setVisibility(4);
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(getCardContent());
            cVar.t(getHeader().getId(), 7, h70.g.guideline_content_end, 7, 0);
            cVar.i(getCardContent());
        }
        String headerIcon = cardViewItem.getHeaderIcon();
        if (headerIcon == null) {
            headerIcon = null;
        } else if (com.disney.wdpro.facility.flex.r.b(headerIcon)) {
            Integer intOrNull = StringsKt.toIntOrNull(headerIcon, 16);
            if (intOrNull != null) {
                headerIcon = String.valueOf((char) intOrNull.intValue());
            } else {
                headerIcon = null;
            }
        }
        com.disney.wdpro.support.extensions.a.g(getHeaderIcon(), headerIcon, 0, 2, null);
        com.disney.wdpro.support.extensions.a.g(getHeader(), cardViewItem.getHeader(), 0, 2, null);
        com.disney.wdpro.support.extensions.a.g(getTitle(), cardViewItem.getTitle(), 0, 2, null);
        com.disney.wdpro.support.extensions.a.g(getSubtitle(), cardViewItem.getSubtitle(), 0, 2, null);
        String str2 = this.EMPTY;
        getDescription().removeAllViews();
        List<DescriptionDef> description = cardViewItem.getDescription();
        if (description != null) {
            str = str2;
            for (DescriptionDef descriptionDef : description) {
                View viewInflate = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext()).inflate(h70.i.template_recommender_description_part, (ViewGroup) getDescription(), false);
                TextView textView = (TextView) viewInflate.findViewById(h70.g.recommender_description_title);
                if (textView != null) {
                    com.disney.wdpro.support.extensions.a.g(textView, descriptionDef.getTitle(), 0, 2, null);
                }
                TextView textView2 = (TextView) viewInflate.findViewById(h70.g.recommender_description_subtitle);
                if (textView2 != null) {
                    com.disney.wdpro.support.extensions.a.g(textView2, descriptionDef.getSubtitle(), 0, 2, null);
                }
                String title = descriptionDef.getTitle();
                if (title == null) {
                    title = this.EMPTY;
                }
                str2 = ((Object) str2) + title + SpecialEventCommerceConstants.WHITESPACE + this.COMMA;
                String subtitle = descriptionDef.getSubtitle();
                if (subtitle == null) {
                    subtitle = this.EMPTY;
                }
                str = ((Object) str) + subtitle + SpecialEventCommerceConstants.WHITESPACE + this.COMMA;
                getDescription().addView(viewInflate);
            }
            getDescription().setVisibility(0);
        } else {
            str = str2;
        }
        List<String> bullets = cardViewItem.getBullets();
        if (bullets != null) {
            for (String str3 : bullets) {
                if (str3.length() > 0) {
                    View viewInflate2 = LayoutInflater.from(((RecyclerView.g0) this).itemView.getContext()).inflate(h70.i.template_recommender_ra_bullets_description_part, (ViewGroup) getDescription(), false);
                    TextView textView3 = (TextView) viewInflate2.findViewById(h70.g.recommender_ra_bullet);
                    if (textView3 != null) {
                        textView3.setText(str3);
                    }
                    String str4 = ((Object) str) + str3 + SpecialEventCommerceConstants.WHITESPACE + this.COMMA;
                    getDescription().addView(viewInflate2);
                    str = str4;
                }
            }
        }
        String string = ((RecyclerView.g0) this).itemView.getContext().getString(h70.l.accessibility_dashboard_card);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String header = cardViewItem.getHeader();
        if (header == null) {
            header = this.EMPTY;
        }
        String title2 = cardViewItem.getTitle();
        String subtitle2 = cardViewItem.getSubtitle();
        if (subtitle2 == null) {
            subtitle2 = this.EMPTY;
        }
        com.disney.wdpro.facility.flex.b.g(getCardContent(), com.disney.wdpro.commons.utils.m.e(string, new Object[]{header, title2, subtitle2, str2, str}));
        if (cardViewItem.getBigMedia() != null) {
            LottieAnimationView bottomMedia = (cardViewItem.getBigMediaPosition() == null || cardViewItem.getBigMediaPosition() != BigMediaPosition.TOP) ? getBottomMedia() : getTopMedia();
            bottomMedia.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = bottomMedia.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.LayoutParams layoutParams3 = (ConstraintLayout.b) layoutParams2;
            Float bigMediaRatio = cardViewItem.getBigMediaRatio();
            StringBuilder sb = new StringBuilder();
            sb.append(bigMediaRatio);
            ((ConstraintLayout.b) layoutParams3).I = sb.toString();
            bottomMedia.setLayoutParams(layoutParams3);
            Context context3 = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context3, bottomMedia, cardViewItem.getBigMedia(), null, 0, false, 56, null);
        } else {
            getTopMedia().setVisibility(8);
            getBottomMedia().setVisibility(8);
        }
        bindCtas(cardViewItem);
        bindFooterList(cardViewItem);
        CTA moduleCTA = cardViewItem.getModuleCTA();
        if (moduleCTA != null) {
            com.disney.wdpro.support.extensions.a.i(getCardContent(), moduleCTA, this.actionHandler, false, 0, 12, null);
        }
        bindPlayAnimation(cardViewItem);
        ViewGroup.LayoutParams layoutParams4 = getGuideLineStart().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        bindGradientBarSection(cardViewItem, (ConstraintLayout.b) layoutParams4);
    }

    public final void clearLottieAnimationOnViewRecycled() {
        clearAnimationFor(getThumbnail());
        clearAnimationFor(getBottomMedia());
        clearAnimationFor(getTopMedia());
    }

    @NotNull
    protected final ConstraintLayout getCardContent() {
        Object value = this.cardContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    @NotNull
    protected final ActionsView getCtaActions() {
        Object value = this.ctaActions.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ActionsView) value;
    }

    @NotNull
    protected final TextView getSubtitle() {
        Object value = this.subtitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @NotNull
    protected final TextView getTitle() {
        Object value = this.title.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }
}
