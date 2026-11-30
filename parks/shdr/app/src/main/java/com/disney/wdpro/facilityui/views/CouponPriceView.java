package com.disney.wdpro.facilityui.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.disney.wdpro.facilityui.databinding.FacilityCouponPriceViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/views/CouponPriceView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "startFromFormatZh", "", "startFromFormat", "priceUnitFormat", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FacilityCouponPriceViewBinding;", "getViewBinding", "()Lcom/disney/wdpro/facilityui/databinding/FacilityCouponPriceViewBinding;", "initPriceView", "", "price", "initSoldOutView", "isSoldOut", "", "initEnglishPriceView", "initZhPriceView", "getFormatPrice", "string", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CouponPriceView extends FrameLayout {
    private final String priceUnitFormat;
    private final String startFromFormat;
    private final String startFromFormatZh;
    private final FacilityCouponPriceViewBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponPriceView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponPriceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponPriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.startFromFormatZh = " 起";
        this.startFromFormat = "StartFrom ￥";
        this.priceUnitFormat = "￥";
        FacilityCouponPriceViewBinding facilityCouponPriceViewBindingInflate = FacilityCouponPriceViewBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(facilityCouponPriceViewBindingInflate, "inflate(...)");
        this.viewBinding = facilityCouponPriceViewBindingInflate;
        addView(facilityCouponPriceViewBindingInflate.getRoot());
    }

    private final String getFormatPrice(String string) {
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        if (StringsKt.startsWith$default(string, this.startFromFormat, false, 2, (Object) null)) {
            String strSubstring = string.substring(StringsKt.indexOf$default((CharSequence) string, this.priceUnitFormat, 0, false, 6, (Object) null) + 1, string.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return StringsKt.replace$default(strSubstring, ".00", "", false, 4, (Object) null);
        }
        if (StringsKt.startsWith$default(string, this.priceUnitFormat, false, 2, (Object) null) && StringsKt.endsWith$default(string, this.startFromFormatZh, false, 2, (Object) null)) {
            String strSubstring2 = string.substring(StringsKt.indexOf$default((CharSequence) string, this.priceUnitFormat, 0, false, 6, (Object) null) + 1, StringsKt.indexOf$default((CharSequence) string, this.startFromFormatZh, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return StringsKt.replace$default(strSubstring2, ".00", "", false, 4, (Object) null);
        }
        String strSubstring3 = string.substring(StringsKt.indexOf$default((CharSequence) string, this.priceUnitFormat, 0, false, 6, (Object) null) + 1, string.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return StringsKt.replace$default(strSubstring3, ".00", "", false, 4, (Object) null);
    }

    private final void initEnglishPriceView(String price) {
        this.viewBinding.unitTextView.setVisibility(8);
        this.viewBinding.priceTextView.setText(getFormatPrice(price));
    }

    private final void initSoldOutView(boolean isSoldOut) {
        FacilityCouponPriceViewBinding facilityCouponPriceViewBinding = this.viewBinding;
        facilityCouponPriceViewBinding.soldOutTextView.setVisibility(isSoldOut ? 0 : 8);
        facilityCouponPriceViewBinding.startFromTextView.setVisibility(isSoldOut ? 8 : 0);
        facilityCouponPriceViewBinding.priceLinearLayout.setVisibility(isSoldOut ? 8 : 0);
    }

    private final void initZhPriceView(String price) {
        FacilityCouponPriceViewBinding facilityCouponPriceViewBinding = this.viewBinding;
        facilityCouponPriceViewBinding.startFromTextView.setVisibility(8);
        facilityCouponPriceViewBinding.unitTextView.setVisibility(StringsKt.endsWith$default(price, this.startFromFormatZh, false, 2, (Object) null) ? 0 : 8);
        facilityCouponPriceViewBinding.priceSymbol.setVisibility(StringsKt.startsWith$default(price, this.priceUnitFormat, false, 2, (Object) null) ? 0 : 8);
        facilityCouponPriceViewBinding.priceTextView.setText(getFormatPrice(price));
    }

    public final FacilityCouponPriceViewBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void initPriceView(String price) {
        if (price == null || TextUtils.isEmpty(price)) {
            initSoldOutView(true);
            return;
        }
        initSoldOutView(false);
        if (StringsKt.startsWith$default(price, this.startFromFormat, false, 2, (Object) null)) {
            initEnglishPriceView(price);
        } else {
            initZhPriceView(price);
        }
    }
}
