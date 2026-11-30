package jk;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Ljk/a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lio/flutter/plugin/common/EventChannel$EventSink;", "b", "Lio/flutter/plugin/common/EventChannel$EventSink;", "a", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "c", "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "eventSink", "d", "failureEventSink", "chassis_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static EventChannel.EventSink eventSink;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private static EventChannel.EventSink failureEventSink;

    private a() {
    }

    @Nullable
    public final EventChannel.EventSink a() {
        return eventSink;
    }

    @Nullable
    public final EventChannel.EventSink b() {
        return failureEventSink;
    }

    public final void c(@Nullable EventChannel.EventSink eventSink2) {
        eventSink = eventSink2;
    }

    public final void d(@Nullable EventChannel.EventSink eventSink2) {
        failureEventSink = eventSink2;
    }
}
