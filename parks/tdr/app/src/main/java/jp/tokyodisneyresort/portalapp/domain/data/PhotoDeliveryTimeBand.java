package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.X2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoDeliveryTimeBand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "Lio/realm/c0;", "", "photoDeliveryTimeBandEnumValue", "name", "", "sort", "", "defaultFlg", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setPhotoDeliveryTimeBandEnumValue", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "I", "bn", "setSort", "(I)V", "d", "Z", "Zm", "()Z", "setDefaultFlg", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoDeliveryTimeBand extends AbstractC1490c0 implements X2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("code")
    private String photoDeliveryTimeBandEnumValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("defaultFlg")
    private boolean defaultFlg;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoDeliveryTimeBand() {
        this(null, null, 0, false, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Cf, reason: from getter */
    public boolean getDefaultFlg() {
        return this.defaultFlg;
    }

    public void Fe(String str) {
        this.photoDeliveryTimeBandEnumValue = str;
    }

    public void N6(boolean z) {
        this.defaultFlg = z;
    }

    public void P1(int i) {
        this.sort = i;
    }

    public boolean Zm() {
        return getDefaultFlg();
    }

    /* JADX INFO: renamed from: a2, reason: from getter */
    public int getSort() {
        return this.sort;
    }

    public String an() {
        return getPhotoDeliveryTimeBandEnumValue();
    }

    public void b(String str) {
        this.name = str;
    }

    public int bn() {
        return getSort();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoDeliveryTimeBand)) {
            return false;
        }
        PhotoDeliveryTimeBand photoDeliveryTimeBand = (PhotoDeliveryTimeBand) other;
        return t.a(an(), photoDeliveryTimeBand.an()) && t.a(getName(), photoDeliveryTimeBand.getName()) && bn() == photoDeliveryTimeBand.bn() && Zm() == photoDeliveryTimeBand.Zm();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((an().hashCode() * 31) + getName().hashCode()) * 31) + Integer.hashCode(bn())) * 31) + Boolean.hashCode(Zm());
    }

    /* JADX INFO: renamed from: mf, reason: from getter */
    public String getPhotoDeliveryTimeBandEnumValue() {
        return this.photoDeliveryTimeBandEnumValue;
    }

    public String toString() {
        return "PhotoDeliveryTimeBand(photoDeliveryTimeBandEnumValue=" + an() + ", name=" + getName() + ", sort=" + bn() + ", defaultFlg=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoDeliveryTimeBand(String str, String str2, int i, boolean z, int i2, k kVar) {
        this((i2 & 1) != 0 ? "NONE" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoDeliveryTimeBand(String str, String str2, int i, boolean z) {
        t.f(str, "photoDeliveryTimeBandEnumValue");
        t.f(str2, "name");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Fe(str);
        b(str2);
        P1(i);
        N6(z);
    }
}
