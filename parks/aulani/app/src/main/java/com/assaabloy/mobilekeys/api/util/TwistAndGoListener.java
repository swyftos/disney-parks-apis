package com.assaabloy.mobilekeys.api.util;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class TwistAndGoListener implements SensorEventListener {
    private static final int GESTURE_MAX_DURATION = 750;
    private static final int IDEAL_SCAN_INTERVAL = 200;
    private static final Logger LOGGER = LoggerFactory.getLogger(TwistAndGoListener.class);
    private static final int OPENING_STATE_READY = 1;
    private static final int OPENING_STATE_STARTED = 2;
    private static final int OPENING_STATE_UNKNOWN = 0;
    private static final int SIGNIFICANT_ROTATION_THRESHOLD = 5;
    private boolean listeningForMotions;
    private int openingState;
    private final SensorManager sensorManager;
    private boolean significantRotationPositive;
    private long significantRotationTimestamp;
    private final TwistAndGoListenerCallback twistAndGoListenerCallback;
    private float x = 0.0f;
    private float y = 0.0f;
    private float z = 0.0f;
    private long lastEventTimestamp = 0;

    private enum OrientationConstants {
        GRAVITY(0.0f, 20, 60, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED, 145, 750),
        ACCELEROMETER(0.8f, 30, 40, 130, 145, 750);

        private final float alpha;
        private final int landscapeMax;
        private final int landscapeMin;
        private final int portrait;
        private final long timeThreshold;
        private final int upsideDown;

        OrientationConstants(float f, int i, int i2, int i3, int i4, long j) {
            this.alpha = f;
            this.portrait = i;
            this.landscapeMin = i2;
            this.landscapeMax = i3;
            this.upsideDown = i4;
            this.timeThreshold = j;
        }
    }

    public TwistAndGoListener(TwistAndGoListenerCallback twistAndGoListenerCallback, Context context) {
        this.twistAndGoListenerCallback = twistAndGoListenerCallback;
        this.sensorManager = (SensorManager) context.getSystemService("sensor");
    }

    private long eventTimeDifferenceMillis(long j, long j2) {
        return TimeUnit.MILLISECONDS.convert(j - j2, TimeUnit.NANOSECONDS);
    }

    private void handleZAxisRotation(SensorEvent sensorEvent) {
        if (eventTimeDifferenceMillis(sensorEvent.timestamp, this.lastEventTimestamp) < 132) {
            return;
        }
        this.lastEventTimestamp = sensorEvent.timestamp;
        if (Math.abs(sensorEvent.values[2]) > 5.0f) {
            long jEventTimeDifferenceMillis = eventTimeDifferenceMillis(sensorEvent.timestamp, this.significantRotationTimestamp);
            boolean zRotationDirectionPositive = rotationDirectionPositive(sensorEvent.values[2]);
            Long lValueOf = Long.valueOf(jEventTimeDifferenceMillis);
            Object obj = zRotationDirectionPositive ? "positive" : "negative";
            boolean z = this.significantRotationPositive;
            new Object[]{lValueOf, obj, z ? "positive" : "negative"};
            if (jEventTimeDifferenceMillis <= 0 || jEventTimeDifferenceMillis >= 750 || z == zRotationDirectionPositive) {
                this.significantRotationTimestamp = sensorEvent.timestamp;
                this.significantRotationPositive = zRotationDirectionPositive;
            } else {
                this.twistAndGoListenerCallback.onTwistAndGoDetected();
                this.significantRotationPositive = zRotationDirectionPositive;
                this.significantRotationTimestamp = 0L;
            }
        }
    }

    private boolean rotationDirectionPositive(float f) {
        return f > 0.0f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        Integer.valueOf(i);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        OrientationConstants orientationConstants;
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            orientationConstants = OrientationConstants.ACCELEROMETER;
        } else if (type == 4) {
            handleZAxisRotation(sensorEvent);
            return;
        } else if (type != 9) {
            return;
        } else {
            orientationConstants = OrientationConstants.GRAVITY;
        }
        onSensorChangedAcc(sensorEvent, orientationConstants);
    }

    public void onSensorChangedAcc(SensorEvent sensorEvent, OrientationConstants orientationConstants) {
        float f = orientationConstants.alpha;
        float f2 = this.x * f;
        float f3 = 1.0f - f;
        float[] fArr = sensorEvent.values;
        float f4 = (fArr[0] * f3) + f2;
        this.x = f4;
        float f5 = (fArr[1] * f3) + (this.y * f);
        this.y = f5;
        float f6 = (f3 * fArr[2]) + (f * this.z);
        this.z = f6;
        float fSqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5) + (f4 * f4));
        this.x /= fSqrt;
        this.y /= fSqrt;
        float f7 = this.z / fSqrt;
        this.z = f7;
        int iRound = (int) Math.round(Math.toDegrees(Math.acos(f7)));
        if (iRound < 45 || iRound > 135) {
            this.openingState = 0;
            return;
        }
        long jEventTimeDifferenceMillis = eventTimeDifferenceMillis(sensorEvent.timestamp, this.significantRotationTimestamp);
        int iAbs = (int) Math.abs(Math.round(Math.toDegrees(Math.atan2(this.x, this.y))));
        if (iAbs < orientationConstants.portrait) {
            if (this.openingState == 2 && jEventTimeDifferenceMillis < orientationConstants.timeThreshold) {
                this.twistAndGoListenerCallback.onTwistAndGoDetected();
            }
            this.significantRotationTimestamp = sensorEvent.timestamp;
            this.openingState = 1;
            return;
        }
        if (iAbs <= orientationConstants.landscapeMin || iAbs >= orientationConstants.landscapeMax) {
            if (iAbs > orientationConstants.upsideDown) {
                this.openingState = 0;
            }
        } else {
            if (this.openingState != 1) {
                return;
            }
            if (jEventTimeDifferenceMillis >= orientationConstants.timeThreshold) {
                this.openingState = 0;
            } else {
                this.openingState = 2;
                this.significantRotationTimestamp = sensorEvent.timestamp;
            }
        }
    }

    public synchronized void registerListener() {
        if (!this.listeningForMotions) {
            Sensor defaultSensor = this.sensorManager.getDefaultSensor(4);
            if (defaultSensor == null) {
                defaultSensor = this.sensorManager.getDefaultSensor(1);
            }
            if (defaultSensor == null) {
                defaultSensor = this.sensorManager.getDefaultSensor(9);
            }
            this.sensorManager.registerListener(this, defaultSensor, 3);
            this.listeningForMotions = true;
        }
    }

    public synchronized void unRegisterListener() {
        if (this.listeningForMotions) {
            this.sensorManager.unregisterListener(this);
            this.listeningForMotions = false;
        }
    }
}
