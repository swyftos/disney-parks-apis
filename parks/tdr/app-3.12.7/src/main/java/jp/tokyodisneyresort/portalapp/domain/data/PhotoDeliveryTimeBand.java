package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3462b3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoDeliveryTimeBand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "Lio/realm/c0;", "", "photoDeliveryTimeBandEnumValue", "name", "", "sort", "", "defaultFlg", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setPhotoDeliveryTimeBandEnumValue", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "I", "Hn", "setSort", "(I)V", "d", "Z", "Fn", "()Z", "setDefaultFlg", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoDeliveryTimeBand extends AbstractC3465c0 implements InterfaceC3462b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("code")
    private String photoDeliveryTimeBandEnumValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("defaultFlg")
    private boolean defaultFlg;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoDeliveryTimeBand() {
        this(null, null, 0, false, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Cf, reason: from getter */
    public String getPhotoDeliveryTimeBandEnumValue() {
        return this.photoDeliveryTimeBandEnumValue;
    }

    public boolean Fn() {
        return getDefaultFlg();
    }

    public String Gn() {
        return getPhotoDeliveryTimeBandEnumValue();
    }

    public int Hn() {
        return getSort();
    }

    public void N6(boolean z10) {
        this.defaultFlg = z10;
    }

    public void R1(int i10) {
        this.sort = i10;
    }

    /* JADX INFO: renamed from: Tf, reason: from getter */
    public boolean getDefaultFlg() {
        return this.defaultFlg;
    }

    public void Ve(String str) {
        this.photoDeliveryTimeBandEnumValue = str;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public int getSort() {
        return this.sort;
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
        return C4448t.a(Gn(), photoDeliveryTimeBand.Gn()) && C4448t.a(getName(), photoDeliveryTimeBand.getName()) && Hn() == photoDeliveryTimeBand.Hn() && Fn() == photoDeliveryTimeBand.Fn();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((Gn().hashCode() * 31) + getName().hashCode()) * 31) + Integer.hashCode(Hn())) * 31) + Boolean.hashCode(Fn());
    }

    public String toString() {
        return "PhotoDeliveryTimeBand(photoDeliveryTimeBandEnumValue=" + Gn() + ", name=" + getName() + ", sort=" + Hn() + ", defaultFlg=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoDeliveryTimeBand(String str, String str2, int i10, boolean z10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "NONE" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoDeliveryTimeBand(String photoDeliveryTimeBandEnumValue, String name, int i10, boolean z10) {
        C4448t.f(photoDeliveryTimeBandEnumValue, "photoDeliveryTimeBandEnumValue");
        C4448t.f(name, "name");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Ve(photoDeliveryTimeBandEnumValue);
        b(name);
        R1(i10);
        N6(z10);
    }
}
