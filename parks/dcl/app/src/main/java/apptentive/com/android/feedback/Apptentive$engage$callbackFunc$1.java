package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Apptentive.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class Apptentive$engage$callbackFunc$1 extends FunctionReferenceImpl implements Function1<EngagementResult, Unit> {
    Apptentive$engage$callbackFunc$1(Object obj) {
        super(1, obj, EngagementCallback.class, "onComplete", "onComplete(Lapptentive/com/android/feedback/EngagementResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EngagementResult engagementResult) {
        invoke2(engagementResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(EngagementResult engagementResult) {
        ((EngagementCallback) this.receiver).onComplete(engagementResult);
    }
}
