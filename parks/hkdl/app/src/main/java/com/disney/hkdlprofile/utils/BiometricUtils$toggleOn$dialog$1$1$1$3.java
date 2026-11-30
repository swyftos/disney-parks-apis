package com.disney.hkdlprofile.utils;

import android.widget.EditText;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlprofile.utils.BiometricUtils$toggleOn$dialog$1$1$1$3", f = "BiometricUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class BiometricUtils$toggleOn$dialog$1$1$1$3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.appcompat.app.d $activity;
    final /* synthetic */ Function1<Boolean, Void> $callback;
    final /* synthetic */ EditText $editText;
    final /* synthetic */ String $username;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BiometricUtils$toggleOn$dialog$1$1$1$3(androidx.appcompat.app.d dVar, String str, EditText editText, Function1<? super Boolean, Void> function1, Continuation<? super BiometricUtils$toggleOn$dialog$1$1$1$3> continuation) {
        super(2, continuation);
        this.$activity = dVar;
        this.$username = str;
        this.$editText = editText;
        this.$callback = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BiometricUtils$toggleOn$dialog$1$1$1$3(this.$activity, this.$username, this.$editText, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BiometricUtils biometricUtils = BiometricUtils.INSTANCE;
        androidx.appcompat.app.d dVar = this.$activity;
        String str = this.$username;
        String string = this.$editText.getText().toString();
        final Function1<Boolean, Void> function1 = this.$callback;
        biometricUtils.storeCredential(dVar, false, str, string, new Function1() { // from class: com.disney.hkdlprofile.utils.l
            public final Object invoke(Object obj2) {
                return BiometricUtils$toggleOn$dialog$1$1$1$3.invokeSuspend$lambda$0(function1, ((Boolean) obj2).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
