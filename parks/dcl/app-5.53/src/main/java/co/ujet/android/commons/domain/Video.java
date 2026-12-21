package co.ujet.android.commons.domain;

import android.webkit.URLUtil;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Video.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÂ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0012\u001a\u00020\u0004J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lco/ujet/android/commons/domain/Video;", "", "()V", MessagingConstants.ContentCard.UIKeys.TEXT, "", "fileName", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "getFileName", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Video {

    @SerializedName("file_name")
    private final String fileName;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
    private final String text;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getFileName() {
        return this.fileName;
    }

    public static /* synthetic */ Video copy$default(Video video, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = video.text;
        }
        if ((i & 2) != 0) {
            str2 = video.fileName;
        }
        if ((i & 4) != 0) {
            str3 = video.url;
        }
        return video.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final Video copy(String text, String fileName, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Video(text, fileName, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Video)) {
            return false;
        }
        Video video = (Video) other;
        return Intrinsics.areEqual(this.text, video.text) && Intrinsics.areEqual(this.fileName, video.fileName) && Intrinsics.areEqual(this.url, video.url);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fileName;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "Video(text=" + this.text + ", fileName=" + this.fileName + ", url=" + this.url + ")";
    }

    public Video(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str3, "url");
        this.text = str;
        this.fileName = str2;
        this.url = str3;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public Video() {
        this(null, null, "");
    }

    public final String getFileName() {
        String str = this.fileName;
        if (str != null) {
            return str;
        }
        String strGuessFileName = URLUtil.guessFileName(this.url, null, null);
        Intrinsics.checkNotNullExpressionValue(strGuessFileName, "guessFileName(url, null, null)");
        return strGuessFileName;
    }
}
