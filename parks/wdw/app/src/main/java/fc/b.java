package fc;

import apptentive.com.android.feedback.Apptentive;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B,\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R1\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lfc/b;", "Lfc/a;", "Lkotlin/Function1;", "Lio/flutter/plugin/common/EventChannel$EventSink;", "Lkotlin/ParameterName;", "name", "eventSink", "", "onListenStart", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "arguments", "events", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "", "brightness", "b", "(D)V", "Lkotlin/jvm/functions/Function1;", "screen_brightness_android_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class b extends a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Function1<EventChannel.EventSink, Unit> onListenStart;

    public b(@Nullable Function1<? super EventChannel.EventSink, Unit> function1) {
        this.onListenStart = function1;
    }

    public final void b(double brightness) {
        EventChannel.EventSink eventSink = getEventSink();
        if (eventSink == null) {
            return;
        }
        eventSink.success(Double.valueOf(brightness));
    }

    @Override // fc.a
    public void onListen(@Nullable Object arguments, @Nullable EventChannel.EventSink events) {
        Function1<EventChannel.EventSink, Unit> function1;
        super.onListen(arguments, events);
        EventChannel.EventSink eventSink = getEventSink();
        if (eventSink == null || (function1 = this.onListenStart) == null) {
            return;
        }
        function1.invoke(eventSink);
    }
}
