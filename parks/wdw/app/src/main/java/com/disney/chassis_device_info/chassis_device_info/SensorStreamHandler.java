package com.disney.chassis_device_info.chassis_device_info;

import android.content.Context;
import android.hardware.GeomagneticField;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import androidx.core.content.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\u0015\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\rR\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/chassis_device_info/chassis_device_info/SensorStreamHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sensorManager", "Landroid/hardware/SensorManager;", "locationManager", "Landroid/location/LocationManager;", "rotationSensor", "Landroid/hardware/Sensor;", "sensorEventListener", "Lcom/disney/chassis_device_info/chassis_device_info/SensorStreamHandler$CustomSensorEventListener;", "onListen", C4Constants.LogDomain.DEFAULT, "arguments", C4Constants.LogDomain.DEFAULT, "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "onCancel", "unregister", "CustomSensorEventListener", "chassis_device_info_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SensorStreamHandler implements EventChannel.StreamHandler {

    @NotNull
    private final Context context;
    private LocationManager locationManager;

    @Nullable
    private Sensor rotationSensor;
    private CustomSensorEventListener sensorEventListener;
    private SensorManager sensorManager;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u000f\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\fJ\u001a\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/chassis_device_info/chassis_device_info/SensorStreamHandler$CustomSensorEventListener;", "Landroid/hardware/SensorEventListener;", "events", "Lio/flutter/plugin/common/EventChannel$EventSink;", "<init>", "(Lcom/disney/chassis_device_info/chassis_device_info/SensorStreamHandler;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onSensorChanged", C4Constants.LogDomain.DEFAULT, "event", "Landroid/hardware/SensorEvent;", "getDeclination", C4Constants.LogDomain.DEFAULT, "()Ljava/lang/Double;", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", "accuracy", C4Constants.LogDomain.DEFAULT, "chassis_device_info_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class CustomSensorEventListener implements SensorEventListener {

        @NotNull
        private final EventChannel.EventSink events;
        final /* synthetic */ SensorStreamHandler this$0;

        public CustomSensorEventListener(@NotNull SensorStreamHandler sensorStreamHandler, EventChannel.EventSink eventSink) {
            Intrinsics.checkNotNullParameter(eventSink, "events");
            this.this$0 = sensorStreamHandler;
            this.events = eventSink;
        }

        private final Double getDeclination() {
            if (a.checkSelfPermission(this.this$0.context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return null;
            }
            LocationManager locationManager = this.this$0.locationManager;
            if (locationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationManager");
                locationManager = null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("network");
            if (lastKnownLocation != null) {
                return Double.valueOf(new GeomagneticField((float) lastKnownLocation.getLatitude(), (float) lastKnownLocation.getLongitude(), (float) lastKnownLocation.getAltitude(), System.currentTimeMillis()).getDeclination());
            }
            return null;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@Nullable SensorEvent event) {
            Sensor sensor;
            int i;
            if (event == null || (sensor = event.sensor) == null || sensor.getType() != 11) {
                return;
            }
            float[] fArr = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr, event.values);
            float[] fArr2 = new float[3];
            SensorManager.getOrientation(fArr, fArr2);
            double d = 360;
            double degrees = (Math.toDegrees(fArr2[0]) + d) % d;
            int i2 = event.accuracy;
            if (i2 == 1) {
                i = 45;
            } else if (i2 != 2) {
                i = i2 != 3 ? -1 : 15;
            } else {
                i = 30;
            }
            Double declination = getDeclination();
            this.events.success(CollectionsKt.listOf(new Object[]{Double.valueOf((((declination != null ? declination.doubleValue() : 0.0d) + degrees) + d) % d), Double.valueOf(degrees), Integer.valueOf(i)}));
        }
    }

    public SensorStreamHandler(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.context = context;
    }

    public void onCancel(@Nullable Object arguments) {
        unregister();
    }

    public void onListen(@Nullable Object arguments, @NotNull EventChannel.EventSink events) {
        Intrinsics.checkNotNullParameter(events, "events");
        Object systemService = this.context.getSystemService((Class<Object>) SensorManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        CustomSensorEventListener customSensorEventListener = null;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        this.rotationSensor = sensorManager.getDefaultSensor(11);
        Object systemService2 = this.context.getSystemService((Class<Object>) LocationManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService2, "getSystemService(...)");
        this.locationManager = (LocationManager) systemService2;
        this.sensorEventListener = new CustomSensorEventListener(this, events);
        SensorManager sensorManager2 = this.sensorManager;
        if (sensorManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager2 = null;
        }
        CustomSensorEventListener customSensorEventListener2 = this.sensorEventListener;
        if (customSensorEventListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorEventListener");
        } else {
            customSensorEventListener = customSensorEventListener2;
        }
        sensorManager2.registerListener(customSensorEventListener, this.rotationSensor, 1);
    }

    public final void unregister() {
        SensorManager sensorManager = this.sensorManager;
        CustomSensorEventListener customSensorEventListener = null;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        CustomSensorEventListener customSensorEventListener2 = this.sensorEventListener;
        if (customSensorEventListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorEventListener");
        } else {
            customSensorEventListener = customSensorEventListener2;
        }
        sensorManager.unregisterListener(customSensorEventListener, this.rotationSensor);
    }
}
