package com.disney.wdpro.sag.product_price.components;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.sag.databinding.ToastProductDetailsCloseButtonViewBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, ToastProductDetailsCloseButtonViewBinding> {
    public static final ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1 INSTANCE = new ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1();

    ProductPriceBottomDialogKt$ProductPriceBottomDialog$1$2$1() {
        super(3, ToastProductDetailsCloseButtonViewBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/sag/databinding/ToastProductDetailsCloseButtonViewBinding;", 0);
    }

    public final ToastProductDetailsCloseButtonViewBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(layoutInflater, "p0");
        return ToastProductDetailsCloseButtonViewBinding.inflate(layoutInflater, viewGroup, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
