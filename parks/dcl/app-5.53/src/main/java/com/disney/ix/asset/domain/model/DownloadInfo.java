package com.disney.ix.asset.domain.model;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/ix/asset/domain/model/DownloadInfo;", "", "", Constants.BRAZE_WEBVIEW_URL_EXTRA, "digest", "Ljava/io/File;", "destination", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getDigest", "Ljava/io/File;", "getDestination", "()Ljava/io/File;", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DownloadInfo {
    private final File destination;
    private final String digest;
    private final String url;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadInfo)) {
            return false;
        }
        DownloadInfo downloadInfo = (DownloadInfo) other;
        return Intrinsics.areEqual(this.url, downloadInfo.url) && Intrinsics.areEqual(this.digest, downloadInfo.digest) && Intrinsics.areEqual(this.destination, downloadInfo.destination);
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.digest.hashCode()) * 31) + this.destination.hashCode();
    }

    public String toString() {
        return "DownloadInfo(url=" + this.url + ", digest=" + this.digest + ", destination=" + this.destination + ")";
    }

    public DownloadInfo(String str, String str2, File file) {
        Intrinsics.checkNotNullParameter(str, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        Intrinsics.checkNotNullParameter(str2, "digest");
        Intrinsics.checkNotNullParameter(file, "destination");
        this.url = str;
        this.digest = str2;
        this.destination = file;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getDigest() {
        return this.digest;
    }

    public final File getDestination() {
        return this.destination;
    }
}
