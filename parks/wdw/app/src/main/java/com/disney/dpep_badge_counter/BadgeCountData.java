package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeCountData;", C4Constants.LogDomain.DEFAULT, "notification", C4Constants.LogDomain.DEFAULT, "photopass", "chatWithUs", "<init>", "(JJJ)V", "getNotification", "()J", "getPhotopass", "getChatWithUs", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BadgeCountData {
    private final long chatWithUs;
    private final long notification;
    private final long photopass;

    public BadgeCountData() {
        this(0L, 0L, 0L, 7, null);
    }

    public static /* synthetic */ BadgeCountData copy$default(BadgeCountData badgeCountData, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = badgeCountData.notification;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = badgeCountData.photopass;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = badgeCountData.chatWithUs;
        }
        return badgeCountData.copy(j4, j5, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getNotification() {
        return this.notification;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPhotopass() {
        return this.photopass;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getChatWithUs() {
        return this.chatWithUs;
    }

    @NotNull
    public final BadgeCountData copy(long notification, long photopass, long chatWithUs) {
        return new BadgeCountData(notification, photopass, chatWithUs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeCountData)) {
            return false;
        }
        BadgeCountData badgeCountData = (BadgeCountData) other;
        return this.notification == badgeCountData.notification && this.photopass == badgeCountData.photopass && this.chatWithUs == badgeCountData.chatWithUs;
    }

    public final long getChatWithUs() {
        return this.chatWithUs;
    }

    public final long getNotification() {
        return this.notification;
    }

    public final long getPhotopass() {
        return this.photopass;
    }

    public int hashCode() {
        return (((Long.hashCode(this.notification) * 31) + Long.hashCode(this.photopass)) * 31) + Long.hashCode(this.chatWithUs);
    }

    @NotNull
    public String toString() {
        return "BadgeCountData(notification=" + this.notification + ", photopass=" + this.photopass + ", chatWithUs=" + this.chatWithUs + ")";
    }

    public BadgeCountData(long j, long j2, long j3) {
        this.notification = j;
        this.photopass = j2;
        this.chatWithUs = j3;
    }

    public /* synthetic */ BadgeCountData(long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3);
    }
}
