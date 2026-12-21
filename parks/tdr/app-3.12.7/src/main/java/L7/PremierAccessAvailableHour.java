package L7;

import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.c0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PremierAccessAvailableHour.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"LL7/c0;", "", "Ljava/util/Date;", "hour", "", "available", "<init>", "(Ljava/util/Date;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "b", "()Ljava/util/Date;", "setHour", "(Ljava/util/Date;)V", "Z", "()Z", "setAvailable", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAvailableHour {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("hour")
    private Date hour;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("available")
    private boolean available;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessAvailableHour() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getHour() {
        return this.hour;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAvailableHour)) {
            return false;
        }
        PremierAccessAvailableHour premierAccessAvailableHour = (PremierAccessAvailableHour) other;
        return C4448t.a(this.hour, premierAccessAvailableHour.hour) && this.available == premierAccessAvailableHour.available;
    }

    public int hashCode() {
        return (this.hour.hashCode() * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "PremierAccessAvailableHour(hour=" + this.hour + ", available=" + this.available + ")";
    }

    public PremierAccessAvailableHour(Date hour, boolean z10) {
        C4448t.f(hour, "hour");
        this.hour = hour;
        this.available = z10;
    }

    public /* synthetic */ PremierAccessAvailableHour(Date date, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? false : z10);
    }
}
