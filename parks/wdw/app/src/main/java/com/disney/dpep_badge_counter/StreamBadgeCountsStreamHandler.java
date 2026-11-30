package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/dpep_badge_counter/StreamBadgeCountsStreamHandler;", "Lcom/disney/dpep_badge_counter/BadgeApiPigeonEventChannelWrapper;", "Lcom/disney/dpep_badge_counter/BadgeCounts;", "<init>", "()V", "onListen", C4Constants.LogDomain.DEFAULT, "p0", C4Constants.LogDomain.DEFAULT, "sink", "Lcom/disney/dpep_badge_counter/PigeonEventSink;", "onCancel", "Companion", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class StreamBadgeCountsStreamHandler implements BadgeApiPigeonEventChannelWrapper<BadgeCounts> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/dpep_badge_counter/StreamBadgeCountsStreamHandler$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "register", C4Constants.LogDomain.DEFAULT, "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "streamHandler", "Lcom/disney/dpep_badge_counter/StreamBadgeCountsStreamHandler;", "instanceName", C4Constants.LogDomain.DEFAULT, "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void register$default(Companion companion, BinaryMessenger binaryMessenger, StreamBadgeCountsStreamHandler streamBadgeCountsStreamHandler, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            companion.register(binaryMessenger, streamBadgeCountsStreamHandler, str);
        }

        public final void register(@NotNull BinaryMessenger messenger, @NotNull StreamBadgeCountsStreamHandler streamHandler, @NotNull String instanceName) {
            Intrinsics.checkNotNullParameter(messenger, "messenger");
            Intrinsics.checkNotNullParameter(streamHandler, "streamHandler");
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            String str = "dev.flutter.pigeon.dpep_badge_counter.BadgeCountEventApi.streamBadgeCounts";
            if (instanceName.length() > 0) {
                str = "dev.flutter.pigeon.dpep_badge_counter.BadgeCountEventApi.streamBadgeCounts." + instanceName;
            }
            new EventChannel(messenger, str, BadgeApi_gKt.getBadgeApiPigeonMethodCodec()).setStreamHandler(new BadgeApiPigeonStreamHandler(streamHandler));
        }

        private Companion() {
        }
    }

    @Override // com.disney.dpep_badge_counter.BadgeApiPigeonEventChannelWrapper
    public void onCancel(@Nullable Object p0) {
    }

    @Override // com.disney.dpep_badge_counter.BadgeApiPigeonEventChannelWrapper
    public void onListen(@Nullable Object p0, @NotNull PigeonEventSink<BadgeCounts> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
    }
}
