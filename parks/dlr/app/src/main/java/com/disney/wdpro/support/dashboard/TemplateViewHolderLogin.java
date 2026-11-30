package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderLogin;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/Inline2ButtonCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "tmploginImgvwLogo", "Landroid/widget/ImageView;", "tmploginTxvwSubtitle", "Landroid/widget/TextView;", "tmploginActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderLogin extends ViewHolder<CardViewItem<Inline2ButtonCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final ActionsView tmploginActions;

    @NotNull
    private final ImageView tmploginImgvwLogo;

    @NotNull
    private final TextView tmploginTxvwSubtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderLogin(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g.tmplogin_imgvw_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmploginImgvwLogo = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.tmplogin_txvw_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmploginTxvwSubtitle = (TextView) viewFindViewById2;
        Object objFindViewById = view.findViewById(h70.g.tmplogin_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmploginActions = (ActionsView) objFindViewById;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<Inline2ButtonCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        Inline2ButtonCardItem inline2ButtonCardItem = (Inline2ButtonCardItem) cardViewItem.getCardItem();
        Context context = ((RecyclerView.g0) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageDefinition imageDefinition = inline2ButtonCardItem.getImageDefinition();
        String imageRef = imageDefinition != null ? imageDefinition.getImageRef() : null;
        ViewHolder.loadImage$default(this, context, imageRef == null ? "" : imageRef, this.tmploginImgvwLogo, Integer.valueOf(h70.e.my_disney_login_logo), null, 16, null);
        ImageView imageView = this.tmploginImgvwLogo;
        ImageDefinition imageDefinition2 = inline2ButtonCardItem.getImageDefinition();
        imageView.setContentDescription(imageDefinition2 != null ? imageDefinition2.getAccessibilityText() : null);
        setText(this.tmploginTxvwSubtitle, inline2ButtonCardItem.getText());
        TextView textView = this.tmploginTxvwSubtitle;
        Text text = inline2ButtonCardItem.getText();
        String accessibilityText = text != null ? text.getAccessibilityText() : null;
        if (accessibilityText == null) {
            accessibilityText = "";
        }
        ImageDefinition imageDefinition3 = inline2ButtonCardItem.getImageDefinition();
        String accessibilityText2 = imageDefinition3 != null ? imageDefinition3.getAccessibilityText() : null;
        textView.setContentDescription(accessibilityText + SpecialEventCommerceConstants.WHITESPACE + (accessibilityText2 != null ? accessibilityText2 : ""));
        ActionsView.setActions$default(this.tmploginActions, inline2ButtonCardItem.getPrimaryCta(), inline2ButtonCardItem.getSecondaryCta(), this.actionHandler, false, false, 24, null);
    }
}
