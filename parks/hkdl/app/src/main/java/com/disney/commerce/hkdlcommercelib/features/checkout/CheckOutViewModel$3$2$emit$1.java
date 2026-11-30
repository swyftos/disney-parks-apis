package com.disney.commerce.hkdlcommercelib.features.checkout;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.checkout.CheckOutViewModel$3$2", f = "CheckOutViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {494, C4Constants.HttpError.INTERNAL_SERVER_ERROR, 512}, m = "emit", n = {"it", "isLastNameValid", "isFirstNameValid", "isEmailValid", "isPaymentMethodValid", "isOtherPreferencesValid", "isServeMethodValid", "isTableNumberValid", "it", "isLastNameValid", "isFirstNameValid", "isEmailValid", "isPaymentMethodValid", "isOtherPreferencesValid", "isServeMethodValid", "isTableNumberValid", "it", "isLastNameValid", "isFirstNameValid", "isEmailValid", "isPaymentMethodValid", "isOtherPreferencesValid", "isServeMethodValid", "isTableNumberValid"}, s = {"Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "Z$6", "Z$7", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "Z$6", "Z$7", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "Z$6", "Z$7"}, v = 1)
final class CheckOutViewModel$3$2$emit$1 extends ContinuationImpl {
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    boolean Z$4;
    boolean Z$5;
    boolean Z$6;
    boolean Z$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CheckOutViewModel.AnonymousClass3.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CheckOutViewModel$3$2$emit$1(CheckOutViewModel.AnonymousClass3.AnonymousClass2<? super T> anonymousClass2, Continuation<? super CheckOutViewModel$3$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(false, (Continuation<? super Unit>) this);
    }
}
