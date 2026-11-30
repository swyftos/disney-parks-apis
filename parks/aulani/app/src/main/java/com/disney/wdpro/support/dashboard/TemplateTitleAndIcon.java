package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.util.ImageUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J,\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateTitleAndIcon;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/TitleAndIconCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "actionsView", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "getActionsView", "()Lcom/disney/wdpro/support/dashboard/ActionsView;", "bind", "", "cardViewItem", "setCTAs", "actionPrimary", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionSecondary", "actionModule", "view", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateTitleAndIcon extends ViewHolder<CardViewItem<TitleAndIconCardItem>> {
    private final ActionHandler actionHandler;
    private final ActionsView actionsView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTitleAndIcon(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.actionsView = (ActionsView) view.findViewById(R.id.tmp_title_and_icon_actions);
    }

    public final ActionsView getActionsView() {
        return this.actionsView;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<TitleAndIconCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        TitleAndIconCardItem titleAndIconCardItem = (TitleAndIconCardItem) cardViewItem.getCardItem();
        String imageRef = titleAndIconCardItem.getImageDefinition().getImageRef();
        if (imageRef != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.tmp_title_and_icon_image);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "tmp_title_and_icon_image");
            ImageUtils.loadImage$default(context, imageRef, (ImageView) lottieAnimationViewFindViewById, (Integer) null, (Drawable) null, false, (Bitmap) null, 120, (Object) null);
        }
        String imageRef2 = titleAndIconCardItem.getBackgroundImageDefinition().getImageRef();
        if (imageRef2 != null) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            ImageView imageView = (ImageView) view.findViewById(R.id.tmp_title_and_icon_background_container);
            Intrinsics.checkNotNullExpressionValue(imageView, "tmp_title_and_icon_background_container");
            ImageUtils.loadImage$default(context2, imageRef2, imageView, (Integer) null, (Drawable) null, false, (Bitmap) null, 120, (Object) null);
        }
        Text title = titleAndIconCardItem.getTitle();
        TextView textView = (TextView) view.findViewById(R.id.tmp_title_and_icon_title);
        if (textView != null) {
            textView.setText(title.getText());
        }
        TextView textView2 = (TextView) view.findViewById(R.id.tmp_title_and_icon_title);
        if (textView2 != null) {
            textView2.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R.string.accessibility_dashboard_button, title.getAccessibilityText()));
        }
        CTA primaryCta = titleAndIconCardItem.getPrimaryCta();
        CTA secondaryCta = titleAndIconCardItem.getSecondaryCta();
        CTA moduleCta = titleAndIconCardItem.getModuleCta();
        View view2 = ((RecyclerView.ViewHolder) this).itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        setCTAs(primaryCta, secondaryCta, moduleCta, view2);
    }

    public final void setCTAs(CTA actionPrimary, CTA actionSecondary, CTA actionModule, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ActionsView actionsView = this.actionsView;
        if (actionsView != null) {
            actionsView.setActions(actionPrimary, actionSecondary, this.actionHandler, CommonExtensionsKt.isDeeplinkSame(actionPrimary, actionModule), CommonExtensionsKt.isDeeplinkSame(actionSecondary, actionModule));
        }
        if (actionModule != null) {
            super.setupAction(view, actionModule, this.actionHandler);
        }
    }
}
