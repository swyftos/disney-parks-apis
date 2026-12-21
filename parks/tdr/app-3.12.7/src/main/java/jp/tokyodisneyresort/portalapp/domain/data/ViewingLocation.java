package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.F4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ViewingLocation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ViewingLocation;", "Lio/realm/c0;", "", "name", "latitude", "longitude", "", "weight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "b", "getLatitude", "setLatitude", "c", "getLongitude", "setLongitude", "d", "J", "U9", "()J", "setWeight", "(J)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ViewingLocation extends AbstractC3465c0 implements F4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("longitude")
    private String longitude;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewingLocation() {
        this(null, null, null, 0L, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public long U9() {
        return getWeight();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewingLocation)) {
            return false;
        }
        ViewingLocation viewingLocation = (ViewingLocation) other;
        return C4448t.a(getName(), viewingLocation.getName()) && C4448t.a(getLatitude(), viewingLocation.getLatitude()) && C4448t.a(getLongitude(), viewingLocation.getLongitude()) && U9() == viewingLocation.U9();
    }

    public String getLatitude() {
        return getLatitude();
    }

    public String getLongitude() {
        return getLongitude();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return ((((((getName() == null ? 0 : getName().hashCode()) * 31) + getLatitude().hashCode()) * 31) + getLongitude().hashCode()) * 31) + Long.hashCode(U9());
    }

    public void j(long j10) {
        this.weight = j10;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void p(String str) {
        this.latitude = str;
    }

    public String toString() {
        return "ViewingLocation(name=" + getName() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ", weight=" + U9() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ViewingLocation(String str, String str2, String str3, long j10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? 0L : j10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewingLocation(String str, String latitude, String longitude, long j10) {
        C4448t.f(latitude, "latitude");
        C4448t.f(longitude, "longitude");
        if (this instanceof o) {
            ((o) this).jj();
        }
        b(str);
        p(latitude);
        o(longitude);
        j(j10);
    }
}
