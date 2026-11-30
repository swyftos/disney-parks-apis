package com.disney.hkdlcore.views.scanner;

import android.widget.LinearLayout;
import com.couchbase.lite.internal.core.C4Constants;
import k1.o1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetKt$Composable$2$1", f = "ManualInputBottomSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ManualInputBottomSheetKt$Composable$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.ui.focus.k $focusRequester;
    final /* synthetic */ o1<LinearLayout> $hyperionTextField;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ManualInputBottomSheetKt$Composable$2$1(o1<LinearLayout> o1Var, androidx.compose.ui.focus.k kVar, Continuation<? super ManualInputBottomSheetKt$Composable$2$1> continuation) {
        super(2, continuation);
        this.$hyperionTextField = o1Var;
        this.$focusRequester = kVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManualInputBottomSheetKt$Composable$2$1(this.$hyperionTextField, this.$focusRequester, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LinearLayout linearLayout = (LinearLayout) this.$hyperionTextField.getValue();
        if (linearLayout != null) {
            final androidx.compose.ui.focus.k kVar = this.$focusRequester;
            Boxing.boxBoolean(linearLayout.post(new Runnable() { // from class: com.disney.hkdlcore.views.scanner.z
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.compose.ui.focus.k.g(kVar, 0, 1, null);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
