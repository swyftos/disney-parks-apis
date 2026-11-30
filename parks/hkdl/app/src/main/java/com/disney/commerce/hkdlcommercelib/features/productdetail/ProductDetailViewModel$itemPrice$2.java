package com.disney.commerce.hkdlcommercelib.features.productdetail;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", C4Constants.LogDomain.DEFAULT, "<unused var>", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$itemPrice$2", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ProductDetailViewModel$itemPrice$2 extends SuspendLambda implements Function3<Pair<? extends HKDLProductCatalog, ? extends Integer>, List<? extends OptionPickerComposeDisplayModel>, Continuation<? super String>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ProductDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductDetailViewModel$itemPrice$2(ProductDetailViewModel productDetailViewModel, Continuation<? super ProductDetailViewModel$itemPrice$2> continuation) {
        super(3, continuation);
        this.this$0 = productDetailViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) pair.component1();
        int iIntValue = ((Number) pair.component2()).intValue();
        Double dBoxDouble = hKDLProductCatalog != null ? Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice()) : null;
        if (hKDLProductCatalog == null || dBoxDouble == null) {
            return ViewKt.localize(this.this$0.applicationContext, "page_detail.label.hkd.text") + CoreXKt.toHKD(0.0d, this.this$0.decimalPlace);
        }
        ProductDetailViewModel productDetailViewModel = this.this$0;
        double dDoubleValue = (dBoxDouble.doubleValue() + productDetailViewModel.optionPriceAdjustmentSumNewMap(hKDLProductCatalog, (LinkedHashMap) productDetailViewModel._optionSelectionIdMap.getValue())) * ((double) iIntValue);
        return ViewKt.localize(this.this$0.applicationContext, "page_detail.label.hkd.text") + CoreXKt.toHKD(dDoubleValue, this.this$0.decimalPlace);
    }

    public final Object invoke(Pair<HKDLProductCatalog, Integer> pair, List<OptionPickerComposeDisplayModel> list, Continuation<? super String> continuation) {
        ProductDetailViewModel$itemPrice$2 productDetailViewModel$itemPrice$2 = new ProductDetailViewModel$itemPrice$2(this.this$0, continuation);
        productDetailViewModel$itemPrice$2.L$0 = pair;
        return productDetailViewModel$itemPrice$2.invokeSuspend(Unit.INSTANCE);
    }
}
