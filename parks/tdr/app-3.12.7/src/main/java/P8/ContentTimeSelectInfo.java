package P8;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: P8.u, reason: from toString */
/* JADX INFO: compiled from: ContentTimeSelectInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"LP8/u;", "", "", "LP8/a;", "availableTimeEntryList", "LP8/c;", "availableTimeRangeEntryList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContentTimeSelectInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ContentTimeAvailableEntry> availableTimeEntryList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<ContentTimeRangeEntry> availableTimeRangeEntryList;

    public ContentTimeSelectInfo(List<ContentTimeAvailableEntry> availableTimeEntryList, List<ContentTimeRangeEntry> availableTimeRangeEntryList) {
        C4448t.f(availableTimeEntryList, "availableTimeEntryList");
        C4448t.f(availableTimeRangeEntryList, "availableTimeRangeEntryList");
        this.availableTimeEntryList = availableTimeEntryList;
        this.availableTimeRangeEntryList = availableTimeRangeEntryList;
    }

    public final List<ContentTimeAvailableEntry> a() {
        return this.availableTimeEntryList;
    }

    public final List<ContentTimeRangeEntry> b() {
        return this.availableTimeRangeEntryList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentTimeSelectInfo)) {
            return false;
        }
        ContentTimeSelectInfo contentTimeSelectInfo = (ContentTimeSelectInfo) other;
        return C4448t.a(this.availableTimeEntryList, contentTimeSelectInfo.availableTimeEntryList) && C4448t.a(this.availableTimeRangeEntryList, contentTimeSelectInfo.availableTimeRangeEntryList);
    }

    public int hashCode() {
        return (this.availableTimeEntryList.hashCode() * 31) + this.availableTimeRangeEntryList.hashCode();
    }

    public String toString() {
        return "ContentTimeSelectInfo(availableTimeEntryList=" + this.availableTimeEntryList + ", availableTimeRangeEntryList=" + this.availableTimeRangeEntryList + ")";
    }
}
