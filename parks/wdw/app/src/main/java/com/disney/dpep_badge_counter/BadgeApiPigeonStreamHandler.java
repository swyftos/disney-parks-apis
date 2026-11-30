package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeApiPigeonStreamHandler;", "T", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "wrapper", "Lcom/disney/dpep_badge_counter/BadgeApiPigeonEventChannelWrapper;", "<init>", "(Lcom/disney/dpep_badge_counter/BadgeApiPigeonEventChannelWrapper;)V", "getWrapper", "()Lcom/disney/dpep_badge_counter/BadgeApiPigeonEventChannelWrapper;", "pigeonSink", "Lcom/disney/dpep_badge_counter/PigeonEventSink;", "getPigeonSink", "()Lcom/disney/dpep_badge_counter/PigeonEventSink;", "setPigeonSink", "(Lcom/disney/dpep_badge_counter/PigeonEventSink;)V", "onListen", C4Constants.LogDomain.DEFAULT, "p0", C4Constants.LogDomain.DEFAULT, "sink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "onCancel", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class BadgeApiPigeonStreamHandler<T> implements EventChannel.StreamHandler {

    @Nullable
    private PigeonEventSink<T> pigeonSink;

    @NotNull
    private final BadgeApiPigeonEventChannelWrapper<T> wrapper;

    public BadgeApiPigeonStreamHandler(@NotNull BadgeApiPigeonEventChannelWrapper<T> badgeApiPigeonEventChannelWrapper) {
        Intrinsics.checkNotNullParameter(badgeApiPigeonEventChannelWrapper, "wrapper");
        this.wrapper = badgeApiPigeonEventChannelWrapper;
    }

    @Nullable
    public final PigeonEventSink<T> getPigeonSink() {
        return this.pigeonSink;
    }

    @NotNull
    public final BadgeApiPigeonEventChannelWrapper<T> getWrapper() {
        return this.wrapper;
    }

    public void onCancel(@Nullable Object p0) {
        this.pigeonSink = null;
        this.wrapper.onCancel(p0);
    }

    public void onListen(@Nullable Object p0, @NotNull EventChannel.EventSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        PigeonEventSink<T> pigeonEventSink = new PigeonEventSink<>(sink);
        this.pigeonSink = pigeonEventSink;
        BadgeApiPigeonEventChannelWrapper<T> badgeApiPigeonEventChannelWrapper = this.wrapper;
        Intrinsics.checkNotNull(pigeonEventSink);
        badgeApiPigeonEventChannelWrapper.onListen(p0, pigeonEventSink);
    }

    public final void setPigeonSink(@Nullable PigeonEventSink<T> pigeonEventSink) {
        this.pigeonSink = pigeonEventSink;
    }
}
