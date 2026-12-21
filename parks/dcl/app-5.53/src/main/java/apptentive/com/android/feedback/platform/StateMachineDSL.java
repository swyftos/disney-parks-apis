package apptentive.com.android.feedback.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: StateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH&¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/platform/StateMachineDSL;", "", "onState", "", "state", "Lapptentive/com/android/feedback/platform/SDKState;", "block", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/platform/StateRuleDSL;", "Lkotlin/ExtensionFunctionType;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface StateMachineDSL {
    void onState(SDKState state, Function1<? super StateRuleDSL, Unit> block);
}
