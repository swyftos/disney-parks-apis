package com.disney.id.android.telemetry.persistence;

import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.telemetry.TelemetryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\ba\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\n\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\u0005J\u0010\u0010\f\u001a\u00020\u0007H§@¢\u0006\u0004\b\f\u0010\u0005J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0005J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0019\u0010\u0018J\u001e\u0010\u001b\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002H§@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0012H§@¢\u0006\u0004\b\u001e\u0010\u0015¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "", "", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lln0/i;", "", "observeEventCount", "()Lln0/i;", "getCompletedEvents", "getCompletedEventCount", "getEventCount", "limit", "", "deleteOldestEvents", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnfinishedEvents", "", LightboxActivity.EVENT_ID_EXTRA, "getEvent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "event", "insert", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "eventIds", "deleteEvents", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromEventWithId", IdentityBridge.CONVERSATION_ID, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TelemetryEventDAO {
    Object conversationId(String str, Continuation<? super TelemetryEvent> continuation);

    Object delete(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation);

    Object deleteEvents(List<String> list, Continuation<? super Unit> continuation);

    Object deleteOldestEvents(int i, Continuation<? super Unit> continuation);

    Object getAll(Continuation<? super List<TelemetryEvent>> continuation);

    Object getCompletedEventCount(Continuation<? super Integer> continuation);

    Object getCompletedEvents(Continuation<? super List<TelemetryEvent>> continuation);

    Object getEvent(String str, Continuation<? super TelemetryEvent> continuation);

    Object getEventCount(Continuation<? super Integer> continuation);

    Object getUnfinishedEvents(Continuation<? super List<TelemetryEvent>> continuation);

    Object insert(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation);

    ln0.i<Integer> observeEventCount();
}
