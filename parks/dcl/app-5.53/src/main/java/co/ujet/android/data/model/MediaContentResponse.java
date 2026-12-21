package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/data/model/MediaContentResponse;", "", "", "fileName", "Ljava/io/File;", "cacheFile", "<init>", "(Ljava/lang/String;Ljava/io/File;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/io/File;", "a", "()Ljava/io/File;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class MediaContentResponse {

    @SerializedName("cache_file")
    private final File cacheFile;

    @SerializedName("file_name")
    private final String fileName;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaContentResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final File getCacheFile() {
        return this.cacheFile;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaContentResponse)) {
            return false;
        }
        MediaContentResponse mediaContentResponse = (MediaContentResponse) obj;
        return Intrinsics.areEqual(this.fileName, mediaContentResponse.fileName) && Intrinsics.areEqual(this.cacheFile, mediaContentResponse.cacheFile);
    }

    public final int hashCode() {
        String str = this.fileName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        File file = this.cacheFile;
        return iHashCode + (file != null ? file.hashCode() : 0);
    }

    public final String toString() {
        return "MediaContentResponse(fileName=" + this.fileName + ", cacheFile=" + this.cacheFile + ")";
    }

    public MediaContentResponse(String str, File file) {
        this.fileName = str;
        this.cacheFile = file;
    }

    public /* synthetic */ MediaContentResponse(String str, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : file);
    }
}
