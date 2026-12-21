package L7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.b0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PremierAccessArea.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0010\"\u0004\b\"\u0010#R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010$\u001a\u0004\b\u0014\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"LL7/b0;", "", "", "locationId", "name", "", "weight", "", "perItemPrice", "", "available", "<init>", "(Ljava/lang/String;Ljava/lang/String;JIZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "setLocationId", "(Ljava/lang/String;)V", "c", "setName", "J", "e", "()J", "setWeight", "(J)V", "d", "I", "setPerItemPrice", "(I)V", "Z", "()Z", "setAvailable", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessArea {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("locationId")
    private String locationId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("weight")
    private long weight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("perItemPrice")
    private int perItemPrice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("available")
    private boolean available;

    public PremierAccessArea() {
        this(null, null, 0L, 0, false, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPerItemPrice() {
        return this.perItemPrice;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessArea)) {
            return false;
        }
        PremierAccessArea premierAccessArea = (PremierAccessArea) other;
        return C4448t.a(this.locationId, premierAccessArea.locationId) && C4448t.a(this.name, premierAccessArea.name) && this.weight == premierAccessArea.weight && this.perItemPrice == premierAccessArea.perItemPrice && this.available == premierAccessArea.available;
    }

    public int hashCode() {
        int iHashCode = this.locationId.hashCode() * 31;
        String str = this.name;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.weight)) * 31) + Integer.hashCode(this.perItemPrice)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "PremierAccessArea(locationId=" + this.locationId + ", name=" + this.name + ", weight=" + this.weight + ", perItemPrice=" + this.perItemPrice + ", available=" + this.available + ")";
    }

    public PremierAccessArea(String locationId, String str, long j10, int i10, boolean z10) {
        C4448t.f(locationId, "locationId");
        this.locationId = locationId;
        this.name = str;
        this.weight = j10;
        this.perItemPrice = i10;
        this.available = z10;
    }

    public /* synthetic */ PremierAccessArea(String str, String str2, long j10, int i10, boolean z10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? 0L : j10, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? false : z10);
    }
}
