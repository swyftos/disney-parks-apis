package co.ujet.android.smartaction.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0013\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lco/ujet/android/smartaction/domain/MediaMetadata;", "", "<init>", "()V", "", JingleFileTransferChild.ELEM_SIZE, "Ljava/lang/Integer;", "getSize", "()Ljava/lang/Integer;", "setSize", "(Ljava/lang/Integer;)V", "", "thumbnail", "Ljava/lang/String;", "getThumbnail", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", JingleFileTransferChild.ELEMENT, "a", "", "fromCamera", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MediaMetadata {

    @SerializedName(JingleFileTransferChild.ELEMENT)
    private String file;

    @SerializedName("fromCamera")
    private Boolean fromCamera;

    @SerializedName(JingleFileTransferChild.ELEM_SIZE)
    private Integer size;

    @SerializedName("thumbnail")
    private String thumbnail;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getFromCamera() {
        return this.fromCamera;
    }

    public final void a(String str) {
        this.file = str;
    }

    public final void b(String str) {
        this.thumbnail = str;
    }

    public final void a(Boolean bool) {
        this.fromCamera = bool;
    }
}
