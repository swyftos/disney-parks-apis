package com.urbanairship.permission;

import android.app.Activity;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
final class PermissionsManager$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PermissionsManager.AnonymousClass1.C00101 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PermissionsManager$1$1$emit$1(PermissionsManager.AnonymousClass1.C00101 c00101, Continuation continuation) {
        super(continuation);
        this.this$0 = c00101;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.emit((Activity) null, (Continuation) this);
    }
}
