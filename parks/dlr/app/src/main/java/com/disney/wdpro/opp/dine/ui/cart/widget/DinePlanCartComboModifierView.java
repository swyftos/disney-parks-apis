package com.disney.wdpro.opp.dine.ui.cart.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import com.disney.wdpro.support.accessibility.d;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/widget/DinePlanCartComboModifierView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "titleFirstFormat", OppStringUtils.EMPTY_STRING, "titleRegularFormat", "title", "Landroid/widget/TextView;", "titleContainer", "setComboModifiersInfo", OppStringUtils.EMPTY_STRING, "model", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartComboModifierView extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private TextView title;

    @NotNull
    private LinearLayout titleContainer;

    @NotNull
    private String titleFirstFormat;

    @NotNull
    private String titleRegularFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinePlanCartComboModifierView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.opp_dine_cart_item_modifier_combo_title_view, this);
        String string = context.getString(R.string.opp_dine_plan_combo_meal_title_first_description_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.titleFirstFormat = string;
        String string2 = context.getString(R.string.opp_dine_plan_combo_meal_title_description_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.titleRegularFormat = string2;
        View viewFindViewById = findViewById(R.id.oppDineReceiptModifierComboTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.title = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.oppDineReceiptModifierComboTitleContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleContainer = (LinearLayout) viewFindViewById2;
    }

    public final void setComboModifiersInfo(@NotNull ReceiptModifierComboMealRecyclerModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Integer positionAccessibility = model.getPositionAccessibility();
        Integer positionAccessibility2 = model.getPositionAccessibility();
        if (positionAccessibility2 != null && positionAccessibility2.intValue() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(this.titleFirstFormat, Arrays.copyOf(new Object[]{model.getTotalItemsAccessibility(), positionAccessibility, model.getTitle()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(this.titleRegularFormat, Arrays.copyOf(new Object[]{positionAccessibility, model.getTitle()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        this.titleContainer.setContentDescription(new d(getContext()).f(str).p());
        this.title.setText(model.getTitle());
    }
}
