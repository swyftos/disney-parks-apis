package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.Q0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoGetPhotosResponseV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetPhotosResponseV2;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "photos", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "facilities", "<init>", "(Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "an", "()Lio/realm/W;", "setPhotos", "(Lio/realm/W;)V", "b", "Zm", "setFacilities", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoGetPhotosResponseV2 extends AbstractC1490c0 implements Q0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("photos")
    private W<PhotoImageV2> photos;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilities")
    private W<PhotoFacility> facilities;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGetPhotosResponseV2() {
        W w = null;
        this(w, w, 3, w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void F4(W w) {
        this.facilities = w;
    }

    public W<PhotoFacility> Zm() {
        return getFacilities();
    }

    public W<PhotoImageV2> an() {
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
        return t.a(an(), photoGetPhotosResponseV2.an()) && t.a(Zm(), photoGetPhotosResponseV2.Zm());
    }

    public int hashCode() {
        return (an().hashCode() * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: hh, reason: from getter */
    public W getPhotos() {
        return this.photos;
    }

    public void ie(W w) {
        this.photos = w;
    }

    /* JADX INFO: renamed from: s5, reason: from getter */
    public W getFacilities() {
        return this.facilities;
    }

    public String toString() {
        return "PhotoGetPhotosResponseV2(photos=" + an() + ", facilities=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoGetPhotosResponseV2(W w, W w2, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGetPhotosResponseV2(W<PhotoImageV2> w, W<PhotoFacility> w2) {
        t.f(w, "photos");
        t.f(w2, "facilities");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        ie(w);
        F4(w2);
    }
}
