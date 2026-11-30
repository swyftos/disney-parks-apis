package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import d0.e2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final class StoreCardKt$StoreCard$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ StoreCardModel $model;
    final /* synthetic */ Function1<StoreClickEvent, Unit> $onClick;

    /* JADX WARN: Multi-variable type inference failed */
    StoreCardKt$StoreCard$1$1$1(Function1<? super StoreClickEvent, Unit> function1, StoreCardModel storeCardModel) {
        this.$onClick = function1;
        this.$model = storeCardModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function1 function1, StoreCardModel storeCardModel, h2.e eVar) {
        function1.invoke(new StoreClickEvent(storeCardModel.getStoreId(), storeCardModel.getStoreName(), false));
        return Unit.INSTANCE;
    }

    public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
        final Function1<StoreClickEvent, Unit> function1 = this.$onClick;
        final StoreCardModel storeCardModel = this.$model;
        Object objK = e2.k(j0Var, (Function1) null, (Function1) null, (Function3) null, new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.c0
            public final Object invoke(Object obj) {
                return StoreCardKt$StoreCard$1$1$1.invoke$lambda$0(function1, storeCardModel, (h2.e) obj);
            }
        }, continuation, 7, (Object) null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }
}
