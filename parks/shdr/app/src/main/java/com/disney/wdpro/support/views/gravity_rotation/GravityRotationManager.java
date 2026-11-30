package com.disney.wdpro.support.views.gravity_rotation;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b*\u0001\u0018\u0018\u00002\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\u0006\u0010\"\u001a\u00020\u001bJ\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ+\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020'2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110)\"\u00020\u0011H\u0007¢\u0006\u0002\u0010*J\u001f\u0010+\u001a\u00020\u001b2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110)\"\u00020\u0011¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u0004\u0018\u00010\u00112\u0006\u0010.\u001a\u00020\u000fJ\u0006\u0010/\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019¨\u00061"}, d2 = {"Lcom/disney/wdpro/support/views/gravity_rotation/GravityRotationManager;", "", "context", "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;)V", UIProperty.action_value, "Lcom/disney/wdpro/support/views/gravity_rotation/GravityRotationManager$Status;", "currentStatus", "getCurrentStatus", "()Lcom/disney/wdpro/support/views/gravity_rotation/GravityRotationManager$Status;", "handleMap", "", "", "Ljava/lang/ref/WeakReference;", "Lcom/disney/wdpro/support/views/gravity_rotation/RotationHandler;", "sensorManager", "Landroid/hardware/SensorManager;", "accelerationSensor", "Landroid/hardware/Sensor;", "magneticSensor", "sensorEventListener", "com/disney/wdpro/support/views/gravity_rotation/GravityRotationManager$sensorEventListener$1", "Lcom/disney/wdpro/support/views/gravity_rotation/GravityRotationManager$sensorEventListener$1;", "handleAccelerometerAndMagneticData", "", "accelerationValues", "", "magneticValues", "calculateOrientation", "bindListener", "unBindLister", "pauseAll", "startAll", "destroy", "attachHandler", "replace", "", "handlers", "", "(Z[Lcom/disney/wdpro/support/views/gravity_rotation/RotationHandler;)V", "removeHandler", "([Lcom/disney/wdpro/support/views/gravity_rotation/RotationHandler;)V", "getHandler", "uuid", "clearHandler", "Status", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GravityRotationManager {
    private final Sensor accelerationSensor;
    private Status currentStatus;
    private Map<Long, WeakReference<RotationHandler>> handleMap;
    private final LifecycleOwner lifecycleOwner;
    private final Sensor magneticSensor;
    private GravityRotationManager$sensorEventListener$1 sensorEventListener;
    private final SensorManager sensorManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/views/gravity_rotation/GravityRotationManager$Status;", "", "<init>", "(Ljava/lang/String;I)V", "INIT", "READY", "PAUSED", "INVALID", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum Status {
        INIT,
        READY,
        PAUSED,
        INVALID;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.PAUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager$startAll$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager$startAll$1", f = "GravityRotationManager.kt", l = {}, m = "invokeSuspend")
    static final class C04501 extends SuspendLambda implements Function2 {
        int label;

        C04501(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GravityRotationManager.this.new C04501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GravityRotationManager.this.currentStatus = Status.INIT;
            GravityRotationManager.this.bindListener();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager$sensorEventListener$1] */
    public GravityRotationManager(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
        this.currentStatus = Status.INIT;
        this.handleMap = new LinkedHashMap();
        Object systemService = context.getSystemService((Class<Object>) SensorManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        this.accelerationSensor = sensorManager.getDefaultSensor(1);
        this.magneticSensor = sensorManager.getDefaultSensor(2);
        this.sensorEventListener = new SensorEventListener() { // from class: com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager$sensorEventListener$1
            private float[] latestAccelerationValues;
            private float[] latestMagneticValues;

            private final void handleChanges() {
                float[] fArr = this.latestAccelerationValues;
                if (fArr == null || this.latestMagneticValues == null) {
                    return;
                }
                GravityRotationManager gravityRotationManager = this.this$0;
                float[] fArr2 = null;
                if (fArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("latestAccelerationValues");
                    fArr = null;
                }
                float[] fArr3 = this.latestMagneticValues;
                if (fArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("latestMagneticValues");
                } else {
                    fArr2 = fArr3;
                }
                gravityRotationManager.handleAccelerometerAndMagneticData(fArr, fArr2);
            }

            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int accuracy) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                int type = event.sensor.getType();
                if (type == 1) {
                    this.latestAccelerationValues = event.values;
                } else if (type == 2) {
                    this.latestMagneticValues = event.values;
                }
                handleChanges();
            }
        };
        lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.disney.wdpro.support.views.gravity_rotation.GravityRotationManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner2) {
                super.onCreate(lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                super.onDestroy(owner);
                GravityRotationManager.this.destroy();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                GravityRotationManager.this.unBindLister();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                GravityRotationManager.this.bindListener();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner2) {
                super.onStart(lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner2) {
                super.onStop(lifecycleOwner2);
            }
        });
    }

    public static /* synthetic */ void attachHandler$default(GravityRotationManager gravityRotationManager, boolean z, RotationHandler[] rotationHandlerArr, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        gravityRotationManager.attachHandler(z, rotationHandlerArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindListener() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentStatus.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return;
        }
        unBindLister();
        this.sensorManager.registerListener(this.sensorEventListener, this.accelerationSensor, 2);
        this.sensorManager.registerListener(this.sensorEventListener, this.magneticSensor, 2);
        this.currentStatus = Status.READY;
    }

    private final float[] calculateOrientation(float[] accelerationValues, float[] magneticValues) {
        float[] fArr = new float[3];
        float[] fArr2 = new float[9];
        SensorManager.getRotationMatrix(fArr2, null, accelerationValues, magneticValues);
        SensorManager.getOrientation(fArr2, fArr);
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(Float.valueOf((float) Math.toDegrees(fArr[i])));
        }
        return CollectionsKt.toFloatArray(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAccelerometerAndMagneticData(float[] accelerationValues, float[] magneticValues) {
        float[] fArrCalculateOrientation = calculateOrientation(accelerationValues, magneticValues);
        Iterator<Map.Entry<Long, WeakReference<RotationHandler>>> it = this.handleMap.entrySet().iterator();
        while (it.hasNext()) {
            RotationHandler rotationHandler = it.next().getValue().get();
            if (rotationHandler != null) {
                rotationHandler.handRotateChanged(fArrCalculateOrientation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unBindLister() {
        this.sensorManager.unregisterListener(this.sensorEventListener);
    }

    public final void attachHandler(boolean replace, RotationHandler... handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        if (replace) {
            Iterator<Map.Entry<Long, WeakReference<RotationHandler>>> it = this.handleMap.entrySet().iterator();
            while (it.hasNext()) {
                RotationHandler rotationHandler = it.next().getValue().get();
                if (rotationHandler != null) {
                    rotationHandler.onUnBind();
                }
            }
            this.handleMap.clear();
        }
        Map<Long, WeakReference<RotationHandler>> map = this.handleMap;
        ArrayList arrayList = new ArrayList(handlers.length);
        for (RotationHandler rotationHandler2 : handlers) {
            rotationHandler2.onBind(this);
            arrayList.add(TuplesKt.to(Long.valueOf(rotationHandler2.getUuid()), new WeakReference(rotationHandler2)));
        }
        MapsKt.putAll(map, arrayList);
    }

    public final void attachHandler(RotationHandler... handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        attachHandler$default(this, false, handlers, 1, null);
    }

    public final void clearHandler() {
        this.handleMap.clear();
    }

    public final void destroy() {
        this.handleMap.clear();
        this.currentStatus = Status.INVALID;
    }

    public final Status getCurrentStatus() {
        return this.currentStatus;
    }

    public final RotationHandler getHandler(long uuid) {
        WeakReference<RotationHandler> weakReference = this.handleMap.get(Long.valueOf(uuid));
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void pauseAll() {
        this.currentStatus = Status.PAUSED;
        unBindLister();
    }

    public final void removeHandler(RotationHandler... handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        for (RotationHandler rotationHandler : handlers) {
            this.handleMap.remove(Long.valueOf(rotationHandler.getUuid()));
        }
    }

    public final void startAll() {
        LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner).launchWhenStarted(new C04501(null));
    }
}
