package com.disney.wdpro.support.dashboard.recommender;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.VerticalModuleDashboardCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.disney.wdpro.support.decorators.RecommenderSubCardDecoration;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.util.animation.DashBoardItemAnimator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateViewHolderVerticalModuleDashboardCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 ,2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001,B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0003J\u0010\u0010'\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0003J\u0018\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00152\b\u0010*\u001a\u0004\u0018\u00010+R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u000b*\u0004\u0018\u00010\u00120\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u000b*\u0004\u0018\u00010\u00150\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u000b*\u0004\u0018\u00010\u00150\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u000b*\u0004\u0018\u00010\u00150\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u000b*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderVerticalModuleDashboardCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bottomBackgroundImage", "Lcom/airbnb/lottie/LottieAnimationView;", "kotlin.jvm.PlatformType", "ctaColor", "", "decorator", "Lcom/disney/wdpro/support/decorators/RecommenderSubCardDecoration;", "extendedBottomSpace", "mainContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "middleBackgroundImage", "moduleCTA", "Landroid/widget/TextView;", "moduleSubTitle", "moduleTitle", "primaryColor", "sectionCardTopSpace", "spaceSmall", "subCardRv", "Landroidx/recyclerview/widget/RecyclerView;", "topBackgroundImage", "verticalModuleSubCardAdapter", "Lcom/disney/wdpro/support/dashboard/recommender/VerticalModuleRecommenderCardAdapter;", "whiteColor", "bind", "", "cardViewItem", "getCtaColorResId", "darkMode", "", "getPrimaryTextColorResId", "setAccessibilityText", "view", "text", "", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderVerticalModuleDashboardCard extends ViewHolder<CardViewItem<VerticalModuleDashboardCardItem>> {
    public static final String ACCESSIBILITY_BUTTON_TYPE = "Button";
    private final ActionHandler actionHandler;
    private LottieAnimationView bottomBackgroundImage;
    private final int ctaColor;
    private RecommenderSubCardDecoration decorator;
    private final int extendedBottomSpace;
    private ConstraintLayout mainContainer;
    private LottieAnimationView middleBackgroundImage;
    private TextView moduleCTA;
    private TextView moduleSubTitle;
    private TextView moduleTitle;
    private final int primaryColor;
    private final int sectionCardTopSpace;
    private final int spaceSmall;
    private final RecyclerView subCardRv;
    private LottieAnimationView topBackgroundImage;
    private final VerticalModuleRecommenderCardAdapter verticalModuleSubCardAdapter;
    private final int whiteColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderVerticalModuleDashboardCard(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.moduleTitle = (TextView) view.findViewById(R.id.vertical_module_card_title);
        this.moduleSubTitle = (TextView) view.findViewById(R.id.vertical_module_card_sub_title);
        this.moduleCTA = (TextView) view.findViewById(R.id.vertical_module_card_secondary_cta);
        this.mainContainer = view.findViewById(R.id.vertical_module_root_container);
        this.topBackgroundImage = view.findViewById(R.id.top_background_image);
        this.middleBackgroundImage = view.findViewById(R.id.middle_background_image);
        this.bottomBackgroundImage = view.findViewById(R.id.bottom_background_image);
        this.subCardRv = view.findViewById(R.id.sub_cards_rv);
        this.spaceSmall = (int) view.getContext().getResources().getDimension(R.dimen.margin_small);
        this.extendedBottomSpace = (int) view.getContext().getResources().getDimension(R.dimen.margin_xlarge);
        this.sectionCardTopSpace = (int) view.getContext().getResources().getDimension(R.dimen.vertical_module_section_recommended_card_top_space);
        this.verticalModuleSubCardAdapter = new VerticalModuleRecommenderCardAdapter(new ArrayList(), actionHandler);
        this.whiteColor = R.color.text_white;
        this.primaryColor = R.color.vertical_module_primary_color;
        this.ctaColor = R.color.vertical_module_cta_color;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<VerticalModuleDashboardCardItem> cardViewItem) {
        String accessibilityText;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        this.mainContainer.setBackground(ViewHolder.computeBackground$default(this, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getBackgroundGradientStart(), ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getBackgroundGradientEnd(), null, GradientDrawable.Orientation.TOP_BOTTOM, 0, 16, null));
        ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.header_section).getLayoutTransition().enableTransitionType(4);
        TextView textView = this.moduleTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "moduleTitle");
        RecommenderSubCardDecoration recommenderSubCardDecoration = null;
        CommonExtensionsKt.setTextWithVisibilityToggle$default(textView, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getTitle(), 0, 2, (Object) null);
        this.moduleTitle.setTextColor(getPrimaryTextColorResId(((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getDarkMode()));
        TextView textView2 = this.moduleTitle;
        Intrinsics.checkNotNullExpressionValue(textView2, "moduleTitle");
        setAccessibilityText(textView2, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getTitleAccessibility());
        TextView textView3 = this.moduleSubTitle;
        Intrinsics.checkNotNullExpressionValue(textView3, "moduleSubTitle");
        CommonExtensionsKt.setTextWithVisibilityToggle$default(textView3, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSubTitle(), 0, 2, (Object) null);
        this.moduleSubTitle.setTextColor(getPrimaryTextColorResId(((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getDarkMode()));
        TextView textView4 = this.moduleSubTitle;
        Intrinsics.checkNotNullExpressionValue(textView4, "moduleSubTitle");
        setAccessibilityText(textView4, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSubTitleAccessibility());
        this.moduleCTA.setTextColor(getCtaColorResId(((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getDarkMode()));
        if (((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSecondaryCta() != null) {
            this.moduleCTA.setVisibility(0);
            CTA secondaryCta = ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSecondaryCta();
            Text text = secondaryCta != null ? secondaryCta.getText() : null;
            TextView textView5 = this.moduleCTA;
            StringBuilder sb = new StringBuilder();
            if (text == null || (accessibilityText = text.getAccessibilityText()) == null) {
                accessibilityText = "";
            }
            textView5.setContentDescription(sb.append(accessibilityText).append(" Button").toString());
            TextView textView6 = this.moduleCTA;
            Intrinsics.checkNotNullExpressionValue(textView6, "moduleCTA");
            CommonExtensionsKt.setTextWithVisibilityToggle$default(textView6, text != null ? text.getText() : null, 0, 2, (Object) null);
            TextView textView7 = this.moduleCTA;
            Intrinsics.checkNotNull(textView7, "null cannot be cast to non-null type android.view.View");
            CTA secondaryCta2 = ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSecondaryCta();
            Intrinsics.checkNotNull(secondaryCta2);
            setupAction((View) textView7, secondaryCta2, this.actionHandler);
        } else {
            this.moduleCTA.setVisibility(8);
        }
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        LottieAnimationView lottieAnimationView = this.topBackgroundImage;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "topBackgroundImage");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context, lottieAnimationView, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getTopBackgroundImage(), null, 0, false, 56, null);
        Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "itemView.context");
        LottieAnimationView lottieAnimationView2 = this.middleBackgroundImage;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "middleBackgroundImage");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context2, lottieAnimationView2, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getMiddleBackgroundImage(), null, 0, false, 56, null);
        Context context3 = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "itemView.context");
        LottieAnimationView lottieAnimationView3 = this.bottomBackgroundImage;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "bottomBackgroundImage");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context3, lottieAnimationView3, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getBottomBackgroundImage(), null, 0, false, 56, null);
        List<RecommenderCellCardItem> cards = ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getCards();
        List<RecommenderCellCardItem> list = cards;
        if (list != null && !list.isEmpty()) {
            this.subCardRv.setVisibility(0);
            this.verticalModuleSubCardAdapter.setData(cards);
            this.subCardRv.setAdapter(this.verticalModuleSubCardAdapter);
            this.subCardRv.setItemAnimator(new DashBoardItemAnimator());
            this.subCardRv.setNestedScrollingEnabled(false);
            this.subCardRv.setLayoutManager(new LinearLayoutManager(((RecyclerView.ViewHolder) this).itemView.getContext(), 1, false));
            this.subCardRv.setHasFixedSize(false);
            this.decorator = new RecommenderSubCardDecoration(0, this.spaceSmall, 0, 0, this.sectionCardTopSpace, this.extendedBottomSpace, cards, 13, null);
            try {
                this.subCardRv.removeItemDecorationAt(0);
            } catch (IndexOutOfBoundsException e) {
                Log.e("TemplateViewHolderVerticalModuleDashboardCard", String.valueOf(e.getMessage()));
            }
            RecyclerView recyclerView = this.subCardRv;
            RecommenderSubCardDecoration recommenderSubCardDecoration2 = this.decorator;
            if (recommenderSubCardDecoration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decorator");
            } else {
                recommenderSubCardDecoration = recommenderSubCardDecoration2;
            }
            recyclerView.addItemDecoration(recommenderSubCardDecoration);
            if (cards.size() == 1 && cards.get(0).getCardType() == RecommenderCardType.onboarding) {
                this.topBackgroundImage.setVisibility(8);
                this.middleBackgroundImage.setVisibility(8);
                this.bottomBackgroundImage.setVisibility(8);
                return;
            } else {
                this.topBackgroundImage.setVisibility(0);
                this.middleBackgroundImage.setVisibility(0);
                this.bottomBackgroundImage.setVisibility(0);
                return;
            }
        }
        this.subCardRv.setVisibility(8);
    }

    public final void setAccessibilityText(TextView view, String text) {
        Intrinsics.checkNotNullParameter(view, "view");
        String str = text;
        if (str == null || str.length() == 0) {
            return;
        }
        view.setContentDescription(str);
    }

    private final int getPrimaryTextColorResId(boolean darkMode) {
        int i;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        if (darkMode) {
            i = this.whiteColor;
        } else {
            i = this.primaryColor;
        }
        return ContextCompat.getColor(context, i);
    }

    private final int getCtaColorResId(boolean darkMode) {
        int i;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        if (darkMode) {
            i = this.whiteColor;
        } else {
            i = this.ctaColor;
        }
        return ContextCompat.getColor(context, i);
    }
}
