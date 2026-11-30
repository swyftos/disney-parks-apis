package yc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.Event;
import java.util.concurrent.ScheduledFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lyc/e0;", "Lyc/x;", "", "triggerEventId", "Ljava/util/concurrent/ScheduledFuture;", "", "timeoutTask", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "Lcom/adobe/marketing/mobile/Event;", "listener", "<init>", "(Ljava/lang/String;Ljava/util/concurrent/ScheduledFuture;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", TextModalViewModel.CODE_POINT_EVENT, "", "d", "(Lcom/adobe/marketing/mobile/Event;)Z", "c", "(Lcom/adobe/marketing/mobile/Event;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/concurrent/ScheduledFuture;", "()Ljava/util/concurrent/ScheduledFuture;", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "getListener", "()Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e0 extends x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String triggerEventId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final ScheduledFuture<Unit> timeoutTask;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final AdobeCallbackWithError<Event> listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(@NotNull String str, @Nullable ScheduledFuture<Unit> scheduledFuture, @NotNull AdobeCallbackWithError<Event> adobeCallbackWithError) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "triggerEventId");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "listener");
        this.triggerEventId = str;
        this.timeoutTask = scheduledFuture;
        this.listener = adobeCallbackWithError;
    }

    @Nullable
    public final ScheduledFuture<Unit> a() {
        return this.timeoutTask;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTriggerEventId() {
        return this.triggerEventId;
    }

    public void c(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            this.listener.b(event);
        } catch (Exception e) {
            ld.t.a("MobileCore", "ResponseListenerContainer", "Exception thrown for EventId " + event.x() + ". " + e, new Object[0]);
        }
    }

    public boolean d(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        return Intrinsics.areEqual(event.s(), this.triggerEventId);
    }
}
