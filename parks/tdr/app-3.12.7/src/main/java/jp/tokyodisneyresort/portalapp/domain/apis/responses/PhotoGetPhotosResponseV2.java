package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.Q0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoGetPhotosResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "photos", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "facilities", "<init>", "(Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setPhotos", "(Lio/realm/W;)V", "b", "Fn", "setFacilities", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoGetPhotosResponseV2 extends AbstractC3465c0 implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("photos")
    private W<PhotoImageV2> photos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("facilities")
    private W<PhotoFacility> facilities;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGetPhotosResponseV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Ch, reason: from getter */
    public W getPhotos() {
        return this.photos;
    }

    public void F4(W w10) {
        this.facilities = w10;
    }

    public W<PhotoFacility> Fn() {
        return getFacilities();
    }

    public W<PhotoImageV2> Gn() {
        return getPhotos();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoGetPhotosResponseV2)) {
            return false;
        }
        PhotoGetPhotosResponseV2 photoGetPhotosResponseV2 = (PhotoGetPhotosResponseV2) other;
        return C4448t.a(Gn(), photoGetPhotosResponseV2.Gn()) && C4448t.a(Fn(), photoGetPhotosResponseV2.Fn());
    }

    public int hashCode() {
        return (Gn().hashCode() * 31) + Fn().hashCode();
    }

    /* JADX INFO: renamed from: s5, reason: from getter */
    public W getFacilities() {
        return this.facilities;
    }

    public String toString() {
        return "PhotoGetPhotosResponseV2(photos=" + Gn() + ", facilities=" + Fn() + ")";
    }

    public void we(W w10) {
        this.photos = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoGetPhotosResponseV2(W w10, W w11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGetPhotosResponseV2(W<PhotoImageV2> photos, W<PhotoFacility> facilities) {
        C4448t.f(photos, "photos");
        C4448t.f(facilities, "facilities");
        if (this instanceof o) {
            ((o) this).jj();
        }
        we(photos);
        F4(facilities);
    }
}
