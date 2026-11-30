package com.assaabloy.mobilekeys.api.util;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.e;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class TwistAndGoListener implements SensorEventListener {
    private static final int GESTURE_MAX_DURATION = 750;
    private static final int IDEAL_SCAN_INTERVAL = 200;
    private static final Log4KeysLogger LOGGER;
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

    enum OrientationConstants {
        GRAVITY(0.0f, 20, 60, 110, 145, 750),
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

    static {
        Intrinsics.checkNotNullParameter(TwistAndGoListener.class, ResidentOffersDataFactory.EMPTY_STRING);
        try {
            Object[] objArr = {TwistAndGoListener.class};
            Object objE = e.e(1650727570);
            if (objE == null) {
                objE = e.a(705 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 41, (char) (4770 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), -1006623861, false, "b", new Class[]{Class.class});
            }
            LOGGER = (Log4KeysLogger) ((Method) objE).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public TwistAndGoListener(TwistAndGoListenerCallback twistAndGoListenerCallback, Context context) {
        this.twistAndGoListenerCallback = twistAndGoListenerCallback;
        this.sensorManager = (SensorManager) context.getSystemService("sensor");
    }

    private long eventTimeDifferenceMillis(long j, long j2) {
        return TimeUnit.MILLISECONDS.convert(j - j2, TimeUnit.NANOSECONDS);
    }

    private void handleFlatDevice() {
        LOGGER.debug("##!CentralDevice is not upright");
        this.openingState = 0;
    }

    private void handleLandscapeRotation(long j, long j2, OrientationConstants orientationConstants) {
        if (this.openingState == 1) {
            if (j >= orientationConstants.timeThreshold) {
                LOGGER.debug("To slow portrait to landscape");
                this.openingState = 0;
            } else {
                LOGGER.debug("Twist intermediate");
                this.openingState = 2;
                this.significantRotationTimestamp = j2;
            }
        }
    }

    private void handlePortraitRotation(long j, OrientationConstants orientationConstants, SensorEvent sensorEvent) {
        if (this.openingState == 2) {
            if (j < orientationConstants.timeThreshold) {
                LOGGER.debug("Twist detected");
                this.twistAndGoListenerCallback.onTwistAndGoDetected();
            } else {
                LOGGER.debug("To slow twist");
            }
        }
        this.significantRotationTimestamp = sensorEvent.timestamp;
        this.openingState = 1;
    }

    private void handleZAxisRotation(SensorEvent sensorEvent) {
        if (eventTimeDifferenceMillis(sensorEvent.timestamp, this.lastEventTimestamp) < 132) {
            return;
        }
        this.lastEventTimestamp = sensorEvent.timestamp;
        if (Math.abs(sensorEvent.values[2]) > 5.0f) {
            long jEventTimeDifferenceMillis = eventTimeDifferenceMillis(sensorEvent.timestamp, this.significantRotationTimestamp);
            boolean zRotationDirectionPositive = rotationDirectionPositive(sensorEvent.values[2]);
            Log4KeysLogger log4KeysLogger = LOGGER;
            log4KeysLogger.debug("Significant Z axis rotation detected, millis since last rotation: {}, current rotation: {}, last rotation: {}", Long.valueOf(jEventTimeDifferenceMillis), zRotationDirectionPositive ? "positive" : "negative", this.significantRotationPositive ? "positive" : "negative");
            if (jEventTimeDifferenceMillis <= 0 || jEventTimeDifferenceMillis >= 750 || this.significantRotationPositive == zRotationDirectionPositive) {
                this.significantRotationTimestamp = sensorEvent.timestamp;
                this.significantRotationPositive = zRotationDirectionPositive;
            } else {
                log4KeysLogger.debug("Open door motion detected");
                this.twistAndGoListenerCallback.onTwistAndGoDetected();
                this.significantRotationPositive = zRotationDirectionPositive;
                this.significantRotationTimestamp = 0L;
            }
        }
    }

    private void normalizeValues() {
        float f = this.x;
        float f2 = this.y;
        float f3 = (f * f) + (f2 * f2);
        float f4 = this.z;
        float fSqrt = (float) Math.sqrt(f3 + (f4 * f4));
        this.x /= fSqrt;
        this.y /= fSqrt;
        this.z /= fSqrt;
    }

    private boolean rotationDirectionPositive(float f) {
        return f > 0.0f;
    }

    private void updateFilteredValues(SensorEvent sensorEvent, float f) {
        float f2 = this.x * f;
        float f3 = 1.0f - f;
        float[] fArr = sensorEvent.values;
        this.x = f2 + (fArr[0] * f3);
        this.y = (this.y * f) + (fArr[1] * f3);
        this.z = (f * this.z) + (f3 * fArr[2]);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        LOGGER.debug("Sensor accuracy changed: {}", Integer.valueOf(i));
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            onSensorChangedAcc(sensorEvent, OrientationConstants.ACCELEROMETER);
        } else if (type == 4) {
            handleZAxisRotation(sensorEvent);
        } else {
            if (type != 9) {
                return;
            }
            onSensorChangedAcc(sensorEvent, OrientationConstants.GRAVITY);
        }
    }

    public void onSensorChangedAcc(SensorEvent sensorEvent, OrientationConstants orientationConstants) {
        updateFilteredValues(sensorEvent, orientationConstants.alpha);
        normalizeValues();
        int iRound = (int) Math.round(Math.toDegrees(Math.acos(this.z)));
        if (iRound < 45 || iRound > 135) {
            handleFlatDevice();
            return;
        }
        long jEventTimeDifferenceMillis = eventTimeDifferenceMillis(sensorEvent.timestamp, this.significantRotationTimestamp);
        int iAbs = (int) Math.abs(Math.round(Math.toDegrees(Math.atan2(this.x, this.y))));
        if (iAbs < orientationConstants.portrait) {
            handlePortraitRotation(jEventTimeDifferenceMillis, orientationConstants, sensorEvent);
            return;
        }
        if (iAbs > orientationConstants.landscapeMin && iAbs < orientationConstants.landscapeMax) {
            handleLandscapeRotation(jEventTimeDifferenceMillis, sensorEvent.timestamp, orientationConstants);
        } else if (iAbs > orientationConstants.upsideDown) {
            LOGGER.debug("Abort twisting upside down");
            this.openingState = 0;
        }
    }

    public synchronized void registerListener() {
        try {
            if (!this.listeningForMotions) {
                LOGGER.debug("Registering gesture listener");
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
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void unRegisterListener() {
        if (this.listeningForMotions) {
            LOGGER.debug("Un-registering gesture listener");
            this.sensorManager.unregisterListener(this);
            this.listeningForMotions = false;
        }
    }
}
