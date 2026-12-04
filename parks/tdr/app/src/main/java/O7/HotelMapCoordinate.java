package O7;

import kotlin.Metadata;

/* JADX INFO: renamed from: O7.x, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: HotelMapCoordinate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"LO7/x;", "", "", "x", "y", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "setX", "(I)V", "b", "setY", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HotelMapCoordinate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("x")
    private int x;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("y")
    private int y;

    /* JADX WARN: Illegal instructions before constructor call */
    public HotelMapCoordinate() {
        int i = 0;
        this(i, i, 3, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelMapCoordinate)) {
            return false;
        }
        HotelMapCoordinate hotelMapCoordinate = (HotelMapCoordinate) other;
        return this.x == hotelMapCoordinate.x && this.y == hotelMapCoordinate.y;
    }

    public int hashCode() {
        return (Integer.hashCode(this.x) * 31) + Integer.hashCode(this.y);
    }

    public String toString() {
        return "HotelMapCoordinate(x=" + this.x + ", y=" + this.y + ")";
    }

    public HotelMapCoordinate(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public /* synthetic */ HotelMapCoordinate(int i, int i2, int i3, kotlin.jvm.internal.k kVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
