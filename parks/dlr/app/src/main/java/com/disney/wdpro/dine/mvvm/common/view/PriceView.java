package com.disney.wdpro.dine.mvvm.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.mvvm.common.model.CurrencyExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.utils.Currency;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/view/PriceView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dollarText", "Landroid/widget/TextView;", "centsText", "setPriceTexts", "", AnalyticsContextData.KEY_PRICE, "Lcom/disney/wdpro/service/utils/Currency;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PriceView extends FrameLayout {

    @NotNull
    private final TextView centsText;

    @NotNull
    private final TextView dollarText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_price_view, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.dollarAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.dollarText = textView;
        View viewFindViewById2 = viewInflate.findViewById(R.id.centAmount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.centsText = textView2;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PriceView, 0, 0);
        try {
            textView.setText(typedArrayObtainStyledAttributes.getString(R.styleable.PriceView_dollarText));
            textView2.setText(typedArrayObtainStyledAttributes.getString(R.styleable.PriceView_centText));
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.PriceView_dollarTextSize, 0);
            if (dimensionPixelSize > 0.0f) {
                textView.setTextSize(0, dimensionPixelSize);
            }
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.PriceView_centTextSize, 0);
            if (dimensionPixelSize2 > 0.0f) {
                textView2.setTextSize(0, dimensionPixelSize2);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setPriceTexts(@NotNull Currency price) {
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        Pair<String, String> dollarAndCents = CurrencyExtensionsKt.toDollarAndCents(price.getDollarAmount());
        String str = (String) dollarAndCents.component1();
        String str2 = (String) dollarAndCents.component2();
        this.dollarText.setText(getContext().getString(R.string.dine_add_on_price_view_dollar_amount, str));
        this.centsText.setText(getContext().getString(R.string.dine_add_on_price_view_cent_amount, str2));
    }
}
