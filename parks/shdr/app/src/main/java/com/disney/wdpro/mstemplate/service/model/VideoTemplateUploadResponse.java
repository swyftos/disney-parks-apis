package com.disney.wdpro.mstemplate.service.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateUploadResponse;", "", "code", "", "success", "", "<init>", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoTemplateUploadResponse {
    private final String code;
    private final boolean success;

    public VideoTemplateUploadResponse(String code, boolean z) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.success = z;
    }

    public static /* synthetic */ VideoTemplateUploadResponse copy$default(VideoTemplateUploadResponse videoTemplateUploadResponse, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoTemplateUploadResponse.code;
        }
        if ((i & 2) != 0) {
            z = videoTemplateUploadResponse.success;
        }
        return videoTemplateUploadResponse.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final VideoTemplateUploadResponse copy(String code, boolean success) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new VideoTemplateUploadResponse(code, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoTemplateUploadResponse)) {
            return false;
        }
        VideoTemplateUploadResponse videoTemplateUploadResponse = (VideoTemplateUploadResponse) other;
        return Intrinsics.areEqual(this.code, videoTemplateUploadResponse.code) && this.success == videoTemplateUploadResponse.success;
    }

    public final String getCode() {
        return this.code;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + Boolean.hashCode(this.success);
    }

    public String toString() {
        return "VideoTemplateUploadResponse(code=" + this.code + ", success=" + this.success + ")";
    }
}
