package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/dpep_badge_counter/PigeonEventSink;", "T", C4Constants.LogDomain.DEFAULT, "sink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "<init>", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "success", C4Constants.LogDomain.DEFAULT, "value", "(Ljava/lang/Object;)V", "error", UXProxyConstants.Telemetry.ERROR_CODE_KEY, C4Constants.LogDomain.DEFAULT, "errorMessage", "errorDetails", "endOfStream", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PigeonEventSink<T> {

    @NotNull
    private final EventChannel.EventSink sink;

    public PigeonEventSink(@NotNull EventChannel.EventSink eventSink) {
        Intrinsics.checkNotNullParameter(eventSink, "sink");
        this.sink = eventSink;
    }

    public final void endOfStream() {
        this.sink.endOfStream();
    }

    public final void error(@NotNull String errorCode, @Nullable String errorMessage, @Nullable Object errorDetails) {
        Intrinsics.checkNotNullParameter(errorCode, UXProxyConstants.Telemetry.ERROR_CODE_KEY);
        this.sink.error(errorCode, errorMessage, errorDetails);
    }

    public final void success(T value) {
        this.sink.success(value);
    }
}
