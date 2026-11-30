package com.disney.id.android.telemetry.persistence;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.telemetry.TelemetryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TelemetryEventDAO.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\ba\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000b¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "", "getAll", "", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedEvents", "getUnfinishedEvents", "getEvent", LightboxActivity.EVENT_ID_EXTRA, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "event", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "conversationId", "fromEventWithId", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface TelemetryEventDAO {
    Object conversationId(String str, Continuation<? super TelemetryEvent> continuation);

    Object delete(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation);

    Object getAll(Continuation<? super List<TelemetryEvent>> continuation);

    Object getCompletedEvents(Continuation<? super List<TelemetryEvent>> continuation);

    Object getEvent(String str, Continuation<? super TelemetryEvent> continuation);

    Object getUnfinishedEvents(Continuation<? super List<TelemetryEvent>> continuation);

    Object insert(TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation);
}
