package fc;

import apptentive.com.android.feedback.Apptentive;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lfc/a;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "", "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", "", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "a", "Lio/flutter/plugin/common/EventChannel$EventSink;", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "eventSink", "screen_brightness_android_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public class a implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private EventChannel.EventSink eventSink;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final EventChannel.EventSink getEventSink() {
        return this.eventSink;
    }

    public void onCancel(@Nullable Object arguments) {
        this.eventSink = null;
    }

    public void onListen(@Nullable Object arguments, @Nullable EventChannel.EventSink events) {
        this.eventSink = events;
    }
}
