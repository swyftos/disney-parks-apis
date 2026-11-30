package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderLogin;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/Inline2ButtonCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "bind", "", "cardViewItem", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderLogin extends ViewHolder<CardViewItem<Inline2ButtonCardItem>> {
    private final ActionHandler actionHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderLogin(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<Inline2ButtonCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        Inline2ButtonCardItem inline2ButtonCardItem = (Inline2ButtonCardItem) cardViewItem.getCardItem();
        TemplateViewHolderLogin templateViewHolderLogin = this;
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        ImageDefinition imageDefinition = inline2ButtonCardItem.getImageDefinition();
        String imageRef = imageDefinition != null ? imageDefinition.getImageRef() : null;
        if (imageRef == null) {
            imageRef = "";
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.tmplogin_imgvw_logo);
        Intrinsics.checkNotNullExpressionValue(imageView, "tmplogin_imgvw_logo");
        ViewHolder.loadImage$default(templateViewHolderLogin, context, imageRef, imageView, Integer.valueOf(R.drawable.d_account_logo), null, 16, null);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.tmplogin_imgvw_logo);
        ImageDefinition imageDefinition2 = inline2ButtonCardItem.getImageDefinition();
        imageView2.setContentDescription(imageDefinition2 != null ? imageDefinition2.getAccessibilityText() : null);
        TextView textView = (TextView) view.findViewById(R.id.tmplogin_txvw_subtitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tmplogin_txvw_subtitle");
        setText(textView, inline2ButtonCardItem.getText());
        TextView textView2 = (TextView) view.findViewById(R.id.tmplogin_txvw_subtitle);
        StringBuilder sb = new StringBuilder();
        Text text = inline2ButtonCardItem.getText();
        String accessibilityText = text != null ? text.getAccessibilityText() : null;
        if (accessibilityText == null) {
            accessibilityText = "";
        }
        StringBuilder sbAppend = sb.append(accessibilityText).append(' ');
        ImageDefinition imageDefinition3 = inline2ButtonCardItem.getImageDefinition();
        String accessibilityText2 = imageDefinition3 != null ? imageDefinition3.getAccessibilityText() : null;
        textView2.setContentDescription(sbAppend.append(accessibilityText2 != null ? accessibilityText2 : "").toString());
        ActionsView actionsView = (ActionsView) view.findViewById(R.id.tmplogin_actions);
        Intrinsics.checkNotNullExpressionValue(actionsView, "tmplogin_actions");
        ActionsView.setActions$default(actionsView, inline2ButtonCardItem.getPrimaryCta(), inline2ButtonCardItem.getSecondaryCta(), this.actionHandler, false, false, 24, null);
    }
}
