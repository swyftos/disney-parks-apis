package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.P0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoGetKeyResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;", "Lio/realm/c0;", "", "photokeyNumber", "photokeyQrImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setPhotokeyNumber", "(Ljava/lang/String;)V", "b", "an", "setPhotokeyQrImageUrl", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoGetKeyResponse extends AbstractC1490c0 implements P0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("photokeyNumber")
    private String photokeyNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("photokeyQrImageUrl")
    private String photokeyQrImageUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGetKeyResponse() {
        String str = null;
        this(str, str, 3, str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Wk(String str) {
        this.photokeyNumber = str;
    }

    public String Zm() {
        return getPhotokeyNumber();
    }

    public String an() {
        return getPhotokeyQrImageUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoGetKeyResponse)) {
            return false;
        }
        PhotoGetKeyResponse photoGetKeyResponse = (PhotoGetKeyResponse) other;
        return t.a(Zm(), photoGetKeyResponse.Zm()) && t.a(an(), photoGetKeyResponse.an());
    }

    public int hashCode() {
        return (Zm().hashCode() * 31) + an().hashCode();
    }

    /* JADX INFO: renamed from: lj, reason: from getter */
    public String getPhotokeyQrImageUrl() {
        return this.photokeyQrImageUrl;
    }

    /* JADX INFO: renamed from: rg, reason: from getter */
    public String getPhotokeyNumber() {
        return this.photokeyNumber;
    }

    public String toString() {
        return "PhotoGetKeyResponse(photokeyNumber=" + Zm() + ", photokeyQrImageUrl=" + an() + ")";
    }

    public void wf(String str) {
        this.photokeyQrImageUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoGetKeyResponse(String str, String str2, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoGetKeyResponse(String str, String str2) {
        t.f(str, "photokeyNumber");
        t.f(str2, "photokeyQrImageUrl");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Wk(str);
        wf(str2);
    }
}
