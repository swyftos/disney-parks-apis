package co.ujet.android.push;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/push/PushEvent;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class PushEvent {

    /* JADX INFO: renamed from: a, reason: from toString */
    public final Map eventData;

    public PushEvent(Map map) {
        Intrinsics.checkNotNullParameter(map, "eventData");
        this.eventData = map;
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
