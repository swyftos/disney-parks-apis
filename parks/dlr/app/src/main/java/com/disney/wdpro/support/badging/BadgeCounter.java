package com.disney.wdpro.support.badging;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.support.badging.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/badging/a;", "", "", "subscriber", "", "messages", "badgeMessaging", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "I", "b", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BadgeCounter {
    public static final int $stable = 0;

    @Nullable
    private final String badgeMessaging;
    private final int messages;

    @NotNull
    private final String subscriber;

    @JvmOverloads
    public BadgeCounter(@NotNull String str, int i, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "subscriber");
        this.subscriber = str;
        this.messages = i;
        this.badgeMessaging = str2;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBadgeMessaging() {
        return this.badgeMessaging;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMessages() {
        return this.messages;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubscriber() {
        return this.subscriber;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "BadgeCounter(subscriber=" + this.subscriber + ", messages=" + this.messages + ", badgeMessaging=" + this.badgeMessaging + ")";
    }

    public /* synthetic */ BadgeCounter(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? null : str2);
    }
}
