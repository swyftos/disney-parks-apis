package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u001a\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderBigTwoButton;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "Lcom/disney/wdpro/support/dashboard/BigTwoButtonCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "item", "txtvwLeftBtn", "Landroid/widget/TextView;", "txtvwRightBtn", "divider", "bind", "", "cardViewItem", "setTextViewDrawableColor", "textView", "color", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TemplateViewHolderBigTwoButton extends ViewHolder<CardViewItem<BigTwoButtonCardItem>> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @NotNull
    private final View divider;
    private CardViewItem<BigTwoButtonCardItem> item;

    @NotNull
    private final TextView txtvwLeftBtn;

    @NotNull
    private final TextView txtvwRightBtn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderBigTwoButton(@NotNull View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        View viewFindViewById = view.findViewById(h70.g.txtvw_left_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.txtvwLeftBtn = textView;
        View viewFindViewById2 = view.findViewById(h70.g.txtvw_right_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.txtvwRightBtn = textView2;
        View viewFindViewById3 = view.findViewById(h70.g.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.divider = viewFindViewById3;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dashboard.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TemplateViewHolderBigTwoButton._init_$lambda$0(this.a, view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dashboard.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TemplateViewHolderBigTwoButton._init_$lambda$1(this.a, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(TemplateViewHolderBigTwoButton templateViewHolderBigTwoButton, View view) {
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

    private final void setTextViewDrawableColor(TextView textView, int color) {
        Intrinsics.checkNotNull(textView);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<BigTwoButtonCardItem> cardViewItem) {
        r70.a aVar;
        r70.a aVar2;
        String imageRef;
        String imageRef2;
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.g0) this).itemView;
        this.item = cardViewItem;
        BigTwoButtonCardItem bigTwoButtonCardItem = (BigTwoButtonCardItem) cardViewItem.getCardItem();
        ImageDefinition leftImage = bigTwoButtonCardItem.getLeftImage();
        if (leftImage == null || (imageRef2 = leftImage.getImageRef()) == null) {
            aVar = null;
        } else {
            char cCharAt = imageRef2.charAt(0);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            aVar = new r70.a(context, h70.f.peptasia, cCharAt, 40.0f, (Integer) null, 16, (DefaultConstructorMarker) null);
        }
        this.txtvwLeftBtn.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, aVar, (Drawable) null, (Drawable) null);
        setTextViewDrawableColor(this.txtvwLeftBtn, androidx.core.content.a.getColor(view.getContext(), h70.c.snowball_active_blue));
        TextView textView = this.txtvwLeftBtn;
        CTA leftCta = bigTwoButtonCardItem.getLeftCta();
        Intrinsics.checkNotNull(leftCta);
        textView.setText(leftCta.getText().getText());
        this.txtvwLeftBtn.setContentDescription(bigTwoButtonCardItem.getLeftCta().getText().getAccessibilityText());
        ImageDefinition rightImage = bigTwoButtonCardItem.getRightImage();
        if (rightImage == null || (imageRef = rightImage.getImageRef()) == null) {
            aVar2 = null;
        } else {
            char cCharAt2 = imageRef.charAt(0);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            aVar2 = new r70.a(context2, h70.f.peptasia, cCharAt2, 40.0f, (Integer) null, 16, (DefaultConstructorMarker) null);
        }
        this.txtvwRightBtn.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, aVar2, (Drawable) null, (Drawable) null);
        setTextViewDrawableColor(this.txtvwRightBtn, androidx.core.content.a.getColor(view.getContext(), h70.c.snowball_active_blue));
        TextView textView2 = this.txtvwRightBtn;
        CTA rightCta = bigTwoButtonCardItem.getRightCta();
        Intrinsics.checkNotNull(rightCta);
        textView2.setText(rightCta.getText().getText());
        this.txtvwRightBtn.setContentDescription(bigTwoButtonCardItem.getRightCta().getText().getAccessibilityText());
    }
}
