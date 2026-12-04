package Q8;

import U7.C1940p;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Q8.c, reason: from toString */
/* JADX INFO: compiled from: ContentTimeRangeEntry.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"LQ8/c;", "", "Ljava/util/Date;", "startDate", "endDate", "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "otherEntry", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "", "a", "(LQ8/c;Ljava/util/concurrent/TimeUnit;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class ContentTimeRangeEntry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Date startDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date endDate;

    public ContentTimeRangeEntry(Date startDate, Date endDate) {
        C1346t.f(startDate, "startDate");
        C1346t.f(endDate, "endDate");
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public final boolean a(ContentTimeRangeEntry otherEntry, TimeUnit timeUnit) {
        C1346t.f(otherEntry, "otherEntry");
        C1346t.f(timeUnit, "timeUnit");
        return C1940p.f(this.startDate, otherEntry.startDate, timeUnit) && C1940p.f(this.endDate, otherEntry.endDate, timeUnit);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentTimeRangeEntry)) {
            return false;
        }
        ContentTimeRangeEntry contentTimeRangeEntry = (ContentTimeRangeEntry) other;
        return C1346t.a(this.startDate, contentTimeRangeEntry.startDate) && C1346t.a(this.endDate, contentTimeRangeEntry.endDate);
    }

    public int hashCode() {
        return (this.startDate.hashCode() * 31) + this.endDate.hashCode();
    }

    public String toString() {
        return "ContentTimeRangeEntry(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
