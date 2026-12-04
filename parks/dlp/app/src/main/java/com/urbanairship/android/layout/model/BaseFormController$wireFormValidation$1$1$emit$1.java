package com.urbanairship.android.layout.model;

import com.urbanairship.android.layout.environment.LayoutEvent;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
final class BaseFormController$wireFormValidation$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseFormController.C00861.C00261 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseFormController$wireFormValidation$1$1$emit$1(BaseFormController.C00861.C00261 c00261, Continuation continuation) {
        super(continuation);
        this.this$0 = c00261;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((LayoutEvent.ValidateForm) null, (Continuation) this);
    }
}
