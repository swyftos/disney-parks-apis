package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MediaObject.java */
/* JADX INFO: loaded from: classes2.dex */
class QoEInfo {
    private static final String LOG_TAG = "QoEInfo";
    private final double bitrate;
    private final double droppedFrames;
    private final double fps;
    private final double startupTime;

    private QoEInfo(double d, double d2, double d3, double d4) {
        this.bitrate = d;
        this.droppedFrames = d2;
        this.fps = d3;
        this.startupTime = d4;
    }

    public double getBitrate() {
        return this.bitrate;
    }

    public double getDroppedFrames() {
        return this.droppedFrames;
    }

    public double getFPS() {
        return this.fps;
    }

    public double getStartupTime() {
        return this.startupTime;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QoEInfo)) {
            return false;
        }
        QoEInfo qoEInfo = (QoEInfo) obj;
        return this.bitrate == qoEInfo.bitrate && this.droppedFrames == qoEInfo.droppedFrames && this.fps == qoEInfo.fps && this.startupTime == qoEInfo.startupTime;
    }

    public HashMap<String, Object> toObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("qoe.bitrate", Double.valueOf(this.bitrate));
        map.put("qoe.droppedframes", Double.valueOf(this.droppedFrames));
        map.put("qoe.fps", Double.valueOf(this.fps));
        map.put("qoe.startuptime", Double.valueOf(this.startupTime));
        return map;
    }

    public String toString() {
        return "{ class: \"QoEInfo\", bitrate: " + this.bitrate + " droppedFrames: " + this.droppedFrames + " fps: " + this.fps + " startupTime: " + this.startupTime + "}";
    }

    public static QoEInfo create(double d, double d2, double d3, double d4) {
        if (d < FolioConstants.AMOUNT_ZERO) {
            Log.debug("Media", LOG_TAG, "create - Error creating QoEInfo, bitrate must not be less than zero", new Object[0]);
            return null;
        }
        if (d2 < FolioConstants.AMOUNT_ZERO) {
            Log.debug("Media", LOG_TAG, "create - Error creating QoEInfo, dropped frames must not be less than zero", new Object[0]);
            return null;
        }
        if (d3 < FolioConstants.AMOUNT_ZERO) {
            Log.debug("Media", LOG_TAG, "create - Error creating QoEInfo, fps must not be less than zero", new Object[0]);
            return null;
        }
        if (d4 < FolioConstants.AMOUNT_ZERO) {
            Log.debug("Media", LOG_TAG, "create - Error creating QoEInfo, startup time must not be less than zero", new Object[0]);
            return null;
        }
        return new QoEInfo(d, d2, d3, d4);
    }

    public static QoEInfo fromObjectMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return create(DataReader.optDouble(map, "qoe.bitrate", -1.0d), DataReader.optDouble(map, "qoe.droppedframes", -1.0d), DataReader.optDouble(map, "qoe.fps", -1.0d), DataReader.optDouble(map, "qoe.startuptime", -1.0d));
    }
}
