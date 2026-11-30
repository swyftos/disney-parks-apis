package com.disney.dpep_ui;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/dpep_ui/DpepStreamHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "<init>", "()V", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onListen", C4Constants.LogDomain.DEFAULT, "p0", C4Constants.LogDomain.DEFAULT, "sink", "onCancel", "dpep_ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepStreamHandler implements EventChannel.StreamHandler {

    @Nullable
    private EventChannel.EventSink eventSink;

    @Nullable
    public final EventChannel.EventSink getEventSink() {
        return this.eventSink;
    }

    public void onCancel(@Nullable Object p0) {
        this.eventSink = null;
    }

    public void onListen(@Nullable Object p0, @NotNull EventChannel.EventSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.eventSink = sink;
    }

    public final void setEventSink(@Nullable EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
    }
}
