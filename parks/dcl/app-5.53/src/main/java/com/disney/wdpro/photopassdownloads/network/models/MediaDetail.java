package com.disney.wdpro.photopassdownloads.network.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: MediaDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/network/models/MediaDetail;", "", "", "mediaID", "Ljava/lang/String;", "getMediaID", "()Ljava/lang/String;", "mediaName", "getMediaName", "mediaURL", "getMediaURL", "mimeType", "getMimeType", "", "size", "J", "getSize", "()J", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class MediaDetail {

    @SerializedName("mediaID")
    private final String mediaID;

    @SerializedName("mediaName")
    private final String mediaName;

    @SerializedName("mediaURL")
    private final String mediaURL;

    @SerializedName("mimeType")
    private final String mimeType;

    @SerializedName("size")
    private final long size;

    public final String getMediaID() {
        return this.mediaID;
    }

    public final String getMediaName() {
        return this.mediaName;
    }

    public final String getMediaURL() {
        return this.mediaURL;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final long getSize() {
        return this.size;
    }
}
