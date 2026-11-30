package com.disney.wdpro.mstemplate.service.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipCheckResponse;", "", "code", "", "success", "", "data", "", "<init>", "(IZLjava/lang/String;)V", "getCode", "()I", "getSuccess", "()Z", "getData", "()Ljava/lang/String;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoTemplateClipCheckResponse {
    private final int code;
    private final String data;
    private final boolean success;

    public VideoTemplateClipCheckResponse(int i, boolean z, String str) {
        this.code = i;
        this.success = z;
        this.data = str;
    }

    public static /* synthetic */ VideoTemplateClipCheckResponse copy$default(VideoTemplateClipCheckResponse videoTemplateClipCheckResponse, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = videoTemplateClipCheckResponse.code;
        }
        if ((i2 & 2) != 0) {
            z = videoTemplateClipCheckResponse.success;
        }
        if ((i2 & 4) != 0) {
            str = videoTemplateClipCheckResponse.data;
        }
        return videoTemplateClipCheckResponse.copy(i, z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getData() {
        return this.data;
    }

    public final VideoTemplateClipCheckResponse copy(int code, boolean success, String data) {
        return new VideoTemplateClipCheckResponse(code, success, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoTemplateClipCheckResponse)) {
            return false;
        }
        VideoTemplateClipCheckResponse videoTemplateClipCheckResponse = (VideoTemplateClipCheckResponse) other;
        return this.code == videoTemplateClipCheckResponse.code && this.success == videoTemplateClipCheckResponse.success && Intrinsics.areEqual(this.data, videoTemplateClipCheckResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getData() {
        return this.data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.code) * 31) + Boolean.hashCode(this.success)) * 31;
        String str = this.data;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "VideoTemplateClipCheckResponse(code=" + this.code + ", success=" + this.success + ", data=" + this.data + ")";
    }
}
