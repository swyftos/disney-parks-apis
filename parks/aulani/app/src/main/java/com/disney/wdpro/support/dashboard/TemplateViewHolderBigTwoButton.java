package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderBigTwoButton;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/BigTwoButtonCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "item", "bind", "", "cardViewItem", "setTextViewDrawableColor", "textView", "Landroid/widget/TextView;", TtmlNode.ATTR_TTS_COLOR, "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderBigTwoButton extends ViewHolder<CardViewItem<BigTwoButtonCardItem>> {
    private final ActionHandler actionHandler;
    private CardViewItem<BigTwoButtonCardItem> item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderBigTwoButton(View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        ((TextView) view.findViewById(R.id.txtvw_left_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderBigTwoButton$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TemplateViewHolderBigTwoButton._init_$lambda$0(this.f$0, view2);
            }
        });
        ((TextView) view.findViewById(R.id.txtvw_right_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderBigTwoButton$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TemplateViewHolderBigTwoButton._init_$lambda$1(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(TemplateViewHolderBigTwoButton templateViewHolderBigTwoButton, View view) {
        Intrinsics.checkNotNullParameter(templateViewHolderBigTwoButton, "this$0");
        ActionHandler actionHandler = templateViewHolderBigTwoButton.actionHandler;
        CardViewItem<BigTwoButtonCardItem> cardViewItem = templateViewHolderBigTwoButton.item;
        CardViewItem<BigTwoButtonCardItem> cardViewItem2 = null;
        if (cardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
            cardViewItem = null;
        }
        CTA leftCta = ((BigTwoButtonCardItem) cardViewItem.getCardItem()).getLeftCta();
        Intrinsics.checkNotNull(leftCta);
        Action action = leftCta.getAction();
        CardViewItem<BigTwoButtonCardItem> cardViewItem3 = templateViewHolderBigTwoButton.item;
        if (cardViewItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
        } else {
            cardViewItem2 = cardViewItem3;
        }
        CTA leftCta2 = ((BigTwoButtonCardItem) cardViewItem2.getCardItem()).getLeftCta();
        Intrinsics.checkNotNull(leftCta2);
        actionHandler.handleAction(action, leftCta2.getAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(TemplateViewHolderBigTwoButton templateViewHolderBigTwoButton, View view) {
        Intrinsics.checkNotNullParameter(templateViewHolderBigTwoButton, "this$0");
        ActionHandler actionHandler = templateViewHolderBigTwoButton.actionHandler;
        CardViewItem<BigTwoButtonCardItem> cardViewItem = templateViewHolderBigTwoButton.item;
        CardViewItem<BigTwoButtonCardItem> cardViewItem2 = null;
        if (cardViewItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
            cardViewItem = null;
        }
        CTA rightCta = ((BigTwoButtonCardItem) cardViewItem.getCardItem()).getRightCta();
        Intrinsics.checkNotNull(rightCta);
        Action action = rightCta.getAction();
        CardViewItem<BigTwoButtonCardItem> cardViewItem3 = templateViewHolderBigTwoButton.item;
        if (cardViewItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("item");
        } else {
            cardViewItem2 = cardViewItem3;
        }
        CTA rightCta2 = ((BigTwoButtonCardItem) cardViewItem2.getCardItem()).getRightCta();
        Intrinsics.checkNotNull(rightCta2);
        actionHandler.handleAction(action, rightCta2.getAnalytics());
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<BigTwoButtonCardItem> cardViewItem) {
        FontDrawable fontDrawable;
        FontDrawable fontDrawable2;
        String imageRef;
        String imageRef2;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        this.item = cardViewItem;
        BigTwoButtonCardItem bigTwoButtonCardItem = (BigTwoButtonCardItem) cardViewItem.getCardItem();
        ImageDefinition leftImage = bigTwoButtonCardItem.getLeftImage();
        if (leftImage == null || (imageRef2 = leftImage.getImageRef()) == null) {
            fontDrawable = null;
        } else {
            char cCharAt = imageRef2.charAt(0);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            fontDrawable = new FontDrawable(context, R.font.peptasia, cCharAt, 40.0f, (Integer) null, 16, (DefaultConstructorMarker) null);
        }
        ((TextView) view.findViewById(R.id.txtvw_left_btn)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, fontDrawable, (Drawable) null, (Drawable) null);
        setTextViewDrawableColor((TextView) view.findViewById(R.id.txtvw_left_btn), ContextCompat.getColor(view.getContext(), R.color.snowball_active_blue));
        TextView textView = (TextView) view.findViewById(R.id.txtvw_left_btn);
        CTA leftCta = bigTwoButtonCardItem.getLeftCta();
        Intrinsics.checkNotNull(leftCta);
        textView.setText(leftCta.getText().getText());
        ((TextView) view.findViewById(R.id.txtvw_left_btn)).setContentDescription(bigTwoButtonCardItem.getLeftCta().getText().getAccessibilityText());
        ImageDefinition rightImage = bigTwoButtonCardItem.getRightImage();
        if (rightImage == null || (imageRef = rightImage.getImageRef()) == null) {
            fontDrawable2 = null;
        } else {
            char cCharAt2 = imageRef.charAt(0);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            fontDrawable2 = new FontDrawable(context2, R.font.peptasia, cCharAt2, 40.0f, (Integer) null, 16, (DefaultConstructorMarker) null);
        }
        ((TextView) view.findViewById(R.id.txtvw_right_btn)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, fontDrawable2, (Drawable) null, (Drawable) null);
        setTextViewDrawableColor((TextView) view.findViewById(R.id.txtvw_right_btn), ContextCompat.getColor(view.getContext(), R.color.snowball_active_blue));
        TextView textView2 = (TextView) view.findViewById(R.id.txtvw_right_btn);
        CTA rightCta = bigTwoButtonCardItem.getRightCta();
        Intrinsics.checkNotNull(rightCta);
        textView2.setText(rightCta.getText().getText());
        ((TextView) view.findViewById(R.id.txtvw_right_btn)).setContentDescription(bigTwoButtonCardItem.getRightCta().getText().getAccessibilityText());
    }

    private final void setTextViewDrawableColor(TextView textView, int color) {
        Intrinsics.checkNotNull(textView);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "textView!!.compoundDrawables");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }
}
