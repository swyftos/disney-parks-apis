package com.disney.commerce.hkdlcommercelib.features.productdetail;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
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
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", C4Constants.LogDomain.DEFAULT, "product", "quantity"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductDetailViewModel$itemPrice$1", f = "ProductDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ProductDetailViewModel$itemPrice$1 extends SuspendLambda implements Function3<HKDLProductCatalog, Integer, Continuation<? super Pair<? extends HKDLProductCatalog, ? extends Integer>>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    ProductDetailViewModel$itemPrice$1(Continuation<? super ProductDetailViewModel$itemPrice$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(HKDLProductCatalog hKDLProductCatalog, int i, Continuation<? super Pair<HKDLProductCatalog, Integer>> continuation) {
        ProductDetailViewModel$itemPrice$1 productDetailViewModel$itemPrice$1 = new ProductDetailViewModel$itemPrice$1(continuation);
        productDetailViewModel$itemPrice$1.L$0 = hKDLProductCatalog;
        productDetailViewModel$itemPrice$1.I$0 = i;
        return productDetailViewModel$itemPrice$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        HKDLProductCatalog hKDLProductCatalog = (HKDLProductCatalog) this.L$0;
        int i = this.I$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new Pair(hKDLProductCatalog, Boxing.boxInt(i));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((HKDLProductCatalog) obj, ((Number) obj2).intValue(), (Continuation<? super Pair<HKDLProductCatalog, Integer>>) obj3);
    }
}
