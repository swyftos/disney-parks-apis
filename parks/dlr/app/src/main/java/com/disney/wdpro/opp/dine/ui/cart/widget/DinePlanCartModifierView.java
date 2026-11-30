package com.disney.wdpro.opp.dine.ui.cart.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/widget/DinePlanCartModifierView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "modifierTitle", "Landroid/widget/TextView;", "detailTextView", "noModifierLineView", "Landroid/view/View;", "leftMarginModifierSize", OppStringUtils.EMPTY_STRING, "setModifierInfo", OppStringUtils.EMPTY_STRING, "modifier", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartModifierView extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private TextView detailTextView;
    private int leftMarginModifierSize;

    @NotNull
    private TextView modifierTitle;

    @NotNull
    private View noModifierLineView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinePlanCartModifierView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.opp_dine_cart_item_optional_modifier_view, this);
        View viewFindViewById = findViewById(R.id.opp_dine_receipt_modifier_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.modifierTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.opp_dine_receipt_detail_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.detailTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.opp_dine_receipt_no_price_line);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.noModifierLineView = viewFindViewById3;
        this.leftMarginModifierSize = getResources().getDimensionPixelSize(R.dimen.margin_normal);
    }

    public final void setModifierInfo(@NotNull ReceiptModifierRecyclerModel modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.modifierTitle.setText(modifier.getLabel(getContext()));
        if (modifier.isComboMeal()) {
            ViewGroup.LayoutParams layoutParams = this.modifierTitle.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(this.leftMarginModifierSize, layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
            this.modifierTitle.setLayoutParams(layoutParams2);
        }
        String priceOrDetail = modifier.getPriceOrDetail(getContext());
        if (TextUtils.isEmpty(priceOrDetail)) {
            this.detailTextView.setVisibility(8);
            this.noModifierLineView.setVisibility(0);
        } else {
            this.detailTextView.setText(priceOrDetail);
            this.noModifierLineView.setVisibility(8);
            this.detailTextView.setVisibility(0);
        }
    }
}
