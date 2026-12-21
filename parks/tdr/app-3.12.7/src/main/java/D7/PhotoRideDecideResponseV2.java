package D7;

import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.x, reason: from toString */
/* JADX INFO: compiled from: PhotoRideDecideResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LD7/x;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "photo", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "facility", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "getPhoto", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "setPhoto", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "setFacility", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoRideDecideResponseV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("photo")
    private PhotoImageV2 photo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("facility")
    private PhotoFacility facility;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoRideDecideResponseV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PhotoFacility getFacility() {
        return this.facility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoRideDecideResponseV2)) {
            return false;
        }
        PhotoRideDecideResponseV2 photoRideDecideResponseV2 = (PhotoRideDecideResponseV2) other;
        return C4448t.a(this.photo, photoRideDecideResponseV2.photo) && C4448t.a(this.facility, photoRideDecideResponseV2.facility);
    }

    public int hashCode() {
        PhotoImageV2 photoImageV2 = this.photo;
        int iHashCode = (photoImageV2 == null ? 0 : photoImageV2.hashCode()) * 31;
        PhotoFacility photoFacility = this.facility;
        return iHashCode + (photoFacility != null ? photoFacility.hashCode() : 0);
    }

    public String toString() {
        return "PhotoRideDecideResponseV2(photo=" + this.photo + ", facility=" + this.facility + ")";
    }

    public PhotoRideDecideResponseV2(PhotoImageV2 photoImageV2, PhotoFacility photoFacility) {
        this.photo = photoImageV2;
        this.facility = photoFacility;
    }

    public /* synthetic */ PhotoRideDecideResponseV2(PhotoImageV2 photoImageV2, PhotoFacility photoFacility, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : photoImageV2, (i10 & 2) != 0 ? null : photoFacility);
    }
}
