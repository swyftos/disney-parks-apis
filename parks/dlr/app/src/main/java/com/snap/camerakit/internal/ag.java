package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/snap/camerakit/internal/ag;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "url", "checksum", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
final /* data */ class ag {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @ip0("url")
    private final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @ip0("checksum")
    private final String checksum;

    public ag(String str, String str2) {
        this.url = str;
        this.checksum = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChecksum() {
        return this.checksum;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag)) {
            return false;
        }
        ag agVar = (ag) obj;
        return vc0.f(this.url, agVar.url) && vc0.f(this.checksum, agVar.checksum);
    }

    public final int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checksum;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceDependentAsset(url=");
        sb.append(this.url);
        sb.append(", checksum=");
        return vd5.a(sb, this.checksum, ')');
    }
}
