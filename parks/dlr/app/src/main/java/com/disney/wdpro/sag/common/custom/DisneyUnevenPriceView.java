package com.disney.wdpro.sag.common.custom;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.databinding.CustomDisneyUnevenPriceBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/common/custom/DisneyUnevenPriceView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/sag/databinding/CustomDisneyUnevenPriceBinding;", "setPrice", "", "price", "", "getText", "", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class DisneyUnevenPriceView extends ConstraintLayout {
    private static final float NO_FONT_SIZE_SPECIFIED = -1.0f;

    @NotNull
    private CustomDisneyUnevenPriceBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyUnevenPriceView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final String getText() {
        CharSequence text = this.binding.dollarIcon.getText();
        CharSequence text2 = this.binding.priceWholeNumbers.getText();
        CharSequence text3 = this.binding.priceCents.getText();
        StringBuilder sb = new StringBuilder();
        sb.append((Object) text);
        sb.append((Object) text2);
        sb.append((Object) text3);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPrice(float price) {
        String formattedPrice = ScanAndGoExtensionsKt.toFormattedPrice(Float.valueOf(price), true);
        Resources resources = getResources();
        List listSplit$default = StringsKt.split$default(formattedPrice, new String[]{ScanAndGoConstantsKt.PERIOD_CHARACTER}, false, 0, 6, (Object) null);
        this.binding.priceWholeNumbers.setText((CharSequence) listSplit$default.get(0));
        if (listSplit$default.size() != 2) {
            TextView textView = this.binding.priceCents;
            Intrinsics.checkNotNullExpressionValue(textView, "priceCents");
            ViewExtensionsKt.makeGone(textView);
        } else {
            String str = (String) listSplit$default.get(1);
            TextView textView2 = this.binding.priceCents;
            Intrinsics.checkNotNullExpressionValue(textView2, "priceCents");
            ViewExtensionsKt.makeVisible(textView2);
            this.binding.priceCents.setText(resources.getString(R.string.scanngo_price_view_decimals_format, str));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DisneyUnevenPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DisneyUnevenPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        CustomDisneyUnevenPriceBinding customDisneyUnevenPriceBindingInflate = CustomDisneyUnevenPriceBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(customDisneyUnevenPriceBindingInflate, "inflate(...)");
        this.binding = customDisneyUnevenPriceBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DisneyUnevenPriceView, 0, 0);
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.DisneyUnevenPriceView_digits_font_size, NO_FONT_SIZE_SPECIFIED);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.DisneyUnevenPriceView_decimals_font_size, NO_FONT_SIZE_SPECIFIED);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.DisneyUnevenPriceView_dollar_font_size, NO_FONT_SIZE_SPECIFIED);
            if (dimension != NO_FONT_SIZE_SPECIFIED) {
                this.binding.priceWholeNumbers.setTextSize(dimension / typedArrayObtainStyledAttributes.getResources().getDisplayMetrics().density);
                TextView textView = this.binding.priceWholeNumbers;
                textView.setTranslationY((-(textView.getTextSize() - Math.abs(this.binding.priceWholeNumbers.getPaint().getFontMetricsInt().top + this.binding.priceWholeNumbers.getPaint().getFontMetricsInt().bottom))) / typedArrayObtainStyledAttributes.getResources().getDisplayMetrics().density);
            }
            if (dimension2 != NO_FONT_SIZE_SPECIFIED) {
                this.binding.priceCents.setTextSize(dimension2 / typedArrayObtainStyledAttributes.getResources().getDisplayMetrics().density);
            }
            if (dimension3 != NO_FONT_SIZE_SPECIFIED) {
                this.binding.dollarIcon.setTextSize(dimension3 / typedArrayObtainStyledAttributes.getResources().getDisplayMetrics().density);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ DisneyUnevenPriceView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
