package co.ujet.android.commons.domain;

import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Document.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÂ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u001b"}, d2 = {"Lco/ujet/android/commons/domain/Document;", "", "()V", MessagingConstants.ContentCard.UIKeys.TEXT, "", "fileName", "type", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getType", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getFileName", "getFileType", "Lco/ujet/android/commons/domain/MediaFile$Type;", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Document {

    @SerializedName("file_name")
    private final String fileName;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.TEXT)
    private final String text;

    @SerializedName("type")
    private final String type;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getFileName() {
        return this.fileName;
    }

    public static /* synthetic */ Document copy$default(Document document, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = document.text;
        }
        if ((i & 2) != 0) {
            str2 = document.fileName;
        }
        if ((i & 4) != 0) {
            str3 = document.type;
        }
        if ((i & 8) != 0) {
            str4 = document.url;
        }
        return document.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final Document copy(String text, String fileName, String type, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Document(text, fileName, type, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Document)) {
            return false;
        }
        Document document = (Document) other;
        return Intrinsics.areEqual(this.text, document.text) && Intrinsics.areEqual(this.fileName, document.fileName) && Intrinsics.areEqual(this.type, document.type) && Intrinsics.areEqual(this.url, document.url);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fileName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "Document(text=" + this.text + ", fileName=" + this.fileName + ", type=" + this.type + ", url=" + this.url + ")";
    }

    public Document(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str4, "url");
        this.text = str;
        this.fileName = str2;
        this.type = str3;
        this.url = str4;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public Document() {
        this(null, null, null, "");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if (r2.equals("pptx") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r2.equals("docx") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r2.equals("xls") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        return co.ujet.android.commons.domain.MediaFile.Type.Excel;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (r2.equals("ppt") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        return co.ujet.android.commons.domain.MediaFile.Type.PPT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r2.equals("doc") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        return co.ujet.android.commons.domain.MediaFile.Type.Doc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        if (r2.equals("xlsx") == false) goto L38;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MediaFile.Type getFileType() {
        String str = this.type;
        if (str != null) {
            try {
                return MediaFile.Type.valueOf(str);
            } catch (IllegalArgumentException unused) {
                return MediaFile.Type.Generic;
            }
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.url);
        Intrinsics.checkNotNullExpressionValue(fileExtensionFromUrl, "getFileExtensionFromUrl(url)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = fileExtensionFromUrl.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        switch (lowerCase.hashCode()) {
            case 99640:
                break;
            case 108272:
                if (lowerCase.equals("mp3")) {
                    return MediaFile.Type.Audio;
                }
                return MediaFile.Type.Generic;
            case 110834:
                if (lowerCase.equals("pdf")) {
                    return MediaFile.Type.PDF;
                }
                return MediaFile.Type.Generic;
            case 111220:
                break;
            case 118783:
                break;
            case 3088960:
                break;
            case 3447940:
                break;
            case 3682393:
                break;
            default:
                return MediaFile.Type.Generic;
        }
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
