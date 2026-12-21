package apptentive.com.android.feedback.engagement.criteria;

import kotlin.Metadata;

/* JADX INFO: compiled from: InteractionCriteria.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "", "isMet", "", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "verbose", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface InteractionCriteria {
    boolean isMet(TargetingState state, boolean verbose);

    /* JADX INFO: compiled from: InteractionCriteria.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean isMet$default(InteractionCriteria interactionCriteria, TargetingState targetingState, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isMet");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return interactionCriteria.isMet(targetingState, z);
        }
    }
}
