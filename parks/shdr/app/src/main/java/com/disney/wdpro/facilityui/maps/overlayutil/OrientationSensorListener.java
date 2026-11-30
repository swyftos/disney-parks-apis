package com.disney.wdpro.facilityui.maps.overlayutil;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OrientationSensorListener implements SensorEventListener {
    private Context mContext;
    private float mLastX;
    private Sensor mSensor;
    private SensorManager mSensorManager;
    private OnOrientationListener onOrientationListener;

    public interface OnOrientationListener {
        void onOrientationChanged(float f);
    }

    public OrientationSensorListener(Context context) {
        this.mContext = context;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 11) {
            float[] fArr = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr, sensorEvent.values);
            float[] fArr2 = new float[3];
            SensorManager.getOrientation(fArr, fArr2);
            float degrees = ((float) Math.toDegrees(fArr2[0])) % 360.0f;
            OnOrientationListener onOrientationListener = this.onOrientationListener;
            if (onOrientationListener != null) {
                onOrientationListener.onOrientationChanged(degrees);
            }
            this.mLastX = degrees;
        }
    }

    public void setOnOrientationListener(OnOrientationListener onOrientationListener) {
        this.onOrientationListener = onOrientationListener;
    }

    public void start() {
        SensorManager sensorManager = (SensorManager) this.mContext.getSystemService("sensor");
        this.mSensorManager = sensorManager;
        if (sensorManager != null) {
            this.mSensor = sensorManager.getDefaultSensor(11);
        }
        Sensor sensor = this.mSensor;
        if (sensor != null) {
            this.mSensorManager.registerListener(this, sensor, 2);
        }
    }

    public void stop() {
        this.mSensorManager.unregisterListener(this);
    }
}
