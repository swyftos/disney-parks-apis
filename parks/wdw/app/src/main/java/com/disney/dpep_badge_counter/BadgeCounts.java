package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeCounts;", C4Constants.LogDomain.DEFAULT, "notification", C4Constants.LogDomain.DEFAULT, "photopass", "chatWithUs", "<init>", "(JJJ)V", "getNotification", "()J", "getPhotopass", "getChatWithUs", "toList", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "component1", "component2", "component3", "copy", "toString", C4Constants.LogDomain.DEFAULT, "Companion", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BadgeCounts {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final long chatWithUs;
    private final long notification;
    private final long photopass;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeCounts$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "fromList", "Lcom/disney/dpep_badge_counter/BadgeCounts;", "pigeonVar_list", C4Constants.LogDomain.DEFAULT, "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BadgeCounts fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj).longValue();
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue2 = ((Long) obj2).longValue();
            Object obj3 = pigeonVar_list.get(2);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
            return new BadgeCounts(jLongValue, jLongValue2, ((Long) obj3).longValue());
        }

        private Companion() {
        }
    }

    public BadgeCounts(long j, long j2, long j3) {
        this.notification = j;
        this.photopass = j2;
        this.chatWithUs = j3;
    }

    public static /* synthetic */ BadgeCounts copy$default(BadgeCounts badgeCounts, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = badgeCounts.notification;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = badgeCounts.photopass;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = badgeCounts.chatWithUs;
        }
        return badgeCounts.copy(j4, j5, j3);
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
    public final BadgeCounts copy(long notification, long photopass, long chatWithUs) {
        return new BadgeCounts(notification, photopass, chatWithUs);
    }

    public boolean equals(@Nullable Object other) {
        if (other != null && Intrinsics.areEqual(other.getClass(), BadgeCounts.class)) {
            if (this == other) {
                return true;
            }
            BadgeCounts badgeCounts = (BadgeCounts) other;
            BadgeApiPigeonUtils badgeApiPigeonUtils = BadgeApiPigeonUtils.INSTANCE;
            if (badgeApiPigeonUtils.deepEquals(Long.valueOf(this.notification), Long.valueOf(badgeCounts.notification)) && badgeApiPigeonUtils.deepEquals(Long.valueOf(this.photopass), Long.valueOf(badgeCounts.photopass)) && badgeApiPigeonUtils.deepEquals(Long.valueOf(this.chatWithUs), Long.valueOf(badgeCounts.chatWithUs))) {
                return true;
            }
        }
        return false;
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
        int iHashCode = BadgeCounts.class.hashCode() * 31;
        BadgeApiPigeonUtils badgeApiPigeonUtils = BadgeApiPigeonUtils.INSTANCE;
        return ((((iHashCode + badgeApiPigeonUtils.deepHash(Long.valueOf(this.notification))) * 31) + badgeApiPigeonUtils.deepHash(Long.valueOf(this.photopass))) * 31) + badgeApiPigeonUtils.deepHash(Long.valueOf(this.chatWithUs));
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(new Long[]{Long.valueOf(this.notification), Long.valueOf(this.photopass), Long.valueOf(this.chatWithUs)});
    }

    @NotNull
    public String toString() {
        return "BadgeCounts(notification=" + this.notification + ", photopass=" + this.photopass + ", chatWithUs=" + this.chatWithUs + ")";
    }
}
