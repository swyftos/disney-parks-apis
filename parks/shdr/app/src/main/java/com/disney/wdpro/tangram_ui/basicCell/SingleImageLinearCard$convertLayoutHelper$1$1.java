package com.disney.wdpro.tangram_ui.basicCell;

import android.content.Context;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.ImageUtils;
import com.google.gson.JsonObject;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.tangram_ui.basicCell.SingleImageLinearCard$convertLayoutHelper$1$1", f = "SingleImageLinearCard.kt", l = {36}, m = "invokeSuspend")
final class SingleImageLinearCard$convertLayoutHelper$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BaseCell<?> $cell;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleImageLinearCard$convertLayoutHelper$1$1(BaseCell<?> baseCell, Context context, Continuation continuation) {
        super(2, continuation);
        this.$cell = baseCell;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(BaseCell baseCell, int i, int i2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(UIProperty.width, Integer.valueOf(i));
        jsonObject.addProperty(UIProperty.height, Integer.valueOf(i2));
        baseCell.getBaseData().setCustomDataJsonElement(jsonObject);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SingleImageLinearCard$convertLayoutHelper$1$1(this.$cell, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SingleImageLinearCard$convertLayoutHelper$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ImageUtils imageUtils = ImageUtils.INSTANCE;
            String image = this.$cell.getBaseData().getImage();
            Context context = this.$context;
            final BaseCell<?> baseCell = this.$cell;
            Function2 function2 = new Function2() { // from class: com.disney.wdpro.tangram_ui.basicCell.SingleImageLinearCard$convertLayoutHelper$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SingleImageLinearCard$convertLayoutHelper$1$1.invokeSuspend$lambda$0(baseCell, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
            this.label = 1;
            if (imageUtils.getImageSize(image, context, function2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
