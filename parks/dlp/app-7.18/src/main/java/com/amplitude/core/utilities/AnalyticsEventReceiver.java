package com.amplitude.core.utilities;

import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.core.Amplitude;
import com.amplitude.core.events.EventOptions;
import com.amplitude.eventbridge.Event;
import com.amplitude.eventbridge.EventChannel;
import com.amplitude.eventbridge.EventReceiver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/amplitude/core/utilities/AnalyticsEventReceiver;", "Lcom/amplitude/eventbridge/EventReceiver;", "amplitude", "Lcom/amplitude/core/Amplitude;", "(Lcom/amplitude/core/Amplitude;)V", "getAmplitude", "()Lcom/amplitude/core/Amplitude;", "receive", "", "channel", "Lcom/amplitude/eventbridge/EventChannel;", DatabaseConstants.EVENT_FIELD, "Lcom/amplitude/eventbridge/Event;", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnalyticsEventReceiver implements EventReceiver {
    private final Amplitude amplitude;

    public AnalyticsEventReceiver(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        this.amplitude = amplitude;
    }

    @NotNull
    public final Amplitude getAmplitude() {
        return this.amplitude;
    }

    @Override // com.amplitude.eventbridge.EventReceiver
    public void receive(@NotNull EventChannel channel, @NotNull Event event) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(event, DatabaseConstants.EVENT_FIELD);
        this.amplitude.getLogger().debug("Receive event from event bridge " + event.getEventType());
        Amplitude.track$default(this.amplitude, AnalyticsEventReceiverKt.toBaseEvent(event), (EventOptions) null, (Function3) null, 6, (Object) null);
    }
}
