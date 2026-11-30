package com.looksery.sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.os.Build;
import com.looksery.sdk.domain.DeviceMotionTrackingParameters;
import com.looksery.sdk.domain.ImuData;
import com.snap.camerakit.internal.i03;
import com.snap.camerakit.internal.jo5;
import com.snap.camerakit.internal.le5;
import com.snap.camerakit.internal.nb3;
import com.snap.camerakit.internal.xg5;
import java.io.Closeable;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class EkfDeviceMotionTracker implements SensorEventListener, DeviceMotionTracker, DisplayRotationProvider.DisplayRotationListener {
    private Closeable displayRotationCloseable;
    private DeviceMotionTracker.DeviceMotionListener mDeviceMotionListener;
    private final DisplayRotationProvider mDisplayRotationProvider;
    private final jo5 mGyroBiasEstimator;
    private final SensorManager mSensorManager;
    private volatile SensorPresence mSensorPresence;
    private final SensorThreadManager mSensorThreadManager;
    private final i03 mTracker;
    private volatile boolean mTracking;
    private final Object mListenerMutex = new Object();
    private final float[] mEkfToHeadTracker = new float[16];
    private final float[] mSensorToDisplay = new float[16];
    private final float[] mTmpHeadView = new float[16];
    private final float[] mTmpHeadView2 = new float[16];
    private final float[] mTmpHeadView3 = new float[16];
    private final float[] mRotationMatrix = new float[9];
    private final float[] mAccelerationVector = new float[3];
    private final float[] mInitialSystemGyroBias = new float[3];
    private final xg5 mGyroBias = new xg5();
    private final xg5 mLatestGyro = new xg5();
    private final xg5 mLatestAcc = new xg5();
    private volatile boolean mRequiresCompassAlignment = false;
    private volatile boolean mFirstGyroValue = true;
    private float mDisplayRotation = Float.NaN;

    private EkfDeviceMotionTracker(SensorManager sensorManager, SensorThreadManager sensorThreadManager, i03 i03Var, jo5 jo5Var, DisplayRotationProvider displayRotationProvider) {
        this.mSensorManager = sensorManager;
        this.mSensorThreadManager = sensorThreadManager;
        this.mTracker = i03Var;
        this.mDisplayRotationProvider = displayRotationProvider;
        this.mGyroBiasEstimator = jo5Var;
        this.mSensorPresence = findRequiredSensors(sensorManager, null, false);
    }

    public static EkfDeviceMotionTracker create(Context context, DisplayRotationProvider displayRotationProvider) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        if (sensorManager != null) {
            return new EkfDeviceMotionTracker(sensorManager, new SensorThreadManager(sensorManager), new i03(), new jo5(), displayRotationProvider);
        }
        throw new IllegalStateException("sensorManager == null");
    }

    private static SensorPresence findRequiredSensors(SensorManager sensorManager, Collection<Sensor> collection, boolean z) {
        Sensor defaultSensor = z ? sensorManager.getDefaultSensor(2) : null;
        if (z && defaultSensor == null) {
            return SensorPresence.UNAVAILABLE;
        }
        Sensor defaultSensor2 = !Build.MANUFACTURER.equals("HTC") ? sensorManager.getDefaultSensor(16) : null;
        if (defaultSensor2 == null) {
            defaultSensor2 = sensorManager.getDefaultSensor(4);
        }
        Sensor sensor = (defaultSensor2 == null || !Sensors.isEmulated(defaultSensor2)) ? defaultSensor2 : null;
        Sensor defaultSensor3 = sensorManager.getDefaultSensor(1);
        if (sensor == null || defaultSensor3 == null) {
            return SensorPresence.UNAVAILABLE;
        }
        if (collection != null) {
            collection.add(sensor);
            collection.add(defaultSensor3);
            if (defaultSensor != null) {
                collection.add(defaultSensor);
            }
        }
        return sensor.getType() == 16 ? SensorPresence.BEST_CONFIG : SensorPresence.ACCEPTABLE_CONFIG;
    }

    private boolean getAccelerationVector(float[] fArr) {
        xg5 xg5Var = this.mLatestAcc;
        fArr[0] = (float) xg5Var.a;
        fArr[1] = (float) xg5Var.b;
        fArr[2] = (float) xg5Var.c;
        return true;
    }

    private boolean getCompassAlignedRotationMatrix(float[] fArr) {
        synchronized (this.mTracker) {
            try {
                if (!this.mTracker.f()) {
                    return false;
                }
                double[] dArr = this.mTracker.e().a;
                fArr[0] = (float) dArr[0];
                fArr[1] = (float) dArr[3];
                fArr[2] = (float) dArr[6];
                fArr[3] = (float) dArr[1];
                fArr[4] = (float) dArr[4];
                fArr[5] = (float) dArr[7];
                fArr[6] = (float) dArr[2];
                fArr[7] = (float) dArr[5];
                fArr[8] = (float) dArr[8];
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static float getDisplayRotationDegrees(int i) {
        if (i == 0) {
            return 0.0f;
        }
        if (i == 1) {
            return 90.0f;
        }
        if (i == 2) {
            return 180.0f;
        }
        if (i == 3) {
            return 270.0f;
        }
        throw new IllegalArgumentException("Unrecognized display rotation");
    }

    private boolean getHeadRotationMatrix(float[] fArr) {
        if (!getLastHeadView(this.mTmpHeadView3, 0)) {
            return false;
        }
        Matrix.rotateM(this.mTmpHeadView3, 0, -90.0f, 1.0f, 0.0f, 0.0f);
        for (int i = 0; i < 3; i++) {
            System.arraycopy(this.mTmpHeadView3, i * 4, fArr, i * 3, 3);
        }
        return true;
    }

    private boolean getLastHeadView(float[] fArr, int i) {
        if (i + 16 > fArr.length) {
            throw new IllegalArgumentException("Not enough space to write the result");
        }
        synchronized (this.mTracker) {
            try {
                if (!this.mTracker.f()) {
                    return false;
                }
                double[] dArrD = this.mTracker.d();
                for (int i2 = 0; i2 < fArr.length; i2++) {
                    this.mTmpHeadView[i2] = (float) dArrD[i2];
                }
                Matrix.multiplyMM(this.mTmpHeadView2, 0, this.mSensorToDisplay, 0, this.mTmpHeadView, 0);
                Matrix.multiplyMM(fArr, i, this.mTmpHeadView2, 0, this.mEkfToHeadTracker, 0);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean getRotationMatrix(float[] fArr) {
        return this.mRequiresCompassAlignment ? getCompassAlignedRotationMatrix(fArr) : getHeadRotationMatrix(fArr);
    }

    public static boolean isSupported(Context context) {
        SensorManager sensorManager;
        return (context == null || (sensorManager = (SensorManager) context.getSystemService("sensor")) == null || findRequiredSensors(sensorManager, null, false) == SensorPresence.UNAVAILABLE) ? false : true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.looksery.sdk.DeviceMotionTracker
    public SensorPresence describeSensors() {
        return this.mSensorPresence;
    }

    @Override // com.looksery.sdk.DeviceMotionTracker
    public ImuData getDeviceMotion() {
        return null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.looksery.sdk.DisplayRotationProvider.DisplayRotationListener
    public void onDisplayRotationChanged(int i) {
        float displayRotationDegrees = getDisplayRotationDegrees(i);
        if (displayRotationDegrees != this.mDisplayRotation) {
            synchronized (this.mListenerMutex) {
                try {
                    if (!Float.isNaN(this.mDisplayRotation)) {
                        reset();
                    }
                    Matrix.setRotateEulerM(this.mSensorToDisplay, 0, 0.0f, 0.0f, -displayRotationDegrees);
                    Matrix.setRotateEulerM(this.mEkfToHeadTracker, 0, -90.0f, 0.0f, displayRotationDegrees);
                    this.mDisplayRotation = displayRotationDegrees;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            xg5 xg5Var = this.mLatestAcc;
            float[] fArr = sensorEvent.values;
            double d = fArr[0];
            double d2 = fArr[1];
            double d3 = fArr[2];
            xg5Var.a = d;
            xg5Var.b = d2;
            xg5Var.c = d3;
            this.mTracker.a(xg5Var);
            jo5 jo5Var = this.mGyroBiasEstimator;
            xg5 xg5Var2 = this.mLatestAcc;
            jo5Var.a.a(xg5Var2, sensorEvent.timestamp, 1.0d);
            xg5.f(xg5Var2, jo5Var.a.b, jo5Var.e);
            le5 le5Var = jo5Var.f;
            if (jo5Var.e.a() < 0.5d) {
                le5Var.a++;
                return;
            } else {
                le5Var.a = 0;
                return;
            }
        }
        if (sensorEvent.sensor.getType() == 2) {
            this.mTracker.c(sensorEvent.values);
            return;
        }
        if (sensorEvent.sensor.getType() == 4 || sensorEvent.sensor.getType() == 16) {
            if (sensorEvent.sensor.getType() == 16) {
                if (this.mFirstGyroValue) {
                    float[] fArr2 = sensorEvent.values;
                    if (fArr2.length == 6) {
                        float[] fArr3 = this.mInitialSystemGyroBias;
                        fArr3[0] = fArr2[3];
                        fArr3[1] = fArr2[4];
                        fArr3[2] = fArr2[5];
                    }
                }
                xg5 xg5Var3 = this.mLatestGyro;
                float[] fArr4 = sensorEvent.values;
                float f = fArr4[0];
                float[] fArr5 = this.mInitialSystemGyroBias;
                double d4 = f - fArr5[0];
                double d5 = fArr4[1] - fArr5[1];
                double d6 = fArr4[2] - fArr5[2];
                xg5Var3.a = d4;
                xg5Var3.b = d5;
                xg5Var3.c = d6;
            } else {
                xg5 xg5Var4 = this.mLatestGyro;
                float[] fArr6 = sensorEvent.values;
                double d7 = fArr6[0];
                double d8 = fArr6[1];
                double d9 = fArr6[2];
                xg5Var4.a = d7;
                xg5Var4.b = d8;
                xg5Var4.c = d9;
            }
            this.mFirstGyroValue = false;
            jo5 jo5Var2 = this.mGyroBiasEstimator;
            xg5 xg5Var5 = this.mLatestGyro;
            long j = sensorEvent.timestamp;
            jo5Var2.b.a(xg5Var5, j, 1.0d);
            xg5.f(xg5Var5, jo5Var2.b.b, jo5Var2.d);
            le5 le5Var2 = jo5Var2.g;
            if (jo5Var2.d.a() < 0.00800000037997961d) {
                le5Var2.a++;
            } else {
                le5Var2.a = 0;
            }
            if (jo5Var2.g.a >= 10 && jo5Var2.f.a >= 10 && xg5Var5.a() < 0.3499999940395355d) {
                double dMax = Math.max(0.0d, 1.0d - (xg5Var5.a() / 0.3499999940395355d));
                jo5Var2.c.a(jo5Var2.b.b, j, dMax * dMax);
            }
            jo5 jo5Var3 = this.mGyroBiasEstimator;
            xg5 xg5Var6 = this.mGyroBias;
            nb3 nb3Var = jo5Var3.c;
            if (nb3Var.d < 30) {
                xg5Var6.c = r10;
                xg5Var6.b = r10;
                xg5Var6.a = 0;
            } else {
                xg5 xg5Var7 = nb3Var.b;
                xg5Var6.getClass();
                xg5Var6.a = xg5Var7.a;
                xg5Var6.b = xg5Var7.b;
                xg5Var6.c = xg5Var7.c;
                xg5Var6.b(Math.min(1.0d, ((double) (jo5Var3.c.d - 30)) / 100.0d));
            }
            xg5 xg5Var8 = this.mLatestGyro;
            xg5.f(xg5Var8, this.mGyroBias, xg5Var8);
            this.mTracker.b(this.mLatestGyro, sensorEvent.timestamp);
            synchronized (this.mListenerMutex) {
                try {
                    if (this.mDeviceMotionListener != null && getRotationMatrix(this.mRotationMatrix) && getAccelerationVector(this.mAccelerationVector)) {
                        this.mDeviceMotionListener.onDeviceMotion(new long[]{sensorEvent.timestamp}, this.mRotationMatrix, this.mAccelerationVector);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.looksery.sdk.DeviceMotionTracker
    public void reset() {
        this.mTracker.g();
    }

    @Override // com.looksery.sdk.DeviceMotionTracker
    public void start(DeviceMotionTracker.DeviceMotionListener deviceMotionListener, DeviceMotionTrackingParameters deviceMotionTrackingParameters) {
        boolean zDoesRequireCompassAlignment;
        HashSet hashSet;
        SensorPresence sensorPresenceFindRequiredSensors;
        synchronized (this.mListenerMutex) {
            this.mDeviceMotionListener = deviceMotionListener;
        }
        if (this.mTracking || (sensorPresenceFindRequiredSensors = findRequiredSensors(this.mSensorManager, (hashSet = new HashSet()), (zDoesRequireCompassAlignment = deviceMotionTrackingParameters.doesRequireCompassAlignment()))) == SensorPresence.UNAVAILABLE) {
            return;
        }
        this.mTracker.g();
        jo5 jo5Var = this.mGyroBiasEstimator;
        jo5Var.d = new xg5();
        jo5Var.e = new xg5();
        jo5Var.a = new nb3(1.0d);
        jo5Var.b = new nb3(10.0d);
        jo5Var.c = new nb3(0.15000000596046448d);
        jo5Var.f = new le5();
        jo5Var.g = new le5();
        this.mSensorPresence = sensorPresenceFindRequiredSensors;
        this.mRequiresCompassAlignment = zDoesRequireCompassAlignment;
        this.mFirstGyroValue = true;
        this.mSensorThreadManager.registerListener(this);
        this.mSensorThreadManager.start(hashSet);
        this.displayRotationCloseable = this.mDisplayRotationProvider.subscribeToRotationUpdates(this);
        this.mTracking = true;
    }

    @Override // com.looksery.sdk.DeviceMotionTracker
    public void stop() {
        synchronized (this.mListenerMutex) {
            this.mDeviceMotionListener = null;
        }
        if (this.mTracking) {
            this.mSensorThreadManager.unregisterListener(this);
            this.mSensorThreadManager.stop();
            this.mTracking = false;
            this.mRequiresCompassAlignment = false;
            Closeables.closeQuietly(this.displayRotationCloseable);
            this.displayRotationCloseable = null;
        }
    }
}
