package Q8;

import java.util.Date;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: Q8.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ContentTimeAvailableEntry.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LQ8/a;", "", "Ljava/util/Date;", "targetDate", "", "available", "<init>", "(Ljava/util/Date;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "Z", "()Z", "c", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class ContentTimeAvailableEntry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Date targetDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private boolean available;

    public ContentTimeAvailableEntry(Date targetDate, boolean z) {
        C1346t.f(targetDate, "targetDate");
        this.targetDate = targetDate;
        this.available = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getTargetDate() {
        return this.targetDate;
    }

    public final void c(boolean z) {
        this.available = z;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentTimeAvailableEntry)) {
            return false;
        }
        ContentTimeAvailableEntry contentTimeAvailableEntry = (ContentTimeAvailableEntry) other;
        return C1346t.a(this.targetDate, contentTimeAvailableEntry.targetDate) && this.available == contentTimeAvailableEntry.available;
    }

    public int hashCode() {
        return (this.targetDate.hashCode() * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "ContentTimeAvailableEntry(targetDate=" + this.targetDate + ", available=" + this.available + ")";
    }
}
