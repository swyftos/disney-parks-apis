package com.looksery.sdk;

import android.content.Context;
import android.hardware.GeomagneticField;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import com.snap.camerakit.internal.nb3;
import com.snap.camerakit.internal.xg5;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class DefaultDeviceCompassTracker implements DeviceCompassTracker, SensorEventListener {
    private static final double ACCELERATION_G_THRESHOLD_MPS2 = 6.0d;
    private static final double ORIENTATION_CUTOFF_FREQUENCY = 0.25d;
    private final DeviceLocationProvider mDeviceLocationProvider;
    private final SensorManager mSensorManager;
    private final nb3 mOrientationFilter = new nb3(ORIENTATION_CUTOFF_FREQUENCY);
    private final float[] mAccelerometer = new float[3];
    private final float[] mMagneticField = new float[3];
    private final float[] mMatrixR = new float[9];
    private final float[] mMatrixRout = new float[9];
    private final float[] mOrientation = new float[3];
    private volatile double mAzimuth = Double.NaN;
    private volatile double mBearing = Double.NaN;
    private volatile int mLastReportedAccuracy = -1;

    private DefaultDeviceCompassTracker(SensorManager sensorManager, DeviceLocationProvider deviceLocationProvider) {
        this.mSensorManager = sensorManager;
        this.mDeviceLocationProvider = deviceLocationProvider;
    }

    public static DeviceCompassTracker create(Context context, DeviceLocationProvider deviceLocationProvider) {
        return create((SensorManager) context.getSystemService("sensor"), deviceLocationProvider);
    }

    private double getBearingForLocation(Location location, double d) {
        return d + ((double) getGeomagneticField(location).getDeclination());
    }

    private GeomagneticField getGeomagneticField(Location location) {
        return new GeomagneticField((float) location.getLatitude(), (float) location.getLongitude(), (float) location.getAltitude(), System.currentTimeMillis());
    }

    public static boolean isSupported(Context context) {
        if (context == null) {
            return false;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        return (sensorManager.getDefaultSensor(1) == null || sensorManager.getDefaultSensor(2) == null) ? false : true;
    }

    @Override // com.looksery.sdk.DeviceCompassTracker
    public double getBearing() {
        return (this.mBearing + 360.0d) % 360.0d;
    }

    @Override // com.looksery.sdk.DeviceCompassTracker
    public int getLastReportedAccuracy() {
        return this.mLastReportedAccuracy;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        if (sensor.getType() == 2) {
            this.mLastReportedAccuracy = i;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            float[] fArr = sensorEvent.values;
            float[] fArr2 = this.mAccelerometer;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        } else if (type == 2) {
            float[] fArr3 = sensorEvent.values;
            float[] fArr4 = this.mMagneticField;
            System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
        }
        if (SensorManager.getRotationMatrix(this.mMatrixR, null, this.mAccelerometer, this.mMagneticField)) {
            float[] fArr5 = this.mAccelerometer;
            double d = fArr5[1];
            if (d > ACCELERATION_G_THRESHOLD_MPS2) {
                SensorManager.remapCoordinateSystem(this.mMatrixR, 1, 3, this.mMatrixRout);
            } else if (d < -6.0d) {
                SensorManager.remapCoordinateSystem(this.mMatrixR, 1, 131, this.mMatrixRout);
            } else {
                double d2 = fArr5[0];
                if (d2 > ACCELERATION_G_THRESHOLD_MPS2) {
                    SensorManager.remapCoordinateSystem(this.mMatrixR, 3, 2, this.mMatrixRout);
                } else if (d2 < -6.0d) {
                    SensorManager.remapCoordinateSystem(this.mMatrixR, 131, 2, this.mMatrixRout);
                } else {
                    float[] fArr6 = this.mMatrixR;
                    float[] fArr7 = this.mMatrixRout;
                    System.arraycopy(fArr6, 0, fArr7, 0, fArr7.length);
                }
            }
            SensorManager.getOrientation(this.mMatrixRout, this.mOrientation);
            double d3 = this.mOrientation[0];
            nb3 nb3Var = this.mOrientationFilter;
            this.mOrientationFilter.a(new xg5((Math.round(((nb3Var.d > 0 ? nb3Var.b.a : d3) - d3) / 6.283185307179586d) * 6.283185307179586d) + d3), sensorEvent.timestamp, 1.0d);
            this.mAzimuth = ((this.mOrientationFilter.b.a % 6.283185307179586d) + 6.283185307179586d) % 6.283185307179586d;
        }
        if (Double.isNaN(this.mAzimuth)) {
            return;
        }
        Location location = this.mDeviceLocationProvider.getLocation();
        double degrees = Math.toDegrees(this.mAzimuth);
        if (location == null) {
            this.mBearing = degrees;
        } else {
            this.mBearing = getBearingForLocation(location, degrees);
        }
    }

    @Override // com.looksery.sdk.DeviceCompassTracker
    public void start() {
        Sensor defaultSensor;
        Sensor defaultSensor2 = this.mSensorManager.getDefaultSensor(1);
        if (defaultSensor2 == null || (defaultSensor = this.mSensorManager.getDefaultSensor(2)) == null) {
            return;
        }
        this.mSensorManager.registerListener(this, defaultSensor2, 3);
        this.mSensorManager.registerListener(this, defaultSensor, 3);
    }

    @Override // com.looksery.sdk.DeviceCompassTracker
    public void stop() {
        this.mSensorManager.unregisterListener(this);
    }

    public static DeviceCompassTracker create(SensorManager sensorManager, DeviceLocationProvider deviceLocationProvider) {
        return new DefaultDeviceCompassTracker(sensorManager, deviceLocationProvider);
    }
}
