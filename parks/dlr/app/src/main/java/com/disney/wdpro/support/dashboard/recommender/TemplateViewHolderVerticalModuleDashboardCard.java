package com.disney.wdpro.support.dashboard.recommender;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardViewItem;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.VerticalModuleDashboardCardItem;
import com.disney.wdpro.support.dashboard.ViewHolder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 82\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00018B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R\u0016\u0010&\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!R\u0014\u0010+\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010.\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010,R\u0014\u00106\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b6\u0010,R\u0014\u00107\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b7\u0010,¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/dashboard/recommender/TemplateViewHolderVerticalModuleDashboardCard;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "", "darkMode", "", "getPrimaryTextColorResId", "(Z)I", "getCtaColorResId", "cardViewItem", "", "bind", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "Landroid/widget/TextView;", "view", "", "text", "setAccessibilityText", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "moduleTitle", "Landroid/widget/TextView;", "moduleSubTitle", "moduleCTA", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mainContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/airbnb/lottie/LottieAnimationView;", "topBackgroundImage", "Lcom/airbnb/lottie/LottieAnimationView;", "middleBackgroundImage", "bottomBackgroundImage", "Landroidx/recyclerview/widget/RecyclerView;", "subCardRv", "Landroidx/recyclerview/widget/RecyclerView;", "headerSection", "spaceSmall", "I", "extendedBottomSpace", "sectionCardTopSpace", "Lq70/e;", "decorator", "Lq70/e;", "Lcom/disney/wdpro/support/dashboard/recommender/VerticalModuleRecommenderCardAdapter;", "verticalModuleSubCardAdapter", "Lcom/disney/wdpro/support/dashboard/recommender/VerticalModuleRecommenderCardAdapter;", "whiteColor", "primaryColor", "ctaColor", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class TemplateViewHolderVerticalModuleDashboardCard extends ViewHolder<CardViewItem<VerticalModuleDashboardCardItem>> {

    @NotNull
    public static final String ACCESSIBILITY_BUTTON_TYPE = "Button";

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private LottieAnimationView bottomBackgroundImage;
    private final int ctaColor;
    private q70.e decorator;
    private final int extendedBottomSpace;

    @NotNull
    private final ConstraintLayout headerSection;

    @NotNull
    private ConstraintLayout mainContainer;

    @NotNull
    private LottieAnimationView middleBackgroundImage;

    @NotNull
    private TextView moduleCTA;

    @NotNull
    private TextView moduleSubTitle;

    @NotNull
    private TextView moduleTitle;
    private final int primaryColor;
    private final int sectionCardTopSpace;
    private final int spaceSmall;

    @NotNull
    private final RecyclerView subCardRv;

    @NotNull
    private LottieAnimationView topBackgroundImage;

    @NotNull
    private final VerticalModuleRecommenderCardAdapter verticalModuleSubCardAdapter;
    private final int whiteColor;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderVerticalModuleDashboardCard(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g.vertical_module_card_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.moduleTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.vertical_module_card_sub_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.moduleSubTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g.vertical_module_card_secondary_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.moduleCTA = (TextView) viewFindViewById3;
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(h70.g.vertical_module_root_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.mainContainer = constraintLayoutFindViewById;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g.top_background_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.topBackgroundImage = lottieAnimationViewFindViewById;
        LottieAnimationView lottieAnimationViewFindViewById2 = view.findViewById(h70.g.middle_background_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById2, "findViewById(...)");
        this.middleBackgroundImage = lottieAnimationViewFindViewById2;
        LottieAnimationView lottieAnimationViewFindViewById3 = view.findViewById(h70.g.bottom_background_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById3, "findViewById(...)");
        this.bottomBackgroundImage = lottieAnimationViewFindViewById3;
        RecyclerView recyclerViewFindViewById = view.findViewById(h70.g.sub_cards_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.subCardRv = recyclerViewFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = view.findViewById(h70.g.header_section);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.headerSection = constraintLayoutFindViewById2;
        this.spaceSmall = (int) view.getContext().getResources().getDimension(h70.d.margin_small);
        this.extendedBottomSpace = (int) view.getContext().getResources().getDimension(h70.d.margin_xlarge);
        this.sectionCardTopSpace = (int) view.getContext().getResources().getDimension(h70.d.vertical_module_section_recommended_card_top_space);
        this.verticalModuleSubCardAdapter = new VerticalModuleRecommenderCardAdapter(new ArrayList(), actionHandler);
        this.whiteColor = h70.c.text_white;
        this.primaryColor = h70.c.vertical_module_primary_color;
        this.ctaColor = h70.c.vertical_module_cta_color;
    }

    private final int getCtaColorResId(boolean darkMode) {
        return androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), darkMode ? this.whiteColor : this.ctaColor);
    }

    private final int getPrimaryTextColorResId(boolean darkMode) {
        return androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), darkMode ? this.whiteColor : this.primaryColor);
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<VerticalModuleDashboardCardItem> cardViewItem) {
        String accessibilityText;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        this.mainContainer.setBackground(ViewHolder.computeBackground$default(this, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getBackgroundGradientStart(), ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getBackgroundGradientEnd(), null, GradientDrawable.Orientation.TOP_BOTTOM, 0, 16, null));
        this.headerSection.getLayoutTransition().enableTransitionType(4);
        q70.e eVar = null;
        com.disney.wdpro.support.extensions.a.g(this.moduleTitle, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getTitle(), 0, 2, null);
        this.moduleTitle.setTextColor(getPrimaryTextColorResId(((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getDarkMode()));
        setAccessibilityText(this.moduleTitle, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getTitleAccessibility());
        com.disney.wdpro.support.extensions.a.g(this.moduleSubTitle, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSubTitle(), 0, 2, null);
        this.moduleSubTitle.setTextColor(getPrimaryTextColorResId(((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getDarkMode()));
        setAccessibilityText(this.moduleSubTitle, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSubTitleAccessibility());
        this.moduleCTA.setTextColor(getCtaColorResId(((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getDarkMode()));
        if (((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSecondaryCta() != null) {
            this.moduleCTA.setVisibility(0);
            CTA secondaryCta = ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSecondaryCta();
            Text text = secondaryCta != null ? secondaryCta.getText() : null;
            TextView textView = this.moduleCTA;
            if (text == null || (accessibilityText = text.getAccessibilityText()) == null) {
                accessibilityText = "";
            }
            textView.setContentDescription(accessibilityText + " Button");
            com.disney.wdpro.support.extensions.a.g(this.moduleCTA, text != null ? text.getText() : null, 0, 2, null);
            TextView textView2 = this.moduleCTA;
            Intrinsics.checkNotNull(textView2, "null cannot be cast to non-null type android.view.View");
            CTA secondaryCta2 = ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getSecondaryCta();
            Intrinsics.checkNotNull(secondaryCta2);
            setupAction((View) textView2, secondaryCta2, this.actionHandler);
        } else {
            this.moduleCTA.setVisibility(8);
        }
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context, this.topBackgroundImage, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getTopBackgroundImage(), null, 0, false, 56, null);
        Context context2 = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context2, this.middleBackgroundImage, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getMiddleBackgroundImage(), null, 0, false, 56, null);
        Context context3 = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        TemplateViewHolderVerticalModuleDashboardCardKt.loadImage$default(context3, this.bottomBackgroundImage, ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getBottomBackgroundImage(), null, 0, false, 56, null);
        List<RecommenderCellCardItem> cards = ((VerticalModuleDashboardCardItem) cardViewItem.getCardItem()).getCards();
        List<RecommenderCellCardItem> list = cards;
        if (list == null || list.isEmpty()) {
            this.subCardRv.setVisibility(8);
            return;
        }
        this.subCardRv.setVisibility(0);
        this.verticalModuleSubCardAdapter.setData(cards);
        this.subCardRv.setAdapter(this.verticalModuleSubCardAdapter);
        this.subCardRv.setItemAnimator(new com.disney.wdpro.facility.flex.animation.d());
        this.subCardRv.setNestedScrollingEnabled(false);
        this.subCardRv.setLayoutManager(new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 1, false));
        this.subCardRv.setHasFixedSize(false);
        this.decorator = new q70.e(0, this.spaceSmall, 0, 0, this.sectionCardTopSpace, this.extendedBottomSpace, cards, 13, null);
        try {
            this.subCardRv.removeItemDecorationAt(0);
        } catch (IndexOutOfBoundsException e) {
            LogInstrumentation.e("TemplateViewHolderVerticalModuleDashboardCard", String.valueOf(e.getMessage()));
        }
        RecyclerView recyclerView = this.subCardRv;
        q70.e eVar2 = this.decorator;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decorator");
        } else {
            eVar = eVar2;
        }
        recyclerView.addItemDecoration(eVar);
        if (cards.size() == 1 && cards.get(0).getCardType() == RecommenderCardType.onboarding) {
            this.topBackgroundImage.setVisibility(8);
            this.middleBackgroundImage.setVisibility(8);
            this.bottomBackgroundImage.setVisibility(8);
        } else {
            this.topBackgroundImage.setVisibility(0);
            this.middleBackgroundImage.setVisibility(0);
            this.bottomBackgroundImage.setVisibility(0);
        }
    }

    public final void setAccessibilityText(@NotNull TextView view, @Nullable String text) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (text == null || text.length() == 0) {
            return;
        }
        view.setContentDescription(text);
    }
}
