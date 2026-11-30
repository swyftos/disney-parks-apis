package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.utils.IndentPrinter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Clause;", "", "evaluate", "", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "printer", "Lapptentive/com/android/feedback/utils/IndentPrinter;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface Clause {
    boolean evaluate(@NotNull TargetingState state, @Nullable IndentPrinter printer);
}
