package com.disney.wdpro.support.badging;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeCounter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounter;", "", "subscriber", "", "messages", "", "badgeMessaging", "(Ljava/lang/String;ILjava/lang/String;)V", "getBadgeMessaging", "()Ljava/lang/String;", "getMessages", "()I", "getSubscriber", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BadgeCounter {
    private final String badgeMessaging;
    private final int messages;
    private final String subscriber;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgeCounter(String str, int i) {
        this(str, i, null, 4, null);
        Intrinsics.checkNotNullParameter(str, "subscriber");
    }

    public static /* synthetic */ BadgeCounter copy$default(BadgeCounter badgeCounter, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badgeCounter.subscriber;
        }
        if ((i2 & 2) != 0) {
            i = badgeCounter.messages;
        }
        if ((i2 & 4) != 0) {
            str2 = badgeCounter.badgeMessaging;
        }
        return badgeCounter.copy(str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubscriber() {
        return this.subscriber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMessages() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBadgeMessaging() {
        return this.badgeMessaging;
    }

    public final BadgeCounter copy(String subscriber, int messages, String badgeMessaging) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return new BadgeCounter(subscriber, messages, badgeMessaging);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeCounter)) {
            return false;
        }
        BadgeCounter badgeCounter = (BadgeCounter) other;
        return Intrinsics.areEqual(this.subscriber, badgeCounter.subscriber) && this.messages == badgeCounter.messages && Intrinsics.areEqual(this.badgeMessaging, badgeCounter.badgeMessaging);
    }

    public int hashCode() {
        int iHashCode = ((this.subscriber.hashCode() * 31) + Integer.hashCode(this.messages)) * 31;
        String str = this.badgeMessaging;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BadgeCounter(subscriber=" + this.subscriber + ", messages=" + this.messages + ", badgeMessaging=" + this.badgeMessaging + ')';
    }

    public BadgeCounter(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "subscriber");
        this.subscriber = str;
        this.messages = i;
        this.badgeMessaging = str2;
    }

    public /* synthetic */ BadgeCounter(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? null : str2);
    }

    public final String getBadgeMessaging() {
        return this.badgeMessaging;
    }

    public final int getMessages() {
        return this.messages;
    }

    public final String getSubscriber() {
        return this.subscriber;
    }
}
