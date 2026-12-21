package W9;

import L7.N;
import R9.PhotoItem;
import java.util.Date;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5737p;

/* JADX INFO: renamed from: W9.c, reason: from toString */
/* JADX INFO: compiled from: PurchasePhotoListGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010&\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b\u0011\u0010$R\u0019\u0010(\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b\u0019\u0010\tR\u0019\u0010)\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b\u001d\u0010\tR\u0019\u0010.\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b!\u0010-¨\u0006/"}, d2 = {"LW9/c;", "", "", "LR9/M;", "photos", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "f", "()Ljava/util/List;", "b", "LR9/M;", "first", "", "c", "J", "()J", "headerId", "d", "h", "subHeaderId", "Ljava/util/Date;", "e", "Ljava/util/Date;", "g", "()Ljava/util/Date;", "shootingDate", "expirationDate", "Ljava/lang/String;", "photoSpot", "photoSpotImage", "LL7/N;", "i", "LL7/N;", "()LL7/N;", "photoSpotType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurchasePhotoListGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PhotoItem> photos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PhotoItem first;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long headerId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long subHeaderId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Date shootingDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Date expirationDate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String photoSpot;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String photoSpotImage;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final N photoSpotType;

    public PurchasePhotoListGroup(List<PhotoItem> photos) {
        C4448t.f(photos, "photos");
        this.photos = photos;
        PhotoItem photoItem = (PhotoItem) C4423q.l0(photos);
        this.first = photoItem;
        long time = C5737p.j(photoItem.getShootingDateTime()).getTime();
        this.headerId = time;
        this.subHeaderId = (time + photoItem.getFacilityName()).hashCode();
        this.shootingDate = photoItem.getShootingDateTime();
        this.expirationDate = photoItem.getExpirationDate();
        this.photoSpot = photoItem.getFacilityName();
        this.photoSpotImage = photoItem.getFacilityThumbnailUrl();
        this.photoSpotType = photoItem.getFacilityType();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getHeaderId() {
        return this.headerId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPhotoSpot() {
        return this.photoSpot;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPhotoSpotImage() {
        return this.photoSpotImage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final N getPhotoSpotType() {
        return this.photoSpotType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PurchasePhotoListGroup) && C4448t.a(this.photos, ((PurchasePhotoListGroup) other).photos);
    }

    public final List<PhotoItem> f() {
        return this.photos;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getShootingDate() {
        return this.shootingDate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getSubHeaderId() {
        return this.subHeaderId;
    }

    public int hashCode() {
        return this.photos.hashCode();
    }

    public String toString() {
        return "PurchasePhotoListGroup(photos=" + this.photos + ")";
    }
}
