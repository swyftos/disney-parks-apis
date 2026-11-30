package zk0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.common.EventChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001fR*\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010$\"\u0004\b\u001b\u0010%¨\u0006'"}, d2 = {"Lzk0/c;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Landroid/hardware/SensorManager;", "sensorManager", Utils.Str.EMPTY_STRING, "sensorType", "<init>", "(Landroid/hardware/SensorManager;I)V", Utils.Str.EMPTY_STRING, "d", "()V", Utils.Str.EMPTY_STRING, "b", "(I)Ljava/lang/String;", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", "Landroid/hardware/SensorEventListener;", "a", "(Lio/flutter/plugin/common/EventChannel$EventSink;)Landroid/hardware/SensorEventListener;", Utils.Str.EMPTY_STRING, "arguments", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "Landroid/hardware/SensorManager;", "I", "c", "Landroid/hardware/SensorEventListener;", "sensorEventListener", "Landroid/hardware/Sensor;", "Landroid/hardware/Sensor;", "sensor", "value", "e", "getSamplingPeriod", "()I", "(I)V", "samplingPeriod", "sensors_plus_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class c implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final SensorManager sensorManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int sensorType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private SensorEventListener sensorEventListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private Sensor sensor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int samplingPeriod;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"zk0/c$a", "Landroid/hardware/SensorEventListener;", "Landroid/hardware/Sensor;", "sensor", Utils.Str.EMPTY_STRING, "accuracy", Utils.Str.EMPTY_STRING, "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "Landroid/hardware/SensorEvent;", "event", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "sensors_plus_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @SourceDebugExtension({"SMAP\nStreamHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamHandlerImpl.kt\ndev/fluttercommunity/plus/sensors/StreamHandlerImpl$createSensorEventListener$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,76:1\n13694#2,3:77\n*S KotlinDebug\n*F\n+ 1 StreamHandlerImpl.kt\ndev/fluttercommunity/plus/sensors/StreamHandlerImpl$createSensorEventListener$1\n*L\n68#1:77,3\n*E\n"})
    public static final class a implements SensorEventListener {
        final /* synthetic */ EventChannel.EventSink a;

        a(EventChannel.EventSink eventSink) {
            this.a = eventSink;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
            Intrinsics.checkNotNullParameter(sensor, "sensor");
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            float[] values = event.values;
            double[] dArr = new double[values.length];
            Intrinsics.checkNotNullExpressionValue(values, "values");
            int length = values.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                dArr[i2] = values[i];
                i++;
                i2++;
            }
            this.a.success(dArr);
        }
    }

    public c(@NotNull SensorManager sensorManager, int i) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        this.sensorManager = sensorManager;
        this.sensorType = i;
        this.samplingPeriod = 200000;
    }

    private final SensorEventListener a(EventChannel.EventSink events) {
        return new a(events);
    }

    private final String b(int sensorType) {
        if (sensorType == 1) {
            return "Accelerometer";
        }
        if (sensorType == 2) {
            return "Magnetometer";
        }
        if (sensorType != 4) {
            return sensorType != 10 ? "Undefined" : "User Accelerometer";
        }
        return "Gyroscope";
    }

    private final void d() {
        SensorEventListener sensorEventListener = this.sensorEventListener;
        if (sensorEventListener != null) {
            this.sensorManager.unregisterListener(sensorEventListener);
            this.sensorManager.registerListener(this.sensorEventListener, this.sensor, this.samplingPeriod);
        }
    }

    public final void c(int i) {
        this.samplingPeriod = i;
        d();
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(@Nullable Object arguments) {
        if (this.sensor != null) {
            this.sensorManager.unregisterListener(this.sensorEventListener);
            this.sensorEventListener = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(@Nullable Object arguments, @NotNull EventChannel.EventSink events) {
        Intrinsics.checkNotNullParameter(events, "events");
        Sensor defaultSensor = this.sensorManager.getDefaultSensor(this.sensorType);
        this.sensor = defaultSensor;
        if (defaultSensor != null) {
            SensorEventListener sensorEventListenerA = a(events);
            this.sensorEventListener = sensorEventListenerA;
            this.sensorManager.registerListener(sensorEventListenerA, this.sensor, this.samplingPeriod);
        } else {
            events.error("NO_SENSOR", "Sensor not found", "It seems that your device has no " + b(this.sensorType) + " sensor");
        }
    }
}
