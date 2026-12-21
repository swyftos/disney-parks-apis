package co.ujet.android.commons.domain;

import android.os.Parcel;
import android.os.Parcelable;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaFile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 32\u00020\u0001:\u0003345B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010-\u001a\u00020\u0016H\u0016J\b\u0010.\u001a\u0004\u0018\u00010\"J\u0010\u0010/\u001a\u0002002\b\u0010!\u001a\u0004\u0018\u00010\"J\u0018\u00101\u001a\u0002002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0016H\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR&\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00168\u0006@BX\u0087\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0014\u0010!\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R$\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR$\u0010%\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR$\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u0013\u001a\u0004\u0018\u00010'8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R$\u0010+\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\t¨\u00066"}, d2 = {"Lco/ujet/android/commons/domain/MediaFile;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "cacheFilePath", "", "getCacheFilePath", "()Ljava/lang/String;", "setCacheFilePath", "(Ljava/lang/String;)V", "duration", "getDuration", "setDuration", "file", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "<set-?>", "filename", "getFilename", "", "localId", "getLocalId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "mediaId", "getMediaId", "setMediaId", "(Ljava/lang/Integer;)V", "originalFilename", "getOriginalFilename", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lco/ujet/android/commons/domain/MediaFile$Status;", "thumbnailFilename", "getThumbnailFilename", "thumbnailUrl", "getThumbnailUrl", "Lco/ujet/android/commons/domain/MediaFile$Type;", "type", "getType", "()Lco/ujet/android/commons/domain/MediaFile$Type;", "url", "getUrl", "describeContents", "getStatus", "setStatus", "", "writeToParcel", "flags", "Companion", "Status", "Type", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MediaFile implements Parcelable {

    @SerializedName("cache_file_path")
    private String cacheFilePath;

    @SerializedName("duration")
    private String duration;

    @SerializedName("filename")
    private String filename;

    @SerializedName("local_id")
    private Integer localId;

    @SerializedName("media_id")
    private Integer mediaId;

    @SerializedName("original_filename")
    private String originalFilename;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private Status status;

    @SerializedName("thumbnail_filename")
    private String thumbnailFilename;

    @SerializedName("thumbnail_url")
    private String thumbnailUrl;

    @SerializedName("type")
    private Type type;

    @SerializedName("url")
    private String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final Parcelable.Creator<MediaFile> CREATOR = new Parcelable.Creator<MediaFile>() { // from class: co.ujet.android.commons.domain.MediaFile$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaFile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MediaFile(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaFile[] newArray(int size) {
            return new MediaFile[size];
        }
    };

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lco/ujet/android/commons/domain/MediaFile$Status;", "", "(Ljava/lang/String;I)V", "Selected", "Pending", "Uploading", "Uploaded", "Failed", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Status {
        Selected,
        Pending,
        Uploading,
        Uploaded,
        Failed
    }

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/commons/domain/MediaFile$Type;", "", "(Ljava/lang/String;I)V", "Photo", "Video", "Screenshot", "Audio", "Doc", "Excel", "PDF", "PPT", "TXT", "CSV", "Generic", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Type {
        Photo,
        Video,
        Screenshot,
        Audio,
        Doc,
        Excel,
        PDF,
        PPT,
        TXT,
        CSV,
        Generic
    }

    @JvmStatic
    public static final MediaFile create(int i, Type type, Status status, String str, String str2, String str3) {
        return INSTANCE.create(i, type, status, str, str2, str3);
    }

    @JvmStatic
    public static final MediaFile createRemote(int i, Type type, Status status, String str, String str2) {
        return INSTANCE.createRemote(i, type, status, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaFile() {
    }

    public final Type getType() {
        return this.type;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final String getOriginalFilename() {
        return this.originalFilename;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getThumbnailFilename() {
        return this.thumbnailFilename;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final Integer getMediaId() {
        return this.mediaId;
    }

    public final void setMediaId(Integer num) {
        this.mediaId = num;
    }

    public final Integer getLocalId() {
        return this.localId;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final String getCacheFilePath() {
        return this.cacheFilePath;
    }

    public final void setCacheFilePath(String str) {
        this.cacheFilePath = str;
    }

    public final File getFile() {
        String str = this.filename;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (file.isFile()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaFile(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.filename = parcel.readString();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        this.mediaId = value instanceof Integer ? (Integer) value : null;
        this.duration = parcel.readString();
    }

    public final Status getStatus() {
        return this.status;
    }

    public final void setStatus(Status status) {
        this.status = status;
    }

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007J6\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0007R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lco/ujet/android/commons/domain/MediaFile$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lco/ujet/android/commons/domain/MediaFile;", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "localId", "", "type", "Lco/ujet/android/commons/domain/MediaFile$Type;", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lco/ujet/android/commons/domain/MediaFile$Status;", "filename", "", "originalFilename", "thumbnailFilename", "createRemote", "url", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final MediaFile create(int localId, Type type, Status status, String filename, String originalFilename, String thumbnailFilename) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            Intrinsics.checkNotNullParameter(filename, "filename");
            MediaFile mediaFile = new MediaFile();
            mediaFile.localId = Integer.valueOf(localId);
            mediaFile.type = type;
            mediaFile.status = status;
            mediaFile.filename = filename;
            mediaFile.originalFilename = originalFilename;
            mediaFile.thumbnailFilename = thumbnailFilename;
            return mediaFile;
        }

        public static /* synthetic */ MediaFile createRemote$default(Companion companion, int i, Type type, Status status, String str, String str2, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                str2 = null;
            }
            return companion.createRemote(i, type, status, str, str2);
        }

        @JvmStatic
        public final MediaFile createRemote(int localId, Type type, Status status, String filename, String url) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            MediaFile mediaFile = new MediaFile();
            mediaFile.localId = Integer.valueOf(localId);
            mediaFile.type = type;
            mediaFile.status = status;
            mediaFile.filename = filename;
            mediaFile.url = url;
            return mediaFile;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.filename);
        parcel.writeValue(this.mediaId);
        parcel.writeString(this.duration);
    }
}
