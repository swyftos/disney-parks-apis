package yc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionEventListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lyc/d0;", "Lyc/x;", "", "eventType", "eventSource", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "listener", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionEventListener;)V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "b", "(Lcom/adobe/marketing/mobile/Event;)Z", "", "a", "(Lcom/adobe/marketing/mobile/Event;)V", "Ljava/lang/String;", "getEventType", "()Ljava/lang/String;", "getEventSource", "c", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "getListener", "()Lcom/adobe/marketing/mobile/ExtensionEventListener;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d0 extends x {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String eventType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String eventSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ExtensionEventListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(@NotNull String str, @NotNull String str2, @NotNull ExtensionEventListener extensionEventListener) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "eventType");
        Intrinsics.checkNotNullParameter(str2, "eventSource");
        Intrinsics.checkNotNullParameter(extensionEventListener, "listener");
        this.eventType = str;
        this.eventSource = str2;
        this.listener = extensionEventListener;
    }

    public void a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            this.listener.a(event);
        } catch (Exception e) {
            ld.t.a("MobileCore", "ExtensionListenerContainer", "Exception thrown for EventId " + event.x() + ". " + e, new Object[0]);
        }
    }

    public boolean b(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (event.s() != null) {
            return Intrinsics.areEqual(this.eventType, "com.adobe.eventType._wildcard_") && Intrinsics.areEqual(this.eventSource, "com.adobe.eventSource._wildcard_");
        }
        return (StringsKt.equals(this.eventType, event.w(), true) && StringsKt.equals(this.eventSource, event.t(), true)) || (Intrinsics.areEqual(this.eventType, "com.adobe.eventType._wildcard_") && Intrinsics.areEqual(this.eventSource, "com.adobe.eventSource._wildcard_"));
    }
}
