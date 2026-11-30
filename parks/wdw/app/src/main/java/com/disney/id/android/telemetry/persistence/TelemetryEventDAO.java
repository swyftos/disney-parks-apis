package com.disney.id.android.telemetry.persistence;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.telemetry.TelemetryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\ba\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\n\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\u0005J\u0010\u0010\f\u001a\u00020\u0007H§@¢\u0006\u0004\b\f\u0010\u0005J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0005J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0017\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0003H§@¢\u0006\u0004\b\u001b\u0010\u001aJ\u001e\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002H§@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0012H§@¢\u0006\u0004\b \u0010\u0015¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/telemetry/TelemetryEvent;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/i;", C4Constants.LogDomain.DEFAULT, "observeEventCount", "()Lpo0/i;", "getCompletedEvents", "getCompletedEventCount", "getEventCount", "limit", C4Constants.LogDomain.DEFAULT, "deleteOldestEvents", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnfinishedEvents", C4Constants.LogDomain.DEFAULT, LightboxActivity.EVENT_ID_EXTRA, "getEvent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "getEventByTransactionId", "event", "insert", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "eventIds", "deleteEvents", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromEventWithId", IdentityBridge.CONVERSATION_ID, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface TelemetryEventDAO {
    @Nullable
    Object conversationId(@NotNull String str, @NotNull Continuation<? super TelemetryEvent> continuation);

    @Nullable
    Object delete(@NotNull TelemetryEvent telemetryEvent, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object deleteEvents(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object deleteOldestEvents(int i, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object getAll(@NotNull Continuation<? super List<TelemetryEvent>> continuation);

    @Nullable
    Object getCompletedEventCount(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object getCompletedEvents(@NotNull Continuation<? super List<TelemetryEvent>> continuation);

    @Nullable
    Object getEvent(@NotNull String str, @NotNull Continuation<? super TelemetryEvent> continuation);

    @Nullable
    Object getEventByTransactionId(@NotNull String str, @NotNull Continuation<? super TelemetryEvent> continuation);

    @Nullable
    Object getEventCount(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object getUnfinishedEvents(@NotNull Continuation<? super List<TelemetryEvent>> continuation);

    @Nullable
    Object insert(@NotNull TelemetryEvent telemetryEvent, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    po0.i<Integer> observeEventCount();
}
