package com.disney.wdpro.photopasslib.gallery.detail.ui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.MediaDetailMetaDataScreenKt$SheetOrientationHandler$3$1", f = "MediaDetailMetaDataScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MediaDetailMetaDataScreenKt$SheetOrientationHandler$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ b2<Boolean> $drawerVisibilityState$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaDetailMetaDataScreenKt$SheetOrientationHandler$3$1(b2<Boolean> b2Var, Continuation<? super MediaDetailMetaDataScreenKt$SheetOrientationHandler$3$1> continuation) {
        super(2, continuation);
        this.$drawerVisibilityState$delegate = b2Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaDetailMetaDataScreenKt$SheetOrientationHandler$3$1(this.$drawerVisibilityState$delegate, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$6(this.$drawerVisibilityState$delegate, true);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
