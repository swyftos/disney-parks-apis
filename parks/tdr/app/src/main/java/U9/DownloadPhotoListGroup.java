package U9;

import S9.PhotoItem;
import U7.C1940p;
import java.util.Date;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: U9.c, reason: from toString */
/* JADX INFO: compiled from: DownloadPhotoListGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010 \u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u0015\u0010\u001fR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u0011\u0010\u001f¨\u0006#"}, d2 = {"LU9/c;", "", "", "LS9/M;", "photos", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "LS9/M;", "first", "", "c", "J", "()J", "headerId", "Ljava/util/Date;", "Ljava/util/Date;", "()Ljava/util/Date;", "downloadOrderDate", "e", "downloadExpirationDate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class DownloadPhotoListGroup {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List<PhotoItem> photos;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PhotoItem first;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long headerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Date downloadOrderDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Date downloadExpirationDate;

    public DownloadPhotoListGroup(List<PhotoItem> photos) {
        Date dateJ;
        C1346t.f(photos, "photos");
        this.photos = photos;
        PhotoItem photoItem = (PhotoItem) C1321q.l0(photos);
        this.first = photoItem;
        Date downloadOrderDateTime = photoItem.getDownloadOrderDateTime();
        this.headerId = (downloadOrderDateTime == null || (dateJ = C1940p.j(downloadOrderDateTime)) == null) ? Long.MAX_VALUE : dateJ.getTime();
        this.downloadOrderDate = photoItem.getDownloadOrderDateTime();
        this.downloadExpirationDate = photoItem.getDownloadExpirationDate();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getDownloadExpirationDate() {
        return this.downloadExpirationDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getDownloadOrderDate() {
        return this.downloadOrderDate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getHeaderId() {
        return this.headerId;
    }

    public final List<PhotoItem> d() {
        return this.photos;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DownloadPhotoListGroup) && C1346t.a(this.photos, ((DownloadPhotoListGroup) other).photos);
    }

    public int hashCode() {
        return this.photos.hashCode();
    }

    public String toString() {
        return "DownloadPhotoListGroup(photos=" + this.photos + ")";
    }
}
