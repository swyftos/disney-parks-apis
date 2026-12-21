package com.disney.ix.asset.domain.model;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetFile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/ix/asset/domain/model/AssetFile;", "", "", "fileName", "fileSha256", Constants.BRAZE_WEBVIEW_URL_EXTRA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFileName", "getFileSha256", "getUrl", "assets_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AssetFile {
    private final String fileName;
    private final String fileSha256;
    private final String url;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetFile)) {
            return false;
        }
        AssetFile assetFile = (AssetFile) other;
        return Intrinsics.areEqual(this.fileName, assetFile.fileName) && Intrinsics.areEqual(this.fileSha256, assetFile.fileSha256) && Intrinsics.areEqual(this.url, assetFile.url);
    }

    public int hashCode() {
        return (((this.fileName.hashCode() * 31) + this.fileSha256.hashCode()) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "AssetFile(fileName=" + this.fileName + ", fileSha256=" + this.fileSha256 + ", url=" + this.url + ")";
    }

    public AssetFile(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(str2, "fileSha256");
        Intrinsics.checkNotNullParameter(str3, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        this.fileName = str;
        this.fileSha256 = str2;
        this.url = str3;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFileSha256() {
        return this.fileSha256;
    }

    public final String getUrl() {
        return this.url;
    }
}
