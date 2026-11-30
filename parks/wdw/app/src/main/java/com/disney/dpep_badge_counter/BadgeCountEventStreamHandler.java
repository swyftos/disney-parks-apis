package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeCountEventStreamHandler;", "Lcom/disney/dpep_badge_counter/StreamBadgeCountsStreamHandler;", "provider", "Lcom/disney/dpep_badge_counter/BadgeCountProviding;", "<init>", "(Lcom/disney/dpep_badge_counter/BadgeCountProviding;)V", "onListen", C4Constants.LogDomain.DEFAULT, "p0", C4Constants.LogDomain.DEFAULT, "sink", "Lcom/disney/dpep_badge_counter/PigeonEventSink;", "Lcom/disney/dpep_badge_counter/BadgeCounts;", "onCancel", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BadgeCountEventStreamHandler extends StreamBadgeCountsStreamHandler {

    @NotNull
    private final BadgeCountProviding provider;

    public BadgeCountEventStreamHandler(@NotNull BadgeCountProviding badgeCountProviding) {
        Intrinsics.checkNotNullParameter(badgeCountProviding, "provider");
        this.provider = badgeCountProviding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onListen$lambda$0(PigeonEventSink pigeonEventSink, BadgeCountData badgeCountData) {
        Intrinsics.checkNotNullParameter(badgeCountData, "data");
        pigeonEventSink.success(new BadgeCounts(badgeCountData.getNotification(), badgeCountData.getPhotopass(), badgeCountData.getChatWithUs()));
        return Unit.INSTANCE;
    }

    @Override // com.disney.dpep_badge_counter.StreamBadgeCountsStreamHandler, com.disney.dpep_badge_counter.BadgeApiPigeonEventChannelWrapper
    public void onCancel(@Nullable Object p0) {
        this.provider.stopObserving();
    }

    @Override // com.disney.dpep_badge_counter.StreamBadgeCountsStreamHandler, com.disney.dpep_badge_counter.BadgeApiPigeonEventChannelWrapper
    public void onListen(@Nullable Object p0, @NotNull final PigeonEventSink<BadgeCounts> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.provider.startObserving(new Function1() { // from class: com.disney.dpep_badge_counter.a
            public final Object invoke(Object obj) {
                return BadgeCountEventStreamHandler.onListen$lambda$0(sink, (BadgeCountData) obj);
            }
        });
    }
}
