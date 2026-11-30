package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventHistoryResult.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/EventHistoryResult;", "", "count", "", "oldestOccurrence", "", "newestOccurrence", "(ILjava/lang/Long;Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "()Ljava/lang/Long;", "component3", "copy", "(ILjava/lang/Long;Ljava/lang/Long;)Lcom/adobe/marketing/mobile/EventHistoryResult;", "equals", "", "other", "hashCode", "toString", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class EventHistoryResult {
    public static final int $stable = 0;
    public final int count;
    public final Long newestOccurrence;
    public final Long oldestOccurrence;

    public static /* synthetic */ EventHistoryResult copy$default(EventHistoryResult eventHistoryResult, int i, Long l, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = eventHistoryResult.count;
        }
        if ((i2 & 2) != 0) {
            l = eventHistoryResult.oldestOccurrence;
        }
        if ((i2 & 4) != 0) {
            l2 = eventHistoryResult.newestOccurrence;
        }
        return eventHistoryResult.copy(i, l, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getOldestOccurrence() {
        return this.oldestOccurrence;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getNewestOccurrence() {
        return this.newestOccurrence;
    }

    public final EventHistoryResult copy(int count, Long oldestOccurrence, Long newestOccurrence) {
        return new EventHistoryResult(count, oldestOccurrence, newestOccurrence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventHistoryResult)) {
            return false;
        }
        EventHistoryResult eventHistoryResult = (EventHistoryResult) other;
        return this.count == eventHistoryResult.count && Intrinsics.areEqual(this.oldestOccurrence, eventHistoryResult.oldestOccurrence) && Intrinsics.areEqual(this.newestOccurrence, eventHistoryResult.newestOccurrence);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.count) * 31;
        Long l = this.oldestOccurrence;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.newestOccurrence;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "EventHistoryResult(count=" + this.count + ", oldestOccurrence=" + this.oldestOccurrence + ", newestOccurrence=" + this.newestOccurrence + ')';
    }

    public EventHistoryResult(int i, Long l, Long l2) {
        this.count = i;
        this.oldestOccurrence = l;
        this.newestOccurrence = l2;
    }

    public /* synthetic */ EventHistoryResult(int i, Long l, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : l, (i2 & 4) != 0 ? null : l2);
    }
}
