package com.disney.wdpro.photopassdownloads.network.models;

import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDownloadItem", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;", "Lcom/disney/wdpro/photopassdownloads/network/models/MediaDetail;", "photopass-downloads_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MediaDetailKt {
    public static final MediaDownloadInfo toDownloadItem(MediaDetail mediaDetail) {
        Intrinsics.checkNotNullParameter(mediaDetail, "<this>");
        return new MediaDownloadInfo(mediaDetail.getMediaID(), mediaDetail.getMediaName(), mediaDetail.getMediaURL(), mediaDetail.getMimeType(), mediaDetail.getSize(), null, 0, 96, null);
    }
}
