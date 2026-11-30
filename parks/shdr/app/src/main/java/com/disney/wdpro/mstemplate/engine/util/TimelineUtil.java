package com.disney.wdpro.mstemplate.engine.util;

import android.graphics.Point;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoResolution;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/TimelineUtil;", "", "<init>", "()V", "alignedResolution", "", "resolution", "Lcom/meicam/sdk/NvsVideoResolution;", "alignedData", "", "data", "num", "getVideoEditResolutionByClip", "path", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TimelineUtil {
    public static final TimelineUtil INSTANCE = new TimelineUtil();

    private TimelineUtil() {
    }

    private final int alignedData(int data, int num) {
        return data - (data % num);
    }

    public static final void alignedResolution(NvsVideoResolution resolution) {
        if (resolution == null) {
            return;
        }
        TimelineUtil timelineUtil = INSTANCE;
        resolution.imageWidth = timelineUtil.alignedData(resolution.imageWidth, 4);
        resolution.imageHeight = timelineUtil.alignedData(resolution.imageHeight, 2);
    }

    public static final NvsVideoResolution getVideoEditResolutionByClip(String path) {
        int i;
        int i2;
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        NvsAVFileInfo aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(path);
        if (aVFileInfo != null) {
            NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
            int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
            i = videoStreamDimension.width;
            i2 = videoStreamDimension.height;
            if (videoStreamRotation == 1 || videoStreamRotation == 3) {
                i2 = i;
                i = i2;
            }
        } else {
            i = 720;
            i2 = 1080;
        }
        float f = (i * 1.0f) / i2;
        Point point = new Point();
        if (f > 1.0f) {
            point.y = 1080;
            point.x = (int) (1080 * f);
        } else {
            point.x = 1080;
            point.y = (int) ((1080 * 1.0f) / f);
        }
        TimelineUtil timelineUtil = INSTANCE;
        nvsVideoResolution.imageWidth = timelineUtil.alignedData(point.x, 4);
        nvsVideoResolution.imageHeight = timelineUtil.alignedData(point.y, 2);
        return nvsVideoResolution;
    }
}
