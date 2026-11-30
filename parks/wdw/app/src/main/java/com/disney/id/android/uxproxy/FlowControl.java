package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/uxproxy/FlowControl;", C4Constants.LogDomain.DEFAULT, UXProxyConstants.FlowControl.NEXT_KEY, "Lcom/disney/id/android/uxproxy/StepResult;", "completedData", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "selectedAction", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.Telemetry.DIRECTION_BACK, "done", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface FlowControl {
    @NotNull
    StepResult back();

    void done();

    @Nullable
    Object next(@Nullable Map<String, ? extends Object> map, @Nullable String str, @NotNull Continuation<? super StepResult> continuation);
}
