package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Apptentive.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class Apptentive$_register$callbackFunc$1 extends FunctionReferenceImpl implements Function1<RegisterResult, Unit> {
    Apptentive$_register$callbackFunc$1(Object obj) {
        super(1, obj, RegisterCallback.class, "onComplete", "onComplete(Lapptentive/com/android/feedback/RegisterResult;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RegisterResult) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(RegisterResult registerResult) {
        ((RegisterCallback) ((CallableReference) this).receiver).onComplete(registerResult);
    }
}
