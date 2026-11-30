package co.ujet.android.push;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/push/PushEvent;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class PushEvent {

    /* JADX INFO: renamed from: a, reason: from toString */
    public final Map eventData;

    public PushEvent(Map eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.eventData = eventData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getEventData() {
        return this.eventData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PushEvent) && Intrinsics.areEqual(this.eventData, ((PushEvent) obj).eventData);
    }

    public final int hashCode() {
        return this.eventData.hashCode();
    }

    public final String toString() {
        return "PushEvent(eventData=" + this.eventData + ")";
    }
}
