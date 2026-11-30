package com.disney.wdpro.sag.bag.components;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.disney.wdpro.sag.databinding.ItemScanngoProductBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, ItemScanngoProductBinding> {
    public static final MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1 INSTANCE = new MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1();

    MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1() {
        super(3, ItemScanngoProductBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/sag/databinding/ItemScanngoProductBinding;", 0);
    }

    public final ItemScanngoProductBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(layoutInflater, "p0");
        return ItemScanngoProductBinding.inflate(layoutInflater, viewGroup, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
