package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Apptentive.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class Apptentive$_register$callbackFunc$1 extends FunctionReferenceImpl implements Function1<RegisterResult, Unit> {
    Apptentive$_register$callbackFunc$1(Object obj) {
        super(1, obj, RegisterCallback.class, "onComplete", "onComplete(Lapptentive/com/android/feedback/RegisterResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RegisterResult registerResult) {
        invoke2(registerResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RegisterResult registerResult) {
        ((RegisterCallback) this.receiver).onComplete(registerResult);
    }
}
