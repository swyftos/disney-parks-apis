package com.disney.wdpro.mstemplate.engine.util;

import android.os.Build;
import com.disney.wdpro.mstemplate.bean.CommonData;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/WhiteList;", "", "<init>", "()V", "isNeedSetMaxIconReaderWhiteList", "", "isCovert4KFileWhiteList", "path", "", "isInTimelineWhiteList", "isHDR", "checkVideoAssetIs4K", "avFileInfo", "Lcom/meicam/sdk/NvsAVFileInfo;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WhiteList {
    public static final WhiteList INSTANCE = new WhiteList();

    private WhiteList() {
    }

    public static final boolean isCovert4KFileWhiteList(String path) {
        return INSTANCE.checkVideoAssetIs4K(path);
    }

    public final boolean checkVideoAssetIs4K(NvsAVFileInfo avFileInfo) {
        NvsSize videoStreamDimension;
        if (avFileInfo == null || avFileInfo.getAVFileType() != 0 || (videoStreamDimension = avFileInfo.getVideoStreamDimension(0)) == null) {
            return false;
        }
        int i = videoStreamDimension.height;
        int i2 = videoStreamDimension.width;
        if (i >= i2) {
            return i2 >= 2160;
        }
        return i >= 2160;
    }

    public final boolean checkVideoAssetIs4K(String path) {
        NvsAVFileInfo aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(path);
        if (aVFileInfo == null) {
            return false;
        }
        return checkVideoAssetIs4K(aVFileInfo);
    }

    public final boolean isHDR(String path) {
        NvsAVFileInfo aVFileInfo;
        Intrinsics.checkNotNullParameter(path, "path");
        NvsStreamingContext nvsStreamingContext = NvsStreamingContext.getInstance();
        return (nvsStreamingContext == null || (aVFileInfo = nvsStreamingContext.getAVFileInfo(path, 1)) == null || aVFileInfo.getVideoStreamColorTranfer(0) == 0) ? false : true;
    }

    public final boolean isInTimelineWhiteList(String path) {
        if (path == null || StringsKt.isBlank(path)) {
            return false;
        }
        if (CommonData.SUPPORT_HDR) {
            return true;
        }
        return !isHDR(path);
    }

    public final boolean isNeedSetMaxIconReaderWhiteList() {
        return Intrinsics.areEqual("MIX 2S", Build.MODEL);
    }
}
