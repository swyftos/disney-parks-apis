package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.flex.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J,\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateTitleAndIcon;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/TitleAndIconCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "tmpTitleAndIconBackgroundContainer", "Landroid/widget/ImageView;", "tmpTitleAndIconTitle", "Landroid/widget/TextView;", "tmpTitleAndIconImage", "Lcom/airbnb/lottie/LottieAnimationView;", "tmpTitleAndIconActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "bind", "", "cardViewItem", "setCTAs", "actionPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionSecondary", "actionModule", "view", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateTitleAndIcon\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2120:1\n1#2:2121\n*E\n"})
public final class TemplateTitleAndIcon extends ViewHolder<CardViewItem<TitleAndIconCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ActionsView tmpTitleAndIconActions;

    @NotNull
    private final ImageView tmpTitleAndIconBackgroundContainer;

    @NotNull
    private final LottieAnimationView tmpTitleAndIconImage;

    @NotNull
    private final TextView tmpTitleAndIconTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTitleAndIcon(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g.tmp_title_and_icon_background_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmpTitleAndIconBackgroundContainer = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.tmp_title_and_icon_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmpTitleAndIconTitle = (TextView) viewFindViewById2;
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(h70.g.tmp_title_and_icon_image);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
        this.tmpTitleAndIconImage = lottieAnimationViewFindViewById;
        Object objFindViewById = view.findViewById(h70.g.tmp_title_and_icon_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmpTitleAndIconActions = (ActionsView) objFindViewById;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<TitleAndIconCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.g0) this).itemView;
        TitleAndIconCardItem titleAndIconCardItem = (TitleAndIconCardItem) cardViewItem.getCardItem();
        String imageRef = titleAndIconCardItem.getImageDefinition().getImageRef();
        if (imageRef != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            r.k(context, imageRef, this.tmpTitleAndIconImage, null, null, false, null, 120, null);
        }
        String imageRef2 = titleAndIconCardItem.getBackgroundImageDefinition().getImageRef();
        if (imageRef2 != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            r.k(context2, imageRef2, this.tmpTitleAndIconBackgroundContainer, null, null, false, null, 120, null);
        }
        Text title = titleAndIconCardItem.getTitle();
        this.tmpTitleAndIconTitle.setText(title.getText());
        String string = ((RecyclerView.g0) this).itemView.getResources().getString(h70.l.accessibility_dashboard_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.tmpTitleAndIconTitle.setContentDescription(com.disney.wdpro.commons.utils.m.e(string, new Object[]{title.getAccessibilityText()}));
        CTA primaryCta = titleAndIconCardItem.getPrimaryCta();
        CTA secondaryCta = titleAndIconCardItem.getSecondaryCta();
        CTA moduleCta = titleAndIconCardItem.getModuleCta();
        View view2 = ((RecyclerView.g0) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        setCTAs(primaryCta, secondaryCta, moduleCta, view2);
    }

    public final void setCTAs(@Nullable CTA actionPrimary, @Nullable CTA actionSecondary, @Nullable CTA actionModule, @NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.tmpTitleAndIconActions.setActions(actionPrimary, actionSecondary, this.actionHandler, com.disney.wdpro.support.extensions.a.a(actionPrimary, actionModule), com.disney.wdpro.support.extensions.a.a(actionSecondary, actionModule));
        if (actionModule != null) {
            super.setupAction(view, actionModule, this.actionHandler);
        }
    }
}
