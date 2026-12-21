package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lco/ujet/android/api/request/PostUploadRequest;", "", "<init>", "()V", "Lco/ujet/android/api/request/PostUploadRequest$Data;", "video", "Lco/ujet/android/api/request/PostUploadRequest$Data;", "Ljava/util/ArrayList;", "photo", "Ljava/util/ArrayList;", "", "multiple", "Ljava/lang/Boolean;", "", "photoType", "Ljava/lang/String;", "", "smartActionId", "Ljava/lang/Integer;", "Companion", "Data", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PostUploadRequest {

    @SerializedName("multiple")
    private Boolean multiple;

    @SerializedName("photo")
    private ArrayList<Data> photo;

    @SerializedName("photo_type")
    private String photoType;

    @SerializedName("smart_action_id")
    private Integer smartActionId;

    @SerializedName("video")
    private Data video;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/api/request/PostUploadRequest$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lco/ujet/android/api/request/PostUploadRequest$Data;", "", "<init>", "()V", "", "path", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "photoType", "getPhotoType", "b", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Data {

        @SerializedName("s3_path")
        private String path;

        @SerializedName("photo_type")
        private String photoType;

        public final void a(String str) {
            this.path = str;
        }

        public final void b(String str) {
            this.photoType = str;
        }
    }
}
