package jp.tokyodisneyresort.portalapp.domain.realm;

import com.google.android.gms.maps.model.LatLng;
import io.realm.AbstractC3465c0;
import io.realm.K4;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LatestLatLng.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/LatestLatLng;", "Lio/realm/c0;", "", "latitude", "longitude", "Ljava/util/Date;", "date", "<init>", "(DDLjava/util/Date;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "Hn", "()D", "setLatitude", "(D)V", "b", "In", "setLongitude", "c", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "Lcom/google/android/gms/maps/model/LatLng;", "Gn", "()Lcom/google/android/gms/maps/model/LatLng;", "latLng", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class LatestLatLng extends AbstractC3465c0 implements K4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private double latitude;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private double longitude;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Date date;

    /* JADX WARN: Multi-variable type inference failed */
    public LatestLatLng() {
        this(0.0d, 0.0d, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public Date Fn() {
        return getDate();
    }

    public LatLng Gn() {
        return new LatLng(Hn(), In());
    }

    public double Hn() {
        return getLatitude();
    }

    public double In() {
        return getLongitude();
    }

    /* JADX INFO: renamed from: T1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    public void e2(Date date) {
        this.date = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LatestLatLng)) {
            return false;
        }
        LatestLatLng latestLatLng = (LatestLatLng) other;
        return Double.compare(Hn(), latestLatLng.Hn()) == 0 && Double.compare(In(), latestLatLng.In()) == 0 && C4448t.a(Fn(), latestLatLng.Fn());
    }

    public int hashCode() {
        return (((Double.hashCode(Hn()) * 31) + Double.hashCode(In())) * 31) + Fn().hashCode();
    }

    public void km(double d10) {
        this.longitude = d10;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public double getLongitude() {
        return this.longitude;
    }

    public void on(double d10) {
        this.latitude = d10;
    }

    public String toString() {
        return "LatestLatLng(latitude=" + Hn() + ", longitude=" + In() + ", date=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ LatestLatLng(double d10, double d11, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0.0d : d10, (i10 & 2) != 0 ? 0.0d : d11, (i10 & 4) != 0 ? new Date(0L) : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LatestLatLng(double d10, double d11, Date date) {
        C4448t.f(date, "date");
        if (this instanceof o) {
            ((o) this).jj();
        }
        on(d10);
        km(d11);
        e2(date);
    }
}
