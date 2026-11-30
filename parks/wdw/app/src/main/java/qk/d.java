package qk;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lqk/d;", "T", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lqk/c;", "wrapper", "<init>", "(Lqk/c;)V", C4Constants.LogDomain.DEFAULT, "p0", "Lio/flutter/plugin/common/EventChannel$EventSink;", "sink", C4Constants.LogDomain.DEFAULT, "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "a", "Lqk/c;", "getWrapper", "()Lqk/c;", "Lqk/i;", "b", "Lqk/i;", "getPigeonSink", "()Lqk/i;", "setPigeonSink", "(Lqk/i;)V", "pigeonSink", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class d<T> implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c<T> wrapper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private i<T> pigeonSink;

    public d(@NotNull c<T> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "wrapper");
        this.wrapper = cVar;
    }

    public void onCancel(@Nullable Object p0) {
        this.pigeonSink = null;
        this.wrapper.onCancel(p0);
    }

    public void onListen(@Nullable Object p0, @NotNull EventChannel.EventSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        i<T> iVar = new i<>(sink);
        this.pigeonSink = iVar;
        c<T> cVar = this.wrapper;
        Intrinsics.checkNotNull(iVar);
        cVar.a(p0, iVar);
    }
}
